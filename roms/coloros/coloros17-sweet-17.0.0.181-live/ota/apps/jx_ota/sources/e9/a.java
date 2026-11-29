package e9;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.os.LocaleList;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import androidx.core.view.h;
import com.allawn.cryptography.util.cbor.CborTagType;
import com.coui.appcompat.progressbar.o;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.coui.component.responsiveui.window.WindowWidthSizeClass;
import com.customer.feedback.sdk.activity.FeedbackActivity;
import com.customer.feedback.sdk.feedbacka;
import com.customer.feedback.sdk.util.LogUtil;
import com.google.common.base.y;
import com.heytap.msp.okipc.Constants;
import com.oplus.common.ScreenUtil$ScreenType;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.drs.core.db.service.c;
import com.oplus.drs.core.db.service.i;
import com.oplus.drs.core.db.service.t;
import com.oplus.ota.R;
import com.oplus.otaui.activity.BaseActivity;
import com.oplus.view.OplusView;
import com.platform.usercenter.common.net.newnet.AcIdSdkNetManager;
import com.support.appcompat.R$dimen;
import com.support.appcompat.R$integer;
import dalvik.system.ZipPathValidator;
import dg.d;
import java.math.BigInteger;
import java.net.IDN;
import java.net.InetAddress;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import k8.f;
import k8.r;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.n;
import kotlin.text.v;
import n8.g;
import n8.l;
import nd.b;
import okio.Buffer;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile i f8708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile t f8709b;
    public static volatile o c;
    public static volatile c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile b f8710e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile h f8711f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile com.oplus.nearx.track.internal.db.c f8712g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static AcIdSdkNetManager.a f8713h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f8714i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final byte[] f8715j = {111, 112, 112, 111};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final byte[] f8716k = {67, 79, 76, 79, 82, 79, 83};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final byte[] f8717l = {111, 110, 101, 112, 108, 117, 115};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static boolean f8718m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int f8719n;

    public static int A(Context context) {
        if (OplusFeatureConfigManager.getInstance().hasFeature("oplus.hardware.type.fold") && !n8.h.L(context)) {
            return 400;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        ResponsiveUIModel responsiveUIModelChooseMargin = new ResponsiveUIModel(context, displayMetrics.widthPixels, displayMetrics.heightPixels).chooseMargin(MarginType.MARGIN_LARGE);
        WindowWidthSizeClass windowWidthSizeClass = responsiveUIModelChooseMargin.windowSizeClass().getWindowWidthSizeClass();
        if ((context instanceof Activity) && g.E1((Activity) context)) {
            return Constants.STATUS_EMPTY_RESPONSE;
        }
        if (WindowWidthSizeClass.Compact.equals(windowWidthSizeClass)) {
            l.c("ScreenUtil", "responsiveUIForMainUI SMALL");
            return 400;
        }
        if (WindowWidthSizeClass.Medium.equals(windowWidthSizeClass)) {
            int iCalculateGridWidth = responsiveUIModelChooseMargin.calculateGridWidth(6);
            int iT1 = g.T1(iCalculateGridWidth, context);
            l.c("ScreenUtil", "responsiveUIForMainUI MEDIUM, width = " + iCalculateGridWidth + ",dp = " + iT1);
            return iT1;
        }
        if (!WindowWidthSizeClass.Expanded.equals(windowWidthSizeClass)) {
            l.c("ScreenUtil", "responsiveUIForMainUI OTHER");
            return 400;
        }
        int iE = J(context) ? g.E(context, 660) : responsiveUIModelChooseMargin.calculateGridWidth(6);
        int iT2 = g.T1(iE, context);
        l.c("ScreenUtil", "responsiveUIForMainUI LARGER, width = " + iE + ",dp = " + iT2);
        return iT2;
    }

    public static ScreenUtil$ScreenType B(Context context) {
        WindowWidthSizeClass windowWidthSizeClassF = F(context);
        if (WindowWidthSizeClass.Compact.equals(windowWidthSizeClassF)) {
            return ScreenUtil$ScreenType.SMALL;
        }
        if (WindowWidthSizeClass.Medium.equals(windowWidthSizeClassF)) {
            return ScreenUtil$ScreenType.MEDIUM;
        }
        if (WindowWidthSizeClass.Expanded.equals(windowWidthSizeClassF)) {
            return ((context instanceof Activity) && g.E1((Activity) context)) ? ScreenUtil$ScreenType.MEDIUM : ScreenUtil$ScreenType.LARGE;
        }
        return ScreenUtil$ScreenType.SMALL;
    }

    public static ScreenUtil$ScreenType C(Context context) {
        if (context != null) {
            return (!OplusFeatureConfigManager.getInstance().hasFeature("oplus.hardware.type.fold") || n8.h.L(context)) ? B(context) : ScreenUtil$ScreenType.SMALL;
        }
        l.c("ScreenUtil", "getScreenTypeLogic: context is null.");
        return ScreenUtil$ScreenType.SMALL;
    }

    public static int D(BaseActivity baseActivity) {
        if (baseActivity == null) {
            l.c("ScreenUtil", "getSmallestScreenWidthDp: context is null.");
            return 400;
        }
        WindowWidthSizeClass windowWidthSizeClassF = F(baseActivity);
        if (WindowWidthSizeClass.Compact.equals(windowWidthSizeClassF)) {
            l.c("ScreenUtil", "SMALL");
            return 400;
        }
        if (WindowWidthSizeClass.Medium.equals(windowWidthSizeClassF)) {
            l.c("ScreenUtil", "MEDIUM");
            return Constants.STATUS_EMPTY_RESPONSE;
        }
        if (WindowWidthSizeClass.Expanded.equals(windowWidthSizeClassF)) {
            l.c("ScreenUtil", "LARGER");
            return 700;
        }
        l.c("ScreenUtil", "OTHER");
        return 400;
    }

    public static int E(Context context) {
        int iT1;
        if (context == null) {
            l.c("ScreenUtil", "getSmallestScreenWidthDpLogic: context is null.");
            return 400;
        }
        if (OplusFeatureConfigManager.getInstance().hasFeature("oplus.hardware.type.fold") && !n8.h.L(context)) {
            return 400;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        ResponsiveUIModel responsiveUIModelChooseMargin = new ResponsiveUIModel(context, displayMetrics.widthPixels, displayMetrics.heightPixels).chooseMargin(MarginType.MARGIN_LARGE);
        WindowWidthSizeClass windowWidthSizeClass = responsiveUIModelChooseMargin.windowSizeClass().getWindowWidthSizeClass();
        if (WindowWidthSizeClass.Compact.equals(windowWidthSizeClass)) {
            l.c("ScreenUtil", "responsiveUI SMALL");
            return 400;
        }
        if (WindowWidthSizeClass.Medium.equals(windowWidthSizeClass)) {
            int iCalculateGridWidth = responsiveUIModelChooseMargin.calculateGridWidth(6);
            iT1 = g.T1(iCalculateGridWidth, context);
            l.c("ScreenUtil", "responsiveUI MEDIUM, width = " + iCalculateGridWidth + ",dp = " + iT1);
        } else {
            if (!WindowWidthSizeClass.Expanded.equals(windowWidthSizeClass)) {
                l.c("ScreenUtil", "responsiveUI OTHER");
                return 400;
            }
            int iCalculateGridWidth2 = responsiveUIModelChooseMargin.calculateGridWidth(8);
            iT1 = g.T1(iCalculateGridWidth2, context);
            l.c("ScreenUtil", "responsiveUI LARGER, width = " + iCalculateGridWidth2 + ",dp = " + iT1);
        }
        return iT1;
    }

    public static WindowWidthSizeClass F(Context context) {
        if (context != null) {
            return new ResponsiveUIModel(context, context.getResources().getDisplayMetrics().widthPixels, 0).chooseMargin(MarginType.MARGIN_LARGE).windowSizeClass().getWindowWidthSizeClass();
        }
        l.c("ScreenUtil", "getWindowWidthSizeClass: context is null.");
        return WindowWidthSizeClass.Compact;
    }

    public static void G(String str, String str2) {
        AcIdSdkNetManager.a aVar = f8713h;
        if (aVar != null) {
            aVar.i(str, str2);
        }
    }

    public static boolean H(int i9, Rect rect, Rect rect2) {
        if (i9 == 17) {
            int i10 = rect.right;
            int i11 = rect2.right;
            return (i10 > i11 || rect.left >= i11) && rect.left > rect2.left;
        }
        if (i9 == 33) {
            int i12 = rect.bottom;
            int i13 = rect2.bottom;
            return (i12 > i13 || rect.top >= i13) && rect.top > rect2.top;
        }
        if (i9 == 66) {
            int i14 = rect.left;
            int i15 = rect2.left;
            return (i14 < i15 || rect.right <= i15) && rect.right < rect2.right;
        }
        if (i9 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i16 = rect.top;
        int i17 = rect2.top;
        return (i16 < i17 || rect.bottom <= i17) && rect.bottom < rect2.bottom;
    }

    public static boolean I(int i9) {
        boolean z10;
        if (i9 != 0) {
            ThreadLocal threadLocal = u.a.f13206a;
            double[] dArr = (double[]) threadLocal.get();
            if (dArr == null) {
                dArr = new double[3];
                threadLocal.set(dArr);
            }
            int iRed = Color.red(i9);
            int iGreen = Color.green(i9);
            int iBlue = Color.blue(i9);
            if (dArr.length != 3) {
                throw new IllegalArgumentException("outXyz must have a length of 3.");
            }
            double d10 = ((double) iRed) / 255.0d;
            double dPow = d10 < 0.04045d ? d10 / 12.92d : Math.pow((d10 + 0.055d) / 1.055d, 2.4d);
            double d11 = ((double) iGreen) / 255.0d;
            double dPow2 = d11 < 0.04045d ? d11 / 12.92d : Math.pow((d11 + 0.055d) / 1.055d, 2.4d);
            double d12 = ((double) iBlue) / 255.0d;
            double dPow3 = d12 < 0.04045d ? d12 / 12.92d : Math.pow((d12 + 0.055d) / 1.055d, 2.4d);
            z10 = false;
            dArr[0] = ((0.1805d * dPow3) + (0.3576d * dPow2) + (0.4124d * dPow)) * 100.0d;
            double d13 = ((0.0722d * dPow3) + (0.7152d * dPow2) + (0.2126d * dPow)) * 100.0d;
            dArr[1] = d13;
            dArr[2] = ((dPow3 * 0.9505d) + (dPow2 * 0.1192d) + (dPow * 0.0193d)) * 100.0d;
            if (d13 / 100.0d > 0.5d) {
                return true;
            }
        } else {
            z10 = false;
        }
        return z10;
    }

    public static boolean J(Context context) {
        if (B(context) == ScreenUtil$ScreenType.LARGE) {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            if (displayMetrics.widthPixels > displayMetrics.heightPixels) {
                return true;
            }
        }
        return false;
    }

    public static boolean K(ECParameterSpec eCParameterSpec, ECParameterSpec eCParameterSpec2) {
        return eCParameterSpec.getCurve().equals(eCParameterSpec2.getCurve()) && eCParameterSpec.getGenerator().equals(eCParameterSpec2.getGenerator()) && eCParameterSpec.getOrder().equals(eCParameterSpec2.getOrder()) && eCParameterSpec.getCofactor() == eCParameterSpec2.getCofactor();
    }

    public static int L(int i9, int i10, float f3) {
        return u.a.c(u.a.f(i10, Math.round(Color.alpha(i10) * f3)), i9);
    }

    public static int M(int i9, Rect rect, Rect rect2) {
        int i10;
        int i11;
        if (i9 == 17) {
            i10 = rect.left;
            i11 = rect2.right;
        } else if (i9 == 33) {
            i10 = rect.top;
            i11 = rect2.bottom;
        } else if (i9 == 66) {
            i10 = rect2.left;
            i11 = rect.right;
        } else {
            if (i9 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i10 = rect2.top;
            i11 = rect.bottom;
        }
        return Math.max(0, i10 - i11);
    }

    public static void N(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            String str2 = "drain_done_" + str;
            SharedPreferences sharedPreferences = w8.b.a(context, "drs_sdk_storage").f13530a.f13531a;
            if (sharedPreferences != null) {
                try {
                    sharedPreferences.edit().putBoolean(str2, true).apply();
                } catch (Throwable unused) {
                }
            }
            com.oplus.drs.rom.sdk.comm.log.c.e("StandaloneDrainGuard", "markDrained: appId=%s", str);
        } catch (Throwable th) {
            com.oplus.drs.rom.sdk.comm.log.c.c("StandaloneDrainGuard", "markDrained error", th, new Object[0]);
        }
    }

    public static int O(int i9, Rect rect, Rect rect2) {
        if (i9 != 17) {
            if (i9 != 33) {
                if (i9 != 66) {
                    if (i9 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return Math.abs(((rect.width() / 2) + rect.left) - ((rect2.width() / 2) + rect2.left));
        }
        return Math.abs(((rect.height() / 2) + rect.top) - ((rect2.height() / 2) + rect2.top));
    }

    public static g8.a P(com.oplus.anim.parser.moshi.b bVar, com.oplus.anim.a aVar) {
        return new g8.a(r.a(bVar, aVar, 1.0f, f.f10712b, false), 0);
    }

    public static g8.b Q(com.oplus.anim.parser.moshi.a aVar, com.oplus.anim.a aVar2, boolean z10) {
        return new g8.b(r.a(aVar, aVar2, z10 ? l8.f.c() : 1.0f, f.c, false), 3);
    }

    public static g8.a R(com.oplus.anim.parser.moshi.b bVar, com.oplus.anim.a aVar, int i9) {
        l7.c cVar = new l7.c();
        cVar.f11366a = i9;
        ArrayList arrayListA = r.a(bVar, aVar, 1.0f, cVar, false);
        for (int i10 = 0; i10 < arrayListA.size(); i10++) {
            m8.b bVar2 = (m8.b) arrayListA.get(i10);
            h8.c cVar2 = (h8.c) bVar2.f11545b;
            h8.c cVar3 = (h8.c) bVar2.c;
            if (cVar2 != null && cVar3 != null) {
                float[] fArr = cVar2.f9511a;
                int length = fArr.length;
                float[] fArr2 = cVar3.f9511a;
                if (length != fArr2.length) {
                    int length2 = fArr.length + fArr2.length;
                    float[] fArr3 = new float[length2];
                    System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
                    System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
                    Arrays.sort(fArr3);
                    float f3 = Float.NaN;
                    int i11 = 0;
                    for (int i12 = 0; i12 < length2; i12++) {
                        float f10 = fArr3[i12];
                        if (f10 != f3) {
                            fArr3[i11] = f10;
                            i11++;
                            f3 = fArr3[i12];
                        }
                    }
                    float[] fArrCopyOfRange = Arrays.copyOfRange(fArr3, 0, i11);
                    bVar2 = new m8.b(cVar2.a(fArrCopyOfRange), cVar3.a(fArrCopyOfRange));
                }
            }
            arrayListA.set(i10, bVar2);
        }
        return new g8.a(arrayListA, 1);
    }

    public static g8.a S(com.oplus.anim.parser.moshi.b bVar, com.oplus.anim.a aVar) {
        return new g8.a(r.a(bVar, aVar, 1.0f, f.d, false), 2);
    }

    public static g8.a T(com.oplus.anim.parser.moshi.b bVar, com.oplus.anim.a aVar) {
        return new g8.a(r.a(bVar, aVar, l8.f.c(), f.f10714f, true), 3);
    }

    public static TypedValue U(int i9, Context context) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i9, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static int V(Context context, int i9, String str) {
        TypedValue typedValueU = U(i9, context);
        if (typedValueU != null) {
            return typedValueU.data;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i9)));
    }

    public static int W(long j2) {
        if (j2 > 2147483647L) {
            return CborTagType.MAX_VALUE;
        }
        if (j2 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j2;
    }

    public static void X(View view, int i9, float f3) {
        Z(view, i9, 0, 0, 0, f3);
    }

    public static void Y(View view, int i9, int i10, int i11, int i12) {
        Z(view, i9, i10, i11, i12, 1.0f);
    }

    public static void Z(View view, int i9, int i10, int i11, int i12, float f3) {
        if (view == null) {
            e2.a.c("ShadowUtils", "setElevationToView view is null");
            return;
        }
        if (!s4.a.g(34, 2)) {
            if (i9 == -1) {
                view.setOutlineSpotShadowColor(0);
                view.setElevation(0 * 1.0f);
                return;
            } else {
                view.setOutlineSpotShadowColor(i12);
                view.setElevation(i10 * 1.0f);
                return;
            }
        }
        Resources resources = view.getContext().getResources();
        if (i9 == -1) {
            f(view);
            return;
        }
        if (i9 == 0) {
            a0(view, resources.getDimensionPixelSize(R$dimen.coui_shadow_elevation_level1) * f3, Color.argb(resources.getInteger(R$integer.coui_shadow_color_lv1), 0, 0, 0), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_y_level1), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_z_level1), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_r_level1), resources.getDimensionPixelSize(R$dimen.coui_shadow_blur_r_level1));
            return;
        }
        if (i9 == 1) {
            a0(view, resources.getDimensionPixelSize(R$dimen.coui_shadow_elevation_level2) * f3, Color.argb(resources.getInteger(R$integer.coui_shadow_color_lv2), 0, 0, 0), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_y_level2), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_z_level2), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_r_level2), resources.getDimensionPixelSize(R$dimen.coui_shadow_blur_r_level2));
            return;
        }
        if (i9 == 5) {
            a0(view, resources.getDimensionPixelSize(R$dimen.coui_shadow_elevation_level3a) * f3, Color.argb(resources.getInteger(R$integer.coui_shadow_color_lv3a), 0, 0, 0), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_y_level3a), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_z_level3a), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_r_level3a), resources.getDimensionPixelSize(R$dimen.coui_shadow_blur_r_level3a));
            return;
        }
        if (i9 == 2) {
            a0(view, resources.getDimensionPixelSize(R$dimen.coui_shadow_elevation_level3b) * f3, Color.argb(resources.getInteger(R$integer.coui_shadow_color_lv3b), 0, 0, 0), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_y_level3b), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_z_level3b), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_r_level3b), resources.getDimensionPixelSize(R$dimen.coui_shadow_blur_r_level3b));
            return;
        }
        if (i9 == 3) {
            a0(view, resources.getDimensionPixelSize(R$dimen.coui_shadow_elevation_level4) * f3, Color.argb(resources.getInteger(R$integer.coui_shadow_color_lv4), 0, 0, 0), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_y_level4), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_z_level4), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_r_level4), resources.getDimensionPixelSize(R$dimen.coui_shadow_blur_r_level4));
            return;
        }
        if (i9 == 4) {
            a0(view, resources.getDimensionPixelSize(R$dimen.coui_shadow_elevation_level5) * f3, Color.argb(resources.getInteger(R$integer.coui_shadow_color_lv5), 0, 0, 0), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_y_level5), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_z_level5), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_r_level5), resources.getDimensionPixelSize(R$dimen.coui_shadow_blur_r_level5));
        } else if (i9 == 6) {
            a0(view, resources.getDimensionPixelSize(R$dimen.coui_shadow_elevation_caustic_upper) * f3, Color.argb(resources.getInteger(R$integer.coui_shadow_color_alpha_caustic_upper), 0, 0, 0), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_y_caustic_upper), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_z_caustic_upper), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_r_caustic_upper), resources.getDimensionPixelSize(R$dimen.coui_shadow_blur_r_caustic_upper));
        } else if (i9 == 7) {
            a0(view, resources.getDimensionPixelSize(R$dimen.coui_shadow_elevation_caustic_down) * f3, Color.argb(resources.getInteger(R$integer.coui_shadow_color_alpha_caustic_down), 0, 0, 0), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_y_caustic_down), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_z_caustic_down), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_r_caustic_down), resources.getDimensionPixelSize(R$dimen.coui_shadow_blur_r_caustic_down));
        }
    }

    public static final void a(dg.a aVar, dg.c cVar, String str) {
        d.f8604i.fine(cVar.f8600b + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + aVar.f8595a);
    }

    public static void a0(View view, float f3, int i9, int i10, int i11, int i12, int i13) {
        if (view != null && s4.a.g(34, 2)) {
            view.setOutlineAmbientShadowColor(i9);
            view.setOutlineSpotShadowColor(i9);
            view.setElevation(f3);
            try {
                new OplusView(view).setOverrideLightSourceGeometry(-1.0f, i10, i11, i12, i13);
            } catch (Exception e3) {
                e2.a.a("ShadowUtils", "setOverrideLightSourceGeometry error:" + e3.getMessage());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0043  */
    /* JADX WARN: Code duplicated, block: B:25:0x0045 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:29:0x004e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0050 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0052 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    public static boolean b(int i9, Rect rect, Rect rect2, Rect rect3) {
        int iM;
        int i10;
        int i11;
        boolean zC = c(i9, rect, rect2);
        if (c(i9, rect, rect3) || !zC) {
            return false;
        }
        if (i9 != 17) {
            if (i9 != 33) {
                if (i9 != 66) {
                    if (i9 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    if (rect.bottom <= rect3.top) {
                        if (i9 != 17 && i9 != 66) {
                            iM = M(i9, rect, rect2);
                            if (i9 != 17) {
                                i10 = rect.left;
                                i11 = rect3.left;
                            } else if (i9 != 33) {
                                i10 = rect.top;
                                i11 = rect3.top;
                            } else if (i9 != 66) {
                                i10 = rect3.right;
                                i11 = rect.right;
                            } else {
                                if (i9 == 130) {
                                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                                }
                                i10 = rect3.bottom;
                                i11 = rect.bottom;
                            }
                            if (iM < Math.max(1, i10 - i11)) {
                                return true;
                            }
                            return false;
                        }
                    }
                } else if (rect.right <= rect3.left) {
                    if (i9 != 17) {
                        iM = M(i9, rect, rect2);
                        if (i9 != 17) {
                            i10 = rect.left;
                            i11 = rect3.left;
                        } else if (i9 != 33) {
                            i10 = rect.top;
                            i11 = rect3.top;
                        } else if (i9 != 66) {
                            i10 = rect3.right;
                            i11 = rect.right;
                        } else {
                            if (i9 == 130) {
                                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                            }
                            i10 = rect3.bottom;
                            i11 = rect.bottom;
                        }
                        if (iM < Math.max(1, i10 - i11)) {
                            return true;
                        }
                        return false;
                    }
                }
            } else if (rect.top >= rect3.bottom) {
                if (i9 != 17) {
                    iM = M(i9, rect, rect2);
                    if (i9 != 17) {
                        i10 = rect.left;
                        i11 = rect3.left;
                    } else if (i9 != 33) {
                        i10 = rect.top;
                        i11 = rect3.top;
                    } else if (i9 != 66) {
                        i10 = rect3.right;
                        i11 = rect.right;
                    } else {
                        if (i9 == 130) {
                            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        }
                        i10 = rect3.bottom;
                        i11 = rect.bottom;
                    }
                    if (iM < Math.max(1, i10 - i11)) {
                        return true;
                    }
                    return false;
                }
            }
        } else if (rect.left >= rect3.right) {
            if (i9 != 17) {
                iM = M(i9, rect, rect2);
                if (i9 != 17) {
                    i10 = rect.left;
                    i11 = rect3.left;
                } else if (i9 != 33) {
                    i10 = rect.top;
                    i11 = rect3.top;
                } else if (i9 != 66) {
                    i10 = rect3.right;
                    i11 = rect.right;
                } else {
                    if (i9 == 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    i10 = rect3.bottom;
                    i11 = rect.bottom;
                }
                if (iM < Math.max(1, i10 - i11)) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    public static void b0(Context context, boolean z10) {
        boolean zContains;
        if (context == null) {
            return;
        }
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            w8.b bVarA = w8.b.a(context, "drs_sdk_storage");
            if (z10) {
                SharedPreferences sharedPreferences = bVarA.f13530a.f13531a;
                if (sharedPreferences == null) {
                    zContains = false;
                } else {
                    try {
                        zContains = sharedPreferences.contains("standalone_time");
                    } catch (Throwable unused) {
                        zContains = false;
                    }
                }
                if (!zContains) {
                    bVarA.e("standalone_time", System.currentTimeMillis());
                }
            } else {
                bVarA.g("standalone_time");
            }
        } catch (Throwable th) {
            com.oplus.drs.rom.sdk.comm.log.c.c("StandaloneDrainGuard", "setIsStandalone error", th, new Object[0]);
        }
    }

    public static boolean c(int i9, Rect rect, Rect rect2) {
        if (i9 != 17) {
            if (i9 != 33) {
                if (i9 != 66) {
                    if (i9 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    public static void c0(Activity activity) {
        Window window = activity.getWindow();
        window.getDecorView().setSystemUiVisibility(Segment.SHARE_MINIMUM);
        window.setStatusBarColor(0);
        boolean z10 = activity.getResources().getBoolean(R.bool.is_navigation_light);
        boolean z11 = activity.getResources().getBoolean(R.bool.is_status_white);
        View decorView = activity.getWindow().getDecorView();
        activity.getWindow().addFlags(Integer.MIN_VALUE);
        if (z11) {
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 256);
        } else {
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | Segment.SIZE);
        }
        if (z10) {
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
        }
        if (32 == (activity.getResources().getConfiguration().uiMode & 48)) {
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
            return;
        }
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | Segment.SIZE);
        WindowInsetsController insetsController = activity.getWindow().getInsetsController();
        if (insetsController != null) {
            insetsController.setSystemBarsAppearance(8, 8);
        }
    }

    public static final void d(kotlin.reflect.c cVar, Object obj) {
        boolean zIsInstance;
        String str;
        j.g(cVar, "<this>");
        Class jClass = ((e) cVar).f10920a;
        j.g(jClass, "jClass");
        Map map = e.f10919b;
        j.e(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer num = (Integer) map.get(jClass);
        if (num != null) {
            zIsInstance = n.b(num.intValue(), obj);
        } else {
            zIsInstance = (jClass.isPrimitive() ? a.a.v(kotlin.jvm.internal.l.a(jClass)) : jClass).isInstance(obj);
        }
        if (zIsInstance) {
            j.e(obj, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast");
            return;
        }
        StringBuilder sb2 = new StringBuilder("Value cannot be cast to ");
        String canonicalName = null;
        if (!jClass.isAnonymousClass() && !jClass.isLocalClass()) {
            boolean zIsArray = jClass.isArray();
            HashMap map2 = e.c;
            if (zIsArray) {
                Class<?> componentType = jClass.getComponentType();
                if (componentType.isPrimitive() && (str = (String) map2.get(componentType.getName())) != null) {
                    canonicalName = str.concat("Array");
                }
                if (canonicalName == null) {
                    canonicalName = "kotlin.Array";
                }
            } else {
                canonicalName = (String) map2.get(jClass.getName());
                if (canonicalName == null) {
                    canonicalName = jClass.getCanonicalName();
                }
            }
        }
        sb2.append(canonicalName);
        throw new ClassCastException(sb2.toString());
    }

    public static Bitmap d0(Bitmap bitmap, int i9) {
        Paint paint = new Paint();
        paint.setColorFilter(new PorterDuffColorFilter(i9, PorterDuff.Mode.SRC_IN));
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        bitmapCreateBitmap.setDensity(bitmap.getDensity());
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }

    public static void e(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static final String e0(String str) {
        j.g(str, "<this>");
        int i9 = 0;
        int i10 = -1;
        if (!kotlin.text.o.a0(str, ":")) {
            try {
                String ascii = IDN.toASCII(str);
                j.f(ascii, "toASCII(host)");
                Locale US = Locale.US;
                j.f(US, "US");
                String lowerCase = ascii.toLowerCase(US);
                j.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (lowerCase.length() == 0) {
                    return null;
                }
                int length = lowerCase.length();
                for (int i11 = 0; i11 < length; i11++) {
                    char cCharAt = lowerCase.charAt(i11);
                    if (j.i(cCharAt, 31) <= 0 || j.i(cCharAt, 127) >= 0 || kotlin.text.o.e0(" #%/:?@[\\]", cCharAt, 0, false, 6) != -1) {
                        return null;
                    }
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress inetAddressJ = (v.U(str, "[", false) && v.N(str, "]", false)) ? j(1, str.length() - 1, str) : j(0, str.length(), str);
        if (inetAddressJ == null) {
            return null;
        }
        byte[] address = inetAddressJ.getAddress();
        if (address.length != 16) {
            if (address.length == 4) {
                return inetAddressJ.getHostAddress();
            }
            throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
        }
        int i12 = 0;
        int i13 = 0;
        while (i12 < address.length) {
            int i14 = i12;
            while (i14 < 16 && address[i14] == 0 && address[i14 + 1] == 0) {
                i14 += 2;
            }
            int i15 = i14 - i12;
            if (i15 > i13 && i15 >= 4) {
                i10 = i12;
                i13 = i15;
            }
            i12 = i14 + 2;
        }
        Buffer buffer = new Buffer();
        while (i9 < address.length) {
            if (i9 == i10) {
                buffer.writeByte(58);
                i9 += i13;
                if (i9 == 16) {
                    buffer.writeByte(58);
                }
            } else {
                if (i9 > 0) {
                    buffer.writeByte(58);
                }
                byte b4 = address[i9];
                byte[] bArr = cg.b.f2947a;
                buffer.writeHexadecimalUnsignedLong(((b4 & 255) << 8) | (address[i9 + 1] & 255));
                i9 += 2;
            }
        }
        return buffer.readUtf8();
    }

    public static void f(View view) {
        if (view == null) {
            return;
        }
        if (s4.a.g(34, 2)) {
            a0(view, 0.0f, 0, 0, 0, 0, -1);
        } else {
            view.setOutlineSpotShadowColor(0);
            view.setElevation(0 * 1.0f);
        }
    }

    public static boolean f0(String str) {
        String strTrim = str == null ? "" : str.trim();
        String str2 = (String) ic.i.f9941f.l("", "recruit_account_user_id");
        if (TextUtils.equals(str2 != null ? str2.trim() : "", strTrim)) {
            return false;
        }
        l.c("OtaAccountUtil", "account userId changed, clear account info agreed");
        ic.i.f9941f.p("recruit_account_info_agreed", false);
        ic.i.f9941f.u(strTrim, "recruit_account_user_id");
        return true;
    }

    public static int g(int i9, int i10) {
        return u.a.f(i9, (Color.alpha(i9) * i10) / 255);
    }

    public static void g0() {
        ZipPathValidator.clearCallback();
        l.c("AndroidVersionDepDecoupling", "zipPathValidator support clearCallback");
    }

    public static int h(int i9, int i10) {
        y.d("min (%s) must be less than or equal to max (%s)", i10, 1073741823, i10 <= 1073741823);
        return Math.min(Math.max(i9, i10), 1073741823);
    }

    public static void h0(int i9, Object[] objArr) {
        for (int i10 = 0; i10 < i9; i10++) {
            if (objArr[i10] == null) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 9);
                sb2.append("at index ");
                sb2.append(i10);
                throw new NullPointerException(sb2.toString());
            }
        }
    }

    public static void i(String str, String str2, Object obj) {
        Log.d("TransportRuntime.".concat(str), String.format(str2, obj));
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0062  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e A[LOOP:2: B:25:0x004c->B:50:0x008e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b1 A[LOOP:1: B:56:0x00a5->B:59:0x00b1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x00b7 A[EDGE_INSN: B:82:0x00b7->B:60:0x00b7 BREAK  A[LOOP:1: B:56:0x00a5->B:59:0x00b1], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v5 */
    public static final InetAddress j(int i9, int i10, String str) {
        int i11;
        ?? r14;
        int i12;
        char cCharAt;
        int i13;
        int i14;
        int i15;
        int iS;
        int i16 = 16;
        byte[] bArr = new byte[16];
        boolean z10 = false;
        int i17 = i9;
        int i18 = 0;
        int i19 = -1;
        int i20 = -1;
        while (true) {
            if (i17 >= i10) {
                i11 = i16;
                break;
            }
            if (i18 == i16) {
                return null;
            }
            int i21 = i17 + 2;
            if (i21 <= i10 && v.T(i17, str, "::", z10)) {
                if (i19 != -1) {
                    return null;
                }
                i18 += 2;
                if (i21 == i10) {
                    i11 = i16;
                    i19 = i18;
                    break;
                }
                i19 = i18;
                i20 = i21;
                i17 = i20;
                i14 = 0;
                while (i17 < i10) {
                    iS = cg.b.s(str.charAt(i17));
                    if (iS != -1) {
                        break;
                        break;
                    }
                    i14 = (i14 << 4) + iS;
                    i17++;
                }
                i15 = i17 - i20;
                if (i15 != 0) {
                }
                return null;
            }
            if (i18 != 0) {
                if (!v.T(i17, str, ":", z10)) {
                    if (v.T(i17, str, ".", z10)) {
                        int i22 = i18 - 2;
                        int i23 = i22;
                        while (i20 < i10) {
                            if (i23 != i16) {
                                if (i23 == i22) {
                                    r14 = z10;
                                    i12 = i20;
                                    while (i12 < i10) {
                                        cCharAt = str.charAt(i12);
                                        if (j.i(cCharAt, 48) < 0 || j.i(cCharAt, 57) > 0) {
                                            break;
                                        }
                                        if ((r14 != 0 || i20 == i12) && (i13 = ((r14 * 10) + cCharAt) - 48) <= 255) {
                                            i12++;
                                            r14 = i13;
                                        }
                                    }
                                    if (i12 - i20 == 0) {
                                        bArr[i23] = (byte) r14;
                                        i23++;
                                        i20 = i12;
                                        i16 = 16;
                                        z10 = false;
                                    }
                                } else if (str.charAt(i20) == '.') {
                                    i20++;
                                    r14 = z10;
                                    i12 = i20;
                                    while (i12 < i10) {
                                        cCharAt = str.charAt(i12);
                                        if (j.i(cCharAt, 48) < 0) {
                                            break;
                                        }
                                        break;
                                        break;
                                    }
                                    if (i12 - i20 == 0) {
                                        bArr[i23] = (byte) r14;
                                        i23++;
                                        i20 = i12;
                                        i16 = 16;
                                        z10 = false;
                                    }
                                }
                            }
                        }
                        if (i23 == i18 + 2) {
                            i18 += 2;
                            i11 = 16;
                            break;
                        }
                    }
                    return null;
                }
                i17++;
            }
            i20 = i17;
            i17 = i20;
            i14 = 0;
            while (i17 < i10) {
                iS = cg.b.s(str.charAt(i17));
                if (iS != -1) {
                    break;
                }
                i14 = (i14 << 4) + iS;
                i17++;
            }
            i15 = i17 - i20;
            if (i15 != 0 || i15 > 4) {
                return null;
            }
            int i24 = i18 + 1;
            bArr[i18] = (byte) ((i14 >>> 8) & 255);
            i18 += 2;
            bArr[i24] = (byte) (i14 & 255);
            i16 = 16;
            z10 = false;
        }
        if (i18 != i11) {
            if (i19 == -1) {
                return null;
            }
            int i25 = i18 - i19;
            System.arraycopy(bArr, i19, bArr, 16 - i25, i25);
            Arrays.fill(bArr, i19, (16 - i18) + i19, (byte) 0);
        }
        return InetAddress.getByAddress(bArr);
    }

    public static void k(String str, String str2) {
        AcIdSdkNetManager.a aVar = f8713h;
        if (aVar != null) {
            aVar.e(str, str2);
        }
    }

    public static String l(Context context) {
        if (context == null || TextUtils.isEmpty("com.google.android.documentsui")) {
            return "com.android.documentsui";
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo("com.google.android.documentsui", Segment.SIZE);
            if (applicationInfo == null) {
                return "com.android.documentsui";
            }
            LogUtil.d("FbUtils", "doc package -> " + applicationInfo.packageName);
            return "com.google.android.documentsui";
        } catch (PackageManager.NameNotFoundException e3) {
            LogUtil.e("FbUtils", "getPackageManager failed", e3);
            return "com.android.documentsui";
        }
    }

    public static String m(String str) {
        return TextUtils.isEmpty(str) ? "" : str;
    }

    public static String n(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Throwable th) {
            Log.e("FbUtils", "exceptionInfo:" + th);
            return str2;
        }
    }

    public static Locale o() {
        LocaleList localeList = LocaleList.getDefault();
        if (localeList != null && !localeList.isEmpty()) {
            return localeList.get(0);
        }
        LogUtil.e("FbUtils", "getNewLocal  LocaleList is null or empty");
        return Locale.getDefault();
    }

    public static void p(int i9, String str) {
        int iLastIndexOf;
        int i10;
        String className = "";
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        if (stackTrace != null && stackTrace.length > 1 && (className = stackTrace[1].getClassName()) != null && (iLastIndexOf = className.lastIndexOf(46)) > -1 && (i10 = iLastIndexOf + 1) < className.length()) {
            className = className.substring(i10);
        }
        ff.b bVar = new ff.b(i9, System.currentTimeMillis(), className, str);
        ff.d dVar = ff.d.d;
        if (dVar.f8944a == null) {
            LogUtil.e("FbLogUpdater", "log saved path is null.");
            return;
        }
        if (dVar.f8945b == null) {
            synchronized (dVar) {
                try {
                    if (dVar.f8945b == null) {
                        Thread thread = new Thread(new db.d(dVar, 6));
                        dVar.f8945b = thread;
                        thread.setDaemon(true);
                        dVar.f8945b.start();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        try {
            dVar.c.put(bVar);
        } catch (InterruptedException e3) {
            LogUtil.e("FbLogUpdater", "exceptionInfo：" + e3);
        }
    }

    public static boolean q(String str, Intent intent) {
        try {
            return intent.getBooleanExtra(str, false);
        } catch (Exception e3) {
            LogUtil.e("FbUtils", " getBooleanFromIntent error " + e3.getMessage());
            return false;
        }
    }

    public static int r(Context context) {
        if (context == null) {
            return 0;
        }
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", "android"));
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics2);
        float f3 = displayMetrics2.density;
        float f10 = displayMetrics.density;
        if (f3 == f10) {
            return dimensionPixelSize;
        }
        return (int) ((dimensionPixelSize * (f3 / f10)) + 0.5f);
    }

    public static boolean s() {
        String strN = n("persist.sys.oem.region", "NOTHING");
        String strN2 = n(p000if.a.f9956a, "NOTHING");
        if (strN2.equals("NOTHING")) {
            strN2 = n("persist.sys.oplus.region", "NOTHING");
        }
        boolean zEquals = "NOTHING".equals(strN2);
        boolean zEquals2 = "NOTHING".equals(strN);
        if (!(zEquals ^ zEquals2)) {
            return false;
        }
        if (zEquals2) {
            if ("CN".equals(strN2)) {
                return false;
            }
        } else if ("CN".equals(strN)) {
            return false;
        }
        return true;
    }

    public static int t(Context context) {
        int identifier;
        if (f8714i == 0 && (identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android")) > 0) {
            f8714i = context.getResources().getDimensionPixelSize(identifier);
        }
        return f8714i;
    }

    public static boolean u() {
        int i9 = feedbacka.feedbackk;
        LogUtil.d("FbUtils", " isNightMode ,mode = " + i9);
        if (i9 == 0) {
            return true;
        }
        if (i9 == 1) {
            return false;
        }
        String str = kf.a.f10838a;
        return (Resources.getSystem().getConfiguration().uiMode & 48) == 32;
    }

    public static boolean v(FeedbackActivity feedbackActivity) {
        return Settings.Secure.getInt(feedbackActivity.getContentResolver(), "navigation_mode", 0) == 2;
    }

    public static final String w(long j2) {
        String strN;
        if (j2 <= -999500000) {
            strN = androidx.view.e.n(new StringBuilder(), (j2 - ((long) 500000000)) / ((long) 1000000000), " s ");
        } else if (j2 <= -999500) {
            strN = androidx.view.e.n(new StringBuilder(), (j2 - ((long) 500000)) / ((long) 1000000), " ms");
        } else if (j2 <= 0) {
            strN = androidx.view.e.n(new StringBuilder(), (j2 - ((long) Constants.STATUS_INTER_ERROR)) / ((long) 1000), " µs");
        } else if (j2 < 999500) {
            strN = androidx.view.e.n(new StringBuilder(), (j2 + ((long) Constants.STATUS_INTER_ERROR)) / ((long) 1000), " µs");
        } else {
            strN = j2 < 999500000 ? androidx.view.e.n(new StringBuilder(), (j2 + ((long) 500000)) / ((long) 1000000), " ms") : androidx.view.e.n(new StringBuilder(), (j2 + ((long) 500000000)) / ((long) 1000000000), " s ");
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{strN}, 1));
    }

    public static int x(Context context, int i9, int i10) {
        TypedValue typedValueU = U(i9, context);
        return typedValueU != null ? typedValueU.data : i10;
    }

    public static int y(View view, int i9) {
        return V(view.getContext(), i9, view.getClass().getCanonicalName());
    }

    public static ECParameterSpec z(String str, String str2, String str3, String str4, String str5) {
        BigInteger bigInteger = new BigInteger(str);
        return new ECParameterSpec(new EllipticCurve(new ECFieldFp(bigInteger), bigInteger.subtract(new BigInteger("3")), new BigInteger(str3, 16)), new ECPoint(new BigInteger(str4, 16), new BigInteger(str5, 16)), new BigInteger(str2), 1);
    }
}
