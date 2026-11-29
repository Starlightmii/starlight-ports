package com.oplus.systemui.plugins.shared.template.wrapper.impl;

import com.oplus.systemui.plugins.r8.AbstractC0200g8;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ u c;

    public /* synthetic */ r(u uVar, int i) {
        this.b = i;
        this.c = uVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                this.c.j.setTag("");
                break;
            case 1:
                u uVar = this.c;
                AbstractC0200g8.c(uVar.o);
                AbstractC0200g8.c(uVar.p);
                break;
            case 2:
                u uVar2 = this.c;
                uVar2.j.removeAllViews();
                com.oplus.systemui.plugins.shared.template.page.entity.g gVar = uVar2.g;
                if (gVar != null) {
                    gVar.dispose();
                }
                uVar2.g = null;
                uVar2.i = null;
                uVar2.h = null;
                uVar2.r = null;
                break;
            default:
                kotlinx.coroutines.flow.p pVar = this.c.e;
                pVar.g(com.oplus.systemui.plugins.shared.data.model.h.a((com.oplus.systemui.plugins.shared.data.model.h) pVar.getValue(), false, false, false, null, 0.0f, false, false, false, false, false, false, 0, false, false, 0, 0, false, false, false, false, 0, false, 0, false, true, null, 0, false, 0, 0, false, -16777217));
                break;
        }
    }
}
