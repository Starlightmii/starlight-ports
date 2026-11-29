package com.oplus.nearx.cloudconfig.observable;

import android.os.Handler;
import android.os.Looper;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/oplus/nearx/cloudconfig/observable/e;", "invoke", "()Lcom/oplus/nearx/cloudconfig/observable/e;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class Scheduler$mainWorker$2 extends Lambda implements sf.a {
    public static final Scheduler$mainWorker$2 INSTANCE = new Scheduler$mainWorker$2();

    public Scheduler$mainWorker$2() {
        super(0);
    }

    @Override // sf.a
    /* JADX INFO: renamed from: invoke */
    public final e mo43invoke() {
        e eVar = new e();
        new Handler(Looper.getMainLooper());
        return eVar;
    }
}
