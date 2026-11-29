package defpackage;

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
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatCheckedTextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.appcompat.widget.AppCompatRatingBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.AppCompatToggleButton;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.b;
import androidx.appcompat.widget.h;
import androidx.appcompat.widget.j;
import com.heytap.msp.push.mode.ErrorCode;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.harmony.unpack200.bytecode.ConstantPoolEntry;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class h2 extends x1 implements z9, LayoutInflater.Factory2 {
    public static final yd Y = new yd();
    public static final int[] Z = {R.attr.windowBackground};
    public static final boolean a0 = !"robolectric".equals(Build.FINGERPRINT);
    public static final boolean b0 = true;
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public g2[] E;
    public g2 F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public final int L;
    public int M;
    public boolean N;
    public boolean O;
    public c2 P;
    public c2 Q;
    public boolean R;
    public int S;
    public final y1 T;
    public boolean U;
    public Rect V;
    public Rect W;
    public e3 X;
    public final Object c;
    public final Context d;
    public Window e;
    public b2 f;
    public ah g;
    public oe h;
    public CharSequence i;
    public z5 j;
    public z1 k;
    public z1 l;
    public b1 m;
    public ActionBarContextView n;
    public PopupWindow o;
    public y1 p;
    public tg q = null;
    public final boolean r = true;
    public boolean s;
    public ViewGroup t;
    public TextView u;
    public View v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    public h2(Context context, Window window, v1 v1Var, Object obj) {
        AppCompatActivity appCompatActivity;
        this.L = -100;
        y1 y1Var = new y1(0);
        y1Var.b = this;
        VarHandle.storeStoreFence();
        this.T = y1Var;
        this.d = context;
        this.c = obj;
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
                throw null;
            }
        }
        if (this.L == -100) {
            String name = this.c.getClass().getName();
            yd ydVar = Y;
            Integer num = (Integer) ydVar.getOrDefault(name, null);
            if (num != null) {
                this.L = num.intValue();
                ydVar.remove(this.c.getClass().getName());
            }
        }
        if (window != null) {
            j(window);
        }
        l2.c();
    }

    @Override // defpackage.x1
    public final void a() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.d);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof h2) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002a  */
    @Override // defpackage.z9
    public final boolean b(ba baVar, MenuItem menuItem) {
        g2 g2Var;
        Window.Callback callback = this.e.getCallback();
        if (callback != null && !this.K) {
            ba baVarK = baVar.k();
            g2[] g2VarArr = this.E;
            int length = g2VarArr != null ? g2VarArr.length : 0;
            for (int i = 0; i < length; i++) {
                g2Var = g2VarArr[i];
                if (g2Var != null && g2Var.h == baVarK) {
                    if (g2Var != null) {
                        return callback.onMenuItemSelected(g2Var.a, menuItem);
                    }
                }
            }
            g2Var = null;
            if (g2Var != null) {
                return callback.onMenuItemSelected(g2Var.a, menuItem);
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if (r6.h() != false) goto L20;
     */
    @Override // defpackage.z9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(defpackage.ba r6) {
        /*
            Method dump skipped, instruction units count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h2.c(ba):void");
    }

    @Override // defpackage.x1
    public final void d() {
        String strW;
        this.H = true;
        i(false);
        q();
        Object obj = this.c;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strW = g8.w(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (IllegalArgumentException unused) {
                strW = null;
            }
            if (strW != null) {
                ah ahVar = this.g;
                if (ahVar == null) {
                    this.U = true;
                } else {
                    ahVar.d(true);
                }
            }
            synchronized (x1.b) {
                x1.e(this);
                x1.a.add(new WeakReference(this));
            }
        }
        this.I = true;
    }

    @Override // defpackage.x1
    public final boolean f(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i = 108;
        } else if (i == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i = 109;
        }
        if (this.C && i == 108) {
            return false;
        }
        if (this.y && i == 1) {
            this.y = false;
        }
        if (i == 1) {
            y();
            this.C = true;
            return true;
        }
        if (i == 2) {
            y();
            this.w = true;
            return true;
        }
        if (i == 5) {
            y();
            this.x = true;
            return true;
        }
        if (i == 10) {
            y();
            this.A = true;
            return true;
        }
        if (i == 108) {
            y();
            this.y = true;
            return true;
        }
        if (i != 109) {
            return this.e.requestFeature(i);
        }
        y();
        this.z = true;
        return true;
    }

    @Override // defpackage.x1
    public final void g(int i) {
        p();
        ViewGroup viewGroup = (ViewGroup) this.t.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.d).inflate(i, viewGroup);
        this.f.a.onContentChanged();
    }

    @Override // defpackage.x1
    public final void h(CharSequence charSequence) {
        this.i = charSequence;
        z5 z5Var = this.j;
        if (z5Var != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) z5Var;
            actionBarOverlayLayout.k();
            j jVar = (j) actionBarOverlayLayout.e;
            if (jVar.g) {
                return;
            }
            jVar.h = charSequence;
            if ((jVar.b & 8) != 0) {
                jVar.a.w(charSequence);
                return;
            }
            return;
        }
        ah ahVar = this.g;
        if (ahVar == null) {
            TextView textView = this.u;
            if (textView != null) {
                textView.setText(charSequence);
                return;
            }
            return;
        }
        j jVar2 = (j) ahVar.e;
        if (jVar2.g) {
            return;
        }
        jVar2.h = charSequence;
        if ((jVar2.b & 8) != 0) {
            jVar2.a.w(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0055  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean i(boolean z) {
        int i;
        boolean z2;
        boolean z3 = false;
        if (this.K) {
            return false;
        }
        int i2 = this.L;
        if (i2 == -100) {
            i2 = -100;
        }
        boolean z4 = true;
        Context context = this.d;
        int iC = -1;
        if (i2 != -100) {
            if (i2 == -1) {
                iC = i2;
            } else if (i2 != 0) {
                if (i2 == 1 || i2 == 2) {
                    iC = i2;
                } else if (i2 == 3) {
                    if (this.Q == null) {
                        this.Q = new c2(this, context);
                    }
                    iC = this.Q.c();
                } else {
                    k3.k("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                    iC = 0;
                }
            } else if (((UiModeManager) context.getApplicationContext().getSystemService(UiModeManager.class)).getNightMode() != 0) {
                iC = r(context).c();
            }
        }
        if (iC != 1) {
            i = iC != 2 ? context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32;
        } else {
            i = 16;
        }
        Configuration configuration = new Configuration();
        configuration.fontScale = 0.0f;
        configuration.uiMode = i | (configuration.uiMode & (-49));
        boolean z5 = this.O;
        Object obj = this.c;
        if (z5 || !(obj instanceof Activity)) {
            this.O = true;
            z2 = this.N;
        } else {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                z2 = false;
            } else {
                try {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj.getClass()), 269221888);
                    this.N = (activityInfo == null || (activityInfo.configChanges & 512) == 0) ? false : true;
                } catch (PackageManager.NameNotFoundException e) {
                    Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e);
                    this.N = false;
                }
                this.O = true;
                z2 = this.N;
            }
        }
        int i3 = context.getResources().getConfiguration().uiMode & 48;
        int i4 = configuration.uiMode & 48;
        if (i3 != i4 && z && !z2 && this.H && ((a0 || this.I) && (obj instanceof Activity))) {
            Activity activity = (Activity) obj;
            if (!activity.isChild()) {
                activity.recreate();
                z3 = true;
            }
        }
        if (z3 || i3 == i4) {
            z4 = z3;
        } else {
            Resources resources = context.getResources();
            Configuration configuration2 = new Configuration(resources.getConfiguration());
            configuration2.uiMode = i4 | (resources.getConfiguration().uiMode & (-49));
            resources.updateConfiguration(configuration2, null);
            int i5 = this.M;
            if (i5 != 0) {
                context.setTheme(i5);
                context.getTheme().applyStyle(this.M, true);
            }
            if (z2 && (obj instanceof Activity)) {
                Activity activity2 = (Activity) obj;
                if (activity2 instanceof b9) {
                    throw null;
                }
                if (this.J) {
                    activity2.onConfigurationChanged(configuration2);
                }
            }
        }
        if (i2 == 0) {
            r(context).e();
        } else {
            c2 c2Var = this.P;
            if (c2Var != null) {
                c2Var.a();
            }
        }
        c2 c2Var2 = this.Q;
        if (i2 == 3) {
            if (c2Var2 == null) {
                this.Q = new c2(this, context);
            }
            this.Q.e();
        } else if (c2Var2 != null) {
            c2Var2.a();
        }
        return z4;
    }

    public final void j(Window window) {
        int resourceId;
        if (this.e != null) {
            k3.k("AppCompat has already installed itself into the Window");
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof b2) {
            k3.k("AppCompat has already installed itself into the Window");
            return;
        }
        b2 b2Var = new b2();
        b2Var.b = this;
        if (callback == null) {
            k3.w("Window callback may not be null");
            return;
        }
        b2Var.a = callback;
        VarHandle.storeStoreFence();
        this.f = b2Var;
        window.setCallback(b2Var);
        Context context = this.d;
        Drawable drawableD = null;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, Z);
        if (typedArrayObtainStyledAttributes.hasValue(0) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) != 0) {
            l2 l2VarA = l2.a();
            synchronized (l2VarA) {
                drawableD = l2VarA.a.d(context, resourceId, true);
            }
        }
        if (drawableD != null) {
            window.setBackgroundDrawable(drawableD);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.e = window;
    }

    public final void k(int i, g2 g2Var, ba baVar) {
        if (baVar == null) {
            if (g2Var == null && i >= 0) {
                g2[] g2VarArr = this.E;
                if (i < g2VarArr.length) {
                    g2Var = g2VarArr[i];
                }
            }
            if (g2Var != null) {
                baVar = g2Var.h;
            }
        }
        if ((g2Var == null || g2Var.m) && !this.K) {
            this.f.a.onPanelClosed(i, baVar);
        }
    }

    public final void l(ba baVar) {
        b bVar;
        if (this.D) {
            return;
        }
        this.D = true;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.j;
        actionBarOverlayLayout.k();
        ActionMenuView actionMenuView = ((j) actionBarOverlayLayout.e).a.a;
        if (actionMenuView != null && (bVar = actionMenuView.t) != null) {
            bVar.d();
            w0 w0Var = bVar.r;
            if (w0Var != null && w0Var.b()) {
                w0Var.i.dismiss();
            }
        }
        Window.Callback callback = this.e.getCallback();
        if (callback != null && !this.K) {
            callback.onPanelClosed(108, baVar);
        }
        this.D = false;
    }

    public final void m(g2 g2Var, boolean z) {
        f2 f2Var;
        z5 z5Var;
        b bVar;
        if (z && g2Var.a == 0 && (z5Var = this.j) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) z5Var;
            actionBarOverlayLayout.k();
            ActionMenuView actionMenuView = ((j) actionBarOverlayLayout.e).a.a;
            if (actionMenuView != null && (bVar = actionMenuView.t) != null && bVar.h()) {
                l(g2Var.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.d.getSystemService("window");
        if (windowManager != null && g2Var.m && (f2Var = g2Var.e) != null) {
            windowManager.removeView(f2Var);
            if (z) {
                k(g2Var.a, g2Var, null);
            }
        }
        g2Var.k = false;
        g2Var.l = false;
        g2Var.m = false;
        g2Var.f = null;
        g2Var.n = true;
        if (this.F == g2Var) {
            this.F = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x0171 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:84:0x010e  */
    public final boolean n(KeyEvent keyEvent) {
        boolean z;
        a6 a6Var;
        h hVar;
        da daVar;
        boolean z2;
        boolean z3;
        boolean zX;
        ActionMenuView actionMenuView;
        b bVar;
        b bVar2;
        b bVar3;
        Object obj = this.c;
        if (((obj instanceof x8) || (obj instanceof j2)) && this.e.getDecorView() != null) {
            WeakHashMap weakHashMap = ng.a;
        }
        if (keyEvent.getKeyCode() != 82 || !this.f.a.dispatchKeyEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            if (keyEvent.getAction() == 0) {
                if (keyCode == 4) {
                    this.G = (keyEvent.getFlags() & CpioConstants.C_IWUSR) != 0;
                    return false;
                }
                if (keyCode == 82) {
                    if (keyEvent.getRepeatCount() == 0) {
                        g2 g2VarS = s(0);
                        if (!g2VarS.m) {
                            x(g2VarS, keyEvent);
                            return true;
                        }
                    }
                }
                return false;
            }
            if (keyCode != 4) {
                if (keyCode == 82) {
                    if (this.m == null) {
                        g2 g2VarS2 = s(0);
                        z5 z5Var = this.j;
                        Context context = this.d;
                        if (z5Var != null) {
                            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) z5Var;
                            actionBarOverlayLayout.k();
                            Toolbar toolbar = ((j) actionBarOverlayLayout.e).a;
                            if (toolbar.getVisibility() != 0 || (actionMenuView = toolbar.a) == null || !actionMenuView.s || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                z2 = g2VarS2.m;
                                if (!z2 || g2VarS2.l) {
                                    m(g2VarS2, true);
                                    z3 = z2;
                                } else {
                                    if (g2VarS2.k) {
                                        if (g2VarS2.o) {
                                            g2VarS2.k = false;
                                            zX = x(g2VarS2, keyEvent);
                                        } else {
                                            zX = true;
                                        }
                                        if (zX) {
                                            v(g2VarS2, keyEvent);
                                            z3 = true;
                                        }
                                    }
                                    z3 = false;
                                }
                            } else {
                                ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) this.j;
                                actionBarOverlayLayout2.k();
                                ActionMenuView actionMenuView2 = ((j) actionBarOverlayLayout2.e).a.a;
                                if (actionMenuView2 == null || (bVar2 = actionMenuView2.t) == null || !bVar2.h()) {
                                    if (!this.K && x(g2VarS2, keyEvent)) {
                                        ActionBarOverlayLayout actionBarOverlayLayout3 = (ActionBarOverlayLayout) this.j;
                                        actionBarOverlayLayout3.k();
                                        ActionMenuView actionMenuView3 = ((j) actionBarOverlayLayout3.e).a.a;
                                        if (actionMenuView3 != null && (bVar = actionMenuView3.t) != null && bVar.l()) {
                                            z3 = true;
                                        }
                                    }
                                    z3 = false;
                                } else {
                                    ActionBarOverlayLayout actionBarOverlayLayout4 = (ActionBarOverlayLayout) this.j;
                                    actionBarOverlayLayout4.k();
                                    ActionMenuView actionMenuView4 = ((j) actionBarOverlayLayout4.e).a.a;
                                    if (actionMenuView4 == null || (bVar3 = actionMenuView4.t) == null || !bVar3.d()) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                }
                            }
                        } else {
                            z2 = g2VarS2.m;
                            if (z2) {
                            }
                            m(g2VarS2, true);
                            z3 = z2;
                        }
                        if (z3) {
                            AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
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
            boolean z4 = this.G;
            this.G = false;
            g2 g2VarS3 = s(0);
            if (!g2VarS3.m) {
                b1 b1Var = this.m;
                if (b1Var != null) {
                    b1Var.a();
                } else {
                    t();
                    ah ahVar = this.g;
                    if (ahVar == null || (a6Var = ahVar.e) == null || (hVar = ((j) a6Var).a.J) == null || (daVar = hVar.b) == null) {
                        z = false;
                    } else {
                        if (hVar == null) {
                            daVar = null;
                        }
                        if (daVar != null) {
                            daVar.collapseActionView();
                        }
                    }
                    if (z) {
                        return false;
                    }
                }
                z = true;
                if (z) {
                    return false;
                }
            } else if (!z4) {
                m(g2VarS3, true);
                return true;
            }
        }
        return true;
    }

    public final void o(int i) {
        g2 g2VarS = s(i);
        if (g2VarS.h != null) {
            Bundle bundle = new Bundle();
            g2VarS.h.t(bundle);
            if (bundle.size() > 0) {
                g2VarS.p = bundle;
            }
            g2VarS.h.w();
            g2VarS.h.clear();
        }
        g2VarS.o = true;
        g2VarS.n = true;
        if ((i == 108 || i == 0) && this.j != null) {
            g2 g2VarS2 = s(0);
            g2VarS2.k = false;
            x(g2VarS2, null);
        }
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View appCompatRatingBar;
        View view2 = null;
        if (this.X == null) {
            String string = this.d.obtainStyledAttributes(ac.k).getString(114);
            if (string == null) {
                this.X = new e3();
            } else {
                try {
                    this.X = (e3) Class.forName(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.X = new e3();
                }
            }
        }
        e3 e3Var = this.X;
        int i = fg.a;
        e3Var.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ac.A, 0, 0);
        byte b = 4;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes.recycle();
        Context n5Var = (resourceId == 0 || ((context instanceof n5) && ((n5) context).a == resourceId)) ? context : new n5(context, resourceId);
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                b = !str.equals("RatingBar") ? (byte) -1 : (byte) 0;
                break;
            case -1455429095:
                b = !str.equals("CheckedTextView") ? (byte) -1 : (byte) 1;
                break;
            case -1346021293:
                b = !str.equals("MultiAutoCompleteTextView") ? (byte) -1 : (byte) 2;
                break;
            case -938935918:
                b = !str.equals("TextView") ? (byte) -1 : (byte) 3;
                break;
            case -937446323:
                if (!str.equals("ImageButton")) {
                    b = -1;
                }
                break;
            case -658531749:
                b = !str.equals("SeekBar") ? (byte) -1 : (byte) 5;
                break;
            case -339785223:
                b = !str.equals("Spinner") ? (byte) -1 : (byte) 6;
                break;
            case 776382189:
                b = !str.equals("RadioButton") ? (byte) -1 : (byte) 7;
                break;
            case 799298502:
                b = !str.equals("ToggleButton") ? (byte) -1 : (byte) 8;
                break;
            case 1125864064:
                b = !str.equals("ImageView") ? (byte) -1 : (byte) 9;
                break;
            case 1413872058:
                b = !str.equals("AutoCompleteTextView") ? (byte) -1 : (byte) 10;
                break;
            case 1601505219:
                b = !str.equals("CheckBox") ? (byte) -1 : ConstantPoolEntry.CP_InterfaceMethodref;
                break;
            case 1666676343:
                b = !str.equals("EditText") ? (byte) -1 : ConstantPoolEntry.CP_NameAndType;
                break;
            case 2001146706:
                b = !str.equals("Button") ? (byte) -1 : (byte) 13;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                appCompatRatingBar = new AppCompatRatingBar(n5Var, attributeSet);
                break;
            case 1:
                appCompatRatingBar = new AppCompatCheckedTextView(n5Var, attributeSet);
                break;
            case 2:
                appCompatRatingBar = new AppCompatMultiAutoCompleteTextView(n5Var, attributeSet);
                break;
            case 3:
                appCompatRatingBar = new AppCompatTextView(n5Var, attributeSet);
                break;
            case 4:
                appCompatRatingBar = new AppCompatImageButton(n5Var, attributeSet);
                break;
            case 5:
                appCompatRatingBar = new AppCompatSeekBar(n5Var, attributeSet);
                break;
            case 6:
                appCompatRatingBar = new AppCompatSpinner(n5Var, attributeSet);
                break;
            case 7:
                appCompatRatingBar = new AppCompatRadioButton(n5Var, attributeSet);
                break;
            case 8:
                appCompatRatingBar = new AppCompatToggleButton(n5Var, attributeSet);
                break;
            case 9:
                appCompatRatingBar = new AppCompatImageView(n5Var, attributeSet);
                break;
            case 10:
                appCompatRatingBar = new AppCompatAutoCompleteTextView(n5Var, attributeSet);
                break;
            case 11:
                appCompatRatingBar = new AppCompatCheckBox(n5Var, attributeSet);
                break;
            case 12:
                appCompatRatingBar = new AppCompatEditText(n5Var, attributeSet);
                break;
            case ErrorCode.APP_CALL_LIMITED /* 13 */:
                appCompatRatingBar = new AppCompatButton(n5Var, attributeSet);
                break;
            default:
                appCompatRatingBar = null;
                break;
        }
        if (appCompatRatingBar == null && context != n5Var) {
            Object[] objArr = e3Var.a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = n5Var;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i2 = 0;
                    while (true) {
                        String[] strArr = e3.d;
                        if (i2 < 3) {
                            View viewA = e3Var.a(n5Var, str, strArr[i2]);
                            if (viewA != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = viewA;
                            } else {
                                i2++;
                            }
                        } else {
                            objArr[0] = null;
                            objArr[1] = null;
                        }
                    }
                } else {
                    View viewA2 = e3Var.a(n5Var, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = viewA2;
                }
            } catch (Exception unused) {
                objArr[0] = null;
                objArr[1] = null;
            } catch (Throwable th2) {
                objArr[0] = null;
                objArr[1] = null;
                throw th2;
            }
            appCompatRatingBar = view2;
        }
        if (appCompatRatingBar != null) {
            Context context2 = appCompatRatingBar.getContext();
            if (context2 instanceof ContextWrapper) {
                WeakHashMap weakHashMap = ng.a;
                if (appCompatRatingBar.hasOnClickListeners()) {
                    TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, e3.c);
                    String string2 = typedArrayObtainStyledAttributes2.getString(0);
                    if (string2 != null) {
                        d3 d3Var = new d3();
                        d3Var.a = appCompatRatingBar;
                        d3Var.b = string2;
                        VarHandle.storeStoreFence();
                        appCompatRatingBar.setOnClickListener(d3Var);
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                }
            }
        }
        return appCompatRatingBar;
    }

    public final void p() {
        ViewGroup viewGroup;
        if (this.s) {
            return;
        }
        Context context = this.d;
        int[] iArr = ac.k;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(115)) {
            typedArrayObtainStyledAttributes.recycle();
            k3.k("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        int i = 0;
        int i2 = 1;
        if (typedArrayObtainStyledAttributes.getBoolean(124, false)) {
            f(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(115, false)) {
            f(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(116, false)) {
            f(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            f(10);
        }
        this.B = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        q();
        this.e.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.C) {
            viewGroup = this.A ? (ViewGroup) layoutInflaterFrom.inflate(com.oplus.romupdate.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(com.oplus.romupdate.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.B) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.oplus.romupdate.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.z = false;
            this.y = false;
        } else if (this.y) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.oplus.romupdate.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new n5(context, typedValue.resourceId) : context).inflate(com.oplus.romupdate.R.layout.abc_screen_toolbar, (ViewGroup) null);
            z5 z5Var = (z5) viewGroup.findViewById(com.oplus.romupdate.R.id.decor_content_parent);
            this.j = z5Var;
            Window.Callback callback = this.e.getCallback();
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) z5Var;
            actionBarOverlayLayout.k();
            ((j) actionBarOverlayLayout.e).k = callback;
            if (this.z) {
                ((ActionBarOverlayLayout) this.j).j(109);
            }
            if (this.w) {
                ((ActionBarOverlayLayout) this.j).j(2);
            }
            if (this.x) {
                ((ActionBarOverlayLayout) this.j).j(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.y + ", windowActionBarOverlay: " + this.z + ", android:windowIsFloating: " + this.B + ", windowActionModeOverlay: " + this.A + ", windowNoTitle: " + this.C + " }");
        }
        z1 z1Var = new z1(i);
        z1Var.b = this;
        VarHandle.storeStoreFence();
        WeakHashMap weakHashMap = ng.a;
        jg jgVar = new jg();
        jgVar.a = z1Var;
        VarHandle.storeStoreFence();
        viewGroup.setOnApplyWindowInsetsListener(jgVar);
        if (this.j == null) {
            this.u = (TextView) viewGroup.findViewById(com.oplus.romupdate.R.id.title);
        }
        Method method = wg.a;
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
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.oplus.romupdate.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.e.findViewById(R.id.content);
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
        this.e.setContentView(viewGroup);
        z1 z1Var2 = new z1(i2);
        z1Var2.b = this;
        VarHandle.storeStoreFence();
        contentFrameLayout.h = z1Var2;
        this.t = viewGroup;
        Object obj = this.c;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.i;
        if (!TextUtils.isEmpty(title)) {
            z5 z5Var2 = this.j;
            if (z5Var2 != null) {
                ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) z5Var2;
                actionBarOverlayLayout2.k();
                j jVar = (j) actionBarOverlayLayout2.e;
                if (!jVar.g) {
                    jVar.h = title;
                    if ((jVar.b & 8) != 0) {
                        jVar.a.w(title);
                    }
                }
            } else {
                ah ahVar = this.g;
                if (ahVar != null) {
                    j jVar2 = (j) ahVar.e;
                    if (!jVar2.g) {
                        jVar2.h = title;
                        if ((jVar2.b & 8) != 0) {
                            jVar2.a.w(title);
                        }
                    }
                } else {
                    TextView textView = this.u;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.t.findViewById(R.id.content);
        View decorView = this.e.getDecorView();
        contentFrameLayout2.g.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        WeakHashMap weakHashMap2 = ng.a;
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        if (contentFrameLayout2.a == null) {
            contentFrameLayout2.a = new TypedValue();
        }
        typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.a);
        if (contentFrameLayout2.b == null) {
            contentFrameLayout2.b = new TypedValue();
        }
        typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.b);
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            if (contentFrameLayout2.c == null) {
                contentFrameLayout2.c = new TypedValue();
            }
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.c);
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            if (contentFrameLayout2.d == null) {
                contentFrameLayout2.d = new TypedValue();
            }
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.d);
        }
        if (typedArrayObtainStyledAttributes2.hasValue(118)) {
            if (contentFrameLayout2.e == null) {
                contentFrameLayout2.e = new TypedValue();
            }
            typedArrayObtainStyledAttributes2.getValue(118, contentFrameLayout2.e);
        }
        if (typedArrayObtainStyledAttributes2.hasValue(119)) {
            if (contentFrameLayout2.f == null) {
                contentFrameLayout2.f = new TypedValue();
            }
            typedArrayObtainStyledAttributes2.getValue(119, contentFrameLayout2.f);
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.s = true;
        g2 g2VarS = s(0);
        if (this.K || g2VarS.h != null) {
            return;
        }
        u(108);
    }

    public final void q() {
        if (this.e == null) {
            Object obj = this.c;
            if (obj instanceof Activity) {
                j(((Activity) obj).getWindow());
            }
        }
        if (this.e != null) {
            return;
        }
        k3.k("We have not been given a Window");
    }

    public final e2 r(Context context) {
        if (this.P == null) {
            if (hf.d == null) {
                Context applicationContext = context.getApplicationContext();
                LocationManager locationManager = (LocationManager) applicationContext.getSystemService("location");
                hf hfVar = new hf();
                hfVar.c = new gf();
                hfVar.a = applicationContext;
                hfVar.b = locationManager;
                VarHandle.storeStoreFence();
                hf.d = hfVar;
            }
            this.P = new c2(this, hf.d);
        }
        return this.P;
    }

    public final g2 s(int i) {
        g2[] g2VarArr = this.E;
        if (g2VarArr == null || g2VarArr.length <= i) {
            g2[] g2VarArr2 = new g2[i + 1];
            if (g2VarArr != null) {
                System.arraycopy(g2VarArr, 0, g2VarArr2, 0, g2VarArr.length);
            }
            this.E = g2VarArr2;
            g2VarArr = g2VarArr2;
        }
        g2 g2Var = g2VarArr[i];
        if (g2Var != null) {
            return g2Var;
        }
        g2 g2Var2 = new g2();
        g2Var2.a = i;
        g2Var2.n = false;
        g2VarArr[i] = g2Var2;
        return g2Var2;
    }

    public final void t() {
        p();
        if (this.y && this.g == null) {
            Object obj = this.c;
            int i = 1;
            int i2 = 0;
            if (obj instanceof Activity) {
                boolean z = this.z;
                ah ahVar = new ah();
                new ArrayList();
                ahVar.m = new ArrayList();
                ahVar.n = 0;
                ahVar.o = true;
                ahVar.r = true;
                ahVar.v = new yg(ahVar, i2);
                ahVar.w = new yg(ahVar, i);
                ahVar.x = new g0(ahVar);
                View decorView = ((Activity) obj).getWindow().getDecorView();
                ahVar.c(decorView);
                if (!z) {
                    ahVar.g = decorView.findViewById(R.id.content);
                }
                VarHandle.storeStoreFence();
                this.g = ahVar;
            } else if (obj instanceof Dialog) {
                ah ahVar2 = new ah();
                new ArrayList();
                ahVar2.m = new ArrayList();
                ahVar2.n = 0;
                ahVar2.o = true;
                ahVar2.r = true;
                ahVar2.v = new yg(ahVar2, i2);
                ahVar2.w = new yg(ahVar2, i);
                ahVar2.x = new g0(ahVar2);
                ahVar2.c(((Dialog) obj).getWindow().getDecorView());
                VarHandle.storeStoreFence();
                this.g = ahVar2;
            }
            ah ahVar3 = this.g;
            if (ahVar3 != null) {
                ahVar3.d(this.U);
            }
        }
    }

    public final void u(int i) {
        this.S = (1 << i) | this.S;
        if (this.R) {
            return;
        }
        View decorView = this.e.getDecorView();
        WeakHashMap weakHashMap = ng.a;
        decorView.postOnAnimation(this.T);
        this.R = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x0177, code lost:
    
        if (r13.f.getCount() > 0) goto L88;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v(defpackage.g2 r14, android.view.KeyEvent r15) {
        /*
            Method dump skipped, instruction units count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h2.v(g2, android.view.KeyEvent):void");
    }

    public final boolean w(g2 g2Var, int i, KeyEvent keyEvent) {
        ba baVar;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((g2Var.k || x(g2Var, keyEvent)) && (baVar = g2Var.h) != null) {
            return baVar.performShortcut(i, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00da  */
    /* JADX WARN: Code duplicated, block: B:68:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:71:0x0102 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0104  */
    /* JADX WARN: Code duplicated, block: B:79:0x0119  */
    public final boolean x(g2 g2Var, KeyEvent keyEvent) {
        ba baVar;
        z5 z5Var;
        z5 z5Var2;
        Resources.Theme themeNewTheme;
        z5 z5Var3;
        z5 z5Var4;
        if (!this.K) {
            boolean z = g2Var.k;
            int i = g2Var.a;
            if (z) {
                return true;
            }
            g2 g2Var2 = this.F;
            if (g2Var2 != null && g2Var2 != g2Var) {
                m(g2Var2, false);
            }
            Window.Callback callback = this.e.getCallback();
            if (callback != null) {
                g2Var.g = callback.onCreatePanelView(i);
            }
            boolean z2 = i == 0 || i == 108;
            if (z2 && (z5Var4 = this.j) != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) z5Var4;
                actionBarOverlayLayout.k();
                ((j) actionBarOverlayLayout.e).l = true;
            }
            if (g2Var.g == null) {
                ba baVar2 = g2Var.h;
                if (baVar2 == null || g2Var.o) {
                    if (baVar2 == null) {
                        Context context = this.d;
                        if ((i == 0 || i == 108) && this.j != null) {
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme theme = context.getTheme();
                            theme.resolveAttribute(com.oplus.romupdate.R.attr.actionBarTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                                themeNewTheme.resolveAttribute(com.oplus.romupdate.R.attr.actionBarWidgetTheme, typedValue, true);
                            } else {
                                theme.resolveAttribute(com.oplus.romupdate.R.attr.actionBarWidgetTheme, typedValue, true);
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
                                n5 n5Var = new n5(context, 0);
                                n5Var.getTheme().setTo(themeNewTheme);
                                context = n5Var;
                            }
                        }
                        ba baVar3 = new ba(context);
                        baVar3.e = this;
                        ba baVar4 = g2Var.h;
                        if (baVar3 != baVar4) {
                            if (baVar4 != null) {
                                baVar4.r(g2Var.i);
                            }
                            g2Var.h = baVar3;
                            h9 h9Var = g2Var.i;
                            if (h9Var != null) {
                                baVar3.b(h9Var, baVar3.a);
                            }
                        }
                        if (g2Var.h != null) {
                            if (z2 && (z5Var2 = this.j) != null) {
                                if (this.k == null) {
                                    z1 z1Var = new z1(2);
                                    z1Var.b = this;
                                    VarHandle.storeStoreFence();
                                    this.k = z1Var;
                                }
                                ((ActionBarOverlayLayout) z5Var2).m(g2Var.h, this.k);
                            }
                            g2Var.h.w();
                            if (callback.onCreatePanelMenu(i, g2Var.h)) {
                                g2Var.o = false;
                            } else {
                                baVar = g2Var.h;
                                if (baVar != null) {
                                    if (baVar != null) {
                                        baVar.r(g2Var.i);
                                    }
                                    g2Var.h = null;
                                }
                                if (z2 && (z5Var = this.j) != null) {
                                    ((ActionBarOverlayLayout) z5Var).m(null, this.k);
                                }
                            }
                        }
                    } else {
                        if (z2) {
                            if (this.k == null) {
                                z1 z1Var2 = new z1(2);
                                z1Var2.b = this;
                                VarHandle.storeStoreFence();
                                this.k = z1Var2;
                            }
                            ((ActionBarOverlayLayout) z5Var2).m(g2Var.h, this.k);
                        }
                        g2Var.h.w();
                        if (callback.onCreatePanelMenu(i, g2Var.h)) {
                            baVar = g2Var.h;
                            if (baVar != null) {
                                if (baVar != null) {
                                    baVar.r(g2Var.i);
                                }
                                g2Var.h = null;
                            }
                            if (z2) {
                                ((ActionBarOverlayLayout) z5Var).m(null, this.k);
                            }
                        } else {
                            g2Var.o = false;
                        }
                    }
                }
                g2Var.h.w();
                Bundle bundle = g2Var.p;
                if (bundle != null) {
                    g2Var.h.s(bundle);
                    g2Var.p = null;
                }
                if (!callback.onPreparePanel(0, g2Var.g, g2Var.h)) {
                    if (z2 && (z5Var3 = this.j) != null) {
                        ((ActionBarOverlayLayout) z5Var3).m(null, this.k);
                    }
                    g2Var.h.v();
                    return false;
                }
                g2Var.h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                g2Var.h.v();
            }
            g2Var.k = true;
            g2Var.l = false;
            this.F = g2Var;
            return true;
        }
        return false;
    }

    public final void y() {
        if (this.s) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
