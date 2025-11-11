package com.example.phamngocanhkhoilab3luyentap;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class StoryAdapter extends RecyclerView.Adapter<StoryAdapter.StoryVH> {
	public interface OnStoryClickListener {
		void onStoryClick(Story item);
	}

	public static class Story {
		public final String title;
		public final String content;
		public final int imageResId;
		public Story(String title, String content, int imageResId) {
			this.title = title;
			this.content = content;
			this.imageResId = imageResId;
		}
	}

	private final List<Story> stories;
	private final OnStoryClickListener listener;

	public StoryAdapter(List<Story> stories, OnStoryClickListener listener) {
		this.stories = stories;
		this.listener = listener;
	}

	@NonNull
	@Override
	public StoryVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
		View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_story, parent, false);
		return new StoryVH(v);
	}

	@Override
	public void onBindViewHolder(@NonNull StoryVH holder, int position) {
		Story s = stories.get(position);
		holder.title.setText(s.title);
		holder.thumb.setImageResource(s.imageResId);
		holder.itemView.setOnClickListener(v -> listener.onStoryClick(s));
	}

	@Override
	public int getItemCount() {
		return stories.size();
	}

	static class StoryVH extends RecyclerView.ViewHolder {
		TextView title;
		android.widget.ImageView thumb;
		StoryVH(@NonNull View itemView) {
			super(itemView);
			title = itemView.findViewById(R.id.tv_story_title);
			thumb = itemView.findViewById(R.id.iv_thumb);
		}
	}
}


