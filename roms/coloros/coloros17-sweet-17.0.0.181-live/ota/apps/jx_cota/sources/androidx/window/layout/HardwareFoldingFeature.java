package androidx.window.layout;

import android.graphics.Rect;
import androidx.window.core.Bounds;
import com.heytap.mcssdk.constant.b;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class HardwareFoldingFeature implements FoldingFeature {
    public static final Companion d = new Companion(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bounds f2378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f2379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FoldingFeature.State f2380c;

    public static final class Companion {
        public /* synthetic */ Companion(int i7) {
            this();
        }

        private Companion() {
        }
    }

    public static final class Type {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Companion f2381b = new Companion(0);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Type f2382c = new Type("FOLD");
        public static final Type d = new Type("HINGE");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f2383a;

        public static final class Companion {
            public /* synthetic */ Companion(int i7) {
                this();
            }

            private Companion() {
            }
        }

        public Type(String str) {
            this.f2383a = str;
        }

        public final String toString() {
            return this.f2383a;
        }
    }

    public HardwareFoldingFeature(Bounds bounds, Type type, FoldingFeature.State state) {
        i.e(type, b.f5034b);
        i.e(state, "state");
        this.f2378a = bounds;
        this.f2379b = type;
        this.f2380c = state;
        d.getClass();
        if (bounds.b() == 0 && bounds.a() == 0) {
            throw new IllegalArgumentException("Bounds must be non zero");
        }
        if (bounds.f2316a != 0 && bounds.f2317b != 0) {
            throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features");
        }
    }

    @Override // androidx.window.layout.FoldingFeature
    public final FoldingFeature.Orientation a() {
        Bounds bounds = this.f2378a;
        return bounds.b() > bounds.a() ? FoldingFeature.Orientation.f2373c : FoldingFeature.Orientation.f2372b;
    }

    @Override // androidx.window.layout.DisplayFeature
    public final Rect b() {
        return this.f2378a.c();
    }

    @Override // androidx.window.layout.FoldingFeature
    public final boolean c() {
        Type.Companion companion = Type.f2381b;
        companion.getClass();
        Type type = Type.d;
        Type type2 = this.f2379b;
        if (i.a(type2, type)) {
            return true;
        }
        companion.getClass();
        if (i.a(type2, Type.f2382c)) {
            return i.a(this.f2380c, FoldingFeature.State.f2376c);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!HardwareFoldingFeature.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
        }
        HardwareFoldingFeature hardwareFoldingFeature = (HardwareFoldingFeature) obj;
        return i.a(this.f2378a, hardwareFoldingFeature.f2378a) && i.a(this.f2379b, hardwareFoldingFeature.f2379b) && i.a(this.f2380c, hardwareFoldingFeature.f2380c);
    }

    @Override // androidx.window.layout.FoldingFeature
    public final FoldingFeature.State getState() {
        return this.f2380c;
    }

    public final int hashCode() {
        return this.f2380c.hashCode() + ((this.f2379b.hashCode() + (this.f2378a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "HardwareFoldingFeature { " + this.f2378a + ", type=" + this.f2379b + ", state=" + this.f2380c + " }";
    }
}
