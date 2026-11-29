package com.oplus.systemui.plugins.seedling.card.animation;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class n implements Runnable {
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ w c;

    public n(w wVar, ArrayList arrayList) {
        this.c = wVar;
        this.b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            v vVar = (v) obj;
            this.c.animateMoveImpl(vVar.a, vVar.b, vVar.c, vVar.d, vVar.e);
        }
        arrayList.clear();
        this.c.f.remove(arrayList);
    }
}
