package androidx.window.layout;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.i;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/layout/WindowMetricsCalculatorCompat;", "Landroidx/window/layout/WindowMetricsCalculator;", "<init>", "()V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WindowMetricsCalculatorCompat implements WindowMetricsCalculator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WindowMetricsCalculatorCompat f2533b = new WindowMetricsCalculatorCompat();

    static {
        new ArrayList(new i(new Integer[]{1, 2, 4, 8, 16, 32, 64, 128}, true));
    }

    private WindowMetricsCalculatorCompat() {
    }
}
