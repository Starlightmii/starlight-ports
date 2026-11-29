package com.oplus.systemui.plugins.shared.template.section.media;

import com.oplus.systemui.plugins.r8.C0294jj;
import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.r8.Ra;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes2.dex */
public final class I0 implements Qa {
    public final /* synthetic */ int b;
    public final /* synthetic */ C0294jj c;

    public /* synthetic */ I0(C0294jj c0294jj, int i) {
        this.b = i;
        this.c = c0294jj;
    }

    @Override // com.oplus.systemui.plugins.r8.Qa
    public final Object l(Ra ra, Continuation continuation) {
        switch (this.b) {
            case 0:
                Object objL = this.c.l(new H0(ra), continuation);
                return objL == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL : Unit.a;
            default:
                Object objL2 = this.c.l(new T(ra), continuation);
                return objL2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL2 : Unit.a;
        }
    }
}
