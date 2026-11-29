package androidx.window.layout;

import androidx.core.view.n1;
import androidx.window.core.Bounds;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/layout/WindowMetrics;", "", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WindowMetrics {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bounds f2529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n1 f2530b;

    public WindowMetrics(Bounds bounds, n1 _windowInsetsCompat) {
        j.g(_windowInsetsCompat, "_windowInsetsCompat");
        this.f2529a = bounds;
        this.f2530b = _windowInsetsCompat;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!WindowMetrics.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        j.e(obj, "null cannot be cast to non-null type androidx.window.layout.WindowMetrics");
        WindowMetrics windowMetrics = (WindowMetrics) obj;
        return j.b(this.f2529a, windowMetrics.f2529a) && j.b(this.f2530b, windowMetrics.f2530b);
    }

    public final int hashCode() {
        return this.f2530b.hashCode() + (this.f2529a.hashCode() * 31);
    }

    public final String toString() {
        return "WindowMetrics( bounds=" + this.f2529a + ", windowInsetsCompat=" + this.f2530b + ')';
    }
}
