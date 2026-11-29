package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;
import androidx.appcompat.R$layout;
import androidx.appcompat.R$style;
import androidx.appcompat.R$styleable;
import androidx.appcompat.view.menu.ListMenuPresenter;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.i1;
import androidx.appcompat.widget.j1;
import androidx.appcompat.widget.l3;
import androidx.appcompat.widget.w3;
import androidx.appcompat.widget.y3;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends w implements MenuBuilder.Callback, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final l.l f375f0 = new l.l();

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final int[] f376g0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final boolean f377h0 = !"robolectric".equals(Build.FINGERPRINT);
    public View A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public j0[] J;
    public j0 K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public Configuration P;
    public final int Q;
    public int R;
    public int S;
    public boolean T;
    public e0 U;
    public e0 V;
    public boolean W;
    public int X;
    public boolean Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Rect f378a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Rect f379b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public q0 f380c0;
    public OnBackInvokedDispatcher d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public OnBackInvokedCallback f381e0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f382h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Context f383i;
    public Window j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public d0 f384k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f385l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public w0 f386m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public g.i f387n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public CharSequence f388o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public i1 f389p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public z f390q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public k0 f391r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public g.b f392s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ActionBarContextView f393t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public PopupWindow f394u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public x f395v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f397x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ViewGroup f398y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public TextView f399z;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public i0.u0 f396w = null;
    public final x Y = new x(this, 0);

    public l0(Context context, Window window, p pVar, Object obj) {
        AppCompatActivity appCompatActivity;
        this.Q = -100;
        this.f383i = context;
        this.f385l = pVar;
        this.f382h = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (context instanceof AppCompatActivity) {
                        appCompatActivity = (AppCompatActivity) context;
                        break;
                    } else if (context instanceof ContextWrapper) {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                }
                appCompatActivity = null;
                break;
            }
            if (appCompatActivity != null) {
                this.Q = ((l0) appCompatActivity.s()).Q;
            }
        }
        if (this.Q == -100) {
            l.l lVar = f375f0;
            Integer num = (Integer) lVar.getOrDefault(this.f382h.getClass().getName(), null);
            if (num != null) {
                this.Q = num.intValue();
                lVar.remove(this.f382h.getClass().getName());
            }
        }
        if (window != null) {
            l(window);
        }
        androidx.appcompat.widget.f0.d();
    }

    public static Configuration p(Context context, int i7, Configuration configuration, boolean z10) {
        int i10;
        if (i7 == 1) {
            i10 = 16;
        } else if (i7 != 2) {
            i10 = z10 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i10 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i10 | (configuration2.uiMode & (-49));
        return configuration2;
    }

    /* JADX WARN: Code duplicated, block: B:91:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    public final void A(j0 j0Var, KeyEvent keyEvent) {
        int i7;
        ViewGroup.LayoutParams layoutParams;
        if (j0Var.f346m || this.O) {
            return;
        }
        int i10 = j0Var.f336a;
        Context context = this.f383i;
        if (i10 == 0 && (context.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.j.getCallback();
        if (callback != null && !callback.onMenuOpened(i10, j0Var.f342h)) {
            o(j0Var, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null && C(j0Var, keyEvent)) {
            h0 h0Var = j0Var.f339e;
            if (h0Var != null && !j0Var.f347n) {
                View view = j0Var.f341g;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i7 = -1;
                }
                j0Var.f345l = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i7, -2, 0, 0, 1002, 8519680, -3);
                layoutParams2.gravity = j0Var.f338c;
                layoutParams2.windowAnimations = j0Var.d;
                windowManager.addView(j0Var.f339e, layoutParams2);
                j0Var.f346m = true;
                if (i10 == 0) {
                    E();
                }
            }
            if (h0Var == null) {
                w();
                w0 w0Var = this.f386m;
                Context contextB = w0Var != null ? w0Var.b() : null;
                if (contextB != null) {
                    context = contextB;
                }
                TypedValue typedValue = new TypedValue();
                Resources.Theme themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(context.getTheme());
                themeNewTheme.resolveAttribute(R$attr.actionBarPopupTheme, typedValue, true);
                int i11 = typedValue.resourceId;
                if (i11 != 0) {
                    themeNewTheme.applyStyle(i11, true);
                }
                themeNewTheme.resolveAttribute(R$attr.panelMenuListTheme, typedValue, true);
                int i12 = typedValue.resourceId;
                if (i12 != 0) {
                    themeNewTheme.applyStyle(i12, true);
                } else {
                    themeNewTheme.applyStyle(R$style.Theme_AppCompat_CompactMenu, true);
                }
                g.d dVar = new g.d(context, 0);
                dVar.getTheme().setTo(themeNewTheme);
                j0Var.j = dVar;
                TypedArray typedArrayObtainStyledAttributes = dVar.obtainStyledAttributes(R$styleable.AppCompatTheme);
                j0Var.f337b = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AppCompatTheme_panelBackground, 0);
                j0Var.d = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AppCompatTheme_android_windowAnimationStyle, 0);
                typedArrayObtainStyledAttributes.recycle();
                j0Var.f339e = new h0(this, j0Var.j);
                j0Var.f338c = 81;
            } else if (j0Var.f347n && h0Var.getChildCount() > 0) {
                j0Var.f339e.removeAllViews();
            }
            View view2 = j0Var.f341g;
            if (view2 == null) {
                if (j0Var.f342h != null) {
                    if (this.f391r == null) {
                        this.f391r = new k0(this);
                    }
                    k0 k0Var = this.f391r;
                    if (j0Var.f343i == null) {
                        ListMenuPresenter listMenuPresenter = new ListMenuPresenter(j0Var.j, R$layout.abc_list_menu_item_layout);
                        j0Var.f343i = listMenuPresenter;
                        listMenuPresenter.setCallback(k0Var);
                        j0Var.f342h.addMenuPresenter(j0Var.f343i);
                    }
                    View view3 = (View) j0Var.f343i.getMenuView(j0Var.f339e);
                    j0Var.f340f = view3;
                    if (view3 != null) {
                    }
                }
                j0Var.f347n = true;
                return;
            }
            j0Var.f340f = view2;
            if (j0Var.f340f != null && (j0Var.f341g != null || j0Var.f343i.getAdapter().getCount() > 0)) {
                ViewGroup.LayoutParams layoutParams3 = j0Var.f340f.getLayoutParams();
                if (layoutParams3 == null) {
                    layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
                }
                j0Var.f339e.setBackgroundResource(j0Var.f337b);
                ViewParent parent = j0Var.f340f.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(j0Var.f340f);
                }
                j0Var.f339e.addView(j0Var.f340f, layoutParams3);
                if (!j0Var.f340f.hasFocus()) {
                    j0Var.f340f.requestFocus();
                }
            }
            j0Var.f347n = true;
            return;
            i7 = -2;
            j0Var.f345l = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i7, -2, 0, 0, 1002, 8519680, -3);
            layoutParams4.gravity = j0Var.f338c;
            layoutParams4.windowAnimations = j0Var.d;
            windowManager.addView(j0Var.f339e, layoutParams4);
            j0Var.f346m = true;
            if (i10 == 0) {
                E();
            }
        }
    }

    public final boolean B(j0 j0Var, int i7, KeyEvent keyEvent) {
        MenuBuilder menuBuilder;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((j0Var.f344k || C(j0Var, keyEvent)) && (menuBuilder = j0Var.f342h) != null) {
            return menuBuilder.performShortcut(i7, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:79:0x0112  */
    public final boolean C(j0 j0Var, KeyEvent keyEvent) {
        MenuBuilder menuBuilder;
        i1 i1Var;
        i1 i1Var2;
        Resources.Theme themeNewTheme;
        i1 i1Var3;
        i1 i1Var4;
        if (!this.O) {
            if (j0Var.f344k) {
                return true;
            }
            j0 j0Var2 = this.K;
            if (j0Var2 != null && j0Var2 != j0Var) {
                o(j0Var2, false);
            }
            Window.Callback callback = this.j.getCallback();
            int i7 = j0Var.f336a;
            if (callback != null) {
                j0Var.f341g = callback.onCreatePanelView(i7);
            }
            boolean z10 = i7 == 0 || i7 == 108;
            if (z10 && (i1Var4 = this.f389p) != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) i1Var4;
                actionBarOverlayLayout.k();
                ((w3) actionBarOverlayLayout.f491e).f891l = true;
            }
            if (j0Var.f341g == null) {
                MenuBuilder menuBuilder2 = j0Var.f342h;
                if (menuBuilder2 == null || j0Var.f348o) {
                    if (menuBuilder2 == null) {
                        Context context = this.f383i;
                        if ((i7 == 0 || i7 == 108) && this.f389p != null) {
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme theme = context.getTheme();
                            theme.resolveAttribute(R$attr.actionBarTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                                themeNewTheme.resolveAttribute(R$attr.actionBarWidgetTheme, typedValue, true);
                            } else {
                                theme.resolveAttribute(R$attr.actionBarWidgetTheme, typedValue, true);
                                themeNewTheme = null;
                            }
                            if (typedValue.resourceId != 0) {
                                if (themeNewTheme == null) {
                                    themeNewTheme = context.getResources().newTheme();
                                    themeNewTheme.setTo(theme);
                                }
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                            }
                            if (themeNewTheme != null) {
                                g.d dVar = new g.d(context, 0);
                                dVar.getTheme().setTo(themeNewTheme);
                                context = dVar;
                            }
                        }
                        MenuBuilder menuBuilder3 = new MenuBuilder(context);
                        menuBuilder3.setCallback(this);
                        MenuBuilder menuBuilder4 = j0Var.f342h;
                        if (menuBuilder3 != menuBuilder4) {
                            if (menuBuilder4 != null) {
                                menuBuilder4.removeMenuPresenter(j0Var.f343i);
                            }
                            j0Var.f342h = menuBuilder3;
                            ListMenuPresenter listMenuPresenter = j0Var.f343i;
                            if (listMenuPresenter != null) {
                                menuBuilder3.addMenuPresenter(listMenuPresenter);
                            }
                        }
                        if (j0Var.f342h != null) {
                            if (z10 && (i1Var2 = this.f389p) != null) {
                                if (this.f390q == null) {
                                    this.f390q = new z(this);
                                }
                                ((ActionBarOverlayLayout) i1Var2).l(j0Var.f342h, this.f390q);
                            }
                            j0Var.f342h.stopDispatchingItemsChanged();
                            if (callback.onCreatePanelMenu(i7, j0Var.f342h)) {
                                j0Var.f348o = false;
                            } else {
                                menuBuilder = j0Var.f342h;
                                if (menuBuilder != null) {
                                    if (menuBuilder != null) {
                                        menuBuilder.removeMenuPresenter(j0Var.f343i);
                                    }
                                    j0Var.f342h = null;
                                }
                                if (z10 && (i1Var = this.f389p) != null) {
                                    ((ActionBarOverlayLayout) i1Var).l(null, this.f390q);
                                }
                            }
                        }
                    } else {
                        if (z10) {
                            if (this.f390q == null) {
                                this.f390q = new z(this);
                            }
                            ((ActionBarOverlayLayout) i1Var2).l(j0Var.f342h, this.f390q);
                        }
                        j0Var.f342h.stopDispatchingItemsChanged();
                        if (callback.onCreatePanelMenu(i7, j0Var.f342h)) {
                            menuBuilder = j0Var.f342h;
                            if (menuBuilder != null) {
                                if (menuBuilder != null) {
                                    menuBuilder.removeMenuPresenter(j0Var.f343i);
                                }
                                j0Var.f342h = null;
                            }
                            if (z10) {
                                ((ActionBarOverlayLayout) i1Var).l(null, this.f390q);
                            }
                        } else {
                            j0Var.f348o = false;
                        }
                    }
                }
                j0Var.f342h.stopDispatchingItemsChanged();
                Bundle bundle = j0Var.f349p;
                if (bundle != null) {
                    j0Var.f342h.restoreActionViewStates(bundle);
                    j0Var.f349p = null;
                }
                if (!callback.onPreparePanel(0, j0Var.f341g, j0Var.f342h)) {
                    if (z10 && (i1Var3 = this.f389p) != null) {
                        ((ActionBarOverlayLayout) i1Var3).l(null, this.f390q);
                    }
                    j0Var.f342h.startDispatchingItemsChanged();
                    return false;
                }
                j0Var.f342h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                j0Var.f342h.startDispatchingItemsChanged();
            }
            j0Var.f344k = true;
            j0Var.f345l = false;
            this.K = j0Var;
            return true;
        }
        return false;
    }

    public final void D() {
        if (this.f397x) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void E() {
        OnBackInvokedCallback onBackInvokedCallback;
        boolean z10 = false;
        if (this.d0 != null && (v(0).f346m || this.f392s != null)) {
            z10 = true;
        }
        if (z10 && this.f381e0 == null) {
            this.f381e0 = c0.b(this.d0, this);
        } else {
            if (z10 || (onBackInvokedCallback = this.f381e0) == null) {
                return;
            }
            c0.c(this.d0, onBackInvokedCallback);
            this.f381e0 = null;
        }
    }

    @Override // androidx.appcompat.app.w
    public final void a() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f383i);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof l0) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // androidx.appcompat.app.w
    public final void c() {
        String strC;
        this.M = true;
        k(false);
        t();
        Object obj = this.f382h;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strC = w.d.c(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e10) {
                    throw new IllegalArgumentException(e10);
                }
            } catch (IllegalArgumentException unused) {
                strC = null;
            }
            if (strC != null) {
                w0 w0Var = this.f386m;
                if (w0Var == null) {
                    this.Z = true;
                } else if (!w0Var.f440h) {
                    w3 w3Var = (w3) w0Var.f437e;
                    int i7 = w3Var.f883b;
                    w0Var.f440h = true;
                    w3Var.a((i7 & (-5)) | 4);
                }
            }
            synchronized (w.f431f) {
                w.e(this);
                w.f430e.add(new WeakReference(this));
            }
        }
        this.P = new Configuration(this.f383i.getResources().getConfiguration());
        this.N = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // androidx.appcompat.app.w
    public final void d() {
        if (this.f382h instanceof Activity) {
            synchronized (w.f431f) {
                w.e(this);
            }
        }
        if (this.W) {
            this.j.getDecorView().removeCallbacks(this.Y);
        }
        this.O = true;
        if (this.Q != -100) {
            Object obj = this.f382h;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f375f0.put(this.f382h.getClass().getName(), Integer.valueOf(this.Q));
            } else {
                f375f0.remove(this.f382h.getClass().getName());
            }
        } else {
            f375f0.remove(this.f382h.getClass().getName());
        }
        e0 e0Var = this.U;
        if (e0Var != null) {
            e0Var.a();
        }
        e0 e0Var2 = this.V;
        if (e0Var2 != null) {
            e0Var2.a();
        }
    }

    @Override // androidx.appcompat.app.w
    public final boolean f(int i7) {
        if (i7 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i7 = 108;
        } else if (i7 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i7 = 109;
        }
        if (this.H && i7 == 108) {
            return false;
        }
        if (this.D && i7 == 1) {
            this.D = false;
        }
        if (i7 == 1) {
            D();
            this.H = true;
            return true;
        }
        if (i7 == 2) {
            D();
            this.B = true;
            return true;
        }
        if (i7 == 5) {
            D();
            this.C = true;
            return true;
        }
        if (i7 == 10) {
            D();
            this.F = true;
            return true;
        }
        if (i7 == 108) {
            D();
            this.D = true;
            return true;
        }
        if (i7 != 109) {
            return this.j.requestFeature(i7);
        }
        D();
        this.E = true;
        return true;
    }

    @Override // androidx.appcompat.app.w
    public final void g(int i7) {
        s();
        ViewGroup viewGroup = (ViewGroup) this.f398y.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f383i).inflate(i7, viewGroup);
        this.f384k.a(this.j.getCallback());
    }

    @Override // androidx.appcompat.app.w
    public final void h(View view) {
        s();
        ViewGroup viewGroup = (ViewGroup) this.f398y.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f384k.a(this.j.getCallback());
    }

    @Override // androidx.appcompat.app.w
    public final void i(View view, ViewGroup.LayoutParams layoutParams) {
        s();
        ViewGroup viewGroup = (ViewGroup) this.f398y.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f384k.a(this.j.getCallback());
    }

    @Override // androidx.appcompat.app.w
    public final void j(CharSequence charSequence) {
        this.f388o = charSequence;
        i1 i1Var = this.f389p;
        if (i1Var != null) {
            i1Var.setWindowTitle(charSequence);
            return;
        }
        w0 w0Var = this.f386m;
        if (w0Var == null) {
            TextView textView = this.f399z;
            if (textView != null) {
                textView.setText(charSequence);
                return;
            }
            return;
        }
        w3 w3Var = (w3) w0Var.f437e;
        if (w3Var.f887g) {
            return;
        }
        w3Var.f888h = charSequence;
        if ((w3Var.f883b & 8) != 0) {
            Toolbar toolbar = w3Var.f882a;
            toolbar.setTitle(charSequence);
            if (w3Var.f887g) {
                i0.o0.k(toolbar.getRootView(), charSequence);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0093  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean k(boolean z10) {
        int i7;
        boolean z11;
        if (this.O) {
            return false;
        }
        int i10 = this.Q;
        if (i10 == -100) {
            i10 = w.f428b;
        }
        Context context = this.f383i;
        Configuration configurationP = p(context, y(context, i10), null, false);
        boolean z12 = this.T;
        Object obj = this.f382h;
        boolean z13 = true;
        if (z12 || !(obj instanceof Activity)) {
            this.T = true;
            i7 = this.S;
        } else {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i7 = 0;
            } else {
                try {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj.getClass()), 269221888);
                    if (activityInfo != null) {
                        this.S = activityInfo.configChanges;
                    }
                } catch (PackageManager.NameNotFoundException e10) {
                    Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e10);
                    this.S = 0;
                }
                this.T = true;
                i7 = this.S;
            }
        }
        Configuration configuration = this.P;
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int i11 = configuration.uiMode & 48;
        int i12 = configurationP.uiMode & 48;
        b0.b(configuration);
        int i13 = i11 != i12 ? 512 : 0;
        if (((~i7) & i13) != 0 && z10 && this.M && ((f377h0 || this.N) && (obj instanceof Activity))) {
            Activity activity = (Activity) obj;
            if (activity.isChild()) {
                z11 = false;
            } else {
                activity.recreate();
                z11 = true;
            }
        } else {
            z11 = false;
        }
        if (z11 || i13 == 0) {
            z13 = z11;
        } else {
            boolean z14 = (i13 & i7) == i13;
            Resources resources = context.getResources();
            Configuration configuration2 = new Configuration(resources.getConfiguration());
            configuration2.uiMode = i12 | (resources.getConfiguration().uiMode & (-49));
            resources.updateConfiguration(configuration2, null);
            int i14 = this.R;
            if (i14 != 0) {
                context.setTheme(i14);
                context.getTheme().applyStyle(this.R, true);
            }
            if (z14 && (obj instanceof Activity)) {
                Activity activity2 = (Activity) obj;
                if (activity2 instanceof androidx.lifecycle.u) {
                    if (((androidx.lifecycle.w) ((androidx.lifecycle.u) activity2).getLifecycle()).d.compareTo(androidx.lifecycle.n.f1717c) >= 0) {
                        activity2.onConfigurationChanged(configuration2);
                    }
                } else if (this.N && !this.O) {
                    activity2.onConfigurationChanged(configuration2);
                }
            }
        }
        if (z13 && (obj instanceof AppCompatActivity) && (i13 & 512) != 0) {
        }
        if (i10 == 0) {
            u(context).m();
        } else {
            e0 e0Var = this.U;
            if (e0Var != null) {
                e0Var.a();
            }
        }
        if (i10 == 3) {
            if (this.V == null) {
                this.V = new e0(this, context);
            }
            this.V.m();
        } else {
            e0 e0Var2 = this.V;
            if (e0Var2 != null) {
                e0Var2.a();
            }
        }
        return z13;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    public final void l(Window window) {
        OnBackInvokedCallback onBackInvokedCallback;
        if (this.j != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof d0) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        d0 d0Var = new d0(this, callback);
        this.f384k = d0Var;
        window.setCallback(d0Var);
        l3 l3VarE = l3.e(this.f383i, null, f376g0);
        Drawable drawableC = l3VarE.c(0);
        if (drawableC != null) {
            window.setBackgroundDrawable(drawableC);
        }
        l3VarE.g();
        this.j = window;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.d0;
        if (onBackInvokedDispatcher == null) {
            if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.f381e0) != null) {
                c0.c(onBackInvokedDispatcher, onBackInvokedCallback);
                this.f381e0 = null;
            }
            Object obj = this.f382h;
            if (obj instanceof Activity) {
                Activity activity = (Activity) obj;
                if (activity.getWindow() != null) {
                    this.d0 = c0.a(activity);
                } else {
                    this.d0 = null;
                }
            } else {
                this.d0 = null;
            }
            E();
        }
    }

    public final void m(int i7, j0 j0Var, MenuBuilder menuBuilder) {
        if (menuBuilder == null) {
            if (j0Var == null && i7 >= 0) {
                j0[] j0VarArr = this.J;
                if (i7 < j0VarArr.length) {
                    j0Var = j0VarArr[i7];
                }
            }
            if (j0Var != null) {
                menuBuilder = j0Var.f342h;
            }
        }
        if ((j0Var == null || j0Var.f346m) && !this.O) {
            d0 d0Var = this.f384k;
            Window.Callback callback = this.j.getCallback();
            d0Var.getClass();
            try {
                d0Var.d = true;
                callback.onPanelClosed(i7, menuBuilder);
            } finally {
                d0Var.d = false;
            }
        }
    }

    public final void n(MenuBuilder menuBuilder) {
        if (this.I) {
            return;
        }
        this.I = true;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f389p;
        actionBarOverlayLayout.k();
        ((w3) actionBarOverlayLayout.f491e).f882a.dismissPopupMenus();
        Window.Callback callback = this.j.getCallback();
        if (callback != null && !this.O) {
            callback.onPanelClosed(108, menuBuilder);
        }
        this.I = false;
    }

    public final void o(j0 j0Var, boolean z10) {
        h0 h0Var;
        i1 i1Var;
        if (z10 && j0Var.f336a == 0 && (i1Var = this.f389p) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) i1Var;
            actionBarOverlayLayout.k();
            if (((w3) actionBarOverlayLayout.f491e).f882a.isOverflowMenuShowing()) {
                n(j0Var.f342h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.f383i.getSystemService("window");
        if (windowManager != null && j0Var.f346m && (h0Var = j0Var.f339e) != null) {
            windowManager.removeView(h0Var);
            if (z10) {
                m(j0Var.f336a, j0Var, null);
            }
        }
        j0Var.f344k = false;
        j0Var.f345l = false;
        j0Var.f346m = false;
        j0Var.f340f = null;
        j0Var.f347n = true;
        if (this.K == j0Var) {
            this.K = null;
        }
        if (j0Var.f336a == 0) {
            E();
        }
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        if (this.f380c0 == null) {
            int[] iArr = R$styleable.AppCompatTheme;
            Context context2 = this.f383i;
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            String string = typedArrayObtainStyledAttributes.getString(R$styleable.AppCompatTheme_viewInflaterClass);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.f380c0 = new q0();
            } else {
                try {
                    this.f380c0 = (q0) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f380c0 = new q0();
                }
            }
        }
        q0 q0Var = this.f380c0;
        int i7 = y3.f899a;
        return q0Var.createView(view, str, context, attributeSet, false, false, true, false);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002a  */
    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    public final boolean onMenuItemSelected(MenuBuilder menuBuilder, MenuItem menuItem) {
        j0 j0Var;
        Window.Callback callback = this.j.getCallback();
        if (callback != null && !this.O) {
            MenuBuilder rootMenu = menuBuilder.getRootMenu();
            j0[] j0VarArr = this.J;
            int length = j0VarArr != null ? j0VarArr.length : 0;
            for (int i7 = 0; i7 < length; i7++) {
                j0Var = j0VarArr[i7];
                if (j0Var != null && j0Var.f342h == rootMenu) {
                    if (j0Var != null) {
                        return callback.onMenuItemSelected(j0Var.f336a, menuItem);
                    }
                }
            }
            j0Var = null;
            if (j0Var != null) {
                return callback.onMenuItemSelected(j0Var.f336a, menuItem);
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0034, code lost:
    
        if (((androidx.appcompat.widget.w3) r6.f491e).f882a.isOverflowMenuShowPending() != false) goto L10;
     */
    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMenuModeChange(androidx.appcompat.view.menu.MenuBuilder r6) {
        /*
            r5 = this;
            androidx.appcompat.widget.i1 r6 = r5.f389p
            r0 = 1
            r1 = 0
            if (r6 == 0) goto Lb6
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = (androidx.appcompat.widget.ActionBarOverlayLayout) r6
            r6.k()
            androidx.appcompat.widget.j1 r6 = r6.f491e
            androidx.appcompat.widget.w3 r6 = (androidx.appcompat.widget.w3) r6
            androidx.appcompat.widget.Toolbar r6 = r6.f882a
            boolean r6 = r6.canShowOverflowMenu()
            if (r6 == 0) goto Lb6
            android.content.Context r6 = r5.f383i
            android.view.ViewConfiguration r6 = android.view.ViewConfiguration.get(r6)
            boolean r6 = r6.hasPermanentMenuKey()
            if (r6 == 0) goto L36
            androidx.appcompat.widget.i1 r6 = r5.f389p
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = (androidx.appcompat.widget.ActionBarOverlayLayout) r6
            r6.k()
            androidx.appcompat.widget.j1 r6 = r6.f491e
            androidx.appcompat.widget.w3 r6 = (androidx.appcompat.widget.w3) r6
            androidx.appcompat.widget.Toolbar r6 = r6.f882a
            boolean r6 = r6.isOverflowMenuShowPending()
            if (r6 == 0) goto Lb6
        L36:
            android.view.Window r6 = r5.j
            android.view.Window$Callback r6 = r6.getCallback()
            androidx.appcompat.widget.i1 r2 = r5.f389p
            androidx.appcompat.widget.ActionBarOverlayLayout r2 = (androidx.appcompat.widget.ActionBarOverlayLayout) r2
            r2.k()
            androidx.appcompat.widget.j1 r2 = r2.f491e
            androidx.appcompat.widget.w3 r2 = (androidx.appcompat.widget.w3) r2
            androidx.appcompat.widget.Toolbar r2 = r2.f882a
            boolean r2 = r2.isOverflowMenuShowing()
            r3 = 108(0x6c, float:1.51E-43)
            if (r2 == 0) goto L6f
            androidx.appcompat.widget.i1 r0 = r5.f389p
            androidx.appcompat.widget.ActionBarOverlayLayout r0 = (androidx.appcompat.widget.ActionBarOverlayLayout) r0
            r0.k()
            androidx.appcompat.widget.j1 r0 = r0.f491e
            androidx.appcompat.widget.w3 r0 = (androidx.appcompat.widget.w3) r0
            androidx.appcompat.widget.Toolbar r0 = r0.f882a
            r0.hideOverflowMenu()
            boolean r0 = r5.O
            if (r0 != 0) goto Lb5
            androidx.appcompat.app.j0 r5 = r5.v(r1)
            androidx.appcompat.view.menu.MenuBuilder r5 = r5.f342h
            r6.onPanelClosed(r3, r5)
            return
        L6f:
            if (r6 == 0) goto Lb5
            boolean r2 = r5.O
            if (r2 != 0) goto Lb5
            boolean r2 = r5.W
            if (r2 == 0) goto L8c
            int r2 = r5.X
            r0 = r0 & r2
            if (r0 == 0) goto L8c
            android.view.Window r0 = r5.j
            android.view.View r0 = r0.getDecorView()
            androidx.appcompat.app.x r2 = r5.Y
            r0.removeCallbacks(r2)
            r2.run()
        L8c:
            androidx.appcompat.app.j0 r0 = r5.v(r1)
            androidx.appcompat.view.menu.MenuBuilder r2 = r0.f342h
            if (r2 == 0) goto Lb5
            boolean r4 = r0.f348o
            if (r4 != 0) goto Lb5
            android.view.View r4 = r0.f341g
            boolean r1 = r6.onPreparePanel(r1, r4, r2)
            if (r1 == 0) goto Lb5
            androidx.appcompat.view.menu.MenuBuilder r0 = r0.f342h
            r6.onMenuOpened(r3, r0)
            androidx.appcompat.widget.i1 r5 = r5.f389p
            androidx.appcompat.widget.ActionBarOverlayLayout r5 = (androidx.appcompat.widget.ActionBarOverlayLayout) r5
            r5.k()
            androidx.appcompat.widget.j1 r5 = r5.f491e
            androidx.appcompat.widget.w3 r5 = (androidx.appcompat.widget.w3) r5
            androidx.appcompat.widget.Toolbar r5 = r5.f882a
            r5.showOverflowMenu()
        Lb5:
            return
        Lb6:
            androidx.appcompat.app.j0 r6 = r5.v(r1)
            r6.f347n = r0
            r5.o(r6, r1)
            r0 = 0
            r5.A(r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.l0.onMenuModeChange(androidx.appcompat.view.menu.MenuBuilder):void");
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0039  */
    /* JADX WARN: Code duplicated, block: B:21:0x0044 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x007f  */
    /* JADX WARN: Code duplicated, block: B:56:0x00db  */
    /* JADX WARN: Code duplicated, block: B:58:0x00df  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:72:0x0103  */
    /* JADX WARN: Code duplicated, block: B:74:0x0111  */
    /* JADX WARN: Code duplicated, block: B:76:0x0115  */
    /* JADX WARN: Code duplicated, block: B:78:0x011d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0124 A[RETURN] */
    public final boolean q(KeyEvent keyEvent) {
        int keyCode;
        j0 j0VarV;
        i1 i1Var;
        Context context;
        boolean z10;
        boolean zHideOverflowMenu;
        boolean zC;
        AudioManager audioManager;
        ActionBarOverlayLayout actionBarOverlayLayout;
        j0 j0VarV2;
        Object obj = this.f382h;
        if (((obj instanceof i0.h) || (obj instanceof n0)) && this.j.getDecorView() != null) {
            WeakHashMap weakHashMap = i0.o0.f6329a;
        }
        if (keyEvent.getKeyCode() == 82) {
            d0 d0Var = this.f384k;
            Window.Callback callback = this.j.getCallback();
            d0Var.getClass();
            try {
                d0Var.f290c = true;
                boolean zDispatchKeyEvent = callback.dispatchKeyEvent(keyEvent);
                d0Var.f290c = false;
                if (!zDispatchKeyEvent) {
                    keyCode = keyEvent.getKeyCode();
                    if (keyEvent.getAction() == 0) {
                        if (keyCode != 4) {
                            this.L = (keyEvent.getFlags() & 128) != 0;
                            return false;
                        }
                        if (keyCode == 82) {
                            if (keyEvent.getRepeatCount() == 0) {
                                j0VarV2 = v(0);
                                if (!j0VarV2.f346m) {
                                    C(j0VarV2, keyEvent);
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                    if (keyCode != 4) {
                        if (keyCode == 82) {
                            if (this.f392s == null) {
                                j0VarV = v(0);
                                i1Var = this.f389p;
                                context = this.f383i;
                                if (i1Var != null) {
                                    actionBarOverlayLayout = (ActionBarOverlayLayout) i1Var;
                                    actionBarOverlayLayout.k();
                                    if (((w3) actionBarOverlayLayout.f491e).f882a.canShowOverflowMenu() || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                        z10 = j0VarV.f346m;
                                        if (!z10 || j0VarV.f345l) {
                                            o(j0VarV, true);
                                            zHideOverflowMenu = z10;
                                        } else if (j0VarV.f344k) {
                                            if (j0VarV.f348o) {
                                                j0VarV.f344k = false;
                                                zC = C(j0VarV, keyEvent);
                                            } else {
                                                zC = true;
                                            }
                                            if (zC) {
                                                A(j0VarV, keyEvent);
                                                zHideOverflowMenu = true;
                                            } else {
                                                zHideOverflowMenu = false;
                                            }
                                        } else {
                                            zHideOverflowMenu = false;
                                        }
                                    } else {
                                        ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) this.f389p;
                                        actionBarOverlayLayout2.k();
                                        if (((w3) actionBarOverlayLayout2.f491e).f882a.isOverflowMenuShowing()) {
                                            ActionBarOverlayLayout actionBarOverlayLayout3 = (ActionBarOverlayLayout) this.f389p;
                                            actionBarOverlayLayout3.k();
                                            zHideOverflowMenu = ((w3) actionBarOverlayLayout3.f491e).f882a.hideOverflowMenu();
                                        } else if (this.O || !C(j0VarV, keyEvent)) {
                                            zHideOverflowMenu = false;
                                        } else {
                                            ActionBarOverlayLayout actionBarOverlayLayout4 = (ActionBarOverlayLayout) this.f389p;
                                            actionBarOverlayLayout4.k();
                                            zHideOverflowMenu = ((w3) actionBarOverlayLayout4.f491e).f882a.showOverflowMenu();
                                        }
                                    }
                                } else {
                                    z10 = j0VarV.f346m;
                                    if (z10) {
                                        o(j0VarV, true);
                                        zHideOverflowMenu = z10;
                                    } else {
                                        o(j0VarV, true);
                                        zHideOverflowMenu = z10;
                                    }
                                }
                                if (zHideOverflowMenu) {
                                    audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                                    if (audioManager != null) {
                                        audioManager.playSoundEffect(0);
                                        return true;
                                    }
                                    Log.w("AppCompatDelegate", "Couldn't get audio manager");
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                    if (z()) {
                        return false;
                    }
                }
            } catch (Throwable th) {
                d0Var.f290c = false;
                throw th;
            }
        } else {
            keyCode = keyEvent.getKeyCode();
            if (keyEvent.getAction() == 0) {
                if (keyCode != 4) {
                    this.L = (keyEvent.getFlags() & 128) != 0;
                    return false;
                }
                if (keyCode == 82) {
                    if (keyEvent.getRepeatCount() == 0) {
                        j0VarV2 = v(0);
                        if (!j0VarV2.f346m) {
                            C(j0VarV2, keyEvent);
                            return true;
                        }
                    }
                }
                return false;
            }
            if (keyCode != 4) {
                if (keyCode == 82) {
                    if (this.f392s == null) {
                        j0VarV = v(0);
                        i1Var = this.f389p;
                        context = this.f383i;
                        if (i1Var != null) {
                            actionBarOverlayLayout = (ActionBarOverlayLayout) i1Var;
                            actionBarOverlayLayout.k();
                            if (((w3) actionBarOverlayLayout.f491e).f882a.canShowOverflowMenu()) {
                                z10 = j0VarV.f346m;
                                if (z10) {
                                    o(j0VarV, true);
                                    zHideOverflowMenu = z10;
                                } else {
                                    o(j0VarV, true);
                                    zHideOverflowMenu = z10;
                                }
                            } else {
                                z10 = j0VarV.f346m;
                                if (z10) {
                                    o(j0VarV, true);
                                    zHideOverflowMenu = z10;
                                } else {
                                    o(j0VarV, true);
                                    zHideOverflowMenu = z10;
                                }
                            }
                        } else {
                            z10 = j0VarV.f346m;
                            if (z10) {
                                o(j0VarV, true);
                                zHideOverflowMenu = z10;
                            } else {
                                o(j0VarV, true);
                                zHideOverflowMenu = z10;
                            }
                        }
                        if (zHideOverflowMenu) {
                            audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                            if (audioManager != null) {
                                audioManager.playSoundEffect(0);
                                return true;
                            }
                            Log.w("AppCompatDelegate", "Couldn't get audio manager");
                            return true;
                        }
                    }
                }
                return false;
            }
            if (z()) {
                return false;
            }
        }
        return true;
    }

    public final void r(int i7) {
        j0 j0VarV = v(i7);
        if (j0VarV.f342h != null) {
            Bundle bundle = new Bundle();
            j0VarV.f342h.saveActionViewStates(bundle);
            if (bundle.size() > 0) {
                j0VarV.f349p = bundle;
            }
            j0VarV.f342h.stopDispatchingItemsChanged();
            j0VarV.f342h.clear();
        }
        j0VarV.f348o = true;
        j0VarV.f347n = true;
        if ((i7 == 108 || i7 == 0) && this.f389p != null) {
            j0 j0VarV2 = v(0);
            j0VarV2.f344k = false;
            C(j0VarV2, null);
        }
    }

    public final void s() {
        ViewGroup viewGroup;
        if (this.f397x) {
            return;
        }
        int[] iArr = R$styleable.AppCompatTheme;
        Context context = this.f383i;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        int i7 = R$styleable.AppCompatTheme_windowActionBar;
        if (!typedArrayObtainStyledAttributes.hasValue(i7)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowNoTitle, false)) {
            f(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(i7, false)) {
            f(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowActionBarOverlay, false)) {
            f(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowActionModeOverlay, false)) {
            f(10);
        }
        this.G = typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_android_windowIsFloating, false);
        typedArrayObtainStyledAttributes.recycle();
        t();
        this.j.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.H) {
            viewGroup = this.F ? (ViewGroup) layoutInflaterFrom.inflate(R$layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(R$layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.G) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(R$layout.abc_dialog_title_material, (ViewGroup) null);
            this.E = false;
            this.D = false;
        } else if (this.D) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R$attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new g.d(context, typedValue.resourceId) : context).inflate(R$layout.abc_screen_toolbar, (ViewGroup) null);
            i1 i1Var = (i1) viewGroup.findViewById(R$id.decor_content_parent);
            this.f389p = i1Var;
            i1Var.setWindowCallback(this.j.getCallback());
            if (this.E) {
                ((ActionBarOverlayLayout) this.f389p).h(109);
            }
            if (this.B) {
                ((ActionBarOverlayLayout) this.f389p).h(2);
            }
            if (this.C) {
                ((ActionBarOverlayLayout) this.f389p).h(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.D + ", windowActionBarOverlay: " + this.E + ", android:windowIsFloating: " + this.G + ", windowActionModeOverlay: " + this.F + ", windowNoTitle: " + this.H + " }");
        }
        r7.c cVar = new r7.c(this);
        WeakHashMap weakHashMap = i0.o0.f6329a;
        i0.f0.u(viewGroup, cVar);
        if (this.f389p == null) {
            this.f399z = (TextView) viewGroup.findViewById(R$id.title);
        }
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, null);
        } catch (IllegalAccessException e10) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e10);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e11) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e11);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(R$id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.j.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.j.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new r8.n0(this));
        this.f398y = viewGroup;
        Object obj = this.f382h;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.f388o;
        if (!TextUtils.isEmpty(title)) {
            i1 i1Var2 = this.f389p;
            if (i1Var2 != null) {
                i1Var2.setWindowTitle(title);
            } else {
                w0 w0Var = this.f386m;
                if (w0Var != null) {
                    w3 w3Var = (w3) w0Var.f437e;
                    if (!w3Var.f887g) {
                        w3Var.f888h = title;
                        if ((w3Var.f883b & 8) != 0) {
                            Toolbar toolbar = w3Var.f882a;
                            toolbar.setTitle(title);
                            if (w3Var.f887g) {
                                i0.o0.k(toolbar.getRootView(), title);
                            }
                        }
                    }
                } else {
                    TextView textView = this.f399z;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.f398y.findViewById(R.id.content);
        View decorView = this.j.getDecorView();
        contentFrameLayout2.f569g.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(R$styleable.AppCompatTheme);
        typedArrayObtainStyledAttributes2.getValue(R$styleable.AppCompatTheme_windowMinWidthMajor, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(R$styleable.AppCompatTheme_windowMinWidthMinor, contentFrameLayout2.getMinWidthMinor());
        int i10 = R$styleable.AppCompatTheme_windowFixedWidthMajor;
        if (typedArrayObtainStyledAttributes2.hasValue(i10)) {
            typedArrayObtainStyledAttributes2.getValue(i10, contentFrameLayout2.getFixedWidthMajor());
        }
        int i11 = R$styleable.AppCompatTheme_windowFixedWidthMinor;
        if (typedArrayObtainStyledAttributes2.hasValue(i11)) {
            typedArrayObtainStyledAttributes2.getValue(i11, contentFrameLayout2.getFixedWidthMinor());
        }
        int i12 = R$styleable.AppCompatTheme_windowFixedHeightMajor;
        if (typedArrayObtainStyledAttributes2.hasValue(i12)) {
            typedArrayObtainStyledAttributes2.getValue(i12, contentFrameLayout2.getFixedHeightMajor());
        }
        int i13 = R$styleable.AppCompatTheme_windowFixedHeightMinor;
        if (typedArrayObtainStyledAttributes2.hasValue(i13)) {
            typedArrayObtainStyledAttributes2.getValue(i13, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.f397x = true;
        j0 j0VarV = v(0);
        if (this.O || j0VarV.f342h != null) {
            return;
        }
        x(108);
    }

    public final void t() {
        if (this.j == null) {
            Object obj = this.f382h;
            if (obj instanceof Activity) {
                l(((Activity) obj).getWindow());
            }
        }
        if (this.j == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public final g0 u(Context context) {
        if (this.U == null) {
            if (t8.a.f9422f == null) {
                Context applicationContext = context.getApplicationContext();
                t8.a.f9422f = new t8.a(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.U = new e0(this, t8.a.f9422f);
        }
        return this.U;
    }

    public final j0 v(int i7) {
        j0[] j0VarArr = this.J;
        if (j0VarArr == null || j0VarArr.length <= i7) {
            j0[] j0VarArr2 = new j0[i7 + 1];
            if (j0VarArr != null) {
                System.arraycopy(j0VarArr, 0, j0VarArr2, 0, j0VarArr.length);
            }
            this.J = j0VarArr2;
            j0VarArr = j0VarArr2;
        }
        j0 j0Var = j0VarArr[i7];
        if (j0Var != null) {
            return j0Var;
        }
        j0 j0Var2 = new j0();
        j0Var2.f336a = i7;
        j0Var2.f347n = false;
        j0VarArr[i7] = j0Var2;
        return j0Var2;
    }

    public final void w() {
        s();
        if (this.D && this.f386m == null) {
            Object obj = this.f382h;
            if (obj instanceof Activity) {
                this.f386m = new w0((Activity) obj, this.E);
            } else if (obj instanceof Dialog) {
                this.f386m = new w0((Dialog) obj);
            }
            w0 w0Var = this.f386m;
            if (w0Var != null) {
                boolean z10 = this.Z;
                if (w0Var.f440h) {
                    return;
                }
                int i7 = z10 ? 4 : 0;
                w3 w3Var = (w3) w0Var.f437e;
                int i10 = w3Var.f883b;
                w0Var.f440h = true;
                w3Var.a((i7 & 4) | (i10 & (-5)));
            }
        }
    }

    public final void x(int i7) {
        this.X = (1 << i7) | this.X;
        if (this.W) {
            return;
        }
        View decorView = this.j.getDecorView();
        x xVar = this.Y;
        WeakHashMap weakHashMap = i0.o0.f6329a;
        decorView.postOnAnimation(xVar);
        this.W = true;
    }

    public final int y(Context context, int i7) {
        if (i7 != -100) {
            if (i7 != -1) {
                if (i7 != 0) {
                    if (i7 != 1 && i7 != 2) {
                        if (i7 != 3) {
                            throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                        }
                        if (this.V == null) {
                            this.V = new e0(this, context);
                        }
                        return this.V.c();
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return u(context).c();
                }
            }
            return i7;
        }
        return -1;
    }

    public final boolean z() {
        j1 j1Var;
        boolean z10 = this.L;
        this.L = false;
        j0 j0VarV = v(0);
        if (j0VarV.f346m) {
            if (!z10) {
                o(j0VarV, true);
            }
            return true;
        }
        g.b bVar = this.f392s;
        if (bVar != null) {
            bVar.a();
            return true;
        }
        w();
        w0 w0Var = this.f386m;
        if (w0Var == null || (j1Var = w0Var.f437e) == null || !((w3) j1Var).f882a.hasExpandedActionView()) {
            return false;
        }
        ((w3) w0Var.f437e).f882a.collapseActionView();
        return true;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
