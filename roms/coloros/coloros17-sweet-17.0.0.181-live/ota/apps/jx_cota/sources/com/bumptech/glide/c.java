package com.bumptech.glide;

import android.content.Context;
import android.icu.text.DateFormat;
import android.icu.util.TimeZone;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import com.google.android.material.datepicker.i0;
import com.heytap.mcssdk.utils.StatUtil;
import com.oplus.cota.main.activity.GuideActivity;
import com.oplus.epona.Request;
import com.oplus.epona.Response;
import com.oplus.os.OplusBuild;
import ja.p;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlinx.coroutines.internal.r;
import ta.j0;
import ta.k0;
import ta.t;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static float a(float f2) {
        return f2 <= 0.04045f ? f2 / 12.92f : (float) Math.pow((f2 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static float b(float f2) {
        return f2 <= 0.0031308f ? f2 * 12.92f : (float) ((Math.pow(f2, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static void c(int i7) {
        pa.h hVar = new pa.h(2, 36, 1);
        if (2 > i7 || i7 > hVar.f8306b) {
            StringBuilder sbS = a0.c.s("radix ", i7, " was not in valid range ");
            sbS.append(new pa.h(2, 36, 1));
            throw new IllegalArgumentException(sbS.toString());
        }
    }

    public static final boolean d(char c5, char c10, boolean z10) {
        if (c5 == c10) {
            return true;
        }
        if (!z10) {
            return false;
        }
        char upperCase = Character.toUpperCase(c5);
        char upperCase2 = Character.toUpperCase(c10);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static int e(int i7, int i10, float f2) {
        if (i7 == i10 || f2 <= 0.0f) {
            return i7;
        }
        if (f2 >= 1.0f) {
            return i10;
        }
        float f10 = ((i7 >> 24) & 255) / 255.0f;
        float f11 = ((i10 >> 24) & 255) / 255.0f;
        float fA = a(((i7 >> 16) & 255) / 255.0f);
        float fA2 = a(((i7 >> 8) & 255) / 255.0f);
        float fA3 = a((i7 & 255) / 255.0f);
        float fA4 = a(((i10 >> 16) & 255) / 255.0f);
        float fA5 = a(((i10 >> 8) & 255) / 255.0f);
        float fA6 = a((i10 & 255) / 255.0f);
        float fC = okio.a.c(f11, f10, f2, f10);
        float fC2 = okio.a.c(fA4, fA, f2, fA);
        float fC3 = okio.a.c(fA5, fA2, f2, fA2);
        float fC4 = okio.a.c(fA6, fA3, f2, fA3);
        float fB = b(fC2) * 255.0f;
        float fB2 = b(fC3) * 255.0f;
        return Math.round(b(fC4) * 255.0f) | (Math.round(fB) << 16) | (Math.round(fC * 255.0f) << 24) | (Math.round(fB2) << 8);
    }

    public static String f(long j) {
        Calendar calendarE = i0.e();
        Calendar calendarF = i0.f(null);
        calendarF.setTimeInMillis(j);
        return calendarE.get(1) == calendarF.get(1) ? g(j, Locale.getDefault()) : j(j, Locale.getDefault());
    }

    public static String g(long j, Locale locale) {
        AtomicReference atomicReference = i0.f4446a;
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("MMMd", locale);
        instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
        return instanceForSkeleton.format(new Date(j));
    }

    public static final float h(GuideActivity guideActivity) {
        Object objA;
        float f2;
        Object objA2 = w9.k.f10214a;
        if (guideActivity == null) {
            pa.d.q("CommonUtils", "getScreenWidth, param error, return");
            return 0.0f;
        }
        try {
            f2 = v5.f.i(guideActivity).x;
            objA = objA2;
        } catch (Throwable th) {
            objA = ra.i.a(th);
            f2 = 0.0f;
        }
        Throwable thA = w9.h.a(objA);
        if (thA != null) {
            okio.a.p("getScreenWidth, UIUtil.getScreenWidthRealSize got an exception: ", thA.getMessage(), "CommonUtils");
        }
        if (f2 != 0.0f) {
            pa.d.b("CommonUtils", "getScreenWidth, screenWidth: " + f2);
            return f2;
        }
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            guideActivity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            f2 = displayMetrics.widthPixels;
        } catch (Throwable th2) {
            objA2 = ra.i.a(th2);
        }
        Throwable thA2 = w9.h.a(objA2);
        if (thA2 != null) {
            okio.a.p("getScreenWidth, got an exception: ", thA2.getMessage(), "CommonUtils");
        }
        pa.d.b("CommonUtils", "getScreenWidth, screenWidth: " + f2);
        return f2;
    }

    public static final float i(View view) {
        if (view == null) {
            pa.d.q("CommonUtils", "getXOnScreen, param error, return");
            return 0.0f;
        }
        try {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            return iArr[0];
        } catch (Throwable th) {
            Throwable thA = w9.h.a(ra.i.a(th));
            if (thA != null) {
                okio.a.p("getXOnScreen, got an exception: ", thA.getMessage(), "CommonUtils");
            }
            return 0.0f;
        }
    }

    public static String j(long j, Locale locale) {
        AtomicReference atomicReference = i0.f4446a;
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("yMMMd", locale);
        instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
        return instanceForSkeleton.format(new Date(j));
    }

    public static final boolean k() {
        try {
            return TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
        } catch (Throwable th) {
            Throwable thA = w9.h.a(ra.i.a(th));
            if (thA == null) {
                return false;
            }
            okio.a.p("isRtl, got an exception: ", thA.getMessage(), "CommonUtils");
            return false;
        }
    }

    public static final boolean l(char c5) {
        return Character.isWhitespace(c5) || Character.isSpaceChar(c5);
    }

    public static MappedByteBuffer m(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    throw th3;
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                    throw th3;
                }
            }
        } catch (IOException unused) {
        }
    }

    public static byte[] p(byte[] bArr) throws v9.a {
        if (OplusBuild.getOplusOSVERSION() < 22) {
            throw new v9.a();
        }
        Bundle bundle = new Bundle();
        bundle.putByteArray("PARAMS_KEY", bArr);
        Request request = new Request("com.oplus.appplatform.CryptoengProvider", "processCmdV2", bundle, null, null);
        t8.a aVar = com.oplus.epona.a.a().f5319f;
        aVar.getClass();
        Response responseI = new t8.a(aVar, request).i();
        if (responseI.f5307a == 1) {
            return responseI.f5309c.getByteArray("result");
        }
        return null;
    }

    public static int q(double d) {
        if (Double.isNaN(d)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        if (d > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d);
    }

    public static SecretKey r(String str) {
        try {
            Log.e("IDHelper", "generateSecretKey, alias:" + str);
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            keyGenerator.init(new KeyGenParameterSpec.Builder(str, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build());
            return keyGenerator.generateKey();
        } catch (Exception e10) {
            d.t("1017", e10);
            return null;
        }
    }

    public static byte[] s(String str, String str2, String str3) {
        try {
            byte[] bArrDecode = Base64.decode(str2, 2);
            byte[] bArrDecode2 = Base64.decode(str3, 2);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bArrDecode2);
            SecretKey secretKeyT = t(str);
            if (secretKeyT == null) {
                return null;
            }
            cipher.init(2, secretKeyT, gCMParameterSpec);
            return cipher.doFinal(bArrDecode);
        } catch (Exception e10) {
            d.t("1015", e10);
            return null;
        } catch (InstantiationError unused) {
            Log.e("IDHelper", "1093");
            return null;
        }
    }

    public static SecretKey t(String str) {
        SecretKey secretKey = null;
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            KeyStore.Entry entry = keyStore.getEntry(str, null);
            secretKey = entry != null ? ((KeyStore.SecretKeyEntry) entry).getSecretKey() : null;
            return secretKey == null ? r(str) : secretKey;
        } catch (Exception e10) {
            d.t("1016", e10);
            return secretKey;
        }
    }

    public static final Object u(r rVar, r rVar2, p pVar) throws Throwable {
        Object jVar;
        Object objZ;
        j0 j0Var;
        try {
            ka.r.b(2, pVar);
            jVar = pVar.invoke(rVar2, rVar);
        } catch (Throwable th) {
            jVar = new ta.j(th, false);
        }
        ba.a aVar = ba.a.f2642a;
        if (jVar == aVar || (objZ = rVar.z(jVar)) == t.d) {
            return aVar;
        }
        if (objZ instanceof ta.j) {
            throw ((ta.j) objZ).f9452a;
        }
        k0 k0Var = objZ instanceof k0 ? (k0) objZ : null;
        return (k0Var == null || (j0Var = k0Var.f9453a) == null) ? objZ : j0Var;
    }

    public static void v(Context context, HashMap map) {
        String packageName = context.getPackageName();
        ArrayList arrayList = new ArrayList();
        for (String str : map.keySet()) {
            List<f7.b> list = (List) map.get(str);
            if (list != null) {
                for (f7.b bVar : list) {
                    arrayList.add(new f7.c(bVar.f5701v, packageName, bVar.E, bVar.f5692m, str, null, bVar.f5699t, bVar.f5700u));
                }
            } else {
                arrayList.add(new f7.c(packageName, str));
            }
        }
        StatUtil.statisticMessage(context, arrayList);
    }

    public abstract void n(Throwable th);

    public abstract void o(androidx.emoji2.text.t tVar);
}
