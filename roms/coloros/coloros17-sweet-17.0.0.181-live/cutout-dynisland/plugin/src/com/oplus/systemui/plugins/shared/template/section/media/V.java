package com.oplus.systemui.plugins.shared.template.section.media;

import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.systemui.plugins.r8.C0294jj;
import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.r8.Ra;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import pantanal.annotaions.EntranceTypeKt;

/* JADX INFO: loaded from: classes2.dex */
public final class V implements Qa {
    public final /* synthetic */ int b;
    public final /* synthetic */ C0294jj c;

    public /* synthetic */ V(C0294jj c0294jj, int i) {
        this.b = i;
        this.c = c0294jj;
    }

    @Override // com.oplus.systemui.plugins.r8.Qa
    public final Object l(Ra ra, Continuation continuation) {
        switch (this.b) {
            case 0:
                Object objL = this.c.l(new U(ra), continuation);
                return objL == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL : Unit.a;
            case 1:
                Object objL2 = this.c.l(new W(ra), continuation);
                return objL2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL2 : Unit.a;
            case 2:
                Object objL3 = this.c.l(new X(ra), continuation);
                return objL3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL3 : Unit.a;
            case 3:
                Object objL4 = this.c.l(new Y(ra), continuation);
                return objL4 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL4 : Unit.a;
            case 4:
                Object objL5 = this.c.l(new Z(ra), continuation);
                return objL5 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL5 : Unit.a;
            case 5:
                Object objL6 = this.c.l(new C0883a0(ra), continuation);
                return objL6 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL6 : Unit.a;
            case 6:
                Object objL7 = this.c.l(new O(ra), continuation);
                return objL7 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL7 : Unit.a;
            case 7:
                Object objL8 = this.c.l(new C0887c0(ra), continuation);
                return objL8 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL8 : Unit.a;
            case 8:
                Object objL9 = this.c.l(new C0889d0(ra), continuation);
                return objL9 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL9 : Unit.a;
            case 9:
                Object objL10 = this.c.l(new C0891e0(ra), continuation);
                return objL10 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL10 : Unit.a;
            case 10:
                Object objL11 = this.c.l(new C0893f0(ra), continuation);
                return objL11 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL11 : Unit.a;
            case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                Object objL12 = this.c.l(new C0895g0(ra), continuation);
                return objL12 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL12 : Unit.a;
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                Object objL13 = this.c.l(new C0897h0(ra), continuation);
                return objL13 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL13 : Unit.a;
            case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                Object objL14 = this.c.l(new C0899i0(ra), continuation);
                return objL14 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL14 : Unit.a;
            case 14:
                Object objL15 = this.c.l(new C0901j0(ra), continuation);
                return objL15 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL15 : Unit.a;
            case 15:
                Object objL16 = this.c.l(new C0903k0(ra), continuation);
                return objL16 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL16 : Unit.a;
            case 16:
                Object objL17 = this.c.l(new C0905l0(ra), continuation);
                return objL17 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL17 : Unit.a;
            case 17:
                Object objL18 = this.c.l(new C0885b0(ra), continuation);
                return objL18 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL18 : Unit.a;
            case 18:
                Object objL19 = this.c.l(new C0909n0(ra), continuation);
                return objL19 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL19 : Unit.a;
            case 19:
                Object objL20 = this.c.l(new C0911o0(ra), continuation);
                return objL20 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL20 : Unit.a;
            case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                Object objL21 = this.c.l(new C0913p0(ra), continuation);
                return objL21 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL21 : Unit.a;
            case 21:
                Object objL22 = this.c.l(new C0915q0(ra), continuation);
                return objL22 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL22 : Unit.a;
            case 22:
                Object objL23 = this.c.l(new C0916r0(ra), continuation);
                return objL23 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL23 : Unit.a;
            case 23:
                Object objL24 = this.c.l(new C0907m0(ra), continuation);
                return objL24 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL24 : Unit.a;
            case 24:
                Object objL25 = this.c.l(new B0(ra), continuation);
                return objL25 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL25 : Unit.a;
            case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                Object objL26 = this.c.l(new C0(ra), continuation);
                return objL26 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL26 : Unit.a;
            case 26:
                Object objL27 = this.c.l(new C0928x0(ra), continuation);
                return objL27 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL27 : Unit.a;
            case 27:
                Object objL28 = this.c.l(new E0(ra), continuation);
                return objL28 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL28 : Unit.a;
            case 28:
                Object objL29 = this.c.l(new F0(ra), continuation);
                return objL29 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL29 : Unit.a;
            default:
                Object objL30 = this.c.l(new G0(ra), continuation);
                return objL30 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL30 : Unit.a;
        }
    }
}
