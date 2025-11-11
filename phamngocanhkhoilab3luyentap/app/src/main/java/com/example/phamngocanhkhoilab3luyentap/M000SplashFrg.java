package com.example.phamngocanhkhoilab3luyentap;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class M000SplashFrg extends Fragment {

	@Nullable
	@Override
	public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
		return inflater.inflate(R.layout.m000_frg_splash, container, false);
	}

	@Override
	public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
		super.onViewCreated(view, savedInstanceState);
		initViews();
	}

	private void initViews() {
		new Handler().postDelayed(this::gotoM001Screen, 2000);
	}

	private void gotoM001Screen() {
		if (getActivity() instanceof MainActivity) {
			((MainActivity) getActivity()).gotoM001Screen();
		}
	}
}


