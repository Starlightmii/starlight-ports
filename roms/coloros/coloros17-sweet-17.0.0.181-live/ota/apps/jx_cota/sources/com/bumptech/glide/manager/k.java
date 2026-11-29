package com.bumptech.glide.manager;

import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class k implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f2982a;

    public k(o oVar) {
        this.f2982a = oVar;
    }

    @Override // com.bumptech.glide.manager.a
    public final void a(boolean z10) {
        ArrayList arrayList;
        s3.o.a();
        synchronized (this.f2982a) {
            arrayList = new ArrayList((HashSet) this.f2982a.d);
        }
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            ((a) obj).a(z10);
        }
    }
}
