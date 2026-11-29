package androidx.window.layout;

import androidx.window.core.Bounds;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/layout/HardwareFoldingFeature;", "Landroidx/window/layout/FoldingFeature;", "Companion", "Type", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class HardwareFoldingFeature implements FoldingFeature {
    public static final Companion d = new Companion(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bounds f2518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f2519b;
    public final FoldingFeature.State c;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/layout/HardwareFoldingFeature$Companion;", "", "<init>", "()V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i9) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/window/layout/HardwareFoldingFeature$Type;", "", "Companion", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Type {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Companion f2520b = new Companion(0);
        public static final Type c = new Type("FOLD");
        public static final Type d = new Type("HINGE");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f2521a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/layout/HardwareFoldingFeature$Type$Companion;", "", "<init>", "()V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(int i9) {
                this();
            }

            public static Type a() {
                return Type.c;
            }

            public static Type b() {
                return Type.d;
            }

            private Companion() {
            }
        }

        public Type(String str) {
            this.f2521a = str;
        }

        /* JADX INFO: renamed from: toString, reason: from getter */
        public final String getF2521a() {
            return this.f2521a;
        }
    }

    public HardwareFoldingFeature(Bounds bounds, Type type, FoldingFeature.State state) {
        j.g(type, "type");
        j.g(state, "state");
        this.f2518a = bounds;
        this.f2519b = type;
        this.c = state;
        d.getClass();
        if (bounds.b() == 0 && bounds.a() == 0) {
            throw new IllegalArgumentException("Bounds must be non zero");
        }
        if (bounds.f2443a != 0 && bounds.f2444b != 0) {
            throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features");
        }
    }

    @Override // androidx.window.layout.FoldingFeature
    public final FoldingFeature.Orientation a() {
        Bounds bounds = this.f2518a;
        return bounds.b() > bounds.a() ? FoldingFeature.Orientation.c : FoldingFeature.Orientation.f2514b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!HardwareFoldingFeature.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        j.e(obj, "null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
        HardwareFoldingFeature hardwareFoldingFeature = (HardwareFoldingFeature) obj;
        return j.b(this.f2518a, hardwareFoldingFeature.f2518a) && j.b(this.f2519b, hardwareFoldingFeature.f2519b) && j.b(this.c, hardwareFoldingFeature.c);
    }

    @Override // androidx.window.layout.FoldingFeature
    /* JADX INFO: renamed from: getState, reason: from getter */
    public final FoldingFeature.State getC() {
        return this.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.f2519b.hashCode() + (this.f2518a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "HardwareFoldingFeature { " + this.f2518a + ", type=" + this.f2519b + ", state=" + this.c + " }";
    }
}
