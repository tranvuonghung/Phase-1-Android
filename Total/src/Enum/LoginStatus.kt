package Enum

enum class LoginStatus( val message: String) {
    LOGIN_EMPTY("emai hoặc password rỗng"),
    LOGIN_SUCCESS("đăng nhập thành công"),
    LOGIN_ERROR("đăng nhập thất bại")
}