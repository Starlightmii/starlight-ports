package com.oplus.systemui.plugins.r8;

import android.view.View;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.seedling.ISeedling;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.OnLoadCallback;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Zk implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ pantanal.app.seedling.d c;

    public /* synthetic */ Zk(pantanal.app.seedling.d dVar, int i) {
        this.b = i;
        this.c = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                pantanal.app.seedling.d this$0 = this.c;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.k();
                break;
            default:
                pantanal.app.seedling.d this$1 = this.c;
                Intrinsics.checkNotNullParameter(this$1, "this$0");
                if (this$1.q != null) {
                    Oh oh = Oh.b;
                    String str = this$1.e;
                    ISeedling iSeedling = this$1.q;
                    Unit unit = null;
                    ILog.DefaultImpls.w$default(oh, "SeedCardEngine", str + ",delayNotifyTask,notify onPartSuccess,view = " + (iSeedling != null ? iSeedling.getView() : null), false, null, false, 0, false, null, 252, null);
                    Sk sk = this$1.b;
                    ISeedling iSeedling2 = this$1.q;
                    Intrinsics.checkNotNull(iSeedling2);
                    View view = iSeedling2.getView();
                    Intrinsics.checkNotNullParameter(view, "view");
                    ILog.DefaultImpls.i$default(oh, "SeedlingCard", sk.a.h + " engineCardLoadCallback onPartSuccess,code: 2008, view:" + view, false, null, false, 0, false, null, 252, null);
                    pantanal.app.seedling.b bVar = sk.a;
                    bVar.j = view;
                    OnLoadCallback onLoadCallback = bVar.m;
                    if (onLoadCallback != null) {
                        onLoadCallback.onError(2008, "seedling card load onPartSuccess,u can still get view.");
                        unit = Unit.a;
                    }
                    if (unit == null) {
                        ILog.DefaultImpls.e$default(oh, "SeedlingCard", com.heytap.log.a.f(sk.a.h, " engineCardLoadCallback,onPartSuccess clientCallBack is null."), false, null, false, 0, false, null, 252, null);
                    }
                    this$1.m = false;
                } else {
                    ILog.DefaultImpls.w$default(Oh.b, "SeedCardEngine", com.heytap.log.a.f(this$1.e, ",delayNotifyTask,iSeedling is null,maybe alread released."), false, null, false, 0, false, null, 252, null);
                }
                break;
        }
    }
}
