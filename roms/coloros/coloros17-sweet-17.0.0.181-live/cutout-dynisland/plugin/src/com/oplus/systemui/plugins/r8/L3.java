package com.oplus.systemui.plugins.r8;

import android.media.SoundPool;
import android.util.Log;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes2.dex */
public final class L3 {
    public static final boolean c;
    public static L3 d;
    public volatile SoundPool b = null;
    public final SparseIntArray a = new SparseIntArray();

    static {
        c = AbstractC0586u4.a || Log.isLoggable("COUIAsyncSoundUtil", 3);
    }
}
