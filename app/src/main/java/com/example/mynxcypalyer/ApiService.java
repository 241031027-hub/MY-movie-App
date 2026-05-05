package com.example.mynxcypalyer;

import com.google.gson.JsonObject;
import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {
    // শুধুমাত্র .json ফাইলের নাম
    @GET("video%20player_nxy.json")
    Call<JsonObject> getVideos();
}