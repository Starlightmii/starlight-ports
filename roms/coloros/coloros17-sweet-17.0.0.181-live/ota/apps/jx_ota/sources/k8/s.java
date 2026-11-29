package k8;

import com.oplus.anim.model.layer.Layer$MatteType;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f10739a;

    static {
        int[] iArr = new int[Layer$MatteType.values().length];
        f10739a = iArr;
        try {
            iArr[Layer$MatteType.LUMA.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f10739a[Layer$MatteType.LUMA_INVERTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
