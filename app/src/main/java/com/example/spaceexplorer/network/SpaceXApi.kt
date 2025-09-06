package com.example.spaceexplorer.network

import com.example.spaceexplorer.data.Launch
import retrofit2.http.GET

interface SpaceXApi {
    @GET("launches/latest")
    suspend fun getLatestLaunch(): Launch
}