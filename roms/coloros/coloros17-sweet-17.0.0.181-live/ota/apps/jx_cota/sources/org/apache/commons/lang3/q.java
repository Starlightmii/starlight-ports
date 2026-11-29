package org.apache.commons.lang3;

import org.apache.commons.lang3.function.FailableBiConsumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q implements FailableBiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7954b;

    public /* synthetic */ q(int i7, Object obj) {
        this.f7953a = i7;
        this.f7954b = obj;
    }

    @Override // org.apache.commons.lang3.function.FailableBiConsumer
    public final void accept(Object obj, Object obj2) throws InterruptedException {
        Long l2 = (Long) obj;
        switch (this.f7953a) {
            case 0:
                this.f7954b.wait(l2.longValue(), ((Integer) obj2).intValue());
                break;
            default:
                ((Thread) this.f7954b).join(l2.longValue(), ((Integer) obj2).intValue());
                break;
        }
    }
}
