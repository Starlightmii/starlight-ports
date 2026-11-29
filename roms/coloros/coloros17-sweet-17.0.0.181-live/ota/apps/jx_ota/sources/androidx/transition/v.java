package androidx.transition;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class v extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f2326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2327b;
    public int c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2328e;

    @Override // androidx.transition.p
    public final p addListener(o oVar) {
        return (v) super.addListener(oVar);
    }

    @Override // androidx.transition.p
    public final p addTarget(View view) {
        for (int i9 = 0; i9 < this.f2326a.size(); i9++) {
            ((p) this.f2326a.get(i9)).addTarget(view);
        }
        return (v) super.addTarget(view);
    }

    @Override // androidx.transition.p
    public final void cancel() {
        super.cancel();
        int size = this.f2326a.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((p) this.f2326a.get(i9)).cancel();
        }
    }

    @Override // androidx.transition.p
    public final void captureEndValues(w wVar) {
        if (isValidTarget(wVar.f2330b)) {
            for (p pVar : this.f2326a) {
                if (pVar.isValidTarget(wVar.f2330b)) {
                    pVar.captureEndValues(wVar);
                    wVar.c.add(pVar);
                }
            }
        }
    }

    @Override // androidx.transition.p
    public final void capturePropagationValues(w wVar) {
        super.capturePropagationValues(wVar);
        int size = this.f2326a.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((p) this.f2326a.get(i9)).capturePropagationValues(wVar);
        }
    }

    @Override // androidx.transition.p
    public final void captureStartValues(w wVar) {
        if (isValidTarget(wVar.f2330b)) {
            for (p pVar : this.f2326a) {
                if (pVar.isValidTarget(wVar.f2330b)) {
                    pVar.captureStartValues(wVar);
                    wVar.c.add(pVar);
                }
            }
        }
    }

    @Override // androidx.transition.p
    public final void createAnimators(ViewGroup viewGroup, x xVar, x xVar2, ArrayList arrayList, ArrayList arrayList2) {
        long startDelay = getStartDelay();
        int size = this.f2326a.size();
        for (int i9 = 0; i9 < size; i9++) {
            p pVar = (p) this.f2326a.get(i9);
            if (startDelay > 0 && (this.f2327b || i9 == 0)) {
                long startDelay2 = pVar.getStartDelay();
                if (startDelay2 > 0) {
                    pVar.setStartDelay(startDelay2 + startDelay);
                } else {
                    pVar.setStartDelay(startDelay);
                }
            }
            pVar.createAnimators(viewGroup, xVar, xVar2, arrayList, arrayList2);
        }
    }

    @Override // androidx.transition.p
    public final p excludeTarget(View view, boolean z10) {
        for (int i9 = 0; i9 < this.f2326a.size(); i9++) {
            ((p) this.f2326a.get(i9)).excludeTarget(view, z10);
        }
        return super.excludeTarget(view, z10);
    }

    public final void f(p pVar) {
        this.f2326a.add(pVar);
        pVar.mParent = this;
        long j2 = this.mDuration;
        if (j2 >= 0) {
            pVar.setDuration(j2);
        }
        if ((this.f2328e & 1) != 0) {
            pVar.setInterpolator(getInterpolator());
        }
        if ((this.f2328e & 2) != 0) {
            getPropagation();
            pVar.setPropagation(null);
        }
        if ((this.f2328e & 4) != 0) {
            pVar.setPathMotion(getPathMotion());
        }
        if ((this.f2328e & 8) != 0) {
            pVar.setEpicenterCallback(getEpicenterCallback());
        }
    }

    @Override // androidx.transition.p
    public final void forceToEnd(ViewGroup viewGroup) {
        super.forceToEnd(viewGroup);
        int size = this.f2326a.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((p) this.f2326a.get(i9)).forceToEnd(viewGroup);
        }
    }

    public final void g(long j2) {
        ArrayList arrayList;
        super.setDuration(j2);
        if (this.mDuration < 0 || (arrayList = this.f2326a) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((p) this.f2326a.get(i9)).setDuration(j2);
        }
    }

    @Override // androidx.transition.p
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final v setInterpolator(TimeInterpolator timeInterpolator) {
        this.f2328e |= 1;
        ArrayList arrayList = this.f2326a;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i9 = 0; i9 < size; i9++) {
                ((p) this.f2326a.get(i9)).setInterpolator(timeInterpolator);
            }
        }
        return (v) super.setInterpolator(timeInterpolator);
    }

    public final void i(int i9) {
        if (i9 == 0) {
            this.f2327b = true;
        } else {
            if (i9 != 1) {
                throw new AndroidRuntimeException(androidx.view.e.f(i9, "Invalid parameter for TransitionSet ordering: "));
            }
            this.f2327b = false;
        }
    }

    @Override // androidx.transition.p
    public final void pause(View view) {
        super.pause(view);
        int size = this.f2326a.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((p) this.f2326a.get(i9)).pause(view);
        }
    }

    @Override // androidx.transition.p
    public final p removeListener(o oVar) {
        return (v) super.removeListener(oVar);
    }

    @Override // androidx.transition.p
    public final p removeTarget(int i9) {
        for (int i10 = 0; i10 < this.f2326a.size(); i10++) {
            ((p) this.f2326a.get(i10)).removeTarget(i9);
        }
        return (v) super.removeTarget(i9);
    }

    @Override // androidx.transition.p
    public final void resume(View view) {
        super.resume(view);
        int size = this.f2326a.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((p) this.f2326a.get(i9)).resume(view);
        }
    }

    @Override // androidx.transition.p
    public final void runAnimators() {
        if (this.f2326a.isEmpty()) {
            start();
            end();
            return;
        }
        g gVar = new g();
        gVar.f2310b = this;
        Iterator it = this.f2326a.iterator();
        while (it.hasNext()) {
            ((p) it.next()).addListener(gVar);
        }
        this.c = this.f2326a.size();
        if (this.f2327b) {
            Iterator it2 = this.f2326a.iterator();
            while (it2.hasNext()) {
                ((p) it2.next()).runAnimators();
            }
            return;
        }
        for (int i9 = 1; i9 < this.f2326a.size(); i9++) {
            ((p) this.f2326a.get(i9 - 1)).addListener(new g((p) this.f2326a.get(i9), 1));
        }
        p pVar = (p) this.f2326a.get(0);
        if (pVar != null) {
            pVar.runAnimators();
        }
    }

    @Override // androidx.transition.p
    public final void setCanRemoveViews(boolean z10) {
        super.setCanRemoveViews(z10);
        int size = this.f2326a.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((p) this.f2326a.get(i9)).setCanRemoveViews(z10);
        }
    }

    @Override // androidx.transition.p
    public final /* bridge */ /* synthetic */ p setDuration(long j2) {
        g(j2);
        return this;
    }

    @Override // androidx.transition.p
    public final void setEpicenterCallback(n nVar) {
        super.setEpicenterCallback(nVar);
        this.f2328e |= 8;
        int size = this.f2326a.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((p) this.f2326a.get(i9)).setEpicenterCallback(nVar);
        }
    }

    @Override // androidx.transition.p
    public final void setPathMotion(j jVar) {
        super.setPathMotion(jVar);
        this.f2328e |= 4;
        if (this.f2326a != null) {
            for (int i9 = 0; i9 < this.f2326a.size(); i9++) {
                ((p) this.f2326a.get(i9)).setPathMotion(jVar);
            }
        }
    }

    @Override // androidx.transition.p
    public final void setPropagation(u uVar) {
        super.setPropagation(null);
        this.f2328e |= 2;
        int size = this.f2326a.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((p) this.f2326a.get(i9)).setPropagation(null);
        }
    }

    @Override // androidx.transition.p
    public final p setSceneRoot(ViewGroup viewGroup) {
        super.setSceneRoot(viewGroup);
        int size = this.f2326a.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((p) this.f2326a.get(i9)).setSceneRoot(viewGroup);
        }
        return this;
    }

    @Override // androidx.transition.p
    public final p setStartDelay(long j2) {
        return (v) super.setStartDelay(j2);
    }

    @Override // androidx.transition.p
    public final String toString(String str) {
        String string = super.toString(str);
        for (int i9 = 0; i9 < this.f2326a.size(); i9++) {
            StringBuilder sbU = androidx.view.e.u(string, "\n");
            sbU.append(((p) this.f2326a.get(i9)).toString(str + "  "));
            string = sbU.toString();
        }
        return string;
    }

    @Override // androidx.transition.p
    /* JADX INFO: renamed from: clone */
    public final p mo1clone() {
        v vVar = (v) super.mo1clone();
        vVar.f2326a = new ArrayList();
        int size = this.f2326a.size();
        for (int i9 = 0; i9 < size; i9++) {
            p pVarMo1clone = ((p) this.f2326a.get(i9)).mo1clone();
            vVar.f2326a.add(pVarMo1clone);
            pVarMo1clone.mParent = vVar;
        }
        return vVar;
    }

    @Override // androidx.transition.p
    public final p addTarget(int i9) {
        for (int i10 = 0; i10 < this.f2326a.size(); i10++) {
            ((p) this.f2326a.get(i10)).addTarget(i9);
        }
        return (v) super.addTarget(i9);
    }

    @Override // androidx.transition.p
    public final p excludeTarget(String str, boolean z10) {
        for (int i9 = 0; i9 < this.f2326a.size(); i9++) {
            ((p) this.f2326a.get(i9)).excludeTarget(str, z10);
        }
        return super.excludeTarget(str, z10);
    }

    @Override // androidx.transition.p
    public final p removeTarget(View view) {
        for (int i9 = 0; i9 < this.f2326a.size(); i9++) {
            ((p) this.f2326a.get(i9)).removeTarget(view);
        }
        return (v) super.removeTarget(view);
    }

    @Override // androidx.transition.p
    public final p addTarget(String str) {
        for (int i9 = 0; i9 < this.f2326a.size(); i9++) {
            ((p) this.f2326a.get(i9)).addTarget(str);
        }
        return (v) super.addTarget(str);
    }

    @Override // androidx.transition.p
    public final p excludeTarget(int i9, boolean z10) {
        for (int i10 = 0; i10 < this.f2326a.size(); i10++) {
            ((p) this.f2326a.get(i10)).excludeTarget(i9, z10);
        }
        return super.excludeTarget(i9, z10);
    }

    @Override // androidx.transition.p
    public final p removeTarget(Class cls) {
        for (int i9 = 0; i9 < this.f2326a.size(); i9++) {
            ((p) this.f2326a.get(i9)).removeTarget((Class<?>) cls);
        }
        return (v) super.removeTarget((Class<?>) cls);
    }

    @Override // androidx.transition.p
    public final p addTarget(Class cls) {
        for (int i9 = 0; i9 < this.f2326a.size(); i9++) {
            ((p) this.f2326a.get(i9)).addTarget((Class<?>) cls);
        }
        return (v) super.addTarget((Class<?>) cls);
    }

    @Override // androidx.transition.p
    public final p excludeTarget(Class cls, boolean z10) {
        for (int i9 = 0; i9 < this.f2326a.size(); i9++) {
            ((p) this.f2326a.get(i9)).excludeTarget((Class<?>) cls, z10);
        }
        return super.excludeTarget((Class<?>) cls, z10);
    }

    @Override // androidx.transition.p
    public final p removeTarget(String str) {
        for (int i9 = 0; i9 < this.f2326a.size(); i9++) {
            ((p) this.f2326a.get(i9)).removeTarget(str);
        }
        return (v) super.removeTarget(str);
    }
}
