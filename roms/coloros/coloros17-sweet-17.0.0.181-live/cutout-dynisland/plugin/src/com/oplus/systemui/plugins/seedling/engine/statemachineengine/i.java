package com.oplus.systemui.plugins.seedling.engine.statemachineengine;

import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Consumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ AbstractC0825d b;
    public final /* synthetic */ AbstractC0825d c;
    public final /* synthetic */ r d;

    public /* synthetic */ i(AbstractC0825d abstractC0825d, AbstractC0825d abstractC0825d2, r rVar, int i) {
        this.a = i;
        this.b = abstractC0825d;
        this.c = abstractC0825d2;
        this.d = rVar;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        InterfaceC0826e it = (InterfaceC0826e) obj;
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(it, "it");
                r rVar = this.d;
                Intrinsics.checkNotNull(rVar);
                it.b(this.b, this.c, rVar);
                break;
            case 1:
                Intrinsics.checkNotNullParameter(it, "it");
                r rVar2 = this.d;
                Intrinsics.checkNotNull(rVar2);
                it.c(this.b, this.c, rVar2);
                break;
            default:
                Intrinsics.checkNotNullParameter(it, "it");
                r rVar3 = this.d;
                Intrinsics.checkNotNull(rVar3);
                it.c(this.b, this.c, rVar3);
                break;
        }
    }
}
