package org.apache.commons.io.function;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IOConsumer f7777b;

    public /* synthetic */ v(IOConsumer iOConsumer, int i7) {
        this.f7776a = i7;
        this.f7777b = iOConsumer;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i7 = this.f7776a;
        IOConsumer iOConsumer = this.f7777b;
        switch (i7) {
            case 0:
                Erase.accept(iOConsumer, obj);
                break;
            case 1:
                iOConsumer.lambda$asConsumer$2(obj);
                break;
            case 2:
                Erase.accept(iOConsumer, obj);
                break;
            case 3:
                Erase.accept(iOConsumer, obj);
                break;
            default:
                Erase.accept(iOConsumer, obj);
                break;
        }
    }
}
