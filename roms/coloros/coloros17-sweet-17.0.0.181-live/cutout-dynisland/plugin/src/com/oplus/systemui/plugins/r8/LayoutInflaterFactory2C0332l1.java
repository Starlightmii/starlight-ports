package com.oplus.systemui.plugins.r8;

import android.R;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.ContextWrapper;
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
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import pantanal.annotaions.EntranceTypeKt;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.l1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class LayoutInflaterFactory2C0332l1 extends Z0 implements Zf, LayoutInflater.Factory2 {
    public static final Xl b0 = new Xl(0);
    public static final int[] c0 = {R.attr.windowBackground};
    public static final boolean d0 = !"robolectric".equals(Build.FINGERPRINT);
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public C0304k1[] F;
    public C0304k1 G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public Configuration L;
    public final int M;
    public int N;
    public int O;
    public boolean P;
    public C0221h1 Q;
    public C0221h1 R;
    public boolean S;
    public int T;
    public final RunnableC0026a1 U;
    public boolean V;
    public Rect W;
    public Rect X;
    public C0138e2 Y;
    public OnBackInvokedDispatcher Z;
    public OnBackInvokedCallback a0;
    public final Dialog e;
    public final Context f;
    public Window g;
    public WindowCallbackC0193g1 h;
    public Lq i;
    public CharSequence j;
    public InterfaceC0479q8 k;
    public Wg l;
    public C0054b1 m;
    public AbstractC0387n0 n;
    public ActionBarContextView o;
    public PopupWindow p;
    public RunnableC0026a1 q;
    public C0524rq r;
    public final boolean s;
    public boolean t;
    public ViewGroup u;
    public TextView v;
    public View w;
    public boolean x;
    public boolean y;
    public boolean z;

    public LayoutInflaterFactory2C0332l1(DialogC0610v0 dialogC0610v0, DialogC0610v0 dialogC0610v1) {
        Context context = dialogC0610v0.getContext();
        Window window = dialogC0610v0.getWindow();
        this.r = null;
        this.s = true;
        this.M = -100;
        this.U = new RunnableC0026a1(this, 0);
        this.f = context;
        this.e = dialogC0610v0;
        while (context != null && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (this.M == -100) {
            Xl xl = b0;
            Integer num = (Integer) xl.get(this.e.getClass().getName());
            if (num != null) {
                this.M = num.intValue();
                xl.remove(this.e.getClass().getName());
            }
        }
        if (window != null) {
            f(window);
        }
        C0416o1.c();
    }

    @Override // com.oplus.systemui.plugins.r8.Z0
    public final void a() {
        this.I = true;
        e(false);
        n();
        this.L = new Configuration(this.f.getResources().getConfiguration());
        this.J = true;
    }

    @Override // com.oplus.systemui.plugins.r8.Z0
    public final boolean c(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i = 108;
        } else if (i == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i = 109;
        }
        if (this.D && i == 108) {
            return false;
        }
        if (this.z && i == 1) {
            this.z = false;
        }
        if (i == 1) {
            x();
            this.D = true;
            return true;
        }
        if (i == 2) {
            x();
            this.x = true;
            return true;
        }
        if (i == 5) {
            x();
            this.y = true;
            return true;
        }
        if (i == 10) {
            x();
            this.B = true;
            return true;
        }
        if (i == 108) {
            x();
            this.z = true;
            return true;
        }
        if (i != 109) {
            return this.g.requestFeature(i);
        }
        x();
        this.A = true;
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if (r6.f() != false) goto L20;
     */
    @Override // com.oplus.systemui.plugins.r8.Zf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(com.oplus.systemui.plugins.r8.MenuC0069bg r6) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.r8.LayoutInflaterFactory2C0332l1.d(com.oplus.systemui.plugins.r8.bg):void");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    public final boolean e(boolean z) {
        int i;
        boolean z2 = false;
        if (this.K) {
            return false;
        }
        int i2 = this.M;
        if (i2 == -100) {
            i2 = Z0.b;
        }
        Context context = this.f;
        int iE = -1;
        if (i2 != -100) {
            if (i2 == -1) {
                iE = i2;
            } else if (i2 != 0) {
                if (i2 == 1 || i2 == 2) {
                    iE = i2;
                } else {
                    if (i2 != 3) {
                        throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                    }
                    if (this.R == null) {
                        this.R = new C0221h1(this, context);
                    }
                    iE = this.R.e();
                }
            } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                iE = p(context).e();
            }
        }
        if (iE != 1) {
            i = iE != 2 ? context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32;
        } else {
            i = 16;
        }
        Configuration configuration = new Configuration();
        configuration.fontScale = 0.0f;
        configuration.uiMode = i | (configuration.uiMode & (-49));
        this.P = true;
        int i3 = this.O;
        Configuration configuration2 = this.L;
        if (configuration2 == null) {
            configuration2 = context.getResources().getConfiguration();
        }
        int i4 = configuration2.uiMode & 48;
        int i5 = configuration.uiMode & 48;
        AbstractC0110d1.b(configuration2);
        int i6 = i4 != i5 ? 512 : 0;
        if (((~i3) & i6) != 0 && z && this.I && !d0) {
            boolean z3 = this.J;
        }
        if (i6 != 0) {
            Resources resources = context.getResources();
            Configuration configuration3 = new Configuration(resources.getConfiguration());
            configuration3.uiMode = (resources.getConfiguration().uiMode & (-49)) | i5;
            resources.updateConfiguration(configuration3, null);
            int i7 = this.N;
            if (i7 != 0) {
                context.setTheme(i7);
                context.getTheme().applyStyle(this.N, true);
            }
            z2 = true;
        }
        if (i2 == 0) {
            p(context).p();
        } else {
            C0221h1 c0221h1 = this.Q;
            if (c0221h1 != null) {
                c0221h1.c();
            }
        }
        if (i2 == 3) {
            if (this.R == null) {
                this.R = new C0221h1(this, context);
            }
            this.R.p();
        } else {
            C0221h1 c0221h2 = this.R;
            if (c0221h2 != null) {
                c0221h2.c();
            }
        }
        return z2;
    }

    public final void f(Window window) {
        Drawable drawableD;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.g != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof WindowCallbackC0193g1) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        WindowCallbackC0193g1 windowCallbackC0193g1 = new WindowCallbackC0193g1(this, callback);
        this.h = windowCallbackC0193g1;
        window.setCallback(windowCallbackC0193g1);
        int[] iArr = c0;
        Context context = this.f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawableD = null;
        } else {
            C0416o1 c0416o1A = C0416o1.a();
            synchronized (c0416o1A) {
                drawableD = c0416o1A.a.d(context, resourceId, true);
            }
        }
        if (drawableD != null) {
            window.setBackgroundDrawable(drawableD);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.g = window;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.Z;
        if (onBackInvokedDispatcher == null) {
            if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.a0) != null) {
                AbstractC0165f1.c(onBackInvokedDispatcher, onBackInvokedCallback);
                this.a0 = null;
            }
            this.Z = null;
            y();
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002a  */
    @Override // com.oplus.systemui.plugins.r8.Zf
    public final boolean g(MenuC0069bg menuC0069bg, MenuItem menuItem) {
        C0304k1 c0304k1;
        Window.Callback callback = this.g.getCallback();
        if (callback != null && !this.K) {
            MenuC0069bg menuC0069bgK = menuC0069bg.k();
            C0304k1[] c0304k1Arr = this.F;
            int length = c0304k1Arr != null ? c0304k1Arr.length : 0;
            for (int i = 0; i < length; i++) {
                c0304k1 = c0304k1Arr[i];
                if (c0304k1 != null && c0304k1.h == menuC0069bgK) {
                    if (c0304k1 != null) {
                        return callback.onMenuItemSelected(c0304k1.a, menuItem);
                    }
                }
            }
            c0304k1 = null;
            if (c0304k1 != null) {
                return callback.onMenuItemSelected(c0304k1.a, menuItem);
            }
        }
        return false;
    }

    public final void h(int i, C0304k1 c0304k1, MenuC0069bg menuC0069bg) {
        if (menuC0069bg == null) {
            if (c0304k1 == null && i >= 0) {
                C0304k1[] c0304k1Arr = this.F;
                if (i < c0304k1Arr.length) {
                    c0304k1 = c0304k1Arr[i];
                }
            }
            if (c0304k1 != null) {
                menuC0069bg = c0304k1.h;
            }
        }
        if ((c0304k1 == null || c0304k1.m) && !this.K) {
            WindowCallbackC0193g1 windowCallbackC0193g1 = this.h;
            Window.Callback callback = this.g.getCallback();
            windowCallbackC0193g1.getClass();
            try {
                windowCallbackC0193g1.e = true;
                callback.onPanelClosed(i, menuC0069bg);
            } finally {
                windowCallbackC0193g1.e = false;
            }
        }
    }

    public final void i(MenuC0069bg menuC0069bg) {
        C0275j0 c0275j0;
        if (this.E) {
            return;
        }
        this.E = true;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.k;
        actionBarOverlayLayout.k();
        ActionMenuView actionMenuView = ((Sn) actionBarOverlayLayout.f).a.b;
        if (actionMenuView != null && (c0275j0 = actionMenuView.u) != null) {
            c0275j0.d();
            C0136e0 c0136e0 = c0275j0.u;
            if (c0136e0 != null && c0136e0.b()) {
                c0136e0.i.dismiss();
            }
        }
        Window.Callback callback = this.g.getCallback();
        if (callback != null && !this.K) {
            callback.onPanelClosed(108, menuC0069bg);
        }
        this.E = false;
    }

    public final void j(C0304k1 c0304k1, boolean z) {
        C0276j1 c0276j1;
        InterfaceC0479q8 interfaceC0479q8;
        C0275j0 c0275j0;
        if (z && c0304k1.a == 0 && (interfaceC0479q8 = this.k) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC0479q8;
            actionBarOverlayLayout.k();
            ActionMenuView actionMenuView = ((Sn) actionBarOverlayLayout.f).a.b;
            if (actionMenuView != null && (c0275j0 = actionMenuView.u) != null && c0275j0.f()) {
                i(c0304k1.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.f.getSystemService("window");
        if (windowManager != null && c0304k1.m && (c0276j1 = c0304k1.e) != null) {
            windowManager.removeView(c0276j1);
            if (z) {
                h(c0304k1.a, c0304k1, null);
            }
        }
        c0304k1.k = false;
        c0304k1.l = false;
        c0304k1.m = false;
        c0304k1.f = null;
        c0304k1.n = true;
        if (this.G == c0304k1) {
            this.G = null;
        }
        if (c0304k1.a == 0) {
            y();
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0144 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    /* JADX WARN: Code duplicated, block: B:19:0x0040 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0042 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046  */
    /* JADX WARN: Code duplicated, block: B:24:0x004c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0054  */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:31:0x0061  */
    /* JADX WARN: Code duplicated, block: B:34:0x0065 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:87:0x0119  */
    /* JADX WARN: Code duplicated, block: B:91:0x0123  */
    /* JADX WARN: Code duplicated, block: B:93:0x0131  */
    /* JADX WARN: Code duplicated, block: B:95:0x0135  */
    /* JADX WARN: Code duplicated, block: B:97:0x013d  */
    public final boolean k(KeyEvent keyEvent) {
        int keyCode;
        C0304k1 c0304k1Q;
        InterfaceC0479q8 interfaceC0479q8;
        Context context;
        boolean z;
        boolean z2;
        boolean zW;
        AudioManager audioManager;
        Toolbar toolbar;
        ActionMenuView actionMenuView;
        C0275j0 c0275j0;
        C0275j0 c0275j1;
        C0275j0 c0275j2;
        C0304k1 c0304k1Q2;
        if ((this.e instanceof DialogC0610v0) && this.g.getDecorView() != null) {
            WeakHashMap weakHashMap = Yp.a;
        }
        if (keyEvent.getKeyCode() == 82) {
            WindowCallbackC0193g1 windowCallbackC0193g1 = this.h;
            Window.Callback callback = this.g.getCallback();
            windowCallbackC0193g1.getClass();
            try {
                windowCallbackC0193g1.d = true;
                boolean zDispatchKeyEvent = callback.dispatchKeyEvent(keyEvent);
                windowCallbackC0193g1.d = false;
                if (!zDispatchKeyEvent) {
                    keyCode = keyEvent.getKeyCode();
                    if (keyEvent.getAction() == 0) {
                        if (keyCode != 4) {
                            this.H = (keyEvent.getFlags() & 128) != 0;
                            return false;
                        }
                        if (keyCode == 82) {
                            if (keyEvent.getRepeatCount() == 0) {
                                c0304k1Q2 = q(0);
                                if (!c0304k1Q2.m) {
                                    w(c0304k1Q2, keyEvent);
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                    if (keyCode != 4) {
                        if (keyCode == 82) {
                            if (this.n == null) {
                                c0304k1Q = q(0);
                                interfaceC0479q8 = this.k;
                                context = this.f;
                                if (interfaceC0479q8 != null) {
                                    ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC0479q8;
                                    actionBarOverlayLayout.k();
                                    toolbar = ((Sn) actionBarOverlayLayout.f).a;
                                    if (toolbar.getVisibility() == 0 || (actionMenuView = toolbar.b) == null || !actionMenuView.t || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                        z = c0304k1Q.m;
                                        if (!z || c0304k1Q.l) {
                                            j(c0304k1Q, true);
                                            z2 = z;
                                        } else {
                                            if (c0304k1Q.k) {
                                                if (c0304k1Q.o) {
                                                    c0304k1Q.k = false;
                                                    zW = w(c0304k1Q, keyEvent);
                                                } else {
                                                    zW = true;
                                                }
                                                if (zW) {
                                                    u(c0304k1Q, keyEvent);
                                                    z2 = true;
                                                }
                                            }
                                            z2 = false;
                                        }
                                    } else {
                                        ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) this.k;
                                        actionBarOverlayLayout2.k();
                                        ActionMenuView actionMenuView2 = ((Sn) actionBarOverlayLayout2.f).a.b;
                                        if (actionMenuView2 == null || (c0275j1 = actionMenuView2.u) == null || !c0275j1.f()) {
                                            if (!this.K && w(c0304k1Q, keyEvent)) {
                                                ActionBarOverlayLayout actionBarOverlayLayout3 = (ActionBarOverlayLayout) this.k;
                                                actionBarOverlayLayout3.k();
                                                ActionMenuView actionMenuView3 = ((Sn) actionBarOverlayLayout3.f).a.b;
                                                if (actionMenuView3 != null && (c0275j0 = actionMenuView3.u) != null && c0275j0.l()) {
                                                    z2 = true;
                                                }
                                            }
                                            z2 = false;
                                        } else {
                                            ActionBarOverlayLayout actionBarOverlayLayout4 = (ActionBarOverlayLayout) this.k;
                                            actionBarOverlayLayout4.k();
                                            ActionMenuView actionMenuView4 = ((Sn) actionBarOverlayLayout4.f).a.b;
                                            if (actionMenuView4 == null || (c0275j2 = actionMenuView4.u) == null || !c0275j2.d()) {
                                                z2 = false;
                                            } else {
                                                z2 = true;
                                            }
                                        }
                                    }
                                } else {
                                    z = c0304k1Q.m;
                                    if (z) {
                                    }
                                    j(c0304k1Q, true);
                                    z2 = z;
                                }
                                if (z2) {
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
                    if (t()) {
                        return false;
                    }
                }
            } catch (Throwable th) {
                windowCallbackC0193g1.d = false;
                throw th;
            }
        } else {
            keyCode = keyEvent.getKeyCode();
            if (keyEvent.getAction() == 0) {
                if (keyCode != 4) {
                    this.H = (keyEvent.getFlags() & 128) != 0;
                    return false;
                }
                if (keyCode == 82) {
                    if (keyEvent.getRepeatCount() == 0) {
                        c0304k1Q2 = q(0);
                        if (!c0304k1Q2.m) {
                            w(c0304k1Q2, keyEvent);
                            return true;
                        }
                    }
                }
                return false;
            }
            if (keyCode != 4) {
                if (keyCode == 82) {
                    if (this.n == null) {
                        c0304k1Q = q(0);
                        interfaceC0479q8 = this.k;
                        context = this.f;
                        if (interfaceC0479q8 != null) {
                            ActionBarOverlayLayout actionBarOverlayLayout5 = (ActionBarOverlayLayout) interfaceC0479q8;
                            actionBarOverlayLayout5.k();
                            toolbar = ((Sn) actionBarOverlayLayout5.f).a;
                            if (toolbar.getVisibility() == 0) {
                                z = c0304k1Q.m;
                                if (z) {
                                }
                                j(c0304k1Q, true);
                                z2 = z;
                            } else {
                                z = c0304k1Q.m;
                                if (z) {
                                }
                                j(c0304k1Q, true);
                                z2 = z;
                            }
                        } else {
                            z = c0304k1Q.m;
                            if (z) {
                            }
                            j(c0304k1Q, true);
                            z2 = z;
                        }
                        if (z2) {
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
            if (t()) {
                return false;
            }
        }
        return true;
    }

    public final void l(int i) {
        C0304k1 c0304k1Q = q(i);
        if (c0304k1Q.h != null) {
            Bundle bundle = new Bundle();
            c0304k1Q.h.t(bundle);
            if (bundle.size() > 0) {
                c0304k1Q.p = bundle;
            }
            c0304k1Q.h.w();
            c0304k1Q.h.clear();
        }
        c0304k1Q.o = true;
        c0304k1Q.n = true;
        if ((i == 108 || i == 0) && this.k != null) {
            C0304k1 c0304k1Q2 = q(0);
            c0304k1Q2.k = false;
            w(c0304k1Q2, null);
        }
    }

    public final void m() {
        ViewGroup viewGroup;
        if (this.t) {
            return;
        }
        int[] iArr = AbstractC0239hj.j;
        Context context = this.f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(117)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            c(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            c(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(118, false)) {
            c(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
            c(10);
        }
        this.C = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        n();
        this.g.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.D) {
            viewGroup = this.B ? (ViewGroup) layoutInflaterFrom.inflate(com.oplus.systemui.plugins.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(com.oplus.systemui.plugins.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.C) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.oplus.systemui.plugins.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.A = false;
            this.z = false;
        } else if (this.z) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.oplus.systemui.plugins.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new X7(context, typedValue.resourceId) : context).inflate(com.oplus.systemui.plugins.R.layout.abc_screen_toolbar, (ViewGroup) null);
            InterfaceC0479q8 interfaceC0479q8 = (InterfaceC0479q8) viewGroup.findViewById(com.oplus.systemui.plugins.R.id.decor_content_parent);
            this.k = interfaceC0479q8;
            interfaceC0479q8.setWindowCallback(this.g.getCallback());
            if (this.A) {
                ((ActionBarOverlayLayout) this.k).j(109);
            }
            if (this.x) {
                ((ActionBarOverlayLayout) this.k).j(2);
            }
            if (this.y) {
                ((ActionBarOverlayLayout) this.k).j(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.z + ", windowActionBarOverlay: " + this.A + ", android:windowIsFloating: " + this.C + ", windowActionModeOverlay: " + this.B + ", windowNoTitle: " + this.D + " }");
        }
        C0054b1 c0054b1 = new C0054b1(this);
        WeakHashMap weakHashMap = Yp.a;
        Qp.u(viewGroup, c0054b1);
        if (this.k == null) {
            this.v = (TextView) viewGroup.findViewById(com.oplus.systemui.plugins.R.id.title);
        }
        Method method = AbstractC0664wq.a;
        try {
            Method method2 = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method2.isAccessible()) {
                method2.setAccessible(true);
            }
            method2.invoke(viewGroup, null);
        } catch (IllegalAccessException e) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e2) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.oplus.systemui.plugins.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.g.findViewById(R.id.content);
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
        this.g.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new Vg(3, this));
        this.u = viewGroup;
        CharSequence charSequence = this.j;
        if (!TextUtils.isEmpty(charSequence)) {
            InterfaceC0479q8 interfaceC0479q9 = this.k;
            if (interfaceC0479q9 != null) {
                interfaceC0479q9.setWindowTitle(charSequence);
            } else {
                Lq lq = this.i;
                if (lq != null) {
                    Sn sn = (Sn) lq.e1;
                    if (!sn.g) {
                        sn.h = charSequence;
                        if ((sn.b & 8) != 0) {
                            Toolbar toolbar = sn.a;
                            toolbar.setTitle(charSequence);
                            if (sn.g) {
                                Yp.f(toolbar.getRootView(), charSequence);
                            }
                        }
                    }
                } else {
                    TextView textView = this.v;
                    if (textView != null) {
                        textView.setText(charSequence);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.u.findViewById(R.id.content);
        View decorView = this.g.getDecorView();
        contentFrameLayout2.h.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        WeakHashMap weakHashMap2 = Yp.a;
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(122)) {
            typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(123)) {
            typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(EntranceTypeKt.ENTRANCE_HOST_ID_SPEECH_ASSISTANT)) {
            typedArrayObtainStyledAttributes2.getValue(EntranceTypeKt.ENTRANCE_HOST_ID_SPEECH_ASSISTANT, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.t = true;
        C0304k1 c0304k1Q = q(0);
        if (this.K || c0304k1Q.h != null) {
            return;
        }
        s(108);
    }

    public final void n() {
        Window window = this.g;
        if (this.g == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public final Context o() {
        Context context;
        Lq lqR = r();
        if (lqR != null) {
            if (lqR.b1 == null) {
                TypedValue typedValue = new TypedValue();
                lqR.a1.getTheme().resolveAttribute(com.oplus.systemui.plugins.R.attr.actionBarWidgetTheme, typedValue, true);
                int i = typedValue.resourceId;
                if (i != 0) {
                    lqR.b1 = new ContextThemeWrapper(lqR.a1, i);
                } else {
                    lqR.b1 = lqR.a1;
                }
            }
            context = lqR.b1;
        } else {
            context = null;
        }
        return context == null ? this.f : context;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        if (this.Y == null) {
            int[] iArr = AbstractC0239hj.j;
            Context context2 = this.f;
            String string = context2.obtainStyledAttributes(iArr).getString(116);
            if (string == null) {
                this.Y = new C0138e2();
            } else {
                try {
                    this.Y = (C0138e2) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.Y = new C0138e2();
                }
            }
        }
        C0138e2 c0138e2 = this.Y;
        int i = Cp.a;
        return c0138e2.createView(view, str, context, attributeSet, false, false, true, false);
    }

    public final AbstractC0249i1 p(Context context) {
        if (this.Q == null) {
            if (C0222h2.g == null) {
                Context applicationContext = context.getApplicationContext();
                C0222h2.g = new C0222h2(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.Q = new C0221h1(this, C0222h2.g);
        }
        return this.Q;
    }

    public final C0304k1 q(int i) {
        C0304k1[] c0304k1Arr = this.F;
        if (c0304k1Arr == null || c0304k1Arr.length <= i) {
            C0304k1[] c0304k1Arr2 = new C0304k1[i + 1];
            if (c0304k1Arr != null) {
                System.arraycopy(c0304k1Arr, 0, c0304k1Arr2, 0, c0304k1Arr.length);
            }
            this.F = c0304k1Arr2;
            c0304k1Arr = c0304k1Arr2;
        }
        C0304k1 c0304k1 = c0304k1Arr[i];
        if (c0304k1 != null) {
            return c0304k1;
        }
        C0304k1 c0304k2 = new C0304k1();
        c0304k2.a = i;
        c0304k2.n = false;
        c0304k1Arr[i] = c0304k2;
        return c0304k2;
    }

    public final Lq r() {
        m();
        if (this.z && this.i == null) {
            Dialog dialog = this.e;
            if (dialog != null) {
                this.i = new Lq(dialog);
            }
            Lq lq = this.i;
            if (lq != null) {
                lq.Q(this.V);
            }
        }
        return this.i;
    }

    public final void s(int i) {
        this.T = (1 << i) | this.T;
        if (this.S) {
            return;
        }
        View decorView = this.g.getDecorView();
        WeakHashMap weakHashMap = Yp.a;
        decorView.postOnAnimation(this.U);
        this.S = true;
    }

    public final boolean t() {
        InterfaceC0506r8 interfaceC0506r8;
        Mn mn;
        boolean z = this.H;
        this.H = false;
        C0304k1 c0304k1Q = q(0);
        if (!c0304k1Q.m) {
            AbstractC0387n0 abstractC0387n0 = this.n;
            if (abstractC0387n0 != null) {
                abstractC0387n0.a();
                return true;
            }
            Lq lqR = r();
            if (lqR == null || (interfaceC0506r8 = lqR.e1) == null || (mn = ((Sn) interfaceC0506r8).a.L) == null || mn.c == null) {
                return false;
            }
            Mn mn2 = ((Sn) interfaceC0506r8).a.L;
            C0180fg c0180fg = mn2 == null ? null : mn2.c;
            if (c0180fg != null) {
                c0180fg.collapseActionView();
            }
        } else if (!z) {
            j(c0304k1Q, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:93:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0164, code lost:
    
        if (r15.g.getCount() > 0) goto L81;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u(com.oplus.systemui.plugins.r8.C0304k1 r14, android.view.KeyEvent r15) {
        /*
            Method dump skipped, instruction units count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.r8.LayoutInflaterFactory2C0332l1.u(com.oplus.systemui.plugins.r8.k1, android.view.KeyEvent):void");
    }

    public final boolean v(C0304k1 c0304k1, int i, KeyEvent keyEvent) {
        MenuC0069bg menuC0069bg;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((c0304k1.k || w(c0304k1, keyEvent)) && (menuC0069bg = c0304k1.h) != null) {
            return menuC0069bg.performShortcut(i, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00da  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:79:0x0114  */
    public final boolean w(C0304k1 c0304k1, KeyEvent keyEvent) {
        MenuC0069bg menuC0069bg;
        InterfaceC0479q8 interfaceC0479q8;
        InterfaceC0479q8 interfaceC0479q9;
        Resources.Theme themeNewTheme;
        InterfaceC0479q8 interfaceC0479q10;
        InterfaceC0479q8 interfaceC0479q11;
        if (!this.K) {
            if (c0304k1.k) {
                return true;
            }
            C0304k1 c0304k2 = this.G;
            if (c0304k2 != null && c0304k2 != c0304k1) {
                j(c0304k2, false);
            }
            Window.Callback callback = this.g.getCallback();
            int i = c0304k1.a;
            if (callback != null) {
                c0304k1.g = callback.onCreatePanelView(i);
            }
            boolean z = i == 0 || i == 108;
            if (z && (interfaceC0479q11 = this.k) != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC0479q11;
                actionBarOverlayLayout.k();
                ((Sn) actionBarOverlayLayout.f).l = true;
            }
            if (c0304k1.g == null) {
                MenuC0069bg menuC0069bg2 = c0304k1.h;
                if (menuC0069bg2 == null || c0304k1.o) {
                    if (menuC0069bg2 == null) {
                        Context context = this.f;
                        if ((i == 0 || i == 108) && this.k != null) {
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme theme = context.getTheme();
                            theme.resolveAttribute(com.oplus.systemui.plugins.R.attr.actionBarTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                                themeNewTheme.resolveAttribute(com.oplus.systemui.plugins.R.attr.actionBarWidgetTheme, typedValue, true);
                            } else {
                                theme.resolveAttribute(com.oplus.systemui.plugins.R.attr.actionBarWidgetTheme, typedValue, true);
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
                                X7 x7 = new X7(context, 0);
                                x7.getTheme().setTo(themeNewTheme);
                                context = x7;
                            }
                        }
                        MenuC0069bg menuC0069bg3 = new MenuC0069bg(context);
                        menuC0069bg3.e = this;
                        MenuC0069bg menuC0069bg4 = c0304k1.h;
                        if (menuC0069bg3 != menuC0069bg4) {
                            if (menuC0069bg4 != null) {
                                menuC0069bg4.r(c0304k1.i);
                            }
                            c0304k1.h = menuC0069bg3;
                            Ce ce = c0304k1.i;
                            if (ce != null) {
                                menuC0069bg3.b(ce, menuC0069bg3.a);
                            }
                        }
                        if (c0304k1.h != null) {
                            if (z && (interfaceC0479q9 = this.k) != null) {
                                if (this.l == null) {
                                    this.l = new Wg(2, this);
                                }
                                ((ActionBarOverlayLayout) interfaceC0479q9).l(c0304k1.h, this.l);
                            }
                            c0304k1.h.w();
                            if (callback.onCreatePanelMenu(i, c0304k1.h)) {
                                c0304k1.o = false;
                            } else {
                                menuC0069bg = c0304k1.h;
                                if (menuC0069bg != null) {
                                    if (menuC0069bg != null) {
                                        menuC0069bg.r(c0304k1.i);
                                    }
                                    c0304k1.h = null;
                                }
                                if (z && (interfaceC0479q8 = this.k) != null) {
                                    ((ActionBarOverlayLayout) interfaceC0479q8).l(null, this.l);
                                }
                            }
                        }
                    } else {
                        if (z) {
                            if (this.l == null) {
                                this.l = new Wg(2, this);
                            }
                            ((ActionBarOverlayLayout) interfaceC0479q9).l(c0304k1.h, this.l);
                        }
                        c0304k1.h.w();
                        if (callback.onCreatePanelMenu(i, c0304k1.h)) {
                            menuC0069bg = c0304k1.h;
                            if (menuC0069bg != null) {
                                if (menuC0069bg != null) {
                                    menuC0069bg.r(c0304k1.i);
                                }
                                c0304k1.h = null;
                            }
                            if (z) {
                                ((ActionBarOverlayLayout) interfaceC0479q8).l(null, this.l);
                            }
                        } else {
                            c0304k1.o = false;
                        }
                    }
                }
                c0304k1.h.w();
                Bundle bundle = c0304k1.p;
                if (bundle != null) {
                    c0304k1.h.s(bundle);
                    c0304k1.p = null;
                }
                if (!callback.onPreparePanel(0, c0304k1.g, c0304k1.h)) {
                    if (z && (interfaceC0479q10 = this.k) != null) {
                        ((ActionBarOverlayLayout) interfaceC0479q10).l(null, this.l);
                    }
                    c0304k1.h.v();
                    return false;
                }
                c0304k1.h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                c0304k1.h.v();
            }
            c0304k1.k = true;
            c0304k1.l = false;
            this.G = c0304k1;
            return true;
        }
        return false;
    }

    public final void x() {
        if (this.t) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void y() {
        OnBackInvokedCallback onBackInvokedCallback;
        boolean z = false;
        if (this.Z != null && (q(0).m || this.n != null)) {
            z = true;
        }
        if (z && this.a0 == null) {
            this.a0 = AbstractC0165f1.b(this.Z, this);
        } else {
            if (z || (onBackInvokedCallback = this.a0) == null) {
                return;
            }
            AbstractC0165f1.c(this.Z, onBackInvokedCallback);
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
