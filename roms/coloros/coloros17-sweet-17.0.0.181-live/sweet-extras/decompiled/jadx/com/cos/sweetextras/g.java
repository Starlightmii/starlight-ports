package com.cos.sweetextras;

import android.provider.Settings;
import android.widget.SeekBar;

/* JADX INFO: loaded from: classes.dex */
public final class g implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ SweetExtrasActivity a;

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
    }

    public g(SweetExtrasActivity sweetExtrasActivity) {
        this.a = sweetExtrasActivity;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        int i2 = i + 10;
        SweetExtrasActivity sweetExtrasActivity = this.a;
        sweetExtrasActivity.mExtraDimChip.setText(i2 + "%");
        if (!z || sweetExtrasActivity.mSuppressExtraDim) {
            return;
        }
        Settings.Secure.putInt(sweetExtrasActivity.getContentResolver(), "reduce_bright_colors_level", i2);
    }
}
