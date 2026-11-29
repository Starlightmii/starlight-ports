package com.platform.usercenter.tools.ui;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import androidx.core.view.r0;
import androidx.core.view.t0;
import androidx.drawerlayout.widget.DrawerLayout;
import com.oplus.drs.core.rt.c;
import com.oplus.wrapper.app.StatusBarManager;
import com.platform.usercenter.tools.UCBasicUtils;
import com.platform.usercenter.tools.log.UCLogUtil;
import com.platform.usercenter.tools.osdk.CompatUtils;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.WeakHashMap;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
public final class BarUtils {
    private static final String ANDROID = "android";
    private static final String DIMEN = "dimen";
    private static final int K_OFFSET = 17;
    private static final String NAVIGATION_BAR_BACKGROUND = "navigationBarBackground";
    private static final String NAVIGATION_BAR_HEIGHT = "navigation_bar_height";
    private static final String STATUS_BAR_HEIGHT = "status_bar_height";
    private static final String TAG = "BarUtils";
    private static final String TAG_OFFSET = "OPPO_TAG_OFFSET";
    private static final String TAG_STATUS_BAR = "TAG_STATUS_BAR";

    private BarUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static void addMarginTopEqualStatusBarHeight(View view) {
        view.setTag(TAG_OFFSET);
        Object tag = view.getTag(17);
        if (tag == null || !((Boolean) tag).booleanValue()) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, getStatusBarHeight() + marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            view.setTag(17, Boolean.TRUE);
        }
    }

    private static View applyStatusBarColor(Activity activity, int i9, boolean z10) {
        return applyStatusBarColor(activity.getWindow(), i9, z10);
    }

    private static View createStatusBarView(Context context, int i9) {
        View view = new View(context);
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, getStatusBarHeight()));
        view.setBackgroundColor(i9);
        view.setTag(TAG_STATUS_BAR);
        return view;
    }

    public static int getActionBarHeight(Context context) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true)) {
            return TypedValue.complexToDimensionPixelSize(typedValue.data, Resources.getSystem().getDisplayMetrics());
        }
        return 0;
    }

    private static Activity getActivityByContext(Context context) {
        Activity activityByContextInner = getActivityByContextInner(context);
        if (isActivityAlive(activityByContextInner)) {
            return activityByContextInner;
        }
        return null;
    }

    private static Activity getActivityByContextInner(Context context) {
        if (context == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (context instanceof ContextWrapper) {
            if (!(context instanceof Activity)) {
                Activity activityFromDecorContext = getActivityFromDecorContext(context);
                if (activityFromDecorContext == null) {
                    arrayList.add(context);
                    context = ((ContextWrapper) context).getBaseContext();
                    if (context == null || arrayList.contains(context)) {
                        break;
                    }
                } else {
                    return activityFromDecorContext;
                }
            } else {
                return (Activity) context;
            }
        }
        return null;
    }

    private static Activity getActivityFromDecorContext(Context context) {
        if (context != null && context.getClass().getName().equals("com.android.internal.policy.DecorContext")) {
            try {
                Field declaredField = context.getClass().getDeclaredField("mActivityContext");
                declaredField.setAccessible(true);
                return (Activity) ((WeakReference) declaredField.get(context)).get();
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static int getNavBarColor(Activity activity) {
        return getNavBarColor(activity.getWindow());
    }

    public static int getNavBarHeight() {
        Resources system = Resources.getSystem();
        int identifier = system.getIdentifier(NAVIGATION_BAR_HEIGHT, DIMEN, ANDROID);
        if (identifier != 0) {
            return system.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private static String getResNameById(Context context, int i9) {
        try {
            return context.getResources().getResourceEntryName(i9);
        } catch (Exception unused) {
            return "";
        }
    }

    public static int getStatusBarHeight() {
        Resources system = Resources.getSystem();
        return system.getDimensionPixelSize(system.getIdentifier(STATUS_BAR_HEIGHT, DIMEN, ANDROID));
    }

    private static void hideStatusBarView(Activity activity) {
        hideStatusBarView(activity.getWindow());
    }

    private static void invokePanels(Context context, String str) {
        Object systemService = UCBasicUtils.sContext.getApplicationContext().getSystemService("statusbar");
        if (CompatUtils.check(30, 1)) {
            try {
                StatusBarManager statusBarManager = new StatusBarManager((android.app.StatusBarManager) systemService);
                if (TextUtils.equals(str, "expandNotificationsPanel")) {
                    statusBarManager.expandNotificationsPanel();
                    return;
                } else if (TextUtils.equals(str, "collapsePanels")) {
                    statusBarManager.collapsePanels();
                    return;
                }
            } catch (Throwable th) {
                UCLogUtil.e(UCBasicUtils.SDK_TAG, TAG + "addon：" + th);
            }
        }
        try {
            Class.forName("android.app.StatusBarManager").getMethod(str, null).invoke(systemService, null);
        } catch (Exception e3) {
            UCLogUtil.e(UCBasicUtils.SDK_TAG, TAG + e3);
        }
    }

    private static boolean isActivityAlive(Activity activity) {
        return (activity == null || activity.isFinishing() || activity.isDestroyed()) ? false : true;
    }

    public static boolean isNavBarLightMode(Activity activity) {
        return isNavBarLightMode(activity.getWindow());
    }

    public static boolean isNavBarVisible(Activity activity) {
        return isNavBarVisible(activity.getApplicationContext(), activity.getWindow());
    }

    @Deprecated
    public static boolean isStatusBarLightMode(Activity activity) {
        return isStatusBarLightMode(activity.getWindow());
    }

    public static boolean isStatusBarLightModeCompat(Window window) {
        View decorView = window.getDecorView();
        WeakHashMap weakHashMap = t0.f1408a;
        return (((WindowInsetsController) r0.b(decorView).f1404a.f7520b).getSystemBarsAppearance() & 8) != 0;
    }

    public static boolean isStatusBarVisible(Activity activity) {
        return (activity.getWindow().getAttributes().flags & Segment.SHARE_MINIMUM) == 0;
    }

    public static boolean isSupportNavBar(Context context) {
        if (((WindowManager) context.getApplicationContext().getSystemService("window")) == null) {
            return false;
        }
        return (DisplayUtil.getRealScreenHeight(context) == DisplayUtil.getScreenDisplayHeight(context) && DisplayUtil.getRealScreenWidth(context) == DisplayUtil.getScreenDisplayWidth(context)) ? false : true;
    }

    public static void setNavBarColor(Activity activity, int i9) {
        setNavBarColor(activity.getWindow(), i9);
    }

    public static void setNavBarLightMode(Activity activity, boolean z10) {
        setNavBarLightMode(activity.getWindow(), z10);
    }

    public static void setNavBarVisibility(Activity activity, boolean z10) {
        setNavBarVisibility(activity.getApplicationContext(), activity.getWindow(), z10);
    }

    public static void setNotificationBarVisibility(Context context, boolean z10) {
        invokePanels(context, z10 ? "expandNotificationsPanel" : "collapsePanels");
    }

    public static View setStatusBarColor(Activity activity, int i9) {
        return setStatusBarColor(activity, i9, false);
    }

    public static void setStatusBarColor4Drawer(DrawerLayout drawerLayout, View view, int i9) {
        setStatusBarColor4Drawer(drawerLayout, view, i9, false);
    }

    public static void setStatusBarCustom(View view) {
        Activity activityByContext = getActivityByContext(view.getContext());
        if (activityByContext == null) {
            return;
        }
        transparentStatusBar(activityByContext);
        view.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            view.setLayoutParams(new ViewGroup.LayoutParams(-1, getStatusBarHeight()));
        } else {
            layoutParams.width = -1;
            layoutParams.height = getStatusBarHeight();
        }
    }

    @Deprecated
    public static void setStatusBarLightMode(Activity activity, boolean z10) {
        setStatusBarLightMode(activity.getWindow(), z10);
    }

    public static void setStatusBarLightModeCompat(Window window, boolean z10) {
        View decorView = window.getDecorView();
        WeakHashMap weakHashMap = t0.f1408a;
        c cVar = r0.b(decorView).f1404a;
        WindowInsetsController windowInsetsController = (WindowInsetsController) cVar.f7520b;
        Window window2 = (Window) cVar.c;
        if (z10) {
            if (window2 != null) {
                View decorView2 = window2.getDecorView();
                decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | Segment.SIZE);
            }
            windowInsetsController.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window2 != null) {
            View decorView3 = window2.getDecorView();
            decorView3.setSystemUiVisibility(decorView3.getSystemUiVisibility() & (-8193));
        }
        windowInsetsController.setSystemBarsAppearance(0, 8);
    }

    public static void setStatusBarVisibility(Activity activity, boolean z10) {
        setStatusBarVisibility(activity.getWindow(), z10);
    }

    public static void setStatusBarVisibilityHasR(Window window, boolean z10) {
        WindowInsetsController insetsController = window.getInsetsController();
        if (z10) {
            insetsController.show(WindowInsets.Type.statusBars());
        } else {
            insetsController.hide(WindowInsets.Type.statusBars());
        }
    }

    private static void showStatusBarView(Window window) {
        View viewFindViewWithTag = ((ViewGroup) window.getDecorView()).findViewWithTag(TAG_STATUS_BAR);
        if (viewFindViewWithTag == null) {
            return;
        }
        viewFindViewWithTag.setVisibility(0);
    }

    public static void subtractMarginTopEqualStatusBarHeight(View view) {
        Object tag = view.getTag(17);
        if (tag == null || !((Boolean) tag).booleanValue()) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin - getStatusBarHeight(), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        view.setTag(17, Boolean.FALSE);
    }

    public static void transparentStatusBar(Activity activity) {
        transparentStatusBar(activity.getWindow());
    }

    private static View applyStatusBarColor(Window window, int i9, boolean z10) {
        ViewGroup viewGroup = z10 ? (ViewGroup) window.getDecorView() : (ViewGroup) window.findViewById(R.id.content);
        View viewFindViewWithTag = viewGroup.findViewWithTag(TAG_STATUS_BAR);
        if (viewFindViewWithTag == null) {
            View viewCreateStatusBarView = createStatusBarView(window.getContext(), i9);
            viewGroup.addView(viewCreateStatusBarView);
            return viewCreateStatusBarView;
        }
        if (viewFindViewWithTag.getVisibility() == 8) {
            viewFindViewWithTag.setVisibility(0);
        }
        viewFindViewWithTag.setBackgroundColor(i9);
        return viewFindViewWithTag;
    }

    public static int getNavBarColor(Window window) {
        return window.getNavigationBarColor();
    }

    private static void hideStatusBarView(Window window) {
        View viewFindViewWithTag = ((ViewGroup) window.getDecorView()).findViewWithTag(TAG_STATUS_BAR);
        if (viewFindViewWithTag == null) {
            return;
        }
        viewFindViewWithTag.setVisibility(8);
    }

    public static boolean isNavBarLightMode(Window window) {
        return (window.getDecorView().getSystemUiVisibility() & 16) != 0;
    }

    public static boolean isNavBarVisible(Context context, Window window) {
        boolean z10;
        ViewGroup viewGroup = (ViewGroup) window.getDecorView();
        int childCount = viewGroup.getChildCount();
        int i9 = 0;
        while (true) {
            if (i9 >= childCount) {
                z10 = false;
                break;
            }
            View childAt = viewGroup.getChildAt(i9);
            int id2 = childAt.getId();
            if (id2 != -1 && NAVIGATION_BAR_BACKGROUND.equals(getResNameById(context, id2)) && childAt.getVisibility() == 0) {
                z10 = true;
                break;
            }
            i9++;
        }
        if (z10) {
            return (viewGroup.getSystemUiVisibility() & 2) == 0;
        }
        return z10;
    }

    @Deprecated
    public static boolean isStatusBarLightMode(Window window) {
        return (window.getDecorView().getSystemUiVisibility() & Segment.SIZE) != 0;
    }

    public static void setNavBarColor(Window window, int i9) {
        window.addFlags(Integer.MIN_VALUE);
        window.setNavigationBarColor(i9);
    }

    public static void setNavBarLightMode(Window window, boolean z10) {
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z10 ? systemUiVisibility | 16 : systemUiVisibility & (-17));
    }

    public static void setNavBarVisibility(Context context, Window window, boolean z10) {
        ViewGroup viewGroup = (ViewGroup) window.getDecorView();
        int childCount = viewGroup.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = viewGroup.getChildAt(i9);
            int id2 = childAt.getId();
            if (id2 != -1 && NAVIGATION_BAR_BACKGROUND.equals(getResNameById(context, id2))) {
                childAt.setVisibility(z10 ? 0 : 4);
            }
        }
        if (z10) {
            viewGroup.setSystemUiVisibility(viewGroup.getSystemUiVisibility() & (-4611));
        } else {
            viewGroup.setSystemUiVisibility(viewGroup.getSystemUiVisibility() | 4610);
        }
    }

    public static View setStatusBarColor(Activity activity, int i9, boolean z10) {
        transparentStatusBar(activity);
        return applyStatusBarColor(activity, i9, z10);
    }

    public static void setStatusBarColor4Drawer(DrawerLayout drawerLayout, View view, int i9, boolean z10) {
        Activity activityByContext = getActivityByContext(view.getContext());
        if (activityByContext == null) {
            return;
        }
        transparentStatusBar(activityByContext);
        drawerLayout.setFitsSystemWindows(false);
        setStatusBarColor(view, i9);
        int childCount = drawerLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            drawerLayout.getChildAt(i10).setFitsSystemWindows(false);
        }
        if (z10) {
            hideStatusBarView(activityByContext);
        } else {
            setStatusBarColor(activityByContext, i9, false);
        }
    }

    public static void setStatusBarLightMode(Window window, boolean z10) {
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z10 ? systemUiVisibility | Segment.SIZE : systemUiVisibility & (-8193));
    }

    public static void setStatusBarVisibility(Window window, boolean z10) {
        if (z10) {
            window.clearFlags(Segment.SHARE_MINIMUM);
            showStatusBarView(window);
            addMarginTopEqualStatusBarHeight(window);
        } else {
            window.addFlags(Segment.SHARE_MINIMUM);
            hideStatusBarView(window);
            subtractMarginTopEqualStatusBarHeight(window);
        }
    }

    public static void transparentStatusBar(Window window) {
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 1280);
        window.setStatusBarColor(0);
    }

    public static View setStatusBarColor(Window window, int i9) {
        return setStatusBarColor(window, i9, false);
    }

    public static View setStatusBarColor(Window window, int i9, boolean z10) {
        transparentStatusBar(window);
        return applyStatusBarColor(window, i9, z10);
    }

    public static void setStatusBarColor(View view, int i9) {
        Activity activityByContext = getActivityByContext(view.getContext());
        if (activityByContext == null) {
            return;
        }
        transparentStatusBar(activityByContext);
        view.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = getStatusBarHeight();
        view.setBackgroundColor(i9);
    }

    private static void subtractMarginTopEqualStatusBarHeight(Window window) {
        View viewFindViewWithTag = window.getDecorView().findViewWithTag(TAG_OFFSET);
        if (viewFindViewWithTag == null) {
            return;
        }
        subtractMarginTopEqualStatusBarHeight(viewFindViewWithTag);
    }

    private static void addMarginTopEqualStatusBarHeight(Window window) {
        View viewFindViewWithTag = window.getDecorView().findViewWithTag(TAG_OFFSET);
        if (viewFindViewWithTag == null) {
            return;
        }
        addMarginTopEqualStatusBarHeight(viewFindViewWithTag);
    }
}
