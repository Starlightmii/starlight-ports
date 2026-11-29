package com.pantanal.server.content.decision.cardsupport.shelf;

import android.database.ContentObserver;
import com.oplus.systemui.plugins.r8.Ze;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ContentObserver {
    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        Ze.e("ShelfDecisionCenter", "receive onChange event from ums");
        b bVar = b.c;
        bVar.getClass();
        b.e = kotlinx.coroutines.a.d(bVar, null, new ShelfDecisionCenter$query$1(2, null), 3);
    }
}
