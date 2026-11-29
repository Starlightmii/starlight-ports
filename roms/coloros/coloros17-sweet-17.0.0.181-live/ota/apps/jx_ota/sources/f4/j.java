package f4;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f8812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f8813b;
    public final /* synthetic */ i c;

    public /* synthetic */ j(boolean z10, String str, i iVar) {
        this.f8812a = z10;
        this.f8813b = str;
        this.c = iVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        MessageDigest messageDigest;
        i iVar = this.c;
        boolean z10 = this.f8812a;
        String str = this.f8813b;
        String str2 = (z10 || !l.b(str, iVar, true, false).f8820a) ? "not allowed" : "debug cert rejected";
        int i9 = 0;
        while (true) {
            if (i9 >= 2) {
                messageDigest = null;
                break;
            }
            try {
                messageDigest = MessageDigest.getInstance("SHA-256");
                if (messageDigest != null) {
                    break;
                }
                i9++;
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        i4.l.d(messageDigest);
        byte[] bArrDigest = messageDigest.digest(iVar.f8811b);
        int length = bArrDigest.length;
        char[] cArr = new char[length + length];
        int i10 = 0;
        for (byte b4 : bArrDigest) {
            char[] cArr2 = r4.a.f12761a;
            cArr[i10] = cArr2[(b4 & 255) >>> 4];
            cArr[i10 + 1] = cArr2[b4 & 15];
            i10 += 2;
        }
        return str2 + ": pkg=" + str + ", sha256=" + new String(cArr) + ", atk=" + z10 + ", ver=12451000.false";
    }
}
