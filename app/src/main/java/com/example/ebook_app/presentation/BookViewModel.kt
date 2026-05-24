package com.example.ebook_app.presentation

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ebook_app.common.BookCategoryModel
import com.example.ebook_app.common.BookModel
import com.example.ebook_app.common.ResultState
import com.example.ebook_app.domain.repo.AllBookRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class BookViewModel @Inject constructor(val repo: AllBookRepo) : ViewModel() {

    private val _state: MutableState<ItemState> = mutableStateOf(ItemState())
    val state: MutableState<ItemState> = _state

    fun BringAllBooks() {
        viewModelScope.launch {
            repo.getAllBooks().collect {
                when (it) {
                    is ResultState.Loading -> {
//                        _state.value = ItemState(isLoading = true)
                        _state.value = _state.value.copy(isLoading = true, error = "")

                    }

                    // _state.value = ItemState(items = it.data)
                    is ResultState.Success -> {
                         _state.value = _state.value.copy(isLoading = false, items = it.data, error = "")

                    }

                    is ResultState.Error -> {
                        _state.value = _state.value.copy(isLoading = false, error = it.exception.localizedMessage ?: "Error")
                    }
                }
            }
        }
    }


    fun BringCategories() {
        viewModelScope.launch {
            repo.getAllCategory().collect {

                when (it) {

                    is ResultState.Loading -> {
//                        _state.value = ItemState(isLoading = true)
                        _state.value = _state.value.copy(isLoading = true, error = "")

                    }

                    is ResultState.Error -> {
//                        _state.value = ItemState(error = it.exception.localizedMessage)
                        _state.value = _state.value.copy(isLoading = false, error = it.exception.localizedMessage ?: "Error")

                    }

                    //  _state.value = ItemState(category = it.data as List<BookCategoryModel>)
                    is ResultState.Success -> {

                        _state.value = _state.value.copy(isLoading = false, category = it.data, error = "")
                    }
                }
            }
        }
    }


    fun BringAllBooksByCategory(category: String){
        viewModelScope.launch {
            repo.getAllBooksByCategory(category).collect {
                when(it){
                    is ResultState.Loading ->{
//                        _state.value = ItemState(isLoading = true)
                        _state.value = _state.value.copy(isLoading = true, error = "")
                    }

                    is ResultState.Error -> {
                        _state.value = _state.value.copy(isLoading = false, error = it.exception.localizedMessage ?: "Error")
                    }

                    is ResultState.Success -> {
                        _state.value = _state.value.copy(isLoading = false, items = it.data, error = "")                    }
                }
            }
        }
    }
}

data class ItemState(
    val isLoading: Boolean = false,
    val items: List<BookModel> = emptyList(),
    val error: String = "",
    val category: List<BookCategoryModel> = emptyList()
)



//// BringAllBooks mein aise karein:
//is ResultState.Success -> {
//    _state.value = _state.value.copy(isLoading = false, items = it.data, error = "")
//}
//
//// BringCategories mein aise karein:
//is ResultState.Success<*> -> {
//    _state.value = _state.value.copy(isLoading = false, category = it.data as List<BookCategoryModel>, error = "")
//}
//
//// Loading aur Error mein bhi .copy() use karein:
//is ResultState.Loading -> {
//    _state.value = _state.value.copy(isLoading = true)
//}
