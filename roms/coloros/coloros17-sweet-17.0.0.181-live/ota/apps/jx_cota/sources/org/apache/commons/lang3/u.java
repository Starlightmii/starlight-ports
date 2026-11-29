package org.apache.commons.lang3;

import org.apache.commons.lang3.function.FailableBiConsumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u implements FailableBiConsumer {
    @Override // org.apache.commons.lang3.function.FailableBiConsumer
    public final void accept(Object obj, Object obj2) throws InterruptedException {
        Thread.sleep(((Long) obj).longValue(), ((Integer) obj2).intValue());
    }
}
