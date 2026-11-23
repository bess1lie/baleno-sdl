import unittest
from pathlib import Path
import sys
sys.path.insert(0, str(Path(__file__).resolve().parents[1]))
from frame_check import build_request, checksum, extract_data, is_valid


class FrameCheckTest(unittest.TestCase):
    def test_ecu_id_example(self):
        self.assertEqual(build_request(0x10).hex(), "1003ed")

    def test_data_example(self):
        frame = build_request(0x13, bytes([4, 5, 8]))
        self.assertEqual(frame.hex(), "1306040508d6")
        self.assertTrue(is_valid(frame))

    def test_checksum_zero_sum(self):
        self.assertEqual(sum(bytes.fromhex("1306040508d6")) & 0xFF, 0)

    def test_bad_length(self):
        self.assertFalse(is_valid(bytes.fromhex("1307040508d6")))

    def test_bad_checksum(self):
        self.assertFalse(is_valid(bytes.fromhex("130604050800")))

    def test_incomplete(self):
        self.assertFalse(is_valid(bytes.fromhex("130604")))

    def test_extract_payload(self):
        self.assertEqual(extract_data(build_request(0x13, b"\x01\x02")), b"\x01\x02")


if __name__ == "__main__":
    unittest.main()
