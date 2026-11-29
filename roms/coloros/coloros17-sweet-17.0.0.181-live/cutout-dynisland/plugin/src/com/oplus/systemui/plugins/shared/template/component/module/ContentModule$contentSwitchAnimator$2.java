package com.oplus.systemui.plugins.shared.template.component.module;

import com.oplus.systemui.plugins.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class ContentModule$contentSwitchAnimator$2 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        i iVar = (i) this.receiver;
        com.oplus.systemui.plugins.shared.template.component.model.r rVar = iVar.m;
        if (rVar != null) {
            iVar.d.getTargetView().setTag(R.id.tag_content_switch_data, rVar);
            iVar.m = null;
        }
        return Unit.a;
    }
}
