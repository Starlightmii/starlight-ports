package org.apache.commons.io.function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a0 implements IOFunction, IOSupplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IOSpliterator f7734a;

    public /* synthetic */ a0(IOSpliterator iOSpliterator) {
        this.f7734a = iOSpliterator;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public Object apply(Object obj) {
        return Boolean.valueOf(this.f7734a.tryAdvance((IOConsumer) obj));
    }

    @Override // org.apache.commons.io.function.IOSupplier, org.apache.commons.lang3.Functions.FailableSupplier
    public Object get() {
        return this.f7734a.trySplit();
    }
}
