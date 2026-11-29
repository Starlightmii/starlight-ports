package androidx.slidingpanelayout.widget;

import androidx.window.layout.DisplayFeature;
import androidx.window.layout.FoldingFeature;
import androidx.window.layout.WindowLayoutInfo;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class c implements wa.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wa.f f2133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f2134b;

    public c(wa.f fVar, e eVar) {
        this.f2133a = fVar;
        this.f2134b = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Iterable, java.lang.Object] */
    @Override // wa.f
    public final Object emit(Object obj, aa.f fVar) throws Throwable {
        b bVar;
        Object next;
        if (fVar instanceof b) {
            bVar = (b) fVar;
            int i7 = bVar.f2131b;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                bVar.f2131b = i7 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, fVar);
            }
        } else {
            bVar = new b(this, fVar);
        }
        Object obj2 = bVar.f2130a;
        ba.a aVar = ba.a.f2642a;
        int i10 = bVar.f2131b;
        if (i10 == 0) {
            ra.i.n(obj2);
            this.f2134b.getClass();
            Iterator it = ((WindowLayoutInfo) obj).f2433a.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((DisplayFeature) next) instanceof FoldingFeature));
            FoldingFeature foldingFeature = next instanceof FoldingFeature ? (FoldingFeature) next : null;
            if (foldingFeature != null) {
                bVar.f2131b = 1;
                if (this.f2133a.emit(foldingFeature, bVar) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ra.i.n(obj2);
        }
        return w9.k.f10214a;
    }
}
