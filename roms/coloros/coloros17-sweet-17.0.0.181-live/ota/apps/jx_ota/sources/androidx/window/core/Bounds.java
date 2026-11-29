package androidx.window.core;

import android.graphics.Rect;
import androidx.view.e;
import dc.a;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/core/Bounds;", "", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Bounds {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2444b;
    public final int c;
    public final int d;

    public Bounds(int i9, int i10, int i11, int i12) {
        this.f2443a = i9;
        this.f2444b = i10;
        this.c = i11;
        this.d = i12;
        if (i9 > i11) {
            throw new IllegalArgumentException(e.g(i9, "Left must be less than or equal to right, left: ", i11, ", right: ").toString());
        }
        if (i10 > i12) {
            throw new IllegalArgumentException(e.g(i10, "top must be less than or equal to bottom, top: ", i12, ", bottom: ").toString());
        }
    }

    public final int a() {
        return this.d - this.f2444b;
    }

    public final int b() {
        return this.c - this.f2443a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Bounds.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        j.e(obj, "null cannot be cast to non-null type androidx.window.core.Bounds");
        Bounds bounds = (Bounds) obj;
        return this.f2443a == bounds.f2443a && this.f2444b == bounds.f2444b && this.c == bounds.c && this.d == bounds.d;
    }

    public final int hashCode() {
        return (((((this.f2443a * 31) + this.f2444b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Bounds { [");
        sb2.append(this.f2443a);
        sb2.append(',');
        sb2.append(this.f2444b);
        sb2.append(',');
        sb2.append(this.c);
        sb2.append(',');
        return a.h(sb2, this.d, "] }");
    }

    public Bounds(Rect rect) {
        this(rect.left, rect.top, rect.right, rect.bottom);
    }
}
