package l7;

import com.allawn.cryptography.util.cbor.CborTagType;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: loaded from: classes.dex */
public abstract class i implements n {
    public static final int[] c = k(new byte[]{101, 120, 112, 97, 110, 100, 32, 51, 50, 45, 98, 121, 116, 101, 32, 107});

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f11375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11376b;

    public i(byte[] bArr, int i9) throws InvalidKeyException {
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.f11375a = k(bArr);
        this.f11376b = i9;
    }

    public static void i(int i9, int i10, int i11, int i12, int[] iArr) {
        int i13 = iArr[i9] + iArr[i10];
        iArr[i9] = i13;
        int i14 = i13 ^ iArr[i12];
        int i15 = (i14 >>> (-16)) | (i14 << 16);
        iArr[i12] = i15;
        int i16 = iArr[i11] + i15;
        iArr[i11] = i16;
        int i17 = iArr[i10] ^ i16;
        int i18 = (i17 >>> (-12)) | (i17 << 12);
        iArr[i10] = i18;
        int i19 = iArr[i9] + i18;
        iArr[i9] = i19;
        int i20 = iArr[i12] ^ i19;
        int i21 = (i20 >>> (-8)) | (i20 << 8);
        iArr[i12] = i21;
        int i22 = iArr[i11] + i21;
        iArr[i11] = i22;
        int i23 = iArr[i10] ^ i22;
        iArr[i10] = (i23 >>> (-7)) | (i23 << 7);
    }

    public static void j(int[] iArr) {
        for (int i9 = 0; i9 < 10; i9++) {
            i(0, 4, 8, 12, iArr);
            i(1, 5, 9, 13, iArr);
            i(2, 6, 10, 14, iArr);
            i(3, 7, 11, 15, iArr);
            i(0, 5, 10, 15, iArr);
            i(1, 6, 11, 12, iArr);
            i(2, 7, 8, 13, iArr);
            i(3, 4, 9, 14, iArr);
        }
    }

    public static int[] k(byte[] bArr) {
        IntBuffer intBufferAsIntBuffer = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] iArr = new int[intBufferAsIntBuffer.remaining()];
        intBufferAsIntBuffer.get(iArr);
        return iArr;
    }

    @Override // l7.n
    public final byte[] a(byte[] bArr) throws GeneralSecurityException {
        if (bArr.length > CborTagType.MAX_VALUE - g()) {
            throw new GeneralSecurityException("plaintext too long");
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(g() + bArr.length);
        f(byteBufferAllocate, bArr);
        return byteBufferAllocate.array();
    }

    @Override // l7.n
    public final byte[] b(byte[] bArr) {
        return e(ByteBuffer.wrap(bArr));
    }

    public final ByteBuffer c(int i9, byte[] bArr) {
        int[] iArrD = d(k(bArr), i9);
        int[] iArr = (int[]) iArrD.clone();
        j(iArr);
        for (int i10 = 0; i10 < iArrD.length; i10++) {
            iArrD[i10] = iArrD[i10] + iArr[i10];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrD, 0, 16);
        return byteBufferOrder;
    }

    public abstract int[] d(int[] iArr, int i9);

    public final byte[] e(ByteBuffer byteBuffer) throws GeneralSecurityException {
        if (byteBuffer.remaining() < g()) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArr = new byte[g()];
        byteBuffer.get(bArr);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        h(bArr, byteBufferAllocate, byteBuffer);
        return byteBufferAllocate.array();
    }

    public final void f(ByteBuffer byteBuffer, byte[] bArr) {
        if (byteBuffer.remaining() - g() < bArr.length) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        byte[] bArrA = r.a(g());
        byteBuffer.put(bArrA);
        h(bArrA, byteBuffer, ByteBuffer.wrap(bArr));
    }

    public abstract int g();

    public final void h(byte[] bArr, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        int iRemaining = byteBuffer2.remaining();
        int i9 = iRemaining / 64;
        int i10 = i9 + 1;
        for (int i11 = 0; i11 < i10; i11++) {
            ByteBuffer byteBufferC = c(this.f11376b + i11, bArr);
            if (i11 == i9) {
                a8.e.S(byteBuffer, byteBuffer2, byteBufferC, iRemaining % 64);
            } else {
                a8.e.S(byteBuffer, byteBuffer2, byteBufferC, 64);
            }
        }
    }
}
