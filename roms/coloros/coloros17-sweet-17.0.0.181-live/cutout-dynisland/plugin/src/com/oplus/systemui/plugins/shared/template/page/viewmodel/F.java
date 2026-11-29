package com.oplus.systemui.plugins.shared.template.page.viewmodel;

import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.r8.Ra;
import com.oplus.systemui.plugins.shared.template.section.media.A0;
import com.oplus.systemui.plugins.shared.template.section.media.C0918s0;
import com.oplus.systemui.plugins.shared.template.section.media.C0920t0;
import com.oplus.systemui.plugins.shared.template.section.media.C0922u0;
import com.oplus.systemui.plugins.shared.template.section.media.C0924v0;
import com.oplus.systemui.plugins.shared.template.section.media.C0926w0;
import com.oplus.systemui.plugins.shared.template.section.media.C0930y0;
import com.oplus.systemui.plugins.shared.template.section.media.C0932z0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes.dex */
public final class F implements Qa {
    public final /* synthetic */ int b;
    public final /* synthetic */ Qa c;

    public /* synthetic */ F(Qa qa, int i) {
        this.b = i;
        this.c = qa;
    }

    @Override // com.oplus.systemui.plugins.r8.Qa
    public final Object l(Ra ra, Continuation continuation) {
        switch (this.b) {
            case 0:
                Object objL = this.c.l(new E(ra), continuation);
                return objL == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL : Unit.a;
            case 1:
                Object objL2 = this.c.l(new G(ra), continuation);
                return objL2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL2 : Unit.a;
            case 2:
                Object objL3 = this.c.l(new I(ra), continuation);
                return objL3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL3 : Unit.a;
            case 3:
                Object objL4 = this.c.l(new K(ra), continuation);
                return objL4 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL4 : Unit.a;
            case 4:
                Object objL5 = this.c.l(new N(ra), continuation);
                return objL5 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL5 : Unit.a;
            case 5:
                Object objL6 = this.c.l(new P(ra), continuation);
                return objL6 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL6 : Unit.a;
            case 6:
                Object objL7 = this.c.l(new C0918s0(ra), continuation);
                return objL7 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL7 : Unit.a;
            case 7:
                Object objL8 = this.c.l(new C0920t0(ra), continuation);
                return objL8 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL8 : Unit.a;
            case 8:
                Object objL9 = this.c.l(new C0922u0(ra), continuation);
                return objL9 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL9 : Unit.a;
            case 9:
                Object objL10 = this.c.l(new C0924v0(ra), continuation);
                return objL10 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL10 : Unit.a;
            case 10:
                Object objL11 = this.c.l(new C0926w0(ra), continuation);
                return objL11 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL11 : Unit.a;
            case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                Object objL12 = this.c.l(new C0930y0(ra), continuation);
                return objL12 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL12 : Unit.a;
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                Object objL13 = this.c.l(new C0932z0(ra), continuation);
                return objL13 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL13 : Unit.a;
            default:
                Object objL14 = this.c.l(new A0(ra), continuation);
                return objL14 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL14 : Unit.a;
        }
    }
}
