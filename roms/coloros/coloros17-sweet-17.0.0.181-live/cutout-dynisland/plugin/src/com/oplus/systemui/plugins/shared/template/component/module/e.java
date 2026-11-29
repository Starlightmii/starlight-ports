package com.oplus.systemui.plugins.shared.template.component.module;

import com.oplus.systemui.plugins.shared.template.component.view.IconLabelView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Function0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ g c;

    public /* synthetic */ e(g gVar, int i) {
        this.b = i;
        this.c = gVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                com.oplus.systemui.plugins.shared.template.animator.transition.c cVar = new com.oplus.systemui.plugins.shared.template.animator.transition.c(this.c.e);
                cVar.b();
                cVar.c(g.o);
                return cVar;
            default:
                return Boolean.valueOf(this.c.e.getCurrentState() == IconLabelView.State.b);
        }
    }
}
