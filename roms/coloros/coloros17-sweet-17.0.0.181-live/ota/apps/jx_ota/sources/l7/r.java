package l7;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a8.b f11392a = new a8.b(11);

    public static byte[] a(int i9) {
        byte[] bArr = new byte[i9];
        ((SecureRandom) f11392a.get()).nextBytes(bArr);
        return bArr;
    }
}
