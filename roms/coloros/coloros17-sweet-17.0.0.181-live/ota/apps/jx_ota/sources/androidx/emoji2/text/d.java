package androidx.emoji2.text;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class d extends kotlin.reflect.w {
    public final /* synthetic */ e d;

    public d(e eVar) {
        this.d = eVar;
    }

    @Override // kotlin.reflect.w
    public final void C(Throwable th) {
        this.d.f1551a.d(th);
    }

    @Override // kotlin.reflect.w
    public final void D(cb.a aVar) {
        e eVar = this.d;
        eVar.c = aVar;
        eVar.f1552b = new a8.d(eVar.c, new i6.e(2), eVar.f1551a.f1564h);
        j jVar = eVar.f1551a;
        jVar.getClass();
        ArrayList arrayList = new ArrayList();
        jVar.f1559a.writeLock().lock();
        try {
            jVar.c = 1;
            arrayList.addAll(jVar.f1560b);
            jVar.f1560b.clear();
            jVar.f1559a.writeLock().unlock();
            jVar.d.post(new h(arrayList, jVar.c, (Throwable) null));
        } catch (Throwable th) {
            jVar.f1559a.writeLock().unlock();
            throw th;
        }
    }
}
