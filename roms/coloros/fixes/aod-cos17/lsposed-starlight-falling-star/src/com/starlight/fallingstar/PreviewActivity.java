package com.starlight.fallingstar;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

/**
 * Debug preview for the galaxy renderer. Not part of the AOD hook.
 * Launch: adb shell am start -n com.starlight.fallingstar/.PreviewActivity
 */
public class PreviewActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setShowWhenLocked(true);
        setTurnScreenOn(true);

        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(Color.BLACK);

        TextView clock = new TextView(this);
        clock.setText("21:41\nNov 6 Fri");
        clock.setTextColor(0xFFE6E6E6);
        clock.setTextSize(72f);
        clock.setGravity(Gravity.CENTER);
        clock.setIncludeFontPadding(false);
        root.addView(clock, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT));

        StarFieldView stars = new StarFieldView(this);
        root.addView(stars, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT));
        stars.setActive(true);

        setContentView(root);
    }
}
