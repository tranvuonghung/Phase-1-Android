package Enum

enum class SearchStatus(val message: String) {
    EMPTY_KEYWORD("keyword null hoặc rỗng"),
    SEARCH_SUCCESS("có kết quả"),
    SEARCH_NO_RESULT("không tìm thấy")
}