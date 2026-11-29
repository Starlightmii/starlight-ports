package androidx.transition;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public class a0 extends u {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2148c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f2146a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2147b = true;
    public boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2149e = 0;

    @Override // androidx.transition.u
    public final u addListener(t tVar) {
        return (a0) super.addListener(tVar);
    }

    @Override // androidx.transition.u
    public final u addTarget(View view) {
        for (int i7 = 0; i7 < this.f2146a.size(); i7++) {
            ((u) this.f2146a.get(i7)).addTarget(view);
        }
        return (a0) super.addTarget(view);
    }

    @Override // androidx.transition.u
    public final void cancel() {
        super.cancel();
        int size = this.f2146a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((u) this.f2146a.get(i7)).cancel();
        }
    }

    @Override // androidx.transition.u
    public final void captureEndValues(b0 b0Var) {
        if (isValidTarget(b0Var.f2153b)) {
            ArrayList arrayList = this.f2146a;
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                u uVar = (u) obj;
                if (uVar.isValidTarget(b0Var.f2153b)) {
                    uVar.captureEndValues(b0Var);
                    b0Var.f2154c.add(uVar);
                }
            }
        }
    }

    @Override // androidx.transition.u
    public final void capturePropagationValues(b0 b0Var) {
        super.capturePropagationValues(b0Var);
        int size = this.f2146a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((u) this.f2146a.get(i7)).capturePropagationValues(b0Var);
        }
    }

    @Override // androidx.transition.u
    public final void captureStartValues(b0 b0Var) {
        if (isValidTarget(b0Var.f2153b)) {
            ArrayList arrayList = this.f2146a;
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                u uVar = (u) obj;
                if (uVar.isValidTarget(b0Var.f2153b)) {
                    uVar.captureStartValues(b0Var);
                    b0Var.f2154c.add(uVar);
                }
            }
        }
    }

    @Override // androidx.transition.u
    public final void createAnimators(ViewGroup viewGroup, c0 c0Var, c0 c0Var2, ArrayList arrayList, ArrayList arrayList2) {
        long startDelay = getStartDelay();
        int size = this.f2146a.size();
        for (int i7 = 0; i7 < size; i7++) {
            u uVar = (u) this.f2146a.get(i7);
            if (startDelay > 0 && (this.f2147b || i7 == 0)) {
                long startDelay2 = uVar.getStartDelay();
                if (startDelay2 > 0) {
                    uVar.setStartDelay(startDelay2 + startDelay);
                } else {
                    uVar.setStartDelay(startDelay);
                }
            }
            uVar.createAnimators(viewGroup, c0Var, c0Var2, arrayList, arrayList2);
        }
    }

    public final void e(u uVar) {
        this.f2146a.add(uVar);
        uVar.mParent = this;
        long j = this.mDuration;
        if (j >= 0) {
            uVar.setDuration(j);
        }
        if ((this.f2149e & 1) != 0) {
            uVar.setInterpolator(getInterpolator());
        }
        if ((this.f2149e & 2) != 0) {
            getPropagation();
            uVar.setPropagation(null);
        }
        if ((this.f2149e & 4) != 0) {
            uVar.setPathMotion(getPathMotion());
        }
        if ((this.f2149e & 8) != 0) {
            uVar.setEpicenterCallback(getEpicenterCallback());
        }
    }

    @Override // androidx.transition.u
    public final u excludeTarget(View view, boolean z10) {
        for (int i7 = 0; i7 < this.f2146a.size(); i7++) {
            ((u) this.f2146a.get(i7)).excludeTarget(view, z10);
        }
        return super.excludeTarget(view, z10);
    }

    public final void f(long j) {
        ArrayList arrayList;
        super.setDuration(j);
        if (this.mDuration < 0 || (arrayList = this.f2146a) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((u) this.f2146a.get(i7)).setDuration(j);
        }
    }

    @Override // androidx.transition.u
    public final void forceToEnd(ViewGroup viewGroup) {
        super.forceToEnd(viewGroup);
        int size = this.f2146a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((u) this.f2146a.get(i7)).forceToEnd(viewGroup);
        }
    }

    @Override // androidx.transition.u
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final a0 setInterpolator(TimeInterpolator timeInterpolator) {
        this.f2149e |= 1;
        ArrayList arrayList = this.f2146a;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                ((u) this.f2146a.get(i7)).setInterpolator(timeInterpolator);
            }
        }
        return (a0) super.setInterpolator(timeInterpolator);
    }

    public final void h(int i7) {
        if (i7 == 0) {
            this.f2147b = true;
        } else {
            if (i7 != 1) {
                throw new AndroidRuntimeException(okio.a.f(i7, "Invalid parameter for TransitionSet ordering: "));
            }
            this.f2147b = false;
        }
    }

    @Override // androidx.transition.u
    public final void pause(View view) {
        super.pause(view);
        int size = this.f2146a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((u) this.f2146a.get(i7)).pause(view);
        }
    }

    @Override // androidx.transition.u
    public final u removeListener(t tVar) {
        return (a0) super.removeListener(tVar);
    }

    @Override // androidx.transition.u
    public final u removeTarget(int i7) {
        for (int i10 = 0; i10 < this.f2146a.size(); i10++) {
            ((u) this.f2146a.get(i10)).removeTarget(i7);
        }
        return (a0) super.removeTarget(i7);
    }

    @Override // androidx.transition.u
    public final void resume(View view) {
        super.resume(view);
        int size = this.f2146a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((u) this.f2146a.get(i7)).resume(view);
        }
    }

    @Override // androidx.transition.u
    public final void runAnimators() {
        if (this.f2146a.isEmpty()) {
            start();
            end();
            return;
        }
        g gVar = new g();
        gVar.f2173b = this;
        ArrayList arrayList = this.f2146a;
        int size = arrayList.size();
        int i7 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((u) obj).addListener(gVar);
        }
        this.f2148c = this.f2146a.size();
        if (this.f2147b) {
            ArrayList arrayList2 = this.f2146a;
            int size2 = arrayList2.size();
            while (i7 < size2) {
                Object obj2 = arrayList2.get(i7);
                i7++;
                ((u) obj2).runAnimators();
            }
            return;
        }
        for (int i11 = 1; i11 < this.f2146a.size(); i11++) {
            ((u) this.f2146a.get(i11 - 1)).addListener(new g(1, (u) this.f2146a.get(i11)));
        }
        u uVar = (u) this.f2146a.get(0);
        if (uVar != null) {
            uVar.runAnimators();
        }
    }

    @Override // androidx.transition.u
    public final void setCanRemoveViews(boolean z10) {
        super.setCanRemoveViews(z10);
        int size = this.f2146a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((u) this.f2146a.get(i7)).setCanRemoveViews(z10);
        }
    }

    @Override // androidx.transition.u
    public final /* bridge */ /* synthetic */ u setDuration(long j) {
        f(j);
        return this;
    }

    @Override // androidx.transition.u
    public final void setEpicenterCallback(s sVar) {
        super.setEpicenterCallback(sVar);
        this.f2149e |= 8;
        int size = this.f2146a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((u) this.f2146a.get(i7)).setEpicenterCallback(sVar);
        }
    }

    @Override // androidx.transition.u
    public final void setPathMotion(o oVar) {
        super.setPathMotion(oVar);
        this.f2149e |= 4;
        if (this.f2146a != null) {
            for (int i7 = 0; i7 < this.f2146a.size(); i7++) {
                ((u) this.f2146a.get(i7)).setPathMotion(oVar);
            }
        }
    }

    @Override // androidx.transition.u
    public final void setPropagation(z zVar) {
        super.setPropagation(null);
        this.f2149e |= 2;
        int size = this.f2146a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((u) this.f2146a.get(i7)).setPropagation(null);
        }
    }

    @Override // androidx.transition.u
    public final u setStartDelay(long j) {
        return (a0) super.setStartDelay(j);
    }

    @Override // androidx.transition.u
    public final String toString(String str) {
        String string = super.toString(str);
        for (int i7 = 0; i7 < this.f2146a.size(); i7++) {
            StringBuilder sbB = n.f.b(string, StringUtils.LF);
            sbB.append(((u) this.f2146a.get(i7)).toString(str + "  "));
            string = sbB.toString();
        }
        return string;
    }

    @Override // androidx.transition.u
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public final u mo0clone() {
        a0 a0Var = (a0) super.mo0clone();
        a0Var.f2146a = new ArrayList();
        int size = this.f2146a.size();
        for (int i7 = 0; i7 < size; i7++) {
            u uVarMo0clone = ((u) this.f2146a.get(i7)).mo0clone();
            a0Var.f2146a.add(uVarMo0clone);
            uVarMo0clone.mParent = a0Var;
        }
        return a0Var;
    }

    @Override // androidx.transition.u
    public final u addTarget(int i7) {
        for (int i10 = 0; i10 < this.f2146a.size(); i10++) {
            ((u) this.f2146a.get(i10)).addTarget(i7);
        }
        return (a0) super.addTarget(i7);
    }

    @Override // androidx.transition.u
    public final u excludeTarget(String str, boolean z10) {
        for (int i7 = 0; i7 < this.f2146a.size(); i7++) {
            ((u) this.f2146a.get(i7)).excludeTarget(str, z10);
        }
        return super.excludeTarget(str, z10);
    }

    @Override // androidx.transition.u
    public final u removeTarget(View view) {
        for (int i7 = 0; i7 < this.f2146a.size(); i7++) {
            ((u) this.f2146a.get(i7)).removeTarget(view);
        }
        return (a0) super.removeTarget(view);
    }

    @Override // androidx.transition.u
    public final u addTarget(String str) {
        for (int i7 = 0; i7 < this.f2146a.size(); i7++) {
            ((u) this.f2146a.get(i7)).addTarget(str);
        }
        return (a0) super.addTarget(str);
    }

    @Override // androidx.transition.u
    public final u excludeTarget(int i7, boolean z10) {
        for (int i10 = 0; i10 < this.f2146a.size(); i10++) {
            ((u) this.f2146a.get(i10)).excludeTarget(i7, z10);
        }
        return super.excludeTarget(i7, z10);
    }

    @Override // androidx.transition.u
    public final u removeTarget(Class cls) {
        for (int i7 = 0; i7 < this.f2146a.size(); i7++) {
            ((u) this.f2146a.get(i7)).removeTarget((Class<?>) cls);
        }
        return (a0) super.removeTarget((Class<?>) cls);
    }

    @Override // androidx.transition.u
    public final u addTarget(Class cls) {
        for (int i7 = 0; i7 < this.f2146a.size(); i7++) {
            ((u) this.f2146a.get(i7)).addTarget((Class<?>) cls);
        }
        return (a0) super.addTarget((Class<?>) cls);
    }

    @Override // androidx.transition.u
    public final u excludeTarget(Class cls, boolean z10) {
        for (int i7 = 0; i7 < this.f2146a.size(); i7++) {
            ((u) this.f2146a.get(i7)).excludeTarget((Class<?>) cls, z10);
        }
        return super.excludeTarget((Class<?>) cls, z10);
    }

    @Override // androidx.transition.u
    public final u removeTarget(String str) {
        for (int i7 = 0; i7 < this.f2146a.size(); i7++) {
            ((u) this.f2146a.get(i7)).removeTarget(str);
        }
        return (a0) super.removeTarget(str);
    }
}
