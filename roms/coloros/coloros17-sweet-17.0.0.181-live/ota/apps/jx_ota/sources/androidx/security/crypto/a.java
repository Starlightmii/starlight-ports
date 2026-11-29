package androidx.security.crypto;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f2277a;

    static {
        int[] iArr = new int[EncryptedSharedPreferences$EncryptedType.values().length];
        f2277a = iArr;
        try {
            iArr[EncryptedSharedPreferences$EncryptedType.STRING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f2277a[EncryptedSharedPreferences$EncryptedType.INT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f2277a[EncryptedSharedPreferences$EncryptedType.LONG.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f2277a[EncryptedSharedPreferences$EncryptedType.FLOAT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f2277a[EncryptedSharedPreferences$EncryptedType.BOOLEAN.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f2277a[EncryptedSharedPreferences$EncryptedType.STRING_SET.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
