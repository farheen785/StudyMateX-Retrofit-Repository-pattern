class MainViewModel : ViewModel() {

    private val repository = MainRepository()

    val posts = mutableStateOf<List<PostModel>>(emptyList())
    val error = mutableStateOf("")
    val loading = mutableStateOf(false)

    fun loadPosts() {
        viewModelScope.launch {
            try {
                loading.value = true
                val response = repository.getPosts()

                if (response.isSuccessful) {
                    posts.value = response.body() ?: emptyList()
                } else {
                    error.value = "Error loading data"
                }

            } catch (e: Exception) {
                error.value = e.message ?: "Unknown error"
            } finally {
                loading.value = false
            }
        }
    }
}