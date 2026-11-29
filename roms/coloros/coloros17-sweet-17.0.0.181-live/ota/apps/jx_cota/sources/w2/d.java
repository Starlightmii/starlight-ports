package w2;

import a3.g;
import android.graphics.Bitmap;
import android.util.Log;
import com.heytap.mcssdk.constant.MessageConstant;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f9971a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q8.b f9973c;
    public ByteBuffer d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f9974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public short[] f9975f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f9976g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f9977h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte[] f9978i;
    public final int[] j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9979k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f9980l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Bitmap f9981m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f9982n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f9983o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f9984p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f9985q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f9986r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Boolean f9987s;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f9972b = new int[CpioConstants.C_IRUSR];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Bitmap.Config f9988t = Bitmap.Config.ARGB_8888;

    public d(q8.b bVar, b bVar2, ByteBuffer byteBuffer, int i7) {
        this.f9973c = bVar;
        this.f9980l = new b();
        synchronized (this) {
            try {
                if (i7 <= 0) {
                    throw new IllegalArgumentException("Sample size must be >=0, not: " + i7);
                }
                int iHighestOneBit = Integer.highestOneBit(i7);
                int i10 = 0;
                this.f9983o = 0;
                this.f9980l = bVar2;
                this.f9979k = -1;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                this.d = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                this.d.order(ByteOrder.LITTLE_ENDIAN);
                this.f9982n = false;
                ArrayList arrayList = bVar2.f9962e;
                int size = arrayList.size();
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    if (((a) obj).f9955g == 3) {
                        this.f9982n = true;
                        break;
                    }
                }
                this.f9984p = iHighestOneBit;
                int i11 = bVar2.f9963f;
                this.f9986r = i11 / iHighestOneBit;
                int i12 = bVar2.f9964g;
                this.f9985q = i12 / iHighestOneBit;
                int i13 = i11 * i12;
                g gVar = (g) this.f9973c.f8474c;
                this.f9978i = gVar == null ? new byte[i13] : (byte[]) gVar.c(i13, byte[].class);
                q8.b bVar3 = this.f9973c;
                int i14 = this.f9986r * this.f9985q;
                g gVar2 = (g) bVar3.f8474c;
                this.j = gVar2 == null ? new int[i14] : (int[]) gVar2.c(i14, int[].class);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Bitmap a() {
        Boolean bool = this.f9987s;
        Bitmap bitmapG = ((a3.b) this.f9973c.f8473b).g(this.f9986r, this.f9985q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f9988t);
        bitmapG.setHasAlpha(true);
        return bitmapG;
    }

    public final synchronized Bitmap b() {
        try {
            if (this.f9980l.f9961c <= 0 || this.f9979k < 0) {
                if (Log.isLoggable("d", 3)) {
                    Log.d("d", "Unable to decode frame, frameCount=" + this.f9980l.f9961c + ", framePointer=" + this.f9979k);
                }
                this.f9983o = 1;
            }
            int i7 = this.f9983o;
            if (i7 != 1 && i7 != 2) {
                this.f9983o = 0;
                if (this.f9974e == null) {
                    g gVar = (g) this.f9973c.f8474c;
                    this.f9974e = gVar == null ? new byte[255] : (byte[]) gVar.c(255, byte[].class);
                }
                a aVar = (a) this.f9980l.f9962e.get(this.f9979k);
                int i10 = this.f9979k - 1;
                a aVar2 = i10 >= 0 ? (a) this.f9980l.f9962e.get(i10) : null;
                int[] iArr = aVar.f9958k;
                if (iArr == null) {
                    iArr = this.f9980l.f9959a;
                }
                this.f9971a = iArr;
                if (iArr == null) {
                    if (Log.isLoggable("d", 3)) {
                        Log.d("d", "No valid color table found for frame #" + this.f9979k);
                    }
                    this.f9983o = 1;
                    return null;
                }
                if (aVar.f9954f) {
                    System.arraycopy(iArr, 0, this.f9972b, 0, iArr.length);
                    int[] iArr2 = this.f9972b;
                    this.f9971a = iArr2;
                    iArr2[aVar.f9956h] = 0;
                    if (aVar.f9955g == 2 && this.f9979k == 0) {
                        this.f9987s = Boolean.TRUE;
                    }
                }
                return d(aVar, aVar2);
            }
            if (Log.isLoggable("d", 3)) {
                Log.d("d", "Unable to decode frame, status=" + this.f9983o);
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.f9988t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v19, types: [short] */
    /* JADX WARN: Type inference failed for: r6v21 */
    public final Bitmap d(a aVar, a aVar2) {
        byte b10;
        int i7;
        int i10;
        int i11;
        int[] iArr;
        int i12;
        int i13;
        short s9;
        int i14;
        Bitmap bitmap;
        int i15;
        int[] iArr2 = this.j;
        q8.b bVar = this.f9973c;
        byte b11 = 0;
        if (aVar2 == null) {
            Bitmap bitmap2 = this.f9981m;
            if (bitmap2 != null) {
                ((a3.b) bVar.f8473b).i(bitmap2);
            }
            this.f9981m = null;
            Arrays.fill(iArr2, 0);
        }
        if (aVar2 != null && aVar2.f9955g == 3 && this.f9981m == null) {
            Arrays.fill(iArr2, 0);
        }
        if (aVar2 != null && (i14 = aVar2.f9955g) > 0) {
            if (i14 == 2) {
                if (aVar.f9954f) {
                    i15 = 0;
                } else {
                    b bVar2 = this.f9980l;
                    i15 = bVar2.f9967k;
                    if (aVar.f9958k != null && bVar2.j == aVar.f9956h) {
                        i15 = 0;
                    }
                }
                int i16 = aVar2.d;
                int i17 = this.f9984p;
                int i18 = i16 / i17;
                int i19 = aVar2.f9951b / i17;
                int i20 = aVar2.f9952c / i17;
                int i21 = aVar2.f9950a / i17;
                int i22 = this.f9986r;
                int i23 = (i19 * i22) + i21;
                int i24 = (i18 * i22) + i23;
                while (i23 < i24) {
                    int i25 = i23 + i20;
                    for (int i26 = i23; i26 < i25; i26++) {
                        iArr2[i26] = i15;
                    }
                    i23 += this.f9986r;
                }
            } else if (i14 == 3 && (bitmap = this.f9981m) != null) {
                int i27 = this.f9986r;
                bitmap.getPixels(iArr2, 0, i27, 0, 0, i27, this.f9985q);
            }
        }
        int[] iArr3 = iArr2;
        this.d.position(aVar.j);
        int i28 = aVar.f9952c * aVar.d;
        byte[] bArr = this.f9978i;
        if (bArr == null || bArr.length < i28) {
            g gVar = (g) bVar.f8474c;
            this.f9978i = gVar == null ? new byte[i28] : (byte[]) gVar.c(i28, byte[].class);
        }
        byte[] bArr2 = this.f9978i;
        if (this.f9975f == null) {
            this.f9975f = new short[4096];
        }
        short[] sArr = this.f9975f;
        if (this.f9976g == null) {
            this.f9976g = new byte[4096];
        }
        byte[] bArr3 = this.f9976g;
        if (this.f9977h == null) {
            this.f9977h = new byte[MessageConstant.MessageType.MESSAGE_NOTIFICATION];
        }
        byte[] bArr4 = this.f9977h;
        int i29 = this.d.get() & 255;
        int i30 = 1;
        int i31 = 1 << i29;
        int i32 = i31 + 1;
        int i33 = i31 + 2;
        int i34 = i29 + 1;
        int i35 = (1 << i34) - 1;
        int i36 = 0;
        while (i36 < i31) {
            sArr[i36] = 0;
            bArr3[i36] = (byte) i36;
            i36++;
            i30 = i30;
        }
        int i37 = i30;
        byte[] bArr5 = this.f9974e;
        int i38 = i34;
        int i39 = 0;
        int i40 = 0;
        int i41 = 0;
        int i42 = 0;
        int i43 = 0;
        int i44 = 0;
        int i45 = 0;
        int i46 = 0;
        int i47 = i33;
        int i48 = i35;
        int i49 = -1;
        while (true) {
            if (i39 >= i28) {
                iArr3 = iArr3;
                b10 = b11;
                break;
            }
            if (i40 == 0) {
                i13 = -1;
                int i50 = this.d.get() & 255;
                if (i50 > 0) {
                    ByteBuffer byteBuffer = this.d;
                    byteBuffer.get(this.f9974e, 0, Math.min(i50, byteBuffer.remaining()));
                }
                if (i50 <= 0) {
                    this.f9983o = 3;
                    b10 = 0;
                    break;
                }
                i40 = i50;
                i41 = 0;
            } else {
                iArr3 = iArr3;
                sArr = sArr;
                i13 = -1;
            }
            i43 += (bArr5[i41] & 255) << i42;
            i41++;
            i40--;
            i42 += 8;
            i47 = i47;
            i38 = i38;
            i49 = i49;
            i45 = i45;
            while (true) {
                i42 = i42;
                if (i42 < i38) {
                    b11 = 0;
                    break;
                }
                int i51 = i43 & i48;
                i43 >>= i38;
                i42 -= i38;
                if (i51 == i31) {
                    i38 = i34;
                    i47 = i33;
                    i48 = i35;
                    i42 = i42;
                    i49 = i13;
                } else {
                    if (i51 == i32) {
                        b11 = 0;
                        break;
                    }
                    int i52 = i39;
                    if (i49 == i13) {
                        bArr2[i44] = bArr3[i51];
                        i44++;
                        i39 = i52 + 1;
                        i49 = i51;
                        i45 = i49;
                    } else {
                        if (i51 >= i47) {
                            bArr4[i46] = (byte) i45;
                            i46++;
                            s9 = i49;
                        } else {
                            s9 = i51;
                        }
                        while (s9 >= i31) {
                            bArr4[i46] = bArr3[s9];
                            i46++;
                            s9 = sArr[s9];
                        }
                        i45 = bArr3[s9] & 255;
                        byte b12 = (byte) i45;
                        bArr2[i44] = b12;
                        while (true) {
                            i44++;
                            i52++;
                            if (i46 <= 0) {
                                break;
                            }
                            i46--;
                            bArr2[i44] = bArr4[i46];
                        }
                        if (i47 < 4096) {
                            sArr[i47] = (short) i49;
                            bArr3[i47] = b12;
                            i47++;
                            if ((i47 & i48) == 0 && i47 < 4096) {
                                i38++;
                                i48 += i47;
                            }
                        }
                        i39 = i52;
                        i49 = i51;
                    }
                    i13 = -1;
                }
            }
        }
        Arrays.fill(bArr2, i44, i28, b10);
        if (aVar.f9953e || this.f9984p != i37) {
            int[] iArr4 = this.j;
            int i53 = aVar.d;
            int i54 = this.f9984p;
            int i55 = i53 / i54;
            int i56 = aVar.f9951b / i54;
            int i57 = aVar.f9952c / i54;
            int i58 = aVar.f9950a / i54;
            boolean z10 = this.f9979k == 0;
            int i59 = this.f9986r;
            int i60 = this.f9985q;
            byte[] bArr6 = this.f9978i;
            int[] iArr5 = this.f9971a;
            Boolean bool = this.f9987s;
            int i61 = 8;
            int i62 = 0;
            int i63 = 1;
            int i64 = 0;
            while (i64 < i55) {
                int[] iArr6 = iArr4;
                if (aVar.f9953e) {
                    if (i62 >= i55) {
                        i63++;
                        if (i63 == 2) {
                            i62 = 4;
                        } else if (i63 == 3) {
                            i61 = 4;
                            i62 = 2;
                        } else if (i63 == 4) {
                            i62 = 1;
                            i61 = 2;
                        }
                    }
                    i7 = i62 + i61;
                } else {
                    i7 = i62;
                    i62 = i64;
                }
                int i65 = i62 + i56;
                int i66 = i7;
                boolean z11 = i54 == 1;
                if (i65 < i60) {
                    int i67 = i65 * i59;
                    boolean z12 = z11;
                    int i68 = i67 + i58;
                    int i69 = i68 + i57;
                    int i70 = i67 + i59;
                    if (i70 < i69) {
                        i69 = i70;
                    }
                    int i71 = i64 * i54 * aVar.f9952c;
                    if (z12) {
                        while (i68 < i69) {
                            int i72 = iArr5[bArr6[i71] & 255];
                            if (i72 != 0) {
                                iArr6[i68] = i72;
                            } else if (z10 && bool == null) {
                                bool = Boolean.TRUE;
                            }
                            i71 += i54;
                            i68++;
                        }
                    } else {
                        int iH = a0.c.h(i69, i68, i54, i71);
                        while (i68 < i69) {
                            int i73 = i68;
                            int i74 = aVar.f9952c;
                            int i75 = i69;
                            int i76 = i71;
                            int i77 = 0;
                            int i78 = 0;
                            int i79 = 0;
                            int i80 = 0;
                            int i81 = 0;
                            while (true) {
                                if (i76 >= this.f9984p + i71) {
                                    i11 = i54;
                                    break;
                                }
                                byte[] bArr7 = this.f9978i;
                                i11 = i54;
                                if (i76 >= bArr7.length || i76 >= iH) {
                                    break;
                                }
                                int i82 = this.f9971a[bArr7[i76] & 255];
                                if (i82 != 0) {
                                    i77 += (i82 >> 24) & 255;
                                    i78 += (i82 >> 16) & 255;
                                    i79 += (i82 >> 8) & 255;
                                    i80 += i82 & 255;
                                    i81++;
                                }
                                i76++;
                                i54 = i11;
                            }
                            int i83 = i71 + i74;
                            int i84 = i83;
                            while (i84 < this.f9984p + i83) {
                                byte[] bArr8 = this.f9978i;
                                int i85 = i83;
                                if (i84 >= bArr8.length || i84 >= iH) {
                                    break;
                                }
                                int i86 = this.f9971a[bArr8[i84] & 255];
                                if (i86 != 0) {
                                    i77 += (i86 >> 24) & 255;
                                    i78 += (i86 >> 16) & 255;
                                    i79 += (i86 >> 8) & 255;
                                    i80 += i86 & 255;
                                    i81++;
                                }
                                i84++;
                                i83 = i85;
                            }
                            int i87 = i81 == 0 ? 0 : ((i77 / i81) << 24) | ((i78 / i81) << 16) | ((i79 / i81) << 8) | (i80 / i81);
                            if (i87 != 0) {
                                iArr6[i73] = i87;
                            } else if (z10 && bool == null) {
                                bool = Boolean.TRUE;
                            }
                            i71 += i11;
                            i68 = i73 + 1;
                            i69 = i75;
                            i54 = i11;
                        }
                    }
                    i10 = i54;
                } else {
                    i10 = i54;
                }
                i64++;
                iArr4 = iArr6;
                i62 = i66;
                i55 = i55;
                i56 = i56;
                i54 = i10;
            }
            if (this.f9987s == null) {
                this.f9987s = Boolean.valueOf(bool == null ? false : bool.booleanValue());
            }
        } else {
            int[] iArr7 = this.j;
            int i88 = aVar.d;
            int i89 = aVar.f9951b;
            int i90 = aVar.f9952c;
            int i91 = aVar.f9950a;
            byte b13 = this.f9979k == 0 ? (byte) 1 : b10;
            int i92 = this.f9986r;
            byte[] bArr9 = this.f9978i;
            int[] iArr8 = this.f9971a;
            byte b14 = -1;
            for (int i93 = b10; i93 < i88; i93++) {
                int i94 = (i93 + i89) * i92;
                int i95 = i94 + i91;
                int i96 = i95 + i90;
                int i97 = i94 + i92;
                if (i97 < i96) {
                    i96 = i97;
                }
                int i98 = aVar.f9952c * i93;
                while (i95 < i96) {
                    int[] iArr9 = iArr7;
                    byte b15 = bArr9[i98];
                    int i99 = i88;
                    int i100 = b15 & 255;
                    if (i100 != b14) {
                        int i101 = iArr8[i100];
                        if (i101 != 0) {
                            iArr9[i95] = i101;
                        } else {
                            b14 = b15;
                        }
                    }
                    i98++;
                    i95++;
                    iArr7 = iArr9;
                    i88 = i99;
                }
            }
            Boolean bool2 = this.f9987s;
            this.f9987s = Boolean.valueOf((bool2 != null && bool2.booleanValue()) || !(this.f9987s != null || b13 == 0 || b14 == -1));
        }
        if (this.f9982n && ((i12 = aVar.f9955g) == 0 || i12 == 1)) {
            if (this.f9981m == null) {
                this.f9981m = a();
            }
            Bitmap bitmap3 = this.f9981m;
            int i102 = this.f9986r;
            iArr = iArr3;
            bitmap3.setPixels(iArr, 0, i102, 0, 0, i102, this.f9985q);
        } else {
            iArr = iArr3;
        }
        Bitmap bitmapA = a();
        int i103 = this.f9986r;
        bitmapA.setPixels(iArr, 0, i103, 0, 0, i103, this.f9985q);
        return bitmapA;
    }
}
