package com.oplus.systemui.plugins.seedling.card.window;

import android.content.Context;
import android.content.IntentFilter;
import com.oplus.systemui.plugins.common.util.o;
import kotlin.Result;
import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ i c;

    public /* synthetic */ g(i iVar, int i) {
        this.b = i;
        this.c = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objA;
        switch (this.b) {
            case 0:
                i iVar = this.c;
                Context context = iVar.b;
                if (context != null) {
                    context.registerReceiver(iVar.n, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"), 2);
                }
                break;
            default:
                i iVar2 = this.c;
                try {
                    Context context2 = iVar2.b;
                    if (context2 != null) {
                        context2.unregisterReceiver(iVar2.n);
                        objA = Unit.a;
                    } else {
                        objA = null;
                    }
                } catch (Throwable th) {
                    objA = kotlin.b.a(th);
                }
                Throwable thA = Result.a(objA);
                if (thA != null && !(thA instanceof IllegalArgumentException)) {
                    o.h("CapsuleCard", "SeedlingCardWindowController", "unregister receiver with exception", thA);
                    break;
                }
                break;
        }
    }
}
