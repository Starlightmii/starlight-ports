package com.oplus.systemui.plugins.shared.template.section.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class R0 implements Function0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ S0 c;

    public /* synthetic */ R0(S0 s0, int i) {
        this.b = i;
        this.c = s0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                this.c.a.invoke(Boolean.TRUE);
                break;
            case 1:
                this.c.a.invoke(Boolean.FALSE);
                break;
            case 2:
                this.c.a.invoke(Boolean.TRUE);
                break;
            case 3:
                this.c.a.invoke(Boolean.FALSE);
                break;
            case 4:
                this.c.a.invoke(Boolean.TRUE);
                break;
            default:
                this.c.a.invoke(Boolean.FALSE);
                break;
        }
        return Unit.a;
    }
}
