package com.oplus.systemui.plugins.baseservice.common;

import android.app.OplusActivityTaskManager;
import com.oplus.systemui.plugins.common.util.o;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ g c;

    public /* synthetic */ e(g gVar, int i) {
        this.b = i;
        this.c = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                g gVar = this.c;
                if (!gVar.b) {
                    o.d("Base", "TaskVisibleManagerImpl", "already unregistered", null, 8);
                } else {
                    OplusActivityTaskManager oplusActivityTaskManager = OplusActivityTaskManager.getInstance();
                    f fVar = gVar.c;
                    boolean zUnregisterTaskInfoChangeListener = oplusActivityTaskManager.unregisterTaskInfoChangeListener(fVar);
                    gVar.b = !zUnregisterTaskInfoChangeListener;
                    o.d("Base", "TaskVisibleManagerImpl", "unregister res = " + zUnregisterTaskInfoChangeListener + " " + fVar, null, 8);
                }
                break;
            default:
                g gVar2 = this.c;
                if (!gVar2.b) {
                    OplusActivityTaskManager oplusActivityTaskManager2 = OplusActivityTaskManager.getInstance();
                    f fVar2 = gVar2.c;
                    boolean zRegisterTaskInfoChangeListener = oplusActivityTaskManager2.registerTaskInfoChangeListener(fVar2, 1, 0);
                    gVar2.b = zRegisterTaskInfoChangeListener;
                    o.d("Base", "TaskVisibleManagerImpl", "register res = " + zRegisterTaskInfoChangeListener + " " + fVar2, null, 8);
                } else {
                    o.d("Base", "TaskVisibleManagerImpl", "already registered", null, 8);
                }
                break;
        }
    }
}
