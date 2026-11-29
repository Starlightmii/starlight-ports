package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.util.Log;
import com.coui.appcompat.poplist.COUITouchRecyclerView;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements g1.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2094b;

    public /* synthetic */ f(Object obj, int i9) {
        this.f2093a = i9;
        this.f2094b = obj;
    }

    @Override // g1.f
    public final void e(g1.h hVar, boolean z10, float f3, float f10) {
        switch (this.f2093a) {
            case 0:
                h hVar2 = (h) this.f2094b;
                if (hVar2.f2120k) {
                    hVar2.f2120k = false;
                    hVar2.a();
                }
                break;
            case 1:
                com.coui.appcompat.anim.ability.s sVar = (com.coui.appcompat.anim.ability.s) this.f2094b;
                g1.i iVar = sVar.f3245f;
                g1.d dVar = sVar.f9366a;
                if (dVar != null) {
                    g1.b bVar = dVar.c;
                    if (((ArrayList) bVar.f9024b).remove(iVar)) {
                        ((AtomicInteger) bVar.c).decrementAndGet();
                    }
                    if (bVar.f9023a) {
                        bVar.b();
                    }
                }
                if (!z10) {
                    sVar.f9367b = false;
                }
                j1.q qVar = sVar.c;
                if (qVar != null) {
                    qVar.r(sVar, z10, f3, f10);
                }
                break;
            case 2:
                COUITouchRecyclerView cOUITouchRecyclerView = (COUITouchRecyclerView) this.f2094b;
                Rect rect = cOUITouchRecyclerView.f3863i;
                if (!z10) {
                    rect.set(cOUITouchRecyclerView.f3867s);
                    cOUITouchRecyclerView.I = cOUITouchRecyclerView.K;
                    cOUITouchRecyclerView.L = cOUITouchRecyclerView.N;
                    cOUITouchRecyclerView.F();
                    cOUITouchRecyclerView.f3869u.setBounds(rect);
                    if (!cOUITouchRecyclerView.f3873z) {
                        cOUITouchRecyclerView.B();
                    }
                    cOUITouchRecyclerView.invalidate(rect);
                } else {
                    if (!rect.isEmpty()) {
                        cOUITouchRecyclerView.f3869u.setBounds(rect);
                    }
                    if (COUITouchRecyclerView.T) {
                        Log.d("COUITouchRecyclerView", "startSharedMaskAnim: animation canceled, keeping current bounds: " + rect);
                    }
                }
                break;
            default:
                ((j1.h) this.f2094b).x(hVar);
                break;
        }
    }
}
