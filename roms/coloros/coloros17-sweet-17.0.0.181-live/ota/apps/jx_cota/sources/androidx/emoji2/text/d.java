package androidx.emoji2.text;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class d extends com.bumptech.glide.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f1376a;

    public d(e eVar) {
        this.f1376a = eVar;
    }

    @Override // com.bumptech.glide.c
    public final void n(Throwable th) {
        this.f1376a.f1377a.d(th);
    }

    @Override // com.bumptech.glide.c
    public final void o(t tVar) {
        e eVar = this.f1376a;
        eVar.f1379c = tVar;
        t tVar2 = eVar.f1379c;
        i iVar = eVar.f1377a;
        eVar.f1378b = new t8.a(tVar2, iVar.f1389g, iVar.f1391i, n.a());
        i iVar2 = eVar.f1377a;
        iVar2.getClass();
        ArrayList arrayList = new ArrayList();
        iVar2.f1384a.writeLock().lock();
        try {
            iVar2.f1386c = 1;
            arrayList.addAll(iVar2.f1385b);
            iVar2.f1385b.clear();
            iVar2.f1384a.writeLock().unlock();
            iVar2.d.post(new a8.c(arrayList, iVar2.f1386c, (Throwable) null));
        } catch (Throwable th) {
            iVar2.f1384a.writeLock().unlock();
            throw th;
        }
    }
}
