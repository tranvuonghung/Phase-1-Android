package Enum

enum class DownloadStatus(val message: String) {
    DOWNLOAD_SUCCESS("tải dữ liệu thành công"),
    DOWNLOAD_TIMEOUT("hết thời gian tải dữ liệu"),
    DOWNLOAD_ERROR("tải dữ liệu thất bại"),
    NETWORK_ERROR("mạng internet yếu, Lỗi tải dữ liệu!!!")
}