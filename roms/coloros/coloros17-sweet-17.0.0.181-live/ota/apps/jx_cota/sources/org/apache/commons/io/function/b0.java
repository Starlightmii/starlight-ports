package org.apache.commons.io.function;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b0 implements IOConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7736b;

    public /* synthetic */ b0(int i7, Object obj) {
        this.f7735a = i7;
        this.f7736b = obj;
    }

    @Override // org.apache.commons.io.function.IOConsumer
    public final void accept(Object obj) {
        int i7 = this.f7735a;
        Object obj2 = this.f7736b;
        switch (i7) {
            case 0:
                ((Consumer) obj2).accept(obj);
                break;
            default:
                ((IOSpliterator) obj2).forEachRemaining((IOConsumer) obj);
                break;
        }
    }
}
