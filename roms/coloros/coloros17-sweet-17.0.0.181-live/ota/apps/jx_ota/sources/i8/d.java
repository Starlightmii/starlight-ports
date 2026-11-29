package i8;

import com.oplus.anim.model.layer.Layer$MatteType;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f9893a;

    static {
        int[] iArr = new int[Layer$MatteType.values().length];
        f9893a = iArr;
        try {
            iArr[Layer$MatteType.ADD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f9893a[Layer$MatteType.INVERT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
