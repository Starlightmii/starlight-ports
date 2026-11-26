package com.starlight.torch;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;

public class LevelActivity extends Activity {
    private SeekBar seekBar;
    private TextView valueView;
    private int lastWritten = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TorchTile.ensureTileSpec(this);
        setFinishOnTouchOutside(true);
        int pad = (int) (24 * getResources().getDisplayMetrics().density);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(pad, pad, pad, pad);

        TextView title = new TextView(this);
        title.setText(R.string.level_title);
        title.setTextSize(18);
        root.addView(title);

        valueView = new TextView(this);
        valueView.setTextSize(14);
        valueView.setPadding(0, pad / 2, 0, pad / 2);
        root.addView(valueView);

        seekBar = new SeekBar(this);
        seekBar.setMax(TorchTile.MAX_LEVEL);
        seekBar.setMin(1);
        seekBar.setProgress(TorchTile.getLevel(this));
        lastWritten = seekBar.getProgress();
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar sb, int progress, boolean fromUser) {
                if (progress < 1) progress = 1;
                updateLabel(progress);
                if (Math.abs(progress - lastWritten) >= 5) {
                    lastWritten = progress;
                    TorchTile.setLevel(LevelActivity.this, progress);
                    TorchTile.setOn(LevelActivity.this, true);
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar sb) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar sb) {
                int progress = sb.getProgress();
                if (progress < 1) progress = 1;
                lastWritten = progress;
                TorchTile.setLevel(LevelActivity.this, progress);
                TorchTile.setOn(LevelActivity.this, true);
            }
        });
        root.addView(seekBar, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        Button off = new Button(this);
        off.setText(R.string.turn_off);
        off.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                TorchTile.setOn(LevelActivity.this, false);
                finish();
            }
        });
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.gravity = Gravity.END;
        lp.topMargin = pad / 2;
        root.addView(off, lp);

        setContentView(root);
        TorchTile.setOn(this, true);
        updateLabel(seekBar.getProgress());
    }

    private void updateLabel(int level) {
        valueView.setText(getString(R.string.level_value, level * 100 / TorchTile.MAX_LEVEL));
    }
}
