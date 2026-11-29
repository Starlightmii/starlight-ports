package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$bool;
import androidx.appcompat.R$id;
import androidx.appcompat.R$styleable;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.j1;
import androidx.appcompat.widget.v3;
import androidx.appcompat.widget.w3;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class w0 extends c implements androidx.appcompat.widget.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ActionBarOverlayLayout f436c;
    public ActionBarContainer d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j1 f437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ActionBarContextView f438f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f439g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f440h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public v0 f441i;
    public v0 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public r8.y f442k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f443l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f444m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f445n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f446o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f447p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f448q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f449r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f450s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public g.j f451t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f452u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f453v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final u0 f454w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final u0 f455x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final y8.c f456y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final AccelerateInterpolator f433z = new AccelerateInterpolator();
    public static final DecelerateInterpolator A = new DecelerateInterpolator();

    public w0(Activity activity, boolean z10) {
        new ArrayList();
        this.f444m = new ArrayList();
        this.f445n = 0;
        this.f446o = true;
        this.f450s = true;
        this.f454w = new u0(this, 0);
        int i7 = 1;
        this.f455x = new u0(this, i7);
        this.f456y = new y8.c(i7, this);
        View decorView = activity.getWindow().getDecorView();
        c(decorView);
        if (z10) {
            return;
        }
        this.f439g = decorView.findViewById(R.id.content);
    }

    public final void a(boolean z10) {
        i0.u0 u0VarI;
        i0.u0 u0VarI2;
        if (z10) {
            if (!this.f449r) {
                this.f449r = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f436c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                e(false);
            }
        } else if (this.f449r) {
            this.f449r = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f436c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            e(false);
        }
        if (!this.d.isLaidOut()) {
            if (z10) {
                ((w3) this.f437e).f882a.setVisibility(4);
                this.f438f.setVisibility(0);
                return;
            } else {
                ((w3) this.f437e).f882a.setVisibility(0);
                this.f438f.setVisibility(8);
                return;
            }
        }
        if (z10) {
            w3 w3Var = (w3) this.f437e;
            u0VarI = i0.o0.a(w3Var.f882a);
            u0VarI.a(0.0f);
            u0VarI.c(100L);
            u0VarI.d(new v3(w3Var, 4));
            u0VarI2 = this.f438f.i(0, 200L);
        } else {
            w3 w3Var2 = (w3) this.f437e;
            i0.u0 u0VarA = i0.o0.a(w3Var2.f882a);
            u0VarA.a(1.0f);
            u0VarA.c(200L);
            u0VarA.d(new v3(w3Var2, 0));
            u0VarI = this.f438f.i(8, 100L);
            u0VarI2 = u0VarA;
        }
        g.j jVar = new g.j();
        ArrayList arrayList = jVar.f5834a;
        arrayList.add(u0VarI);
        View view = (View) u0VarI.f6338a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) u0VarI2.f6338a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(u0VarI2);
        jVar.b();
    }

    public final Context b() {
        if (this.f435b == null) {
            TypedValue typedValue = new TypedValue();
            this.f434a.getTheme().resolveAttribute(R$attr.actionBarWidgetTheme, typedValue, true);
            int i7 = typedValue.resourceId;
            if (i7 != 0) {
                this.f435b = new ContextThemeWrapper(this.f434a, i7);
            } else {
                this.f435b = this.f434a;
            }
        }
        return this.f435b;
    }

    public final void c(View view) {
        j1 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(R$id.decor_content_parent);
        this.f436c = actionBarOverlayLayout;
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
        this.f437e = wrapper;
        this.f438f = (ActionBarContextView) view.findViewById(R$id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(R$id.action_bar_container);
        this.d = actionBarContainer;
        j1 j1Var = this.f437e;
        if (j1Var == null || this.f438f == null || actionBarContainer == null) {
            throw new IllegalStateException(w0.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        Context context = ((w3) j1Var).f882a.getContext();
        this.f434a = context;
        if ((((w3) this.f437e).f883b & 4) != 0) {
            this.f440h = true;
        }
        androidx.emoji2.text.l lVarB = androidx.emoji2.text.l.b(context);
        int i7 = lVarB.f1397a.getApplicationInfo().targetSdkVersion;
        this.f437e.getClass();
        d(lVarB.f1397a.getResources().getBoolean(R$bool.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.f434a.obtainStyledAttributes(null, R$styleable.ActionBar, R$attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.ActionBar_hideOnContentScroll, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f436c;
            if (!actionBarOverlayLayout2.f493g) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.f453v = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ActionBar_elevation, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap weakHashMap = i0.o0.f6329a;
            i0.f0.s(actionBarContainer2, dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void d(boolean z10) {
        if (z10) {
            this.d.setTabContainer(null);
            ((w3) this.f437e).getClass();
        } else {
            ((w3) this.f437e).getClass();
            this.d.setTabContainer(null);
        }
        this.f437e.getClass();
        ((w3) this.f437e).f882a.setCollapsible(false);
        this.f436c.setHasNonEmbeddedTabs(false);
    }

    public final void e(boolean z10) {
        boolean z11 = this.f449r || !(this.f447p || this.f448q);
        View view = this.f439g;
        y8.c cVar = this.f456y;
        if (!z11) {
            if (this.f450s) {
                this.f450s = false;
                g.j jVar = this.f451t;
                if (jVar != null) {
                    jVar.a();
                }
                int i7 = this.f445n;
                u0 u0Var = this.f454w;
                if (i7 != 0 || (!this.f452u && !z10)) {
                    u0Var.onAnimationEnd();
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                g.j jVar2 = new g.j();
                float f2 = -this.d.getHeight();
                if (z10) {
                    int[] iArr = {0, 0};
                    this.d.getLocationInWindow(iArr);
                    f2 -= iArr[1];
                }
                i0.u0 u0VarA = i0.o0.a(this.d);
                u0VarA.e(f2);
                View view2 = (View) u0VarA.f6338a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(cVar != null ? new com.airbnb.lottie.v(cVar, view2) : null);
                }
                boolean z12 = jVar2.f5837e;
                ArrayList arrayList = jVar2.f5834a;
                if (!z12) {
                    arrayList.add(u0VarA);
                }
                if (this.f446o && view != null) {
                    i0.u0 u0VarA2 = i0.o0.a(view);
                    u0VarA2.e(f2);
                    if (!jVar2.f5837e) {
                        arrayList.add(u0VarA2);
                    }
                }
                AccelerateInterpolator accelerateInterpolator = f433z;
                boolean z13 = jVar2.f5837e;
                if (!z13) {
                    jVar2.f5836c = accelerateInterpolator;
                }
                if (!z13) {
                    jVar2.f5835b = 250L;
                }
                if (!z13) {
                    jVar2.d = u0Var;
                }
                this.f451t = jVar2;
                jVar2.b();
                return;
            }
            return;
        }
        if (this.f450s) {
            return;
        }
        this.f450s = true;
        g.j jVar3 = this.f451t;
        if (jVar3 != null) {
            jVar3.a();
        }
        this.d.setVisibility(0);
        int i10 = this.f445n;
        u0 u0Var2 = this.f455x;
        if (i10 == 0 && (this.f452u || z10)) {
            this.d.setTranslationY(0.0f);
            float f10 = -this.d.getHeight();
            if (z10) {
                int[] iArr2 = {0, 0};
                this.d.getLocationInWindow(iArr2);
                f10 -= iArr2[1];
            }
            this.d.setTranslationY(f10);
            g.j jVar4 = new g.j();
            i0.u0 u0VarA3 = i0.o0.a(this.d);
            u0VarA3.e(0.0f);
            View view3 = (View) u0VarA3.f6338a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(cVar != null ? new com.airbnb.lottie.v(cVar, view3) : null);
            }
            boolean z14 = jVar4.f5837e;
            ArrayList arrayList2 = jVar4.f5834a;
            if (!z14) {
                arrayList2.add(u0VarA3);
            }
            if (this.f446o && view != null) {
                view.setTranslationY(f10);
                i0.u0 u0VarA4 = i0.o0.a(view);
                u0VarA4.e(0.0f);
                if (!jVar4.f5837e) {
                    arrayList2.add(u0VarA4);
                }
            }
            DecelerateInterpolator decelerateInterpolator = A;
            boolean z15 = jVar4.f5837e;
            if (!z15) {
                jVar4.f5836c = decelerateInterpolator;
            }
            if (!z15) {
                jVar4.f5835b = 250L;
            }
            if (!z15) {
                jVar4.d = u0Var2;
            }
            this.f451t = jVar4;
            jVar4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.f446o && view != null) {
                view.setTranslationY(0.0f);
            }
            u0Var2.onAnimationEnd();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f436c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = i0.o0.f6329a;
            i0.d0.c(actionBarOverlayLayout);
        }
    }

    public w0(Dialog dialog) {
        new ArrayList();
        this.f444m = new ArrayList();
        this.f445n = 0;
        this.f446o = true;
        this.f450s = true;
        this.f454w = new u0(this, 0);
        int i7 = 1;
        this.f455x = new u0(this, i7);
        this.f456y = new y8.c(i7, this);
        c(dialog.getWindow().getDecorView());
    }
}
