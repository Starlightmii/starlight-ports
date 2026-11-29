package com.heytap.log.strategy;

import android.content.Context;
import com.heytap.log.kit.init.SalvageManager;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Runnable {
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;
    public final /* synthetic */ e d;

    public c(e eVar, Context context, String str) {
        this.d = eVar;
        this.b = context;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.b;
        if (context == null) {
            return;
        }
        String str = this.c;
        SalvageManager.queryConfig(context, str);
        if (this.d.o()) {
            SalvageManager.syncSalvageTask(context, str);
        }
    }
}
