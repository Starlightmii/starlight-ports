package androidx.slidingpanelayout.widget;

import androidx.window.layout.WindowInfoTrackerImpl;
import java.util.concurrent.Executor;
import ta.a1;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowInfoTrackerImpl f2137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f2138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a1 f2139c;
    public r7.b d;

    public e(WindowInfoTrackerImpl windowInfoTrackerImpl, Executor executor) {
        ka.i.e(executor, "executor");
        this.f2137a = windowInfoTrackerImpl;
        this.f2138b = executor;
    }
}
