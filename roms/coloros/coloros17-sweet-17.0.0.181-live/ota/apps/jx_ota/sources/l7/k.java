package l7;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class k implements c7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f11379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c7.j f11380b;
    public final int c;

    public k(n nVar, c7.j jVar, int i9) {
        this.f11379a = nVar;
        this.f11380b = jVar;
        this.c = i9;
    }

    @Override // c7.a
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArrA = this.f11379a.a(bArr);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        return a8.e.l(bArrA, this.f11380b.b(a8.e.l(bArr2, bArrA, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8))));
    }

    @Override // c7.a
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i9 = this.c;
        if (length < i9) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length - i9);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, bArr.length - i9, bArr.length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        this.f11380b.a(bArrCopyOfRange2, a8.e.l(bArr2, bArrCopyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8)));
        return this.f11379a.b(bArrCopyOfRange);
    }
}
