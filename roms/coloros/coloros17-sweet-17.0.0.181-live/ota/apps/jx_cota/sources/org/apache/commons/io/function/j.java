package org.apache.commons.io.function;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements IOConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7753c;

    public /* synthetic */ j(int i7, Object obj, Object obj2) {
        this.f7751a = i7;
        this.f7752b = obj;
        this.f7753c = obj2;
    }

    @Override // org.apache.commons.io.function.IOConsumer
    public final void accept(Object obj) {
        switch (this.f7751a) {
            case 0:
                ((IOConsumer) this.f7752b).lambda$andThen$1((IOConsumer) this.f7753c, obj);
                break;
            case 1:
                ((IOFunction) this.f7753c).lambda$andThen$2((IOConsumer) this.f7752b, obj);
                break;
            default:
                ((IOFunction) this.f7752b).lambda$andThen$0((Consumer) this.f7753c, obj);
                break;
        }
    }

    public /* synthetic */ j(IOFunction iOFunction, IOConsumer iOConsumer) {
        this.f7751a = 1;
        this.f7753c = iOFunction;
        this.f7752b = iOConsumer;
    }
}
