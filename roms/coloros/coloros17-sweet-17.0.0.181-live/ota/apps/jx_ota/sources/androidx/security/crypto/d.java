package androidx.security.crypto;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f2283a;

    static {
        int[] iArr = new int[MasterKey$KeyScheme.values().length];
        f2283a = iArr;
        try {
            iArr[MasterKey$KeyScheme.AES256_GCM.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
    }
}
