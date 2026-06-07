interface ApiService {

    @GET("posts")
    suspend fun getPosts(): Response<List<PostModel>>
}