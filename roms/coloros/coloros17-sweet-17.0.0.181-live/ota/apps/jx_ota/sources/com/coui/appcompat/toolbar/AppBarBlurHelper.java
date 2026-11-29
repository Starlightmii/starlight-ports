package com.coui.appcompat.toolbar;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.StateListDrawable;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.COUIAppBarLayout;
import com.google.android.material.appbar.COUIDividerAppBarLayout;
import com.google.android.material.appbar.COUIFloatingScrollingViewBehavior;
import com.heytap.backup.sdk.common.utils.Constants;
import com.oplus.graphics.OplusRenderEffect;
import com.support.appcompat.R$attr;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.WeakHashMap;
import kotlin.Metadata;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u0006~\u007f\u0080\u0001\u0081\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0016H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0019\u0010\u0015J\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u001e\u0010\u0015J\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010$\u001a\u00020 H\u0002¢\u0006\u0004\b%\u0010#J\u0017\u0010&\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\t2\u0006\u0010(\u001a\u00020\f2\u0006\u0010)\u001a\u00020\fH\u0003¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\t2\u0006\u0010)\u001a\u00020\fH\u0003¢\u0006\u0004\b,\u0010\u001fJ#\u00100\u001a\u0004\u0018\u00010.2\u0006\u0010-\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b2\u0010\u0015J\u0017\u00103\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b3\u0010\u0015J\u0017\u00104\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b4\u0010\u0015J\u0017\u00105\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b5\u0010\u001fJ\u0017\u00106\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b6\u0010\u001fJ\u0017\u00107\u001a\u00020\t2\u0006\u0010)\u001a\u00020\fH\u0003¢\u0006\u0004\b7\u0010\u001fJ\u0017\u00108\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b8\u0010\u001fJ\u0017\u00109\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b9\u0010\u0015J!\u0010:\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b:\u0010+J\u0017\u0010;\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b;\u0010\u0015J\u0017\u0010<\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b<\u0010\u0015J\u0017\u0010=\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b=\u0010\u0015J\u0017\u0010>\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b>\u0010\u0015J\u0017\u0010A\u001a\u00020\u00072\u0006\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\bA\u0010BJ\u001b\u0010D\u001a\u0004\u0018\u00010\u00072\b\u0010C\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u0004\u0018\u00010\u0007*\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\bH\u0010IJ\u0015\u0010J\u001a\u0004\u0018\u00010\u0007*\u00020?H\u0002¢\u0006\u0004\bJ\u0010KJ2\u0010O\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\b\u0010L\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00070MH\u0082\b¢\u0006\u0004\bO\u0010PJ\u000f\u0010R\u001a\u00020QH\u0002¢\u0006\u0004\bR\u0010SJ\u0017\u0010T\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\bT\u0010\u0015J\u0017\u0010U\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\bU\u0010\u0015J\u0019\u0010W\u001a\u0004\u0018\u00010V2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\bW\u0010XJ\u0019\u0010Y\u001a\u0004\u0018\u00010V2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\bY\u0010XJ\u0019\u0010[\u001a\u0004\u0018\u00010Z2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b[\u0010\\J\u0017\u0010]\u001a\u00020.2\u0006\u0010(\u001a\u00020\fH\u0003¢\u0006\u0004\b]\u0010^J+\u0010a\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\f2\u0012\u0010`\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0_H\u0003¢\u0006\u0004\ba\u0010bJ\u0017\u0010c\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\fH\u0003¢\u0006\u0004\bc\u0010\u001fJ\u001f\u0010f\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010e\u001a\u00020dH\u0003¢\u0006\u0004\bf\u0010gR\u0014\u0010i\u001a\u00020h8\u0002X\u0082T¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010k\u001a\u00020 8\u0002X\u0082T¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u0010m\u001a\u00020 8\u0002X\u0082T¢\u0006\u0006\n\u0004\bm\u0010lR\u0014\u0010n\u001a\u00020 8\u0002X\u0082T¢\u0006\u0006\n\u0004\bn\u0010lR\u0014\u0010o\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\bo\u0010pR\u0014\u0010q\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\bq\u0010pR\u0014\u0010r\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\br\u0010pR\u0018\u0010s\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR \u0010v\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020d0u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\"\u0010x\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010.0u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010wR \u0010z\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020y0u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010wR \u0010{\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000e0u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010wR \u0010|\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00160u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010wR \u0010}\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010w¨\u0006\u0082\u0001"}, d2 = {"Lcom/coui/appcompat/toolbar/AppBarBlurHelper;", "", "<init>", "()V", "Lcom/coui/appcompat/toolbar/AppBarBlurParams;", "params", "()Lcom/coui/appcompat/toolbar/AppBarBlurParams;", "", "color", "Lkotlin/n;", "setGradientBlurBgColor", "(I)V", "Landroid/view/View;", "view", "Lcom/coui/appcompat/toolbar/AppBarBlurHelper$GradientBlurConfig;", Constants.MessagerConstants.CONFIG_KEY, "setGradientBlurConfig", "(Landroid/view/View;Lcom/coui/appcompat/toolbar/AppBarBlurHelper$GradientBlurConfig;)V", "Lcom/google/android/material/appbar/COUIAppBarLayout;", "appBarLayout", "refreshGradientBlurConfig", "(Lcom/google/android/material/appbar/COUIAppBarLayout;)V", "Lcom/coui/appcompat/toolbar/AppBarBlurHelper$NormalBlurConfig;", "setNormalBlurConfig", "(Landroid/view/View;Lcom/coui/appcompat/toolbar/AppBarBlurHelper$NormalBlurConfig;)V", "refreshNormalBlurConfig", "anchor", "mergedParams", "(Landroid/view/View;)Lcom/coui/appcompat/toolbar/AppBarBlurParams;", "assertMainThread", "setUpGradientBlurBackground", "(Landroid/view/View;)V", "", "fraction", "updateGradientBlurFraction", "(Landroid/view/View;F)V", "blurFactor", "applyGradientBackgroundFade", "blurViewForAppBar", "(Lcom/google/android/material/appbar/COUIAppBarLayout;)Landroid/view/View;", "colorSourceView", "blurTargetView", "applyBlurAndGradientBackground", "(Landroid/view/View;Landroid/view/View;)V", "captureBackgroundBeforeApplyingBlurLayer", "host", "Landroid/graphics/drawable/Drawable;", "d", "cloneDrawableForRestore", "(Landroid/view/View;Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;", "captureAppBarAppearanceBeforeTransparent", "restoreAppBarAppearance", "applyGradientBlurBackgroundAppBar", "applyGradientBlurBackgroundPlain", "clearGradientBlurEffectOnly", "clearGradientBlurEffectAndRestoreBackground", "clearGradientBlur", "clearGradientBlurForAppBar", "applyGradientBlurRenderEffect", "setUpNormalBlurBackground", "applyNormalBlurBackground", "clearNormalBlurForAppBar", "clearNormalRenderEffect", "Landroid/content/Context;", "context", "resolvePageFallbackBackgroundColor", "(Landroid/content/Context;)I", "drawable", "resolveSolidBackgroundColorFromDrawable", "(Landroid/graphics/drawable/Drawable;)Ljava/lang/Integer;", "resolveSolidBackgroundColorOrPageFallback", "(Landroid/view/View;)I", "takeIfOpaque", "(Ljava/lang/Integer;)Ljava/lang/Integer;", "windowBackgroundOpaqueColor", "(Landroid/content/Context;)Ljava/lang/Integer;", "explicitColor", "Lkotlin/Function0;", "fallback", "resolveBaseColor", "(Landroid/view/View;Ljava/lang/Integer;Lsf/a;)I", "", "shouldEnableBlur", "()Z", "syncAppBarDividerWithMaterialBlur", "clearBlurDividerSuppression", "Lcom/coui/appcompat/toolbar/AppBarBlurOverlayView;", "getOverlayView", "(Lcom/google/android/material/appbar/COUIAppBarLayout;)Lcom/coui/appcompat/toolbar/AppBarBlurOverlayView;", "findOverlayInParent", "Lcom/google/android/material/appbar/COUIFloatingScrollingViewBehavior;", "findFloatingBehavior", "(Lcom/google/android/material/appbar/COUIAppBarLayout;)Lcom/google/android/material/appbar/COUIFloatingScrollingViewBehavior;", "createGradientBackground", "(Landroid/view/View;)Landroid/graphics/drawable/Drawable;", "Lkotlin/Function1;", "onMaterialBlurChanged", "ensureMaterialBlurWatcher", "(Landroid/view/View;Lsf/b;)V", "removeMaterialBlurWatcherIfAny", "Lcom/coui/appcompat/toolbar/AppBarBlurHelper$MaterialBlurWatcher;", "watcher", "removeBlurWatcherIfCurrent", "(Landroid/view/View;Lcom/coui/appcompat/toolbar/AppBarBlurHelper$MaterialBlurWatcher;)V", "", "TAG", "Ljava/lang/String;", "GRADIENT_DARK_ALPHA", "F", "NORMAL_BLUR_DARK_ALPHA", "FULL_ALPHA_FLOAT", "ALPHA_MIN", "I", "ALPHA_MAX", "MAX_DRAWABLE_UNWRAP_DEPTH", "gradientBlurBgColor", "Ljava/lang/Integer;", "Ljava/util/WeakHashMap;", "blurWatchers", "Ljava/util/WeakHashMap;", "backgroundRestoreSnapshots", "Lcom/coui/appcompat/toolbar/AppBarBlurHelper$AppBarAppearanceRestoreState;", "appBarAppearanceRestoreStates", "gradientBlurConfigs", "normalBlurConfigs", "normalBlurOriginalColors", "AppBarAppearanceRestoreState", "GradientBlurConfig", "MaterialBlurWatcher", "NormalBlurConfig", "coui-support-toolbar_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AppBarBlurHelper {
    private static final int ALPHA_MAX = 255;
    private static final int ALPHA_MIN = 0;
    private static final float FULL_ALPHA_FLOAT = 255.0f;
    private static final float GRADIENT_DARK_ALPHA = 0.4f;
    private static final int MAX_DRAWABLE_UNWRAP_DEPTH = 8;
    private static final float NORMAL_BLUR_DARK_ALPHA = 0.6f;
    private static final String TAG = "AppBarBlurHelper";
    private static volatile Integer gradientBlurBgColor;
    public static final AppBarBlurHelper INSTANCE = new AppBarBlurHelper();
    private static final WeakHashMap<View, MaterialBlurWatcher> blurWatchers = new WeakHashMap<>();
    private static final WeakHashMap<View, Drawable> backgroundRestoreSnapshots = new WeakHashMap<>();
    private static final WeakHashMap<COUIAppBarLayout, AppBarAppearanceRestoreState> appBarAppearanceRestoreStates = new WeakHashMap<>();
    private static final WeakHashMap<View, GradientBlurConfig> gradientBlurConfigs = new WeakHashMap<>();
    private static final WeakHashMap<View, NormalBlurConfig> normalBlurConfigs = new WeakHashMap<>();
    private static final WeakHashMap<View, Integer> normalBlurOriginalColors = new WeakHashMap<>();

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/coui/appcompat/toolbar/AppBarBlurHelper$AppBarAppearanceRestoreState;", "", "background", "Landroid/graphics/drawable/Drawable;", "targetElevation", "", "(Landroid/graphics/drawable/Drawable;F)V", "getBackground", "()Landroid/graphics/drawable/Drawable;", "getTargetElevation", "()F", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "coui-support-toolbar_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class AppBarAppearanceRestoreState {
        private final Drawable background;
        private final float targetElevation;

        public AppBarAppearanceRestoreState(Drawable drawable, float f3) {
            this.background = drawable;
            this.targetElevation = f3;
        }

        public static /* synthetic */ AppBarAppearanceRestoreState copy$default(AppBarAppearanceRestoreState appBarAppearanceRestoreState, Drawable drawable, float f3, int i9, Object obj) {
            if ((i9 & 1) != 0) {
                drawable = appBarAppearanceRestoreState.background;
            }
            if ((i9 & 2) != 0) {
                f3 = appBarAppearanceRestoreState.targetElevation;
            }
            return appBarAppearanceRestoreState.copy(drawable, f3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Drawable getBackground() {
            return this.background;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getTargetElevation() {
            return this.targetElevation;
        }

        public final AppBarAppearanceRestoreState copy(Drawable background, float targetElevation) {
            return new AppBarAppearanceRestoreState(background, targetElevation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppBarAppearanceRestoreState)) {
                return false;
            }
            AppBarAppearanceRestoreState appBarAppearanceRestoreState = (AppBarAppearanceRestoreState) other;
            return kotlin.jvm.internal.j.b(this.background, appBarAppearanceRestoreState.background) && Float.compare(this.targetElevation, appBarAppearanceRestoreState.targetElevation) == 0;
        }

        public final Drawable getBackground() {
            return this.background;
        }

        public final float getTargetElevation() {
            return this.targetElevation;
        }

        public int hashCode() {
            Drawable drawable = this.background;
            return Float.hashCode(this.targetElevation) + ((drawable == null ? 0 : drawable.hashCode()) * 31);
        }

        public String toString() {
            return "AppBarAppearanceRestoreState(background=" + this.background + ", targetElevation=" + this.targetElevation + ')';
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bw\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0080\u0001\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u0007HÖ\u0001J\t\u0010.\u001a\u00020/HÖ\u0001R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u001d\u0010\u0017¨\u00060"}, d2 = {"Lcom/coui/appcompat/toolbar/AppBarBlurHelper$GradientBlurConfig;", "", "startBlurRadius", "", "endBlurRadius", "gradientBlurSpeed", "blendMode", "", "blendC", "mixC", "lightPositions", "", "lightAlphas", "darkPositions", "darkAlphas", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;III[F[F[F[F)V", "getBlendC", "()I", "getBlendMode", "getDarkAlphas", "()[F", "getDarkPositions", "getEndBlurRadius", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getGradientBlurSpeed", "getLightAlphas", "getLightPositions", "getMixC", "getStartBlurRadius", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;III[F[F[F[F)Lcom/coui/appcompat/toolbar/AppBarBlurHelper$GradientBlurConfig;", "equals", "", "other", "hashCode", "toString", "", "coui-support-toolbar_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class GradientBlurConfig {
        private final int blendC;
        private final int blendMode;
        private final float[] darkAlphas;
        private final float[] darkPositions;
        private final Float endBlurRadius;
        private final Float gradientBlurSpeed;
        private final float[] lightAlphas;
        private final float[] lightPositions;
        private final int mixC;
        private final Float startBlurRadius;

        public GradientBlurConfig() {
            this(null, null, null, 0, 0, 0, null, null, null, null, 1023, null);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Float getStartBlurRadius() {
            return this.startBlurRadius;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final float[] getDarkAlphas() {
            return this.darkAlphas;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Float getEndBlurRadius() {
            return this.endBlurRadius;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Float getGradientBlurSpeed() {
            return this.gradientBlurSpeed;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getBlendMode() {
            return this.blendMode;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getBlendC() {
            return this.blendC;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getMixC() {
            return this.mixC;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final float[] getLightPositions() {
            return this.lightPositions;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final float[] getLightAlphas() {
            return this.lightAlphas;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final float[] getDarkPositions() {
            return this.darkPositions;
        }

        public final GradientBlurConfig copy(Float startBlurRadius, Float endBlurRadius, Float gradientBlurSpeed, int blendMode, int blendC, int mixC, float[] lightPositions, float[] lightAlphas, float[] darkPositions, float[] darkAlphas) {
            return new GradientBlurConfig(startBlurRadius, endBlurRadius, gradientBlurSpeed, blendMode, blendC, mixC, lightPositions, lightAlphas, darkPositions, darkAlphas);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GradientBlurConfig)) {
                return false;
            }
            GradientBlurConfig gradientBlurConfig = (GradientBlurConfig) other;
            return kotlin.jvm.internal.j.b(this.startBlurRadius, gradientBlurConfig.startBlurRadius) && kotlin.jvm.internal.j.b(this.endBlurRadius, gradientBlurConfig.endBlurRadius) && kotlin.jvm.internal.j.b(this.gradientBlurSpeed, gradientBlurConfig.gradientBlurSpeed) && this.blendMode == gradientBlurConfig.blendMode && this.blendC == gradientBlurConfig.blendC && this.mixC == gradientBlurConfig.mixC && kotlin.jvm.internal.j.b(this.lightPositions, gradientBlurConfig.lightPositions) && kotlin.jvm.internal.j.b(this.lightAlphas, gradientBlurConfig.lightAlphas) && kotlin.jvm.internal.j.b(this.darkPositions, gradientBlurConfig.darkPositions) && kotlin.jvm.internal.j.b(this.darkAlphas, gradientBlurConfig.darkAlphas);
        }

        public final int getBlendC() {
            return this.blendC;
        }

        public final int getBlendMode() {
            return this.blendMode;
        }

        public final float[] getDarkAlphas() {
            return this.darkAlphas;
        }

        public final float[] getDarkPositions() {
            return this.darkPositions;
        }

        public final Float getEndBlurRadius() {
            return this.endBlurRadius;
        }

        public final Float getGradientBlurSpeed() {
            return this.gradientBlurSpeed;
        }

        public final float[] getLightAlphas() {
            return this.lightAlphas;
        }

        public final float[] getLightPositions() {
            return this.lightPositions;
        }

        public final int getMixC() {
            return this.mixC;
        }

        public final Float getStartBlurRadius() {
            return this.startBlurRadius;
        }

        public int hashCode() {
            Float f3 = this.startBlurRadius;
            int iHashCode = (f3 == null ? 0 : f3.hashCode()) * 31;
            Float f10 = this.endBlurRadius;
            int iHashCode2 = (iHashCode + (f10 == null ? 0 : f10.hashCode())) * 31;
            Float f11 = this.gradientBlurSpeed;
            int iA = dc.a.a(this.mixC, dc.a.a(this.blendC, dc.a.a(this.blendMode, (iHashCode2 + (f11 == null ? 0 : f11.hashCode())) * 31, 31), 31), 31);
            float[] fArr = this.lightPositions;
            int iHashCode3 = (iA + (fArr == null ? 0 : Arrays.hashCode(fArr))) * 31;
            float[] fArr2 = this.lightAlphas;
            int iHashCode4 = (iHashCode3 + (fArr2 == null ? 0 : Arrays.hashCode(fArr2))) * 31;
            float[] fArr3 = this.darkPositions;
            int iHashCode5 = (iHashCode4 + (fArr3 == null ? 0 : Arrays.hashCode(fArr3))) * 31;
            float[] fArr4 = this.darkAlphas;
            return iHashCode5 + (fArr4 != null ? Arrays.hashCode(fArr4) : 0);
        }

        public String toString() {
            return "GradientBlurConfig(startBlurRadius=" + this.startBlurRadius + ", endBlurRadius=" + this.endBlurRadius + ", gradientBlurSpeed=" + this.gradientBlurSpeed + ", blendMode=" + this.blendMode + ", blendC=" + this.blendC + ", mixC=" + this.mixC + ", lightPositions=" + Arrays.toString(this.lightPositions) + ", lightAlphas=" + Arrays.toString(this.lightAlphas) + ", darkPositions=" + Arrays.toString(this.darkPositions) + ", darkAlphas=" + Arrays.toString(this.darkAlphas) + ')';
        }

        public GradientBlurConfig(Float f3, Float f10, Float f11, int i9, int i10, int i11, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4) {
            this.startBlurRadius = f3;
            this.endBlurRadius = f10;
            this.gradientBlurSpeed = f11;
            this.blendMode = i9;
            this.blendC = i10;
            this.mixC = i11;
            this.lightPositions = fArr;
            this.lightAlphas = fArr2;
            this.darkPositions = fArr3;
            this.darkAlphas = fArr4;
            if (!(fArr == null && fArr2 == null) && (fArr == null || fArr2 == null || fArr.length != fArr2.length)) {
                throw new IllegalArgumentException("lightPositions and lightAlphas must be both null or both non-null with the same length");
            }
            if (fArr3 == null && fArr4 == null) {
                return;
            }
            if (fArr3 == null || fArr4 == null || fArr3.length != fArr4.length) {
                throw new IllegalArgumentException("darkPositions and darkAlphas must be both null or both non-null with the same length");
            }
        }

        public /* synthetic */ GradientBlurConfig(Float f3, Float f10, Float f11, int i9, int i10, int i11, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, int i12, kotlin.jvm.internal.f fVar) {
            this((i12 & 1) != 0 ? null : f3, (i12 & 2) != 0 ? null : f10, (i12 & 4) != 0 ? null : f11, (i12 & 8) != 0 ? 0 : i9, (i12 & 16) != 0 ? 0 : i10, (i12 & 32) != 0 ? 0 : i11, (i12 & 64) != 0 ? null : fArr, (i12 & 128) != 0 ? null : fArr2, (i12 & 256) != 0 ? null : fArr3, (i12 & 512) != 0 ? null : fArr4);
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/coui/appcompat/toolbar/AppBarBlurHelper$MaterialBlurWatcher;", "Lcom/coui/appcompat/k;", "Landroid/view/View;", "anchor", "Lkotlin/Function1;", "Lkotlin/n;", "onMaterialBlurChanged", "<init>", "(Landroid/view/View;Lsf/b;)V", "install", "()V", "dispose", "", "flag", "", "newState", "onMaterialStateChange", "(IZ)V", "", "onDump", "()Ljava/lang/CharSequence;", "Lsf/b;", "Ljava/lang/ref/WeakReference;", "anchorRef", "Ljava/lang/ref/WeakReference;", "lastProcessedBlurState", "Z", "Landroid/view/View$OnAttachStateChangeListener;", "attachListener", "Landroid/view/View$OnAttachStateChangeListener;", "getAttachListener", "()Landroid/view/View$OnAttachStateChangeListener;", "coui-support-toolbar_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class MaterialBlurWatcher implements com.coui.appcompat.k {
        private final WeakReference<View> anchorRef;
        private final View.OnAttachStateChangeListener attachListener;
        private boolean lastProcessedBlurState;
        private final sf.b onMaterialBlurChanged;

        public MaterialBlurWatcher(View anchor, sf.b onMaterialBlurChanged) {
            kotlin.jvm.internal.j.g(anchor, "anchor");
            kotlin.jvm.internal.j.g(onMaterialBlurChanged, "onMaterialBlurChanged");
            this.onMaterialBlurChanged = onMaterialBlurChanged;
            this.anchorRef = new WeakReference<>(anchor);
            boolean z10 = com.coui.appcompat.g.f3601a;
            this.lastProcessedBlurState = com.coui.appcompat.g.f3615q;
            this.attachListener = new View.OnAttachStateChangeListener() { // from class: com.coui.appcompat.toolbar.AppBarBlurHelper$MaterialBlurWatcher$attachListener$1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View v5) {
                    kotlin.jvm.internal.j.g(v5, "v");
                    AppBarBlurHelper.MaterialBlurWatcher materialBlurWatcher = this.this$0;
                    boolean z11 = com.coui.appcompat.g.f3601a;
                    materialBlurWatcher.lastProcessedBlurState = com.coui.appcompat.g.f3615q;
                    this.this$0.onMaterialBlurChanged.invoke(v5);
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View v5) {
                    kotlin.jvm.internal.j.g(v5, "v");
                    v5.removeOnAttachStateChangeListener(this);
                    boolean z11 = com.coui.appcompat.g.f3601a;
                    com.coui.appcompat.g.h(this.this$0);
                    AppBarBlurHelper.INSTANCE.removeBlurWatcherIfCurrent(v5, this.this$0);
                }
            };
        }

        public final void dispose() {
            View view = this.anchorRef.get();
            if (view != null) {
                view.removeOnAttachStateChangeListener(this.attachListener);
            }
            com.coui.appcompat.g.h(this);
            if (view != null) {
                AppBarBlurHelper.INSTANCE.removeBlurWatcherIfCurrent(view, this);
            }
        }

        public final View.OnAttachStateChangeListener getAttachListener() {
            return this.attachListener;
        }

        public final void install() {
            View view = this.anchorRef.get();
            if (view == null) {
                return;
            }
            this.lastProcessedBlurState = com.coui.appcompat.g.f3615q;
            com.coui.appcompat.g.a(this);
            view.addOnAttachStateChangeListener(this.attachListener);
        }

        @Override // com.coui.appcompat.k
        public CharSequence onDump() {
            return "AppBarBlurHelper.MaterialBlurWatcher(anchor=" + this.anchorRef.get() + ')';
        }

        @Override // com.coui.appcompat.k
        public void onMaterialStateChange(int flag, boolean newState) {
            if (flag == 2 && newState != this.lastProcessedBlurState) {
                this.lastProcessedBlurState = newState;
                View view = this.anchorRef.get();
                if (view != null && view.isAttachedToWindow()) {
                    this.onMaterialBlurChanged.invoke(view);
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\fJ2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000e\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/coui/appcompat/toolbar/AppBarBlurHelper$NormalBlurConfig;", "", "blurRadiusPx", "", "backgroundAlphaFraction", "bgColor", "", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Integer;)V", "getBackgroundAlphaFraction", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getBgColor", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBlurRadiusPx", "component1", "component2", "component3", "copy", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Integer;)Lcom/coui/appcompat/toolbar/AppBarBlurHelper$NormalBlurConfig;", "equals", "", "other", "hashCode", "toString", "", "coui-support-toolbar_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class NormalBlurConfig {
        private final Float backgroundAlphaFraction;
        private final Integer bgColor;
        private final Float blurRadiusPx;

        public NormalBlurConfig() {
            this(null, null, null, 7, null);
        }

        public static /* synthetic */ NormalBlurConfig copy$default(NormalBlurConfig normalBlurConfig, Float f3, Float f10, Integer num, int i9, Object obj) {
            if ((i9 & 1) != 0) {
                f3 = normalBlurConfig.blurRadiusPx;
            }
            if ((i9 & 2) != 0) {
                f10 = normalBlurConfig.backgroundAlphaFraction;
            }
            if ((i9 & 4) != 0) {
                num = normalBlurConfig.bgColor;
            }
            return normalBlurConfig.copy(f3, f10, num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Float getBlurRadiusPx() {
            return this.blurRadiusPx;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Float getBackgroundAlphaFraction() {
            return this.backgroundAlphaFraction;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getBgColor() {
            return this.bgColor;
        }

        public final NormalBlurConfig copy(Float blurRadiusPx, Float backgroundAlphaFraction, Integer bgColor) {
            return new NormalBlurConfig(blurRadiusPx, backgroundAlphaFraction, bgColor);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NormalBlurConfig)) {
                return false;
            }
            NormalBlurConfig normalBlurConfig = (NormalBlurConfig) other;
            return kotlin.jvm.internal.j.b(this.blurRadiusPx, normalBlurConfig.blurRadiusPx) && kotlin.jvm.internal.j.b(this.backgroundAlphaFraction, normalBlurConfig.backgroundAlphaFraction) && kotlin.jvm.internal.j.b(this.bgColor, normalBlurConfig.bgColor);
        }

        public final Float getBackgroundAlphaFraction() {
            return this.backgroundAlphaFraction;
        }

        public final Integer getBgColor() {
            return this.bgColor;
        }

        public final Float getBlurRadiusPx() {
            return this.blurRadiusPx;
        }

        public int hashCode() {
            Float f3 = this.blurRadiusPx;
            int iHashCode = (f3 == null ? 0 : f3.hashCode()) * 31;
            Float f10 = this.backgroundAlphaFraction;
            int iHashCode2 = (iHashCode + (f10 == null ? 0 : f10.hashCode())) * 31;
            Integer num = this.bgColor;
            return iHashCode2 + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            return "NormalBlurConfig(blurRadiusPx=" + this.blurRadiusPx + ", backgroundAlphaFraction=" + this.backgroundAlphaFraction + ", bgColor=" + this.bgColor + ')';
        }

        public NormalBlurConfig(Float f3, Float f10, Integer num) {
            this.blurRadiusPx = f3;
            this.backgroundAlphaFraction = f10;
            this.bgColor = num;
        }

        public /* synthetic */ NormalBlurConfig(Float f3, Float f10, Integer num, int i9, kotlin.jvm.internal.f fVar) {
            this((i9 & 1) != 0 ? null : f3, (i9 & 2) != 0 ? null : f10, (i9 & 4) != 0 ? null : num);
        }
    }

    private AppBarBlurHelper() {
    }

    private final void applyBlurAndGradientBackground(View colorSourceView, View blurTargetView) {
        captureBackgroundBeforeApplyingBlurLayer(blurTargetView);
        blurTargetView.setBackground(createGradientBackground(colorSourceView));
        applyGradientBlurRenderEffect(blurTargetView, colorSourceView);
    }

    private final void applyGradientBackgroundFade(View view, float blurFactor) {
        Drawable background = view.getBackground();
        if (background == null) {
            return;
        }
        int i9 = hg.c.i((int) (blurFactor * 255.0f), ALPHA_MAX);
        Drawable drawableMutate = background.mutate();
        kotlin.jvm.internal.j.f(drawableMutate, "mutate(...)");
        drawableMutate.setAlpha(i9);
        if (drawableMutate != background) {
            view.setBackground(drawableMutate);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyGradientBlurBackgroundAppBar(COUIAppBarLayout appBarLayout) {
        View viewBlurViewForAppBar = blurViewForAppBar(appBarLayout);
        if (shouldEnableBlur()) {
            captureAppBarAppearanceBeforeTransparent(appBarLayout);
            COUIFloatingScrollingViewBehavior cOUIFloatingScrollingViewBehaviorFindFloatingBehavior = findFloatingBehavior(appBarLayout);
            if (cOUIFloatingScrollingViewBehaviorFindFloatingBehavior != null) {
                cOUIFloatingScrollingViewBehaviorFindFloatingBehavior.setTransparentBg(true, appBarLayout);
            }
            applyBlurAndGradientBackground(appBarLayout, viewBlurViewForAppBar);
            syncAppBarDividerWithMaterialBlur(appBarLayout);
            return;
        }
        COUIFloatingScrollingViewBehavior cOUIFloatingScrollingViewBehaviorFindFloatingBehavior2 = findFloatingBehavior(appBarLayout);
        if (cOUIFloatingScrollingViewBehaviorFindFloatingBehavior2 != null) {
            cOUIFloatingScrollingViewBehaviorFindFloatingBehavior2.setTransparentBg(false);
        }
        clearGradientBlurEffectAndRestoreBackground(viewBlurViewForAppBar);
        restoreAppBarAppearance(appBarLayout);
        syncAppBarDividerWithMaterialBlur(appBarLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyGradientBlurBackgroundPlain(View view) {
        if (shouldEnableBlur()) {
            applyBlurAndGradientBackground(view, view);
            return;
        }
        if (e2.a.f8630b || Log.isLoggable(TAG, 3)) {
            Log.d(TAG, "Blur effect skipped: lowAnim or blur settings off");
        }
        clearGradientBlurEffectAndRestoreBackground(view);
    }

    private final void applyGradientBlurRenderEffect(View view, View anchor) {
        if (shouldEnableBlur() && com.coui.appcompat.e.a()) {
            AppBarBlurParams appBarBlurParamsMergedParams = mergedParams(anchor);
            GradientBlurConfig gradientBlurConfig = gradientBlurConfigs.get(anchor);
            com.coui.appcompat.e.d(OplusRenderEffect.createGradientBlurEffect(appBarBlurParamsMergedParams.getStartBlurRadius(), appBarBlurParamsMergedParams.getEndBlurRadius(), true, appBarBlurParamsMergedParams.getGradientBlurSpeed(), gradientBlurConfig != null ? gradientBlurConfig.getBlendMode() : 0, gradientBlurConfig != null ? gradientBlurConfig.getBlendC() : 0, gradientBlurConfig != null ? gradientBlurConfig.getMixC() : 0), view);
            if (e2.a.f8630b || Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Gradient blur applied to ".concat(view.getClass().getSimpleName()));
            }
        }
    }

    public static /* synthetic */ void applyGradientBlurRenderEffect$default(AppBarBlurHelper appBarBlurHelper, View view, View view2, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            view2 = view;
        }
        appBarBlurHelper.applyGradientBlurRenderEffect(view, view2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x004f  */
    /* JADX WARN: Code duplicated, block: B:20:0x0057  */
    public final void applyNormalBlurBackground(COUIAppBarLayout appBarLayout) {
        WeakHashMap<View, Integer> weakHashMap;
        Integer numValueOf;
        int iIntValue;
        Float blurRadiusPx;
        Float backgroundAlphaFraction;
        AppBarBlurParams appBarBlurParamsParams = params();
        NormalBlurConfig normalBlurConfig = normalBlurConfigs.get(appBarLayout);
        float normalBackgroundAlphaFraction = a8.e.F(appBarLayout.getContext()) ? NORMAL_BLUR_DARK_ALPHA : appBarBlurParamsParams.getNormalBackgroundAlphaFraction();
        if (normalBlurConfig != null && (backgroundAlphaFraction = normalBlurConfig.getBackgroundAlphaFraction()) != null) {
            normalBackgroundAlphaFraction = backgroundAlphaFraction.floatValue();
        }
        int i9 = hg.c.i((int) (ALPHA_MAX * hg.c.h(normalBackgroundAlphaFraction, 0.0f, 1.0f)), ALPHA_MAX);
        Integer bgColor = normalBlurConfig != null ? normalBlurConfig.getBgColor() : null;
        if (bgColor != null) {
            iIntValue = bgColor.intValue();
            if (Color.alpha(iIntValue) == 0) {
                weakHashMap = normalBlurOriginalColors;
                numValueOf = weakHashMap.get(appBarLayout);
                if (numValueOf == null) {
                    numValueOf = Integer.valueOf(INSTANCE.resolveSolidBackgroundColorOrPageFallback(appBarLayout));
                    weakHashMap.put(appBarLayout, numValueOf);
                }
                iIntValue = numValueOf.intValue();
            }
        } else {
            weakHashMap = normalBlurOriginalColors;
            numValueOf = weakHashMap.get(appBarLayout);
            if (numValueOf == null) {
                numValueOf = Integer.valueOf(INSTANCE.resolveSolidBackgroundColorOrPageFallback(appBarLayout));
                weakHashMap.put(appBarLayout, numValueOf);
            }
            iIntValue = numValueOf.intValue();
        }
        boolean z10 = e2.a.f8630b;
        if (z10 || Log.isLoggable(TAG, 3)) {
            Log.d(TAG, "applyNormalBlurBackground: baseColor=#" + Integer.toHexString(iIntValue) + " alpha=" + i9);
        }
        if (shouldEnableBlur()) {
            appBarLayout.setBackgroundColor(u.a.f(iIntValue, i9));
            float fG = hg.c.g((normalBlurConfig == null || (blurRadiusPx = normalBlurConfig.getBlurRadiusPx()) == null) ? appBarBlurParamsParams.getNormalBlurRadiusPx() : blurRadiusPx.floatValue(), 0.0f);
            RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(fG, fG, Shader.TileMode.CLAMP);
            kotlin.jvm.internal.j.f(renderEffectCreateBlurEffect, "createBlurEffect(...)");
            com.coui.appcompat.e.d(renderEffectCreateBlurEffect, appBarLayout);
            if (z10 || Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Normal background blur RenderEffect applied (radius=" + fG + ')');
            }
        } else {
            appBarLayout.setBackgroundColor(iIntValue);
            clearNormalRenderEffect(appBarLayout);
            if (z10 || Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Normal blur: material blur disabled; solid color on AppBar only");
            }
        }
        syncAppBarDividerWithMaterialBlur(appBarLayout);
    }

    private final void assertMainThread() {
        if (e2.a.f8630b && !kotlin.jvm.internal.j.b(Looper.myLooper(), Looper.getMainLooper())) {
            throw new IllegalStateException("AppBarBlurHelper must be called on the main thread");
        }
    }

    private final View blurViewForAppBar(COUIAppBarLayout appBarLayout) {
        AppBarBlurOverlayView appBarBlurOverlayViewFindOverlayInParent = findOverlayInParent(appBarLayout);
        return appBarBlurOverlayViewFindOverlayInParent != null ? appBarBlurOverlayViewFindOverlayInParent : appBarLayout;
    }

    private final void captureAppBarAppearanceBeforeTransparent(COUIAppBarLayout appBarLayout) {
        assertMainThread();
        WeakHashMap<COUIAppBarLayout, AppBarAppearanceRestoreState> weakHashMap = appBarAppearanceRestoreStates;
        if (weakHashMap.containsKey(appBarLayout)) {
            return;
        }
        weakHashMap.put(appBarLayout, new AppBarAppearanceRestoreState(cloneDrawableForRestore(appBarLayout, appBarLayout.getBackground()), appBarLayout.getTargetElevation()));
    }

    private final void captureBackgroundBeforeApplyingBlurLayer(View blurTargetView) {
        assertMainThread();
        Drawable background = blurTargetView.getBackground();
        if (background instanceof GradientBackgroundDrawable) {
            return;
        }
        WeakHashMap<View, Drawable> weakHashMap = backgroundRestoreSnapshots;
        if (weakHashMap.containsKey(blurTargetView)) {
            return;
        }
        weakHashMap.put(blurTargetView, cloneDrawableForRestore(blurTargetView, background));
    }

    private final void clearBlurDividerSuppression(COUIAppBarLayout appBarLayout) {
        assertMainThread();
        COUIDividerAppBarLayout cOUIDividerAppBarLayout = appBarLayout instanceof COUIDividerAppBarLayout ? (COUIDividerAppBarLayout) appBarLayout : null;
        if (cOUIDividerAppBarLayout != null) {
            cOUIDividerAppBarLayout.setBlurDividerSuppressed(false);
        }
    }

    public static final void clearGradientBlur(View view) {
        kotlin.jvm.internal.j.g(view, "view");
        AppBarBlurHelper appBarBlurHelper = INSTANCE;
        appBarBlurHelper.removeMaterialBlurWatcherIfAny(view);
        appBarBlurHelper.clearGradientBlurEffectAndRestoreBackground(view);
    }

    private final void clearGradientBlurEffectAndRestoreBackground(View blurTargetView) {
        assertMainThread();
        clearGradientBlurEffectOnly(blurTargetView);
        Drawable drawableRemove = backgroundRestoreSnapshots.remove(blurTargetView);
        if (drawableRemove == null) {
            return;
        }
        blurTargetView.setBackground(drawableRemove);
    }

    private final void clearGradientBlurEffectOnly(View view) {
        com.coui.appcompat.e.d(null, view);
        if (e2.a.f8630b || Log.isLoggable(TAG, 3)) {
            Log.d(TAG, "Gradient blur cleared on ".concat(view.getClass().getSimpleName()));
        }
    }

    public static final void clearGradientBlurForAppBar(COUIAppBarLayout appBarLayout) {
        kotlin.jvm.internal.j.g(appBarLayout, "appBarLayout");
        AppBarBlurHelper appBarBlurHelper = INSTANCE;
        appBarBlurHelper.removeMaterialBlurWatcherIfAny(appBarLayout);
        COUIFloatingScrollingViewBehavior cOUIFloatingScrollingViewBehaviorFindFloatingBehavior = appBarBlurHelper.findFloatingBehavior(appBarLayout);
        if (cOUIFloatingScrollingViewBehaviorFindFloatingBehavior != null) {
            cOUIFloatingScrollingViewBehaviorFindFloatingBehavior.setTransparentBg(false);
        }
        appBarBlurHelper.clearGradientBlurEffectAndRestoreBackground(appBarBlurHelper.blurViewForAppBar(appBarLayout));
        appBarBlurHelper.restoreAppBarAppearance(appBarLayout);
        appBarBlurHelper.clearBlurDividerSuppression(appBarLayout);
    }

    public static final void clearNormalBlurForAppBar(COUIAppBarLayout appBarLayout) {
        kotlin.jvm.internal.j.g(appBarLayout, "appBarLayout");
        AppBarBlurHelper appBarBlurHelper = INSTANCE;
        appBarBlurHelper.removeMaterialBlurWatcherIfAny(appBarLayout);
        normalBlurOriginalColors.remove(appBarLayout);
        COUIFloatingScrollingViewBehavior cOUIFloatingScrollingViewBehaviorFindFloatingBehavior = appBarBlurHelper.findFloatingBehavior(appBarLayout);
        if (cOUIFloatingScrollingViewBehaviorFindFloatingBehavior != null) {
            cOUIFloatingScrollingViewBehaviorFindFloatingBehavior.setTransparentBg(false);
        }
        appBarBlurHelper.clearNormalRenderEffect(appBarLayout);
        appBarBlurHelper.clearBlurDividerSuppression(appBarLayout);
        if (e2.a.f8630b || Log.isLoggable(TAG, 3)) {
            Log.d(TAG, "Normal background blur cleared on AppBarLayout");
        }
    }

    private final void clearNormalRenderEffect(COUIAppBarLayout appBarLayout) {
        com.coui.appcompat.e.d(null, appBarLayout);
    }

    private final Drawable cloneDrawableForRestore(View host, Drawable d) {
        if (d == null) {
            return null;
        }
        Drawable.ConstantState constantState = d.getConstantState();
        return constantState == null ? d.mutate() : constantState.newDrawable(host.getContext().getResources()).mutate();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    private final Drawable createGradientBackground(View colorSourceView) {
        int iResolveSolidBackgroundColorOrPageFallback;
        float[] lightPositions;
        float[] lightAlphas;
        float[] darkPositions;
        Integer num = gradientBlurBgColor;
        if (num != null) {
            iResolveSolidBackgroundColorOrPageFallback = num.intValue();
            if (Color.alpha(iResolveSolidBackgroundColorOrPageFallback) == 0) {
                iResolveSolidBackgroundColorOrPageFallback = INSTANCE.resolveSolidBackgroundColorOrPageFallback(colorSourceView);
            }
        } else {
            iResolveSolidBackgroundColorOrPageFallback = INSTANCE.resolveSolidBackgroundColorOrPageFallback(colorSourceView);
        }
        Context context = colorSourceView.getContext();
        AppBarBlurParams appBarBlurParamsParams = params();
        GradientBlurConfig gradientBlurConfig = gradientBlurConfigs.get(colorSourceView);
        if (a8.e.F(context)) {
            if (gradientBlurConfig == null || (darkPositions = gradientBlurConfig.getDarkPositions()) == null) {
                darkPositions = new float[]{appBarBlurParamsParams.getGradientPos0(), appBarBlurParamsParams.getGradientPos2()};
            }
            if (gradientBlurConfig == null || (lightAlphas = gradientBlurConfig.getDarkAlphas()) == null) {
                lightAlphas = new float[]{appBarBlurParamsParams.getGradientAlpha0(), GRADIENT_DARK_ALPHA};
            }
        } else {
            if (gradientBlurConfig == null || (lightPositions = gradientBlurConfig.getLightPositions()) == null) {
                lightPositions = new float[]{appBarBlurParamsParams.getGradientPos0(), appBarBlurParamsParams.getGradientPos1(), appBarBlurParamsParams.getGradientPos2()};
            }
            if (gradientBlurConfig == null || (lightAlphas = gradientBlurConfig.getLightAlphas()) == null) {
                lightAlphas = new float[]{appBarBlurParamsParams.getGradientAlpha0(), appBarBlurParamsParams.getGradientAlpha1(), appBarBlurParamsParams.getGradientAlpha2()};
            }
            darkPositions = lightPositions;
        }
        return new GradientBackgroundDrawable(iResolveSolidBackgroundColorOrPageFallback, darkPositions, lightAlphas);
    }

    private final void ensureMaterialBlurWatcher(View anchor, sf.b onMaterialBlurChanged) {
        assertMainThread();
        WeakHashMap<View, MaterialBlurWatcher> weakHashMap = blurWatchers;
        if (weakHashMap.containsKey(anchor)) {
            return;
        }
        MaterialBlurWatcher materialBlurWatcher = new MaterialBlurWatcher(anchor, onMaterialBlurChanged);
        weakHashMap.put(anchor, materialBlurWatcher);
        materialBlurWatcher.install();
    }

    private final COUIFloatingScrollingViewBehavior findFloatingBehavior(COUIAppBarLayout appBarLayout) {
        ViewParent parent = appBarLayout.getParent();
        CoordinatorLayout coordinatorLayout = parent instanceof CoordinatorLayout ? (CoordinatorLayout) parent : null;
        if (coordinatorLayout == null) {
            return null;
        }
        int childCount = coordinatorLayout.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = coordinatorLayout.getChildAt(i9);
            if (childAt != appBarLayout) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                p.e eVar = layoutParams instanceof p.e ? (p.e) layoutParams : null;
                if (eVar == null) {
                    continue;
                } else {
                    p.b bVar = eVar.f12474a;
                    if (bVar instanceof COUIFloatingScrollingViewBehavior) {
                        return (COUIFloatingScrollingViewBehavior) bVar;
                    }
                }
            }
        }
        return null;
    }

    private final AppBarBlurOverlayView findOverlayInParent(COUIAppBarLayout appBarLayout) {
        ViewParent parent = appBarLayout.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = viewGroup.getChildAt(i9);
            if (childAt instanceof AppBarBlurOverlayView) {
                return (AppBarBlurOverlayView) childAt;
            }
        }
        return null;
    }

    public static final AppBarBlurOverlayView getOverlayView(COUIAppBarLayout appBarLayout) {
        kotlin.jvm.internal.j.g(appBarLayout, "appBarLayout");
        return INSTANCE.findOverlayInParent(appBarLayout);
    }

    private final AppBarBlurParams mergedParams(View anchor) {
        AppBarBlurParams appBarBlurParamsParams = params();
        GradientBlurConfig gradientBlurConfig = gradientBlurConfigs.get(anchor);
        if (gradientBlurConfig == null) {
            return appBarBlurParamsParams;
        }
        Float startBlurRadius = gradientBlurConfig.getStartBlurRadius();
        float fFloatValue = startBlurRadius != null ? startBlurRadius.floatValue() : appBarBlurParamsParams.getStartBlurRadius();
        Float endBlurRadius = gradientBlurConfig.getEndBlurRadius();
        float fFloatValue2 = endBlurRadius != null ? endBlurRadius.floatValue() : appBarBlurParamsParams.getEndBlurRadius();
        Float gradientBlurSpeed = gradientBlurConfig.getGradientBlurSpeed();
        return appBarBlurParamsParams.copy((2040 & 1) != 0 ? appBarBlurParamsParams.startBlurRadius : fFloatValue, (2040 & 2) != 0 ? appBarBlurParamsParams.endBlurRadius : fFloatValue2, (2040 & 4) != 0 ? appBarBlurParamsParams.gradientBlurSpeed : gradientBlurSpeed != null ? gradientBlurSpeed.floatValue() : appBarBlurParamsParams.getGradientBlurSpeed(), (2040 & 8) != 0 ? appBarBlurParamsParams.gradientPos0 : 0.0f, (2040 & 16) != 0 ? appBarBlurParamsParams.gradientPos1 : 0.0f, (2040 & 32) != 0 ? appBarBlurParamsParams.gradientPos2 : 0.0f, (2040 & 64) != 0 ? appBarBlurParamsParams.gradientAlpha0 : 0.0f, (2040 & 128) != 0 ? appBarBlurParamsParams.gradientAlpha1 : 0.0f, (2040 & 256) != 0 ? appBarBlurParamsParams.gradientAlpha2 : 0.0f, (2040 & 512) != 0 ? appBarBlurParamsParams.normalBlurRadiusPx : 0.0f, (2040 & Segment.SHARE_MINIMUM) != 0 ? appBarBlurParamsParams.normalBackgroundAlphaFraction : 0.0f);
    }

    private final AppBarBlurParams params() {
        return AppBarBlurParamsExtKt.get(AppBarBlurParams.INSTANCE);
    }

    public static final void refreshGradientBlurConfig(COUIAppBarLayout appBarLayout) {
        kotlin.jvm.internal.j.g(appBarLayout, "appBarLayout");
        INSTANCE.applyGradientBlurBackgroundAppBar(appBarLayout);
    }

    public static final void refreshNormalBlurConfig(COUIAppBarLayout appBarLayout) {
        kotlin.jvm.internal.j.g(appBarLayout, "appBarLayout");
        INSTANCE.applyNormalBlurBackground(appBarLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeBlurWatcherIfCurrent(View anchor, MaterialBlurWatcher watcher) {
        assertMainThread();
        WeakHashMap<View, MaterialBlurWatcher> weakHashMap = blurWatchers;
        if (weakHashMap.get(anchor) == watcher) {
            weakHashMap.remove(anchor);
        }
    }

    private final void removeMaterialBlurWatcherIfAny(View anchor) {
        assertMainThread();
        MaterialBlurWatcher materialBlurWatcherRemove = blurWatchers.remove(anchor);
        if (materialBlurWatcherRemove == null) {
            return;
        }
        materialBlurWatcherRemove.dispose();
    }

    private final int resolveBaseColor(View view, Integer explicitColor, sf.a fallback) {
        if (explicitColor != null) {
            int iIntValue = explicitColor.intValue();
            if (Color.alpha(iIntValue) != 0) {
                return iIntValue;
            }
        }
        return ((Number) fallback.mo43invoke()).intValue();
    }

    public static /* synthetic */ int resolveBaseColor$default(AppBarBlurHelper appBarBlurHelper, final View view, Integer num, sf.a aVar, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            aVar = new sf.a() { // from class: com.coui.appcompat.toolbar.AppBarBlurHelper.resolveBaseColor.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // sf.a
                /* JADX INFO: renamed from: invoke */
                public final Integer mo43invoke() {
                    return Integer.valueOf(AppBarBlurHelper.INSTANCE.resolveSolidBackgroundColorOrPageFallback(view));
                }
            };
        }
        if (num != null) {
            int iIntValue = num.intValue();
            if (Color.alpha(iIntValue) != 0) {
                return iIntValue;
            }
        }
        return ((Number) aVar.mo43invoke()).intValue();
    }

    private final int resolvePageFallbackBackgroundColor(Context context) {
        Integer numWindowBackgroundOpaqueColor = windowBackgroundOpaqueColor(context);
        return numWindowBackgroundOpaqueColor != null ? numWindowBackgroundOpaqueColor.intValue() : a8.e.v(R$attr.couiColorBackgroundWithCard, context);
    }

    private final Integer resolveSolidBackgroundColorFromDrawable(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        int i9 = 0;
        while (i9 < 8) {
            i9++;
            if (drawable instanceof ColorDrawable) {
                return takeIfOpaque(Integer.valueOf(((ColorDrawable) drawable).getColor()));
            }
            if (drawable instanceof i6.h) {
                ColorStateList colorStateList = ((i6.h) drawable).f9808a.c;
                return takeIfOpaque(colorStateList != null ? Integer.valueOf(colorStateList.getDefaultColor()) : null);
            }
            if (drawable instanceof StateListDrawable) {
                drawable = ((StateListDrawable) drawable).getCurrent();
                if (drawable == null) {
                    return null;
                }
            } else if (!(drawable instanceof DrawableWrapper) || (drawable = ((DrawableWrapper) drawable).getDrawable()) == null) {
                break;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int resolveSolidBackgroundColorOrPageFallback(View view) {
        Integer numResolveSolidBackgroundColorFromDrawable = resolveSolidBackgroundColorFromDrawable(view.getBackground());
        if (numResolveSolidBackgroundColorFromDrawable != null) {
            return numResolveSolidBackgroundColorFromDrawable.intValue();
        }
        Context context = view.getContext();
        kotlin.jvm.internal.j.f(context, "getContext(...)");
        return resolvePageFallbackBackgroundColor(context);
    }

    private final void restoreAppBarAppearance(COUIAppBarLayout appBarLayout) {
        assertMainThread();
        AppBarAppearanceRestoreState appBarAppearanceRestoreStateRemove = appBarAppearanceRestoreStates.remove(appBarLayout);
        if (appBarAppearanceRestoreStateRemove == null) {
            return;
        }
        appBarLayout.setBackground(appBarAppearanceRestoreStateRemove.getBackground());
        appBarLayout.setTargetElevation(appBarAppearanceRestoreStateRemove.getTargetElevation());
    }

    public static final void setGradientBlurBgColor(int color) {
        gradientBlurBgColor = Integer.valueOf(color);
    }

    public static final void setGradientBlurConfig(View view, GradientBlurConfig config) {
        kotlin.jvm.internal.j.g(view, "view");
        if (config != null) {
            gradientBlurConfigs.put(view, config);
        } else {
            gradientBlurConfigs.remove(view);
        }
    }

    public static final void setNormalBlurConfig(View view, NormalBlurConfig config) {
        kotlin.jvm.internal.j.g(view, "view");
        if (config != null) {
            normalBlurConfigs.put(view, config);
        } else {
            normalBlurConfigs.remove(view);
        }
    }

    public static final void setUpGradientBlurBackground(COUIAppBarLayout appBarLayout) {
        kotlin.jvm.internal.j.g(appBarLayout, "appBarLayout");
        AppBarBlurHelper appBarBlurHelper = INSTANCE;
        appBarBlurHelper.applyGradientBlurBackgroundAppBar(appBarLayout);
        appBarBlurHelper.ensureMaterialBlurWatcher(appBarLayout, new sf.b() { // from class: com.coui.appcompat.toolbar.AppBarBlurHelper.setUpGradientBlurBackground.1
            @Override // sf.b
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((View) obj);
                return kotlin.n.f10928a;
            }

            public final void invoke(View anchor) {
                kotlin.jvm.internal.j.g(anchor, "anchor");
                COUIAppBarLayout cOUIAppBarLayout = anchor instanceof COUIAppBarLayout ? (COUIAppBarLayout) anchor : null;
                if (cOUIAppBarLayout != null) {
                    AppBarBlurHelper.INSTANCE.applyGradientBlurBackgroundAppBar(cOUIAppBarLayout);
                }
            }
        });
    }

    public static final void setUpNormalBlurBackground(COUIAppBarLayout appBarLayout) {
        kotlin.jvm.internal.j.g(appBarLayout, "appBarLayout");
        AppBarBlurHelper appBarBlurHelper = INSTANCE;
        appBarBlurHelper.applyNormalBlurBackground(appBarLayout);
        appBarBlurHelper.ensureMaterialBlurWatcher(appBarLayout, new sf.b() { // from class: com.coui.appcompat.toolbar.AppBarBlurHelper.setUpNormalBlurBackground.1
            @Override // sf.b
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((View) obj);
                return kotlin.n.f10928a;
            }

            public final void invoke(View anchor) {
                kotlin.jvm.internal.j.g(anchor, "anchor");
                COUIAppBarLayout cOUIAppBarLayout = anchor instanceof COUIAppBarLayout ? (COUIAppBarLayout) anchor : null;
                if (cOUIAppBarLayout != null) {
                    AppBarBlurHelper.INSTANCE.applyNormalBlurBackground(cOUIAppBarLayout);
                }
            }
        });
    }

    private final boolean shouldEnableBlur() {
        boolean z10 = com.coui.appcompat.g.f3615q && !com.coui.appcompat.g.e();
        if (!z10 && (e2.a.f8630b || Log.isLoggable(TAG, 3))) {
            Log.d(TAG, "Material blur disabled for lowAnim or blur settings off");
        }
        return z10;
    }

    private final void syncAppBarDividerWithMaterialBlur(COUIAppBarLayout appBarLayout) {
        assertMainThread();
        COUIDividerAppBarLayout cOUIDividerAppBarLayout = appBarLayout instanceof COUIDividerAppBarLayout ? (COUIDividerAppBarLayout) appBarLayout : null;
        if (cOUIDividerAppBarLayout == null) {
            return;
        }
        boolean zShouldEnableBlur = shouldEnableBlur();
        cOUIDividerAppBarLayout.setBlurDividerSuppressed(zShouldEnableBlur);
        if (e2.a.f8630b || Log.isLoggable(TAG, 3)) {
            Log.d(TAG, "Divider blur suppression=" + zShouldEnableBlur + ", userHasDivider=" + cOUIDividerAppBarLayout.hasDivider() + " on " + appBarLayout.getClass().getSimpleName());
        }
    }

    private final Integer takeIfOpaque(Integer num) {
        if (num == null || Color.alpha(num.intValue()) == 0) {
            return null;
        }
        return num;
    }

    public static final void updateGradientBlurFraction(View view, float fraction) {
        kotlin.jvm.internal.j.g(view, "view");
        float fH = hg.c.h(fraction, 0.0f, 1.0f);
        float f3 = 1.0f - fH;
        AppBarBlurHelper appBarBlurHelper = INSTANCE;
        appBarBlurHelper.applyGradientBackgroundFade(view, f3);
        if (appBarBlurHelper.shouldEnableBlur() && com.coui.appcompat.e.a()) {
            AppBarBlurParams appBarBlurParamsMergedParams = appBarBlurHelper.mergedParams(view);
            GradientBlurConfig gradientBlurConfig = gradientBlurConfigs.get(view);
            com.coui.appcompat.e.d(OplusRenderEffect.createGradientBlurEffect(appBarBlurParamsMergedParams.getStartBlurRadius() * f3, appBarBlurParamsMergedParams.getEndBlurRadius() * f3, true, appBarBlurParamsMergedParams.getGradientBlurSpeed(), gradientBlurConfig != null ? gradientBlurConfig.getBlendMode() : 0, gradientBlurConfig != null ? gradientBlurConfig.getBlendC() : 0, gradientBlurConfig != null ? gradientBlurConfig.getMixC() : 0), view);
            if (e2.a.f8630b || Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Gradient blur updated: fraction=" + fH + ", blurFactor=" + f3);
            }
        }
    }

    private final Integer windowBackgroundOpaqueColor(Context context) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.windowBackground, typedValue, true)) {
            return null;
        }
        int i9 = typedValue.type;
        if (28 <= i9 && i9 < 32) {
            return takeIfOpaque(Integer.valueOf(typedValue.data));
        }
        int i10 = typedValue.resourceId;
        if (i10 != 0) {
            try {
                Integer numResolveSolidBackgroundColorFromDrawable = resolveSolidBackgroundColorFromDrawable(hg.c.s(context, i10));
                if (numResolveSolidBackgroundColorFromDrawable != null) {
                    return Integer.valueOf(numResolveSolidBackgroundColorFromDrawable.intValue());
                }
            } catch (Resources.NotFoundException e3) {
                Log.w(TAG, "windowBackgroundOpaqueColor: resource not found, resId=" + typedValue.resourceId, e3);
            } catch (IllegalArgumentException e10) {
                Log.w(TAG, "windowBackgroundOpaqueColor: illegal argument, resId=" + typedValue.resourceId, e10);
            }
        }
        return null;
    }

    public static final void setUpGradientBlurBackground(View view) {
        kotlin.jvm.internal.j.g(view, "view");
        AppBarBlurHelper appBarBlurHelper = INSTANCE;
        appBarBlurHelper.applyGradientBlurBackgroundPlain(view);
        appBarBlurHelper.ensureMaterialBlurWatcher(view, new sf.b() { // from class: com.coui.appcompat.toolbar.AppBarBlurHelper.setUpGradientBlurBackground.2
            @Override // sf.b
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((View) obj);
                return kotlin.n.f10928a;
            }

            public final void invoke(View anchor) {
                kotlin.jvm.internal.j.g(anchor, "anchor");
                AppBarBlurHelper.INSTANCE.applyGradientBlurBackgroundPlain(anchor);
            }
        });
    }
}
