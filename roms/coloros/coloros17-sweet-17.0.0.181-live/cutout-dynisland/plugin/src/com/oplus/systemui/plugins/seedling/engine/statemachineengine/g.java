package com.oplus.systemui.plugins.seedling.engine.statemachineengine;

import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Consumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ q b;
    public final /* synthetic */ AbstractC0825d c;
    public final /* synthetic */ AbstractC0825d d;

    public /* synthetic */ g(q qVar, AbstractC0825d abstractC0825d, AbstractC0825d abstractC0825d2, int i) {
        this.a = i;
        this.b = qVar;
        this.c = abstractC0825d;
        this.d = abstractC0825d2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        AbstractC0825d abstractC0825dH;
        r arg = (r) obj;
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(arg, "arg");
                AbstractC0825d abstractC0825d = this.c;
                q qVar = this.b;
                qVar.k(abstractC0825d);
                qVar.i.set(true);
                String str = abstractC0825d.g;
                if (str != null && str.length() != 0 && (abstractC0825dH = qVar.h(abstractC0825d.g)) != null) {
                    abstractC0825dH.d = abstractC0825d.i;
                }
                com.oplus.systemui.plugins.seedling.engine.utils.d dVar = qVar.m;
                if (dVar != null) {
                    dVar.c(new i(this.d, abstractC0825d, arg, 1));
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(arg, "arg");
                AbstractC0825d abstractC0825d2 = this.c;
                q qVar2 = this.b;
                qVar2.k(abstractC0825d2);
                qVar2.i.set(true);
                com.oplus.systemui.plugins.seedling.engine.utils.d dVar2 = qVar2.m;
                if (dVar2 != null) {
                    dVar2.c(new i(this.d, abstractC0825d2, arg, 2));
                }
                break;
        }
    }
}
