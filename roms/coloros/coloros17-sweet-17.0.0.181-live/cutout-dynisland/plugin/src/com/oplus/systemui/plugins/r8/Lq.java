package com.oplus.systemui.plugins.r8;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class Lq extends AbstractC0423o8 implements Z {
    public static final AccelerateInterpolator x1 = new AccelerateInterpolator();
    public static final DecelerateInterpolator y1 = new DecelerateInterpolator();
    public Context a1;
    public Context b1;
    public ActionBarOverlayLayout c1;
    public ActionBarContainer d1;
    public InterfaceC0506r8 e1;
    public ActionBarContextView f1;
    public final View g1;
    public boolean h1;
    public Kq i1;
    public Kq j1;
    public C0667x1 k1;
    public boolean l1;
    public final ArrayList m1;
    public int n1;
    public boolean o1;
    public boolean p1;
    public boolean q1;
    public boolean r1;
    public C0552sq s1;
    public boolean t1;
    public final Jq u1;
    public final Jq v1;
    public final Vg w1;

    public Lq(Activity activity, boolean z) {
        new ArrayList();
        this.m1 = new ArrayList();
        this.n1 = 0;
        this.o1 = true;
        this.r1 = true;
        this.u1 = new Jq(this, 0);
        this.v1 = new Jq(this, 1);
        this.w1 = new Vg(17, this);
        View decorView = activity.getWindow().getDecorView();
        P(decorView);
        if (z) {
            return;
        }
        this.g1 = decorView.findViewById(R.id.content);
    }

    public final void O(boolean z) {
        C0524rq c0524rqI;
        C0524rq c0524rqI2;
        if (z) {
            if (!this.q1) {
                this.q1 = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.c1;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                R(false);
            }
        } else if (this.q1) {
            this.q1 = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c1;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            R(false);
        }
        ActionBarContainer actionBarContainer = this.d1;
        WeakHashMap weakHashMap = Yp.a;
        if (!actionBarContainer.isLaidOut()) {
            if (z) {
                ((Sn) this.e1).a.setVisibility(4);
                this.f1.setVisibility(0);
                return;
            } else {
                ((Sn) this.e1).a.setVisibility(0);
                this.f1.setVisibility(8);
                return;
            }
        }
        if (z) {
            Sn sn = (Sn) this.e1;
            c0524rqI = Yp.a(sn.a);
            c0524rqI.a(0.0f);
            c0524rqI.c(100L);
            c0524rqI.d(new Rn(sn, 4));
            c0524rqI2 = this.f1.i(0, 200L);
        } else {
            Sn sn2 = (Sn) this.e1;
            C0524rq c0524rqA = Yp.a(sn2.a);
            c0524rqA.a(1.0f);
            c0524rqA.c(200L);
            c0524rqA.d(new Rn(sn2, 0));
            c0524rqI = this.f1.i(8, 100L);
            c0524rqI2 = c0524rqA;
        }
        C0552sq c0552sq = new C0552sq();
        ArrayList arrayList = c0552sq.a;
        arrayList.add(c0524rqI);
        View view = (View) c0524rqI.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) c0524rqI2.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(c0524rqI2);
        c0552sq.b();
    }

    public final void P(View view) {
        InterfaceC0506r8 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.oplus.systemui.plugins.R.id.decor_content_parent);
        this.c1 = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(com.oplus.systemui.plugins.R.id.action_bar);
        if (callbackFindViewById instanceof InterfaceC0506r8) {
            wrapper = (InterfaceC0506r8) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.e1 = wrapper;
        this.f1 = (ActionBarContextView) view.findViewById(com.oplus.systemui.plugins.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.oplus.systemui.plugins.R.id.action_bar_container);
        this.d1 = actionBarContainer;
        InterfaceC0506r8 interfaceC0506r8 = this.e1;
        if (interfaceC0506r8 == null || this.f1 == null || actionBarContainer == null) {
            throw new IllegalStateException(Lq.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        Context context = ((Sn) interfaceC0506r8).a.getContext();
        this.a1 = context;
        if ((((Sn) this.e1).b & 4) != 0) {
            this.h1 = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.e1.getClass();
        if (context.getResources().getBoolean(com.oplus.systemui.plugins.R.bool.abc_action_bar_embed_tabs)) {
            this.d1.setTabContainer(null);
            ((Sn) this.e1).getClass();
        } else {
            ((Sn) this.e1).getClass();
            this.d1.setTabContainer(null);
        }
        this.e1.getClass();
        ((Sn) this.e1).a.setCollapsible(false);
        this.c1.setHasNonEmbeddedTabs(false);
        TypedArray typedArrayObtainStyledAttributes = this.a1.obtainStyledAttributes(null, AbstractC0239hj.a, com.oplus.systemui.plugins.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c1;
            if (!actionBarOverlayLayout2.i) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.t1 = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d1;
            WeakHashMap weakHashMap = Yp.a;
            Qp.s(actionBarContainer2, dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void Q(boolean z) {
        if (this.h1) {
            return;
        }
        int i = z ? 4 : 0;
        Sn sn = (Sn) this.e1;
        int i2 = sn.b;
        this.h1 = true;
        sn.a((i & 4) | (i2 & (-5)));
    }

    public final void R(boolean z) {
        boolean z2 = this.q1 || !this.p1;
        View view = this.g1;
        Vg vg = this.w1;
        if (!z2) {
            if (this.r1) {
                this.r1 = false;
                C0552sq c0552sq = this.s1;
                if (c0552sq != null) {
                    c0552sq.a();
                }
                int i = this.n1;
                Jq jq = this.u1;
                if (i != 0 || !z) {
                    jq.a();
                    return;
                }
                this.d1.setAlpha(1.0f);
                this.d1.setTransitioning(true);
                C0552sq c0552sq2 = new C0552sq();
                float f = -this.d1.getHeight();
                if (z) {
                    int[] iArr = {0, 0};
                    this.d1.getLocationInWindow(iArr);
                    f -= iArr[1];
                }
                C0524rq c0524rqA = Yp.a(this.d1);
                c0524rqA.e(f);
                View view2 = (View) c0524rqA.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(vg != null ? new C0709yf(vg, view2) : null);
                }
                boolean z3 = c0552sq2.e;
                ArrayList arrayList = c0552sq2.a;
                if (!z3) {
                    arrayList.add(c0524rqA);
                }
                if (this.o1 && view != null) {
                    C0524rq c0524rqA2 = Yp.a(view);
                    c0524rqA2.e(f);
                    if (!c0552sq2.e) {
                        arrayList.add(c0524rqA2);
                    }
                }
                AccelerateInterpolator accelerateInterpolator = x1;
                boolean z4 = c0552sq2.e;
                if (!z4) {
                    c0552sq2.c = accelerateInterpolator;
                }
                if (!z4) {
                    c0552sq2.b = 250L;
                }
                if (!z4) {
                    c0552sq2.d = jq;
                }
                this.s1 = c0552sq2;
                c0552sq2.b();
                return;
            }
            return;
        }
        if (this.r1) {
            return;
        }
        this.r1 = true;
        C0552sq c0552sq3 = this.s1;
        if (c0552sq3 != null) {
            c0552sq3.a();
        }
        this.d1.setVisibility(0);
        int i2 = this.n1;
        Jq jq2 = this.v1;
        if (i2 == 0 && z) {
            this.d1.setTranslationY(0.0f);
            float f2 = -this.d1.getHeight();
            if (z) {
                int[] iArr2 = {0, 0};
                this.d1.getLocationInWindow(iArr2);
                f2 -= iArr2[1];
            }
            this.d1.setTranslationY(f2);
            C0552sq c0552sq4 = new C0552sq();
            C0524rq c0524rqA3 = Yp.a(this.d1);
            c0524rqA3.e(0.0f);
            View view3 = (View) c0524rqA3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(vg != null ? new C0709yf(vg, view3) : null);
            }
            boolean z5 = c0552sq4.e;
            ArrayList arrayList2 = c0552sq4.a;
            if (!z5) {
                arrayList2.add(c0524rqA3);
            }
            if (this.o1 && view != null) {
                view.setTranslationY(f2);
                C0524rq c0524rqA4 = Yp.a(view);
                c0524rqA4.e(0.0f);
                if (!c0552sq4.e) {
                    arrayList2.add(c0524rqA4);
                }
            }
            DecelerateInterpolator decelerateInterpolator = y1;
            boolean z6 = c0552sq4.e;
            if (!z6) {
                c0552sq4.c = decelerateInterpolator;
            }
            if (!z6) {
                c0552sq4.b = 250L;
            }
            if (!z6) {
                c0552sq4.d = jq2;
            }
            this.s1 = c0552sq4;
            c0552sq4.b();
        } else {
            this.d1.setAlpha(1.0f);
            this.d1.setTranslationY(0.0f);
            if (this.o1 && view != null) {
                view.setTranslationY(0.0f);
            }
            jq2.a();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c1;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = Yp.a;
            Op.c(actionBarOverlayLayout);
        }
    }

    public Lq(Dialog dialog) {
        new ArrayList();
        this.m1 = new ArrayList();
        this.n1 = 0;
        this.o1 = true;
        this.r1 = true;
        this.u1 = new Jq(this, 0);
        this.v1 = new Jq(this, 1);
        this.w1 = new Vg(17, this);
        P(dialog.getWindow().getDecorView());
    }
}
