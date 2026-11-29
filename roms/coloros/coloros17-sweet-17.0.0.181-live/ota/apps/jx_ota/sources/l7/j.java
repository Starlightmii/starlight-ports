package l7;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import javax.crypto.AEADBadTagException;

/* JADX INFO: loaded from: classes.dex */
public final class j implements c7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f11377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f11378b;
    public final /* synthetic */ int c;

    public j(byte[] bArr, int i9) {
        this.c = i9;
        this.f11377a = d(1, bArr);
        this.f11378b = d(0, bArr);
    }

    public static byte[] c(ByteBuffer byteBuffer, byte[] bArr) {
        int length = bArr.length % 16 == 0 ? bArr.length : (bArr.length + 16) - (bArr.length % 16);
        int iRemaining = byteBuffer.remaining();
        int i9 = iRemaining % 16;
        int i10 = (i9 == 0 ? iRemaining : (iRemaining + 16) - i9) + length;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i10 + 16).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.put(bArr);
        byteBufferOrder.position(length);
        byteBufferOrder.put(byteBuffer);
        byteBufferOrder.position(i10);
        byteBufferOrder.putLong(bArr.length);
        byteBufferOrder.putLong(iRemaining);
        return byteBufferOrder.array();
    }

    @Override // c7.a
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        i iVar = this.f11377a;
        if (length > 2147483631 - iVar.g()) {
            throw new GeneralSecurityException("plaintext too long");
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iVar.g() + bArr.length + 16);
        if (byteBufferAllocate.remaining() < iVar.g() + bArr.length + 16) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        int iPosition = byteBufferAllocate.position();
        iVar.f(byteBufferAllocate, bArr);
        byteBufferAllocate.position(iPosition);
        byte[] bArr3 = new byte[iVar.g()];
        byteBufferAllocate.get(bArr3);
        byteBufferAllocate.limit(byteBufferAllocate.limit() - 16);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        ByteBuffer byteBufferC = this.f11378b.c(0, bArr3);
        byte[] bArr4 = new byte[32];
        byteBufferC.get(bArr4);
        byte[] bArrF = hg.k.f(bArr4, c(byteBufferAllocate, bArr2));
        byteBufferAllocate.limit(byteBufferAllocate.limit() + 16);
        byteBufferAllocate.put(bArrF);
        return byteBufferAllocate.array();
    }

    @Override // c7.a
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        int iRemaining = byteBufferWrap.remaining();
        i iVar = this.f11377a;
        if (iRemaining < iVar.g() + 16) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        int iPosition = byteBufferWrap.position();
        byte[] bArr3 = new byte[16];
        byteBufferWrap.position(byteBufferWrap.limit() - 16);
        byteBufferWrap.get(bArr3);
        byteBufferWrap.position(iPosition);
        byteBufferWrap.limit(byteBufferWrap.limit() - 16);
        byte[] bArr4 = new byte[iVar.g()];
        byteBufferWrap.get(bArr4);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        try {
            ByteBuffer byteBufferC = this.f11378b.c(0, bArr4);
            byte[] bArr5 = new byte[32];
            byteBufferC.get(bArr5);
            if (!a8.e.p(hg.k.f(bArr5, c(byteBufferWrap, bArr2)), bArr3)) {
                throw new GeneralSecurityException("invalid MAC");
            }
            byteBufferWrap.position(iPosition);
            return iVar.e(byteBufferWrap);
        } catch (GeneralSecurityException e3) {
            throw new AEADBadTagException(e3.toString());
        }
    }

    public final i d(int i9, byte[] bArr) {
        switch (this.c) {
            case 0:
                return new h(bArr, i9);
            default:
                return new t(bArr, i9);
        }
    }
}
