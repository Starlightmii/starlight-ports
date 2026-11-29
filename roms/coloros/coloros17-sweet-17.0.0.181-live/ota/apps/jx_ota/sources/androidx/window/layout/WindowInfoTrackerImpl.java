package androidx.window.layout;

import ag.e;
import android.app.Activity;
import androidx.window.layout.adapter.WindowBackend;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.flow.f;
import kotlinx.coroutines.g0;
import kotlinx.coroutines.internal.l;
import kotlinx.coroutines.v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/layout/WindowInfoTrackerImpl;", "Landroidx/window/layout/WindowInfoTracker;", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WindowInfoTrackerImpl implements WindowInfoTracker {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WindowBackend f2527b;

    public WindowInfoTrackerImpl(WindowMetricsCalculatorCompat windowMetricsCalculator, WindowBackend windowBackend) {
        j.g(windowMetricsCalculator, "windowMetricsCalculator");
        this.f2527b = windowBackend;
    }

    public final f a(Activity activity) {
        j.g(activity, "activity");
        WindowInfoTrackerImpl$windowLayoutInfo$2 windowInfoTrackerImpl$windowLayoutInfo$2 = new WindowInfoTrackerImpl$windowLayoutInfo$2(this, activity, null);
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        kotlinx.coroutines.flow.b bVar = new kotlinx.coroutines.flow.b(windowInfoTrackerImpl$windowLayoutInfo$2, emptyCoroutineContext, -2, BufferOverflow.SUSPEND);
        e eVar = g0.f11138a;
        e1 e1Var = l.f11177a;
        if (e1Var.get(v.f11258b) == null) {
            return e1Var.equals(emptyCoroutineContext) ? bVar : kotlinx.coroutines.flow.internal.b.b(bVar, e1Var, 0, null, 6);
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + e1Var).toString());
    }
}
