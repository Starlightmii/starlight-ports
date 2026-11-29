package org.apache.commons.lang3.function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements FailableConsumer {
    @Override // org.apache.commons.lang3.function.FailableConsumer
    public final void accept(Object obj) {
        Failable.rethrow((Throwable) obj);
    }
}
