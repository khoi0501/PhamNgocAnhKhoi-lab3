package com.example.phamngocanhkhoilab3luyentap;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

public class MainActivity extends AppCompatActivity {
	private String topicName;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_main);
		showFrg(new M000SplashFrg(), false);
	}

	private void showFrg(Fragment frg, boolean addToBackStack) {
		androidx.fragment.app.FragmentTransaction tx = getSupportFragmentManager()
			.beginTransaction()
			.replace(R.id.ln_main, frg, null);
		if (addToBackStack) {
			tx.addToBackStack(null);
		}
		tx.commit();
	}

	public void gotoM001Screen() {
		showFrg(new M001TopicsFrg(), false);
	}

	public void gotoM002Screen(String topicName) {
		this.topicName = topicName;
		showFrg(M002StoriesFrg.newInstance(topicName), true);
	}

	public void gotoM003Screen(String storyTitle, String storyContent) {
		showFrg(M003StoryDetailFrg.newInstance(storyTitle, storyContent), true);
	}
}


