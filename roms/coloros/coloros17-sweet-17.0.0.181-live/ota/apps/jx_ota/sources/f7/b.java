package f7;

import a8.e;
import c7.d;
import c7.k;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public sd.a f8860a;

    @Override // c7.d
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        sd.a aVar = this.f8860a;
        return e.l(((k) aVar.f13068b).a(), ((d) ((k) aVar.f13068b).f2753a).a(bArr, bArr2));
    }

    @Override // c7.d
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        sd.a aVar = this.f8860a;
        if (length > 5) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 5);
            byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, 5, bArr.length);
            Iterator it = aVar.a(bArrCopyOfRange).iterator();
            while (it.hasNext()) {
                try {
                    return ((d) ((k) it.next()).f2753a).b(bArrCopyOfRange2, bArr2);
                } catch (GeneralSecurityException e3) {
                    c.f8861a.info("ciphertext prefix matches a key, but cannot decrypt: " + e3.toString());
                }
            }
        }
        Iterator it2 = aVar.a(c7.c.f2744a).iterator();
        while (it2.hasNext()) {
            try {
                return ((d) ((k) it2.next()).f2753a).b(bArr, bArr2);
            } catch (GeneralSecurityException unused) {
            }
        }
        throw new GeneralSecurityException("decryption failed");
    }
}
