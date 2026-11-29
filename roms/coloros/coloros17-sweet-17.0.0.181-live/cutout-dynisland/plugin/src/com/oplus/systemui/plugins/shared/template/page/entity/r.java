package com.oplus.systemui.plugins.shared.template.page.entity;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.shared.template.page.view.PageBackgroundView;
import com.oplus.wrapper.os.SystemProperties;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements Function0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ t c;

    public /* synthetic */ r(t tVar, int i) {
        this.b = i;
        this.c = tVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Throwable {
        PageBackgroundView targetView;
        switch (this.b) {
            case 0:
                t tVar = this.c;
                if (((com.oplus.systemui.plugins.shared.data.model.h) tVar.j.g.getValue()).x || (targetView = tVar.u) == null) {
                    return null;
                }
                Context context = tVar.h;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(targetView, "targetView");
                String str = (String) F2.R(com.oplus.systemui.plugins.shared.olivelink.a.a, SystemProperties.getInt("persist.oplus_effect.light_index", -1));
                if (str == null) {
                    return null;
                }
                com.heytap.log.a.s(com.oplus.systemui.plugins.common.util.o.y(str, new Class[]{Context.class, View.class}, context, targetView));
                return null;
            default:
                t tVar2 = this.c;
                tVar2.q(((Number) ((kotlinx.coroutines.flow.p) tVar2.j.n.b).getValue()).intValue());
                return Unit.a;
        }
    }
}
