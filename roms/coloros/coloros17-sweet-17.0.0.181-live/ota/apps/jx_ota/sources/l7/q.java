package l7;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: loaded from: classes.dex */
public final class q implements c7.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i7.a f11390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11391b;

    public q(i7.a aVar, int i9) throws InvalidAlgorithmParameterException {
        this.f11390a = aVar;
        this.f11391b = i9;
        if (i9 < 10) {
            throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
        }
        aVar.a(i9, new byte[0]);
    }

    @Override // c7.j
    public final void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!a8.e.p(b(bArr2), bArr)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }

    @Override // c7.j
    public final byte[] b(byte[] bArr) {
        return this.f11390a.a(this.f11391b, bArr);
    }
}
