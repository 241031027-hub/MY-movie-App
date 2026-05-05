package com.example.mynxcypalyer;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    RecyclerView rvShorts, rvNatok, rvMovies;
    ViewPager2 bannerSlider;
    BottomNavigationView bottomNavigation;

    ProgressBar progressBar;

    Handler sliderHandler = new Handler(Looper.getMainLooper());
    Handler refreshHandler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bannerSlider = findViewById(R.id.bannerSlider);
        rvShorts = findViewById(R.id.rvShorts);
        rvNatok = findViewById(R.id.rvNatok);
        rvMovies = findViewById(R.id.rvMovies);
        bottomNavigation = findViewById(R.id.bottomNavigation);

        createProgressBar();

        setupRecycler(rvShorts);
        setupRecycler(rvNatok);
        setupRecycler(rvMovies);

        loadData();

        startAutoRefresh(); // 🔥 AUTO SERVER UPDATE START
    }

    // 🔥 ProgressBar create (no XML)
    private void createProgressBar() {

        ViewGroup root = findViewById(android.R.id.content);

        progressBar = new ProgressBar(this);
        progressBar.setIndeterminate(true);

        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(
                140, 140
        );
        params.gravity = Gravity.CENTER;

        root.addView(progressBar, params);

        progressBar.setVisibility(View.GONE);
    }

    private void showLoading(boolean show) {
        progressBar.setVisibility(show ? View.VISIBLE : View.GONE);
    }

    // 🔥 Recycler setup
    private void setupRecycler(RecyclerView rv) {
        rv.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        );

        SnapHelper snapHelper = new PagerSnapHelper();
        snapHelper.attachToRecyclerView(rv);
    }

    // 🔥 API CALL
    private void loadData() {

        showLoading(true);

        ApiService api = ApiClient.get().create(ApiService.class);

        api.getVideos().enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {

                showLoading(false);

                if (response.isSuccessful() && response.body() != null) {

                    JsonObject data = response.body();

                    if (data.has("featured"))
                        setBanner(data.getAsJsonArray("featured"));

                    if (data.has("shorts"))
                        setData(rvShorts, data.getAsJsonArray("shorts"));

                    if (data.has("natok"))
                        setData(rvNatok, data.getAsJsonArray("natok"));

                    if (data.has("movies"))
                        setData(rvMovies, data.getAsJsonArray("movies"));
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {

                showLoading(false);

                Toast.makeText(MainActivity.this,
                        "Error: " + t.getMessage(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    // 🔥 AUTO REFRESH SYSTEM (SERVER UPDATE)
    private void startAutoRefresh() {

        refreshHandler.postDelayed(new Runnable() {
            @Override
            public void run() {

                loadData(); // 🔁 reload from server

                refreshHandler.postDelayed(this, 70000); // every 10 sec
            }
        }, 10000);
    }

    // 🔥 Banner
    private void setBanner(JsonArray array) {

        List<Video> list = new ArrayList<>();

        for (JsonElement e : array) {
            list.add(new Gson().fromJson(e, Video.class));
        }

        bannerSlider.setAdapter(new BannerAdapter(this, list));
    }

    // 🔥 Recycler data
    private void setData(RecyclerView rv, JsonArray array) {

        List<Video> list = new ArrayList<>();

        for (JsonElement e : array) {
            list.add(new Gson().fromJson(e, Video.class));
        }

        rv.setAdapter(new BannerAdapter.VideoAdapter(this, list));
    }

    @Override
    protected void onPause() {
        super.onPause();

        sliderHandler.removeCallbacksAndMessages(null);
        refreshHandler.removeCallbacksAndMessages(null); // 🔥 stop refresh
    }

    @Override
    protected void onResume() {
        super.onResume();

        startAutoRefresh(); // 🔥 restart refresh when app open again
    }
}