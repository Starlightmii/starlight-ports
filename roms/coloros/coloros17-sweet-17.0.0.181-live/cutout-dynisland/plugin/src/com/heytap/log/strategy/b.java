package com.heytap.log.strategy;

import android.content.Context;
import com.heytap.log.kit.init.SalvageManager;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Runnable {
    public final /* synthetic */ Context b;
    public final /* synthetic */ e c;

    public b(e eVar, Context context) {
        this.c = eVar;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.b;
        if (context == null) {
            return;
        }
        SalvageManager.queryConfig(context, "");
        if (this.c.o()) {
            SalvageManager.syncSalvageTask(context, "");
        }
    }
}
