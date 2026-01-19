package Domain.Academic_Result
import Enum.ResultStatus

object Academic_Results_UseCase {
    fun evaluateScore(score: Double?): ResultStatus {
        score?.run{
            if(score > 10 || score < 0){
                return ResultStatus.RESULT_INVALID
            }
            if(score >= 5){
                return ResultStatus.RESULT_PASS
            }else{
                return ResultStatus.RESULT_FAIL
            }
        }
        return ResultStatus.RESULT_INVALID
    }
}
fun main(){
    print("nhập điểm của bạn: ")
    val score : Double? = readln().trim().toDouble()
    val result = Academic_Results_UseCase.evaluateScore(score)
    println(result.message)
}