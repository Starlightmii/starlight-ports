package ra;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.net.Uri;
import android.util.Base64;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.os.OplusBuild;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Integer f8713a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Integer f8714b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Float f8715c = null;
    public static Boolean d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Integer f8716e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f8717f = true;

    public static final w9.g a(Throwable th) {
        ka.i.e(th, "exception");
        return new w9.g(th);
    }

    public static int b() {
        if (f8716e == null) {
            f8716e = Integer.valueOf(pa.d.l());
        }
        if (pa.d.a(37, 1) && h()) {
            return 1;
        }
        return (pa.d.a(33, 34) && h()) ? 0 : -1;
    }

    public static int c(int i7, String str) {
        try {
            String str2 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
            if (str2 != null) {
                String strTrim = str2.trim();
                if (!strTrim.isEmpty()) {
                    return Integer.parseInt(strTrim);
                }
            }
        } catch (ClassNotFoundException e10) {
            w4.a.b("RoundCornerUtil", "Class not found:" + e10);
        } catch (IllegalAccessException e11) {
            w4.a.b("RoundCornerUtil", "Illegal access:" + e11);
        } catch (NoSuchMethodException e12) {
            w4.a.b("RoundCornerUtil", "Method not found:" + e12);
        } catch (NumberFormatException e13) {
            w4.a.b("RoundCornerUtil", "Illegal access:" + e13);
        } catch (InvocationTargetException e14) {
            w4.a.b("RoundCornerUtil", "Invocation target exception:" + e14);
        }
        return i7;
    }

    public static boolean d(Context context) {
        if (context == null) {
            return false;
        }
        try {
            return OplusFeatureConfigManager.getInstance().hasFeature("oplus.hardware.type.fold");
        } catch (Error | Exception e10) {
            Log.d("AppFeatureUtil", "Load feature_fold failed : " + e10.getMessage());
            return false;
        }
    }

    public static boolean e(MotionEvent motionEvent, int i7) {
        return (motionEvent.getSource() & i7) == i7;
    }

    public static boolean f(Uri uri) {
        return uri != null && com.heytap.mcssdk.constant.b.f5038g.equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    public static boolean g() {
        int i7;
        if (f8716e == null) {
            f8716e = Integer.valueOf(pa.d.l());
        }
        if (f8716e.intValue() > 34) {
            return true;
        }
        if (f8716e.intValue() == 34) {
            try {
                i7 = OplusBuild.VERSION.SDK_SUB_VERSION;
            } catch (Throwable unused) {
                i7 = 0;
            }
            if (i7 >= 12) {
                return true;
            }
        }
        return false;
    }

    public static boolean h() {
        Boolean bool = d;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (j()) {
            if (f8713a == null) {
                f8713a = Integer.valueOf(c(3, "persist.sys.oplus.anim_level"));
            }
            if (f8714b == null) {
                f8714b = Integer.valueOf(c(3, "persist.sys.oplus.upgrade_anim_level"));
            }
            if (f8715c == null) {
                f8715c = Float.valueOf(c(170, "persist.sys.oplus.default_smooth_weight") / 100.0f);
            }
            d = Boolean.valueOf((f8713a.intValue() < 3 || f8714b.intValue() < 3) && f8715c.floatValue() != 2.0f);
        } else {
            d = Boolean.FALSE;
        }
        return d.booleanValue();
    }

    public static boolean i() {
        int i7;
        if (f8716e == null) {
            f8716e = Integer.valueOf(pa.d.l());
        }
        if (f8716e.intValue() > 34) {
            return true;
        }
        if (f8716e.intValue() == 34) {
            try {
                i7 = OplusBuild.VERSION.SDK_SUB_VERSION;
            } catch (Throwable unused) {
                i7 = 0;
            }
            if (i7 >= 10) {
                return true;
            }
        }
        return false;
    }

    public static boolean j() {
        if (f8716e == null) {
            f8716e = Integer.valueOf(pa.d.l());
        }
        return f8716e.intValue() >= 34;
    }

    public static void k(InputConnection inputConnection, EditorInfo editorInfo, TextView textView) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    public static String l(String str) {
        if (str == null) {
            return null;
        }
        try {
            byte[][] bArr = {str.getBytes(StandardCharsets.UTF_8)};
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            for (byte[] bArr2 : bArr) {
                messageDigest.update(bArr2);
            }
            return Base64.encodeToString(messageDigest.digest(), 2);
        } catch (NoSuchAlgorithmException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static boolean m(boolean z10) {
        if (j()) {
            return !z10 || i();
        }
        return false;
    }

    public static final void n(Object obj) throws Throwable {
        if (obj instanceof w9.g) {
            throw ((w9.g) obj).f10209a;
        }
    }

    public static Bitmap o(Bitmap bitmap, int i7) {
        Paint paint = new Paint();
        paint.setColorFilter(new PorterDuffColorFilter(i7, PorterDuff.Mode.SRC_IN));
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        bitmapCreateBitmap.setDensity(bitmap.getDensity());
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }
}
