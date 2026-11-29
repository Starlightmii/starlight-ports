package org.apache.commons.lang3.time;

import java.time.Instant;
import org.apache.commons.lang3.function.FailableConsumer;
import org.apache.commons.lang3.function.FailableRunnable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements FailableConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7977b;

    public /* synthetic */ e(int i7, Object obj) {
        this.f7976a = i7;
        this.f7977b = obj;
    }

    @Override // org.apache.commons.lang3.function.FailableConsumer
    public final void accept(Object obj) {
        int i7 = this.f7976a;
        Object obj2 = this.f7977b;
        switch (i7) {
            case 0:
                ((FailableRunnable) obj2).run();
                break;
            default:
                ((FailableConsumer) obj2).accept((Instant) obj);
                break;
        }
    }
}
