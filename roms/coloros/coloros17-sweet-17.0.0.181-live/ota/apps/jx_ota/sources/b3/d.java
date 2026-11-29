package b3;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import androidx.view.e;
import com.coui.appcompat.uiutil.AnimLevel;
import com.oplus.view.OplusView;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AnimLevel f2616a = AnimLevel.MID_END;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f2617b = -1;

    public static float[] a(int i9) {
        return new float[]{((i9 >> 16) & 255) / 255.0f, ((i9 >> 8) & 255) / 255.0f, (i9 & 255) / 255.0f, ((i9 >> 24) & 255) / 255.0f};
    }

    public static boolean b(AnimLevel animLevel) {
        if (f2617b == -1) {
            f2617b = d();
        }
        return f2617b <= animLevel.getIntValue() && f2617b != -1;
    }

    public static Activity c(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    public static int d() {
        try {
            String str = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, "persist.sys.oplus.anim_level");
            if (TextUtils.isEmpty(str)) {
                return -1;
            }
            return Integer.parseInt(str.trim());
        } catch (Exception e3) {
            e2.a.c("UIUtil", "getAnimLevelVersion e: " + e3);
            return -1;
        }
    }

    public static final float e(float f3, float f10, float f11) {
        return e.a(f10, f3, f11, f3);
    }

    public static int f(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public static Point g(Context context) {
        WindowManager windowManager;
        Display defaultDisplay;
        Point point = new Point();
        if (context != null && (windowManager = (WindowManager) context.getSystemService("window")) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            defaultDisplay.getRealSize(point);
        }
        return point;
    }

    public static int h(int i9, Context context) {
        return Math.round(i9 / context.getResources().getDisplayMetrics().density);
    }

    public static void i(View view, int i9, int i10, int i11, int i12) {
        if (s4.a.g(40, 2)) {
            try {
                OplusView.setClipExpandSize(view, i9, i10, i11, i12);
            } catch (NoClassDefFoundError | NoSuchMethodError unused) {
            }
        }
    }

    public static void j(View view) {
        if (s4.a.g(40, 2)) {
            try {
                OplusView.setShadowClippingEnabled(view, true);
            } catch (NoClassDefFoundError | NoSuchMethodError unused) {
            }
        }
    }
}
