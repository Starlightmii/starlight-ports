package x4;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.poplist.COUIPopupMenuRootView;
import com.coui.appcompat.poplist.COUITouchRecyclerView;
import com.coui.appcompat.poplist.RoundFrameLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f10653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f10654b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f10657f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public r7.c f10658g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e f10659h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f10662l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f10663m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f10664n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public s0 f10665o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ViewParent f10667q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f10669s;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f10655c = new Rect();
    public final int[] d = new int[2];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f10656e = new int[2];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f10660i = ViewConfiguration.getLongPressTimeout();
    public final boolean j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10661k = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f10666p = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f10668r = -1;

    public u0(View view, e eVar) {
        if (view == null) {
            throw new IllegalArgumentException("rootView and resolver must be non-null");
        }
        this.f10653a = view;
        this.f10654b = eVar;
    }

    public final boolean a(float f2, float f10) {
        if (this.f10662l == null) {
            return false;
        }
        View view = this.f10653a;
        int[] iArr = this.d;
        view.getLocationOnScreen(iArr);
        View view2 = this.f10662l;
        int[] iArr2 = this.f10656e;
        view2.getLocationOnScreen(iArr2);
        float f11 = f2 + iArr[0];
        float f12 = f10 + iArr[1];
        int i7 = iArr2[0];
        int i10 = iArr2[1];
        int width = this.f10662l.getWidth() + i7;
        int height = this.f10662l.getHeight() + iArr2[1];
        Rect rect = this.f10655c;
        rect.set(i7, i10, width, height);
        return rect.contains((int) f11, (int) f12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Runnable, x4.s0] */
    public final void b() {
        s0 s0Var = this.f10665o;
        View view = this.f10653a;
        if (s0Var != null) {
            view.removeCallbacks(s0Var);
            this.f10665o = null;
        }
        final View view2 = this.f10662l;
        final int i7 = this.f10663m;
        final boolean z10 = this.f10664n;
        ?? r5 = new Runnable() { // from class: x4.s0
            /* JADX WARN: Code duplicated, block: B:48:0x0094  */
            /* JADX WARN: Code duplicated, block: B:50:0x009c  */
            /* JADX WARN: Code duplicated, block: B:53:0x00ac  */
            @Override // java.lang.Runnable
            public final void run() {
                u0 u0Var = this.f10620a;
                u0Var.f10665o = null;
                if (u0Var.f10661k == 1) {
                    View view3 = u0Var.f10662l;
                    View view4 = view2;
                    if (view3 != view4) {
                        return;
                    }
                    e eVar = u0Var.f10659h;
                    if (eVar == null || !eVar.a()) {
                        u0Var.f10661k = 2;
                        u0Var.f10667q = view4 != null ? view4.getParent() : null;
                        int i10 = i7;
                        u0Var.f10668r = i10;
                        boolean z11 = z10;
                        u0Var.f10669s = z11;
                        if (view4 == null || !view4.isAttachedToWindow()) {
                            View view5 = u0Var.f10653a;
                            if (view5 != null && view5.isAttachedToWindow()) {
                                view5.performHapticFeedback(0);
                            }
                        } else {
                            view4.performHapticFeedback(0);
                        }
                        e eVar2 = u0Var.f10657f;
                        if (eVar2 != null && view4 != null) {
                            j jVar = eVar2.f10516a;
                            COUIPopupMenuRootView cOUIPopupMenuRootView = jVar.f10570w;
                            if (z11) {
                                cOUIPopupMenuRootView.c(true);
                            } else if (view4.getParent() instanceof RecyclerView) {
                                RecyclerView recyclerView = (RecyclerView) view4.getParent();
                                int childAdapterPosition = recyclerView.getChildAdapterPosition(view4);
                                if (childAdapterPosition != -1) {
                                    if (recyclerView.getAdapter() instanceof d0) {
                                        d0 d0Var = (d0) recyclerView.getAdapter();
                                        int iG = d0Var.f(childAdapterPosition) ? d0Var.g(childAdapterPosition) : -1;
                                        if (iG >= 0 && iG == i10) {
                                            if (jVar.f10559l.getParent() != null || jVar.I == i10) {
                                                jVar.r(view4, i10);
                                            } else {
                                                cOUIPopupMenuRootView.c(false);
                                                cOUIPopupMenuRootView.f3400b = new d(jVar, view4, i10, 1);
                                            }
                                        }
                                    } else if (childAdapterPosition == i10) {
                                        if (jVar.f10559l.getParent() != null) {
                                            jVar.r(view4, i10);
                                        } else {
                                            jVar.r(view4, i10);
                                        }
                                    }
                                }
                            } else if (jVar.f10559l.getParent() != null) {
                                jVar.r(view4, i10);
                            } else {
                                jVar.r(view4, i10);
                            }
                        }
                        r7.c cVar = u0Var.f10658g;
                        if (cVar != null) {
                            ((j) cVar.f8511a).T = null;
                        }
                        u0Var.f10661k = 0;
                        u0Var.f10662l = null;
                    }
                }
            }
        };
        this.f10665o = r5;
        view.postDelayed(r5, this.f10660i);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009c A[PHI: r2
      0x009c: PHI (r2v7 int) = (r2v6 int), (r2v9 int) binds: [B:26:0x008b, B:31:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cf  */
    public final void c(float f2, float f10) {
        COUITouchRecyclerView cOUITouchRecyclerView;
        f0 f0Var;
        boolean z10;
        t0 t0Var;
        ArrayList arrayList;
        View view;
        d();
        j jVar = this.f10654b.f10516a;
        jVar.getClass();
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        this.f10653a.getLocationInWindow(iArr);
        RoundFrameLayout roundFrameLayout = jVar.f10559l;
        if (roundFrameLayout == null || roundFrameLayout.getParent() == null || !jVar.f10571x.c()) {
            List list = jVar.f10556h;
            if (list == null || list.isEmpty() || (cOUITouchRecyclerView = jVar.f10563p) == null) {
                t0Var = null;
            } else {
                cOUITouchRecyclerView.getLocationInWindow(iArr2);
                View viewFindChildViewUnder = jVar.f10563p.findChildViewUnder((iArr[0] + f2) - iArr2[0], (iArr[1] + f10) - iArr2[1]);
                if (viewFindChildViewUnder == null) {
                    t0Var = null;
                } else {
                    int childAdapterPosition = jVar.f10563p.getChildAdapterPosition(viewFindChildViewUnder);
                    d0 d0Var = jVar.f10565r;
                    if (d0Var != null) {
                        childAdapterPosition = !d0Var.f(childAdapterPosition) ? -1 : d0Var.g(childAdapterPosition);
                        if (childAdapterPosition < 0) {
                            t0Var = null;
                        } else if (childAdapterPosition >= jVar.f10556h.size()) {
                            t0Var = null;
                        } else {
                            f0Var = (f0) jVar.f10556h.get(childAdapterPosition);
                            if (f0Var == null) {
                                z10 = false;
                            } else {
                                z10 = false;
                            }
                            t0Var = new t0(viewFindChildViewUnder, childAdapterPosition, z10, false);
                        }
                    } else if (childAdapterPosition >= jVar.f10556h.size()) {
                        t0Var = null;
                    } else {
                        f0Var = (f0) jVar.f10556h.get(childAdapterPosition);
                        if (f0Var == null && f0Var.j && (arrayList = f0Var.f10536k) != null && !arrayList.isEmpty() && j.f(f0Var.f10536k)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        t0Var = new t0(viewFindChildViewUnder, childAdapterPosition, z10, false);
                    }
                }
            }
        } else {
            COUITouchRecyclerView cOUITouchRecyclerView2 = jVar.f10564q;
            if (cOUITouchRecyclerView2 != null) {
                cOUITouchRecyclerView2.getLocationInWindow(iArr2);
                View viewFindChildViewUnder2 = jVar.f10564q.findChildViewUnder((iArr[0] + f2) - iArr2[0], (iArr[1] + f10) - iArr2[1]);
                if (viewFindChildViewUnder2 == null || jVar.f10564q.getChildAdapterPosition(viewFindChildViewUnder2) != 0) {
                    t0Var = null;
                } else {
                    t0Var = new t0(viewFindChildViewUnder2, 0, true, true);
                }
            } else {
                t0Var = null;
            }
        }
        if (t0Var != null) {
            View view2 = t0Var.f10629a;
            boolean z11 = t0Var.f10631c;
            boolean z12 = t0Var.d;
            if (z11 || z12) {
                this.f10662l = view2;
                int i7 = t0Var.f10630b;
                this.f10663m = i7;
                this.f10664n = z12;
                e eVar = this.f10659h;
                if (eVar == null || !eVar.a()) {
                    if (!(this.f10667q != null && view2.getParent() == this.f10667q && i7 == this.f10668r && z12 == this.f10669s) && a(f2, f10)) {
                        this.f10661k = 1;
                        r7.c cVar = this.f10658g;
                        if (cVar != null && (view = this.f10662l) != null) {
                            Object parent = view.getParent();
                            boolean z13 = parent instanceof RecyclerView;
                            j jVar2 = (j) cVar.f8511a;
                            if (z13) {
                                jVar2.T = (View) parent;
                                RecyclerView recyclerView = (RecyclerView) parent;
                                jVar2.U = recyclerView.computeVerticalScrollOffset();
                                jVar2.V = recyclerView.computeHorizontalScrollOffset();
                            } else {
                                jVar2.T = null;
                            }
                        }
                        if (this.f10664n && this.f10666p) {
                            return;
                        }
                        b();
                    }
                }
            }
        }
    }

    public final void d() {
        this.f10666p = false;
        r7.c cVar = this.f10658g;
        if (cVar != null) {
            ((j) cVar.f8511a).T = null;
        }
        s0 s0Var = this.f10665o;
        if (s0Var != null) {
            this.f10653a.removeCallbacks(s0Var);
            this.f10665o = null;
        }
        this.f10661k = 0;
        this.f10662l = null;
        this.f10664n = false;
    }
}
