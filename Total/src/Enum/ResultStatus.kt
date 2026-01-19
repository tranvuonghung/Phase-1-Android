package Enum

enum class ResultStatus(val message: String) {
    RESULT_INVALID("null, điểm < 0 và điểm > 10"),
    RESULT_PASS("Qua môn"),
    RESULT_FAIL("Rớt môn")
}