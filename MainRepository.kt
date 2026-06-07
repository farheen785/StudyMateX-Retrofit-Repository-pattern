class MainRepository {

    suspend fun getPosts() =
        RetrofitClient.api.getPosts()
}