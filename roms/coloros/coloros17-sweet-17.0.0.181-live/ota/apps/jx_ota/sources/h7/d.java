package h7;

import c7.j;
import c7.k;
import com.google.crypto.tink.proto.OutputPrefixType;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final sd.a f9505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f9506b = {0};

    public d(sd.a aVar) {
        this.f9505a = aVar;
    }

    @Override // c7.j
    public final void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length <= 5) {
            throw new GeneralSecurityException("tag too short");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
        sd.a aVar = this.f9505a;
        for (k kVar : aVar.a(bArrCopyOf)) {
            try {
                boolean zEquals = kVar.d.equals(OutputPrefixType.LEGACY);
                Object obj = kVar.f2753a;
                if (zEquals) {
                    ((j) obj).a(bArrCopyOfRange, a8.e.l(bArr2, this.f9506b));
                    return;
                } else {
                    ((j) obj).a(bArrCopyOfRange, bArr2);
                    return;
                }
            } catch (GeneralSecurityException e3) {
                e.f9507a.info("tag prefix matches a key, but cannot verify: " + e3);
            }
        }
        Iterator it = aVar.a(c7.c.f2744a).iterator();
        while (it.hasNext()) {
            try {
                ((j) ((k) it.next()).f2753a).a(bArr, bArr2);
                return;
            } catch (GeneralSecurityException unused) {
            }
        }
        throw new GeneralSecurityException("invalid MAC");
    }

    @Override // c7.j
    public final byte[] b(byte[] bArr) {
        sd.a aVar = this.f9505a;
        return ((k) aVar.f13068b).d.equals(OutputPrefixType.LEGACY) ? a8.e.l(((k) aVar.f13068b).a(), ((j) ((k) aVar.f13068b).f2753a).b(a8.e.l(bArr, this.f9506b))) : a8.e.l(((k) aVar.f13068b).a(), ((j) ((k) aVar.f13068b).f2753a).b(bArr));
    }
}
