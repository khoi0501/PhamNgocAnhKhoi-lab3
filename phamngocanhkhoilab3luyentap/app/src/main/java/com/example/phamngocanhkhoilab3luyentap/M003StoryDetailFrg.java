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

public class M003StoryDetailFrg extends Fragment {
	private static final String KEY_TITLE = "k_title";
	private static final String KEY_CONTENT = "k_content";

	public static M003StoryDetailFrg newInstance(String title, String content) {
		M003StoryDetailFrg frg = new M003StoryDetailFrg();
		Bundle b = new Bundle();
		b.putString(KEY_TITLE, title);
		b.putString(KEY_CONTENT, content);
		frg.setArguments(b);
		return frg;
	}

	@Override
	public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
		return inflater.inflate(R.layout.m003_frg_story_detail, container, false);
	}

	@Override
	public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
		super.onViewCreated(view, savedInstanceState);
		String ttl = getArguments() != null ? getArguments().getString(KEY_TITLE, "") : "";
		String content = getArguments() != null ? getArguments().getString(KEY_CONTENT, "") : "";

		TextView title = view.findViewById(R.id.tv_title);
		ImageView back = view.findViewById(R.id.iv_back);
		TextView tvContent = view.findViewById(R.id.tv_content);

		title.setText(ttl);
		tvContent.setText(content);
		back.setVisibility(View.VISIBLE);
		back.setOnClickListener(v -> requireActivity().onBackPressed());
	}
}


