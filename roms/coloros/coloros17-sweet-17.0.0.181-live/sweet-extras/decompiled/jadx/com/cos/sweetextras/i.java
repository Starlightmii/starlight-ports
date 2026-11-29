package com.cos.sweetextras;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Runnable {
    public final /* synthetic */ Map a;
    public final /* synthetic */ c b;
    public final /* synthetic */ a c;
    public final /* synthetic */ a d;
    public final /* synthetic */ a e;
    public final /* synthetic */ j f;

    public i(j jVar, Map map, c cVar, a aVar, a aVar2, a aVar3) {
        this.f = jVar;
        this.a = map;
        this.b = cVar;
        this.c = aVar;
        this.d = aVar2;
        this.e = aVar3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f.b.applyStatusToUi(this.a, this.b, this.c, this.d, this.e);
    }
}
