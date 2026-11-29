package ff;

import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f8947b;
    public byte[] c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f8948e;

    public e(f fVar, long j2, int i9, byte[] bArr) throws IOException {
        this.f8948e = fVar;
        this.f8946a = j2;
        int length = (bArr != null ? bArr.length : 0) + i9;
        byte[] bArr2 = new byte[length];
        this.f8947b = bArr2;
        fVar.getClass();
        long j3 = (j2 - 1) * ((long) 4096);
        if (j2 > 0) {
            RandomAccessFile randomAccessFile = fVar.f8950b;
            randomAccessFile.seek(j3);
            if (randomAccessFile.read(bArr2, 0, i9) != i9) {
                throw new IllegalStateException("Count of requested bytes and actually read bytes don't match");
            }
        }
        if (bArr != null) {
            System.arraycopy(bArr, 0, bArr2, i9, bArr.length);
        }
        this.d = length - 1;
        this.c = null;
    }

    public static String a(e eVar) {
        f fVar;
        String str;
        byte[] bArr;
        int length;
        boolean z10 = eVar.f8946a == 1;
        int i9 = eVar.d;
        while (true) {
            fVar = eVar.f8948e;
            if (i9 > -1) {
                byte[] bArr2 = eVar.f8947b;
                if (z10 || i9 >= fVar.f8951e) {
                    byte[][] bArr3 = fVar.d;
                    int length2 = bArr3.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length2) {
                            length = 0;
                            break;
                        }
                        byte[] bArr4 = bArr3[i10];
                        boolean z11 = true;
                        for (int length3 = bArr4.length - 1; length3 >= 0; length3--) {
                            int length4 = (i9 + length3) - (bArr4.length - 1);
                            z11 &= length4 >= 0 && bArr2[length4] == bArr4[length3];
                        }
                        if (z11) {
                            length = bArr4.length;
                            break;
                        }
                        i10++;
                    }
                    if (length > 0) {
                        int i11 = i9 + 1;
                        int i12 = (eVar.d - i11) + 1;
                        if (i12 < 0) {
                            throw new IllegalStateException(androidx.view.e.f(i12, "Unexpected negative line length="));
                        }
                        byte[] bArr5 = new byte[i12];
                        System.arraycopy(bArr2, i11, bArr5, 0, i12);
                        str = new String(bArr5, fVar.f8949a.name());
                        eVar.d = i9 - length;
                        break;
                    }
                    i9 -= fVar.f8952f;
                    if (i9 < 0) {
                        int i13 = eVar.d + 1;
                        if (i13 > 0) {
                            byte[] bArr6 = new byte[i13];
                            eVar.c = bArr6;
                            System.arraycopy(bArr2, 0, bArr6, 0, i13);
                        } else {
                            eVar.c = null;
                        }
                        eVar.d = -1;
                    }
                } else {
                    int i14 = eVar.d + 1;
                    if (i14 > 0) {
                        byte[] bArr7 = new byte[i14];
                        eVar.c = bArr7;
                        System.arraycopy(bArr2, 0, bArr7, 0, i14);
                    } else {
                        eVar.c = null;
                    }
                    eVar.d = -1;
                }
            }
            str = null;
            break;
        }
        if (!z10 || (bArr = eVar.c) == null) {
            return str;
        }
        String str2 = new String(bArr, fVar.f8949a.name());
        eVar.c = null;
        return str2;
    }
}
