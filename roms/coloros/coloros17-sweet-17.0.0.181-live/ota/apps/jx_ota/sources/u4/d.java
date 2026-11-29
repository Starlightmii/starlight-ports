package u4;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Path;
import android.graphics.RectF;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.Looper;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.widget.CompoundButton;
import androidx.appcompat.app.AppCompatActivity;
import androidx.preference.Preference;
import androidx.preference.z;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.t1;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.google.common.hash.l;
import com.oplus.graphics.OplusPath;
import com.oplus.graphics.OplusPathAdapter;
import com.oplus.thirdkit.sdk.util.Constants;
import com.platform.usercenter.network.header.UCHeaderHelperV2;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.j;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ClassLoader f13267a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Thread f13268b = null;
    public static final /* synthetic */ int c = 0;
    public static int d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f13269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f13270f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f13271g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Context f13272h;

    public static String A(HttpURLConnection httpURLConnection) {
        try {
            return InetAddress.getByName(httpURLConnection.getURL().getHost()).getHostAddress();
        } catch (Exception e3) {
            s4.a.k("d", e3.getMessage());
            return "";
        }
    }

    public static int B(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
            return 4;
        }
        int type = activeNetworkInfo.getType();
        if (type != 0) {
            int i9 = 1;
            if (type != 1) {
                if (type != 2) {
                    i9 = 3;
                    if (type != 3 && type != 4 && type != 5) {
                        if (type != 7) {
                            return 4;
                        }
                    }
                }
            }
            return i9;
        }
        return 2;
    }

    public static String C(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
        } catch (Exception e3) {
            a.a.r("ApkInfoUtil", e3.toString());
            return "0";
        }
    }

    public static Intent D(AppCompatActivity appCompatActivity) {
        Intent intentA = q.g.a(appCompatActivity);
        if (intentA != null) {
            return intentA;
        }
        try {
            String strF = F(appCompatActivity, appCompatActivity.getComponentName());
            if (strF == null) {
                return null;
            }
            ComponentName componentName = new ComponentName(appCompatActivity, strF);
            try {
                return F(appCompatActivity, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.e("NavUtils", "getParentActivityIntent: bad parentActivityName '" + strF + "' in manifest");
                return null;
            }
        } catch (PackageManager.NameNotFoundException e3) {
            throw new IllegalArgumentException(e3);
        }
    }

    public static Intent E(AppCompatActivity appCompatActivity, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String strF = F(appCompatActivity, componentName);
        if (strF == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strF);
        return F(appCompatActivity, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    public static String F(Activity activity, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String string;
        ActivityInfo activityInfo = activity.getPackageManager().getActivityInfo(componentName, 269222528);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return activity.getPackageName() + string;
    }

    public static final int G(int i9, int i10, int i11) {
        if (i11 > 0) {
            if (i9 >= i10) {
                return i10;
            }
            int i12 = i10 % i11;
            if (i12 < 0) {
                i12 += i11;
            }
            int i13 = i9 % i11;
            if (i13 < 0) {
                i13 += i11;
            }
            int i14 = (i12 - i13) % i11;
            if (i14 < 0) {
                i14 += i11;
            }
            return i10 - i14;
        }
        if (i11 >= 0) {
            throw new IllegalArgumentException("Step is zero.");
        }
        if (i9 <= i10) {
            return i10;
        }
        int i15 = -i11;
        int i16 = i9 % i15;
        if (i16 < 0) {
            i16 += i15;
        }
        int i17 = i10 % i15;
        if (i17 < 0) {
            i17 += i15;
        }
        int i18 = (i16 - i17) % i15;
        if (i18 < 0) {
            i18 += i15;
        }
        return i10 + i18;
    }

    public static void H(Path path, RectF rectF, float f3) {
        I(path, rectF, f3, true, true, true, true);
    }

    public static void I(Path path, RectF rectF, float f3, boolean z10, boolean z11, boolean z12, boolean z13) {
        float f10;
        float f11 = f3 < 0.0f ? 0.0f : f3;
        path.reset();
        float f12 = rectF.left;
        float f13 = rectF.right;
        float f14 = rectF.bottom;
        float f15 = rectF.top;
        float f16 = f13 - f12;
        float f17 = f14 - f15;
        float f18 = f16 / 2.0f;
        float f19 = f17 / 2.0f;
        float fMin = ((double) (f11 / Math.min(f18, f19))) > 0.5d ? 1.0f - (Math.min(1.0f, ((f11 / Math.min(f18, f19)) - 0.5f) / 0.4f) * 0.13877845f) : 1.0f;
        float fMin2 = f11 / Math.min(f18, f19) > 0.6f ? 1.0f + (Math.min(1.0f, ((f11 / Math.min(f18, f19)) - 0.6f) / 0.3f) * 0.042454004f) : 1.0f;
        path.moveTo(f12 + f18, f15);
        if (z11) {
            float f20 = f11 / 100.0f;
            float f21 = f20 * 128.19f * fMin;
            path.lineTo(Math.max(f18, f16 - f21) + f12, f15);
            float f22 = f12 + f16;
            float f23 = f20 * 83.62f * fMin2;
            float f24 = f20 * 67.45f;
            float f25 = f20 * 4.64f;
            float f26 = f20 * 51.16f;
            float f27 = f20 * 13.36f;
            path.cubicTo(f22 - f23, f15, f22 - f24, f15 + f25, f22 - f26, f15 + f27);
            float f28 = f20 * 34.86f;
            float f29 = f20 * 22.07f;
            path.cubicTo(f22 - f28, f15 + f29, f22 - f29, f15 + f28, f22 - f27, f15 + f26);
            path.cubicTo(f22 - f25, f15 + f24, f22, f15 + f23, f22, Math.min(f19, f21) + f15);
        } else {
            path.lineTo(f12 + f16, f15);
        }
        if (z13) {
            float f30 = f12 + f16;
            float f31 = f11 / 100.0f;
            float f32 = f31 * 128.19f * fMin;
            path.lineTo(f30, Math.max(f19, f17 - f32) + f15);
            float f33 = f15 + f17;
            float f34 = f31 * 83.62f * fMin2;
            float f35 = f31 * 4.64f;
            float f36 = f31 * 67.45f;
            float f37 = f31 * 13.36f;
            float f38 = f31 * 51.16f;
            path.cubicTo(f30, f33 - f34, f30 - f35, f33 - f36, f30 - f37, f33 - f38);
            float f39 = f31 * 22.07f;
            float f40 = f31 * 34.86f;
            path.cubicTo(f30 - f39, f33 - f40, f30 - f40, f33 - f39, f30 - f38, f33 - f37);
            path.cubicTo(f30 - f36, f33 - f35, f30 - f34, f33, Math.max(f10, f16 - f32) + f12, f33);
        } else {
            path.lineTo(f16 + f12, f15 + f17);
        }
        if (z12) {
            f10 = f18;
            float f41 = f11 / 100.0f;
            float f42 = f41 * 128.19f * fMin;
            float f43 = f15 + f17;
            path.lineTo(Math.min(f10, f42) + f12, f43);
            float f44 = f41 * 83.62f * fMin2;
            float f45 = f41 * 67.45f;
            float f46 = f41 * 4.64f;
            float f47 = f41 * 51.16f;
            float f48 = f41 * 13.36f;
            path.cubicTo(f12 + f44, f43, f12 + f45, f43 - f46, f12 + f47, f43 - f48);
            float f49 = f41 * 34.86f;
            float f50 = f41 * 22.07f;
            path.cubicTo(f12 + f49, f43 - f50, f12 + f50, f43 - f49, f12 + f48, f43 - f47);
            path.cubicTo(f12 + f46, f43 - f45, f12, f43 - f44, f12, Math.max(f19, f17 - f42) + f15);
        } else {
            f10 = f18;
            path.lineTo(f12, f17 + f15);
        }
        if (z10) {
            f10 = f18;
            f10 = f18;
            float f51 = f11 / 100.0f;
            float f52 = 128.19f * f51 * fMin;
            path.lineTo(f12, Math.min(f19, f52) + f15);
            float f53 = 83.62f * f51 * fMin2;
            float f54 = 4.64f * f51;
            float f55 = 67.45f * f51;
            float f56 = 13.36f * f51;
            float f57 = 51.16f * f51;
            path.cubicTo(f12, f15 + f53, f12 + f54, f15 + f55, f12 + f56, f15 + f57);
            float f58 = 22.07f * f51;
            float f59 = f51 * 34.86f;
            path.cubicTo(f12 + f58, f15 + f59, f12 + f59, f15 + f58, f12 + f57, f15 + f56);
            path.cubicTo(f12 + f55, f15 + f54, f12 + f53, f15, Math.min(f10, f52) + f12, f15);
        } else {
            f10 = f18;
            f10 = f18;
            path.lineTo(f12, f15);
        }
        path.close();
    }

    public static void J(Path path, RectF rectF, float f3, float f10) {
        if (path == null || rectF == null) {
            return;
        }
        path.reset();
        float[] fArr = {f3, f3, f3, f3, f3, f3, f3, f3};
        if (!o9.e.A() || !o9.e.B()) {
            path.addRoundRect(rectF, fArr, Path.Direction.CW);
            return;
        }
        if (o9.e.t() != 1) {
            new OplusPath(path).addSmoothRoundRect(rectF, fArr, Path.Direction.CW, f10);
        } else if (s4.a.t() > 37) {
            new OplusPathAdapter(path, 1).addSmoothRoundRect(rectF, fArr, Path.Direction.CW, f10);
        } else {
            new OplusPathAdapter(path, 1).addSmoothRoundRect(rectF, fArr, Path.Direction.CW);
        }
    }

    public static String K(BufferedInputStream bufferedInputStream) {
        int i9;
        byte[] bArr = new byte[512];
        StringBuilder sb2 = new StringBuilder();
        do {
            try {
                i9 = bufferedInputStream.read(bArr);
                if (i9 > 0) {
                    sb2.append(new String(bArr, 0, i9));
                }
            } catch (Exception e3) {
                a.a.q(e3.toString());
            }
        } while (i9 >= 512);
        return sb2.toString();
    }

    public static String L() throws Throwable {
        try {
            String strT = t("cat /proc/self/cgroup");
            if (strT != null && strT.length() != 0) {
                int iLastIndexOf = strT.lastIndexOf("uid");
                int iLastIndexOf2 = strT.lastIndexOf("/pid");
                if (iLastIndexOf < 0) {
                    return null;
                }
                if (iLastIndexOf2 <= 0) {
                    iLastIndexOf2 = strT.length();
                }
                String strReplaceAll = strT.substring(iLastIndexOf + 4, iLastIndexOf2).replaceAll("\n", "");
                if (strReplaceAll != null && strReplaceAll.length() != 0) {
                    for (int i9 = 0; i9 < strReplaceAll.length(); i9++) {
                        if (!Character.isDigit(strReplaceAll.charAt(i9))) {
                            return null;
                        }
                    }
                    return String.format("u0_a%d", Integer.valueOf(Integer.valueOf(strReplaceAll).intValue() + Constants.ALWAYS_ASK_ACCESS_16_1));
                }
                return null;
            }
            return null;
        } catch (Exception e3) {
            a.a.q(e3.toString());
            return null;
        }
    }

    public static int M(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (Exception e3) {
            a.a.r("ApkInfoUtil", e3.toString());
            return 0;
        }
    }

    public static String N(Context context) {
        String str;
        String str2 = "0";
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            if (packageInfo == null || (str = packageInfo.versionName) == null) {
                return "0";
            }
            try {
                a.a.C("ApkInfoUtil", "versionName=" + packageInfo.versionName);
                return str;
            } catch (Exception e3) {
                e = e3;
                str2 = str;
                a.a.r("ApkInfoUtil", e.toString());
                return str2;
            }
        } catch (Exception e10) {
            e = e10;
        }
    }

    public static boolean O(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    public static boolean Q(Context context, String str, boolean z10) {
        if (context != null && !str.isEmpty()) {
            try {
                return context.getApplicationContext().getSharedPreferences("drs_feature_flags", 0).getBoolean(str, z10);
            } catch (Throwable unused) {
            }
        }
        return z10;
    }

    public static boolean R() {
        String str = null;
        try {
            str = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, "ro.crypto.type");
        } catch (Throwable th) {
            Log.e("FBE", "getSystemProperty error: " + th.getMessage());
        }
        return "file".equals(str);
    }

    public static String S(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[4096];
                MessageDigest messageDigest = MessageDigest.getInstance("md5");
                while (true) {
                    int i9 = fileInputStream.read(bArr);
                    if (i9 <= 0) {
                        String strL = l(messageDigest.digest());
                        fileInputStream.close();
                        return strL;
                    }
                    messageDigest.update(bArr, 0, i9);
                    s4.a.k("d", "md5 got Exception" + e);
                    return null;
                }
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e3) {
            s4.a.k("d", "md5 got Exception" + e3);
            return null;
        }
    }

    public static long T(int i9, byte[] bArr) {
        int i10 = i9 + 7;
        char c4 = bArr[i10];
        long j2 = c4 & 127;
        boolean z10 = (c4 & 128) != 0;
        for (int i11 = 6; i11 >= 0; i11--) {
            long j3 = j2 * 256;
            i10--;
            int i12 = bArr[i10];
            if (i12 < 0) {
                i12 += 256;
            }
            j2 = j3 + ((long) ((short) i12));
        }
        return z10 ? -j2 : j2;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x02ea */
    /* JADX WARN: Bottom block not found for handler: all -> 0x0305 */
    /* JADX WARN: Bottom block not found for handler: all -> 0x031d */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 8321. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean U(java.lang.String r29, java.lang.String r30, java.lang.String r31) {
        /*
            Method dump skipped, instruction units count: 832
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u4.d.U(java.lang.String, java.lang.String, java.lang.String):boolean");
    }

    public static mg.b X(FileInputStream fileInputStream, long j2, long j3) throws IOException {
        if (j3 == -1) {
            fileInputStream.available();
        }
        long jSkip = 0;
        while (jSkip < j2) {
            jSkip += fileInputStream.skip(j2 - jSkip);
        }
        return new mg.b(new BufferedInputStream(fileInputStream));
    }

    public static void Y(mg.b bVar, RandomAccessFile randomAccessFile, int i9, byte[] bArr) throws IOException {
        int i10 = 0;
        while (i10 < i9) {
            int i11 = bVar.read(bArr, 0, Math.min(i9 - i10, bArr.length));
            if (i11 < 0) {
                throw new IOException("Corrupt by wrong patch file");
            }
            randomAccessFile.write(bArr, 0, i11);
            i10 += i11;
        }
    }

    public static final void Z(Object[] objArr, int i9, int i10) {
        j.g(objArr, "<this>");
        while (i9 < i10) {
            objArr[i9] = null;
            i9++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0175 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:58:0x0114  */
    /* JADX WARN: Code duplicated, block: B:63:0x0120 A[Catch: NumberFormatException -> 0x012e, TryCatch #0 {NumberFormatException -> 0x012e, blocks: (B:39:0x00d5, B:42:0x00ea, B:44:0x00f0, B:48:0x00fc, B:61:0x011a, B:63:0x0120, B:69:0x0135, B:71:0x013a, B:73:0x013d, B:74:0x0149, B:75:0x014e, B:76:0x014f, B:77:0x0154), top: B:103:0x00d5 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0132  */
    /* JADX WARN: Code duplicated, block: B:69:0x0135 A[Catch: NumberFormatException -> 0x012e, TryCatch #0 {NumberFormatException -> 0x012e, blocks: (B:39:0x00d5, B:42:0x00ea, B:44:0x00f0, B:48:0x00fc, B:61:0x011a, B:63:0x0120, B:69:0x0135, B:71:0x013a, B:73:0x013d, B:74:0x0149, B:75:0x014e, B:76:0x014f, B:77:0x0154), top: B:103:0x00d5 }] */
    public static TimeInterpolator a0(Context context, int i9, g0.a aVar) {
        u.f[] fVarArr;
        String strTrim;
        int i10;
        float[] fArr;
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i9, typedValue, true)) {
            return aVar;
        }
        if (typedValue.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be a string");
        }
        String strValueOf = String.valueOf(typedValue.string);
        if (O(strValueOf, "cubic-bezier")) {
            String[] strArrSplit = strValueOf.substring(13, strValueOf.length() - 1).split(",");
            if (strArrSplit.length == 4) {
                return b0.a.b(y(0, strArrSplit), y(1, strArrSplit), y(2, strArrSplit), y(3, strArrSplit));
            }
            throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + strArrSplit.length);
        }
        if (!O(strValueOf, com.heytap.backup.sdk.common.utils.Constants.MessagerConstants.PATH_KEY)) {
            throw new IllegalArgumentException("Invalid motion easing type: ".concat(strValueOf));
        }
        String strSubstring = strValueOf.substring(5, strValueOf.length() - 1);
        Path path = new Path();
        if (strSubstring == null) {
            fVarArr = null;
        } else {
            ArrayList arrayList = new ArrayList();
            int i11 = 0;
            int i12 = 0;
            int i13 = 1;
            while (i13 < strSubstring.length()) {
                while (i13 < strSubstring.length()) {
                    char cCharAt = strSubstring.charAt(i13);
                    if ((cCharAt - 'Z') * (cCharAt - 'A') > 0) {
                        if ((cCharAt - 'z') * (cCharAt - 'a') > 0) {
                            continue;
                        } else if (cCharAt != 'e' && cCharAt != 'E') {
                            strTrim = strSubstring.substring(i12, i13).trim();
                            if (strTrim.length() <= 0) {
                                if (strTrim.charAt(i11) != 'z' || strTrim.charAt(i11) == 'Z') {
                                    i10 = i11;
                                    fArr = new float[i10];
                                } else {
                                    try {
                                        float[] fArr2 = new float[strTrim.length()];
                                        int length = strTrim.length();
                                        int i14 = i11;
                                        int i15 = 1;
                                        while (i15 < length) {
                                            int i16 = i11;
                                            int i17 = i16;
                                            int i18 = i17;
                                            int i19 = i18;
                                            for (int i20 = i15; i20 < strTrim.length(); i20++) {
                                                char cCharAt2 = strTrim.charAt(i20);
                                                if (cCharAt2 == ' ') {
                                                    i16 = 0;
                                                    i18 = 1;
                                                } else if (cCharAt2 != 'E' && cCharAt2 != 'e') {
                                                    switch (cCharAt2) {
                                                        case ',':
                                                            i16 = 0;
                                                            i18 = 1;
                                                            break;
                                                        case '-':
                                                            if (i20 == i15 || i16 != 0) {
                                                                i16 = 0;
                                                            } else {
                                                                i16 = 0;
                                                                i18 = 1;
                                                                i19 = 1;
                                                            }
                                                            break;
                                                        case '.':
                                                            if (i17 == 0) {
                                                                i16 = 0;
                                                                i17 = 1;
                                                            } else {
                                                                i16 = 0;
                                                                i18 = 1;
                                                                i19 = 1;
                                                            }
                                                            break;
                                                        default:
                                                            i16 = 0;
                                                            break;
                                                    }
                                                } else {
                                                    i16 = 1;
                                                }
                                                if (i18 != 0) {
                                                    if (i15 < i20) {
                                                        fArr2[i14] = Float.parseFloat(strTrim.substring(i15, i20));
                                                        i14++;
                                                    }
                                                    if (i19 != 0) {
                                                        i15 = i20;
                                                    } else {
                                                        i15 = i20 + 1;
                                                    }
                                                    i11 = 0;
                                                }
                                            }
                                            if (i15 < i20) {
                                                fArr2[i14] = Float.parseFloat(strTrim.substring(i15, i20));
                                                i14++;
                                            }
                                            if (i19 != 0) {
                                                i15 = i20;
                                            } else {
                                                i15 = i20 + 1;
                                            }
                                            i11 = 0;
                                        }
                                        if (i14 < 0) {
                                            throw new IllegalArgumentException();
                                        }
                                        int length2 = fArr2.length;
                                        if (length2 < 0) {
                                            throw new ArrayIndexOutOfBoundsException();
                                        }
                                        fArr = new float[i14];
                                        System.arraycopy(fArr2, 0, fArr, 0, Math.min(i14, length2));
                                        i10 = 0;
                                    } catch (NumberFormatException e3) {
                                        throw new RuntimeException(dc.a.u("error in parsing \"", strTrim, "\""), e3);
                                    }
                                }
                                char cCharAt3 = strTrim.charAt(i10);
                                u.f fVar = new u.f();
                                fVar.f13211a = cCharAt3;
                                fVar.f13212b = fArr;
                                arrayList.add(fVar);
                            }
                            i12 = i13;
                            i11 = 0;
                            i13++;
                        }
                    } else if (cCharAt != 'e') {
                        continue;
                    }
                    i13++;
                }
                strTrim = strSubstring.substring(i12, i13).trim();
                if (strTrim.length() <= 0) {
                    if (strTrim.charAt(i11) != 'z') {
                        i10 = i11;
                        fArr = new float[i10];
                    } else {
                        i10 = i11;
                        fArr = new float[i10];
                    }
                    char cCharAt4 = strTrim.charAt(i10);
                    u.f fVar2 = new u.f();
                    fVar2.f13211a = cCharAt4;
                    fVar2.f13212b = fArr;
                    arrayList.add(fVar2);
                }
                i12 = i13;
                i11 = 0;
                i13++;
            }
            if (i13 - i12 == 1 && i12 < strSubstring.length()) {
                char cCharAt5 = strSubstring.charAt(i12);
                u.f fVar3 = new u.f();
                fVar3.f13211a = cCharAt5;
                fVar3.f13212b = new float[0];
                arrayList.add(fVar3);
            }
            fVarArr = (u.f[]) arrayList.toArray(new u.f[arrayList.size()]);
        }
        if (fVarArr != null) {
            try {
                u.f.b(fVarArr, path);
            } catch (RuntimeException e10) {
                throw new RuntimeException(androidx.view.e.D("Error in parsing ", strSubstring), e10);
            }
        } else {
            path = null;
        }
        return b0.a.c(path);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00b7 A[Catch: all -> 0x00b3, PHI: r2
      0x00b7: PHI (r2v1 java.lang.Thread) = (r2v0 java.lang.Thread), (r2v11 java.lang.Thread) binds: [B:7:0x000c, B:47:0x00b0] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000e, B:46:0x00ae, B:61:0x00e5, B:12:0x0023, B:52:0x00b6, B:53:0x00b7, B:64:0x00e9, B:65:0x00ea, B:13:0x0024, B:15:0x0031, B:25:0x004b, B:26:0x0052, B:28:0x005d, B:34:0x0072, B:35:0x0079, B:43:0x008a, B:44:0x00ac, B:18:0x0040, B:54:0x00b8, B:60:0x00e4, B:59:0x00c2), top: B:76:0x0003, inners: #2, #6 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static synchronized ClassLoader e0() {
        SecurityException e3;
        Thread thread;
        ThreadGroup threadGroup;
        if (f13267a == null) {
            Thread thread2 = f13268b;
            ClassLoader contextClassLoader = null;
            if (thread2 != null) {
                synchronized (thread2) {
                    try {
                        contextClassLoader = f13268b.getContextClassLoader();
                    } catch (SecurityException e10) {
                        String message = e10.getMessage();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 41);
                        sb2.append("Failed to get thread context classloader ");
                        sb2.append(message);
                        Log.w("DynamiteLoaderV2CL", sb2.toString());
                    }
                }
                f13267a = contextClassLoader;
            } else {
                ThreadGroup threadGroup2 = Looper.getMainLooper().getThread().getThreadGroup();
                if (threadGroup2 == null) {
                    thread2 = null;
                } else {
                    synchronized (Void.class) {
                        try {
                            try {
                                int iActiveGroupCount = threadGroup2.activeGroupCount();
                                ThreadGroup[] threadGroupArr = new ThreadGroup[iActiveGroupCount];
                                threadGroup2.enumerate(threadGroupArr);
                                int i9 = 0;
                                int i10 = 0;
                                while (true) {
                                    if (i10 >= iActiveGroupCount) {
                                        threadGroup = null;
                                        break;
                                    }
                                    threadGroup = threadGroupArr[i10];
                                    if ("dynamiteLoader".equals(threadGroup.getName())) {
                                        break;
                                    }
                                    i10++;
                                }
                                if (threadGroup == null) {
                                    threadGroup = new ThreadGroup(threadGroup2, "dynamiteLoader");
                                }
                                int iActiveCount = threadGroup.activeCount();
                                Thread[] threadArr = new Thread[iActiveCount];
                                threadGroup.enumerate(threadArr);
                                while (true) {
                                    if (i9 >= iActiveCount) {
                                        thread = null;
                                        break;
                                    }
                                    thread = threadArr[i9];
                                    if ("GmsDynamite".equals(thread.getName())) {
                                        break;
                                    }
                                    i9++;
                                }
                                if (thread == null) {
                                    try {
                                        c cVar = new c(threadGroup, "GmsDynamite");
                                        try {
                                            cVar.setContextClassLoader(null);
                                            cVar.start();
                                            thread = cVar;
                                        } catch (SecurityException e11) {
                                            e3 = e11;
                                            thread = cVar;
                                            String message2 = e3.getMessage();
                                            StringBuilder sb3 = new StringBuilder(String.valueOf(message2).length() + 39);
                                            sb3.append("Failed to enumerate thread/threadgroup ");
                                            sb3.append(message2);
                                            Log.w("DynamiteLoaderV2CL", sb3.toString());
                                        }
                                    } catch (SecurityException e12) {
                                        e3 = e12;
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        } catch (SecurityException e13) {
                            e3 = e13;
                            thread = null;
                        }
                    }
                    thread2 = thread;
                }
                f13268b = thread2;
                if (thread2 != null) {
                    synchronized (thread2) {
                        contextClassLoader = f13268b.getContextClassLoader();
                    }
                }
                f13267a = contextClassLoader;
            }
        }
        return f13267a;
    }

    public static final boolean i(Object[] objArr, int i9, int i10, List list) {
        if (i10 != list.size()) {
            return false;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (!j.b(objArr[i9 + i11], list.get(i11))) {
                return false;
            }
        }
        return true;
    }

    public static final String j(Object[] objArr, int i9, int i10, kotlin.collections.g gVar) {
        StringBuilder sb2 = new StringBuilder((i10 * 3) + 2);
        sb2.append("[");
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            Object obj = objArr[i9 + i11];
            if (obj == gVar) {
                sb2.append("(this Collection)");
            } else {
                sb2.append(obj);
            }
        }
        sb2.append("]");
        String string = sb2.toString();
        j.f(string, "toString(...)");
        return string;
    }

    public static HashMap k() {
        HashMap map = new HashMap();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdkName", UCHeaderHelperV2.HeaderXSDK.SDK_NAME);
            jSONObject.put("sdkBuildTime", "2024-01-16 14:58:22");
            jSONObject.put("sdkVersionName", "2.0.8");
            jSONObject.put("headerRevisedVersion", 1);
            map.put(UCHeaderHelperV2.HeaderXSDK.X_SDK, URLEncoder.encode(jSONObject.toString(), UCHeaderHelperV2.UTF_8));
        } catch (Exception e3) {
            ne.a.a("UCHeaderHelperV2", e3.toString());
        }
        return map;
    }

    public static String l(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b4 : bArr) {
            String hexString = Integer.toHexString(b4 & 255);
            if (hexString.length() == 1) {
                sb2.append("0".concat(hexString));
            } else {
                sb2.append(hexString);
            }
        }
        return sb2.toString().toLowerCase(Locale.getDefault());
    }

    public static void m(mg.b bVar, RandomAccessFile randomAccessFile, RandomAccessFile randomAccessFile2, long j2, byte[] bArr) throws IOException {
        byte[] bArr2 = new byte[bArr.length];
        int i9 = 0;
        while (true) {
            long j3 = i9;
            if (j3 >= j2) {
                return;
            }
            int iMin = (int) Math.min(j2 - j3, bArr.length);
            int i10 = 0;
            while (i10 < iMin) {
                i10 += bVar.read(bArr, i10, iMin - i10);
                if (i10 < 0) {
                    throw new IOException("Corrupt by wrong patch file");
                }
            }
            int i11 = 0;
            while (i11 < iMin) {
                i11 += randomAccessFile.read(bArr2, i11, iMin - i11);
                if (i11 < 0) {
                    throw new IOException("Corrupt by wrong patch file");
                }
            }
            for (int i12 = 0; i12 < i11; i12++) {
                bArr[i12] = (byte) (bArr[i12] + bArr2[i12]);
            }
            randomAccessFile2.write(bArr, 0, i11);
            i9 += i11;
        }
    }

    public static int n(t1 t1Var, androidx.emoji2.text.f fVar, View view, View view2, e1 e1Var, boolean z10) {
        if (e1Var.v() == 0 || t1Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z10) {
            return Math.abs(e1.J(view) - e1.J(view2)) + 1;
        }
        return Math.min(fVar.l(), fVar.b(view2) - fVar.e(view));
    }

    public static int o(t1 t1Var, androidx.emoji2.text.f fVar, View view, View view2, e1 e1Var, boolean z10, boolean z11) {
        if (e1Var.v() == 0 || t1Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z11 ? Math.max(0, (t1Var.b() - Math.max(e1.J(view), e1.J(view2))) - 1) : Math.max(0, Math.min(e1.J(view), e1.J(view2)));
        if (z10) {
            return Math.round((iMax * (Math.abs(fVar.b(view2) - fVar.e(view)) / (Math.abs(e1.J(view) - e1.J(view2)) + 1))) + (fVar.k() - fVar.e(view)));
        }
        return iMax;
    }

    public static int p(t1 t1Var, androidx.emoji2.text.f fVar, View view, View view2, e1 e1Var, boolean z10) {
        if (e1Var.v() == 0 || t1Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z10) {
            return t1Var.b();
        }
        return (int) (((fVar.b(view2) - fVar.e(view)) / (Math.abs(e1.J(view) - e1.J(view2)) + 1)) * t1Var.b());
    }

    public static String q(long j2, long j3) {
        if (j2 == 0) {
            return "0 KB/s";
        }
        return new DecimalFormat("0").format(j3 / (j2 * 1024)) + " KB/s";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AnimatorSet r(u5.e eVar, float f3, float f10, float f11) {
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(eVar, u5.b.f13276a, u5.a.f13274b, new u5.d(f3, f10, f11));
        u5.d revealInfo = eVar.getRevealInfo();
        if (revealInfo == null) {
            throw new IllegalStateException("Caller must set a non-null RevealInfo before calling this.");
        }
        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal((View) eVar, (int) f3, (int) f10, revealInfo.c, f11);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfObject, animatorCreateCircularReveal);
        return animatorSet;
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.preference.y, java.lang.Object] */
    public static void s(CompoundButton compoundButton, Preference preference) {
        ?? r1;
        if ((compoundButton instanceof COUISwitch) && ((COUISwitch) compoundButton).f3429f1) {
            aa.g gVar = preference.f1889f;
            if (gVar != null) {
                gVar.n(preference);
                return;
            }
            z zVar = preference.f1887b;
            if (zVar == null || (r1 = zVar.f1974h) == 0) {
                return;
            }
            r1.e(preference);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:58:0x008b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0099 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v8 */
    public static String t(String str) throws Throwable {
        Process processExec;
        BufferedInputStream bufferedInputStream;
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream2;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            processExec = Runtime.getRuntime().exec("sh");
            try {
                bufferedOutputStream = new BufferedOutputStream(processExec.getOutputStream());
                try {
                    bufferedInputStream2 = new BufferedInputStream(processExec.getInputStream());
                    try {
                        bufferedOutputStream.write(str.getBytes());
                        bufferedOutputStream.write(10);
                        bufferedOutputStream.flush();
                        bufferedOutputStream.close();
                        processExec.waitFor();
                        String strK = K(bufferedInputStream2);
                        try {
                            bufferedOutputStream.close();
                        } catch (IOException e3) {
                            a.a.q(e3.toString());
                        }
                        try {
                            bufferedInputStream2.close();
                        } catch (IOException e10) {
                            a.a.q(e10.toString());
                        }
                        processExec.destroy();
                        return strK;
                    } catch (Exception unused) {
                        if (bufferedOutputStream != null) {
                            try {
                                bufferedOutputStream.close();
                            } catch (IOException e11) {
                                a.a.q(e11.toString());
                            }
                        }
                        if (bufferedInputStream2 != 0) {
                            try {
                                bufferedInputStream2.close();
                            } catch (IOException e12) {
                                a.a.q(e12.toString());
                            }
                        }
                        if (processExec != null) {
                            processExec.destroy();
                        }
                        return null;
                    } catch (Throwable th) {
                        th = th;
                        bufferedOutputStream2 = bufferedOutputStream;
                        bufferedInputStream = bufferedInputStream2;
                        if (bufferedOutputStream2 != null) {
                            try {
                                bufferedOutputStream2.close();
                            } catch (IOException e13) {
                                a.a.q(e13.toString());
                            }
                        }
                        if (bufferedInputStream != 0) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e14) {
                                a.a.q(e14.toString());
                            }
                        }
                        if (processExec == null) {
                            throw th;
                        }
                        processExec.destroy();
                        throw th;
                    }
                } catch (Exception unused2) {
                    bufferedInputStream2 = 0;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedInputStream2 = 0;
                }
            } catch (Exception unused3) {
                bufferedOutputStream = null;
                bufferedInputStream2 = bufferedOutputStream;
                if (bufferedOutputStream != null) {
                    bufferedOutputStream.close();
                }
                if (bufferedInputStream2 != 0) {
                    bufferedInputStream2.close();
                }
                if (processExec != null) {
                    processExec.destroy();
                }
                return null;
            } catch (Throwable th3) {
                th = th3;
                bufferedInputStream = 0;
            }
        } catch (Exception unused4) {
            processExec = null;
            bufferedOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            processExec = null;
            bufferedInputStream = 0;
        }
    }

    public static String u(long j2) {
        StringBuilder sb2;
        if (j2 < 1000) {
            return j2 + "ms";
        }
        long j3 = j2 / 1000;
        if (j3 < 60) {
            return j3 + "s";
        }
        long j4 = j3 / 60;
        long j10 = j3 % 60;
        if (j4 < 60) {
            if (j10 <= 0) {
                return j4 + "m";
            }
            return j4 + "m" + j10 + "s";
        }
        long j11 = j4 / 60;
        long j12 = j4 % 60;
        if (j12 > 0) {
            sb2 = new StringBuilder();
            sb2.append(j11);
            sb2.append("h");
            sb2.append(j12);
            sb2.append("m");
        } else {
            sb2 = new StringBuilder();
            sb2.append(j11);
            sb2.append("h");
        }
        return sb2.toString();
    }

    public static String v(int i9) {
        return String.format("%02d:%02d", Integer.valueOf(i9 / 60), Integer.valueOf(i9 % 60));
    }

    public static String w(Context context) {
        ApplicationInfo applicationInfo;
        CharSequence charSequenceLoadLabel;
        try {
            PackageManager packageManager = context.getPackageManager();
            PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
            return (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null || (charSequenceLoadLabel = applicationInfo.loadLabel(packageManager)) == null) ? "0" : charSequenceLoadLabel.toString();
        } catch (Exception e3) {
            a.a.r("ApkInfoUtil", e3.toString());
            return "0";
        }
    }

    public static int x(Context context, String str) {
        if (context == null) {
            return 0;
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0).versionCode;
        } catch (PackageManager.NameNotFoundException e3) {
            s4.a.k("d", "getAppVersionCode exception: " + e3.getMessage());
            return 0;
        }
    }

    public static float y(int i9, String[] strArr) {
        float f3 = Float.parseFloat(strArr[i9]);
        if (f3 >= 0.0f && f3 <= 1.0f) {
            return f3;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f3);
    }

    public abstract boolean P();

    @Override // com.google.common.hash.a0
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public l c(byte[] bArr) {
        return e(0, bArr, bArr.length);
    }

    public abstract l W(char c4);

    public abstract void b0(boolean z10);

    public abstract void c0(boolean z10);

    public abstract TransformationMethod d0(TransformationMethod transformationMethod);

    @Override // com.google.common.hash.a0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public l f(CharSequence charSequence, Charset charset) {
        return c(charSequence.toString().getBytes(charset));
    }

    public abstract InputFilter[] z(InputFilter[] inputFilterArr);
}
