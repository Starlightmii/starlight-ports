package com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v implements Function1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ z c;

    public /* synthetic */ v(z zVar, int i) {
        this.b = i;
        this.c = zVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String it = (String) obj;
        switch (this.b) {
            case 0:
                Intrinsics.checkNotNullParameter(it, "it");
                z zVar = this.c;
                zVar.getClass();
                z.M(true);
                zVar.s.i("SHOW_STATUS_BAR");
                zVar.s.L("CANCEL_STATUS_BAR", 5000L, 3, new v(zVar, 1));
                zVar.s.s(-1L, "CANCEL_STATUS_BAR");
                break;
            default:
                Intrinsics.checkNotNullParameter(it, "it");
                z zVar2 = this.c;
                zVar2.getClass();
                z.M(false);
                zVar2.s.i("CANCEL_STATUS_BAR");
                break;
        }
        return Unit.a;
    }
}
