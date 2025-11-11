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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class M002StoriesFrg extends Fragment implements StoryAdapter.OnStoryClickListener {
	private static final String KEY_TOPIC = "key_topic";

	public static M002StoriesFrg newInstance(String topicName) {
		M002StoriesFrg frg = new M002StoriesFrg();
		Bundle b = new Bundle();
		b.putString(KEY_TOPIC, topicName);
		frg.setArguments(b);
		return frg;
	}

	@Nullable
	@Override
	public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
		return inflater.inflate(R.layout.m002_frg_stories, container, false);
	}

	@Override
	public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
		super.onViewCreated(view, savedInstanceState);
		String topic = getArguments() != null ? getArguments().getString(KEY_TOPIC, "") : "";

		TextView title = view.findViewById(R.id.tv_title);
		ImageView back = view.findViewById(R.id.iv_back);
		title.setText(topic);
		back.setVisibility(View.VISIBLE);
		back.setOnClickListener(v -> requireActivity().onBackPressed());

		RecyclerView rv = view.findViewById(R.id.rv_stories);
		rv.setLayoutManager(new LinearLayoutManager(getContext()));
		rv.setAdapter(new StoryAdapter(createSampleStories(), this));
	}

	private List<StoryAdapter.Story> createSampleStories() {
		List<StoryAdapter.Story> list = new ArrayList<>();
		int smile = R.drawable.ic_face;
		list.add(new StoryAdapter.Story("Việc học", "Lúc bé, nghĩ học là... Lớn lên mới biết...", smile));
		list.add(new StoryAdapter.Story("Đi hai lần rồi", "Một câu chuyện vui...", smile));
		list.add(new StoryAdapter.Story("Cùng như nhau", "Nội dung truyện...", smile));
		return list;
	}

	@Override
	public void onStoryClick(StoryAdapter.Story item) {
		if (getActivity() instanceof MainActivity) {
			((MainActivity) getActivity()).gotoM003Screen(item.title, item.content);
		}
	}
}


