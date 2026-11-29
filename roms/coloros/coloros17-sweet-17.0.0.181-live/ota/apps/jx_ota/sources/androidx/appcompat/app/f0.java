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
import androidx.appcompat.widget.a4;
import androidx.appcompat.widget.c4;
import androidx.appcompat.widget.i1;
import androidx.appcompat.widget.n3;
import androidx.appcompat.widget.y3;
import androidx.core.view.z0;
import androidx.lifecycle.Lifecycle$State;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends q implements MenuBuilder.Callback, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final k.j f425l0 = new k.j();
    public static final int[] m0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final boolean f426n0 = !"robolectric".equals(Build.FINGERPRINT);

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final boolean f427o0 = true;
    public PopupWindow A;
    public r B;
    public boolean D;
    public ViewGroup E;
    public TextView F;
    public View G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public d0[] P;
    public d0 Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public Configuration V;
    public final int W;
    public int X;
    public int Y;
    public boolean Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public y f428a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public y f429b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f430c0;
    public int d0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f432f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public Rect f433g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f434h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public Rect f435h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Context f436i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public j0 f437i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Window f438j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public OnBackInvokedDispatcher f439j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public OnBackInvokedCallback f440k0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public x f441p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Object f442r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public o9.e f443s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public g.i f444t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public CharSequence f445u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public i1 f446v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public t f447w;
    public e0 x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public g.a f448y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ActionBarContextView f449z;
    public z0 C = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final r f431e0 = new r(this, 0);

    public f0(Context context, Window window, m mVar, Object obj) {
        AppCompatActivity appCompatActivity;
        this.W = -100;
        this.f436i = context;
        this.f434h = obj;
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
                this.W = ((f0) appCompatActivity.j0()).W;
            }
        }
        if (this.W == -100) {
            k.j jVar = f425l0;
            Integer num = (Integer) jVar.getOrDefault(this.f434h.getClass().getName(), null);
            if (num != null) {
                this.W = num.intValue();
                jVar.remove(this.f434h.getClass().getName());
            }
        }
        if (window != null) {
            m(window);
        }
        androidx.appcompat.widget.d0.d();
    }

    public static Configuration q(Context context, int i9, Configuration configuration, boolean z10) {
        int i10;
        if (i9 == 1) {
            i10 = 16;
        } else if (i9 != 2) {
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

    public final boolean A() {
        boolean z10 = this.R;
        this.R = false;
        d0 d0VarW = w(0);
        if (d0VarW.f395m) {
            if (!z10) {
                p(d0VarW, true);
            }
            return true;
        }
        g.a aVar = this.f448y;
        if (aVar != null) {
            aVar.a();
            return true;
        }
        x();
        o9.e eVar = this.f443s;
        return eVar != null && eVar.k();
    }

    /* JADX WARN: Code duplicated, block: B:91:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    public final void B(d0 d0Var, KeyEvent keyEvent) {
        int i9;
        ViewGroup.LayoutParams layoutParams;
        if (d0Var.f395m || this.U) {
            return;
        }
        int i10 = d0Var.f385a;
        Context context = this.f436i;
        if (i10 == 0 && (context.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.f438j.getCallback();
        if (callback != null && !callback.onMenuOpened(i10, d0Var.f390h)) {
            p(d0Var, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null && D(d0Var, keyEvent)) {
            b0 b0Var = d0Var.f387e;
            if (b0Var != null && !d0Var.f396n) {
                View view = d0Var.f389g;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i9 = -1;
                }
                d0Var.f394l = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i9, -2, 0, 0, 1002, 8519680, -3);
                layoutParams2.gravity = d0Var.c;
                layoutParams2.windowAnimations = d0Var.d;
                windowManager.addView(d0Var.f387e, layoutParams2);
                d0Var.f395m = true;
                if (i10 == 0) {
                    F();
                }
            }
            if (b0Var == null) {
                x();
                o9.e eVar = this.f443s;
                Context contextV = eVar != null ? eVar.v() : null;
                if (contextV != null) {
                    context = contextV;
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
                d0Var.f392j = dVar;
                TypedArray typedArrayObtainStyledAttributes = dVar.obtainStyledAttributes(R$styleable.AppCompatTheme);
                d0Var.f386b = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AppCompatTheme_panelBackground, 0);
                d0Var.d = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AppCompatTheme_android_windowAnimationStyle, 0);
                typedArrayObtainStyledAttributes.recycle();
                d0Var.f387e = new b0(this, d0Var.f392j);
                d0Var.c = 81;
            } else if (d0Var.f396n && b0Var.getChildCount() > 0) {
                d0Var.f387e.removeAllViews();
            }
            View view2 = d0Var.f389g;
            if (view2 == null) {
                if (d0Var.f390h != null) {
                    if (this.x == null) {
                        this.x = new e0(this);
                    }
                    e0 e0Var = this.x;
                    if (d0Var.f391i == null) {
                        ListMenuPresenter listMenuPresenter = new ListMenuPresenter(d0Var.f392j, R$layout.abc_list_menu_item_layout);
                        d0Var.f391i = listMenuPresenter;
                        listMenuPresenter.setCallback(e0Var);
                        d0Var.f390h.addMenuPresenter(d0Var.f391i);
                    }
                    View view3 = (View) d0Var.f391i.getMenuView(d0Var.f387e);
                    d0Var.f388f = view3;
                    if (view3 != null) {
                    }
                }
                d0Var.f396n = true;
                return;
            }
            d0Var.f388f = view2;
            if (d0Var.f388f != null && (d0Var.f389g != null || d0Var.f391i.getAdapter().getCount() > 0)) {
                ViewGroup.LayoutParams layoutParams3 = d0Var.f388f.getLayoutParams();
                if (layoutParams3 == null) {
                    layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
                }
                d0Var.f387e.setBackgroundResource(d0Var.f386b);
                ViewParent parent = d0Var.f388f.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(d0Var.f388f);
                }
                d0Var.f387e.addView(d0Var.f388f, layoutParams3);
                if (!d0Var.f388f.hasFocus()) {
                    d0Var.f388f.requestFocus();
                }
            }
            d0Var.f396n = true;
            return;
            i9 = -2;
            d0Var.f394l = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i9, -2, 0, 0, 1002, 8519680, -3);
            layoutParams4.gravity = d0Var.c;
            layoutParams4.windowAnimations = d0Var.d;
            windowManager.addView(d0Var.f387e, layoutParams4);
            d0Var.f395m = true;
            if (i10 == 0) {
                F();
            }
        }
    }

    public final boolean C(d0 d0Var, int i9, KeyEvent keyEvent) {
        MenuBuilder menuBuilder;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((d0Var.f393k || D(d0Var, keyEvent)) && (menuBuilder = d0Var.f390h) != null) {
            return menuBuilder.performShortcut(i9, keyEvent, 1);
        }
        return false;
    }

    public final boolean D(d0 d0Var, KeyEvent keyEvent) {
        i1 i1Var;
        i1 i1Var2;
        Resources.Theme themeNewTheme;
        i1 i1Var3;
        i1 i1Var4;
        if (this.U) {
            return false;
        }
        if (d0Var.f393k) {
            return true;
        }
        d0 d0Var2 = this.Q;
        if (d0Var2 != null && d0Var2 != d0Var) {
            p(d0Var2, false);
        }
        Window.Callback callback = this.f438j.getCallback();
        int i9 = d0Var.f385a;
        if (callback != null) {
            d0Var.f389g = callback.onCreatePanelView(i9);
        }
        boolean z10 = i9 == 0 || i9 == 108;
        if (z10 && (i1Var4 = this.f446v) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) i1Var4;
            actionBarOverlayLayout.k();
            ((y3) actionBarOverlayLayout.f570e).f908l = true;
        }
        if (d0Var.f389g == null && (!z10 || !(this.f443s instanceof q0))) {
            MenuBuilder menuBuilder = d0Var.f390h;
            if (menuBuilder == null || d0Var.f397o) {
                if (menuBuilder == null) {
                    Context context = this.f436i;
                    if ((i9 == 0 || i9 == 108) && this.f446v != null) {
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
                    MenuBuilder menuBuilder2 = new MenuBuilder(context);
                    menuBuilder2.setCallback(this);
                    MenuBuilder menuBuilder3 = d0Var.f390h;
                    if (menuBuilder2 != menuBuilder3) {
                        if (menuBuilder3 != null) {
                            menuBuilder3.removeMenuPresenter(d0Var.f391i);
                        }
                        d0Var.f390h = menuBuilder2;
                        ListMenuPresenter listMenuPresenter = d0Var.f391i;
                        if (listMenuPresenter != null) {
                            menuBuilder2.addMenuPresenter(listMenuPresenter);
                        }
                    }
                    if (d0Var.f390h == null) {
                        return false;
                    }
                }
                if (z10 && (i1Var2 = this.f446v) != null) {
                    if (this.f447w == null) {
                        this.f447w = new t(this);
                    }
                    ((ActionBarOverlayLayout) i1Var2).l(d0Var.f390h, this.f447w);
                }
                d0Var.f390h.stopDispatchingItemsChanged();
                if (!callback.onCreatePanelMenu(i9, d0Var.f390h)) {
                    MenuBuilder menuBuilder4 = d0Var.f390h;
                    if (menuBuilder4 != null) {
                        if (menuBuilder4 != null) {
                            menuBuilder4.removeMenuPresenter(d0Var.f391i);
                        }
                        d0Var.f390h = null;
                    }
                    if (z10 && (i1Var = this.f446v) != null) {
                        ((ActionBarOverlayLayout) i1Var).l(null, this.f447w);
                    }
                    return false;
                }
                d0Var.f397o = false;
            }
            d0Var.f390h.stopDispatchingItemsChanged();
            Bundle bundle = d0Var.f398p;
            if (bundle != null) {
                d0Var.f390h.restoreActionViewStates(bundle);
                d0Var.f398p = null;
            }
            if (!callback.onPreparePanel(0, d0Var.f389g, d0Var.f390h)) {
                if (z10 && (i1Var3 = this.f446v) != null) {
                    ((ActionBarOverlayLayout) i1Var3).l(null, this.f447w);
                }
                d0Var.f390h.startDispatchingItemsChanged();
                return false;
            }
            d0Var.f390h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
            d0Var.f390h.startDispatchingItemsChanged();
        }
        d0Var.f393k = true;
        d0Var.f394l = false;
        this.Q = d0Var;
        return true;
    }

    public final void E() {
        if (this.D) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void F() {
        OnBackInvokedCallback onBackInvokedCallback;
        boolean z10 = false;
        if (this.f439j0 != null && (w(0).f395m || this.f448y != null)) {
            z10 = true;
        }
        if (z10 && this.f440k0 == null) {
            this.f440k0 = w.b(this.f439j0, this);
        } else {
            if (z10 || (onBackInvokedCallback = this.f440k0) == null) {
                return;
            }
            w.c(this.f439j0, onBackInvokedCallback);
        }
    }

    @Override // androidx.appcompat.app.q
    public final void a() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f436i);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof f0) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // androidx.appcompat.app.q
    public final void b() {
        if (this.f443s != null) {
            x();
            if (this.f443s.y()) {
                return;
            }
            y(0);
        }
    }

    @Override // androidx.appcompat.app.q
    public final void d() {
        String strF;
        this.S = true;
        l(false);
        u();
        Object obj = this.f434h;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strF = u4.d.F(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e3) {
                    throw new IllegalArgumentException(e3);
                }
            } catch (IllegalArgumentException unused) {
                strF = null;
            }
            if (strF != null) {
                o9.e eVar = this.f443s;
                if (eVar == null) {
                    this.f432f0 = true;
                } else {
                    eVar.b0(true);
                }
            }
            synchronized (q.f496f) {
                q.f(this);
                q.f495e.add(new WeakReference(this));
            }
        }
        this.V = new Configuration(this.f436i.getResources().getConfiguration());
        this.T = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // androidx.appcompat.app.q
    public final void e() {
        if (this.f434h instanceof Activity) {
            synchronized (q.f496f) {
                q.f(this);
            }
        }
        if (this.f430c0) {
            this.f438j.getDecorView().removeCallbacks(this.f431e0);
        }
        this.U = true;
        if (this.W != -100) {
            Object obj = this.f434h;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f425l0.put(this.f434h.getClass().getName(), Integer.valueOf(this.W));
            } else {
                f425l0.remove(this.f434h.getClass().getName());
            }
        } else {
            f425l0.remove(this.f434h.getClass().getName());
        }
        o9.e eVar = this.f443s;
        if (eVar != null) {
            eVar.H();
        }
        y yVar = this.f428a0;
        if (yVar != null) {
            yVar.a();
        }
        y yVar2 = this.f429b0;
        if (yVar2 != null) {
            yVar2.a();
        }
    }

    @Override // androidx.appcompat.app.q
    public final boolean g(int i9) {
        if (i9 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i9 = 108;
        } else if (i9 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i9 = 109;
        }
        if (this.N && i9 == 108) {
            return false;
        }
        if (this.J && i9 == 1) {
            this.J = false;
        }
        if (i9 == 1) {
            E();
            this.N = true;
            return true;
        }
        if (i9 == 2) {
            E();
            this.H = true;
            return true;
        }
        if (i9 == 5) {
            E();
            this.I = true;
            return true;
        }
        if (i9 == 10) {
            E();
            this.L = true;
            return true;
        }
        if (i9 == 108) {
            E();
            this.J = true;
            return true;
        }
        if (i9 != 109) {
            return this.f438j.requestFeature(i9);
        }
        E();
        this.K = true;
        return true;
    }

    @Override // androidx.appcompat.app.q
    public final void h(int i9) {
        t();
        ViewGroup viewGroup = (ViewGroup) this.E.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f436i).inflate(i9, viewGroup);
        this.f441p.a(this.f438j.getCallback());
    }

    @Override // androidx.appcompat.app.q
    public final void i(View view) {
        t();
        ViewGroup viewGroup = (ViewGroup) this.E.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f441p.a(this.f438j.getCallback());
    }

    @Override // androidx.appcompat.app.q
    public final void j(View view, ViewGroup.LayoutParams layoutParams) {
        t();
        ViewGroup viewGroup = (ViewGroup) this.E.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f441p.a(this.f438j.getCallback());
    }

    @Override // androidx.appcompat.app.q
    public final void k(CharSequence charSequence) {
        this.f445u = charSequence;
        i1 i1Var = this.f446v;
        if (i1Var != null) {
            i1Var.setWindowTitle(charSequence);
            return;
        }
        o9.e eVar = this.f443s;
        if (eVar != null) {
            eVar.h0(charSequence);
            return;
        }
        TextView textView = this.F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0093  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean l(boolean z10) {
        int i9;
        boolean z11;
        if (this.U) {
            return false;
        }
        int i10 = this.W;
        if (i10 == -100) {
            i10 = q.f494b;
        }
        Context context = this.f436i;
        Configuration configurationQ = q(context, z(i10, context), null, false);
        boolean z12 = this.Z;
        Object obj = this.f434h;
        boolean z13 = true;
        if (z12 || !(obj instanceof Activity)) {
            this.Z = true;
            i9 = this.Y;
        } else {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i9 = 0;
            } else {
                try {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj.getClass()), 269221888);
                    if (activityInfo != null) {
                        this.Y = activityInfo.configChanges;
                    }
                } catch (PackageManager.NameNotFoundException e3) {
                    Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e3);
                    this.Y = 0;
                }
                this.Z = true;
                i9 = this.Y;
            }
        }
        Configuration configuration = this.V;
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int i11 = configuration.uiMode & 48;
        int i12 = configurationQ.uiMode & 48;
        u.b(configuration);
        int i13 = i11 != i12 ? 512 : 0;
        if (((~i9) & i13) != 0 && z10 && this.S && ((f426n0 || this.T) && (obj instanceof Activity))) {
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
            boolean z14 = (i13 & i9) == i13;
            Resources resources = context.getResources();
            Configuration configuration2 = new Configuration(resources.getConfiguration());
            configuration2.uiMode = i12 | (resources.getConfiguration().uiMode & (-49));
            resources.updateConfiguration(configuration2, null);
            int i14 = this.X;
            if (i14 != 0) {
                context.setTheme(i14);
                context.getTheme().applyStyle(this.X, true);
            }
            if (z14 && (obj instanceof Activity)) {
                Activity activity2 = (Activity) obj;
                if (activity2 instanceof androidx.lifecycle.y) {
                    if (((androidx.lifecycle.b0) ((androidx.lifecycle.y) activity2).getLifecycle()).c.isAtLeast(Lifecycle$State.CREATED)) {
                        activity2.onConfigurationChanged(configuration2);
                    }
                } else if (this.T && !this.U) {
                    activity2.onConfigurationChanged(configuration2);
                }
            }
        }
        if (z13 && (obj instanceof AppCompatActivity) && (i13 & 512) != 0) {
        }
        if (i10 == 0) {
            v(context).m();
        } else {
            y yVar = this.f428a0;
            if (yVar != null) {
                yVar.a();
            }
        }
        if (i10 == 3) {
            if (this.f429b0 == null) {
                this.f429b0 = new y(this, context);
            }
            this.f429b0.m();
        } else {
            y yVar2 = this.f429b0;
            if (yVar2 != null) {
                yVar2.a();
            }
        }
        return z13;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    public final void m(Window window) {
        OnBackInvokedCallback onBackInvokedCallback;
        if (this.f438j != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof x) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        x xVar = new x(this, callback);
        this.f441p = xVar;
        window.setCallback(xVar);
        n3 n3VarE = n3.e(this.f436i, null, m0);
        Drawable drawableC = n3VarE.c(0);
        if (drawableC != null) {
            window.setBackgroundDrawable(drawableC);
        }
        n3VarE.g();
        this.f438j = window;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f439j0;
        if (onBackInvokedDispatcher == null) {
            if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.f440k0) != null) {
                w.c(onBackInvokedDispatcher, onBackInvokedCallback);
                this.f440k0 = null;
            }
            Object obj = this.f434h;
            if (obj instanceof Activity) {
                Activity activity = (Activity) obj;
                if (activity.getWindow() != null) {
                    this.f439j0 = w.a(activity);
                } else {
                    this.f439j0 = null;
                }
            } else {
                this.f439j0 = null;
            }
            F();
        }
    }

    public final void n(int i9, d0 d0Var, MenuBuilder menuBuilder) {
        if (menuBuilder == null) {
            if (d0Var == null && i9 >= 0) {
                d0[] d0VarArr = this.P;
                if (i9 < d0VarArr.length) {
                    d0Var = d0VarArr[i9];
                }
            }
            if (d0Var != null) {
                menuBuilder = d0Var.f390h;
            }
        }
        if ((d0Var == null || d0Var.f395m) && !this.U) {
            x xVar = this.f441p;
            Window.Callback callback = this.f438j.getCallback();
            xVar.getClass();
            try {
                xVar.f536e = true;
                callback.onPanelClosed(i9, menuBuilder);
            } finally {
                xVar.f536e = false;
            }
        }
    }

    public final void o(MenuBuilder menuBuilder) {
        if (this.O) {
            return;
        }
        this.O = true;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f446v;
        actionBarOverlayLayout.k();
        ((y3) actionBarOverlayLayout.f570e).f899a.dismissPopupMenus();
        Window.Callback callback = this.f438j.getCallback();
        if (callback != null && !this.U) {
            callback.onPanelClosed(108, menuBuilder);
        }
        this.O = false;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        if (this.f437i0 == null) {
            int[] iArr = R$styleable.AppCompatTheme;
            Context context2 = this.f436i;
            String string = context2.obtainStyledAttributes(iArr).getString(R$styleable.AppCompatTheme_viewInflaterClass);
            if (string == null) {
                this.f437i0 = new j0();
            } else {
                try {
                    this.f437i0 = (j0) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f437i0 = new j0();
                }
            }
        }
        j0 j0Var = this.f437i0;
        int i9 = a4.f695a;
        return j0Var.createView(view, str, context, attributeSet, false, false, true, false);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002a  */
    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    public final boolean onMenuItemSelected(MenuBuilder menuBuilder, MenuItem menuItem) {
        d0 d0Var;
        Window.Callback callback = this.f438j.getCallback();
        if (callback != null && !this.U) {
            MenuBuilder rootMenu = menuBuilder.getRootMenu();
            d0[] d0VarArr = this.P;
            int length = d0VarArr != null ? d0VarArr.length : 0;
            for (int i9 = 0; i9 < length; i9++) {
                d0Var = d0VarArr[i9];
                if (d0Var != null && d0Var.f390h == rootMenu) {
                    if (d0Var != null) {
                        return callback.onMenuItemSelected(d0Var.f385a, menuItem);
                    }
                }
            }
            d0Var = null;
            if (d0Var != null) {
                return callback.onMenuItemSelected(d0Var.f385a, menuItem);
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0034, code lost:
    
        if (((androidx.appcompat.widget.y3) r6.f570e).f899a.isOverflowMenuShowPending() != false) goto L10;
     */
    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMenuModeChange(androidx.appcompat.view.menu.MenuBuilder r6) {
        /*
            r5 = this;
            androidx.appcompat.widget.i1 r6 = r5.f446v
            r0 = 1
            r1 = 0
            if (r6 == 0) goto Lb6
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = (androidx.appcompat.widget.ActionBarOverlayLayout) r6
            r6.k()
            androidx.appcompat.widget.j1 r6 = r6.f570e
            androidx.appcompat.widget.y3 r6 = (androidx.appcompat.widget.y3) r6
            androidx.appcompat.widget.Toolbar r6 = r6.f899a
            boolean r6 = r6.canShowOverflowMenu()
            if (r6 == 0) goto Lb6
            android.content.Context r6 = r5.f436i
            android.view.ViewConfiguration r6 = android.view.ViewConfiguration.get(r6)
            boolean r6 = r6.hasPermanentMenuKey()
            if (r6 == 0) goto L36
            androidx.appcompat.widget.i1 r6 = r5.f446v
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = (androidx.appcompat.widget.ActionBarOverlayLayout) r6
            r6.k()
            androidx.appcompat.widget.j1 r6 = r6.f570e
            androidx.appcompat.widget.y3 r6 = (androidx.appcompat.widget.y3) r6
            androidx.appcompat.widget.Toolbar r6 = r6.f899a
            boolean r6 = r6.isOverflowMenuShowPending()
            if (r6 == 0) goto Lb6
        L36:
            android.view.Window r6 = r5.f438j
            android.view.Window$Callback r6 = r6.getCallback()
            androidx.appcompat.widget.i1 r2 = r5.f446v
            androidx.appcompat.widget.ActionBarOverlayLayout r2 = (androidx.appcompat.widget.ActionBarOverlayLayout) r2
            r2.k()
            androidx.appcompat.widget.j1 r2 = r2.f570e
            androidx.appcompat.widget.y3 r2 = (androidx.appcompat.widget.y3) r2
            androidx.appcompat.widget.Toolbar r2 = r2.f899a
            boolean r2 = r2.isOverflowMenuShowing()
            r3 = 108(0x6c, float:1.51E-43)
            if (r2 == 0) goto L6f
            androidx.appcompat.widget.i1 r0 = r5.f446v
            androidx.appcompat.widget.ActionBarOverlayLayout r0 = (androidx.appcompat.widget.ActionBarOverlayLayout) r0
            r0.k()
            androidx.appcompat.widget.j1 r0 = r0.f570e
            androidx.appcompat.widget.y3 r0 = (androidx.appcompat.widget.y3) r0
            androidx.appcompat.widget.Toolbar r0 = r0.f899a
            r0.hideOverflowMenu()
            boolean r0 = r5.U
            if (r0 != 0) goto Lc3
            androidx.appcompat.app.d0 r5 = r5.w(r1)
            androidx.appcompat.view.menu.MenuBuilder r5 = r5.f390h
            r6.onPanelClosed(r3, r5)
            goto Lc3
        L6f:
            if (r6 == 0) goto Lc3
            boolean r2 = r5.U
            if (r2 != 0) goto Lc3
            boolean r2 = r5.f430c0
            if (r2 == 0) goto L8c
            int r2 = r5.d0
            r0 = r0 & r2
            if (r0 == 0) goto L8c
            android.view.Window r0 = r5.f438j
            android.view.View r0 = r0.getDecorView()
            androidx.appcompat.app.r r2 = r5.f431e0
            r0.removeCallbacks(r2)
            r2.run()
        L8c:
            androidx.appcompat.app.d0 r0 = r5.w(r1)
            androidx.appcompat.view.menu.MenuBuilder r2 = r0.f390h
            if (r2 == 0) goto Lc3
            boolean r4 = r0.f397o
            if (r4 != 0) goto Lc3
            android.view.View r4 = r0.f389g
            boolean r1 = r6.onPreparePanel(r1, r4, r2)
            if (r1 == 0) goto Lc3
            androidx.appcompat.view.menu.MenuBuilder r0 = r0.f390h
            r6.onMenuOpened(r3, r0)
            androidx.appcompat.widget.i1 r5 = r5.f446v
            androidx.appcompat.widget.ActionBarOverlayLayout r5 = (androidx.appcompat.widget.ActionBarOverlayLayout) r5
            r5.k()
            androidx.appcompat.widget.j1 r5 = r5.f570e
            androidx.appcompat.widget.y3 r5 = (androidx.appcompat.widget.y3) r5
            androidx.appcompat.widget.Toolbar r5 = r5.f899a
            r5.showOverflowMenu()
            goto Lc3
        Lb6:
            androidx.appcompat.app.d0 r6 = r5.w(r1)
            r6.f396n = r0
            r5.p(r6, r1)
            r0 = 0
            r5.B(r6, r0)
        Lc3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.f0.onMenuModeChange(androidx.appcompat.view.menu.MenuBuilder):void");
    }

    public final void p(d0 d0Var, boolean z10) {
        b0 b0Var;
        i1 i1Var;
        if (z10 && d0Var.f385a == 0 && (i1Var = this.f446v) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) i1Var;
            actionBarOverlayLayout.k();
            if (((y3) actionBarOverlayLayout.f570e).f899a.isOverflowMenuShowing()) {
                o(d0Var.f390h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.f436i.getSystemService("window");
        if (windowManager != null && d0Var.f395m && (b0Var = d0Var.f387e) != null) {
            windowManager.removeView(b0Var);
            if (z10) {
                n(d0Var.f385a, d0Var, null);
            }
        }
        d0Var.f393k = false;
        d0Var.f394l = false;
        d0Var.f395m = false;
        d0Var.f388f = null;
        d0Var.f396n = true;
        if (this.Q == d0Var) {
            this.Q = null;
        }
        if (d0Var.f385a == 0) {
            F();
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:68:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fe  */
    public final boolean r(KeyEvent keyEvent) {
        boolean z10;
        boolean zHideOverflowMenu;
        boolean zD;
        Object obj = this.f434h;
        if (((obj instanceof androidx.core.view.j) || (obj instanceof h0)) && this.f438j.getDecorView() != null) {
            WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        }
        if (keyEvent.getKeyCode() == 82) {
            x xVar = this.f441p;
            Window.Callback callback = this.f438j.getCallback();
            xVar.getClass();
            try {
                xVar.d = true;
                boolean zDispatchKeyEvent = callback.dispatchKeyEvent(keyEvent);
                xVar.d = false;
                if (zDispatchKeyEvent) {
                    return true;
                }
            } catch (Throwable th) {
                xVar.d = false;
                throw th;
            }
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() == 0) {
            if (keyCode == 4) {
                this.R = (keyEvent.getFlags() & 128) != 0;
                return false;
            }
            if (keyCode != 82) {
                return false;
            }
            if (keyEvent.getRepeatCount() == 0) {
                d0 d0VarW = w(0);
                if (!d0VarW.f395m) {
                    D(d0VarW, keyEvent);
                }
            }
        } else if (keyCode != 4) {
            if (keyCode != 82) {
                return false;
            }
            if (this.f448y == null) {
                d0 d0VarW2 = w(0);
                i1 i1Var = this.f446v;
                Context context = this.f436i;
                if (i1Var != null) {
                    ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) i1Var;
                    actionBarOverlayLayout.k();
                    if (!((y3) actionBarOverlayLayout.f570e).f899a.canShowOverflowMenu() || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                        z10 = d0VarW2.f395m;
                        if (!z10 || d0VarW2.f394l) {
                            p(d0VarW2, true);
                            zHideOverflowMenu = z10;
                        } else if (d0VarW2.f393k) {
                            if (d0VarW2.f397o) {
                                d0VarW2.f393k = false;
                                zD = D(d0VarW2, keyEvent);
                            } else {
                                zD = true;
                            }
                            if (zD) {
                                B(d0VarW2, keyEvent);
                                zHideOverflowMenu = true;
                            } else {
                                zHideOverflowMenu = false;
                            }
                        } else {
                            zHideOverflowMenu = false;
                        }
                    } else {
                        ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) this.f446v;
                        actionBarOverlayLayout2.k();
                        if (((y3) actionBarOverlayLayout2.f570e).f899a.isOverflowMenuShowing()) {
                            ActionBarOverlayLayout actionBarOverlayLayout3 = (ActionBarOverlayLayout) this.f446v;
                            actionBarOverlayLayout3.k();
                            zHideOverflowMenu = ((y3) actionBarOverlayLayout3.f570e).f899a.hideOverflowMenu();
                        } else if (this.U || !D(d0VarW2, keyEvent)) {
                            zHideOverflowMenu = false;
                        } else {
                            ActionBarOverlayLayout actionBarOverlayLayout4 = (ActionBarOverlayLayout) this.f446v;
                            actionBarOverlayLayout4.k();
                            zHideOverflowMenu = ((y3) actionBarOverlayLayout4.f570e).f899a.showOverflowMenu();
                        }
                    }
                } else {
                    z10 = d0VarW2.f395m;
                    if (z10) {
                        p(d0VarW2, true);
                        zHideOverflowMenu = z10;
                    } else {
                        p(d0VarW2, true);
                        zHideOverflowMenu = z10;
                    }
                }
                if (zHideOverflowMenu) {
                    AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                    if (audioManager != null) {
                        audioManager.playSoundEffect(0);
                    } else {
                        Log.w("AppCompatDelegate", "Couldn't get audio manager");
                    }
                }
            }
        } else if (!A()) {
            return false;
        }
        return true;
    }

    public final void s(int i9) {
        d0 d0VarW = w(i9);
        if (d0VarW.f390h != null) {
            Bundle bundle = new Bundle();
            d0VarW.f390h.saveActionViewStates(bundle);
            if (bundle.size() > 0) {
                d0VarW.f398p = bundle;
            }
            d0VarW.f390h.stopDispatchingItemsChanged();
            d0VarW.f390h.clear();
        }
        d0VarW.f397o = true;
        d0VarW.f396n = true;
        if ((i9 == 108 || i9 == 0) && this.f446v != null) {
            d0 d0VarW2 = w(0);
            d0VarW2.f393k = false;
            D(d0VarW2, null);
        }
    }

    public final void t() {
        ViewGroup viewGroup;
        int i9 = 1;
        if (this.D) {
            return;
        }
        int[] iArr = R$styleable.AppCompatTheme;
        Context context = this.f436i;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        int i10 = R$styleable.AppCompatTheme_windowActionBar;
        if (!typedArrayObtainStyledAttributes.hasValue(i10)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowNoTitle, false)) {
            g(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(i10, false)) {
            g(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowActionBarOverlay, false)) {
            g(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowActionModeOverlay, false)) {
            g(10);
        }
        this.M = typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_android_windowIsFloating, false);
        typedArrayObtainStyledAttributes.recycle();
        u();
        this.f438j.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.N) {
            viewGroup = this.L ? (ViewGroup) layoutInflaterFrom.inflate(R$layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(R$layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.M) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(R$layout.abc_dialog_title_material, (ViewGroup) null);
            this.K = false;
            this.J = false;
        } else if (this.J) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R$attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new g.d(context, typedValue.resourceId) : context).inflate(R$layout.abc_screen_toolbar, (ViewGroup) null);
            i1 i1Var = (i1) viewGroup.findViewById(R$id.decor_content_parent);
            this.f446v = i1Var;
            i1Var.setWindowCallback(this.f438j.getCallback());
            if (this.K) {
                ((ActionBarOverlayLayout) this.f446v).h(109);
            }
            if (this.H) {
                ((ActionBarOverlayLayout) this.f446v).h(2);
            }
            if (this.I) {
                ((ActionBarOverlayLayout) this.f446v).h(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.J + ", windowActionBarOverlay: " + this.K + ", android:windowIsFloating: " + this.M + ", windowActionModeOverlay: " + this.L + ", windowNoTitle: " + this.N + " }");
        }
        j8.b bVar = new j8.b(this, i9);
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        androidx.core.view.k0.u(viewGroup, bVar);
        if (this.f446v == null) {
            this.F = (TextView) viewGroup.findViewById(R$id.title);
        }
        Method method = c4.f722a;
        try {
            Method method2 = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method2.isAccessible()) {
                method2.setAccessible(true);
            }
            method2.invoke(viewGroup, null);
        } catch (IllegalAccessException e3) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e3);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e10) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e10);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(R$id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f438j.findViewById(R.id.content);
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
        this.f438j.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new j8.c(this));
        this.E = viewGroup;
        Object obj = this.f434h;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.f445u;
        if (!TextUtils.isEmpty(title)) {
            i1 i1Var2 = this.f446v;
            if (i1Var2 != null) {
                i1Var2.setWindowTitle(title);
            } else {
                o9.e eVar = this.f443s;
                if (eVar != null) {
                    eVar.h0(title);
                } else {
                    TextView textView = this.F;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.E.findViewById(R.id.content);
        View decorView = this.f438j.getDecorView();
        contentFrameLayout2.f630g.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        WeakHashMap weakHashMap2 = androidx.core.view.t0.f1408a;
        if (androidx.core.view.h0.c(contentFrameLayout2)) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(R$styleable.AppCompatTheme);
        typedArrayObtainStyledAttributes2.getValue(R$styleable.AppCompatTheme_windowMinWidthMajor, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(R$styleable.AppCompatTheme_windowMinWidthMinor, contentFrameLayout2.getMinWidthMinor());
        int i11 = R$styleable.AppCompatTheme_windowFixedWidthMajor;
        if (typedArrayObtainStyledAttributes2.hasValue(i11)) {
            typedArrayObtainStyledAttributes2.getValue(i11, contentFrameLayout2.getFixedWidthMajor());
        }
        int i12 = R$styleable.AppCompatTheme_windowFixedWidthMinor;
        if (typedArrayObtainStyledAttributes2.hasValue(i12)) {
            typedArrayObtainStyledAttributes2.getValue(i12, contentFrameLayout2.getFixedWidthMinor());
        }
        int i13 = R$styleable.AppCompatTheme_windowFixedHeightMajor;
        if (typedArrayObtainStyledAttributes2.hasValue(i13)) {
            typedArrayObtainStyledAttributes2.getValue(i13, contentFrameLayout2.getFixedHeightMajor());
        }
        int i14 = R$styleable.AppCompatTheme_windowFixedHeightMinor;
        if (typedArrayObtainStyledAttributes2.hasValue(i14)) {
            typedArrayObtainStyledAttributes2.getValue(i14, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.D = true;
        d0 d0VarW = w(0);
        if (this.U || d0VarW.f390h != null) {
            return;
        }
        y(108);
    }

    public final void u() {
        if (this.f438j == null) {
            Object obj = this.f434h;
            if (obj instanceof Activity) {
                m(((Activity) obj).getWindow());
            }
        }
        if (this.f438j == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public final a0 v(Context context) {
        if (this.f428a0 == null) {
            if (com.google.common.reflect.w.f6706e == null) {
                Context applicationContext = context.getApplicationContext();
                com.google.common.reflect.w.f6706e = new com.google.common.reflect.w(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.f428a0 = new y(this, com.google.common.reflect.w.f6706e);
        }
        return this.f428a0;
    }

    public final d0 w(int i9) {
        d0[] d0VarArr = this.P;
        if (d0VarArr == null || d0VarArr.length <= i9) {
            d0[] d0VarArr2 = new d0[i9 + 1];
            if (d0VarArr != null) {
                System.arraycopy(d0VarArr, 0, d0VarArr2, 0, d0VarArr.length);
            }
            this.P = d0VarArr2;
            d0VarArr = d0VarArr2;
        }
        d0 d0Var = d0VarArr[i9];
        if (d0Var != null) {
            return d0Var;
        }
        d0 d0Var2 = new d0();
        d0Var2.f385a = i9;
        d0Var2.f396n = false;
        d0VarArr[i9] = d0Var2;
        return d0Var2;
    }

    public final void x() {
        t();
        if (this.J && this.f443s == null) {
            Object obj = this.f434h;
            if (obj instanceof Activity) {
                this.f443s = new v0((Activity) obj, this.K);
            } else if (obj instanceof Dialog) {
                this.f443s = new v0((Dialog) obj);
            }
            o9.e eVar = this.f443s;
            if (eVar != null) {
                eVar.b0(this.f432f0);
            }
        }
    }

    public final void y(int i9) {
        this.d0 = (1 << i9) | this.d0;
        if (this.f430c0) {
            return;
        }
        View decorView = this.f438j.getDecorView();
        r rVar = this.f431e0;
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        androidx.core.view.e0.m(decorView, rVar);
        this.f430c0 = true;
    }

    public final int z(int i9, Context context) {
        if (i9 == -100) {
            return -1;
        }
        if (i9 != -1) {
            if (i9 == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return v(context).d();
            }
            if (i9 != 1 && i9 != 2) {
                if (i9 != 3) {
                    throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                }
                if (this.f429b0 == null) {
                    this.f429b0 = new y(this, context);
                }
                return this.f429b0.d();
            }
        }
        return i9;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
