package com.oplus.systemui.plugins.shared.template.component.module;

import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.shared.template.component.view.ContentSwitchView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class ContentModule$contentSwitchAnimator$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        i iVar = (i) this.receiver;
        com.oplus.systemui.plugins.shared.template.component.view.r rVar = iVar.h;
        Object tag = rVar != null ? rVar.getTag(R.id.tag_content_switch_data) : null;
        com.oplus.systemui.plugins.shared.template.component.model.r rVar2 = tag instanceof com.oplus.systemui.plugins.shared.template.component.model.r ? (com.oplus.systemui.plugins.shared.template.component.model.r) tag : null;
        ContentSwitchView contentSwitchView = iVar.d;
        if (rVar2 != null) {
            iVar.t(rVar2, contentSwitchView.getCurrentView());
        }
        contentSwitchView.getCurrentView().setVisibility(0);
        contentSwitchView.setVisibility(0);
        i.o(contentSwitchView);
        iVar.g = contentSwitchView.getCurrentView();
        contentSwitchView.b();
        contentSwitchView.a();
        com.oplus.systemui.plugins.shared.template.component.model.r rVar3 = iVar.m;
        if (rVar3 != null) {
            iVar.m = null;
            iVar.b(rVar3);
        }
        return Unit.a;
    }
}
