package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import com.oplus.romupdate.R;
import defpackage.ba;
import defpackage.c1;
import defpackage.da;
import defpackage.e4;
import defpackage.ia;
import defpackage.ie;
import defpackage.k3;
import defpackage.na;
import defpackage.pa;
import defpackage.w0;
import defpackage.x0;
import defpackage.y0;
import defpackage.z0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class b extends e4 {
    public z0 i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public int n;
    public boolean o;
    public final SparseBooleanArray p;
    public w0 q;
    public w0 r;
    public y0 s;
    public x0 t;
    public final x0 u;

    public b(Context context) {
        this.a = context;
        this.d = LayoutInflater.from(context);
        this.f = R.layout.abc_action_menu_layout;
        this.g = R.layout.abc_action_menu_item_layout;
        this.p = new SparseBooleanArray();
        x0 x0Var = new x0();
        x0Var.a = this;
        VarHandle.storeStoreFence();
        this.u = x0Var;
    }

    @Override // defpackage.oa
    public final void a(ba baVar, boolean z) {
        d();
        w0 w0Var = this.r;
        if (w0Var != null && w0Var.b()) {
            w0Var.i.dismiss();
        }
        na naVar = this.e;
        if (naVar != null) {
            naVar.a(baVar, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b(da daVar, View view, ViewGroup viewGroup) {
        View actionView = daVar.getActionView();
        if (actionView == null || daVar.e()) {
            pa paVar = view instanceof pa ? (pa) view : (pa) this.d.inflate(this.g, viewGroup, false);
            paVar.a(daVar);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) paVar;
            actionMenuItemView.f = (ActionMenuView) this.h;
            if (this.t == null) {
                x0 x0Var = new x0();
                x0Var.a = this;
                VarHandle.storeStoreFence();
                this.t = x0Var;
            }
            actionMenuItemView.h = this.t;
            actionView = (View) paVar;
        }
        actionView.setVisibility(daVar.C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof ActionMenuView.LayoutParams)) {
            actionView.setLayoutParams(ActionMenuView.j(layoutParams));
        }
        return actionView;
    }

    public final boolean d() {
        Object obj;
        y0 y0Var = this.s;
        if (y0Var != null && (obj = this.h) != null) {
            ((View) obj).removeCallbacks(y0Var);
            this.s = null;
            return true;
        }
        w0 w0Var = this.q;
        if (w0Var == null) {
            return false;
        }
        if (w0Var.b()) {
            w0Var.i.dismiss();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oa
    public final void g() {
        int i;
        ViewGroup viewGroup = (ViewGroup) this.h;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            ba baVar = this.c;
            if (baVar != null) {
                baVar.i();
                ArrayList arrayListL = this.c.l();
                int size = arrayListL.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    da daVar = (da) arrayListL.get(i2);
                    if ((daVar.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        da daVarC = childAt instanceof pa ? ((pa) childAt).c() : null;
                        View viewB = b(daVar, childAt, viewGroup);
                        if (daVar != daVarC) {
                            viewB.setPressed(false);
                            viewB.jumpDrawablesToCurrentState();
                        }
                        if (viewB != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewB.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewB);
                            }
                            ((ViewGroup) this.h).addView(viewB, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.i) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        ((View) this.h).requestLayout();
        ba baVar2 = this.c;
        if (baVar2 != null) {
            baVar2.i();
            ArrayList arrayList2 = baVar2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                c1 c1Var = ((da) arrayList2.get(i3)).A;
            }
        }
        ba baVar3 = this.c;
        if (baVar3 != null) {
            baVar3.i();
            arrayList = baVar3.j;
        }
        if (this.j && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((da) arrayList.get(0)).C;
            } else if (size3 > 0) {
                z = true;
            }
        }
        z0 z0Var = this.i;
        if (z) {
            if (z0Var == null) {
                this.i = new z0(this, this.a);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.i.getParent();
            if (viewGroup3 != this.h) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.i);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.h;
                z0 z0Var2 = this.i;
                actionMenuView.getClass();
                ActionMenuView.LayoutParams layoutParamsI = ActionMenuView.i();
                layoutParamsI.c = true;
                actionMenuView.addView(z0Var2, layoutParamsI);
            }
        } else if (z0Var != null) {
            Object parent = z0Var.getParent();
            Object obj = this.h;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.i);
            }
        }
        ((ActionMenuView) this.h).s = this.j;
    }

    public final boolean h() {
        w0 w0Var = this.q;
        return w0Var != null && w0Var.b();
    }

    @Override // defpackage.oa
    public final void i(Context context, ba baVar) {
        this.b = context;
        LayoutInflater.from(context);
        this.c = baVar;
        Resources resources = context.getResources();
        if (!this.k) {
            this.j = true;
        }
        int i = 2;
        this.l = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
            i = 5;
        } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
            i = 4;
        } else if (i2 >= 360) {
            i = 3;
        }
        this.n = i;
        int measuredWidth = this.l;
        if (this.j) {
            if (this.i == null) {
                this.i = new z0(this, this.a);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.i.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.i.getMeasuredWidth();
        } else {
            this.i = null;
        }
        this.m = measuredWidth;
        float f = resources.getDisplayMetrics().density;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oa
    public final boolean j(ie ieVar) {
        boolean z;
        if (ieVar.hasVisibleItems()) {
            ie ieVar2 = ieVar;
            while (true) {
                ba baVar = ieVar2.z;
                if (baVar == this.c) {
                    break;
                }
                ieVar2 = (ie) baVar;
            }
            da daVar = ieVar2.A;
            ViewGroup viewGroup = (ViewGroup) this.h;
            View view = null;
            view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if ((childAt instanceof pa) && ((pa) childAt).c() == daVar) {
                        view = childAt;
                        break;
                    }
                }
            }
            if (view != null) {
                ieVar.A.getClass();
                int size = ieVar.f.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        z = false;
                        break;
                    }
                    MenuItem item = ieVar.getItem(i2);
                    if (item.isVisible() && item.getIcon() != null) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                w0 w0Var = new w0(this, this.b, ieVar, view);
                this.r = w0Var;
                w0Var.g = z;
                ia iaVar = w0Var.i;
                if (iaVar != null) {
                    iaVar.o(z);
                }
                w0 w0Var2 = this.r;
                if (!w0Var2.b()) {
                    if (w0Var2.e == null) {
                        k3.k("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                    w0Var2.d(0, 0, false, false);
                }
                na naVar = this.e;
                if (naVar != null) {
                    naVar.e(ieVar);
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.oa
    public final boolean k() {
        int size;
        ArrayList arrayListL;
        int i;
        boolean z;
        b bVar = this;
        ba baVar = bVar.c;
        if (baVar != null) {
            arrayListL = baVar.l();
            size = arrayListL.size();
        } else {
            size = 0;
            arrayListL = null;
        }
        int i2 = bVar.n;
        int i3 = bVar.m;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) bVar.h;
        int i4 = 0;
        boolean z2 = false;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 2;
            z = true;
            if (i4 >= size) {
                break;
            }
            da daVar = (da) arrayListL.get(i4);
            int i7 = daVar.y;
            if ((i7 & 2) == 2) {
                i5++;
            } else if ((i7 & 1) == 1) {
                i6++;
            } else {
                z2 = true;
            }
            if (bVar.o && daVar.C) {
                i2 = 0;
            }
            i4++;
        }
        if (bVar.j && (z2 || i6 + i5 > i2)) {
            i2--;
        }
        int i8 = i2 - i5;
        SparseBooleanArray sparseBooleanArray = bVar.p;
        sparseBooleanArray.clear();
        int i9 = 0;
        int i10 = 0;
        while (i9 < size) {
            da daVar2 = (da) arrayListL.get(i9);
            int i11 = daVar2.y;
            boolean z3 = (i11 & 2) == i ? z : false;
            int i12 = daVar2.b;
            if (z3) {
                View viewB = bVar.b(daVar2, null, viewGroup);
                viewB.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewB.getMeasuredWidth();
                i3 -= measuredWidth;
                if (i10 == 0) {
                    i10 = measuredWidth;
                }
                if (i12 != 0) {
                    sparseBooleanArray.put(i12, z);
                }
                daVar2.f(z);
            } else {
                if ((i11 & 1) == z) {
                    boolean z4 = sparseBooleanArray.get(i12);
                    boolean z5 = ((i8 > 0 || z4) && i3 > 0) ? z : false;
                    if (z5) {
                        View viewB2 = bVar.b(daVar2, null, viewGroup);
                        viewB2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        int measuredWidth2 = viewB2.getMeasuredWidth();
                        i3 -= measuredWidth2;
                        if (i10 == 0) {
                            i10 = measuredWidth2;
                        }
                        z5 &= i3 + i10 > 0;
                    }
                    if (z5 && i12 != 0) {
                        sparseBooleanArray.put(i12, true);
                    } else if (z4) {
                        sparseBooleanArray.put(i12, false);
                        for (int i13 = 0; i13 < i9; i13++) {
                            da daVar3 = (da) arrayListL.get(i13);
                            if (daVar3.b == i12) {
                                if ((daVar3.x & 32) == 32) {
                                    i8++;
                                }
                                daVar3.f(false);
                            }
                        }
                    }
                    if (z5) {
                        i8--;
                    }
                    daVar2.f(z5);
                } else {
                    daVar2.f(false);
                }
                i9++;
                i = 2;
                bVar = this;
                z = true;
            }
            i9++;
            i = 2;
            bVar = this;
            z = true;
        }
        return z;
    }

    public final boolean l() {
        ba baVar;
        if (this.j && !h() && (baVar = this.c) != null && this.h != null && this.s == null) {
            baVar.i();
            if (!baVar.j.isEmpty()) {
                w0 w0Var = new w0(this, this.b, this.c, this.i);
                y0 y0Var = new y0(0);
                y0Var.c = this;
                y0Var.b = w0Var;
                VarHandle.storeStoreFence();
                this.s = y0Var;
                ((View) this.h).post(y0Var);
                return true;
            }
        }
        return false;
    }
}
