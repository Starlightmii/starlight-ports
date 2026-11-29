package com.google.common.math;

import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements BiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6650a;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        p pVar = (p) obj;
        switch (this.f6650a) {
            case 0:
                pVar.b((p) obj2);
                break;
            default:
                pVar.a(((Number) obj2).doubleValue());
                break;
        }
    }
}
