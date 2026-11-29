package g3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import org.apache.commons.compress.harmony.unpack200.IcTuple;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final x2.h f6028f = x2.h.a(x2.a.f10406c, "com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final x2.h f6029g = new x2.h("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", null, x2.h.f10409e);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final x2.h f6030h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final x2.h f6031i;
    public static final r2.b j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ArrayDeque f6032k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a3.b f6033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DisplayMetrics f6034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a3.g f6035c;
    public final ArrayList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u f6036e = u.a();

    static {
        m mVar = m.f6021b;
        Boolean bool = Boolean.FALSE;
        f6030h = x2.h.a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize");
        f6031i = x2.h.a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode");
        Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        j = new r2.b(15);
        Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser$ImageType.JPEG, ImageHeaderParser$ImageType.PNG_A, ImageHeaderParser$ImageType.PNG));
        char[] cArr = s3.o.f8879a;
        f6032k = new ArrayDeque(0);
    }

    public o(ArrayList arrayList, DisplayMetrics displayMetrics, a3.b bVar, a3.g gVar) {
        this.d = arrayList;
        s3.g.c(displayMetrics, "Argument must not be null");
        this.f6034b = displayMetrics;
        s3.g.c(bVar, "Argument must not be null");
        this.f6033a = bVar;
        s3.g.c(gVar, "Argument must not be null");
        this.f6035c = gVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:?, code lost:
    
        throw r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap c(t8.a r9, android.graphics.BitmapFactory.Options r10, g3.n r11, a3.b r12) {
        /*
            java.lang.String r0 = "Downsampler"
            boolean r1 = r10.inJustDecodeBounds
            if (r1 != 0) goto L22
            r11.g()
            int r1 = r9.f9423a
            switch(r1) {
                case 9: goto L22;
                case 10: goto Lf;
                default: goto Le;
            }
        Le:
            goto L22
        Lf:
            java.lang.Object r1 = r9.f9424b
            com.bumptech.glide.load.data.i r1 = (com.bumptech.glide.load.data.i) r1
            java.lang.Object r1 = r1.f2960b
            g3.w r1 = (g3.w) r1
            monitor-enter(r1)
            byte[] r2 = r1.f6045a     // Catch: java.lang.Throwable -> L1f
            int r2 = r2.length     // Catch: java.lang.Throwable -> L1f
            r1.f6047c = r2     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r1)
            goto L22
        L1f:
            r9 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1f
            throw r9
        L22:
            int r1 = r10.outWidth
            int r2 = r10.outHeight
            java.lang.String r3 = r10.outMimeType
            java.util.concurrent.locks.Lock r4 = g3.z.f6053b
            r4.lock()
            android.graphics.Bitmap r9 = r9.g(r10)     // Catch: java.lang.IllegalArgumentException -> L35 java.lang.Throwable -> L7c
            r4.unlock()
            return r9
        L35:
            r4 = move-exception
            java.io.IOException r5 = new java.io.IOException     // Catch: java.lang.Throwable -> L7c
            java.lang.String r6 = "Exception decoding bitmap, outWidth: "
            java.lang.String r7 = ", outHeight: "
            java.lang.String r8 = ", outMimeType: "
            java.lang.StringBuilder r1 = a0.c.r(r6, r1, r2, r7, r8)     // Catch: java.lang.Throwable -> L7c
            r1.append(r3)     // Catch: java.lang.Throwable -> L7c
            java.lang.String r2 = ", inBitmap: "
            r1.append(r2)     // Catch: java.lang.Throwable -> L7c
            android.graphics.Bitmap r2 = r10.inBitmap     // Catch: java.lang.Throwable -> L7c
            java.lang.String r2 = d(r2)     // Catch: java.lang.Throwable -> L7c
            r1.append(r2)     // Catch: java.lang.Throwable -> L7c
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L7c
            r5.<init>(r1, r4)     // Catch: java.lang.Throwable -> L7c
            r1 = 3
            boolean r1 = android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> L7c
            if (r1 == 0) goto L66
            java.lang.String r1 = "Failed to decode with inBitmap, trying again without Bitmap re-use"
            android.util.Log.d(r0, r1, r5)     // Catch: java.lang.Throwable -> L7c
        L66:
            android.graphics.Bitmap r0 = r10.inBitmap     // Catch: java.lang.Throwable -> L7c
            if (r0 == 0) goto L7b
            r12.i(r0)     // Catch: java.io.IOException -> L7a java.lang.Throwable -> L7c
            r0 = 0
            r10.inBitmap = r0     // Catch: java.io.IOException -> L7a java.lang.Throwable -> L7c
            android.graphics.Bitmap r9 = c(r9, r10, r11, r12)     // Catch: java.io.IOException -> L7a java.lang.Throwable -> L7c
            java.util.concurrent.locks.Lock r10 = g3.z.f6053b
            r10.unlock()
            return r9
        L7a:
            throw r5     // Catch: java.lang.Throwable -> L7c
        L7b:
            throw r5     // Catch: java.lang.Throwable -> L7c
        L7c:
            r9 = move-exception
            java.util.concurrent.locks.Lock r10 = g3.z.f6053b
            r10.unlock()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.o.c(t8.a, android.graphics.BitmapFactory$Options, g3.n, a3.b):android.graphics.Bitmap");
    }

    public static String d(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    public static void e(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        options.inPreferredColorSpace = null;
        options.outColorSpace = null;
        options.outConfig = null;
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public final d a(t8.a aVar, int i7, int i10, x2.i iVar, n nVar) {
        ArrayDeque arrayDeque;
        BitmapFactory.Options options;
        byte[] bArr = (byte[]) this.f6035c.c(IcTuple.NESTED_CLASS_FLAG, byte[].class);
        synchronized (o.class) {
            arrayDeque = f6032k;
            synchronized (arrayDeque) {
                options = (BitmapFactory.Options) arrayDeque.poll();
            }
            if (options == null) {
                options = new BitmapFactory.Options();
                e(options);
            }
        }
        options.inTempStorage = bArr;
        x2.a aVar2 = (x2.a) iVar.c(f6028f);
        x2.j jVar = (x2.j) iVar.c(f6029g);
        m mVar = (m) iVar.c(m.f6025g);
        boolean zBooleanValue = ((Boolean) iVar.c(f6030h)).booleanValue();
        x2.h hVar = f6031i;
        try {
            d dVarB = d.b(this.f6033a, b(aVar, options, mVar, aVar2, jVar, iVar.c(hVar) != null && ((Boolean) iVar.c(hVar)).booleanValue(), i7, i10, zBooleanValue, nVar));
            e(options);
            synchronized (arrayDeque) {
                arrayDeque.offer(options);
            }
            return dVarB;
        } finally {
            e(options);
            ArrayDeque arrayDeque2 = f6032k;
            synchronized (arrayDeque2) {
                arrayDeque2.offer(options);
                this.f6035c.g(bArr);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:142:0x033e  */
    /* JADX WARN: Code duplicated, block: B:145:0x036d  */
    /* JADX WARN: Code duplicated, block: B:146:0x0375  */
    /* JADX WARN: Code duplicated, block: B:148:0x0378  */
    /* JADX WARN: Code duplicated, block: B:149:0x037a  */
    /* JADX WARN: Code duplicated, block: B:159:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:160:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:163:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:164:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:166:0x03bb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:169:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:171:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:175:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:177:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:178:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:181:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:184:0x0434 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:193:0x044d  */
    /* JADX WARN: Code duplicated, block: B:195:0x0451  */
    /* JADX WARN: Code duplicated, block: B:197:0x0457  */
    /* JADX WARN: Code duplicated, block: B:202:0x0463  */
    /* JADX WARN: Code duplicated, block: B:204:0x0466  */
    /* JADX WARN: Code duplicated, block: B:205:0x0469  */
    /* JADX WARN: Code duplicated, block: B:209:0x0481  */
    /* JADX WARN: Code duplicated, block: B:211:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:213:0x0507  */
    /* JADX WARN: Code duplicated, block: B:214:0x050a  */
    /* JADX WARN: Code duplicated, block: B:217:0x051b  */
    /* JADX WARN: Code duplicated, block: B:218:0x051f  */
    /* JADX WARN: Code duplicated, block: B:219:0x0528  */
    /* JADX WARN: Code duplicated, block: B:220:0x052c  */
    /* JADX WARN: Code duplicated, block: B:221:0x0535  */
    /* JADX WARN: Code duplicated, block: B:222:0x053e  */
    /* JADX WARN: Code duplicated, block: B:223:0x0542  */
    /* JADX WARN: Code duplicated, block: B:226:0x0571  */
    /* JADX WARN: Code duplicated, block: B:227:0x0576  */
    /* JADX WARN: Code duplicated, block: B:231:0x0596  */
    /* JADX WARN: Code duplicated, block: B:232:0x059a A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:234:0x0380 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x010a  */
    /* JADX WARN: Code duplicated, block: B:46:0x010c  */
    /* JADX WARN: Code duplicated, block: B:47:0x010f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0111  */
    /* JADX WARN: Code duplicated, block: B:50:0x0116  */
    /* JADX WARN: Code duplicated, block: B:51:0x0118  */
    /* JADX WARN: Code duplicated, block: B:54:0x011e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x0120  */
    /* JADX WARN: Code duplicated, block: B:58:0x0125  */
    /* JADX WARN: Code duplicated, block: B:59:0x0128  */
    /* JADX WARN: Code duplicated, block: B:61:0x012d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0133  */
    /* JADX WARN: Code duplicated, block: B:65:0x0137 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:68:0x013c  */
    /* JADX WARN: Code duplicated, block: B:69:0x013e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0157 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:73:0x0159  */
    /* JADX WARN: Instruction removed from duplicated block: B:142:0x033e, please report this as an issue */
    public final Bitmap b(t8.a aVar, BitmapFactory.Options options, m mVar, x2.a aVar2, x2.j jVar, boolean z10, int i7, int i10, boolean z11, n nVar) throws Throwable {
        String str;
        long j3;
        int iQ;
        int i11;
        boolean z12;
        int i12;
        int i13;
        int i14;
        ImageHeaderParser$ImageType imageHeaderParser$ImageTypeL;
        int i15;
        String str2;
        a3.b bVar;
        String str3;
        int i16;
        boolean zB;
        boolean z13;
        boolean zHasAlpha;
        Bitmap.Config config;
        boolean z14;
        int i17;
        boolean z15;
        float f2;
        int i18;
        int iRound;
        int iRound2;
        int i19;
        a3.b bVar2;
        Bitmap bitmapC;
        Matrix matrix;
        Bitmap.Config config2;
        Bitmap bitmap;
        boolean z16;
        ColorSpace.Named named;
        ColorSpace colorSpace;
        Bitmap.Config config3;
        int i20;
        int i21;
        int iFloor;
        int iFloor2;
        w wVar;
        int i22 = s3.i.f8868b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        options.inJustDecodeBounds = true;
        a3.b bVar3 = this.f6033a;
        c(aVar, options, nVar, bVar3);
        options.inJustDecodeBounds = false;
        int[] iArr = {options.outWidth, options.outHeight};
        int i23 = iArr[0];
        int i24 = iArr[1];
        String str4 = options.outMimeType;
        boolean z17 = (i23 == -1 || i24 == -1) ? false : z10;
        switch (aVar.f9423a) {
            case 9:
                str = str4;
                j3 = jElapsedRealtimeNanos;
                ByteBuffer byteBufferC = s3.b.c((ByteBuffer) aVar.f9424b);
                a3.g gVar = (a3.g) aVar.d;
                if (byteBufferC == null) {
                    iQ = -1;
                } else {
                    ArrayList arrayList = (ArrayList) aVar.f9425c;
                    int size = arrayList.size();
                    int i25 = 0;
                    while (true) {
                        if (i25 < size) {
                            ArrayList arrayList2 = arrayList;
                            try {
                                int iB = ((x2.e) arrayList.get(i25)).b(byteBufferC, gVar);
                                a3.g gVar2 = gVar;
                                if (iB != -1) {
                                    iQ = iB;
                                } else {
                                    i25++;
                                    arrayList = arrayList2;
                                    gVar = gVar2;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        } else {
                            iQ = -1;
                        }
                    }
                }
                switch (iQ) {
                    case 3:
                    case 4:
                        i11 = 180;
                        break;
                    case 5:
                    case 6:
                        i11 = 90;
                        break;
                    case 7:
                    case 8:
                        i11 = 270;
                        break;
                    default:
                        i11 = 0;
                        break;
                }
                switch (iQ) {
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                        z12 = true;
                        break;
                    default:
                        z12 = false;
                        break;
                }
                if (i7 == Integer.MIN_VALUE) {
                    if (i11 != 90) {
                        i12 = 270;
                        if (i11 != 270) {
                            i13 = i23;
                        }
                    } else {
                        i12 = 270;
                    }
                    i13 = i24;
                } else {
                    i12 = 270;
                    i13 = i7;
                }
                if (i10 != Integer.MIN_VALUE) {
                    i14 = i10;
                } else if (i11 != 90 || i11 == i12) {
                    i14 = i23;
                } else {
                    i14 = i24;
                }
                imageHeaderParser$ImageTypeL = aVar.l();
                i15 = iQ;
                boolean z18 = z12;
                if (i23 > 0 || i24 <= 0) {
                    str2 = ", density: ";
                    bVar = bVar3;
                    str3 = ", target density: ";
                    i16 = i13;
                    if (Log.isLoggable("Downsampler", 3)) {
                        Log.d("Downsampler", "Unable to determine dimensions for: " + imageHeaderParser$ImageTypeL + " with target [" + i16 + "x" + i14 + "]");
                    }
                } else {
                    if (i11 == 90 || i11 == 270) {
                        i20 = i23;
                        i21 = i24;
                    } else {
                        i20 = i24;
                        i21 = i23;
                    }
                    i16 = i13;
                    float fB = mVar.b(i21, i20, i16, i14);
                    if (fB <= 0.0f) {
                        StringBuilder sb = new StringBuilder("Cannot scale with factor: ");
                        sb.append(fB);
                        sb.append(" from: ");
                        sb.append(mVar);
                        sb.append(", source: [");
                        okio.a.t(sb, i23, "x", i24, "], target: [");
                        sb.append(i16);
                        sb.append("x");
                        sb.append(i14);
                        sb.append("]");
                        throw new IllegalArgumentException(sb.toString());
                    }
                    int iA = mVar.a(i21, i20, i16, i14);
                    if (iA == 0) {
                        throw new IllegalArgumentException("Cannot round with null rounding");
                    }
                    int i26 = i11;
                    float f10 = i21;
                    int i27 = i21;
                    float f11 = i20;
                    int i28 = i20;
                    int i29 = (int) (((double) (fB * f11)) + 0.5d);
                    int i30 = i27 / ((int) (((double) (fB * f10)) + 0.5d));
                    int i31 = i28 / i29;
                    int iMax = Math.max(1, Integer.highestOneBit(iA == 1 ? Math.max(i30, i31) : Math.min(i30, i31)));
                    if (iA == 1 && iMax < 1.0f / fB) {
                        iMax <<= 1;
                    }
                    options.inSampleSize = iMax;
                    if (imageHeaderParser$ImageTypeL == ImageHeaderParser$ImageType.JPEG) {
                        float fMin = Math.min(iMax, 8);
                        iFloor = (int) Math.ceil(f10 / fMin);
                        iFloor2 = (int) Math.ceil(f11 / fMin);
                        int i32 = iMax / 8;
                        if (i32 > 0) {
                            iFloor /= i32;
                            iFloor2 /= i32;
                        }
                    } else if (imageHeaderParser$ImageTypeL == ImageHeaderParser$ImageType.PNG || imageHeaderParser$ImageTypeL == ImageHeaderParser$ImageType.PNG_A) {
                        float f12 = iMax;
                        iFloor = (int) Math.floor(f10 / f12);
                        iFloor2 = (int) Math.floor(f11 / f12);
                    } else if (imageHeaderParser$ImageTypeL.isWebp()) {
                        float f13 = iMax;
                        iFloor = Math.round(f10 / f13);
                        iFloor2 = Math.round(f11 / f13);
                    } else if (i27 % iMax == 0 && i28 % iMax == 0) {
                        iFloor = i27 / iMax;
                        iFloor2 = i28 / iMax;
                    } else {
                        options.inJustDecodeBounds = true;
                        c(aVar, options, nVar, bVar3);
                        options.inJustDecodeBounds = false;
                        int[] iArr2 = {options.outWidth, options.outHeight};
                        int i33 = iArr2[0];
                        iFloor2 = iArr2[1];
                        iFloor = i33;
                    }
                    int i34 = iMax;
                    double dB = mVar.b(iFloor, iFloor2, i16, i14);
                    int iRound3 = (int) Math.round((dB <= 1.0d ? dB : 1.0d / dB) * 2.147483647E9d);
                    int i35 = iFloor2;
                    int i36 = (int) ((((double) iRound3) * dB) + 0.5d);
                    bVar = bVar3;
                    options.inTargetDensity = (int) (((dB / ((double) (i36 / iRound3))) * ((double) i36)) + 0.5d);
                    int iRound4 = (int) Math.round((dB <= 1.0d ? dB : 1.0d / dB) * 2.147483647E9d);
                    options.inDensity = iRound4;
                    int i37 = options.inTargetDensity;
                    if (i37 <= 0 || iRound4 <= 0 || i37 == iRound4) {
                        options.inTargetDensity = 0;
                        options.inDensity = 0;
                    } else {
                        options.inScaled = true;
                    }
                    if (Log.isLoggable("Downsampler", 2)) {
                        StringBuilder sbR = a0.c.r("Calculate scaling, source: [", i23, i24, "x", "], degreesToRotate: ");
                        okio.a.t(sbR, i26, ", target: [", i16, "x");
                        okio.a.t(sbR, i14, "], power of two scaled: [", iFloor, "x");
                        sbR.append(i35);
                        sbR.append("], exact scale factor: ");
                        sbR.append(fB);
                        sbR.append(", power of 2 sample size: ");
                        sbR.append(i34);
                        sbR.append(", adjusted scale factor: ");
                        sbR.append(dB);
                        str3 = ", target density: ";
                        sbR.append(str3);
                        sbR.append(options.inTargetDensity);
                        str2 = ", density: ";
                        sbR.append(str2);
                        sbR.append(options.inDensity);
                        Log.v("Downsampler", sbR.toString());
                    } else {
                        str2 = r7;
                        str3 = ", target density: ";
                    }
                }
                zB = this.f6036e.b(i16, i14, z17, z18);
                if (zB) {
                    options.inPreferredConfig = Bitmap.Config.HARDWARE;
                    z13 = false;
                    options.inMutable = false;
                } else {
                    z13 = false;
                }
                if (!zB) {
                    if (aVar2 != x2.a.f10404a) {
                        try {
                            zHasAlpha = aVar.l().hasAlpha();
                        } catch (IOException e10) {
                            if (Log.isLoggable("Downsampler", 3)) {
                                Log.d("Downsampler", "Cannot determine whether the image has alpha or not from header, format " + aVar2, e10);
                            }
                            zHasAlpha = z13;
                        }
                        if (zHasAlpha) {
                            config = Bitmap.Config.ARGB_8888;
                        } else {
                            config = Bitmap.Config.RGB_565;
                        }
                        options.inPreferredConfig = config;
                        if (config == Bitmap.Config.RGB_565) {
                            z14 = true;
                            options.inDither = true;
                        } else {
                            z14 = true;
                        }
                    } else {
                        z14 = true;
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                    }
                    break;
                } else {
                    z14 = true;
                }
                if (i23 >= 0 || i24 < 0 || !z11) {
                    i17 = options.inTargetDensity;
                    if (i17 > 0 || (i19 = options.inDensity) <= 0 || i17 == i19) {
                        z15 = z13;
                    } else {
                        z15 = z14;
                    }
                    if (z15) {
                        f2 = i17 / options.inDensity;
                    } else {
                        f2 = 1.0f;
                    }
                    i18 = options.inSampleSize;
                    float f14 = i18;
                    int iCeil = (int) Math.ceil(i23 / f14);
                    int iCeil2 = (int) Math.ceil(i24 / f14);
                    iRound = Math.round(iCeil * f2);
                    iRound2 = Math.round(iCeil2 * f2);
                    if (Log.isLoggable("Downsampler", 2)) {
                        StringBuilder sbR2 = a0.c.r("Calculated target [", iRound, iRound2, "x", "] for source [");
                        okio.a.t(sbR2, i23, "x", i24, "], sampleSize: ");
                        sbR2.append(i18);
                        sbR2.append(", targetDensity: ");
                        sbR2.append(options.inTargetDensity);
                        sbR2.append(str2);
                        sbR2.append(options.inDensity);
                        sbR2.append(", density multiplier: ");
                        sbR2.append(f2);
                        Log.v("Downsampler", sbR2.toString());
                    }
                    i16 = iRound;
                    i14 = iRound2;
                }
                if (i16 > 0 || i14 <= 0 || (config3 = options.inPreferredConfig) == Bitmap.Config.HARDWARE) {
                    bVar2 = bVar;
                } else {
                    Bitmap.Config config4 = options.outConfig;
                    if (config4 != null) {
                        config3 = config4;
                    }
                    a3.b bVar4 = bVar;
                    options.inBitmap = bVar4.g(i16, i14, config3);
                    bVar2 = bVar4;
                }
                if (jVar != null) {
                    if (jVar == x2.j.f10414a || (colorSpace = options.outColorSpace) == null || !colorSpace.isWideGamut()) {
                        z16 = false;
                    } else {
                        z16 = z14;
                    }
                    if (z16) {
                        named = ColorSpace.Named.DISPLAY_P3;
                    } else {
                        named = ColorSpace.Named.SRGB;
                    }
                    options.inPreferredColorSpace = ColorSpace.get(named);
                }
                bitmapC = c(aVar, options, nVar, bVar2);
                nVar.b(bVar2, bitmapC);
                if (Log.isLoggable("Downsampler", 2)) {
                    StringBuilder sb2 = new StringBuilder("Decoded ");
                    sb2.append(d(bitmapC));
                    sb2.append(" from [");
                    sb2.append(i23);
                    sb2.append("x");
                    a0.c.z(sb2, i24, "] ", str, " with inBitmap ");
                    sb2.append(d(options.inBitmap));
                    sb2.append(" for [");
                    sb2.append(i7);
                    sb2.append("x");
                    sb2.append(i10);
                    sb2.append("], sample size: ");
                    sb2.append(options.inSampleSize);
                    sb2.append(str2);
                    sb2.append(options.inDensity);
                    sb2.append(str3);
                    sb2.append(options.inTargetDensity);
                    sb2.append(", thread: ");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", duration: ");
                    sb2.append(s3.i.a(j3));
                    Log.v("Downsampler", sb2.toString());
                }
                if (bitmapC == null) {
                    return null;
                }
                bitmapC.setDensity(this.f6034b.densityDpi);
                switch (i15) {
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                        matrix = new Matrix();
                        switch (i15) {
                            case 2:
                                matrix.setScale(-1.0f, 1.0f);
                                break;
                            case 3:
                                matrix.setRotate(180.0f);
                                break;
                            case 4:
                                matrix.setRotate(180.0f);
                                matrix.postScale(-1.0f, 1.0f);
                                break;
                            case 5:
                                matrix.setRotate(90.0f);
                                matrix.postScale(-1.0f, 1.0f);
                                break;
                            case 6:
                                matrix.setRotate(90.0f);
                                break;
                            case 7:
                                matrix.setRotate(-90.0f);
                                matrix.postScale(-1.0f, 1.0f);
                                break;
                            case 8:
                                matrix.setRotate(-90.0f);
                                break;
                        }
                        RectF rectF = new RectF(0.0f, 0.0f, bitmapC.getWidth(), bitmapC.getHeight());
                        matrix.mapRect(rectF);
                        int iRound5 = Math.round(rectF.width());
                        int iRound6 = Math.round(rectF.height());
                        if (bitmapC.getConfig() != null) {
                            config2 = bitmapC.getConfig();
                        } else {
                            config2 = Bitmap.Config.ARGB_8888;
                        }
                        Bitmap bitmapH = bVar2.h(iRound5, iRound6, config2);
                        matrix.postTranslate(-rectF.left, -rectF.top);
                        bitmapH.setHasAlpha(bitmapC.hasAlpha());
                        z.a(bitmapC, bitmapH, matrix);
                        bitmap = bitmapH;
                        break;
                    default:
                        bitmap = bitmapC;
                        break;
                }
                if (bitmapC.equals(bitmap)) {
                    return bitmap;
                }
                bVar2.i(bitmapC);
                return bitmap;
            case 10:
                str = str4;
                j3 = jElapsedRealtimeNanos;
                w wVar2 = (w) ((com.bumptech.glide.load.data.i) aVar.f9424b).f2960b;
                wVar2.reset();
                iQ = x1.b0.q((ArrayList) aVar.d, wVar2, (a3.g) aVar.f9425c);
                switch (iQ) {
                    case 3:
                    case 4:
                        i11 = 180;
                        break;
                    case 5:
                    case 6:
                        i11 = 90;
                        break;
                    case 7:
                    case 8:
                        i11 = 270;
                        break;
                    default:
                        i11 = 0;
                        break;
                }
                switch (iQ) {
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                        z12 = true;
                        break;
                    default:
                        z12 = false;
                        break;
                }
                if (i7 == Integer.MIN_VALUE) {
                    if (i11 != 90) {
                        i12 = 270;
                        if (i11 != 270) {
                            i13 = i23;
                        }
                    } else {
                        i12 = 270;
                    }
                    i13 = i24;
                } else {
                    i12 = 270;
                    i13 = i7;
                }
                if (i10 != Integer.MIN_VALUE) {
                    i14 = i10;
                } else if (i11 != 90) {
                    i14 = i23;
                } else {
                    i14 = i23;
                }
                imageHeaderParser$ImageTypeL = aVar.l();
                i15 = iQ;
                boolean z19 = z12;
                if (i23 > 0) {
                    str2 = ", density: ";
                    bVar = bVar3;
                    str3 = ", target density: ";
                    i16 = i13;
                    if (Log.isLoggable("Downsampler", 3)) {
                        Log.d("Downsampler", "Unable to determine dimensions for: " + imageHeaderParser$ImageTypeL + " with target [" + i16 + "x" + i14 + "]");
                    }
                } else {
                    str2 = ", density: ";
                    bVar = bVar3;
                    str3 = ", target density: ";
                    i16 = i13;
                    if (Log.isLoggable("Downsampler", 3)) {
                        Log.d("Downsampler", "Unable to determine dimensions for: " + imageHeaderParser$ImageTypeL + " with target [" + i16 + "x" + i14 + "]");
                    }
                }
                zB = this.f6036e.b(i16, i14, z17, z19);
                if (zB) {
                    options.inPreferredConfig = Bitmap.Config.HARDWARE;
                    z13 = false;
                    options.inMutable = false;
                } else {
                    z13 = false;
                }
                if (!zB) {
                    z14 = true;
                } else if (aVar2 != x2.a.f10404a) {
                    zHasAlpha = aVar.l().hasAlpha();
                    if (zHasAlpha) {
                        config = Bitmap.Config.ARGB_8888;
                    } else {
                        config = Bitmap.Config.RGB_565;
                    }
                    options.inPreferredConfig = config;
                    if (config == Bitmap.Config.RGB_565) {
                        z14 = true;
                        options.inDither = true;
                    } else {
                        z14 = true;
                    }
                } else {
                    z14 = true;
                    options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                }
                if (i23 >= 0) {
                    i17 = options.inTargetDensity;
                    if (i17 > 0) {
                        z15 = z13;
                    } else {
                        z15 = z13;
                    }
                    if (z15) {
                        f2 = i17 / options.inDensity;
                    } else {
                        f2 = 1.0f;
                    }
                    i18 = options.inSampleSize;
                    float f15 = i18;
                    int iCeil3 = (int) Math.ceil(i23 / f15);
                    int iCeil4 = (int) Math.ceil(i24 / f15);
                    iRound = Math.round(iCeil3 * f2);
                    iRound2 = Math.round(iCeil4 * f2);
                    if (Log.isLoggable("Downsampler", 2)) {
                        StringBuilder sbR3 = a0.c.r("Calculated target [", iRound, iRound2, "x", "] for source [");
                        okio.a.t(sbR3, i23, "x", i24, "], sampleSize: ");
                        sbR3.append(i18);
                        sbR3.append(", targetDensity: ");
                        sbR3.append(options.inTargetDensity);
                        sbR3.append(str2);
                        sbR3.append(options.inDensity);
                        sbR3.append(", density multiplier: ");
                        sbR3.append(f2);
                        Log.v("Downsampler", sbR3.toString());
                    }
                    i16 = iRound;
                    i14 = iRound2;
                } else {
                    i17 = options.inTargetDensity;
                    if (i17 > 0) {
                        z15 = z13;
                    } else {
                        z15 = z13;
                    }
                    if (z15) {
                        f2 = i17 / options.inDensity;
                    } else {
                        f2 = 1.0f;
                    }
                    i18 = options.inSampleSize;
                    float f16 = i18;
                    int iCeil5 = (int) Math.ceil(i23 / f16);
                    int iCeil6 = (int) Math.ceil(i24 / f16);
                    iRound = Math.round(iCeil5 * f2);
                    iRound2 = Math.round(iCeil6 * f2);
                    if (Log.isLoggable("Downsampler", 2)) {
                        StringBuilder sbR4 = a0.c.r("Calculated target [", iRound, iRound2, "x", "] for source [");
                        okio.a.t(sbR4, i23, "x", i24, "], sampleSize: ");
                        sbR4.append(i18);
                        sbR4.append(", targetDensity: ");
                        sbR4.append(options.inTargetDensity);
                        sbR4.append(str2);
                        sbR4.append(options.inDensity);
                        sbR4.append(", density multiplier: ");
                        sbR4.append(f2);
                        Log.v("Downsampler", sbR4.toString());
                    }
                    i16 = iRound;
                    i14 = iRound2;
                }
                if (i16 > 0) {
                    bVar2 = bVar;
                } else {
                    bVar2 = bVar;
                }
                if (jVar != null) {
                    if (jVar == x2.j.f10414a) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    if (z16) {
                        named = ColorSpace.Named.DISPLAY_P3;
                    } else {
                        named = ColorSpace.Named.SRGB;
                    }
                    options.inPreferredColorSpace = ColorSpace.get(named);
                }
                bitmapC = c(aVar, options, nVar, bVar2);
                nVar.b(bVar2, bitmapC);
                if (Log.isLoggable("Downsampler", 2)) {
                    StringBuilder sb3 = new StringBuilder("Decoded ");
                    sb3.append(d(bitmapC));
                    sb3.append(" from [");
                    sb3.append(i23);
                    sb3.append("x");
                    a0.c.z(sb3, i24, "] ", str, " with inBitmap ");
                    sb3.append(d(options.inBitmap));
                    sb3.append(" for [");
                    sb3.append(i7);
                    sb3.append("x");
                    sb3.append(i10);
                    sb3.append("], sample size: ");
                    sb3.append(options.inSampleSize);
                    sb3.append(str2);
                    sb3.append(options.inDensity);
                    sb3.append(str3);
                    sb3.append(options.inTargetDensity);
                    sb3.append(", thread: ");
                    sb3.append(Thread.currentThread().getName());
                    sb3.append(", duration: ");
                    sb3.append(s3.i.a(j3));
                    Log.v("Downsampler", sb3.toString());
                }
                if (bitmapC == null) {
                    return null;
                }
                bitmapC.setDensity(this.f6034b.densityDpi);
                switch (i15) {
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                        matrix = new Matrix();
                        switch (i15) {
                            case 2:
                                matrix.setScale(-1.0f, 1.0f);
                                break;
                            case 3:
                                matrix.setRotate(180.0f);
                                break;
                            case 4:
                                matrix.setRotate(180.0f);
                                matrix.postScale(-1.0f, 1.0f);
                                break;
                            case 5:
                                matrix.setRotate(90.0f);
                                matrix.postScale(-1.0f, 1.0f);
                                break;
                            case 6:
                                matrix.setRotate(90.0f);
                                break;
                            case 7:
                                matrix.setRotate(-90.0f);
                                matrix.postScale(-1.0f, 1.0f);
                                break;
                            case 8:
                                matrix.setRotate(-90.0f);
                                break;
                        }
                        RectF rectF2 = new RectF(0.0f, 0.0f, bitmapC.getWidth(), bitmapC.getHeight());
                        matrix.mapRect(rectF2);
                        int iRound7 = Math.round(rectF2.width());
                        int iRound8 = Math.round(rectF2.height());
                        if (bitmapC.getConfig() != null) {
                            config2 = bitmapC.getConfig();
                        } else {
                            config2 = Bitmap.Config.ARGB_8888;
                        }
                        Bitmap bitmapH2 = bVar2.h(iRound7, iRound8, config2);
                        matrix.postTranslate(-rectF2.left, -rectF2.top);
                        bitmapH2.setHasAlpha(bitmapC.hasAlpha());
                        z.a(bitmapC, bitmapH2, matrix);
                        bitmap = bitmapH2;
                        break;
                    default:
                        bitmap = bitmapC;
                        break;
                }
                if (bitmapC.equals(bitmap)) {
                    return bitmap;
                }
                bVar2.i(bitmapC);
                return bitmap;
            default:
                com.bumptech.glide.load.data.i iVar = (com.bumptech.glide.load.data.i) aVar.d;
                a3.g gVar3 = (a3.g) aVar.f9424b;
                j3 = jElapsedRealtimeNanos;
                ArrayList arrayList3 = (ArrayList) aVar.f9425c;
                int size2 = arrayList3.size();
                str = str4;
                int i38 = 0;
                while (true) {
                    if (i38 < size2) {
                        int i39 = i38;
                        x2.e eVar = (x2.e) arrayList3.get(i38);
                        ArrayList arrayList4 = arrayList3;
                        try {
                            int i40 = size2;
                            w wVar3 = new w(new FileInputStream(iVar.e().getFileDescriptor()), gVar3);
                            try {
                                int iC = eVar.c(wVar3, gVar3);
                                wVar3.j();
                                iVar.e();
                                if (iC != -1) {
                                    iQ = iC;
                                } else {
                                    i38 = i39 + 1;
                                    arrayList3 = arrayList4;
                                    size2 = i40;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                wVar = wVar3;
                                if (wVar != null) {
                                    wVar.j();
                                }
                                iVar.e();
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            wVar = null;
                        }
                    } else {
                        iQ = -1;
                    }
                }
                switch (iQ) {
                    case 3:
                    case 4:
                        i11 = 180;
                        break;
                    case 5:
                    case 6:
                        i11 = 90;
                        break;
                    case 7:
                    case 8:
                        i11 = 270;
                        break;
                    default:
                        i11 = 0;
                        break;
                }
                switch (iQ) {
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                        z12 = true;
                        break;
                    default:
                        z12 = false;
                        break;
                }
                if (i7 == Integer.MIN_VALUE) {
                    if (i11 != 90) {
                        i12 = 270;
                        if (i11 != 270) {
                            i13 = i23;
                        }
                    } else {
                        i12 = 270;
                    }
                    i13 = i24;
                } else {
                    i12 = 270;
                    i13 = i7;
                }
                if (i10 != Integer.MIN_VALUE) {
                    i14 = i10;
                } else if (i11 != 90) {
                    i14 = i23;
                } else {
                    i14 = i23;
                }
                imageHeaderParser$ImageTypeL = aVar.l();
                i15 = iQ;
                boolean z110 = z12;
                if (i23 > 0) {
                    str2 = ", density: ";
                    bVar = bVar3;
                    str3 = ", target density: ";
                    i16 = i13;
                    if (Log.isLoggable("Downsampler", 3)) {
                        Log.d("Downsampler", "Unable to determine dimensions for: " + imageHeaderParser$ImageTypeL + " with target [" + i16 + "x" + i14 + "]");
                    }
                } else {
                    str2 = ", density: ";
                    bVar = bVar3;
                    str3 = ", target density: ";
                    i16 = i13;
                    if (Log.isLoggable("Downsampler", 3)) {
                        Log.d("Downsampler", "Unable to determine dimensions for: " + imageHeaderParser$ImageTypeL + " with target [" + i16 + "x" + i14 + "]");
                    }
                }
                zB = this.f6036e.b(i16, i14, z17, z110);
                if (zB) {
                    options.inPreferredConfig = Bitmap.Config.HARDWARE;
                    z13 = false;
                    options.inMutable = false;
                } else {
                    z13 = false;
                }
                if (!zB) {
                    z14 = true;
                } else if (aVar2 != x2.a.f10404a) {
                    zHasAlpha = aVar.l().hasAlpha();
                    if (zHasAlpha) {
                        config = Bitmap.Config.ARGB_8888;
                    } else {
                        config = Bitmap.Config.RGB_565;
                    }
                    options.inPreferredConfig = config;
                    if (config == Bitmap.Config.RGB_565) {
                        z14 = true;
                        options.inDither = true;
                    } else {
                        z14 = true;
                    }
                } else {
                    z14 = true;
                    options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                }
                if (i23 >= 0) {
                    i17 = options.inTargetDensity;
                    if (i17 > 0) {
                        z15 = z13;
                    } else {
                        z15 = z13;
                    }
                    if (z15) {
                        f2 = i17 / options.inDensity;
                    } else {
                        f2 = 1.0f;
                    }
                    i18 = options.inSampleSize;
                    float f17 = i18;
                    int iCeil7 = (int) Math.ceil(i23 / f17);
                    int iCeil8 = (int) Math.ceil(i24 / f17);
                    iRound = Math.round(iCeil7 * f2);
                    iRound2 = Math.round(iCeil8 * f2);
                    if (Log.isLoggable("Downsampler", 2)) {
                        StringBuilder sbR5 = a0.c.r("Calculated target [", iRound, iRound2, "x", "] for source [");
                        okio.a.t(sbR5, i23, "x", i24, "], sampleSize: ");
                        sbR5.append(i18);
                        sbR5.append(", targetDensity: ");
                        sbR5.append(options.inTargetDensity);
                        sbR5.append(str2);
                        sbR5.append(options.inDensity);
                        sbR5.append(", density multiplier: ");
                        sbR5.append(f2);
                        Log.v("Downsampler", sbR5.toString());
                    }
                    i16 = iRound;
                    i14 = iRound2;
                } else {
                    i17 = options.inTargetDensity;
                    if (i17 > 0) {
                        z15 = z13;
                    } else {
                        z15 = z13;
                    }
                    if (z15) {
                        f2 = i17 / options.inDensity;
                    } else {
                        f2 = 1.0f;
                    }
                    i18 = options.inSampleSize;
                    float f18 = i18;
                    int iCeil9 = (int) Math.ceil(i23 / f18);
                    int iCeil10 = (int) Math.ceil(i24 / f18);
                    iRound = Math.round(iCeil9 * f2);
                    iRound2 = Math.round(iCeil10 * f2);
                    if (Log.isLoggable("Downsampler", 2)) {
                        StringBuilder sbR6 = a0.c.r("Calculated target [", iRound, iRound2, "x", "] for source [");
                        okio.a.t(sbR6, i23, "x", i24, "], sampleSize: ");
                        sbR6.append(i18);
                        sbR6.append(", targetDensity: ");
                        sbR6.append(options.inTargetDensity);
                        sbR6.append(str2);
                        sbR6.append(options.inDensity);
                        sbR6.append(", density multiplier: ");
                        sbR6.append(f2);
                        Log.v("Downsampler", sbR6.toString());
                    }
                    i16 = iRound;
                    i14 = iRound2;
                }
                if (i16 > 0) {
                    bVar2 = bVar;
                } else {
                    bVar2 = bVar;
                }
                if (jVar != null) {
                    if (jVar == x2.j.f10414a) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    if (z16) {
                        named = ColorSpace.Named.DISPLAY_P3;
                    } else {
                        named = ColorSpace.Named.SRGB;
                    }
                    options.inPreferredColorSpace = ColorSpace.get(named);
                }
                bitmapC = c(aVar, options, nVar, bVar2);
                nVar.b(bVar2, bitmapC);
                if (Log.isLoggable("Downsampler", 2)) {
                    StringBuilder sb4 = new StringBuilder("Decoded ");
                    sb4.append(d(bitmapC));
                    sb4.append(" from [");
                    sb4.append(i23);
                    sb4.append("x");
                    a0.c.z(sb4, i24, "] ", str, " with inBitmap ");
                    sb4.append(d(options.inBitmap));
                    sb4.append(" for [");
                    sb4.append(i7);
                    sb4.append("x");
                    sb4.append(i10);
                    sb4.append("], sample size: ");
                    sb4.append(options.inSampleSize);
                    sb4.append(str2);
                    sb4.append(options.inDensity);
                    sb4.append(str3);
                    sb4.append(options.inTargetDensity);
                    sb4.append(", thread: ");
                    sb4.append(Thread.currentThread().getName());
                    sb4.append(", duration: ");
                    sb4.append(s3.i.a(j3));
                    Log.v("Downsampler", sb4.toString());
                }
                if (bitmapC == null) {
                    return null;
                }
                bitmapC.setDensity(this.f6034b.densityDpi);
                switch (i15) {
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                        matrix = new Matrix();
                        switch (i15) {
                            case 2:
                                matrix.setScale(-1.0f, 1.0f);
                                break;
                            case 3:
                                matrix.setRotate(180.0f);
                                break;
                            case 4:
                                matrix.setRotate(180.0f);
                                matrix.postScale(-1.0f, 1.0f);
                                break;
                            case 5:
                                matrix.setRotate(90.0f);
                                matrix.postScale(-1.0f, 1.0f);
                                break;
                            case 6:
                                matrix.setRotate(90.0f);
                                break;
                            case 7:
                                matrix.setRotate(-90.0f);
                                matrix.postScale(-1.0f, 1.0f);
                                break;
                            case 8:
                                matrix.setRotate(-90.0f);
                                break;
                        }
                        RectF rectF3 = new RectF(0.0f, 0.0f, bitmapC.getWidth(), bitmapC.getHeight());
                        matrix.mapRect(rectF3);
                        int iRound9 = Math.round(rectF3.width());
                        int iRound10 = Math.round(rectF3.height());
                        if (bitmapC.getConfig() != null) {
                            config2 = bitmapC.getConfig();
                        } else {
                            config2 = Bitmap.Config.ARGB_8888;
                        }
                        Bitmap bitmapH3 = bVar2.h(iRound9, iRound10, config2);
                        matrix.postTranslate(-rectF3.left, -rectF3.top);
                        bitmapH3.setHasAlpha(bitmapC.hasAlpha());
                        z.a(bitmapC, bitmapH3, matrix);
                        bitmap = bitmapH3;
                        break;
                    default:
                        bitmap = bitmapC;
                        break;
                }
                if (bitmapC.equals(bitmap)) {
                    return bitmap;
                }
                bVar2.i(bitmapC);
                return bitmap;
        }
    }
}
