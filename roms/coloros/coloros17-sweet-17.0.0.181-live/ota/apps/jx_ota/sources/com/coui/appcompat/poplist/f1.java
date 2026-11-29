package com.coui.appcompat.poplist;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f3982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f3983b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g f3985f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.core.view.h f3986g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public g f3987h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f3991l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3992m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f3993n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public d1 f3994o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f3996q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f3997r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f3998s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3999t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ViewParent f4000u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f4002w;
    public final Rect c = new Rect();
    public final int[] d = new int[2];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f3984e = new int[2];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f3988i = ViewConfiguration.getLongPressTimeout();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f3989j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3990k = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3995p = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4001v = -1;

    public f1(View view, g gVar) {
        if (view == null) {
            throw new IllegalArgumentException("rootView and resolver must be non-null");
        }
        this.f3982a = view;
        this.f3983b = gVar;
        this.f3996q = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
    }

    public final boolean a(float f3, float f10) {
        if (this.f3991l == null) {
            return false;
        }
        View view = this.f3982a;
        int[] iArr = this.d;
        view.getLocationOnScreen(iArr);
        View view2 = this.f3991l;
        int[] iArr2 = this.f3984e;
        view2.getLocationOnScreen(iArr2);
        float f11 = f3 + iArr[0];
        float f12 = f10 + iArr[1];
        int i9 = iArr2[0];
        int i10 = iArr2[1];
        int width = this.f3991l.getWidth() + i9;
        int height = this.f3991l.getHeight() + iArr2[1];
        Rect rect = this.c;
        rect.set(i9, i10, width, height);
        return rect.contains((int) f11, (int) f12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.coui.appcompat.poplist.d1, java.lang.Runnable] */
    public final void b() {
        if (!this.f3993n || this.f4000u == null || this.f4002w || this.f3999t) {
            d1 d1Var = this.f3994o;
            View view = this.f3982a;
            if (d1Var != null) {
                view.removeCallbacks(d1Var);
                this.f3994o = null;
            }
            final View view2 = this.f3991l;
            final int i9 = this.f3992m;
            final boolean z10 = this.f3993n;
            ?? r6 = new Runnable() { // from class: com.coui.appcompat.poplist.d1
                /* JADX WARN: Code duplicated, block: B:31:0x0061  */
                /* JADX WARN: Code duplicated, block: B:34:0x006f  */
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z11;
                    f1 f1Var = this.f3970a;
                    f1Var.f3994o = null;
                    if (f1Var.f3990k == 1) {
                        View view3 = f1Var.f3991l;
                        View view4 = view2;
                        if (view3 != view4) {
                            return;
                        }
                        g gVar = f1Var.f3987h;
                        if (gVar == null || !gVar.a()) {
                            f1Var.f3990k = 2;
                            f1Var.f4000u = view4 != null ? view4.getParent() : null;
                            int i10 = i9;
                            f1Var.f4001v = i10;
                            boolean z12 = z10;
                            f1Var.f4002w = z12;
                            if (view4 == null || !view4.isAttachedToWindow()) {
                                View view5 = f1Var.f3982a;
                                if (view5 != null && view5.isAttachedToWindow()) {
                                    view5.performHapticFeedback(0);
                                }
                            } else {
                                view4.performHapticFeedback(0);
                            }
                            g gVar2 = f1Var.f3985f;
                            if (gVar2 != null && view4 != null) {
                                m mVar = gVar2.f4003a;
                                mVar.getClass();
                                if (view4.getParent() instanceof RecyclerView) {
                                    RecyclerView recyclerView = (RecyclerView) view4.getParent();
                                    int childAdapterPosition = recyclerView.getChildAdapterPosition(view4);
                                    if (childAdapterPosition == -1) {
                                        z11 = false;
                                    } else if (recyclerView != mVar.f4058s) {
                                        if (recyclerView.getAdapter() instanceof m0) {
                                            childAdapterPosition = ((m0) recyclerView.getAdapter()).d(childAdapterPosition);
                                        }
                                        if (childAdapterPosition < 0 || childAdapterPosition != i10) {
                                            z11 = false;
                                        } else {
                                            z11 = true;
                                        }
                                    } else if (!(recyclerView.getAdapter() instanceof m0) || (childAdapterPosition = ((m0) recyclerView.getAdapter()).d(childAdapterPosition)) >= 0) {
                                        if (mVar.f4064z.d()) {
                                            if (childAdapterPosition == 0) {
                                                z11 = z12;
                                            } else {
                                                childAdapterPosition--;
                                            }
                                        }
                                        if (z12 || childAdapterPosition != i10) {
                                            z11 = false;
                                        } else {
                                            z11 = true;
                                        }
                                    } else {
                                        z11 = false;
                                    }
                                } else {
                                    z11 = true;
                                }
                                if (z11) {
                                    if (z12) {
                                        mVar.f4063y.d(true);
                                    } else if (view4.getParent() == mVar.f4058s) {
                                        mVar.j(i10);
                                        boolean z13 = m.Y;
                                        if (i10 < 0) {
                                            mVar.f4063y.d(true);
                                        } else {
                                            mVar.j(i10);
                                        }
                                    } else {
                                        mVar.k(i10);
                                        boolean z14 = m.Y;
                                        mVar.h(view4, i10);
                                    }
                                }
                            }
                            androidx.core.view.h hVar = f1Var.f3986g;
                            if (hVar != null) {
                                ((m) hVar.f1387a).V = null;
                            }
                            f1Var.f3990k = 0;
                            f1Var.f3991l = null;
                        }
                    }
                }
            };
            this.f3994o = r6;
            view.postDelayed(r6, this.f3988i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0049  */
    /* JADX WARN: Code duplicated, block: B:4:0x0013  */
    public final void c(float f3, float f10) {
        e1 e1Var;
        List list;
        COUITouchRecyclerView cOUITouchRecyclerView;
        int childAdapterPosition;
        m0 m0Var;
        o0 o0VarK;
        ArrayList arrayList;
        COUITouchRecyclerView cOUITouchRecyclerView2;
        int childAdapterPosition2;
        m0 m0Var2;
        View view;
        View view2;
        d();
        m mVar = this.f3983b.f4003a;
        mVar.getClass();
        View view3 = this.f3982a;
        if (view3 instanceof COUIPopupMenuRootView) {
            int[] iArr = new int[2];
            view3.getLocationInWindow(iArr);
            COUIPopupMenuRootView cOUIPopupMenuRootView = (COUIPopupMenuRootView) view3;
            if (mVar.f4053n.getParent() == null || (cOUITouchRecyclerView2 = mVar.f4058s) == null) {
                e1Var = null;
            } else {
                int[] iArr2 = new int[2];
                cOUITouchRecyclerView2.getLocationInWindow(iArr2);
                View viewFindChildViewUnder = mVar.f4058s.findChildViewUnder((iArr[0] + f3) - iArr2[0], (iArr[1] + f10) - iArr2[1]);
                if (viewFindChildViewUnder == null || (childAdapterPosition2 = mVar.f4058s.getChildAdapterPosition(viewFindChildViewUnder)) == -1 || ((m0Var2 = mVar.f4060u) != null && (childAdapterPosition2 = m0Var2.d(childAdapterPosition2)) < 0)) {
                    e1Var = null;
                } else {
                    if (mVar.f4064z.d()) {
                        if (childAdapterPosition2 == 0) {
                            e1Var = new e1(viewFindChildViewUnder, -1, true);
                        } else {
                            childAdapterPosition2--;
                        }
                    }
                    mVar.j(childAdapterPosition2);
                    e1Var = null;
                }
            }
            if (e1Var == null) {
                RoundFrameLayout roundFrameLayout = cOUIPopupMenuRootView.f3842y;
                if ((roundFrameLayout != null && roundFrameLayout.getParent() != null && cOUIPopupMenuRootView.f(f3, f10)) || (list = mVar.f4049j) == null || list.isEmpty() || (cOUITouchRecyclerView = mVar.f4057r) == null) {
                    e1Var = null;
                } else {
                    int[] iArr3 = new int[2];
                    cOUITouchRecyclerView.getLocationInWindow(iArr3);
                    View viewFindChildViewUnder2 = mVar.f4057r.findChildViewUnder((iArr[0] + f3) - iArr3[0], (iArr[1] + f10) - iArr3[1]);
                    if (viewFindChildViewUnder2 == null || (childAdapterPosition = mVar.f4057r.getChildAdapterPosition(viewFindChildViewUnder2)) == -1 || (((m0Var = mVar.f4059t) != null && (childAdapterPosition = m0Var.d(childAdapterPosition)) < 0) || (o0VarK = mVar.k(childAdapterPosition)) == null || !o0VarK.f4104j || (arrayList = o0VarK.f4106l) == null || arrayList.isEmpty() || !m.g(o0VarK.f4106l))) {
                        e1Var = null;
                    } else {
                        e1Var = new e1(viewFindChildViewUnder2, childAdapterPosition, false);
                    }
                }
            }
        } else {
            e1Var = null;
        }
        if (e1Var == null || (view = e1Var.f3976a) == null) {
            return;
        }
        this.f3991l = view;
        int i9 = e1Var.c;
        this.f3992m = i9;
        boolean z10 = e1Var.f3977b;
        this.f3993n = z10;
        g gVar = this.f3987h;
        if (gVar == null || !gVar.a()) {
            if (!(this.f4000u != null && view != null && view.getParent() == this.f4000u && i9 == this.f4001v && z10 == this.f4002w) && a(f3, f10)) {
                this.f3990k = 1;
                androidx.core.view.h hVar = this.f3986g;
                if (hVar != null && (view2 = this.f3991l) != null) {
                    Object parent = view2.getParent();
                    boolean z11 = parent instanceof RecyclerView;
                    m mVar2 = (m) hVar.f1387a;
                    if (z11) {
                        mVar2.V = (View) parent;
                        RecyclerView recyclerView = (RecyclerView) parent;
                        mVar2.W = recyclerView.computeVerticalScrollOffset();
                        mVar2.X = recyclerView.computeHorizontalScrollOffset();
                    } else {
                        mVar2.V = null;
                    }
                }
                if (!this.f3993n) {
                    b();
                    return;
                }
                if (this.f4000u == null || this.f4002w) {
                    this.f3999t = true;
                    b();
                } else {
                    this.f3997r = f3;
                    this.f3998s = f10;
                    this.f3999t = false;
                }
            }
        }
    }

    public final void d() {
        this.f3999t = false;
        androidx.core.view.h hVar = this.f3986g;
        if (hVar != null) {
            ((m) hVar.f1387a).V = null;
        }
        d1 d1Var = this.f3994o;
        if (d1Var != null) {
            this.f3982a.removeCallbacks(d1Var);
            this.f3994o = null;
        }
        this.f3990k = 0;
        this.f3991l = null;
        this.f3993n = false;
    }
}
