package com.oplus.systemui.plugins.seedling.engine.taskengine;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Function0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ k c;

    public /* synthetic */ j(k kVar, int i) {
        this.b = i;
        this.c = kVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return com.heytap.log.a.C("action '", this.c.i, "' interrupted before run");
            case 1:
                k kVar = this.c;
                return "try interrupt '" + kVar.i + "', status=" + kVar.k();
            case 2:
                return com.heytap.log.a.C("action '", this.c.i, "' interrupted before start");
            default:
                k kVar2 = this.c;
                return "action " + kVar2.i + ".status changed to " + kVar2.k() + " before start";
        }
    }
}
