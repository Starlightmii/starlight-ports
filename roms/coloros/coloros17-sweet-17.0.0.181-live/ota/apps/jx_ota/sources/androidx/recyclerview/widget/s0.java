package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f2199a;

    static {
        int[] iArr = new int[RecyclerView$Adapter$StateRestorationPolicy.values().length];
        f2199a = iArr;
        try {
            iArr[RecyclerView$Adapter$StateRestorationPolicy.PREVENT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f2199a[RecyclerView$Adapter$StateRestorationPolicy.PREVENT_WHEN_EMPTY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
