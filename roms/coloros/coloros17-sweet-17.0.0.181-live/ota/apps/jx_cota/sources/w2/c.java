package w2;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteBuffer f9969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f9970c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f9968a = new byte[CpioConstants.C_IRUSR];
    public int d = 0;

    public final boolean a() {
        return this.f9970c.f9960b != 0;
    }

    public final b b() {
        byte[] bArr;
        if (this.f9969b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (a()) {
            return this.f9970c;
        }
        StringBuilder sb = new StringBuilder();
        for (int i7 = 0; i7 < 6; i7++) {
            sb.append((char) c());
        }
        if (sb.toString().startsWith("GIF")) {
            this.f9970c.f9963f = this.f9969b.getShort();
            this.f9970c.f9964g = this.f9969b.getShort();
            int iC = c();
            b bVar = this.f9970c;
            bVar.f9965h = (iC & 128) != 0;
            bVar.f9966i = (int) Math.pow(2.0d, (iC & 7) + 1);
            this.f9970c.j = c();
            b bVar2 = this.f9970c;
            c();
            bVar2.getClass();
            if (this.f9970c.f9965h && !a()) {
                b bVar3 = this.f9970c;
                bVar3.f9959a = e(bVar3.f9966i);
                b bVar4 = this.f9970c;
                bVar4.f9967k = bVar4.f9959a[bVar4.j];
            }
        } else {
            this.f9970c.f9960b = 1;
        }
        if (!a()) {
            boolean z10 = false;
            while (!z10 && !a() && this.f9970c.f9961c <= Integer.MAX_VALUE) {
                int iC2 = c();
                if (iC2 == 33) {
                    int iC3 = c();
                    if (iC3 == 1) {
                        f();
                    } else if (iC3 == 249) {
                        this.f9970c.d = new a();
                        c();
                        int iC4 = c();
                        a aVar = this.f9970c.d;
                        int i10 = (iC4 & 28) >> 2;
                        aVar.f9955g = i10;
                        if (i10 == 0) {
                            aVar.f9955g = 1;
                        }
                        aVar.f9954f = (iC4 & 1) != 0;
                        short s9 = this.f9969b.getShort();
                        if (s9 < 2) {
                            s9 = 10;
                        }
                        a aVar2 = this.f9970c.d;
                        aVar2.f9957i = s9 * 10;
                        aVar2.f9956h = c();
                        c();
                    } else if (iC3 == 254) {
                        f();
                    } else if (iC3 != 255) {
                        f();
                    } else {
                        d();
                        StringBuilder sb2 = new StringBuilder();
                        int i11 = 0;
                        while (true) {
                            bArr = this.f9968a;
                            if (i11 >= 11) {
                                break;
                            }
                            sb2.append((char) bArr[i11]);
                            i11++;
                        }
                        if (sb2.toString().equals("NETSCAPE2.0")) {
                            do {
                                d();
                                if (bArr[0] == 1) {
                                    byte b10 = bArr[1];
                                    byte b11 = bArr[2];
                                    this.f9970c.getClass();
                                }
                                if (this.d <= 0) {
                                    break;
                                }
                            } while (!a());
                        } else {
                            f();
                        }
                    }
                } else if (iC2 == 44) {
                    b bVar5 = this.f9970c;
                    if (bVar5.d == null) {
                        bVar5.d = new a();
                    }
                    bVar5.d.f9950a = this.f9969b.getShort();
                    this.f9970c.d.f9951b = this.f9969b.getShort();
                    this.f9970c.d.f9952c = this.f9969b.getShort();
                    this.f9970c.d.d = this.f9969b.getShort();
                    int iC5 = c();
                    boolean z11 = (iC5 & 128) != 0;
                    int iPow = (int) Math.pow(2.0d, (iC5 & 7) + 1);
                    a aVar3 = this.f9970c.d;
                    aVar3.f9953e = (iC5 & 64) != 0;
                    if (z11) {
                        aVar3.f9958k = e(iPow);
                    } else {
                        aVar3.f9958k = null;
                    }
                    this.f9970c.d.j = this.f9969b.position();
                    c();
                    f();
                    if (!a()) {
                        b bVar6 = this.f9970c;
                        bVar6.f9961c++;
                        bVar6.f9962e.add(bVar6.d);
                    }
                } else if (iC2 != 59) {
                    this.f9970c.f9960b = 1;
                } else {
                    z10 = true;
                }
            }
            b bVar7 = this.f9970c;
            if (bVar7.f9961c < 0) {
                bVar7.f9960b = 1;
            }
        }
        return this.f9970c;
    }

    public final int c() {
        try {
            return this.f9969b.get() & 255;
        } catch (Exception unused) {
            this.f9970c.f9960b = 1;
            return 0;
        }
    }

    public final void d() {
        int iC = c();
        this.d = iC;
        if (iC <= 0) {
            return;
        }
        int i7 = 0;
        int i10 = 0;
        while (true) {
            try {
                int i11 = this.d;
                if (i7 >= i11) {
                    return;
                }
                i10 = i11 - i7;
                this.f9969b.get(this.f9968a, i7, i10);
                i7 += i10;
            } catch (Exception e10) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    StringBuilder sbR = a0.c.r("Error Reading Block n: ", i7, i10, " count: ", " blockSize: ");
                    sbR.append(this.d);
                    Log.d("GifHeaderParser", sbR.toString(), e10);
                }
                this.f9970c.f9960b = 1;
                return;
            }
        }
    }

    public final int[] e(int i7) {
        byte[] bArr = new byte[i7 * 3];
        int[] iArr = null;
        try {
            this.f9969b.get(bArr);
            iArr = new int[CpioConstants.C_IRUSR];
            int i10 = 0;
            int i11 = 0;
            while (i10 < i7) {
                int i12 = bArr[i11] & 255;
                int i13 = i11 + 2;
                int i14 = bArr[i11 + 1] & 255;
                i11 += 3;
                int i15 = i10 + 1;
                iArr[i10] = (i14 << 8) | (i12 << 16) | (-16777216) | (bArr[i13] & 255);
                i10 = i15;
            }
            return iArr;
        } catch (BufferUnderflowException e10) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e10);
            }
            this.f9970c.f9960b = 1;
            return iArr;
        }
    }

    public final void f() {
        int iC;
        do {
            iC = c();
            this.f9969b.position(Math.min(this.f9969b.position() + iC, this.f9969b.limit()));
        } while (iC > 0);
    }
}
