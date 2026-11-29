package org.apache.commons.lang3;

import org.apache.commons.lang3.function.FailableIntConsumer;
import org.apache.commons.lang3.function.FailableRunnable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements FailableRunnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7947c;

    public /* synthetic */ m(int i7, int i10, Object obj) {
        this.f7945a = i10;
        this.f7947c = obj;
        this.f7946b = i7;
    }

    @Override // org.apache.commons.lang3.function.FailableRunnable
    public final void run() {
        switch (this.f7945a) {
            case 0:
                Functions.lambda$tryWithResources$15((Functions.FailableRunnable[]) this.f7947c, this.f7946b);
                break;
            default:
                ((FailableIntConsumer) this.f7947c).accept(this.f7946b);
                break;
        }
    }
}
