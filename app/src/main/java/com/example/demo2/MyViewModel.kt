package com.example.demo2
import android.util.Log
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Objects

data class ViewUiState(
    val firstDieValue: Int? = null,
    val secondDieValue: Int? = null,
    val numberOfRolls: Int = 0,
)

class MyViewModel: ViewModel() {
    var createTime: String = ""
    /**
    * 1.kotlin中构造函数写法
    * 2.主/副构造函数
    * 3.init块
    * 4.构造函数委托
    */
    init {
        Log.d("view model", "view model created")
    }
    override fun onCleared() {
        super.onCleared()
        // viewModelScope 会自动取消,这里可做额外清理
        Log.d("view model", "view model cleared")
    }
}
//
// 1.livedata写法

//
//class CounterViewModel : ViewModel() {
//
//    // 暴露不可变的 LiveData 给 View 层
//    private val _count = MutableLiveData(0)
//    val count: LiveData<Int> get() = _count
//
//    // 加载状态
//    private val _loading = MutableLiveData(false)
//    val loading: LiveData<Boolean> get() = _loading
//
//    fun increment() {
//        _count.value = (_count.value ?: 0) + 1
//    }
//
//    fun decrement() {
//        _count.value = (_count.value ?: 0) - 1
//    }
//
//    // 演示协程 + viewModelScope
//    fun simulateAsyncLoad() {
//        viewModelScope.launch {
//            _loading.value = true
//            delay(1500) // 模拟网络请求
//            _count.value = (_count.value ?: 0) + 10
//            _loading.value = false
//        }
//    }
//
//    override fun onCleared() {
//        super.onCleared()
//        // viewModelScope 会自动取消,这里可做额外清理
//        println("CounterViewModel cleared")
//    }
//}

// 2.MutableState写法
//class MyViewModel: ViewModel() {
//    // Expose screen UI state.
//    private val _uiState = MutableStateFlow(ViewUiState())
//    val uiState: StateFlow<ViewUiState> = _uiState.asStateFlow()
//
//    // Handle business logic.
//    fun rollDice() {
//        _uiState.update { currentState ->
//            currentState.copy(
//                firstDieValue = Random.nextInt(from = 1, until = 7),
//                secondDieValue = Random.nextInt(from = 1, until = 7),
//                numberOfRolls = currentState.numberOfRolls + 1,
//            )
//        }
//    }
//
//    override fun onCleared() {
//        super.onCleared()
//        // viewModelScope 会自动取消,这里可做额外清理
//        Log.d("view model", "view model on clear")
//    }
//}