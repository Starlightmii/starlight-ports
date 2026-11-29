package com.oplus.systemui.plugins.shared.template.page.viewmodel;

import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.systemui.plugins.r8.Lm;
import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.r8.Ra;
import com.oplus.systemui.plugins.shared.template.section.media.C0902k;
import com.oplus.systemui.plugins.shared.template.section.media.C0904l;
import com.oplus.systemui.plugins.shared.template.section.media.C0906m;
import com.oplus.systemui.plugins.shared.template.section.media.C0921u;
import com.oplus.systemui.plugins.shared.template.section.media.C0923v;
import com.oplus.systemui.plugins.shared.template.section.media.C0929y;
import com.oplus.systemui.plugins.shared.template.section.media.C0931z;
import com.oplus.systemui.plugins.shared.template.section.media.D0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import pantanal.annotaions.EntranceTypeKt;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.page.viewmodel.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0866b implements Qa {
    public final /* synthetic */ int b;
    public final /* synthetic */ Lm c;

    public /* synthetic */ C0866b(Lm lm, int i) {
        this.b = i;
        this.c = lm;
    }

    @Override // com.oplus.systemui.plugins.r8.Qa
    public final Object l(Ra ra, Continuation continuation) {
        switch (this.b) {
            case 0:
                Object objL = this.c.l(new C0865a(ra), continuation);
                return objL == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL : Unit.a;
            case 1:
                Object objL2 = this.c.l(new C0867c(ra), continuation);
                return objL2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL2 : Unit.a;
            case 2:
                Object objL3 = this.c.l(new C0868d(ra), continuation);
                return objL3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL3 : Unit.a;
            case 3:
                Object objL4 = this.c.l(new x(ra), continuation);
                return objL4 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL4 : Unit.a;
            case 4:
                Object objL5 = this.c.l(new y(ra), continuation);
                return objL5 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL5 : Unit.a;
            case 5:
                Object objL6 = this.c.l(new z(ra), continuation);
                return objL6 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL6 : Unit.a;
            case 6:
                Object objL7 = this.c.l(new D(ra), continuation);
                return objL7 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL7 : Unit.a;
            case 7:
                Object objL8 = this.c.l(new C0902k(ra), continuation);
                return objL8 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL8 : Unit.a;
            case 8:
                Object objL9 = this.c.l(new C0904l(ra), continuation);
                return objL9 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL9 : Unit.a;
            case 9:
                Object objL10 = this.c.l(new C0906m(ra), continuation);
                return objL10 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL10 : Unit.a;
            case 10:
                Object objL11 = this.c.l(new C0921u(ra), continuation);
                return objL11 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL11 : Unit.a;
            case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                Object objL12 = this.c.l(new C0923v(ra), continuation);
                return objL12 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL12 : Unit.a;
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                Object objL13 = this.c.l(new C0929y(ra), continuation);
                return objL13 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL13 : Unit.a;
            case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                Object objL14 = this.c.l(new C0931z(ra), continuation);
                return objL14 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL14 : Unit.a;
            case 14:
                Object objL15 = this.c.l(new com.oplus.systemui.plugins.shared.template.section.media.A(ra), continuation);
                return objL15 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL15 : Unit.a;
            case 15:
                Object objL16 = this.c.l(new com.oplus.systemui.plugins.shared.template.section.media.G(ra), continuation);
                return objL16 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL16 : Unit.a;
            case 16:
                Object objL17 = this.c.l(new com.oplus.systemui.plugins.shared.template.section.media.I(ra), continuation);
                return objL17 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL17 : Unit.a;
            case 17:
                Object objL18 = this.c.l(new com.oplus.systemui.plugins.shared.template.section.media.J(ra), continuation);
                return objL18 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL18 : Unit.a;
            case 18:
                Object objL19 = this.c.l(new com.oplus.systemui.plugins.shared.template.section.media.L(ra), continuation);
                return objL19 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL19 : Unit.a;
            case 19:
                Object objL20 = this.c.l(new D0(ra), continuation);
                return objL20 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL20 : Unit.a;
            case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                Object objL21 = this.c.l(new com.oplus.systemui.plugins.shared.template.section.viewmodel.c(ra), continuation);
                return objL21 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL21 : Unit.a;
            case 21:
                Object objL22 = this.c.l(new com.oplus.systemui.plugins.shared.template.section.viewmodel.d(ra), continuation);
                return objL22 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL22 : Unit.a;
            case 22:
                Object objL23 = this.c.l(new com.oplus.systemui.plugins.shared.template.section.viewmodel.e(ra), continuation);
                return objL23 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL23 : Unit.a;
            case 23:
                Object objL24 = this.c.l(new com.oplus.systemui.plugins.shared.template.section.viewmodel.f(ra), continuation);
                return objL24 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL24 : Unit.a;
            case 24:
                Object objL25 = this.c.l(new com.oplus.systemui.plugins.shared.template.section.viewmodel.b(ra), continuation);
                return objL25 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL25 : Unit.a;
            case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                Object objL26 = this.c.l(new com.oplus.systemui.plugins.shared.template.section.viewmodel.g(ra), continuation);
                return objL26 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL26 : Unit.a;
            case 26:
                Object objL27 = this.c.l(new com.oplus.systemui.plugins.shared.template.section.viewmodel.h(ra), continuation);
                return objL27 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL27 : Unit.a;
            case 27:
                Object objL28 = this.c.l(new com.oplus.systemui.plugins.shared.template.section.viewmodel.i(ra), continuation);
                return objL28 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL28 : Unit.a;
            case 28:
                Object objL29 = this.c.l(new com.oplus.systemui.plugins.shared.template.section.viewmodel.j(ra), continuation);
                return objL29 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL29 : Unit.a;
            default:
                Object objL30 = this.c.l(new com.oplus.systemui.plugins.shared.template.section.viewmodel.k(ra), continuation);
                return objL30 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL30 : Unit.a;
        }
    }
}
