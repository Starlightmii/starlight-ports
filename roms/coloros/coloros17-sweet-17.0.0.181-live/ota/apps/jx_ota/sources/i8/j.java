package i8;

import com.oplus.anim.model.DocumentData$Justification;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f9915a;

    static {
        int[] iArr = new int[DocumentData$Justification.values().length];
        f9915a = iArr;
        try {
            iArr[DocumentData$Justification.LEFT_ALIGN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f9915a[DocumentData$Justification.RIGHT_ALIGN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f9915a[DocumentData$Justification.CENTER.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
