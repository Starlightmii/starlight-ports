package com.oplus.systemui.plugins.r8;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class N2 extends AbstractC0383mo {
    public int F;
    public ArrayList D = new ArrayList();
    public boolean G = false;
    public int H = 0;
    public final boolean E = false;

    public N2() {
        K(new C0536sa(2));
        K(new C0031a6());
        K(new C0536sa(1));
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0383mo
    public final void A() {
        if (this.D.isEmpty()) {
            H();
            l();
            return;
        }
        C0522ro c0522ro = new C0522ro();
        c0522ro.b = this;
        ArrayList arrayList = this.D;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((AbstractC0383mo) obj).a(c0522ro);
        }
        this.F = this.D.size();
        if (this.E) {
            ArrayList arrayList2 = this.D;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                ((AbstractC0383mo) obj2).A();
            }
            return;
        }
        for (int i3 = 1; i3 < this.D.size(); i3++) {
            ((AbstractC0383mo) this.D.get(i3 - 1)).a(new C0522ro((AbstractC0383mo) this.D.get(i3)));
        }
        AbstractC0383mo abstractC0383mo = (AbstractC0383mo) this.D.get(0);
        if (abstractC0383mo != null) {
            abstractC0383mo.A();
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0383mo
    public final void C() {
        this.H |= 8;
        int size = this.D.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC0383mo) this.D.get(i)).C();
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0383mo
    public final void E(C0730z8 c0730z8) {
        super.E(c0730z8);
        this.H |= 4;
        if (this.D != null) {
            for (int i = 0; i < this.D.size(); i++) {
                ((AbstractC0383mo) this.D.get(i)).E(c0730z8);
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0383mo
    public final void F() {
        this.H |= 2;
        int size = this.D.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC0383mo) this.D.get(i)).F();
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0383mo
    public final void G(long j) {
        this.c = j;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0383mo
    public final String I(String str) {
        String strI = super.I(str);
        for (int i = 0; i < this.D.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(strI);
            sb.append("\n");
            sb.append(((AbstractC0383mo) this.D.get(i)).I(str + "  "));
            strI = sb.toString();
        }
        return strI;
    }

    public final void J(com.oplus.systemui.plugins.shared.template.component.media.animator.d dVar) {
        super.a(dVar);
    }

    public final void K(AbstractC0383mo abstractC0383mo) {
        this.D.add(abstractC0383mo);
        abstractC0383mo.l = this;
        long j = this.d;
        if (j >= 0) {
            abstractC0383mo.B(j);
        }
        if ((this.H & 1) != 0) {
            abstractC0383mo.D(this.e);
        }
        if ((this.H & 2) != 0) {
            abstractC0383mo.F();
        }
        if ((this.H & 4) != 0) {
            abstractC0383mo.E(this.y);
        }
        if ((this.H & 8) != 0) {
            abstractC0383mo.C();
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0383mo
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public final void B(long j) {
        ArrayList arrayList;
        this.d = j;
        if (j < 0 || (arrayList = this.D) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC0383mo) this.D.get(i)).B(j);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0383mo
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final void D(PathInterpolator pathInterpolator) {
        this.H |= 1;
        ArrayList arrayList = this.D;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((AbstractC0383mo) this.D.get(i)).D(pathInterpolator);
            }
        }
        this.e = pathInterpolator;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0383mo
    public final void c(C0578to c0578to) {
        if (u(c0578to.b)) {
            ArrayList arrayList = this.D;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                AbstractC0383mo abstractC0383mo = (AbstractC0383mo) obj;
                if (abstractC0383mo.u(c0578to.b)) {
                    abstractC0383mo.c(c0578to);
                    c0578to.c.add(abstractC0383mo);
                }
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0383mo
    public final void e(C0578to c0578to) {
        int size = this.D.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC0383mo) this.D.get(i)).e(c0578to);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0383mo
    public final void f(C0578to c0578to) {
        if (u(c0578to.b)) {
            ArrayList arrayList = this.D;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                AbstractC0383mo abstractC0383mo = (AbstractC0383mo) obj;
                if (abstractC0383mo.u(c0578to.b)) {
                    abstractC0383mo.f(c0578to);
                    c0578to.c.add(abstractC0383mo);
                }
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0383mo
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final AbstractC0383mo clone() {
        N2 n2 = (N2) super.clone();
        n2.D = new ArrayList();
        int size = this.D.size();
        for (int i = 0; i < size; i++) {
            AbstractC0383mo abstractC0383moClone = ((AbstractC0383mo) this.D.get(i)).clone();
            n2.D.add(abstractC0383moClone);
            abstractC0383moClone.l = n2;
        }
        return n2;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0383mo
    public final void k(ViewGroup viewGroup, R7 r7, R7 r8, ArrayList arrayList, ArrayList arrayList2) {
        long j = this.c;
        int size = this.D.size();
        for (int i = 0; i < size; i++) {
            AbstractC0383mo abstractC0383mo = (AbstractC0383mo) this.D.get(i);
            if (j > 0 && (this.E || i == 0)) {
                long j2 = abstractC0383mo.c;
                if (j2 > 0) {
                    abstractC0383mo.G(j2 + j);
                } else {
                    abstractC0383mo.G(j);
                }
            }
            abstractC0383mo.k(viewGroup, r7, r8, arrayList, arrayList2);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0383mo
    public final void m(View view) {
        for (int i = 0; i < this.D.size(); i++) {
            ((AbstractC0383mo) this.D.get(i)).m(view);
        }
        super.m(view);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0383mo
    public final void x(ViewGroup viewGroup) {
        super.x(viewGroup);
        int size = this.D.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC0383mo) this.D.get(i)).x(viewGroup);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0383mo
    public final void z(View view) {
        super.z(view);
        int size = this.D.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC0383mo) this.D.get(i)).z(view);
        }
    }
}
