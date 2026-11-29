package androidx.constraintlayout.widget;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f1229a;

    static {
        int[] iArr = new int[ConstraintAttribute$AttributeType.values().length];
        f1229a = iArr;
        try {
            iArr[ConstraintAttribute$AttributeType.COLOR_TYPE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f1229a[ConstraintAttribute$AttributeType.COLOR_DRAWABLE_TYPE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f1229a[ConstraintAttribute$AttributeType.INT_TYPE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f1229a[ConstraintAttribute$AttributeType.FLOAT_TYPE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f1229a[ConstraintAttribute$AttributeType.STRING_TYPE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f1229a[ConstraintAttribute$AttributeType.BOOLEAN_TYPE.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f1229a[ConstraintAttribute$AttributeType.DIMENSION_TYPE.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
    }
}
