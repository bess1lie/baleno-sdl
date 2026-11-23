package com.baleno.sdl.transport

import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** Tests derived only from facts in docs/protocol/INDEPENDENT_SPEC.md. */
class SdlFrameCodecTest {
    @Test
    fun ecuIdRequestMatchesEvidenceExample() {
        assertArrayEquals(byteArrayOf(0x10, 0x03, 0xED.toByte()), SdlFrameCodec.buildRequest(SdlFrameCodec.HEADER_ECU_ID))
    }

    @Test
    fun dataRequestLengthAndChecksumAreConsistent() {
        val frame = SdlFrameCodec.buildRequest(SdlFrameCodec.HEADER_DATA, byteArrayOf(4, 5, 8))
        assertArrayEquals(byteArrayOf(0x13, 0x06, 0x04, 0x05, 0x08, 0xD6.toByte()), frame)
        assertTrue(SdlFrameCodec.isValid(frame))
    }

    @Test
    fun checksumOfValidFrameIsZeroModulo256() {
        val frame = byteArrayOf(0x13, 0x06, 0x04, 0x05, 0x08, 0xD6.toByte())
        assertTrue(SdlFrameCodec.hasValidChecksum(frame))
    }

    @Test
    fun incompleteFrameIsRejected() {
        assertFalse(SdlFrameCodec.isValid(byteArrayOf(0x13, 0x06, 0x04)))
        assertNull(SdlFrameCodec.extractData(byteArrayOf(0x13, 0x06, 0x04)))
    }

    @Test
    fun wrongLengthIsRejected() {
        val bad = byteArrayOf(0x13, 0x07, 0x04, 0x05, 0x08, 0xD6.toByte())
        assertFalse(SdlFrameCodec.isValid(bad))
    }

    @Test
    fun badChecksumIsRejected() {
        val bad = byteArrayOf(0x13, 0x06, 0x04, 0x05, 0x08, 0x00)
        assertFalse(SdlFrameCodec.isValid(bad))
        assertNull(SdlFrameCodec.extractData(bad))
    }

    @Test
    fun extractDataReturnsPayloadOnly() {
        val frame = SdlFrameCodec.buildRequest(SdlFrameCodec.HEADER_DATA, byteArrayOf(1, 2, 3))
        assertArrayEquals(byteArrayOf(1, 2, 3), SdlFrameCodec.extractData(frame))
    }

    @Test
    fun emptyPayloadIsAllowed() {
        val frame = SdlFrameCodec.buildRequest(SdlFrameCodec.HEADER_ECU_ID)
        assertEquals(3, frame.size)
        assertArrayEquals(byteArrayOf(), SdlFrameCodec.extractData(frame))
    }
}
