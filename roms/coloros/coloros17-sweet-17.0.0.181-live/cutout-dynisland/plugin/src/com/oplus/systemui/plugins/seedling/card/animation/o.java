package com.oplus.systemui.plugins.seedling.card.animation;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class o implements Runnable {
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ w c;

    public o(w wVar, ArrayList arrayList) {
        this.c = wVar;
        this.b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            w wVar = this.c;
            if (i >= size) {
                arrayList.clear();
                wVar.e.remove(arrayList);
                return;
            } else {
                Object obj = arrayList.get(i);
                i++;
                wVar.animateAddImpl((RecyclerView.ViewHolder) obj);
            }
        }
    }
}
