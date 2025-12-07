package com.mo.sh.studyassistant.data.network

import android.graphics.Bitmap
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.Content
import com.google.ai.client.generativeai.type.content
import com.google.ai.client.generativeai.type.generationConfig
import com.mo.sh.studyassistant.BuildConfig
import com.mo.sh.studyassistant.util.Response
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class GeminiApi {
    private val config = generationConfig {
        temperature = 0.5f
    }
    private val generativeModel = GenerativeModel(
        modelName = "gemini-2.5-flash",
        apiKey = BuildConfig.GEMINI_API_KEY,
        generationConfig = config
    )

    private val generativeVisionModel = GenerativeModel(
        modelName = "gemini-2.5-flash",
        apiKey = BuildConfig.GEMINI_API_KEY
    )

    fun generateContent(prompt: String): Flow<Response<String>> = flow {
        emit(Response.Loading)
        try {
            val response = generativeModel.generateContent(prompt)
            response.text?.let {
                emit(Response.Success(it))
            }
        } catch (e: Exception) {
            emit(Response.Failure(e))
        }
    }

    fun generateContent(vararg content: Content): Flow<Response<String>> = flow {
        emit(Response.Loading)
        try {
            val response = generativeModel.generateContent(*content)
            response.text?.let {
                emit(Response.Success(it))
            }
        } catch (e: Exception) {
            emit(Response.Failure(e))
        }
    }

    fun generateContentWithImage(prompt: String, bitmap: Bitmap): Flow<Response<String>> = flow {
        emit(Response.Loading)
        try {
            val inputContent = content {
                image(bitmap)
                text(prompt)
            }
            val response = generativeVisionModel.generateContent(inputContent)
            response.text?.let {
                emit(Response.Success(it))
            }
        } catch (e: Exception) {
            emit(Response.Failure(e))
        }
    }
}
