package com.baleno.sdl.transport

/**
 * Independent implementation of the SDL frame primitives that are confirmed by
 * the project's own evidence register (docs/protocol/INDEPENDENT_SPEC.md).
 *
 * Scope: framing, length and checksum only. No parameter address map or decoding
 * formulas are implemented here because their independent provenance is unproven.
 */
object SdlFrameCodec {
    const val HEADER_ECU_ID: Byte = 0x10
    const val HEADER_DATA: Byte = 0x13

    /** Two's-complement checksum: sum of all bytes of a valid frame is 0 mod 256. */
    fun checksum(bytes: ByteArray): Byte =
        (-bytes.fold(0) { acc, byte -> acc + (byte.toInt() and 0xFF) } and 0xFF).toByte()

    /** Builds [header, length, data..., checksum]. Length includes header + length + checksum. */
    fun buildRequest(header: Byte, payload: ByteArray = ByteArray(0)): ByteArray {
        val length = 3 + payload.size
        val withoutChecksum = byteArrayOf(header, length.toByte()) + payload
        return withoutChecksum + checksum(withoutChecksum)
    }

    /** True when the sum of every byte is 0 mod 256. */
    fun hasValidChecksum(frame: ByteArray): Boolean =
        frame.isNotEmpty() && frame.fold(0) { acc, byte -> acc + (byte.toInt() and 0xFF) } and 0xFF == 0

    /** Strict validation: declared length, actual size and checksum must agree. */
    fun isValid(frame: ByteArray): Boolean {
        if (frame.size < 3) return false
        val declared = frame[1].toInt() and 0xFF
        if (declared != frame.size) return false
        if (!hasValidChecksum(frame)) return false
        return frame[0] == HEADER_ECU_ID || frame[0] == HEADER_DATA
    }

    /** Returns payload bytes after strict frame validation, or null. */
    fun extractData(frame: ByteArray): ByteArray? {
        if (!isValid(frame)) return null
        if (frame.size <= 3) return ByteArray(0)
        return frame.copyOfRange(2, frame.size - 1)
    }
}
