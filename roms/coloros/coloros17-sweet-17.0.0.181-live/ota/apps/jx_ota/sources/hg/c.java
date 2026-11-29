package hg;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.OplusPackageManager;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.olc.OlcManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.OplusBaseLayoutParams;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.appcompat.widget.k2;
import androidx.appcompat.widget.n3;
import com.customer.feedback.sdk.feedbacka;
import com.customer.feedback.sdk.util.LogUtil;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.oplus.os.OplusBuild;
import com.oplus.util.OplusTypeCastingHelper;
import com.oplus.view.material.OplusMaterialUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.zip.GZIPOutputStream;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.n;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static Object A(String str, String str2, Class[] clsArr, Object[] objArr) {
        try {
            Method declaredMethod = Class.forName(str).getDeclaredMethod(str2, clsArr);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(null, objArr);
        } catch (Exception e3) {
            e9.a.k("AcIntercept.Reflect", "invokeStaticMethod1 exception " + e3.getMessage() + ",clzName:" + str + "methodName:" + str2 + "paramTypes:" + clsArr + ", params:" + objArr);
            return null;
        }
    }

    public static boolean B(Context context) {
        boolean zIsCrossVersionUpdate = false;
        try {
            zIsCrossVersionUpdate = OplusPackageManager.getOplusPackageManager(context).isCrossVersionUpdate();
            n8.l.c("OsVersionDepDecoupling", "isCrossVersionUpgrade result = " + zIsCrossVersionUpdate);
            return zIsCrossVersionUpdate;
        } catch (RemoteException e3) {
            n8.l.d("OsVersionDepDecoupling", "isCrossVersionUpdate error =" + e3.getMessage());
            return zIsCrossVersionUpdate;
        }
    }

    public static boolean C(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    public static boolean D() {
        String[] strArrSplit;
        if (!n8.g.V0()) {
            String strX = n8.h.x();
            String str = (TextUtils.isEmpty(strX) || (strArrSplit = strX.split("_")) == null || strArrSplit.length < 1) ? "" : strArrSplit[0];
            if (!(TextUtils.isEmpty(str) ? false : str.endsWith("PRE"))) {
                String strI = ic.i.f9941f.i("curVersionTypeId");
                if (TextUtils.isEmpty(strI) ? false : n8.k.f11871g.contains(strI)) {
                    String strR0 = n8.g.r0(n8.h.q());
                    String str2 = TextUtils.isEmpty(strR0) ? "" : strR0.split("\\.")[0];
                    if (!TextUtils.isEmpty(str2) && !n8.g.m0().contains(str2)) {
                        return true;
                    }
                }
                return false;
            }
        }
        return true;
    }

    public static boolean E(Context context) {
        String str = n8.g.f11863a;
        boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("oplus.software.support_gp.region_gdpr");
        dc.a.q("gdprVersion : ", "OsVersionDepDecoupling", zHasSystemFeature);
        return !zHasSystemFeature;
    }

    public static boolean F() {
        String strC = n8.h.c();
        String strK0 = n8.g.k0();
        n8.l.c("OsVersionDepDecoupling", "barand is " + strC + ", colorOSVersion is " + strK0);
        return ("oppo".equalsIgnoreCase(strC) || "oneplus".equalsIgnoreCase(strC)) && !n8.h.I() && strK0.compareTo("ColorOS14.1.0") >= 0;
    }

    public static boolean G() {
        return d.d;
    }

    public static final void P(Bundle bundle) {
        Object objM48constructorimpl;
        try {
            LogUtil.d("LogKitUtil", "sendEvent result:" + OlcManager.sendEvent(bundle));
            objM48constructorimpl = Result.m48constructorimpl(n.f10928a);
        } catch (Throwable th) {
            objM48constructorimpl = Result.m48constructorimpl(kotlin.d.a(th));
        }
        Throwable thM51exceptionOrNullimpl = Result.m51exceptionOrNullimpl(objM48constructorimpl);
        if (thM51exceptionOrNullimpl != null) {
            LogUtil.e("LogKitUtil", "sendEvent error:" + thM51exceptionOrNullimpl.getMessage());
        }
    }

    public static void Q(WindowManager.LayoutParams layoutParams) {
        try {
            OplusBaseLayoutParams oplusBaseLayoutParams = (OplusBaseLayoutParams) OplusTypeCastingHelper.typeCasting(OplusBaseLayoutParams.class, layoutParams);
            if (oplusBaseLayoutParams != null) {
                oplusBaseLayoutParams.ignoreHomeMenuKey = 1;
            }
        } catch (Exception e3) {
            n8.l.d("WindowManagerNative", e3.toString());
        }
    }

    public static final void R(View view, int i9) {
        if (!com.coui.appcompat.j.a(40, 12) || view == null) {
            return;
        }
        OplusMaterialUtil.setOutlineCausticShadowColor(view, i9);
    }

    public static void S(ViewGroup viewGroup, int i9) {
        String strValueOf = "com.oplus.inner.view.ViewWrapper";
        try {
            Class.forName("com.oplus.inner.view.ViewWrapper");
        } catch (Exception e3) {
            Log.d("ViewNative", e3.toString());
            c3.a.a().getClass();
            char[] cArr = new char[32];
            for (int i10 = 0; i10 < 32; i10++) {
                cArr[i10] = c3.a.f2730b[c3.a.c[i10]];
            }
            strValueOf = String.valueOf(cArr);
        }
        try {
            Class.forName(strValueOf).getDeclaredMethod("setScrollXForColor", View.class, Integer.TYPE).invoke(null, viewGroup, Integer.valueOf(i9));
        } catch (Exception e10) {
            Log.d("ViewNative", e10.toString());
        }
    }

    public static void T(ViewGroup viewGroup, int i9) {
        String strValueOf = "com.oplus.inner.view.ViewWrapper";
        try {
            Class.forName("com.oplus.inner.view.ViewWrapper");
        } catch (Exception e3) {
            Log.d("ViewNative", e3.toString());
            c3.a.a().getClass();
            char[] cArr = new char[32];
            for (int i10 = 0; i10 < 32; i10++) {
                cArr[i10] = c3.a.f2730b[c3.a.c[i10]];
            }
            strValueOf = String.valueOf(cArr);
        }
        try {
            Class.forName(strValueOf).getDeclaredMethod("setScrollYForColor", View.class, Integer.TYPE).invoke(null, viewGroup, Integer.valueOf(i9));
        } catch (Exception e10) {
            Log.d("ViewNative", e10.toString());
        }
    }

    public static vf.a U(vf.c cVar, int i9) {
        kotlin.jvm.internal.j.g(cVar, "<this>");
        boolean z10 = i9 > 0;
        Integer numValueOf = Integer.valueOf(i9);
        if (z10) {
            if (cVar.c <= 0) {
                i9 = -i9;
            }
            return new vf.a(cVar.f13464a, cVar.f13465b, i9);
        }
        throw new IllegalArgumentException("Step must be positive, was: " + numValueOf + '.');
    }

    public static vf.c W(int i9, int i10) {
        if (i10 > Integer.MIN_VALUE) {
            return new vf.c(i9, i10 - 1, 1);
        }
        vf.c cVar = vf.c.d;
        return vf.c.d;
    }

    public static void X(int i9, int i10) {
        String strO;
        if (i9 < 0 || i9 >= i10) {
            if (i9 < 0) {
                strO = k.O("%s (%s) must not be negative", "index", Integer.valueOf(i9));
            } else {
                if (i10 < 0) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 15);
                    sb2.append("negative size: ");
                    sb2.append(i10);
                    throw new IllegalArgumentException(sb2.toString());
                }
                strO = k.O("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i9), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(strO);
        }
    }

    public static void Y(int i9, int i10, int i11) {
        String strZ;
        if (i9 < 0 || i10 < i9 || i10 > i11) {
            if (i9 < 0 || i9 > i11) {
                strZ = Z(i9, i11, "start index");
            } else {
                strZ = (i10 < 0 || i10 > i11) ? Z(i10, i11, "end index") : k.O("end index (%s) must not be less than start index (%s)", Integer.valueOf(i10), Integer.valueOf(i9));
            }
            throw new IndexOutOfBoundsException(strZ);
        }
    }

    public static String Z(int i9, int i10, String str) {
        if (i9 < 0) {
            return k.O("%s (%s) must not be negative", str, Integer.valueOf(i9));
        }
        if (i10 >= 0) {
            return k.O("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i9), Integer.valueOf(i10));
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 15);
        sb2.append("negative size: ");
        sb2.append(i10);
        throw new IllegalArgumentException(sb2.toString());
    }

    public static void a(Throwable th, Throwable exception) throws IllegalAccessException, InvocationTargetException {
        kotlin.jvm.internal.j.g(th, "<this>");
        kotlin.jvm.internal.j.g(exception, "exception");
        if (th != exception) {
            Integer num = pf.a.f12568a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(exception);
                return;
            }
            Method method = of.a.f12053a;
            if (method != null) {
                method.invoke(th, exception);
            }
        }
    }

    public static final boolean b() {
        boolean z10;
        Object objM48constructorimpl;
        boolean z11 = false;
        try {
            if (OplusBuild.VERSION.SDK_VERSION < 33) {
                LogUtil.d("LogKitUtil", "canSendToLogKit: isBelow 14.1");
                return false;
            }
            if (e9.a.s()) {
                LogUtil.d("LogKitUtil", "canSendToLogKit: isExpVersion");
                return false;
            }
            boolean z12 = feedbacka.f4904e;
            try {
                objM48constructorimpl = Result.m48constructorimpl(n.f10928a);
            } catch (Throwable th) {
                z10 = z12;
                th = th;
                boolean z13 = z10;
                objM48constructorimpl = Result.m48constructorimpl(kotlin.d.a(th));
                z12 = z13;
            }
            Throwable thM51exceptionOrNullimpl = Result.m51exceptionOrNullimpl(objM48constructorimpl);
            if (thM51exceptionOrNullimpl != null) {
                LogUtil.e("LogKitUtil", "sendEvent error:" + thM51exceptionOrNullimpl.getMessage());
            } else {
                z11 = z12;
            }
            LogUtil.d("LogKitUtil", "canSendToLogKit: " + z11);
            return z11;
        } catch (Throwable th2) {
            th = th2;
            z10 = false;
        }
    }

    public static boolean c(Activity activity) {
        if (OplusBuild.getOplusOSVERSION() < 34) {
            n8.l.i("OsVersionDepDecoupling", "osversion not support");
            return false;
        }
        PackageManager packageManager = activity.getPackageManager();
        Intent intent = new Intent("com.oplus.operationManual.CUSTOM_LAUNCH");
        intent.setPackage("com.coloros.operationManual");
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
        if (listQueryIntentActivities != null && listQueryIntentActivities.size() != 0) {
            return true;
        }
        n8.l.i("OsVersionDepDecoupling", "resolveInfo == null , return null");
        return false;
    }

    public static void d(Object obj) {
        Lazy lazy = com.coui.animatekit.core.manager.c.f3173f;
        com.coui.animatekit.core.manager.c registry = w.o();
        kotlin.jvm.internal.j.g(obj, "<this>");
        kotlin.jvm.internal.j.g(registry, "registry");
        registry.b(1, obj);
    }

    public static float g(float f3, float f10) {
        return f3 < f10 ? f10 : f3;
    }

    public static float h(float f3, float f10, float f11) {
        if (f10 <= f11) {
            if (f3 < f10) {
                return f10;
            }
            return f3 > f11 ? f11 : f3;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f11 + " is less than minimum " + f10 + '.');
    }

    public static int i(int i9, int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(androidx.view.e.h(i10, "Cannot coerce value to an empty range: maximum ", " is less than minimum 0."));
        }
        if (i9 < 0) {
            return 0;
        }
        return i9 > i10 ? i10 : i9;
    }

    public static long j(long j2) {
        if (j2 < -4611686018427387903L) {
            return -4611686018427387903L;
        }
        if (j2 > 4611686018427387903L) {
            return 4611686018427387903L;
        }
        return j2;
    }

    public static byte[] k(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Expected a string of even length");
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = i9 * 2;
            int iDigit = Character.digit(str.charAt(i10), 16);
            int iDigit2 = Character.digit(str.charAt(i10 + 1), 16);
            if (iDigit == -1 || iDigit2 == -1) {
                throw new IllegalArgumentException("input is not hexadecimal");
            }
            bArr[i9] = (byte) ((iDigit * 16) + iDigit2);
        }
        return bArr;
    }

    public static float l(float f3, float f10, float f11, float f12) {
        double d = 0.0f - f3;
        double d10 = 0.0f - f10;
        float fHypot = (float) Math.hypot(d, d10);
        double d11 = f11 - f3;
        float fHypot2 = (float) Math.hypot(d11, d10);
        double d12 = f12 - f10;
        float fHypot3 = (float) Math.hypot(d11, d12);
        float fHypot4 = (float) Math.hypot(d, d12);
        if (fHypot > fHypot2 && fHypot > fHypot3 && fHypot > fHypot4) {
            return fHypot;
        }
        if (fHypot2 <= fHypot3 || fHypot2 <= fHypot4) {
            return fHypot3 > fHypot4 ? fHypot3 : fHypot4;
        }
        return fHypot2;
    }

    public static String m(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (byte b4 : bArr) {
            int i9 = b4 & 255;
            sb2.append("0123456789abcdef".charAt(i9 / 16));
            sb2.append("0123456789abcdef".charAt(i9 % 16));
        }
        return sb2.toString();
    }

    public static String n(String str, boolean z10) throws IOException {
        File file = new File(str);
        String str2 = file.getPath() + ".gz";
        FileInputStream fileInputStream = new FileInputStream(file);
        FileOutputStream fileOutputStream = new FileOutputStream(str2);
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(fileOutputStream);
        byte[] bArr = new byte[5120];
        while (true) {
            int i9 = fileInputStream.read(bArr, 0, 5120);
            if (i9 == -1) {
                break;
            }
            gZIPOutputStream.write(bArr, 0, i9);
        }
        gZIPOutputStream.close();
        fileInputStream.close();
        fileOutputStream.flush();
        fileOutputStream.close();
        if (z10) {
            file.delete();
        }
        return str2;
    }

    public static long o(byte b4, byte b6, byte b10, byte b11, byte b12, byte b13, byte b14, byte b15) {
        return ((((long) b6) & 255) << 48) | ((((long) b4) & 255) << 56) | ((((long) b10) & 255) << 40) | ((((long) b11) & 255) << 32) | ((((long) b12) & 255) << 24) | ((((long) b13) & 255) << 16) | ((((long) b14) & 255) << 8) | (((long) b15) & 255);
    }

    public static ColorStateList p(Context context, TypedArray typedArray, int i9) {
        int resourceId;
        ColorStateList colorStateListC;
        return (!typedArray.hasValue(i9) || (resourceId = typedArray.getResourceId(i9, 0)) == 0 || (colorStateListC = r.g.c(resourceId, context)) == null) ? typedArray.getColorStateList(i9) : colorStateListC;
    }

    public static ColorStateList q(Context context, n3 n3Var, int i9) {
        int resourceId;
        ColorStateList colorStateListC;
        return (!n3Var.f820b.hasValue(i9) || (resourceId = n3Var.f820b.getResourceId(i9, 0)) == 0 || (colorStateListC = r.g.c(resourceId, context)) == null) ? n3Var.a(i9) : colorStateListC;
    }

    public static int r(Context context, TypedArray typedArray, int i9, int i10) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i9, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i9, i10);
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i10);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    public static Drawable s(Context context, int i9) {
        return k2.b().c(context, i9);
    }

    public static Drawable t(Context context, TypedArray typedArray, int i9) {
        int resourceId;
        Drawable drawableS;
        return (!typedArray.hasValue(i9) || (resourceId = typedArray.getResourceId(i9, 0)) == 0 || (drawableS = s(context, resourceId)) == null) ? typedArray.getDrawable(i9) : drawableS;
    }

    public static int u(Context context) {
        int i9;
        int networkType = ((TelephonyManager) context.getSystemService("phone")).getNetworkType();
        switch (networkType) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                i9 = 1;
                break;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
                i9 = 2;
                break;
            case 13:
            case 18:
            case 19:
                i9 = 3;
                break;
            case 20:
                i9 = 4;
                break;
            default:
                i9 = 0;
                break;
        }
        n8.l.c("SimCardUtil", "networkType:" + networkType + " ,networkClass = " + i9);
        if (i9 == 1) {
            n8.l.c("SimCardUtil", "getNetworkClass:NETWORK_CLASS_2_G");
        } else if (i9 == 2) {
            n8.l.c("SimCardUtil", "getNetworkClass:NETWORK_CLASS_3_G");
        } else if (i9 == 3) {
            n8.l.c("SimCardUtil", "getNetworkClass:NETWORK_CLASS_4_G");
        } else if (i9 != 4) {
            n8.l.c("SimCardUtil", "getNetworkClass:NETWORK_CLASS_UNKNOWN");
        } else {
            n8.l.c("SimCardUtil", "getNetworkClass:NETWORK_CLASS_5_G");
        }
        return i9;
    }

    public static PackageInfo v(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e3) {
            com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_DrsAppUtils", "getPackageInfo failed", e3, new Object[0]);
            return null;
        } catch (Throwable th) {
            com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_DrsAppUtils", "getPackageInfo throwable", th, new Object[0]);
            return null;
        }
    }

    public static String w(Context context) {
        PackageInfo packageInfoV = v(context);
        return (packageInfoV == null || TextUtils.isEmpty(packageInfoV.versionName)) ? "V1.0" : packageInfoV.versionName;
    }

    public static Object z(Object obj, Class[] clsArr, Object[] objArr) {
        try {
            Method declaredMethod = Class.forName(obj.getClass().getName()).getDeclaredMethod("hasFeature", clsArr);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(obj, objArr);
        } catch (Exception e3) {
            e9.a.k("AcIntercept.Reflect", "invokeMethod exception " + e3.getMessage() + ",obj:" + obj + "methodName:hasFeatureparamTypes:" + clsArr + ", params:" + objArr);
            return null;
        }
    }

    public void H(int i9, int i10) {
    }

    public void I() {
    }

    public void J(FloatingActionButton floatingActionButton) {
    }

    public void K() {
    }

    public void L(View view, int i9) {
    }

    public abstract void M(int i9);

    public abstract void N(View view, int i9, int i10);

    public abstract void O(View view, float f3, float f10);

    public abstract boolean V(View view, int i9);

    public abstract int e(View view, int i9);

    public abstract int f(View view, int i9);

    public int x(View view) {
        return 0;
    }

    public int y() {
        return 0;
    }
}
