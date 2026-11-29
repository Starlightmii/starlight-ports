package com.oplus.systemui.plugins.r8;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class E0 extends Q2 {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ E0(List list, int i) {
        super(list);
        this.c = i;
    }

    @Override // com.oplus.systemui.plugins.r8.M0
    public final V2 a() {
        switch (this.c) {
            case 0:
                return new O6((List) this.b, 0);
            case 1:
                return new Fb((List) this.b, 0);
            case 2:
                return new O6((List) this.b, 1);
            case 3:
                return new Fb((List) this.b, 1);
            case 4:
                return new Fb((List) this.b, 2);
            case 5:
                return new Jl((List) this.b);
            default:
                return new O6((List) this.b, 2);
        }
    }
}
