package org.apache.commons.io.function;

import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements BiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IOBiConsumer f7740b;

    public /* synthetic */ d(IOBiConsumer iOBiConsumer, int i7) {
        this.f7739a = i7;
        this.f7740b = iOBiConsumer;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i7 = this.f7739a;
        IOBiConsumer iOBiConsumer = this.f7740b;
        switch (i7) {
            case 0:
                iOBiConsumer.lambda$asBiConsumer$1(obj, obj2);
                break;
            case 1:
                Erase.accept(iOBiConsumer, obj, obj2);
                break;
            default:
                Erase.accept(iOBiConsumer, obj, obj2);
                break;
        }
    }
}
