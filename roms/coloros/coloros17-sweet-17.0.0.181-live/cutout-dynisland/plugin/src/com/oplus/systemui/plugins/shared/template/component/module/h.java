package com.oplus.systemui.plugins.shared.template.component.module;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.plugins.shared.template.component.model.L;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements com.oplus.systemui.plugins.shared.template.action.c, com.oplus.systemui.plugins.common.util.d {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ com.oplus.systemui.plugins.shared.template.component.model.v c;

    public /* synthetic */ h(Object obj, com.oplus.systemui.plugins.shared.template.component.model.v vVar, int i) {
        this.a = i;
        this.b = obj;
        this.c = vVar;
    }

    @Override // com.oplus.systemui.plugins.common.util.d
    public String b() {
        return "section-bind, " + ((com.oplus.systemui.plugins.shared.template.section.entity.d) this.b) + ", " + this.c;
    }

    @Override // com.oplus.systemui.plugins.shared.template.action.c
    public void onClick(View it) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(it, "it");
                i iVar = (i) this.b;
                Context context = iVar.c;
                com.oplus.systemui.plugins.shared.template.component.model.r rVar = (com.oplus.systemui.plugins.shared.template.component.model.r) this.c;
                com.heytap.log.core.bean.b.u(context, rVar.c(), rVar.d(), iVar.e, "ContentModule");
                break;
            case 1:
                Intrinsics.checkNotNullParameter(it, "it");
                n nVar = (n) this.b;
                Context context2 = nVar.c;
                com.oplus.systemui.plugins.shared.template.component.model.w wVar = (com.oplus.systemui.plugins.shared.template.component.model.w) this.c;
                com.heytap.log.core.bean.b.u(context2, wVar.m, wVar.n, nVar.e, "IconLabelModule");
                break;
            default:
                Intrinsics.checkNotNullParameter(it, "it");
                p pVar = (p) this.b;
                Context context3 = pVar.c;
                L l = (L) this.c;
                com.heytap.log.core.bean.b.u(context3, l.c(), l.d(), pVar.e, "PictureModule");
                break;
        }
    }
}
