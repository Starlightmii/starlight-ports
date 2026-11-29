package com.oplus.systemui.plugins.r8;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import com.oplus.systemui.plugins.R;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class fr {
    public static final C0248i0 f;
    public static final C0248i0 g;
    public static final C0248i0 i;
    public static final C0248i0 j;
    public static final C0248i0 k;
    public static final C0248i0 l;
    public static final C0248i0 m;
    public static final C0248i0 p;
    public static final C0248i0 q;
    public static final C0248i0 r;
    public static Context u;
    public static final float[] a = {0.0f, 0.6f, 0.0f};
    public static final float[] b = {0.3f, 0.0f, 0.1f, 1.0f};
    public static final double[][] c = {new double[]{0.401288d, 0.650173d, -0.051461d}, new double[]{-0.250268d, 1.204414d, 0.045854d}, new double[]{-0.002079d, 0.048952d, 0.953127d}};
    public static final double[][] d = {new double[]{0.41233895d, 0.35762064d, 0.18051042d}, new double[]{0.2126d, 0.7152d, 0.0722d}, new double[]{0.01932141d, 0.11916382d, 0.95034478d}};
    public static final double[] e = {95.047d, 100.0d, 108.883d};
    public static final Object h = new Object();
    public static final N9 n = new N9(false);
    public static final N9 o = new N9(true);
    public static final C0730z8 s = new C0730z8(16);
    public static final Object t = new Object();

    static {
        int i2 = 12;
        f = new C0248i0(i2, "UNDEFINED");
        g = new C0248i0(i2, "REUSABLE_CLAIMED");
        i = new C0248i0(i2, "COMPLETING_ALREADY");
        j = new C0248i0(i2, "COMPLETING_WAITING_CHILDREN");
        k = new C0248i0(i2, "COMPLETING_RETRY");
        l = new C0248i0(i2, "TOO_LATE_TO_CANCEL");
        m = new C0248i0(i2, "SEALED");
        p = new C0248i0(i2, "NULL");
        q = new C0248i0(i2, "UNINITIALIZED");
        r = new C0248i0(i2, "DONE");
    }

    public static double[] A(int i2) {
        double dB = B((i2 >> 16) & 255);
        double dB2 = B((i2 >> 8) & 255);
        double dB3 = B(i2 & 255);
        double[][] dArr = d;
        double[] dArr2 = dArr[0];
        double d2 = (dArr2[2] * dB3) + (dArr2[1] * dB2) + (dArr2[0] * dB);
        double[] dArr3 = dArr[1];
        double d3 = (dArr3[2] * dB3) + (dArr3[1] * dB2) + (dArr3[0] * dB);
        double[] dArr4 = dArr[2];
        double d4 = (dArr4[2] * dB3) + (dArr4[1] * dB2) + (dArr4[0] * dB);
        double[] dArr5 = e;
        double d5 = d2 / dArr5[0];
        double d6 = d3 / dArr5[1];
        double d7 = d4 / dArr5[2];
        double dZ = z(d5);
        double dZ2 = z(d6);
        return new double[]{(116.0d * dZ2) - 16.0d, (dZ - dZ2) * 500.0d, (dZ2 - z(d7)) * 200.0d};
    }

    public static double B(int i2) {
        double d2 = ((double) i2) / 255.0d;
        return (d2 <= 0.040449936d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d)) * 100.0d;
    }

    public static void C(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
        }
    }

    public static E0 D(com.airbnb.lottie.parser.moshi.b bVar, C0346lf c0346lf) {
        return new E0(AbstractC0039ae.a(bVar, c0346lf, 1.0f, P3.h, false), 0);
    }

    public static F0 E(com.airbnb.lottie.parser.moshi.a aVar, C0346lf c0346lf, boolean z) {
        return new F0(AbstractC0039ae.a(aVar, c0346lf, z ? AbstractC0579tp.c() : 1.0f, P3.j, false));
    }

    public static E0 F(com.airbnb.lottie.parser.moshi.b bVar, C0346lf c0346lf, int i2) {
        Gb gb = new Gb();
        gb.b = i2;
        ArrayList arrayListA = AbstractC0039ae.a(bVar, c0346lf, 1.0f, gb, false);
        for (int i3 = 0; i3 < arrayListA.size(); i3++) {
            Xd xd = (Xd) arrayListA.get(i3);
            Eb eb = (Eb) xd.b;
            Eb eb2 = (Eb) xd.c;
            if (eb != null && eb2 != null) {
                float[] fArr = eb.a;
                int length = fArr.length;
                float[] fArr2 = eb2.a;
                if (length != fArr2.length) {
                    int length2 = fArr.length + fArr2.length;
                    float[] fArr3 = new float[length2];
                    System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
                    System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
                    Arrays.sort(fArr3);
                    float f2 = Float.NaN;
                    int i4 = 0;
                    for (int i5 = 0; i5 < length2; i5++) {
                        float f3 = fArr3[i5];
                        if (f3 != f2) {
                            fArr3[i4] = f3;
                            i4++;
                            f2 = fArr3[i5];
                        }
                    }
                    float[] fArrCopyOfRange = Arrays.copyOfRange(fArr3, 0, i4);
                    xd = new Xd(eb.b(fArrCopyOfRange), eb2.b(fArrCopyOfRange));
                }
            }
            arrayListA.set(i3, xd);
        }
        return new E0(arrayListA, 1);
    }

    public static E0 G(com.airbnb.lottie.parser.moshi.b bVar, C0346lf c0346lf) {
        return new E0(AbstractC0039ae.a(bVar, c0346lf, 1.0f, P3.k, false), 2);
    }

    public static E0 H(com.airbnb.lottie.parser.moshi.b bVar, C0346lf c0346lf) {
        return new E0(AbstractC0039ae.a(bVar, c0346lf, AbstractC0579tp.c(), P3.o, true), 3);
    }

    public static byte[] I(InputStream inputStream, int i2) throws IOException {
        byte[] bArr = new byte[i2];
        int i3 = 0;
        while (i3 < i2) {
            int i4 = inputStream.read(bArr, i3, i2 - i3);
            if (i4 < 0) {
                throw new IllegalStateException(AbstractC0517rj.h(i2, "Not enough bytes to read: "));
            }
            i3 += i4;
        }
        return bArr;
    }

    public static byte[] J(FileInputStream fileInputStream, int i2, int i3) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i3];
            byte[] bArr2 = new byte[2048];
            int i4 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i4 < i2) {
                int i5 = fileInputStream.read(bArr2);
                if (i5 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i2 + " bytes");
                }
                inflater.setInput(bArr2, 0, i5);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i3 - iInflate);
                    i4 += i5;
                } catch (DataFormatException e2) {
                    throw new IllegalStateException(e2.getMessage());
                }
            }
            if (i4 == i2) {
                if (!inflater.finished()) {
                    throw new IllegalStateException("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i2 + " actual=" + i4);
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    public static long K(InputStream inputStream, int i2) throws IOException {
        byte[] bArrI = I(inputStream, i2);
        long j2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j2 += ((long) (bArrI[i3] & 255)) << (i3 * 8);
        }
        return j2;
    }

    public static final void L(Object obj, Continuation continuation) {
        if (!(continuation instanceof O8)) {
            continuation.resumeWith(obj);
            return;
        }
        O8 o8 = (O8) continuation;
        Throwable thA = Result.a(obj);
        Object v6 = thA == null ? obj : new V6(thA, false);
        kotlinx.coroutines.c cVar = o8.e;
        Continuation continuation2 = o8.f;
        continuation2.getContext();
        if (cVar.C()) {
            o8.g = v6;
            o8.d = 1;
            o8.e.A(continuation2.getContext(), o8);
            return;
        }
        U9 u9A = AbstractC0745zn.a();
        if (u9A.c >= 4294967296L) {
            o8.g = v6;
            o8.d = 1;
            u9A.E(o8);
            return;
        }
        u9A.F(true);
        try {
            InterfaceC0066bd interfaceC0066bd = (InterfaceC0066bd) continuation2.getContext().get(C0038ad.b);
            if (interfaceC0066bd == null || interfaceC0066bd.a()) {
                Object obj2 = o8.h;
                CoroutineContext context = continuation2.getContext();
                Object objC = kotlinx.coroutines.internal.b.c(context, obj2);
                Vo voC = objC != kotlinx.coroutines.internal.b.a ? kotlinx.coroutines.b.c(continuation2, context, objC) : null;
                try {
                    continuation2.resumeWith(obj);
                    Unit unit = Unit.a;
                    if (voC == null || voC.S()) {
                        kotlinx.coroutines.internal.b.a(context, objC);
                    }
                } catch (Throwable th) {
                    if (voC == null || voC.S()) {
                        kotlinx.coroutines.internal.b.a(context, objC);
                    }
                    throw th;
                }
            } else {
                CancellationException cancellationExceptionU = ((C0261id) interfaceC0066bd).u();
                o8.b(v6, cancellationExceptionU);
                o8.resumeWith(kotlin.b.a(cancellationExceptionU));
            }
            while (u9A.H()) {
            }
        } catch (Throwable th2) {
            try {
                o8.f(th2, null);
            } finally {
                u9A.D(true);
            }
        }
    }

    public static void N(Function2 function2, AbstractC0302k abstractC0302k, AbstractC0302k abstractC0302k2) {
        try {
            L(Unit.a, IntrinsicsKt.intercepted(IntrinsicsKt.createCoroutineUnintercepted(function2, abstractC0302k, abstractC0302k2)));
        } catch (Throwable th) {
            abstractC0302k2.resumeWith(kotlin.b.a(th));
            throw th;
        }
    }

    public static Bitmap O(Drawable drawable, int i2, int i3) {
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() != null) {
                return (i2 == bitmapDrawable.getBitmap().getWidth() && i3 == bitmapDrawable.getBitmap().getHeight()) ? bitmapDrawable.getBitmap() : Bitmap.createScaledBitmap(bitmapDrawable.getBitmap(), i2, i3, true);
            }
            throw new IllegalArgumentException("bitmap is null");
        }
        Rect bounds = drawable.getBounds();
        int i4 = bounds.left;
        int i5 = bounds.top;
        int i6 = bounds.right;
        int i7 = bounds.bottom;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        drawable.setBounds(0, 0, i2, i3);
        drawable.draw(new Canvas(bitmapCreateBitmap));
        drawable.setBounds(i4, i5, i6, i7);
        return bitmapCreateBitmap;
    }

    public static final Object P(Object obj) {
        Cc cc;
        Dc dc = obj instanceof Dc ? (Dc) obj : null;
        return (dc == null || (cc = dc.a) == null) ? obj : cc;
    }

    /* JADX WARN: Code duplicated, block: B:212:0x029e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:214:0x02a2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v5, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [boolean] */
    public static void Q(Context context, Executor executor, Li li, boolean z) {
        boolean z2;
        ?? r7;
        FileInputStream fileInputStreamB;
        L8[] l8ArrG;
        ?? r8;
        boolean z3;
        ?? r9;
        boolean z4;
        byte[] bArr;
        int i2;
        K8 k8;
        ?? r10;
        ?? r11;
        boolean z5;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long j2 = dataInputStream.readLong();
                            dataInputStream.close();
                            z5 = j2 == packageInfo.lastUpdateTime;
                            if (z5) {
                                li.a(2, null);
                            }
                        } catch (Throwable th) {
                            try {
                                dataInputStream.close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    } catch (IOException unused) {
                        z5 = false;
                    }
                } else {
                    z5 = false;
                }
                if (z5) {
                    Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                    Ri.b(context, false);
                    return;
                }
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            int i3 = Build.VERSION.SDK_INT;
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            K8 k9 = new K8(assets, executor, li, name, file2);
            byte[] bArr2 = (byte[]) k9.d;
            if (bArr2 == null) {
                k9.c(3, Integer.valueOf(i3));
            } else {
                try {
                    try {
                        try {
                            if (file2.exists()) {
                                if (!file2.canWrite()) {
                                    k9.c(4, null);
                                }
                                if (z4 || !z) {
                                    r11 = 0;
                                } else {
                                    r11 = r10;
                                }
                                Ri.b(context, r11);
                            }
                            try {
                                file2.createNewFile();
                            } catch (IOException unused2) {
                                z2 = true;
                                k9.c(4, null);
                                z4 = false;
                                r10 = z2;
                            }
                            fileInputStreamB = k9.b(assets, "dexopt/baseline.prof");
                        } catch (FileNotFoundException e2) {
                            li.a(6, e2);
                            fileInputStreamB = null;
                        } catch (IOException e3) {
                            li.a(7, e3);
                            fileInputStreamB = null;
                        }
                        if (fileInputStreamB != null) {
                            try {
                                try {
                                    if (!Arrays.equals((byte[]) r7, I(fileInputStreamB, 4))) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    l8ArrG = androidx.profileinstaller.a.g(fileInputStreamB, I(fileInputStreamB, 4), (String) k9.g);
                                    try {
                                        fileInputStreamB.close();
                                    } catch (IOException e4) {
                                        li.a(7, e4);
                                    }
                                    k9.h = l8ArrG;
                                } catch (IllegalStateException e5) {
                                    li.a(8, e5);
                                    fileInputStreamB.close();
                                    l8ArrG = null;
                                }
                            } catch (IOException e6) {
                                li.a(7, e6);
                                fileInputStreamB.close();
                                l8ArrG = null;
                            }
                        }
                    } catch (IOException e7) {
                        li.a(7, e7);
                    }
                    L8[] l8Arr = (L8[]) k9.h;
                    if (l8Arr != null && (i2 = Build.VERSION.SDK_INT) <= 34 && (i2 == 33 || i2 == 34)) {
                        try {
                            FileInputStream fileInputStreamB2 = k9.b(assets, "dexopt/baseline.profm");
                            if (fileInputStreamB2 != null) {
                                try {
                                    if (!Arrays.equals(androidx.profileinstaller.a.b, I(fileInputStreamB2, 4))) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    k9.h = androidx.profileinstaller.a.d(fileInputStreamB2, I(fileInputStreamB2, 4), bArr2, l8Arr);
                                    fileInputStreamB2.close();
                                    k8 = k9;
                                } catch (Throwable th3) {
                                    try {
                                        fileInputStreamB2.close();
                                        throw th3;
                                    } catch (Throwable th4) {
                                        th3.addSuppressed(th4);
                                        throw th3;
                                    }
                                }
                            } else {
                                if (fileInputStreamB2 != null) {
                                    fileInputStreamB2.close();
                                }
                                k8 = null;
                            }
                        } catch (FileNotFoundException e8) {
                            li.a(9, e8);
                            k8 = null;
                        } catch (IOException e9) {
                            li.a(7, e9);
                            k8 = null;
                        } catch (IllegalStateException e10) {
                            k9.h = null;
                            li.a(8, e10);
                            k8 = null;
                        }
                        if (k8 != null) {
                            k9 = k8;
                        }
                    }
                    Li li2 = (Li) k9.c;
                    L8[] l8Arr2 = (L8[]) k9.h;
                    if (l8Arr2 != null && (bArr = (byte[]) k9.d) != null) {
                        if (!k9.a) {
                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                        }
                        try {
                            ?? byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                byteArrayOutputStream.write(r7);
                                byteArrayOutputStream.write(bArr);
                                if (androidx.profileinstaller.a.i(byteArrayOutputStream, bArr, l8Arr2)) {
                                    k9.e = byteArrayOutputStream.toByteArray();
                                    byteArrayOutputStream.close();
                                    k9.h = null;
                                } else {
                                    li2.a(5, null);
                                    k9.h = null;
                                    byteArrayOutputStream.close();
                                }
                            } catch (Throwable th5) {
                                try {
                                    byteArrayOutputStream.close();
                                    throw th5;
                                } catch (Throwable th6) {
                                    th5.addSuppressed(th6);
                                    throw th5;
                                }
                            }
                        } catch (IOException e11) {
                            li2.a(7, e11);
                        } catch (IllegalStateException e12) {
                            li2.a(8, e12);
                        }
                    }
                    byte[] bArr3 = (byte[]) k9.e;
                    if (bArr3 == null) {
                        z3 = false;
                        r9 = 1;
                    } else {
                        try {
                            if (!k9.a) {
                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                            }
                            try {
                                try {
                                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr3);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream((File) k9.f);
                                        try {
                                            try {
                                                byte[] bArr4 = new byte[512];
                                                while (true) {
                                                    int i4 = byteArrayInputStream.read(bArr4);
                                                    if (i4 <= 0) {
                                                        break;
                                                    } else {
                                                        fileOutputStream.write(bArr4, 0, i4);
                                                    }
                                                    Throwable th7 = th;
                                                    try {
                                                        fileOutputStream.close();
                                                        throw th7;
                                                    } catch (Throwable th8) {
                                                        th7.addSuppressed(th8);
                                                        throw th7;
                                                    }
                                                }
                                                r9 = 1;
                                                try {
                                                    k9.c(1, null);
                                                    fileOutputStream.close();
                                                    byteArrayInputStream.close();
                                                    k9.e = null;
                                                    k9.h = null;
                                                    z3 = true;
                                                } catch (Throwable th9) {
                                                    th = th9;
                                                }
                                            } catch (Throwable th10) {
                                                th = th10;
                                                Throwable th11 = th;
                                                try {
                                                    byteArrayInputStream.close();
                                                    throw th11;
                                                } catch (Throwable th12) {
                                                    th11.addSuppressed(th12);
                                                    throw th11;
                                                }
                                            }
                                        } catch (Throwable th13) {
                                            th = th13;
                                        }
                                    } catch (Throwable th14) {
                                        th = th14;
                                    }
                                } catch (FileNotFoundException e13) {
                                    e = e13;
                                    r7 = 1;
                                    k9.c(6, e);
                                    r8 = r7;
                                    k9.e = null;
                                    k9.h = null;
                                    z3 = false;
                                    r9 = r8;
                                } catch (IOException e14) {
                                    e = e14;
                                    r7 = 1;
                                    k9.c(7, e);
                                    r8 = r7;
                                    k9.e = null;
                                    k9.h = null;
                                    z3 = false;
                                    r9 = r8;
                                }
                            } catch (FileNotFoundException e15) {
                                e = e15;
                                k9.c(6, e);
                                r8 = r7;
                                k9.e = null;
                                k9.h = null;
                                z3 = false;
                                r9 = r8;
                            } catch (IOException e16) {
                                e = e16;
                                k9.c(7, e);
                                r8 = r7;
                                k9.e = null;
                                k9.h = null;
                                z3 = false;
                                r9 = r8;
                            }
                        } catch (Throwable th15) {
                            k9.e = null;
                            k9.h = null;
                            throw th15;
                        }
                    }
                    if (z3) {
                        C(packageInfo, filesDir);
                    }
                    z4 = z3;
                    r10 = r9;
                    if (z4) {
                        r11 = 0;
                    } else {
                        r11 = 0;
                    }
                    Ri.b(context, r11);
                } catch (Throwable th16) {
                    try {
                        fileInputStreamB.close();
                        throw th16;
                    } catch (IOException e17) {
                        li.a(7, e17);
                        throw th16;
                    }
                }
                k9.a = true;
                r7 = androidx.profileinstaller.a.a;
            }
            z2 = true;
            z4 = false;
            r10 = z2;
            if (z4) {
                r11 = 0;
            } else {
                r11 = 0;
            }
            Ri.b(context, r11);
        } catch (PackageManager.NameNotFoundException e18) {
            li.a(7, e18);
            Ri.b(context, false);
        }
    }

    public static void R(ByteArrayOutputStream byteArrayOutputStream, long j2, int i2) throws IOException {
        byte[] bArr = new byte[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bArr[i3] = (byte) ((j2 >> (i3 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void S(ByteArrayOutputStream byteArrayOutputStream, int i2) throws IOException {
        R(byteArrayOutputStream, i2, 2);
    }

    public static double T(double d2) {
        double d3 = (d2 + 16.0d) / 116.0d;
        double d4 = d3 * d3 * d3;
        if (d4 <= 0.008856451679035631d) {
            d4 = ((d3 * 116.0d) - 16.0d) / 903.2962962962963d;
        }
        return d4 * 100.0d;
    }

    public static final float a(float[] fArr, int i2, float f2) {
        return (i2 < 0 || i2 >= fArr.length) ? f2 : fArr[i2];
    }

    public static final void b(float f2, float f3, float f4, float f5, float f6, float f7, float[] fArr, int i2, int i3) {
        float f8 = (f5 + f4) * 2.0f;
        float f9 = (f7 + f6) * 2.0f;
        float f10 = f2 + f3;
        float f11 = f10 * f8;
        if (f11 > f4) {
            float f12 = f3 * f8;
            fArr[i2] = (((f11 - f4) + f6) - f12) / f9;
            fArr[i3] = f12 / f9;
            return;
        }
        float f13 = f4 - f11;
        if (f10 <= 0.0f) {
            fArr[i2] = f2;
            fArr[i3] = f3;
        } else {
            float f14 = (f6 - f13) / f9;
            fArr[i2] = (f2 * f14) / f10;
            fArr[i3] = (f14 * f3) / f10;
        }
    }

    public static final void c(B2 b2, int i2) {
        Intrinsics.checkNotNullParameter(b2, "<this>");
        int[] iArr = new int[i2];
        b2.getClass();
        Intrinsics.checkNotNullParameter(iArr, "<set-?>");
        b2.b = iArr;
        Object[] objArr = new Object[i2];
        Intrinsics.checkNotNullParameter(objArr, "<set-?>");
        b2.c = objArr;
    }

    /* JADX WARN: Code duplicated, block: B:179:0x0274  */
    /* JADX WARN: Code duplicated, block: B:196:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:198:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:200:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:202:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:224:0x0354  */
    /* JADX WARN: Code duplicated, block: B:226:0x036e  */
    /* JADX WARN: Code duplicated, block: B:228:0x0372  */
    /* JADX WARN: Code duplicated, block: B:232:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:243:0x0402  */
    /* JADX WARN: Code duplicated, block: B:397:0x0690  */
    /* JADX WARN: Code duplicated, block: B:398:0x0693  */
    /* JADX WARN: Code duplicated, block: B:401:0x0699  */
    /* JADX WARN: Code duplicated, block: B:402:0x069c  */
    /* JADX WARN: Code duplicated, block: B:404:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:406:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:409:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:411:0x06b4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:420:0x06cf A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:74:0x010f  */
    public static void d(F7 f7, C0680xe c0680xe, int i2) {
        int i3;
        U5[] u5Arr;
        int i4;
        float f2;
        boolean z;
        boolean z2;
        boolean z3;
        C0478q7[] c0478q7Arr;
        E7 e7;
        C0680xe c0680xe2;
        C0131dm c0131dm;
        C0478q7 c0478q7;
        C0131dm c0131dm2;
        int i5;
        C0478q7 c0478q8;
        C0131dm c0131dm3;
        C0131dm c0131dm4;
        E7 e8;
        int i6;
        C0478q7[] c0478q7Arr2;
        int i7;
        C0478q7 c0478q9;
        C0478q7 c0478q10;
        C0131dm c0131dm5;
        C0478q7 c0478q11;
        C0131dm c0131dm6;
        int size;
        ArrayList arrayList;
        float f3;
        float f4;
        C0131dm c0131dm7;
        C0131dm c0131dm8;
        C0131dm c0131dm9;
        C0131dm c0131dm10;
        A2 a2K;
        float f5;
        boolean z4;
        C0478q7 c0478q12;
        E7 e9;
        int i8;
        int i9;
        E7 e10;
        float f6;
        F7 f8 = f7;
        if (i2 == 0) {
            i3 = f8.l0;
            u5Arr = f8.o0;
            i4 = 0;
        } else {
            i3 = f8.m0;
            u5Arr = f8.n0;
            i4 = 2;
        }
        int i10 = i3;
        U5[] u5Arr2 = u5Arr;
        int i11 = 0;
        while (i11 < i10) {
            U5 u5 = u5Arr2[i11];
            boolean z5 = u5.q;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.d;
            E7 e11 = u5.a;
            int i12 = 8;
            if (z5) {
                f2 = 0.0f;
            } else {
                int i13 = u5.l;
                int i14 = i13 * 2;
                E7 e12 = e11;
                E7 e13 = e12;
                boolean z6 = false;
                f2 = 0.0f;
                while (!z6) {
                    u5.i++;
                    e12.c0[i13] = null;
                    e12.b0[i13] = null;
                    int i15 = e12.W;
                    C0478q7[] c0478q7Arr3 = e12.F;
                    if (i15 != i12) {
                        e12.f(i13);
                        c0478q7Arr3[i14].b();
                        int i16 = i14 + 1;
                        c0478q7Arr3[i16].b();
                        c0478q7Arr3[i14].b();
                        c0478q7Arr3[i16].b();
                        if (u5.b == null) {
                            u5.b = e12;
                        }
                        u5.d = e12;
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = e12.I[i13];
                        if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour) {
                            int i17 = e12.l[i13];
                            i9 = i13;
                            if (i17 == 0 || i17 == 3 || i17 == 2) {
                                u5.j++;
                                float f9 = e12.a0[i9];
                                if (f9 > 0.0f) {
                                    f6 = f9;
                                    u5.k += f6;
                                } else {
                                    f6 = f9;
                                }
                                if (e12.W != 8 && constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour && (i17 == 0 || i17 == 3)) {
                                    if (f6 < 0.0f) {
                                        u5.n = true;
                                    } else {
                                        u5.o = true;
                                    }
                                    if (u5.h == null) {
                                        u5.h = new ArrayList();
                                    }
                                    u5.h.add(e12);
                                }
                                if (u5.f == null) {
                                    u5.f = e12;
                                }
                                E7 e14 = u5.g;
                                if (e14 != null) {
                                    e14.b0[i9] = e12;
                                }
                                u5.g = e12;
                            }
                            if (i9 == 0) {
                                if (e12.j == 0 && e12.m == 0) {
                                    int i18 = e12.n;
                                }
                            } else if (e12.k == 0 && e12.p == 0) {
                                int i19 = e12.q;
                            }
                        } else {
                            i9 = i13;
                            i14 = i14;
                        }
                    } else {
                        i9 = i13;
                        i14 = i14;
                    }
                    if (e13 != e12) {
                        e13.c0[i9] = e12;
                    }
                    C0478q7 c0478q13 = c0478q7Arr3[i14 + 1].d;
                    if (c0478q13 != null) {
                        e10 = c0478q13.b;
                        C0478q7 c0478q14 = e10.F[i14].d;
                        if (c0478q14 == null || c0478q14.b != e12) {
                            e10 = null;
                        }
                    } else {
                        e10 = null;
                    }
                    if (e10 == null) {
                        e10 = e12;
                        z6 = true;
                    }
                    e13 = e12;
                    i14 = i14;
                    i12 = 8;
                    e12 = e10;
                    i13 = i9;
                }
                int i20 = i13;
                int i21 = i14;
                E7 e15 = u5.b;
                if (e15 != null) {
                    e15.F[i21].b();
                }
                E7 e16 = u5.d;
                if (e16 != null) {
                    e16.F[i21 + 1].b();
                }
                u5.c = e12;
                if (i20 == 0 && u5.m) {
                    u5.e = e12;
                } else {
                    u5.e = e11;
                }
                u5.p = u5.o && u5.n;
            }
            u5.q = true;
            E7 e17 = u5.c;
            E7 e18 = u5.b;
            E7 e19 = u5.d;
            E7 e20 = u5.e;
            float f10 = u5.k;
            boolean z7 = f8.I[i2] == ConstraintWidget$DimensionBehaviour.c;
            if (i2 == 0) {
                int i22 = e20.Y;
                boolean z8 = i22 == 0;
                z2 = i22 == 1;
                z3 = i22 == 2;
                z = z8;
            } else {
                int i23 = e20.Z;
                z = i23 == 0;
                z2 = i23 == 1;
                z3 = i23 == 2;
            }
            boolean z9 = z2;
            boolean z10 = false;
            while (true) {
                c0478q7Arr = f8.F;
                if (z10) {
                    break;
                }
                C0478q7 c0478q15 = e11.F[i4];
                int i24 = z3 ? 1 : 4;
                int iB = c0478q15.b();
                boolean z11 = z3;
                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = e11.I;
                boolean z12 = constraintWidget$DimensionBehaviourArr[i2] == constraintWidget$DimensionBehaviour && e11.l[i2] == 0;
                C0478q7 c0478q16 = c0478q15.d;
                if (c0478q16 != null && e11 != e11) {
                    iB = c0478q16.b() + iB;
                }
                int i25 = iB;
                if (z11 && e11 != e11 && e11 != e18) {
                    i24 = 5;
                }
                int i26 = i10;
                C0478q7 c0478q17 = c0478q15.d;
                if (c0478q17 != null) {
                    if (e11 == e18) {
                        c0680xe.f(c0478q15.g, c0478q17.g, i25, 6);
                    } else {
                        c0680xe.f(c0478q15.g, c0478q17.g, i25, 8);
                    }
                    c0680xe.e(c0478q15.g, c0478q15.d.g, i25, (!z12 || z11) ? i24 : 5);
                } else {
                    u5Arr2 = u5Arr2;
                    i4 = i4;
                }
                C0478q7[] c0478q7Arr4 = e11.F;
                if (z7) {
                    if (e11.W == 8 || constraintWidget$DimensionBehaviourArr[i2] != constraintWidget$DimensionBehaviour) {
                        i8 = 0;
                    } else {
                        i8 = 0;
                        c0680xe.f(c0478q7Arr4[i4 + 1].g, c0478q7Arr4[i4].g, 0, 5);
                    }
                    c0680xe.f(c0478q7Arr4[i4].g, c0478q7Arr[i4].g, i8, 8);
                }
                C0478q7 c0478q18 = c0478q7Arr4[i4 + 1].d;
                if (c0478q18 != null) {
                    e9 = c0478q18.b;
                    C0478q7 c0478q19 = e9.F[i4].d;
                    if (c0478q19 == null || c0478q19.b != e11) {
                        e9 = null;
                    }
                } else {
                    e9 = null;
                }
                if (e9 != null) {
                    e11 = e9;
                } else {
                    z10 = true;
                }
                i10 = i26;
                z3 = z11;
                u5Arr2 = u5Arr2;
                i4 = i4;
            }
            boolean z13 = z3;
            int i27 = i10;
            U5[] u5Arr3 = u5Arr2;
            int i28 = i4;
            if (e19 != null) {
                int i29 = i28 + 1;
                if (e17.F[i29].d != null) {
                    C0478q7 c0478q20 = e19.F[i29];
                    if (e19.I[i2] == constraintWidget$DimensionBehaviour && e19.l[i2] == 0 && !z13) {
                        C0478q7 c0478q21 = c0478q20.d;
                        if (c0478q21.b == f8) {
                            c0680xe.e(c0478q20.g, c0478q21.g, -c0478q20.b(), 5);
                        } else if (z13) {
                            c0478q12 = c0478q20.d;
                            if (c0478q12.b == f8) {
                                c0680xe.e(c0478q20.g, c0478q12.g, -c0478q20.b(), 4);
                            }
                        }
                    } else if (z13) {
                        c0478q12 = c0478q20.d;
                        if (c0478q12.b == f8) {
                            c0680xe.e(c0478q20.g, c0478q12.g, -c0478q20.b(), 4);
                        }
                    }
                    c0680xe.g(c0478q20.g, e17.F[i29].d.g, -c0478q20.b(), 6);
                }
            }
            if (z7 != 0) {
                int i30 = i28 + 1;
                C0131dm c0131dm11 = c0478q7Arr[i30].g;
                C0478q7 c0478q22 = e17.F[i30];
                c0680xe.f(c0131dm11, c0478q22.g, c0478q22.b(), 8);
            }
            ArrayList arrayList2 = u5.h;
            if (arrayList2 != null && (size = arrayList2.size()) > 1) {
                if (u5.n && !u5.p) {
                    f10 = u5.j;
                }
                E7 e21 = null;
                float f11 = f2;
                int i31 = 0;
                while (i31 < size) {
                    E7 e22 = (E7) arrayList2.get(i31);
                    float f12 = e22.a0[i2];
                    C0478q7[] c0478q7Arr5 = e22.F;
                    if (f12 >= f2) {
                        arrayList = arrayList2;
                        if (f12 == f2) {
                            z4 = false;
                            c0680xe.e(c0478q7Arr5[i28 + 1].g, c0478q7Arr5[i28].g, 0, 8);
                            size = size;
                            f4 = f2;
                            i31 = i31;
                        } else {
                            if (e21 != null) {
                                C0478q7[] c0478q7Arr6 = e21.F;
                                c0131dm7 = c0478q7Arr6[i28].g;
                                int i32 = i28 + 1;
                                c0131dm8 = c0478q7Arr6[i32].g;
                                c0131dm9 = c0478q7Arr5[i28].g;
                                c0131dm10 = c0478q7Arr5[i32].g;
                                a2K = c0680xe.k();
                                f3 = f12;
                                f5 = f2;
                                a2K.b = f5;
                                f4 = f5;
                                if (f10 != f5 || f11 == f3) {
                                    a2K.d.b(c0131dm7, 1.0f);
                                    a2K.d.b(c0131dm8, -1.0f);
                                    a2K.d.b(c0131dm10, 1.0f);
                                    a2K.d.b(c0131dm9, -1.0f);
                                } else if (f11 == f4) {
                                    a2K.d.b(c0131dm7, 1.0f);
                                    a2K.d.b(c0131dm8, -1.0f);
                                } else if (f12 == f2) {
                                    a2K.d.b(c0131dm9, 1.0f);
                                    a2K.d.b(c0131dm10, -1.0f);
                                } else {
                                    float f13 = (f11 / f10) / (f3 / f10);
                                    a2K.d.b(c0131dm7, 1.0f);
                                    a2K.d.b(c0131dm8, -1.0f);
                                    a2K.d.b(c0131dm10, f13);
                                    a2K.d.b(c0131dm9, -f13);
                                }
                                c0680xe.c(a2K);
                            } else {
                                f3 = f12;
                                f4 = f2;
                                i31 = i31;
                            }
                            e21 = e22;
                            f11 = f3;
                        }
                    } else {
                        if (u5.p) {
                            arrayList = arrayList2;
                            z4 = false;
                            c0680xe.e(c0478q7Arr5[i28 + 1].g, c0478q7Arr5[i28].g, 0, 4);
                        } else {
                            f12 = 1.0f;
                            arrayList = arrayList2;
                            if (f12 == f2) {
                                z4 = false;
                                c0680xe.e(c0478q7Arr5[i28 + 1].g, c0478q7Arr5[i28].g, 0, 8);
                            } else {
                                if (e21 != null) {
                                    C0478q7[] c0478q7Arr7 = e21.F;
                                    c0131dm7 = c0478q7Arr7[i28].g;
                                    int i33 = i28 + 1;
                                    c0131dm8 = c0478q7Arr7[i33].g;
                                    c0131dm9 = c0478q7Arr5[i28].g;
                                    c0131dm10 = c0478q7Arr5[i33].g;
                                    a2K = c0680xe.k();
                                    f3 = f12;
                                    f5 = f2;
                                    a2K.b = f5;
                                    f4 = f5;
                                    if (f10 != f5) {
                                        a2K.d.b(c0131dm7, 1.0f);
                                        a2K.d.b(c0131dm8, -1.0f);
                                        a2K.d.b(c0131dm10, 1.0f);
                                        a2K.d.b(c0131dm9, -1.0f);
                                    } else {
                                        a2K.d.b(c0131dm7, 1.0f);
                                        a2K.d.b(c0131dm8, -1.0f);
                                        a2K.d.b(c0131dm10, 1.0f);
                                        a2K.d.b(c0131dm9, -1.0f);
                                    }
                                    c0680xe.c(a2K);
                                } else {
                                    f3 = f12;
                                    f4 = f2;
                                    i31 = i31;
                                }
                                e21 = e22;
                                f11 = f3;
                            }
                        }
                        size = size;
                        f4 = f2;
                        i31 = i31;
                    }
                    i31++;
                    arrayList2 = arrayList;
                    size = size;
                    f2 = f4;
                }
            }
            if (e18 == null || !(e18 == e19 || z13)) {
                e7 = e19;
                if (!z || e18 == null) {
                    if (z9 && e18 != null) {
                        int i34 = u5.j;
                        boolean z14 = i34 > 0 && u5.i == i34;
                        E7 e23 = e18;
                        E7 e24 = e23;
                        while (e23 != null) {
                            E7 e25 = e23.c0[i2];
                            while (e25 != null && e25.W == 8) {
                                e25 = e25.c0[i2];
                            }
                            if (e23 != e18 && e23 != e7 && e25 != null) {
                                if (e25 == e7) {
                                    e25 = null;
                                }
                                C0478q7[] c0478q7Arr8 = e23.F;
                                C0478q7 c0478q23 = c0478q7Arr8[i28];
                                C0131dm c0131dm12 = c0478q23.g;
                                int i35 = i28 + 1;
                                C0131dm c0131dm13 = e24.F[i35].g;
                                int iB2 = c0478q23.b();
                                int iB3 = c0478q7Arr8[i35].b();
                                if (e25 != null) {
                                    c0478q7 = e25.F[i28];
                                    c0131dm2 = c0478q7.g;
                                    C0478q7 c0478q24 = c0478q7.d;
                                    c0131dm = c0478q24 != null ? c0478q24.g : null;
                                } else {
                                    C0478q7 c0478q25 = e7.F[i28];
                                    C0131dm c0131dm14 = c0478q25 != null ? c0478q25.g : null;
                                    c0131dm = c0478q7Arr8[i35].g;
                                    c0478q7 = c0478q25;
                                    c0131dm2 = c0131dm14;
                                }
                                if (c0478q7 != null) {
                                    iB3 += c0478q7.b();
                                }
                                int iB4 = e24.F[i35].b() + iB2;
                                C0131dm c0131dm15 = c0131dm2;
                                int i36 = iB3;
                                C0131dm c0131dm16 = c0131dm;
                                int i37 = z14 ? 8 : 4;
                                if (c0131dm12 != null && c0131dm13 != null && c0131dm15 != null && c0131dm16 != null) {
                                    c0680xe.b(c0131dm12, c0131dm13, iB4, 0.5f, c0131dm15, c0131dm16, i36, i37);
                                }
                                e25 = e25;
                            }
                            if (e23.W != 8) {
                                e24 = e23;
                            }
                            e23 = e25;
                        }
                        C0478q7 c0478q26 = e18.F[i28];
                        C0478q7 c0478q27 = e11.F[i28].d;
                        int i38 = i28 + 1;
                        C0478q7 c0478q28 = e7.F[i38];
                        C0478q7 c0478q29 = e17.F[i38].d;
                        if (c0478q27 == null) {
                            c0680xe2 = c0680xe;
                        } else {
                            if (e18 != e7) {
                                c0680xe.e(c0478q26.g, c0478q27.g, c0478q26.b(), 5);
                            } else if (c0478q29 != null) {
                                c0680xe2 = c0680xe;
                                c0680xe2.b(c0478q26.g, c0478q27.g, c0478q26.b(), 0.5f, c0478q28.g, c0478q29.g, c0478q28.b(), 5);
                            }
                            c0680xe2 = c0680xe;
                        }
                        if (c0478q29 != null && e18 != e7) {
                            c0680xe2.e(c0478q28.g, c0478q29.g, -c0478q28.b(), 5);
                        }
                    }
                    if ((z || z9) && e18 != null && e18 != e7) {
                        c0478q7Arr2 = e18.F;
                        C0478q7 c0478q30 = c0478q7Arr2[i28];
                        i7 = i28 + 1;
                        c0478q9 = e7.F[i7];
                        c0478q10 = c0478q30.d;
                        if (c0478q10 != null) {
                            c0131dm5 = c0478q10.g;
                        } else {
                            c0131dm5 = null;
                        }
                        c0478q11 = c0478q9.d;
                        if (c0478q11 != null) {
                            c0131dm6 = c0478q11.g;
                        } else {
                            c0131dm6 = null;
                        }
                        if (e17 != e7) {
                            C0478q7 c0478q31 = e17.F[i7].d;
                            c0131dm6 = c0478q31 != null ? c0478q31.g : null;
                        }
                        if (e18 == e7) {
                            c0478q9 = c0478q7Arr2[i7];
                        }
                        if (c0131dm5 == null && c0131dm6 != null) {
                            c0680xe2.b(c0478q30.g, c0131dm5, c0478q30.b(), 0.5f, c0131dm6, c0478q9.g, e7.F[i7].b(), 5);
                        }
                    }
                    i11++;
                    f8 = f7;
                    i10 = i27;
                    u5Arr2 = u5Arr3;
                    i4 = i28;
                } else {
                    int i39 = u5.j;
                    boolean z15 = i39 > 0 && u5.i == i39;
                    E7 e26 = e18;
                    E7 e27 = e26;
                    while (e26 != null) {
                        E7 e28 = e26.c0[i2];
                        while (true) {
                            if (e28 == null) {
                                i5 = 8;
                                break;
                            }
                            i5 = 8;
                            if (e28.W != 8) {
                                break;
                            } else {
                                e28 = e28.c0[i2];
                            }
                        }
                        if (e28 != null || e26 == e7) {
                            C0478q7[] c0478q7Arr9 = e26.F;
                            C0478q7 c0478q32 = c0478q7Arr9[i28];
                            C0131dm c0131dm17 = c0478q32.g;
                            C0478q7 c0478q33 = c0478q32.d;
                            C0131dm c0131dm18 = c0478q33 != null ? c0478q33.g : null;
                            if (e27 != e26) {
                                c0131dm18 = e27.F[i28 + 1].g;
                            } else if (e26 == e18 && e27 == e26) {
                                C0478q7 c0478q34 = e11.F[i28].d;
                                c0131dm18 = c0478q34 != null ? c0478q34.g : null;
                            }
                            int iB5 = c0478q32.b();
                            int i40 = i28 + 1;
                            int iB6 = c0478q7Arr9[i40].b();
                            if (e28 != null) {
                                c0478q8 = e28.F[i28];
                                c0131dm3 = c0478q8.g;
                                c0131dm4 = c0478q7Arr9[i40].g;
                            } else {
                                c0478q8 = e17.F[i40].d;
                                c0131dm3 = c0478q8 != null ? c0478q8.g : null;
                                c0131dm4 = c0478q7Arr9[i40].g;
                            }
                            if (c0478q8 != null) {
                                iB6 += c0478q8.b();
                            }
                            if (e27 != null) {
                                iB5 += e27.F[i40].b();
                            }
                            if (c0131dm17 == null || c0131dm18 == null || c0131dm3 == null || c0131dm4 == null) {
                                e8 = e11;
                                i6 = 8;
                            } else {
                                if (e26 == e18) {
                                    iB5 = e18.F[i28].b();
                                }
                                if (e26 == e7) {
                                    iB6 = e7.F[i40].b();
                                }
                                e8 = e11;
                                i6 = 8;
                                c0680xe.b(c0131dm17, c0131dm18, iB5, 0.5f, c0131dm3, c0131dm4, iB6, z15 ? 8 : 5);
                            }
                        } else {
                            e8 = e11;
                            i6 = i5;
                        }
                        if (e26.W != i6) {
                            e27 = e26;
                        }
                        e26 = e28;
                        e27 = e27;
                        e11 = e8;
                    }
                }
            } else {
                C0478q7 c0478q35 = e11.F[i28];
                int i41 = i28 + 1;
                C0478q7 c0478q36 = e17.F[i41];
                C0478q7 c0478q37 = c0478q35.d;
                C0131dm c0131dm19 = c0478q37 != null ? c0478q37.g : null;
                C0478q7 c0478q38 = c0478q36.d;
                C0131dm c0131dm20 = c0478q38 != null ? c0478q38.g : null;
                C0478q7 c0478q39 = e18.F[i28];
                C0478q7 c0478q40 = e19.F[i41];
                if (c0131dm19 == null || c0131dm20 == null) {
                    e7 = e19;
                } else {
                    C0131dm c0131dm21 = c0131dm19;
                    e7 = e19;
                    c0680xe.b(c0478q39.g, c0131dm21, c0478q39.b(), i2 == 0 ? e20.T : e20.U, c0131dm20, c0478q40.g, c0478q40.b(), 7);
                }
            }
            c0680xe2 = c0680xe;
            if (z) {
                c0478q7Arr2 = e18.F;
                C0478q7 c0478q310 = c0478q7Arr2[i28];
                i7 = i28 + 1;
                c0478q9 = e7.F[i7];
                c0478q10 = c0478q310.d;
                if (c0478q10 != null) {
                    c0131dm5 = c0478q10.g;
                } else {
                    c0131dm5 = null;
                }
                c0478q11 = c0478q9.d;
                if (c0478q11 != null) {
                    c0131dm6 = c0478q11.g;
                } else {
                    c0131dm6 = null;
                }
                if (e17 != e7) {
                    C0478q7 c0478q311 = e17.F[i7].d;
                    c0131dm6 = c0478q311 != null ? c0478q311.g : null;
                }
                if (e18 == e7) {
                    c0478q9 = c0478q7Arr2[i7];
                }
                if (c0131dm5 == null) {
                }
            } else {
                c0478q7Arr2 = e18.F;
                C0478q7 c0478q312 = c0478q7Arr2[i28];
                i7 = i28 + 1;
                c0478q9 = e7.F[i7];
                c0478q10 = c0478q312.d;
                if (c0478q10 != null) {
                    c0131dm5 = c0478q10.g;
                } else {
                    c0131dm5 = null;
                }
                c0478q11 = c0478q9.d;
                if (c0478q11 != null) {
                    c0131dm6 = c0478q11.g;
                } else {
                    c0131dm6 = null;
                }
                if (e17 != e7) {
                    C0478q7 c0478q313 = e17.F[i7].d;
                    c0131dm6 = c0478q313 != null ? c0478q313.g : null;
                }
                if (e18 == e7) {
                    c0478q9 = c0478q7Arr2[i7];
                }
                if (c0131dm5 == null) {
                }
            }
            i11++;
            f8 = f7;
            i10 = i27;
            u5Arr2 = u5Arr3;
            i4 = i28;
        }
    }

    public static int e(int i2, int i3, int i4) {
        return ((i2 & 255) << 16) | (-16777216) | ((i3 & 255) << 8) | (i4 & 255);
    }

    public static int f(int i2, int i3, int i4) {
        return (int) ((((1.0f - Math.min((Math.abs(i3) * 1.0f) / i4, 1.0f)) * i2) / 5.0f) * 2.0f);
    }

    public static void g(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static final void h(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Exception e2) {
            Ze.g("CloseUtils", Intrinsics.stringPlus("close exception:", e2.getMessage()));
        }
    }

    public static void i(Cursor cursor) {
        if (cursor != null) {
            try {
                if (cursor.isClosed()) {
                    return;
                }
                cursor.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static int j(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static byte[] k(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            deflater.end();
            throw th3;
        }
    }

    public static void l(ContentValues contentValues, C0146ea c0146ea, C0146ea c0146ea2) {
        contentValues.clear();
        contentValues.put("module_id", Long.valueOf(c0146ea.moduleId));
        contentValues.put("event_time", Long.valueOf(c0146ea.eventTime));
        contentValues.put("exception", c0146ea.exception);
        contentValues.put("count", Long.valueOf(c0146ea.count + (c0146ea2 == null ? 0L : c0146ea2.count)));
        contentValues.put("module_version", c0146ea.moduleVersion);
        contentValues.put("md5", c0146ea.md5);
        contentValues.put("kv_properties", c0146ea.kvProperties);
    }

    public static final void m(float[] bezier) {
        Intrinsics.checkNotNullParameter(bezier, "bezier");
        int length = bezier.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (i2 % 2 == 0) {
                float f2 = bezier[i2];
                if (f2 < 0.0f) {
                    f2 = 0.0f;
                }
                bezier[i2] = f2;
            }
        }
    }

    public static C0064bb n(Context context) {
        ProviderInfo providerInfo;
        N6 n6;
        ApplicationInfo applicationInfo;
        PackageManager packageManager = context.getPackageManager();
        AbstractC0510rc.e(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            n6 = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArr = packageManager.getPackageInfo(str2, 64).signatures;
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArr) {
                    arrayList.add(signature.toByteArray());
                }
                n6 = new N6(str, Collections.singletonList(arrayList), str2, "emojicompat-emoji-font");
            } catch (PackageManager.NameNotFoundException e2) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e2);
                n6 = null;
            }
        }
        if (n6 == null) {
            return null;
        }
        return new C0064bb(new C0036ab(context, n6));
    }

    public static boolean o(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : fileArrListFiles) {
            z = o(file2) && z;
        }
        return z;
    }

    public static int p(double d2) {
        double d3 = d2 / 100.0d;
        int iRound = (int) Math.round((d3 <= 0.0031308d ? d3 * 12.92d : (Math.pow(d3, 0.4166666666666667d) * 1.055d) - 0.055d) * 255.0d);
        if (iRound < 0) {
            return 0;
        }
        if (iRound > 255) {
            return 255;
        }
        return iRound;
    }

    public static void q(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.endTransaction();
            } catch (Throwable unused) {
            }
        }
    }

    public static int r(Context context, int i2) {
        if (i2 == R.attr.couiColorFocus || i2 == R.attr.couiColorDisable) {
            return Q6.j(s(context, R.attr.couiColorContainerTheme), Color.alpha(s(context, i2)));
        }
        if (i2 != R.attr.couiColorFocusOutline) {
            return s(context, i2);
        }
        return Q6.j(s(context, R.attr.couiColorLabelTheme), Color.alpha(s(context, i2)));
    }

    public static int s(Context context, int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i2});
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    public static ColorStateList t(Context context, int i2) {
        ColorStateList colorStateListA;
        ColorStateList colorStateList;
        Rj rj;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        Sj sj = new Sj(resources, theme);
        synchronized (Tj.c) {
            try {
                SparseArray sparseArray = (SparseArray) Tj.b.get(sj);
                colorStateListA = null;
                if (sparseArray == null || sparseArray.size() <= 0 || (rj = (Rj) sparseArray.get(i2)) == null) {
                    colorStateList = null;
                } else {
                    if (rj.b.equals(resources.getConfiguration())) {
                        if (theme != null || rj.c != 0) {
                            if (theme == null || rj.c != theme.hashCode()) {
                            }
                        }
                        colorStateList = rj.a;
                    }
                    sparseArray.remove(i2);
                    colorStateList = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (colorStateList != null) {
            return colorStateList;
        }
        ThreadLocal threadLocal = Tj.a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i2, typedValue, true);
        int i3 = typedValue.type;
        if (i3 < 28 || i3 > 31) {
            try {
                colorStateListA = P6.a(resources, resources.getXml(i2), theme);
            } catch (Exception e2) {
                Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e2);
            }
        }
        if (colorStateListA == null) {
            return Qj.b(resources, i2, theme);
        }
        synchronized (Tj.c) {
            try {
                WeakHashMap weakHashMap = Tj.b;
                SparseArray sparseArray2 = (SparseArray) weakHashMap.get(sj);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    weakHashMap.put(sj, sparseArray2);
                }
                sparseArray2.append(i2, new Rj(colorStateListA, sj.a.getConfiguration(), theme));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return colorStateListA;
    }

    public static Drawable u(Context context, int i2) {
        return Oj.b().c(context, i2);
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0038: MOVE (r2 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:13:0x0038 */
    public static final String v(File file) throws Throwable {
        byte[] bArrDigest;
        FileInputStream fileInputStream;
        Closeable closeable;
        Intrinsics.checkNotNullParameter(file, "file");
        Closeable closeable2 = null;
        if (file.exists() && file.isFile()) {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            try {
                try {
                    Ref.IntRef intRef = new Ref.IntRef();
                    byte[] bArr = new byte[1024];
                    fileInputStream = new FileInputStream(file);
                    while (true) {
                        try {
                            int i2 = fileInputStream.read(bArr);
                            intRef.element = i2;
                            if (i2 == -1) {
                                break;
                            }
                            messageDigest.update(bArr, 0, i2);
                        } catch (IOException e2) {
                            e = e2;
                            Ze.e("SHA256", Intrinsics.stringPlus("read file exception:", e.getMessage()));
                            h(fileInputStream);
                            bArrDigest = null;
                        } catch (Exception e3) {
                            e = e3;
                            Ze.e("SHA256", Intrinsics.stringPlus("digest exception:", e.getMessage()));
                            h(fileInputStream);
                            bArrDigest = null;
                        }
                    }
                    bArrDigest = messageDigest.digest();
                    h(fileInputStream);
                } catch (Throwable th) {
                    th = th;
                    closeable2 = closeable;
                    h(closeable2);
                    throw th;
                }
            } catch (IOException e4) {
                e = e4;
                fileInputStream = null;
            } catch (Exception e5) {
                e = e5;
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                h(closeable2);
                throw th;
            }
        } else {
            bArrDigest = null;
        }
        if (bArrDigest == null) {
            return null;
        }
        return Hc.B(bArrDigest);
    }

    public static final String w(String content) {
        byte[] bArrDigest;
        String strB;
        Intrinsics.checkNotNullParameter(content, "content");
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = content.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            bArrDigest = messageDigest.digest(bytes);
        } catch (IllegalStateException e2) {
            Ze.e("sha256", Intrinsics.stringPlus("digest exception:", e2.getMessage()));
            bArrDigest = null;
        } catch (NoSuchAlgorithmException e3) {
            Ze.e("sha256", Intrinsics.stringPlus("digest exception:", e3.getMessage()));
            bArrDigest = null;
        } catch (Exception e4) {
            Ze.e("sha256", Intrinsics.stringPlus("digest exception:", e4.getMessage()));
            bArrDigest = null;
        }
        return (bArrDigest == null || (strB = Hc.B(bArrDigest)) == null) ? "" : strB;
    }

    public static final int x(B2 b2, Object obj, int i2) {
        Intrinsics.checkNotNullParameter(b2, "<this>");
        int i3 = b2.d;
        if (i3 == 0) {
            return -1;
        }
        Intrinsics.checkNotNullParameter(b2, "<this>");
        try {
            int iC = AbstractC0423o8.c(b2.d, i2, b2.b);
            if (iC < 0 || Intrinsics.areEqual(obj, b2.c[iC])) {
                return iC;
            }
            int i4 = iC + 1;
            while (i4 < i3 && b2.b[i4] == i2) {
                if (Intrinsics.areEqual(obj, b2.c[i4])) {
                    return i4;
                }
                i4++;
            }
            for (int i5 = iC - 1; i5 >= 0 && b2.b[i5] == i2; i5--) {
                if (Intrinsics.areEqual(obj, b2.c[i5])) {
                    return i5;
                }
            }
            return ~i4;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static boolean y() {
        String str = null;
        try {
            str = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, "ro.crypto.type");
        } catch (Throwable th) {
            Log.e("FBE", "getSystemProperty error: " + th.getMessage());
        }
        return "file".equals(str);
    }

    public static double z(double d2) {
        return d2 > 0.008856451679035631d ? Math.pow(d2, 0.3333333333333333d) : ((d2 * 903.2962962962963d) + 16.0d) / 116.0d;
    }
}
