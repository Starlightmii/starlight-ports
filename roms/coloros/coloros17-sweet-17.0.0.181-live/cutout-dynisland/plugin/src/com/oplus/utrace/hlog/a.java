package com.oplus.utrace.hlog;

import android.content.Context;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                HLogConfigHelper.doQueryHLogConfig$lambda$6((Context) obj);
                break;
            case 1:
                HLogReceiver.onActionUploadNeedProxy$lambda$15((Function0) obj);
                break;
            default:
                ULoggerImpl$activityLifecycleCallbacks$1.onActivityStopped$lambda$1$lambda$0((ULoggerImpl) obj);
                break;
        }
    }
}
