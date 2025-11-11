package com.example.phamngocanhkhoilab3luyentap;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class M001TopicsFrg extends Fragment implements TopicAdapter.OnTopicClickListener {
	@Nullable
	@Override
	public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
		return inflater.inflate(R.layout.m001_frg_topics, container, false);
	}

	@Override
	public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
		super.onViewCreated(view, savedInstanceState);
		TextView title = view.findViewById(R.id.tv_title);
		ImageView back = view.findViewById(R.id.iv_back);
		title.setText("Truyện cười");
		back.setVisibility(View.GONE);

		RecyclerView rv = view.findViewById(R.id.rv_topics);
		rv.setLayoutManager(new LinearLayoutManager(getContext()));
		rv.addItemDecoration(new DividerItemDecoration(getContext(), DividerItemDecoration.VERTICAL));
		rv.setAdapter(new TopicAdapter(createSampleTopics(), this));
	}

	private List<TopicAdapter.TopicItem> createSampleTopics() {
		List<TopicAdapter.TopicItem> data = new ArrayList<>();
		data.add(new TopicAdapter.TopicItem("Công sở", R.drawable.topic_cong_so));
		data.add(new TopicAdapter.TopicItem("Cười 18", R.drawable.topic_cuoi_18));
		data.add(new TopicAdapter.TopicItem("Cực hài", R.drawable.topic_cuc_hai));
		data.add(new TopicAdapter.TopicItem("Dân gian", R.drawable.topic_dan_gian));
		data.add(new TopicAdapter.TopicItem("Gia đình", R.drawable.topic_gia_dinh));
		data.add(new TopicAdapter.TopicItem("Giao thông", R.drawable.topic_giao_thong));
		data.add(new TopicAdapter.TopicItem("Học sinh", R.drawable.topic_hoc_sinh));
		return data;
	}

	@Override
	public void onTopicClick(TopicAdapter.TopicItem item) {
		if (getActivity() instanceof MainActivity) {
			((MainActivity) getActivity()).gotoM002Screen(item.name);
		}
	}
}


