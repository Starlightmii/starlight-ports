package b4;

import android.graphics.Rect;
import android.util.Log;
import com.coui.appcompat.poplist.COUITouchRecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements y3.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2567b;

    public /* synthetic */ j(int i7, Object obj) {
        this.f2566a = i7;
        this.f2567b = obj;
    }

    @Override // y3.e
    public final void onAnimationEnd(y3.g gVar, boolean z10, float f2, float f10) {
        switch (this.f2566a) {
            case 0:
                ((k) this.f2567b).u(gVar);
                break;
            case 1:
                w3.e eVar = (w3.e) this.f2567b;
                y3.h hVar = eVar.f10018g;
                y3.c cVar = eVar.f11047a;
                if (cVar != null) {
                    cVar.h(hVar);
                }
                if (!z10) {
                    eVar.f11049c = false;
                }
                v vVar = eVar.d;
                if (vVar != null) {
                    vVar.g(eVar, z10, f2, f10);
                }
                break;
            case 2:
                COUITouchRecyclerView cOUITouchRecyclerView = (COUITouchRecyclerView) this.f2567b;
                Rect rect = cOUITouchRecyclerView.f3443i;
                if (!z10) {
                    rect.set(cOUITouchRecyclerView.f3446m);
                    cOUITouchRecyclerView.A = cOUITouchRecyclerView.C;
                    cOUITouchRecyclerView.D = cOUITouchRecyclerView.F;
                    cOUITouchRecyclerView.D();
                    cOUITouchRecyclerView.f3448o.setBounds(rect);
                    if (!cOUITouchRecyclerView.f3453t) {
                        cOUITouchRecyclerView.z();
                    }
                    cOUITouchRecyclerView.invalidate(rect);
                } else {
                    if (!rect.isEmpty()) {
                        cOUITouchRecyclerView.f3448o.setBounds(rect);
                    }
                    if (COUITouchRecyclerView.L) {
                        Log.d("COUITouchRecyclerView", "startSharedMaskAnim: animation canceled, keeping current bounds: " + rect);
                    }
                }
                break;
            case 3:
                z3.a aVar = (z3.a) this.f2567b;
                y3.h hVar2 = aVar.f11046i;
                y3.c cVar2 = aVar.f11047a;
                if (cVar2 != null) {
                    cVar2.h(hVar2);
                }
                if (!z10) {
                    aVar.f11049c = false;
                }
                v vVar2 = aVar.d;
                if (vVar2 != null) {
                    vVar2.g(aVar, z10, f2, f10);
                }
                break;
            case 4:
                z3.a aVar2 = (z3.a) this.f2567b;
                y3.h hVar3 = aVar2.f11046i;
                y3.c cVar3 = aVar2.f11047a;
                if (cVar3 != null) {
                    cVar3.h(hVar3);
                }
                if (!z10) {
                    aVar2.f11049c = false;
                }
                v vVar3 = aVar2.d;
                if (vVar3 != null) {
                    vVar3.g(aVar2, z10, f2, f10);
                    aVar2.d = null;
                }
                break;
            case 5:
                z3.c cVar4 = (z3.c) this.f2567b;
                y3.h hVar4 = cVar4.j;
                y3.c cVar5 = cVar4.f11047a;
                if (cVar5 != null) {
                    cVar5.h(hVar4);
                }
                if (!z10) {
                    cVar4.f11049c = false;
                }
                v vVar4 = cVar4.d;
                if (vVar4 != null) {
                    vVar4.g(cVar4, z10, f2, f10);
                }
                break;
            default:
                z3.c cVar6 = (z3.c) this.f2567b;
                y3.h hVar5 = cVar6.j;
                y3.c cVar7 = cVar6.f11047a;
                if (cVar7 != null) {
                    cVar7.h(hVar5);
                }
                if (!z10) {
                    cVar6.f11049c = false;
                }
                v vVar5 = cVar6.d;
                if (vVar5 != null) {
                    vVar5.g(cVar6, z10, f2, f10);
                }
                break;
        }
    }
}
