package Enum

enum class RegisterStatus(val message: String) {
    INVALID_INPUT("có trường null/rỗng"),
    PASSWORD_NOT_MATCH("password và confirmPassword khác nhau"),
    EMAIL_EXITS("email đã tồn tại"),
    SUCCESS("Đăng kí Thành Công")
}