package com.oplus.systemui.plugins.r8;

import android.animation.Animator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.view.animation.PathInterpolator;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.mo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0383mo implements Cloneable {
    public ArrayList n;
    public ArrayList o;
    public InterfaceC0355lo[] p;
    public static final Animator[] z = new Animator[0];
    public static final int[] A = {2, 1, 3, 4};
    public static final C0730z8 B = new C0730z8(28);
    public static final ThreadLocal C = new ThreadLocal();
    public final String b = getClass().getName();
    public long c = -1;
    public long d = -1;
    public PathInterpolator e = null;
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();
    public ArrayList h = null;
    public ArrayList i = null;
    public R7 j = new R7(11);
    public R7 k = new R7(11);
    public N2 l = null;
    public final int[] m = A;
    public final ArrayList q = new ArrayList();
    public Animator[] r = z;
    public int s = 0;
    public boolean t = false;
    public boolean u = false;
    public AbstractC0383mo v = null;
    public ArrayList w = null;
    public ArrayList x = new ArrayList();
    public C0730z8 y = B;

    public static void b(R7 r7, View view, C0578to c0578to) {
        ((C0668x2) r7.a).put(view, c0578to);
        int id = view.getId();
        if (id >= 0) {
            SparseArray sparseArray = (SparseArray) r7.b;
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        WeakHashMap weakHashMap = Yp.a;
        String strK = Qp.k(view);
        if (strK != null) {
            C0668x2 c0668x2 = (C0668x2) r7.d;
            if (c0668x2.containsKey(strK)) {
                c0668x2.put(strK, null);
            } else {
                c0668x2.put(strK, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                C0179ff c0179ff = (C0179ff) r7.c;
                if (c0179ff.c(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    c0179ff.e(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) c0179ff.b(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    c0179ff.e(itemIdAtPosition, null);
                }
            }
        }
    }

    public static ArrayList n(ArrayList arrayList, View view) {
        if (view != null) {
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            if (!arrayList.contains(view)) {
                arrayList.add(view);
            }
        }
        return arrayList;
    }

    public static C0668x2 q() {
        ThreadLocal threadLocal = C;
        C0668x2 c0668x2 = (C0668x2) threadLocal.get();
        if (c0668x2 != null) {
            return c0668x2;
        }
        C0668x2 c0668x3 = new C0668x2(0);
        threadLocal.set(c0668x3);
        return c0668x3;
    }

    public static boolean v(C0578to c0578to, C0578to c0578to2, String str) {
        Object obj = c0578to.a.get(str);
        Object obj2 = c0578to2.a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public void A() {
        H();
        C0668x2 c0668x2Q = q();
        ArrayList arrayList = this.x;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Animator animator = (Animator) obj;
            if (c0668x2Q.containsKey(animator)) {
                H();
                if (animator != null) {
                    animator.addListener(new C0299jo(this, c0668x2Q));
                    long j = this.d;
                    if (j >= 0) {
                        animator.setDuration(j);
                    }
                    long j2 = this.c;
                    if (j2 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j2);
                    }
                    PathInterpolator pathInterpolator = this.e;
                    if (pathInterpolator != null) {
                        animator.setInterpolator(pathInterpolator);
                    }
                    animator.addListener(new X(1, this));
                    animator.start();
                }
            }
        }
        this.x.clear();
        l();
    }

    public void B(long j) {
        this.d = j;
    }

    public void C() {
    }

    public void D(PathInterpolator pathInterpolator) {
        this.e = pathInterpolator;
    }

    public void E(C0730z8 c0730z8) {
        if (c0730z8 == null) {
            this.y = B;
        } else {
            this.y = c0730z8;
        }
    }

    public void F() {
    }

    public void G(long j) {
        this.c = j;
    }

    public final void H() {
        if (this.s == 0) {
            w(this, T3.b);
            this.u = false;
        }
        this.s++;
    }

    public String I(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.d != -1) {
            sb.append("dur(");
            sb.append(this.d);
            sb.append(") ");
        }
        if (this.c != -1) {
            sb.append("dly(");
            sb.append(this.c);
            sb.append(") ");
        }
        if (this.e != null) {
            sb.append("interp(");
            sb.append(this.e);
            sb.append(") ");
        }
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        ArrayList arrayList2 = this.g;
        if (size > 0 || arrayList2.size() > 0) {
            sb.append("tgts(");
            if (arrayList.size() > 0) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList.get(i));
                }
            }
            if (arrayList2.size() > 0) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList2.get(i2));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    public void a(InterfaceC0355lo interfaceC0355lo) {
        if (this.w == null) {
            this.w = new ArrayList();
        }
        this.w.add(interfaceC0355lo);
    }

    public abstract void c(C0578to c0578to);

    public final void d(View view, boolean z2) {
        if (view == null) {
            return;
        }
        view.getId();
        ArrayList arrayList = this.h;
        if (arrayList == null || !arrayList.contains(view)) {
            if (view.getParent() instanceof ViewGroup) {
                C0578to c0578to = new C0578to(view);
                if (z2) {
                    f(c0578to);
                } else {
                    c(c0578to);
                }
                c0578to.c.add(this);
                e(c0578to);
                if (z2) {
                    b(this.j, view, c0578to);
                } else {
                    b(this.k, view, c0578to);
                }
            }
            if (view instanceof ViewGroup) {
                ArrayList arrayList2 = this.i;
                if (arrayList2 == null || !arrayList2.contains(view)) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int i = 0; i < viewGroup.getChildCount(); i++) {
                        d(viewGroup.getChildAt(i), z2);
                    }
                }
            }
        }
    }

    public void e(C0578to c0578to) {
    }

    public abstract void f(C0578to c0578to);

    public final void g(ViewGroup viewGroup, boolean z2) {
        h(z2);
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        ArrayList arrayList2 = this.g;
        if (size <= 0 && arrayList2.size() <= 0) {
            d(viewGroup, z2);
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            View viewFindViewById = viewGroup.findViewById(((Integer) arrayList.get(i)).intValue());
            if (viewFindViewById != null) {
                C0578to c0578to = new C0578to(viewFindViewById);
                if (z2) {
                    f(c0578to);
                } else {
                    c(c0578to);
                }
                c0578to.c.add(this);
                e(c0578to);
                if (z2) {
                    b(this.j, viewFindViewById, c0578to);
                } else {
                    b(this.k, viewFindViewById, c0578to);
                }
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            View view = (View) arrayList2.get(i2);
            C0578to c0578to2 = new C0578to(view);
            if (z2) {
                f(c0578to2);
            } else {
                c(c0578to2);
            }
            c0578to2.c.add(this);
            e(c0578to2);
            if (z2) {
                b(this.j, view, c0578to2);
            } else {
                b(this.k, view, c0578to2);
            }
        }
    }

    public final void h(boolean z2) {
        if (z2) {
            ((C0668x2) this.j.a).clear();
            ((SparseArray) this.j.b).clear();
            ((C0179ff) this.j.c).a();
        } else {
            ((C0668x2) this.k.a).clear();
            ((SparseArray) this.k.b).clear();
            ((C0179ff) this.k.c).a();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: i */
    public AbstractC0383mo clone() {
        try {
            AbstractC0383mo abstractC0383mo = (AbstractC0383mo) super.clone();
            abstractC0383mo.x = new ArrayList();
            abstractC0383mo.j = new R7(11);
            abstractC0383mo.k = new R7(11);
            abstractC0383mo.n = null;
            abstractC0383mo.o = null;
            abstractC0383mo.v = this;
            abstractC0383mo.w = null;
            return abstractC0383mo;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public Animator j(ViewGroup viewGroup, C0578to c0578to, C0578to c0578to2) {
        return null;
    }

    public void k(ViewGroup viewGroup, R7 r7, R7 r8, ArrayList arrayList, ArrayList arrayList2) {
        int i;
        int i2;
        View view;
        C0578to c0578to;
        Animator animator;
        C0578to c0578to2;
        C0668x2 c0668x2Q = q();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        p().getClass();
        int i3 = 0;
        while (i3 < size) {
            C0578to c0578to3 = (C0578to) arrayList.get(i3);
            C0578to c0578to4 = (C0578to) arrayList2.get(i3);
            if (c0578to3 != null && !c0578to3.c.contains(this)) {
                c0578to3 = null;
            }
            if (c0578to4 != null && !c0578to4.c.contains(this)) {
                c0578to4 = null;
            }
            if ((c0578to3 != null || c0578to4 != null) && (c0578to3 == null || c0578to4 == null || t(c0578to3, c0578to4))) {
                Animator animatorJ = j(viewGroup, c0578to3, c0578to4);
                if (animatorJ != null) {
                    String str = this.b;
                    if (c0578to4 != null) {
                        String[] strArrR = r();
                        view = c0578to4.b;
                        if (strArrR != null && strArrR.length > 0) {
                            c0578to2 = new C0578to(view);
                            C0578to c0578to5 = (C0578to) ((C0668x2) r8.a).get(view);
                            i = size;
                            if (c0578to5 != null) {
                                int i4 = 0;
                                while (i4 < strArrR.length) {
                                    HashMap map = c0578to2.a;
                                    int i5 = i3;
                                    String str2 = strArrR[i4];
                                    map.put(str2, c0578to5.a.get(str2));
                                    i4++;
                                    i3 = i5;
                                }
                            }
                            i2 = i3;
                            int i6 = c0668x2Q.d;
                            int i7 = 0;
                            while (true) {
                                if (i7 >= i6) {
                                    animator = animatorJ;
                                    break;
                                }
                                C0327ko c0327ko = (C0327ko) c0668x2Q.get((Animator) c0668x2Q.f(i7));
                                if (c0327ko.c != null && c0327ko.a == view && c0327ko.b.equals(str) && c0327ko.c.equals(c0578to2)) {
                                    animator = null;
                                    break;
                                }
                                i7++;
                            }
                        } else {
                            i = size;
                            i2 = i3;
                            animator = animatorJ;
                            c0578to2 = null;
                        }
                        animatorJ = animator;
                        c0578to = c0578to2;
                    } else {
                        i = size;
                        i2 = i3;
                        view = c0578to3.b;
                        c0578to = null;
                    }
                    if (animatorJ != null) {
                        WindowId windowId = viewGroup.getWindowId();
                        C0327ko c0327ko2 = new C0327ko();
                        c0327ko2.a = view;
                        c0327ko2.b = str;
                        c0327ko2.c = c0578to;
                        c0327ko2.d = windowId;
                        c0327ko2.e = this;
                        c0327ko2.f = animatorJ;
                        c0668x2Q.put(animatorJ, c0327ko2);
                        this.x.add(animatorJ);
                    }
                }
                i3 = i2 + 1;
                size = i;
            }
            i = size;
            i2 = i3;
            i3 = i2 + 1;
            size = i;
        }
        if (sparseIntArray.size() != 0) {
            for (int i8 = 0; i8 < sparseIntArray.size(); i8++) {
                C0327ko c0327ko3 = (C0327ko) c0668x2Q.get((Animator) this.x.get(sparseIntArray.keyAt(i8)));
                c0327ko3.f.setStartDelay(c0327ko3.f.getStartDelay() + (((long) sparseIntArray.valueAt(i8)) - LongCompanionObject.MAX_VALUE));
            }
        }
    }

    public final void l() {
        int i = this.s - 1;
        this.s = i;
        if (i == 0) {
            w(this, T3.c);
            for (int i2 = 0; i2 < ((C0179ff) this.j.c).f(); i2++) {
                View view = (View) ((C0179ff) this.j.c).g(i2);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i3 = 0; i3 < ((C0179ff) this.k.c).f(); i3++) {
                View view2 = (View) ((C0179ff) this.k.c).g(i3);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.u = true;
        }
    }

    public void m(View view) {
        this.h = n(this.h, view);
    }

    public final C0578to o(View view, boolean z2) {
        N2 n2 = this.l;
        if (n2 != null) {
            return n2.o(view, z2);
        }
        ArrayList arrayList = z2 ? this.n : this.o;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            C0578to c0578to = (C0578to) arrayList.get(i);
            if (c0578to == null) {
                return null;
            }
            if (c0578to.b == view) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            return (C0578to) (z2 ? this.o : this.n).get(i);
        }
        return null;
    }

    public final AbstractC0383mo p() {
        N2 n2 = this.l;
        return n2 != null ? n2.p() : this;
    }

    public String[] r() {
        return null;
    }

    public final C0578to s(View view, boolean z2) {
        N2 n2 = this.l;
        if (n2 != null) {
            return n2.s(view, z2);
        }
        return (C0578to) ((C0668x2) (z2 ? this.j : this.k).a).get(view);
    }

    public boolean t(C0578to c0578to, C0578to c0578to2) {
        if (c0578to != null && c0578to2 != null) {
            String[] strArrR = r();
            if (strArrR != null) {
                for (String str : strArrR) {
                    if (v(c0578to, c0578to2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = c0578to.a.keySet().iterator();
                while (it.hasNext()) {
                    if (v(c0578to, c0578to2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final String toString() {
        return I("");
    }

    public final boolean u(View view) {
        int id = view.getId();
        ArrayList arrayList = this.h;
        if (arrayList != null && arrayList.contains(view)) {
            return false;
        }
        ArrayList arrayList2 = this.f;
        int size = arrayList2.size();
        ArrayList arrayList3 = this.g;
        return (size == 0 && arrayList3.size() == 0) || arrayList2.contains(Integer.valueOf(id)) || arrayList3.contains(view);
    }

    public final void w(AbstractC0383mo abstractC0383mo, T3 t3) {
        AbstractC0383mo abstractC0383mo2 = this.v;
        if (abstractC0383mo2 != null) {
            abstractC0383mo2.w(abstractC0383mo, t3);
        }
        ArrayList arrayList = this.w;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.w.size();
        InterfaceC0355lo[] interfaceC0355loArr = this.p;
        if (interfaceC0355loArr == null) {
            interfaceC0355loArr = new InterfaceC0355lo[size];
        }
        this.p = null;
        InterfaceC0355lo[] interfaceC0355loArr2 = (InterfaceC0355lo[]) this.w.toArray(interfaceC0355loArr);
        for (int i = 0; i < size; i++) {
            InterfaceC0355lo interfaceC0355lo = interfaceC0355loArr2[i];
            switch (t3.a) {
                case 7:
                    interfaceC0355lo.f(abstractC0383mo);
                    break;
                case 8:
                    interfaceC0355lo.d(abstractC0383mo);
                    break;
                case 9:
                    interfaceC0355lo.a(abstractC0383mo);
                    break;
                case 10:
                    interfaceC0355lo.b();
                    break;
                default:
                    interfaceC0355lo.c();
                    break;
            }
            interfaceC0355loArr2[i] = null;
        }
        this.p = interfaceC0355loArr2;
    }

    public void x(ViewGroup viewGroup) {
        if (this.u) {
            return;
        }
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.r);
        this.r = z;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.pause();
        }
        this.r = animatorArr;
        w(this, T3.e);
        this.t = true;
    }

    public void y(InterfaceC0355lo interfaceC0355lo) {
        AbstractC0383mo abstractC0383mo;
        ArrayList arrayList = this.w;
        if (arrayList == null) {
            return;
        }
        if (!arrayList.remove(interfaceC0355lo) && (abstractC0383mo = this.v) != null) {
            abstractC0383mo.y(interfaceC0355lo);
        }
        if (this.w.size() == 0) {
            this.w = null;
        }
    }

    public void z(View view) {
        if (this.t) {
            if (!this.u) {
                ArrayList arrayList = this.q;
                int size = arrayList.size();
                Animator[] animatorArr = (Animator[]) arrayList.toArray(this.r);
                this.r = z;
                for (int i = size - 1; i >= 0; i--) {
                    Animator animator = animatorArr[i];
                    animatorArr[i] = null;
                    animator.resume();
                }
                this.r = animatorArr;
                w(this, T3.f);
            }
            this.t = false;
        }
    }
}
