package c8;

import com.oplus.anim.model.content.PolystarShape$Type;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f2835a;

    static {
        int[] iArr = new int[PolystarShape$Type.values().length];
        f2835a = iArr;
        try {
            iArr[PolystarShape$Type.STAR.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f2835a[PolystarShape$Type.POLYGON.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
