package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$bool;
import androidx.appcompat.R$id;
import androidx.appcompat.R$styleable;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.j1;
import androidx.appcompat.widget.x3;
import androidx.appcompat.widget.y3;
import androidx.core.view.y0;
import androidx.core.view.z0;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class v0 extends o9.e implements androidx.appcompat.widget.e {
    public static final AccelerateInterpolator M = new AccelerateInterpolator();
    public static final DecelerateInterpolator N = new DecelerateInterpolator();
    public int A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public g.j G;
    public boolean H;
    public boolean I;
    public final t0 J;
    public final t0 K;
    public final sc.c L;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Context f522n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Context f523o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ActionBarOverlayLayout f524p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ActionBarContainer f525q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public j1 f526r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ActionBarContextView f527s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final View f528t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f529u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public u0 f530v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public u0 f531w;
    public aa.g x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f532y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ArrayList f533z;

    public v0(Activity activity, boolean z10) {
        new ArrayList();
        this.f533z = new ArrayList();
        this.A = 0;
        this.B = true;
        this.F = true;
        this.J = new t0(this, 0);
        this.K = new t0(this, 1);
        this.L = new sc.c(this);
        View decorView = activity.getWindow().getDecorView();
        r0(decorView);
        if (z10) {
            return;
        }
        this.f528t = decorView.findViewById(R.id.content);
    }

    @Override // o9.e
    public final void G() {
        s0(ta.c.c(this.f522n).f13185a.getResources().getBoolean(R$bool.abc_action_bar_embed_tabs));
    }

    @Override // o9.e
    public final boolean I(int i9, KeyEvent keyEvent) {
        MenuBuilder menuBuilder;
        u0 u0Var = this.f530v;
        if (u0Var == null || (menuBuilder = u0Var.d) == null) {
            return false;
        }
        menuBuilder.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuBuilder.performShortcut(i9, keyEvent, 0);
    }

    @Override // o9.e
    public final void b0(boolean z10) {
        if (this.f529u) {
            return;
        }
        c0(z10);
    }

    @Override // o9.e
    public final void c0(boolean z10) {
        int i9 = z10 ? 4 : 0;
        y3 y3Var = (y3) this.f526r;
        int i10 = y3Var.f900b;
        this.f529u = true;
        y3Var.a((i9 & 4) | (i10 & (-5)));
    }

    @Override // o9.e
    public final void d0() {
        y3 y3Var = (y3) this.f526r;
        y3Var.a(y3Var.f900b & (-9));
    }

    @Override // o9.e
    public final void f0(boolean z10) {
        g.j jVar;
        this.H = z10;
        if (z10 || (jVar = this.G) == null) {
            return;
        }
        jVar.a();
    }

    @Override // o9.e
    public final void g0(String str) {
        y3 y3Var = (y3) this.f526r;
        y3Var.f903g = true;
        y3Var.f904h = str;
        if ((y3Var.f900b & 8) != 0) {
            Toolbar toolbar = y3Var.f899a;
            toolbar.setTitle(str);
            if (y3Var.f903g) {
                androidx.core.view.t0.k(toolbar.getRootView(), str);
            }
        }
    }

    @Override // o9.e
    public final void h0(CharSequence charSequence) {
        y3 y3Var = (y3) this.f526r;
        if (y3Var.f903g) {
            return;
        }
        y3Var.f904h = charSequence;
        if ((y3Var.f900b & 8) != 0) {
            Toolbar toolbar = y3Var.f899a;
            toolbar.setTitle(charSequence);
            if (y3Var.f903g) {
                androidx.core.view.t0.k(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // o9.e
    public final void i0() {
        if (this.C) {
            this.C = false;
            t0(false);
        }
    }

    @Override // o9.e
    public final g.a j0(aa.g gVar) {
        u0 u0Var = this.f530v;
        if (u0Var != null) {
            u0Var.a();
        }
        this.f524p.setHideOnContentScrollEnabled(false);
        this.f527s.e();
        u0 u0Var2 = new u0(this, this.f527s.getContext(), gVar);
        MenuBuilder menuBuilder = u0Var2.d;
        menuBuilder.stopDispatchingItemsChanged();
        try {
            boolean zG = ((cb.a) u0Var2.f517e.f195b).g(u0Var2, menuBuilder);
            menuBuilder.startDispatchingItemsChanged();
            if (!zG) {
                return null;
            }
            this.f530v = u0Var2;
            u0Var2.g();
            this.f527s.c(u0Var2);
            q0(true);
            return u0Var2;
        } catch (Throwable th) {
            menuBuilder.startDispatchingItemsChanged();
            throw th;
        }
    }

    @Override // o9.e
    public final boolean k() {
        j1 j1Var = this.f526r;
        if (j1Var == null || !((y3) j1Var).f899a.hasExpandedActionView()) {
            return false;
        }
        ((y3) this.f526r).f899a.collapseActionView();
        return true;
    }

    @Override // o9.e
    public final void l(boolean z10) {
        if (z10 == this.f532y) {
            return;
        }
        this.f532y = z10;
        ArrayList arrayList = this.f533z;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    public final void q0(boolean z10) {
        z0 z0VarI;
        z0 z0VarI2;
        if (z10) {
            if (!this.E) {
                this.E = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f524p;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                t0(false);
            }
        } else if (this.E) {
            this.E = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f524p;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            t0(false);
        }
        ActionBarContainer actionBarContainer = this.f525q;
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        if (!androidx.core.view.h0.c(actionBarContainer)) {
            if (z10) {
                ((y3) this.f526r).f899a.setVisibility(4);
                this.f527s.setVisibility(0);
                return;
            } else {
                ((y3) this.f526r).f899a.setVisibility(0);
                this.f527s.setVisibility(8);
                return;
            }
        }
        if (z10) {
            y3 y3Var = (y3) this.f526r;
            z0VarI = androidx.core.view.t0.a(y3Var.f899a);
            z0VarI.a(0.0f);
            z0VarI.c(100L);
            z0VarI.d(new x3(y3Var, 4));
            z0VarI2 = this.f527s.i(0, 200L);
        } else {
            y3 y3Var2 = (y3) this.f526r;
            z0 z0VarA = androidx.core.view.t0.a(y3Var2.f899a);
            z0VarA.a(1.0f);
            z0VarA.c(200L);
            z0VarA.d(new x3(y3Var2, 0));
            z0VarI = this.f527s.i(8, 100L);
            z0VarI2 = z0VarA;
        }
        g.j jVar = new g.j();
        ArrayList arrayList = jVar.f9012a;
        arrayList.add(z0VarI);
        View view = (View) z0VarI.f1417a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) z0VarI2.f1417a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(z0VarI2);
        jVar.b();
    }

    @Override // o9.e
    public final int r() {
        return ((y3) this.f526r).f900b;
    }

    public final void r0(View view) {
        j1 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(R$id.decor_content_parent);
        this.f524p = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(R$id.action_bar);
        if (callbackFindViewById instanceof j1) {
            wrapper = (j1) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.f526r = wrapper;
        this.f527s = (ActionBarContextView) view.findViewById(R$id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(R$id.action_bar_container);
        this.f525q = actionBarContainer;
        j1 j1Var = this.f526r;
        if (j1Var == null || this.f527s == null || actionBarContainer == null) {
            throw new IllegalStateException(v0.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        Context context = ((y3) j1Var).f899a.getContext();
        this.f522n = context;
        if ((((y3) this.f526r).f900b & 4) != 0) {
            this.f529u = true;
        }
        ta.c cVarC = ta.c.c(context);
        int i9 = cVarC.f13185a.getApplicationInfo().targetSdkVersion;
        this.f526r.getClass();
        s0(cVarC.f13185a.getResources().getBoolean(R$bool.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.f522n.obtainStyledAttributes(null, R$styleable.ActionBar, R$attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.ActionBar_hideOnContentScroll, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f524p;
            if (!actionBarOverlayLayout2.f573h) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.I = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ActionBar_elevation, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.f525q;
            WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
            androidx.core.view.k0.s(actionBarContainer2, dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void s0(boolean z10) {
        if (z10) {
            this.f525q.setTabContainer(null);
            ((y3) this.f526r).getClass();
        } else {
            ((y3) this.f526r).getClass();
            this.f525q.setTabContainer(null);
        }
        this.f526r.getClass();
        ((y3) this.f526r).f899a.setCollapsible(false);
        this.f524p.setHasNonEmbeddedTabs(false);
    }

    public final void t0(boolean z10) {
        boolean z11 = this.E || !(this.C || this.D);
        View view = this.f528t;
        sc.c cVar = this.L;
        if (!z11) {
            if (this.F) {
                this.F = false;
                g.j jVar = this.G;
                if (jVar != null) {
                    jVar.a();
                }
                int i9 = this.A;
                t0 t0Var = this.J;
                if (i9 != 0 || (!this.H && !z10)) {
                    t0Var.a();
                    return;
                }
                this.f525q.setAlpha(1.0f);
                this.f525q.setTransitioning(true);
                g.j jVar2 = new g.j();
                float f3 = -this.f525q.getHeight();
                if (z10) {
                    int[] iArr = {0, 0};
                    this.f525q.getLocationInWindow(iArr);
                    f3 -= iArr[1];
                }
                z0 z0VarA = androidx.core.view.t0.a(this.f525q);
                z0VarA.e(f3);
                View view2 = (View) z0VarA.f1417a.get();
                if (view2 != null) {
                    y0.a(view2.animate(), cVar != null ? new m2.g(cVar, view2) : null);
                }
                boolean z12 = jVar2.f9014e;
                ArrayList arrayList = jVar2.f9012a;
                if (!z12) {
                    arrayList.add(z0VarA);
                }
                if (this.B && view != null) {
                    z0 z0VarA2 = androidx.core.view.t0.a(view);
                    z0VarA2.e(f3);
                    if (!jVar2.f9014e) {
                        arrayList.add(z0VarA2);
                    }
                }
                AccelerateInterpolator accelerateInterpolator = M;
                boolean z13 = jVar2.f9014e;
                if (!z13) {
                    jVar2.c = accelerateInterpolator;
                }
                if (!z13) {
                    jVar2.f9013b = 250L;
                }
                if (!z13) {
                    jVar2.d = t0Var;
                }
                this.G = jVar2;
                jVar2.b();
                return;
            }
            return;
        }
        if (this.F) {
            return;
        }
        this.F = true;
        g.j jVar3 = this.G;
        if (jVar3 != null) {
            jVar3.a();
        }
        this.f525q.setVisibility(0);
        int i10 = this.A;
        t0 t0Var2 = this.K;
        if (i10 == 0 && (this.H || z10)) {
            this.f525q.setTranslationY(0.0f);
            float f10 = -this.f525q.getHeight();
            if (z10) {
                int[] iArr2 = {0, 0};
                this.f525q.getLocationInWindow(iArr2);
                f10 -= iArr2[1];
            }
            this.f525q.setTranslationY(f10);
            g.j jVar4 = new g.j();
            z0 z0VarA3 = androidx.core.view.t0.a(this.f525q);
            z0VarA3.e(0.0f);
            View view3 = (View) z0VarA3.f1417a.get();
            if (view3 != null) {
                y0.a(view3.animate(), cVar != null ? new m2.g(cVar, view3) : null);
            }
            boolean z14 = jVar4.f9014e;
            ArrayList arrayList2 = jVar4.f9012a;
            if (!z14) {
                arrayList2.add(z0VarA3);
            }
            if (this.B && view != null) {
                view.setTranslationY(f10);
                z0 z0VarA4 = androidx.core.view.t0.a(view);
                z0VarA4.e(0.0f);
                if (!jVar4.f9014e) {
                    arrayList2.add(z0VarA4);
                }
            }
            DecelerateInterpolator decelerateInterpolator = N;
            boolean z15 = jVar4.f9014e;
            if (!z15) {
                jVar4.c = decelerateInterpolator;
            }
            if (!z15) {
                jVar4.f9013b = 250L;
            }
            if (!z15) {
                jVar4.d = t0Var2;
            }
            this.G = jVar4;
            jVar4.b();
        } else {
            this.f525q.setAlpha(1.0f);
            this.f525q.setTranslationY(0.0f);
            if (this.B && view != null) {
                view.setTranslationY(0.0f);
            }
            t0Var2.a();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f524p;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
            androidx.core.view.i0.c(actionBarOverlayLayout);
        }
    }

    @Override // o9.e
    public final Context v() {
        if (this.f523o == null) {
            TypedValue typedValue = new TypedValue();
            this.f522n.getTheme().resolveAttribute(R$attr.actionBarWidgetTheme, typedValue, true);
            int i9 = typedValue.resourceId;
            if (i9 != 0) {
                this.f523o = new ContextThemeWrapper(this.f522n, i9);
            } else {
                this.f523o = this.f522n;
            }
        }
        return this.f523o;
    }

    @Override // o9.e
    public final void x() {
        if (this.C) {
            return;
        }
        this.C = true;
        t0(false);
    }

    public v0(Dialog dialog) {
        new ArrayList();
        this.f533z = new ArrayList();
        this.A = 0;
        this.B = true;
        this.F = true;
        this.J = new t0(this, 0);
        this.K = new t0(this, 1);
        this.L = new sc.c(this);
        r0(dialog.getWindow().getDecorView());
    }
}
