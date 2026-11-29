package com.oplus.systemui.plugins.shared.template.component.module.animator;

import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.C0346lf;
import com.oplus.systemui.plugins.r8.Cf;
import com.oplus.systemui.plugins.r8.Df;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Df, Cf {
    public final /* synthetic */ c b;

    public b(c cVar) {
        this.b = cVar;
    }

    @Override // com.oplus.systemui.plugins.r8.Df
    public final void onCompositionLoaded(C0346lf composition) {
        Intrinsics.checkNotNullParameter(composition, "composition");
        c cVar = this.b;
        cVar.getClass();
        o.t("Template", "PictureModule", "load lottie from json successfully");
        cVar.a.setUseCompositionFrameRate(true);
        cVar.c.d = true;
        cVar.d();
    }

    @Override // com.oplus.systemui.plugins.r8.Cf
    public final void onResult(Object obj) {
        Throwable result = (Throwable) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        c cVar = this.b;
        cVar.getClass();
        o.j("Template", "PictureModule", "failed to load lottie from json", 8);
        cVar.c.d = false;
        cVar.d();
    }
}
