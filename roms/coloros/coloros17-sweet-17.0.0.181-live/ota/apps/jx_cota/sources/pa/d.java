package pa;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.view.View;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.oplus.os.OplusBuild;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.codec.binary.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f8297a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile r7.c f8298b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile r7.b f8299c = null;
    public static boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f8300e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f8301f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Context f8302g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f8303h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f8304i = false;
    public static int j = -1;

    public static boolean a(int i7, int i10) {
        int i11;
        if (l() > i7) {
            return true;
        }
        if (l() == i7) {
            try {
                i11 = OplusBuild.VERSION.SDK_SUB_VERSION;
            } catch (Throwable unused) {
                i11 = 0;
            }
            if (i11 >= i10) {
                return true;
            }
        }
        return false;
    }

    public static final void b(String str, String str2) {
        ka.i.e(str, "tag");
        ka.i.e(str2, "info");
        String strConcat = "OplusBootRegUISDK_1.0.2: ".concat(str);
        if (f8304i) {
            Log.d(strConcat, str2);
        }
    }

    public static String c(String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String[] strArrSplit = str.split("%IV1%");
        byte[] bArrDecode = new e7.a().decode(StringUtils.getBytesUtf8(strArrSplit[0]));
        byte[] bArrDecode2 = new e7.a().decode(StringUtils.getBytesUtf8(strArrSplit[1]));
        SecretKeySpec secretKeySpec = new SecretKeySpec(new e7.a().decode(StringUtils.getBytesUtf8("isvrbeT7qUywVEZ1Ia0/aUVA/TcFaeV0wC8qFLc8rg4=")), "AES");
        Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
        cipher.init(2, secretKeySpec, new IvParameterSpec(bArrDecode2));
        return new String(cipher.doFinal(bArrDecode));
    }

    public static final void d(String str, String str2) {
        ka.i.e(str, "tag");
        ka.i.e(str2, "info");
        String strConcat = "OplusBootRegUISDK_1.0.2: ".concat(str);
        if (f8304i) {
            Log.e(strConcat, str2);
        }
    }

    public static void e() {
        int i7 = f8297a;
        if (i7 > 0) {
            f8297a = i7 - 1;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class g(qa.b bVar) {
        ka.i.e(bVar, "<this>");
        Class clsA = ((ka.d) bVar).a();
        if (clsA.isPrimitive()) {
            String name = clsA.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return clsA;
    }

    public static String h() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        return ".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName() + "()";
    }

    public static String i() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        return ".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ")";
    }

    public static String j(Context context, int i7) {
        if (i7 == -1) {
            return "UNKNOWN";
        }
        try {
            return context.getResources().getResourceEntryName(i7);
        } catch (Exception unused) {
            return okio.a.f(i7, "?");
        }
    }

    public static String k(View view) {
        try {
            return view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception unused) {
            return "UNKNOWN";
        }
    }

    public static int l() {
        boolean z10;
        String strValueOf;
        try {
            Class.forName("com.oplus.os.OplusBuild");
            z10 = true;
        } catch (Exception unused) {
            z10 = false;
        }
        char[] cArr = w5.a.f10037b;
        if (z10) {
            strValueOf = "com.oplus.os.OplusBuild";
        } else {
            w5.a.a().getClass();
            char[] cArr2 = new char[23];
            for (int i7 = 0; i7 < 23; i7++) {
                cArr2[i7] = cArr[w5.a.d[i7]];
            }
            strValueOf = String.valueOf(cArr2);
        }
        f8303h = strValueOf;
        try {
            Class.forName("com.oplus.os.OplusBuild");
        } catch (Exception unused2) {
            w5.a.a().getClass();
            char[] cArr3 = new char[17];
            for (int i10 = 0; i10 < 17; i10++) {
                cArr3[i10] = cArr[w5.a.f10039e[i10]];
            }
            String.valueOf(cArr3);
        }
        try {
            Class.forName(f8303h);
            return OplusBuild.VERSION.SDK_VERSION;
        } catch (Throwable th) {
            Log.e("COUIVersionUtil", "getOSVersionCode failed. error = " + th.getMessage());
            return 0;
        }
    }

    public static int p(Context context, int i7) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i7});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public static final void q(String str, String str2) {
        ka.i.e(str, "tag");
        ka.i.e(str2, "info");
        String strConcat = "OplusBootRegUISDK_1.0.2: ".concat(str);
        if (f8304i) {
            Log.w(strConcat, str2);
        }
    }

    public abstract a4.b f();

    public abstract a4.b m();

    public void n(FloatingActionButton floatingActionButton) {
    }

    public void o() {
    }
}
