package androidx.window.core;

import android.graphics.Rect;
import okio.a;

/* JADX INFO: loaded from: classes.dex */
public final class Bounds {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2318c;
    public final int d;

    public Bounds(Rect rect) {
        int i7 = rect.left;
        int i10 = rect.top;
        int i11 = rect.right;
        int i12 = rect.bottom;
        this.f2316a = i7;
        this.f2317b = i10;
        this.f2318c = i11;
        this.d = i12;
    }

    public final int a() {
        return this.d - this.f2317b;
    }

    public final int b() {
        return this.f2318c - this.f2316a;
    }

    public final Rect c() {
        return new Rect(this.f2316a, this.f2317b, this.f2318c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Bounds.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.window.core.Bounds");
        }
        Bounds bounds = (Bounds) obj;
        return this.f2316a == bounds.f2316a && this.f2317b == bounds.f2317b && this.f2318c == bounds.f2318c && this.d == bounds.d;
    }

    public final int hashCode() {
        return (((((this.f2316a * 31) + this.f2317b) * 31) + this.f2318c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Bounds { [");
        sb.append(this.f2316a);
        sb.append(',');
        sb.append(this.f2317b);
        sb.append(',');
        sb.append(this.f2318c);
        sb.append(',');
        return a.l(sb, this.d, "] }");
    }
}
