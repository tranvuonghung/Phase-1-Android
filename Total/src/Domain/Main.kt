package Domain
import Data.UiState
import Data.UserAccount
import Domainimport.LoginUseCase
import Enum.ScreenName

fun handleScreen(screenName: ScreenName, input: Any?): UiState {
    input?.let{
        val status = when(screenName){
            ScreenName.LOGIN -> return UiState("màn hình login","hiển thị màn hình đăng nhập").also{
                LoginUseCase.checkLogin(UserAccount("hungtran","123")){status ->
                    println(status.message)
                }
            }
            ScreenName.SEARCH -> return UiState("màn hình tìm kiếm","hiển thị màn hình tìm kiếm")
            ScreenName.STUDENT_LIST -> return UiState("màn hình danh sách sinh viên","hiển thị màn hình danh sách sinh viên")
            else -> return UiState("không có màn hình UI","lỗi")
        }
    }
    return UiState("không có màn hình UI","lỗi")
}
fun main(){
    print("nhập màn hình Ui ( LOGIN / SEARCH / STUDENT_LIST): ")
    val input = "123"
    val screenName = ScreenName.LOGIN
    val result = handleScreen(screenName, input)
    println(result.state + "\n" + result.message)
}
