package androidx.window.embedding;

import androidx.window.core.SpecificationComputer;
import androidx.window.core.VerificationMode;
import kotlin.Metadata;
import kotlin.collections.k;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Landroidx/window/embedding/SplitAttributes;", "", "Builder", "Companion", "LayoutDirection", "SplitType", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SplitAttributes {
    public static final String c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SplitType f2492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LayoutDirection f2493b;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/embedding/SplitAttributes$Builder;", "", "<init>", "()V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SplitType f2494a = SplitType.f2500e;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public LayoutDirection f2495b = LayoutDirection.f2496b;

        public final SplitAttributes a() {
            return new SplitAttributes(this.f2494a, this.f2495b);
        }

        public final void b(LayoutDirection layoutDirection) {
            j.g(layoutDirection, "layoutDirection");
            this.f2495b = layoutDirection;
        }

        public final void c(SplitType type) {
            j.g(type, "type");
            this.f2494a = type;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Landroidx/window/embedding/SplitAttributes$Companion;", "", "()V", "TAG", "", "kotlin.jvm.PlatformType", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i9) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/window/embedding/SplitAttributes$LayoutDirection;", "", "Companion", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class LayoutDirection {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final LayoutDirection f2496b;
        public static final LayoutDirection c;
        public static final LayoutDirection d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final LayoutDirection f2497e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final LayoutDirection f2498f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f2499a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Landroidx/window/embedding/SplitAttributes$LayoutDirection$Companion;", "", "<init>", "()V", "Landroidx/window/embedding/SplitAttributes$LayoutDirection;", "BOTTOM_TO_TOP", "Landroidx/window/embedding/SplitAttributes$LayoutDirection;", "LEFT_TO_RIGHT", "LOCALE", "RIGHT_TO_LEFT", "TOP_TO_BOTTOM", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(int i9) {
                this();
            }

            private Companion() {
            }
        }

        static {
            new Companion(0);
            f2496b = new LayoutDirection("LOCALE");
            c = new LayoutDirection("LEFT_TO_RIGHT");
            d = new LayoutDirection("RIGHT_TO_LEFT");
            f2497e = new LayoutDirection("TOP_TO_BOTTOM");
            f2498f = new LayoutDirection("BOTTOM_TO_TOP");
        }

        public LayoutDirection(String str) {
            this.f2499a = str;
        }

        /* JADX INFO: renamed from: toString, reason: from getter */
        public final String getF2499a() {
            return this.f2499a;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/window/embedding/SplitAttributes$SplitType;", "", "Companion", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class SplitType {
        public static final Companion c = new Companion(0);
        public static final SplitType d = new SplitType("expandContainers", 0.0f);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final SplitType f2500e = Companion.b(0.5f);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final SplitType f2501f = new SplitType("hinge", -1.0f);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f2502a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f2503b;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Landroidx/window/embedding/SplitAttributes$SplitType$Companion;", "", "<init>", "()V", "Landroidx/window/embedding/SplitAttributes$SplitType;", "SPLIT_TYPE_EQUAL", "Landroidx/window/embedding/SplitAttributes$SplitType;", "SPLIT_TYPE_EXPAND", "SPLIT_TYPE_HINGE", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(int i9) {
                this();
            }

            public static SplitType a(float f3) {
                SplitType splitType = SplitType.d;
                return f3 == splitType.f2503b ? splitType : b(f3);
            }

            public static SplitType b(final float f3) {
                SpecificationComputer.Companion companion = SpecificationComputer.f2458a;
                Float fValueOf = Float.valueOf(f3);
                String TAG = SplitAttributes.c;
                j.f(TAG, "TAG");
                Object objA = SpecificationComputer.Companion.a(companion, fValueOf, TAG, VerificationMode.STRICT).c("Ratio must be in range (0.0, 1.0). Use SplitType.expandContainers() instead of 0 or 1.", new sf.b() { // from class: androidx.window.embedding.SplitAttributes$SplitType$Companion$ratio$checkedRatio$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // sf.b
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return invoke(((Number) obj).floatValue());
                    }

                    public final Boolean invoke(float f10) {
                        double d = f3;
                        return Boolean.valueOf(0.0d <= d && d <= 1.0d && !k.J(new Float[]{Float.valueOf(0.0f), Float.valueOf(1.0f)}, Float.valueOf(f3)));
                    }
                }).a();
                j.d(objA);
                float fFloatValue = ((Number) objA).floatValue();
                return new SplitType("ratio:" + fFloatValue, fFloatValue);
            }

            private Companion() {
            }
        }

        public SplitType(String description, float f3) {
            j.g(description, "description");
            this.f2502a = description;
            this.f2503b = f3;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SplitType)) {
                return false;
            }
            SplitType splitType = (SplitType) obj;
            return this.f2503b == splitType.f2503b && j.b(this.f2502a, splitType.f2502a);
        }

        public final int hashCode() {
            return (Float.hashCode(this.f2503b) * 31) + this.f2502a.hashCode();
        }

        /* JADX INFO: renamed from: toString, reason: from getter */
        public final String getF2502a() {
            return this.f2502a;
        }
    }

    static {
        new Companion(0);
        c = "SplitAttributes";
    }

    public SplitAttributes(SplitType splitType, LayoutDirection layoutDirection) {
        j.g(splitType, "splitType");
        j.g(layoutDirection, "layoutDirection");
        this.f2492a = splitType;
        this.f2493b = layoutDirection;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SplitAttributes)) {
            return false;
        }
        SplitAttributes splitAttributes = (SplitAttributes) obj;
        return j.b(this.f2492a, splitAttributes.f2492a) && j.b(this.f2493b, splitAttributes.f2493b);
    }

    public final int hashCode() {
        return this.f2493b.hashCode() + (this.f2492a.hashCode() * 31);
    }

    public final String toString() {
        return "SplitAttributes:{splitType=" + this.f2492a + ", layoutDir=" + this.f2493b + " }";
    }

    public SplitAttributes() {
        this(SplitType.f2500e, LayoutDirection.f2496b);
    }
}
