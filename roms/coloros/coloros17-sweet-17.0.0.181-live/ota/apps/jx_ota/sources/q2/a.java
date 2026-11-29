package q2;

import android.media.SoundPool;
import android.util.Log;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final boolean c;
    public static a d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile SoundPool f12624b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseIntArray f12623a = new SparseIntArray();

    static {
        c = e2.a.f8630b || Log.isLoggable("COUIAsyncSoundUtil", 3);
    }
}
