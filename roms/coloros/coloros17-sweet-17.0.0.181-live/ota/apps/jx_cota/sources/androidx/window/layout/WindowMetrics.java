package androidx.window.layout;

import android.graphics.Rect;
import androidx.window.core.Bounds;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class WindowMetrics {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bounds f2434a;

    public WindowMetrics(Rect rect) {
        this.f2434a = new Bounds(rect);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !WindowMetrics.class.equals(obj.getClass())) {
            return false;
        }
        return i.a(this.f2434a, ((WindowMetrics) obj).f2434a);
    }

    public final int hashCode() {
        return this.f2434a.hashCode();
    }

    public final String toString() {
        return "WindowMetrics { bounds: " + this.f2434a.c() + " }";
    }
}
