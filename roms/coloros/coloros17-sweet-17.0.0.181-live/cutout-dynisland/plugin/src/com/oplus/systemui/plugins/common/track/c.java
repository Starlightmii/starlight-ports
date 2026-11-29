package com.oplus.systemui.plugins.common.track;

import com.oplus.utrace.utils.TraceUtil;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ Function0 c;

    public /* synthetic */ c(Function0 function0, int i) {
        this.b = i;
        this.c = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                this.c.invoke();
                break;
            default:
                TraceUtil.runSafeThread$lambda$6(this.c);
                break;
        }
    }
}
