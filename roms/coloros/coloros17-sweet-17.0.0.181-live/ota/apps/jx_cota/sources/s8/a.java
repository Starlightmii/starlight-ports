package s8;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadPoolExecutor f9099a;

    static {
        int iMax = Math.max(Runtime.getRuntime().availableProcessors(), 2);
        f9099a = new ThreadPoolExecutor(iMax, iMax, 1L, TimeUnit.SECONDS, new LinkedBlockingDeque());
        Looper mainLooper = Looper.getMainLooper();
        i.d(mainLooper, "getMainLooper(...)");
        new b().f9100a = new Handler(mainLooper);
    }
}
