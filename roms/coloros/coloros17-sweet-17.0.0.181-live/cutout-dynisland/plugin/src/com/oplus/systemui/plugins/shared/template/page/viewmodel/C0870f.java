package com.oplus.systemui.plugins.shared.template.page.viewmodel;

import com.oplus.systemui.plugins.r8.C0294jj;
import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.r8.Ra;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.page.viewmodel.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0870f implements Qa {
    public final /* synthetic */ int b;
    public final /* synthetic */ C0294jj c;
    public final /* synthetic */ String d;

    public /* synthetic */ C0870f(C0294jj c0294jj, String str, int i) {
        this.b = i;
        this.c = c0294jj;
        this.d = str;
    }

    @Override // com.oplus.systemui.plugins.r8.Qa
    public final Object l(Ra ra, Continuation continuation) {
        switch (this.b) {
            case 0:
                Object objL = this.c.l(new C0869e(ra, this.d), continuation);
                return objL == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL : Unit.a;
            default:
                Object objL2 = this.c.l(new C(ra, this.d), continuation);
                return objL2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL2 : Unit.a;
        }
    }
}
