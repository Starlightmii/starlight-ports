package com.oplus.systemui.plugins.r8;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowId;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.po, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC0467po implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    public AbstractC0383mo b;
    public ViewGroup c;

    /* JADX WARN: Code duplicated, block: B:100:0x0212  */
    /* JADX WARN: Code duplicated, block: B:101:0x021e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0230  */
    /* JADX WARN: Code duplicated, block: B:132:0x01dc A[EDGE_INSN: B:132:0x01dc->B:88:0x01dc BREAK  A[LOOP:1: B:18:0x0086->B:87:0x01d5], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x004e  */
    /* JADX WARN: Code duplicated, block: B:161:0x01fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0055 A[LOOP:0: B:15:0x0053->B:16:0x0055, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:20:0x008b  */
    /* JADX WARN: Code duplicated, block: B:22:0x008f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0092  */
    /* JADX WARN: Code duplicated, block: B:26:0x0095  */
    /* JADX WARN: Code duplicated, block: B:29:0x009c  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:47:0x0107  */
    /* JADX WARN: Code duplicated, block: B:60:0x014a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0155  */
    /* JADX WARN: Code duplicated, block: B:75:0x019c  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:91:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:93:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:98:0x0204  */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ArrayList arrayList;
        AbstractC0383mo abstractC0383mo;
        int i;
        R7 r7;
        R7 r8;
        C0668x2 c0668x2;
        C0668x2 c0668x3;
        int i2;
        int[] iArr;
        boolean z;
        int i3;
        int i4;
        C0668x2 c0668x2Q;
        int i5;
        Animator animator;
        C0327ko c0327ko;
        View view;
        C0578to c0578to;
        C0578to c0578to2;
        int i6;
        boolean z2;
        int i7;
        View view2;
        C0578to c0578to3;
        C0668x2 c0668x4;
        int i8;
        int i9;
        View view3;
        SparseArray sparseArray;
        int size;
        int i10;
        View view4;
        View view5;
        C0179ff c0179ff;
        int iF;
        int i11;
        View view6;
        int size2;
        int i12;
        ViewGroup viewGroup = this.c;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        ArrayList arrayList2 = AbstractC0495qo.b;
        ViewGroup viewGroup2 = this.c;
        boolean z3 = true;
        if (!arrayList2.remove(viewGroup2)) {
            return true;
        }
        C0668x2 c0668x2B = AbstractC0495qo.b();
        ArrayList arrayList3 = (ArrayList) c0668x2B.get(viewGroup2);
        if (arrayList3 != null) {
            arrayList = arrayList3.size() > 0 ? new ArrayList(arrayList3) : null;
            abstractC0383mo = this.b;
            arrayList3.add(abstractC0383mo);
            abstractC0383mo.a(new C0439oo(this, c0668x2B));
            i = 0;
            abstractC0383mo.g(viewGroup2, false);
            if (arrayList != null) {
                size2 = arrayList.size();
                i12 = 0;
                while (i12 < size2) {
                    Object obj = arrayList.get(i12);
                    i12++;
                    ((AbstractC0383mo) obj).z(viewGroup2);
                }
            }
            abstractC0383mo.n = new ArrayList();
            abstractC0383mo.o = new ArrayList();
            r7 = abstractC0383mo.j;
            r8 = abstractC0383mo.k;
            c0668x2 = new C0668x2((C0668x2) r7.a);
            c0668x3 = new C0668x2((C0668x2) r8.a);
            i2 = 0;
            while (true) {
                iArr = abstractC0383mo.m;
                if (i2 < iArr.length) {
                    break;
                }
                i6 = iArr[i2];
                if (i6 != z3) {
                    z2 = z3;
                    for (i7 = c0668x2.d - 1; i7 >= 0; i7--) {
                        view2 = (View) c0668x2.f(i7);
                        if (view2 == null && abstractC0383mo.u(view2) && (c0578to3 = (C0578to) c0668x3.remove(view2)) != null && abstractC0383mo.u(c0578to3.b)) {
                            abstractC0383mo.n.add((C0578to) c0668x2.g(i7));
                            abstractC0383mo.o.add(c0578to3);
                        }
                    }
                } else if (i6 != 2) {
                    z2 = z3;
                    c0668x4 = (C0668x2) r7.d;
                    i8 = c0668x4.d;
                    for (i9 = 0; i9 < i8; i9++) {
                        view3 = (View) c0668x4.i(i9);
                        if (view3 == null && abstractC0383mo.u(view3)) {
                            View view7 = (View) ((C0668x2) r8.d).get(c0668x4.f(i9));
                            if (view7 != null && abstractC0383mo.u(view7)) {
                                C0578to c0578to4 = (C0578to) c0668x2.get(view3);
                                C0578to c0578to5 = (C0578to) c0668x3.get(view7);
                                if (c0578to4 != null && c0578to5 != null) {
                                    abstractC0383mo.n.add(c0578to4);
                                    abstractC0383mo.o.add(c0578to5);
                                    c0668x2.remove(view3);
                                    c0668x3.remove(view7);
                                }
                            }
                        }
                    }
                } else if (i6 != 3) {
                    if (i6 == 4) {
                        c0179ff = (C0179ff) r7.c;
                        iF = c0179ff.f();
                        i11 = i;
                        while (i11 < iF) {
                            view6 = (View) c0179ff.g(i11);
                            if (view6 == null && abstractC0383mo.u(view6)) {
                                View view8 = (View) ((C0179ff) r8.c).b(c0179ff.d(i11));
                                if (view8 != null && abstractC0383mo.u(view8)) {
                                    C0578to c0578to6 = (C0578to) c0668x2.get(view6);
                                    C0578to c0578to7 = (C0578to) c0668x3.get(view8);
                                    if (c0578to6 != null && c0578to7 != null) {
                                        abstractC0383mo.n.add(c0578to6);
                                        abstractC0383mo.o.add(c0578to7);
                                        c0668x2.remove(view6);
                                        c0668x3.remove(view8);
                                    }
                                }
                            }
                            i11++;
                            z3 = z3;
                        }
                    }
                    z2 = z3;
                } else {
                    z2 = z3;
                    sparseArray = (SparseArray) r7.b;
                    SparseArray sparseArray2 = (SparseArray) r8.b;
                    size = sparseArray.size();
                    for (i10 = 0; i10 < size; i10++) {
                        view4 = (View) sparseArray.valueAt(i10);
                        if (view4 == null && abstractC0383mo.u(view4) && (view5 = (View) sparseArray2.get(sparseArray.keyAt(i10))) != null && abstractC0383mo.u(view5)) {
                            C0578to c0578to8 = (C0578to) c0668x2.get(view4);
                            C0578to c0578to9 = (C0578to) c0668x3.get(view5);
                            if (c0578to8 != null && c0578to9 != null) {
                                abstractC0383mo.n.add(c0578to8);
                                abstractC0383mo.o.add(c0578to9);
                                c0668x2.remove(view4);
                                c0668x3.remove(view5);
                            }
                        }
                    }
                }
                i2++;
                z3 = z2;
                i = 0;
            }
            z = z3;
            for (i3 = 0; i3 < c0668x2.d; i3++) {
                c0578to2 = (C0578to) c0668x2.i(i3);
                if (abstractC0383mo.u(c0578to2.b)) {
                    abstractC0383mo.n.add(c0578to2);
                    abstractC0383mo.o.add(null);
                }
            }
            for (i4 = 0; i4 < c0668x3.d; i4++) {
                c0578to = (C0578to) c0668x3.i(i4);
                if (abstractC0383mo.u(c0578to.b)) {
                    abstractC0383mo.o.add(c0578to);
                    abstractC0383mo.n.add(null);
                }
            }
            c0668x2Q = AbstractC0383mo.q();
            int i13 = c0668x2Q.d;
            WindowId windowId = viewGroup2.getWindowId();
            i5 = i13 - 1;
            while (i5 >= 0) {
                animator = (Animator) c0668x2Q.f(i5);
                if (animator == null && (c0327ko = (C0327ko) c0668x2Q.get(animator)) != null && (view = c0327ko.a) != null && windowId.equals(c0327ko.d)) {
                    boolean z4 = z;
                    C0578to c0578toS = abstractC0383mo.s(view, z4);
                    C0578to c0578toO = abstractC0383mo.o(view, z4);
                    if (c0578toS == null && c0578toO == null) {
                        c0578toO = (C0578to) ((C0668x2) abstractC0383mo.k.a).get(view);
                    }
                    if (c0578toS != null || c0578toO != null) {
                        C0578to c0578to10 = c0327ko.c;
                        AbstractC0383mo abstractC0383mo2 = c0327ko.e;
                        if (abstractC0383mo2.t(c0578to10, c0578toO)) {
                            abstractC0383mo2.p().getClass();
                            if (animator.isRunning() || animator.isStarted()) {
                                animator.cancel();
                            } else {
                                c0668x2Q.remove(animator);
                            }
                        }
                    }
                }
                i5--;
                z = true;
            }
            abstractC0383mo.k(viewGroup2, abstractC0383mo.j, abstractC0383mo.k, abstractC0383mo.n, abstractC0383mo.o);
            abstractC0383mo.A();
            return true;
        }
        arrayList3 = new ArrayList();
        c0668x2B.put(viewGroup2, arrayList3);
        abstractC0383mo = this.b;
        arrayList3.add(abstractC0383mo);
        abstractC0383mo.a(new C0439oo(this, c0668x2B));
        i = 0;
        abstractC0383mo.g(viewGroup2, false);
        if (arrayList != null) {
            size2 = arrayList.size();
            i12 = 0;
            while (i12 < size2) {
                Object obj2 = arrayList.get(i12);
                i12++;
                ((AbstractC0383mo) obj2).z(viewGroup2);
            }
        }
        abstractC0383mo.n = new ArrayList();
        abstractC0383mo.o = new ArrayList();
        r7 = abstractC0383mo.j;
        r8 = abstractC0383mo.k;
        c0668x2 = new C0668x2((C0668x2) r7.a);
        c0668x3 = new C0668x2((C0668x2) r8.a);
        i2 = 0;
        while (true) {
            iArr = abstractC0383mo.m;
            if (i2 < iArr.length) {
                break;
                break;
            }
            i6 = iArr[i2];
            if (i6 != z3) {
                z2 = z3;
                while (i7 >= 0) {
                    view2 = (View) c0668x2.f(i7);
                    if (view2 == null) {
                    }
                }
            } else if (i6 != 2) {
                z2 = z3;
                c0668x4 = (C0668x2) r7.d;
                i8 = c0668x4.d;
                while (i9 < i8) {
                    view3 = (View) c0668x4.i(i9);
                    if (view3 == null) {
                    }
                }
            } else if (i6 != 3) {
                if (i6 == 4) {
                    c0179ff = (C0179ff) r7.c;
                    iF = c0179ff.f();
                    i11 = i;
                    while (i11 < iF) {
                        view6 = (View) c0179ff.g(i11);
                        if (view6 == null) {
                        }
                        i11++;
                        z3 = z3;
                    }
                }
                z2 = z3;
            } else {
                z2 = z3;
                sparseArray = (SparseArray) r7.b;
                SparseArray sparseArray3 = (SparseArray) r8.b;
                size = sparseArray.size();
                while (i10 < size) {
                    view4 = (View) sparseArray.valueAt(i10);
                    if (view4 == null) {
                    }
                }
            }
            i2++;
            z3 = z2;
            i = 0;
        }
        z = z3;
        while (i3 < c0668x2.d) {
            c0578to2 = (C0578to) c0668x2.i(i3);
            if (abstractC0383mo.u(c0578to2.b)) {
                abstractC0383mo.n.add(c0578to2);
                abstractC0383mo.o.add(null);
            }
        }
        while (i4 < c0668x3.d) {
            c0578to = (C0578to) c0668x3.i(i4);
            if (abstractC0383mo.u(c0578to.b)) {
                abstractC0383mo.o.add(c0578to);
                abstractC0383mo.n.add(null);
            }
        }
        c0668x2Q = AbstractC0383mo.q();
        int i14 = c0668x2Q.d;
        WindowId windowId2 = viewGroup2.getWindowId();
        i5 = i14 - 1;
        while (i5 >= 0) {
            animator = (Animator) c0668x2Q.f(i5);
            if (animator == null) {
            }
            i5--;
            z = true;
        }
        abstractC0383mo.k(viewGroup2, abstractC0383mo.j, abstractC0383mo.k, abstractC0383mo.n, abstractC0383mo.o);
        abstractC0383mo.A();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ViewGroup viewGroup = this.c;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        ArrayList arrayList = AbstractC0495qo.b;
        ViewGroup viewGroup2 = this.c;
        arrayList.remove(viewGroup2);
        ArrayList arrayList2 = (ArrayList) AbstractC0495qo.b().get(viewGroup2);
        if (arrayList2 != null && arrayList2.size() > 0) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                ((AbstractC0383mo) obj).z(viewGroup2);
            }
        }
        this.b.h(true);
    }
}
