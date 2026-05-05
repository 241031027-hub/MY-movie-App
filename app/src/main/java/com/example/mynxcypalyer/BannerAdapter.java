package com.example.mynxcypalyer;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.List;

public class BannerAdapter extends RecyclerView.Adapter<BannerAdapter.Holder> {

    Context context;
    List<Video> list;

    public BannerAdapter(Context context, List<Video> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_banner, parent, false);
        return new Holder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        Video video = list.get(position);
        Glide.with(context).load(video.getThumbnail()).into(holder.img);

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, PlayerActivity.class);
            intent.putExtra("url", video.getVideo_url());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() { return list.size(); }

    class Holder extends RecyclerView.ViewHolder {
        ImageView img;
        public Holder(View itemView) {
            super(itemView);
            img = itemView.findViewById(R.id.img); // id changed to match XML
        }
    }

    // --- Inner class for Video Lists (Shorts, Movies etc) ---
    public static class VideoAdapter extends RecyclerView.Adapter<VideoAdapter.Holder> {
        Context context;
        List<Video> list;

        public VideoAdapter(Context context, List<Video> list) {
            this.context = context;
            this.list = list;
        }

        @NonNull
        @Override
        public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(context).inflate(R.layout.item_video, parent, false);
            return new Holder(v);
        }

        @Override
        public void onBindViewHolder(@NonNull Holder holder, int position) {
            Video video = list.get(position);
            holder.title.setText(video.getTitle());
            Glide.with(context).load(video.getThumbnail()).into(holder.image);

            holder.itemView.setOnClickListener(v -> {
                Intent intent = new Intent(context, PlayerActivity.class);
                intent.putExtra("url", video.getVideo_url());
                context.startActivity(intent);
            });
        }

        @Override
        public int getItemCount() { return list.size(); }

        class Holder extends RecyclerView.ViewHolder {
            ImageView image;
            TextView title;
            public Holder(View itemView) {
                super(itemView);
                image = itemView.findViewById(R.id.thumbnail);
                title = itemView.findViewById(R.id.title);
            }
        }
    }
}