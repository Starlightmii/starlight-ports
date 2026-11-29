package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.Intent;
import com.oplus.systemui.plugins.seedling.plugin.SeedlingPluginService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Mi implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ Context c;

    public /* synthetic */ Mi(Context context, int i) {
        this.b = i;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new Mi(this.c, 1));
                break;
            case 1:
                fr.Q(this.c, new ExecutorC0389n2(1), fr.s, false);
                break;
            case 2:
                this.c.sendBroadcast(new Intent("oplus.intent.action.LA_CONFIG_LOAD_SUCCESS"), "com.oplus.permission.safe.ASSISTANT");
                break;
            default:
                SeedlingPluginService.onCreate$lambda$1(this.c);
                break;
        }
    }
}
