package y0;

import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new g9.d(1, runnable));
    }
}
