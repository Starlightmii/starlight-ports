package com.oplus.systemui.plugins.seedling.engine.statemachineengine;

import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Consumer {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ q b;
    public final /* synthetic */ com.oplus.systemui.plugins.seedling.engine.utils.d c;
    public final /* synthetic */ r d;

    public /* synthetic */ j(q qVar, com.oplus.systemui.plugins.seedling.engine.utils.d dVar, r rVar) {
        this.b = qVar;
        this.c = dVar;
        this.d = rVar;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        r it = (r) obj;
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(it, "it");
                final r rVar = this.d;
                final q qVar = this.b;
                final int i = 0;
                this.c.c(new Consumer() { // from class: com.oplus.systemui.plugins.seedling.engine.statemachineengine.k
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj2) {
                        f it2 = (f) obj2;
                        switch (i) {
                            case 0:
                                Intrinsics.checkNotNullParameter(it2, "it");
                                it2.a(qVar.f(), rVar);
                                break;
                            default:
                                Intrinsics.checkNotNullParameter(it2, "it");
                                it2.b(qVar.f(), rVar);
                                break;
                        }
                    }
                });
                break;
            default:
                Intrinsics.checkNotNullParameter(it, "it");
                final q qVar2 = this.b;
                qVar2.j.set(true);
                final r rVar2 = this.d;
                final int i2 = 1;
                this.c.c(new Consumer() { // from class: com.oplus.systemui.plugins.seedling.engine.statemachineengine.k
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj2) {
                        f it2 = (f) obj2;
                        switch (i2) {
                            case 0:
                                Intrinsics.checkNotNullParameter(it2, "it");
                                it2.a(qVar2.f(), rVar2);
                                break;
                            default:
                                Intrinsics.checkNotNullParameter(it2, "it");
                                it2.b(qVar2.f(), rVar2);
                                break;
                        }
                    }
                });
                break;
        }
    }

    public /* synthetic */ j(com.oplus.systemui.plugins.seedling.engine.utils.d dVar, q qVar, r rVar) {
        this.c = dVar;
        this.b = qVar;
        this.d = rVar;
    }
}
