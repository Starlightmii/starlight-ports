package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.oplus.systemui.plugins.R;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0275j0 implements InterfaceC0598ug {
    public final Context b;
    public Context c;
    public MenuC0069bg d;
    public final LayoutInflater e;
    public InterfaceC0570tg f;
    public InterfaceC0654wg i;
    public C0220h0 j;
    public Drawable k;
    public boolean l;
    public boolean m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public boolean r;
    public C0136e0 t;
    public C0136e0 u;
    public RunnableC0192g0 v;
    public C0164f0 w;
    public final int g = R.layout.abc_action_menu_layout;
    public final int h = R.layout.abc_action_menu_item_layout;
    public final SparseBooleanArray s = new SparseBooleanArray();
    public final C0248i0 x = new C0248i0(0, this);

    public C0275j0(Context context) {
        this.b = context;
        this.e = LayoutInflater.from(context);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final void a(MenuC0069bg menuC0069bg, boolean z) {
        d();
        C0136e0 c0136e0 = this.u;
        if (c0136e0 != null && c0136e0.b()) {
            c0136e0.i.dismiss();
        }
        InterfaceC0570tg interfaceC0570tg = this.f;
        if (interfaceC0570tg != null) {
            interfaceC0570tg.a(menuC0069bg, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b(C0180fg c0180fg, View view, ViewGroup viewGroup) {
        InterfaceC0626vg interfaceC0626vg;
        View actionView = c0180fg.getActionView();
        if (actionView == null || c0180fg.e()) {
            if (view instanceof InterfaceC0626vg) {
                interfaceC0626vg = (InterfaceC0626vg) view;
            } else {
                interfaceC0626vg = (InterfaceC0626vg) this.e.inflate(this.h, viewGroup, false);
            }
            interfaceC0626vg.a(c0180fg);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) interfaceC0626vg;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.i);
            if (this.w == null) {
                this.w = new C0164f0(this);
            }
            actionMenuItemView.setPopupCallback(this.w);
            actionView = (View) interfaceC0626vg;
        }
        actionView.setVisibility(c0180fg.C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof C0331l0)) {
            actionView.setLayoutParams(ActionMenuView.l(layoutParams));
        }
        return actionView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final void c() {
        int i;
        ViewGroup viewGroup = (ViewGroup) this.i;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            MenuC0069bg menuC0069bg = this.d;
            if (menuC0069bg != null) {
                menuC0069bg.i();
                ArrayList arrayListL = this.d.l();
                int size = arrayListL.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    C0180fg c0180fg = (C0180fg) arrayListL.get(i2);
                    if ((c0180fg.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        C0180fg itemData = childAt instanceof InterfaceC0626vg ? ((InterfaceC0626vg) childAt).getItemData() : null;
                        View viewB = b(c0180fg, childAt, viewGroup);
                        if (c0180fg != itemData) {
                            viewB.setPressed(false);
                            viewB.jumpDrawablesToCurrentState();
                        }
                        if (viewB != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewB.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewB);
                            }
                            ((ViewGroup) this.i).addView(viewB, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.j) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        ((View) this.i).requestLayout();
        MenuC0069bg menuC0069bg2 = this.d;
        if (menuC0069bg2 != null) {
            menuC0069bg2.i();
            ArrayList arrayList2 = menuC0069bg2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ActionProviderVisibilityListenerC0208gg actionProviderVisibilityListenerC0208gg = ((C0180fg) arrayList2.get(i3)).A;
            }
        }
        MenuC0069bg menuC0069bg3 = this.d;
        if (menuC0069bg3 != null) {
            menuC0069bg3.i();
            arrayList = menuC0069bg3.j;
        }
        if (this.m && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((C0180fg) arrayList.get(0)).C;
            } else if (size3 > 0) {
                z = true;
            }
        }
        if (z) {
            if (this.j == null) {
                this.j = new C0220h0(this, this.b);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.j.getParent();
            if (viewGroup3 != this.i) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.j);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.i;
                C0220h0 c0220h0 = this.j;
                actionMenuView.getClass();
                C0331l0 c0331l0K = ActionMenuView.k();
                c0331l0K.a = true;
                actionMenuView.addView(c0220h0, c0331l0K);
            }
        } else {
            C0220h0 c0220h1 = this.j;
            if (c0220h1 != null) {
                Object parent = c0220h1.getParent();
                Object obj = this.i;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.j);
                }
            }
        }
        ((ActionMenuView) this.i).setOverflowReserved(this.m);
    }

    public final boolean d() {
        Object obj;
        RunnableC0192g0 runnableC0192g0 = this.v;
        if (runnableC0192g0 != null && (obj = this.i) != null) {
            ((View) obj).removeCallbacks(runnableC0192g0);
            this.v = null;
            return true;
        }
        C0136e0 c0136e0 = this.t;
        if (c0136e0 == null) {
            return false;
        }
        if (c0136e0.b()) {
            c0136e0.i.dismiss();
        }
        return true;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final boolean e(C0180fg c0180fg) {
        return false;
    }

    public final boolean f() {
        C0136e0 c0136e0 = this.t;
        return c0136e0 != null && c0136e0.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final boolean g(Qm qm) {
        boolean z;
        if (qm.hasVisibleItems()) {
            Qm qm2 = qm;
            while (true) {
                MenuC0069bg menuC0069bg = qm2.A;
                if (menuC0069bg == this.d) {
                    break;
                }
                qm2 = (Qm) menuC0069bg;
            }
            ViewGroup viewGroup = (ViewGroup) this.i;
            View view = null;
            view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if ((childAt instanceof InterfaceC0626vg) && ((InterfaceC0626vg) childAt).getItemData() == qm2.B) {
                        view = childAt;
                        break;
                    }
                }
            }
            if (view != null) {
                qm.B.getClass();
                int size = qm.f.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        z = false;
                        break;
                    }
                    MenuItem item = qm.getItem(i2);
                    if (item.isVisible() && item.getIcon() != null) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                C0136e0 c0136e0 = new C0136e0(this, this.c, qm, view);
                this.u = c0136e0;
                c0136e0.g = z;
                AbstractC0319kg abstractC0319kg = c0136e0.i;
                if (abstractC0319kg != null) {
                    abstractC0319kg.o(z);
                }
                C0136e0 c0136e1 = this.u;
                if (!c0136e1.b()) {
                    if (c0136e1.e == null) {
                        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
                    }
                    c0136e1.d(0, 0, false, false);
                }
                InterfaceC0570tg interfaceC0570tg = this.f;
                if (interfaceC0570tg != null) {
                    interfaceC0570tg.e(qm);
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final boolean h() {
        ArrayList arrayListL;
        int size;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        C0275j0 c0275j0 = this;
        MenuC0069bg menuC0069bg = c0275j0.d;
        View view = null;
        boolean z5 = false;
        if (menuC0069bg != null) {
            arrayListL = menuC0069bg.l();
            size = arrayListL.size();
        } else {
            arrayListL = null;
            size = 0;
        }
        int i = c0275j0.q;
        int i2 = c0275j0.p;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) c0275j0.i;
        int i3 = 0;
        boolean z6 = false;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            z = true;
            if (i3 >= size) {
                break;
            }
            C0180fg c0180fg = (C0180fg) arrayListL.get(i3);
            if (c0180fg.requiresActionButton()) {
                i4++;
                z4 = z6;
            } else if ((c0180fg.y & 1) == 1) {
                i5++;
                z4 = z6;
            } else {
                z4 = true;
            }
            if (c0275j0.r && c0180fg.C) {
                i = 0;
            }
            i3++;
            z6 = z4;
        }
        if (c0275j0.m && (z6 || i5 + i4 > i)) {
            i--;
        }
        int i6 = i - i4;
        SparseBooleanArray sparseBooleanArray = c0275j0.s;
        sparseBooleanArray.clear();
        int i7 = 0;
        int i8 = 0;
        while (i7 < size) {
            C0180fg c0180fg2 = (C0180fg) arrayListL.get(i7);
            boolean zRequiresActionButton = c0180fg2.requiresActionButton();
            int i9 = c0180fg2.b;
            if (zRequiresActionButton) {
                View viewB = c0275j0.b(c0180fg2, view, viewGroup);
                viewB.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewB.getMeasuredWidth();
                i2 -= measuredWidth;
                if (i8 == 0) {
                    i8 = measuredWidth;
                }
                if (i9 != 0) {
                    sparseBooleanArray.put(i9, z);
                }
                c0180fg2.f(z);
                z2 = z5;
                z3 = z ? 1 : 0;
            } else if ((c0180fg2.y & (z ? 1 : 0)) == z) {
                boolean z7 = sparseBooleanArray.get(i9);
                boolean z8 = ((i6 > 0 || z7) && i2 > 0) ? z ? 1 : 0 : z5;
                if (z8) {
                    View viewB2 = c0275j0.b(c0180fg2, view, viewGroup);
                    viewB2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    int measuredWidth2 = viewB2.getMeasuredWidth();
                    i2 -= measuredWidth2;
                    if (i8 == 0) {
                        i8 = measuredWidth2;
                    }
                    z8 = (z8 ? 1 : 0) & (i2 + i8 > 0 ? z ? 1 : 0 : false);
                }
                boolean z9 = z8;
                if (z9 && i9 != 0) {
                    sparseBooleanArray.put(i9, z);
                } else if (z7) {
                    sparseBooleanArray.put(i9, false);
                    int i10 = 0;
                    while (i10 < i7) {
                        C0180fg c0180fg3 = (C0180fg) arrayListL.get(i10);
                        boolean z10 = z ? 1 : 0;
                        if (c0180fg3.b == i9) {
                            if ((c0180fg3.x & 32) == 32) {
                                i6++;
                            }
                            c0180fg3.f(false);
                        }
                        i10++;
                        z = z10 ? 1 : 0;
                    }
                }
                z3 = z;
                if (z9) {
                    i6--;
                }
                c0180fg2.f(z9);
                z2 = false;
            } else {
                z2 = z5;
                z3 = z ? 1 : 0;
                c0180fg2.f(z2);
            }
            i7++;
            z5 = z2;
            z = z3;
            view = null;
            c0275j0 = this;
        }
        return z ? 1 : 0;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final void i(InterfaceC0570tg interfaceC0570tg) {
        throw null;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final void j(Context context, MenuC0069bg menuC0069bg) {
        this.c = context;
        LayoutInflater.from(context);
        this.d = menuC0069bg;
        Resources resources = context.getResources();
        if (!this.n) {
            this.m = true;
        }
        int i = 2;
        this.o = context.getResources().getDisplayMetrics().widthPixels / 2;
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
        this.q = i;
        int measuredWidth = this.o;
        if (this.m) {
            if (this.j == null) {
                C0220h0 c0220h0 = new C0220h0(this, this.b);
                this.j = c0220h0;
                if (this.l) {
                    c0220h0.setImageDrawable(this.k);
                    this.k = null;
                    this.l = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.j.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.j.getMeasuredWidth();
        } else {
            this.j = null;
        }
        this.p = measuredWidth;
        float f = resources.getDisplayMetrics().density;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final boolean k(C0180fg c0180fg) {
        return false;
    }

    public final boolean l() {
        MenuC0069bg menuC0069bg;
        if (!this.m || f() || (menuC0069bg = this.d) == null || this.i == null || this.v != null) {
            return false;
        }
        menuC0069bg.i();
        if (menuC0069bg.j.isEmpty()) {
            return false;
        }
        RunnableC0192g0 runnableC0192g0 = new RunnableC0192g0(0, this, new C0136e0(this, this.c, this.d, this.j));
        this.v = runnableC0192g0;
        ((View) this.i).post(runnableC0192g0);
        return true;
    }
}
