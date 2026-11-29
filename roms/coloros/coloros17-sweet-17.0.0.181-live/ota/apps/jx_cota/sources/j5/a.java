package j5;

import android.media.SoundPool;
import android.util.Log;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f6457c;
    public static a d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile SoundPool f6459b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseIntArray f6458a = new SparseIntArray();

    static {
        f6457c = w4.a.f10032b || Log.isLoggable("COUIAsyncSoundUtil", 3);
    }
}
