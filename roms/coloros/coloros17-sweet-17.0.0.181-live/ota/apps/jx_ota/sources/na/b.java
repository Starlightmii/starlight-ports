package na;

import android.app.Application;
import android.content.Context;
import com.oplus.drs.base.ChannelMode;
import java.util.concurrent.atomic.AtomicBoolean;
import v8.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f11897a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile int f11898b = 0;
    public static volatile boolean c = false;
    public static volatile long d = 0;

    public static void a(Context context) {
        if (context != null && q8.a.c == ChannelMode.STANDALONE && f11897a.compareAndSet(false, true)) {
            Context applicationContext = context.getApplicationContext();
            if (!(applicationContext instanceof Application)) {
                d.k("StandaloneBgFlush", "registerIfNeeded failed: appCtx is not Application");
            } else {
                ((Application) applicationContext).registerActivityLifecycleCallbacks(new a((Application) applicationContext));
                d.j("StandaloneBgFlush", "StandaloneBackgroundFlushMonitor registered");
            }
        }
    }
}
