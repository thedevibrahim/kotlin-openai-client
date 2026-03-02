package com.github.thedevibrahim.openai.core

import com.github.thedevibrahim.openai.core.request.ChatRequest
import com.github.thedevibrahim.openai.core.response.ChatResponse
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

internal interface OpenAiApiService {

    @Headers("Content-Type: application/json")
    @POST("chat/completions")
    fun complete(@Body request: ChatRequest): Call<ChatResponse>
}
