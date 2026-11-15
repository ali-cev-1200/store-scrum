package com.ali1200.store.model.repository.comment

import com.ali1200.store.model.data.AddNewCommentResponse
import com.ali1200.store.model.data.Comment
import com.ali1200.store.model.data.CommentResponse
import com.ali1200.store.model.net.ApiService
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class CommentRepositoryImplTest {

    private lateinit var apiService: ApiService
    private lateinit var repository: CommentRepositoryImpl

    @Before
    fun setUp() {
        apiService = mockk()
        repository = CommentRepositoryImpl(apiService)
    }

    @Test
    fun getAllComments_success_returnsComments() = runBlocking {
        val comments = listOf(Comment("c1", "Nice bag", "user@mail.com"))
        coEvery { apiService.getAllComments(any()) } returns CommentResponse(comments, true)

        assertEquals(comments, repository.getAllComments("1"))
    }

    @Test
    fun getAllComments_failure_returnsEmptyList() = runBlocking {
        coEvery { apiService.getAllComments(any()) } returns CommentResponse(listOf(), false)

        assertTrue(repository.getAllComments("1").isEmpty())
    }

    @Test
    fun addNewComment_success_returnsServerMessage() = runBlocking {
        coEvery { apiService.addNewComment(any()) } returns AddNewCommentResponse("Comment added", true)

        var message = ""
        repository.addNewComment("1", "Nice") { message = it }

        assertEquals("Comment added", message)
    }

    @Test
    fun addNewComment_failure_returnsErrorMessage() = runBlocking {
        coEvery { apiService.addNewComment(any()) } returns AddNewCommentResponse("error", false)

        var message = ""
        repository.addNewComment("1", "Nice") { message = it }

        assertEquals("Comment not added", message)
    }
}
