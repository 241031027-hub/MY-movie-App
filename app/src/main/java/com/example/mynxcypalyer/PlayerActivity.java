package com.example.mynxcypalyer;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.ui.PlayerView;

public class PlayerActivity extends AppCompatActivity {

    PlayerView playerView;
    ExoPlayer player;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_player);

        playerView = findViewById(R.id.playerView);
        String url = getIntent().getStringExtra("url");

        if(url != null) {
            player = new ExoPlayer.Builder(this).build();
            playerView.setPlayer(player);
            player.setMediaItem(MediaItem.fromUri(url));
            player.prepare();
            player.play();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if(player != null) player.release();
    }
}