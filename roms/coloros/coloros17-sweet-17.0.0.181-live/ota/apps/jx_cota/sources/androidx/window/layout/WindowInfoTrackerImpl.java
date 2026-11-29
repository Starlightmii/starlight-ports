package androidx.window.layout;

import android.app.Activity;
import ka.i;
import n1.d;

/* JADX INFO: loaded from: classes.dex */
public final class WindowInfoTrackerImpl implements WindowInfoTracker {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WindowBackend f2427b;

    public static final class Companion {
        public /* synthetic */ Companion(int i7) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public WindowInfoTrackerImpl(WindowMetricsCalculatorCompat windowMetricsCalculatorCompat, WindowBackend windowBackend) {
        i.e(windowMetricsCalculatorCompat, "windowMetricsCalculator");
        this.f2427b = windowBackend;
    }

    public final d a(Activity activity) {
        return new d(12, new WindowInfoTrackerImpl$windowLayoutInfo$1(this, activity, null));
    }
}
