package com.oplus.anim;

import java.util.concurrent.Callable;
import org.apache.commons.lang3.Functions;
import org.apache.commons.lang3.function.Failable;
import org.apache.commons.lang3.function.FailableCallable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5225b;

    public /* synthetic */ r(int i7, Object obj) {
        this.f5224a = i7;
        this.f5225b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f5224a) {
            case 0:
                return new l((a) this.f5225b);
            case 1:
                return Functions.call((Functions.FailableCallable) this.f5225b);
            default:
                return Failable.call((FailableCallable) this.f5225b);
        }
    }
}
