package androidx.slidingpanelayout.widget;

import androidx.transition.y;
import androidx.window.layout.FoldingFeature;

/* JADX INFO: loaded from: classes.dex */
public final class a implements wa.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f2129a;

    public a(e eVar) {
        this.f2129a = eVar;
    }

    @Override // wa.f
    public final Object emit(Object obj, aa.f fVar) {
        w9.k kVar;
        FoldingFeature foldingFeature = (FoldingFeature) obj;
        r7.b bVar = this.f2129a.d;
        w9.k kVar2 = w9.k.f10214a;
        if (bVar == null) {
            kVar = null;
        } else {
            SlidingPaneLayout slidingPaneLayout = (SlidingPaneLayout) bVar.f8510a;
            slidingPaneLayout.f2124u = foldingFeature;
            androidx.transition.f fVar2 = new androidx.transition.f();
            fVar2.setDuration(300L);
            fVar2.setInterpolator(k0.a.b(0.2f, 0.0f, 0.0f, 1.0f));
            y.a(slidingPaneLayout, fVar2);
            slidingPaneLayout.requestLayout();
            kVar = kVar2;
        }
        return kVar == ba.a.f2642a ? kVar : kVar2;
    }
}
