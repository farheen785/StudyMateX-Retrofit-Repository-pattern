@Composable
fun MainScreen(viewModel: MainViewModel) {

    val posts = viewModel.posts.value
    val loading = viewModel.loading.value
    val error = viewModel.error.value

    LaunchedEffect(Unit) {
        viewModel.loadPosts()
    }

    Column {

        if (loading) {
            CircularProgressIndicator()
        }

        if (error.isNotEmpty()) {
            Text(text = error)
        }

        LazyColumn {
            items(posts) { post ->
                Text(text = post.title)
                Text(text = post.body)
            }
        }
    }
}