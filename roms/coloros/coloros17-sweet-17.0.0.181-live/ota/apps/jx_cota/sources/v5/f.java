package v5;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import com.oplus.view.OplusView;
import com.support.appcompat.R$dimen;
import com.support.appcompat.R$integer;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f9846a = -1;

    public static void a(View view) {
        if (pa.d.a(34, 2)) {
            k(view, 0.0f, 0, 0, 0, 0, -1);
        } else {
            if (view == null) {
                return;
            }
            view.setOutlineSpotShadowColor(0);
            view.setElevation(0 * 1.0f);
        }
    }

    public static float[] b(int i7) {
        return new float[]{((i7 >> 16) & 255) / 255.0f, ((i7 >> 8) & 255) / 255.0f, (i7 & 255) / 255.0f, ((i7 >> 24) & 255) / 255.0f};
    }

    public static boolean c(a aVar) {
        if (f9846a == -1) {
            f9846a = f();
        }
        int i7 = f9846a;
        return i7 <= aVar.f9820a && i7 != -1;
    }

    public static Activity d(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    public static int e(MotionEvent motionEvent, int i7) {
        return Math.min(Math.max(0, i7), motionEvent.getPointerCount() - 1);
    }

    public static int f() {
        try {
            String str = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, "persist.sys.oplus.anim_level");
            if (TextUtils.isEmpty(str)) {
                return -1;
            }
            return Integer.parseInt(str.trim());
        } catch (Exception e10) {
            w4.a.b("UIUtil", "getAnimLevelVersion e: " + e10);
            return -1;
        }
    }

    public static final float g(float f2, float f10, float f11) {
        return okio.a.c(f10, f2, f11, f2);
    }

    public static int h(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public static Point i(Context context) {
        WindowManager windowManager;
        Display defaultDisplay;
        Point point = new Point();
        if (context != null && (windowManager = (WindowManager) context.getSystemService("window")) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            defaultDisplay.getRealSize(point);
        }
        return point;
    }

    public static void j(View view, int i7, int i10, int i11, float f2) {
        if (view == null) {
            w4.a.b("ShadowUtils", "setElevationToView view is null");
            return;
        }
        if (!pa.d.a(34, 2)) {
            view.setOutlineSpotShadowColor(i11);
            view.setElevation(i10 * 1.0f);
            return;
        }
        Resources resources = view.getContext().getResources();
        if (i7 == 0) {
            k(view, resources.getDimensionPixelSize(R$dimen.coui_shadow_elevation_level1) * f2, Color.argb(resources.getInteger(R$integer.coui_shadow_color_lv1), 0, 0, 0), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_y_level1), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_z_level1), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_r_level1), resources.getDimensionPixelSize(R$dimen.coui_shadow_blur_r_level1));
            return;
        }
        if (i7 == 1) {
            k(view, resources.getDimensionPixelSize(R$dimen.coui_shadow_elevation_level2) * f2, Color.argb(resources.getInteger(R$integer.coui_shadow_color_lv2), 0, 0, 0), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_y_level2), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_z_level2), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_r_level2), resources.getDimensionPixelSize(R$dimen.coui_shadow_blur_r_level2));
            return;
        }
        if (i7 == 5) {
            k(view, resources.getDimensionPixelSize(R$dimen.coui_shadow_elevation_level3a) * f2, Color.argb(resources.getInteger(R$integer.coui_shadow_color_lv3a), 0, 0, 0), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_y_level3a), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_z_level3a), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_r_level3a), resources.getDimensionPixelSize(R$dimen.coui_shadow_blur_r_level3a));
            return;
        }
        if (i7 == 2) {
            k(view, resources.getDimensionPixelSize(R$dimen.coui_shadow_elevation_level3b) * f2, Color.argb(resources.getInteger(R$integer.coui_shadow_color_lv3b), 0, 0, 0), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_y_level3b), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_z_level3b), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_r_level3b), resources.getDimensionPixelSize(R$dimen.coui_shadow_blur_r_level3b));
        } else if (i7 == 3) {
            k(view, resources.getDimensionPixelSize(R$dimen.coui_shadow_elevation_level4) * f2, Color.argb(resources.getInteger(R$integer.coui_shadow_color_lv4), 0, 0, 0), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_y_level4), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_z_level4), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_r_level4), resources.getDimensionPixelSize(R$dimen.coui_shadow_blur_r_level4));
        } else if (i7 == 4) {
            k(view, resources.getDimensionPixelSize(R$dimen.coui_shadow_elevation_level5) * f2, Color.argb(resources.getInteger(R$integer.coui_shadow_color_lv5), 0, 0, 0), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_y_level5), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_z_level5), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_r_level5), resources.getDimensionPixelSize(R$dimen.coui_shadow_blur_r_level5));
        }
    }

    public static void k(View view, float f2, int i7, int i10, int i11, int i12, int i13) {
        if (view != null && pa.d.a(34, 2)) {
            view.setOutlineAmbientShadowColor(i7);
            view.setOutlineSpotShadowColor(i7);
            view.setElevation(f2);
            try {
                new OplusView(view).setOverrideLightSourceGeometry(-1.0f, i10, i11, i12, i13);
            } catch (Exception e10) {
                w4.a.a("ShadowUtils", "setOverrideLightSourceGeometry error:" + e10.getMessage());
            }
        }
    }

    public static void l(View view, int i7, int i10, int i11, int i12) {
        if (pa.d.a(40, 2)) {
            try {
                OplusView.setClipExpandSize(view, i7, i10, i11, i12);
            } catch (NoClassDefFoundError | NoSuchMethodError unused) {
            }
        }
    }

    public static void m(View view) {
        if (pa.d.a(40, 2)) {
            try {
                OplusView.setShadowClippingEnabled(view, true);
            } catch (NoClassDefFoundError | NoSuchMethodError unused) {
            }
        }
    }
}
