package com.example.mynxcypalyer;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {
    private static Retrofit retrofit = null;

    public static Retrofit get() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    // শুধুমাত্র ফোল্ডারের লিংক (শেষে / দেওয়া আছে)
                    .baseUrl("https://babycoder.shop/my%20%20university%20%20project%20/my%20nxy%20video%20player/")
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }
}