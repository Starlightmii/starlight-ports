package org.apache.commons.lang3;

import java.util.function.Function;
import org.apache.commons.lang3.function.FailableConsumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements FailableConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7950b;

    public /* synthetic */ o(int i7, Object obj) {
        this.f7949a = i7;
        this.f7950b = obj;
    }

    @Override // org.apache.commons.lang3.function.FailableConsumer
    public final void accept(Object obj) {
        int i7 = this.f7949a;
        Object obj2 = this.f7950b;
        switch (i7) {
            case 0:
                ((Functions.FailableConsumer) obj2).accept((Throwable) obj);
                break;
            default:
                ((Function) obj2).apply(obj);
                break;
        }
    }
}
