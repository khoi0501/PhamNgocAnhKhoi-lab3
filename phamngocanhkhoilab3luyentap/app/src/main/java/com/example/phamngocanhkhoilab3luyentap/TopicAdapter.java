package com.example.phamngocanhkhoilab3luyentap;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TopicAdapter extends RecyclerView.Adapter<TopicAdapter.TopicVH> {
	private final List<TopicItem> topics;
	private final OnTopicClickListener listener;

	public interface OnTopicClickListener {
		void onTopicClick(TopicItem item);
	}

	public TopicAdapter(List<TopicItem> topics, OnTopicClickListener listener) {
		this.topics = topics;
		this.listener = listener;
	}

	@NonNull
	@Override
	public TopicVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
		View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_topic, parent, false);
		return new TopicVH(view);
	}

	@Override
	public void onBindViewHolder(@NonNull TopicVH holder, int position) {
		TopicItem item = topics.get(position);
		holder.name.setText(item.name);
		holder.thumb.setImageResource(item.imageResId);
		holder.itemView.setOnClickListener(v -> listener.onTopicClick(item));
	}

	@Override
	public int getItemCount() {
		return topics.size();
	}

	static class TopicVH extends RecyclerView.ViewHolder {
		ImageView thumb;
		TextView name;
		TopicVH(@NonNull View itemView) {
			super(itemView);
			thumb = itemView.findViewById(R.id.iv_thumb);
			name = itemView.findViewById(R.id.tv_name);
		}
	}

	public static class TopicItem {
		public final String name;
		public final int imageResId;
		public TopicItem(String name, int imageResId) {
			this.name = name;
			this.imageResId = imageResId;
		}
	}
}


