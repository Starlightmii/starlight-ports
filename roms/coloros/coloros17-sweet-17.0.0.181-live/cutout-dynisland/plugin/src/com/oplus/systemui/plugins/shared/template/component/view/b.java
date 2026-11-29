package com.oplus.systemui.plugins.shared.template.component.view;

import android.os.Bundle;
import android.view.View;
import com.oplus.systemui.plugins.shared.template.section.entity.s;
import com.oplus.systemui.plugins.shared.template.section.media.c1;
import com.oplus.systemui.plugins.shared.template.section.media.s1;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements View.OnClickListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.b) {
            case 0:
                CustomLottieView customLottieView = (CustomLottieView) this.c;
                com.oplus.systemui.plugins.shared.template.action.c cVar = customLottieView.D;
                if (cVar != null) {
                    cVar.onClick(customLottieView);
                }
                break;
            case 1:
                IconLabelView iconLabelView = (IconLabelView) this.c;
                if (iconLabelView.m != IconLabelView.State.d) {
                    com.oplus.systemui.plugins.shared.template.action.c cVar2 = iconLabelView.r;
                    if (cVar2 != null) {
                        cVar2.onClick(iconLabelView);
                    }
                    int iOrdinal = iconLabelView.m.ordinal();
                    if (iOrdinal == 0) {
                        iconLabelView.setState(IconLabelView.State.c);
                        break;
                    } else if (iOrdinal == 1) {
                        iconLabelView.setState(IconLabelView.State.b);
                        break;
                    }
                }
                break;
            case 2:
                r rVar = (r) this.c;
                com.oplus.systemui.plugins.shared.template.action.c cVar3 = rVar.r;
                if (cVar3 != null) {
                    cVar3.onClick(rVar);
                }
                break;
            case 3:
                com.oplus.systemui.plugins.common.util.o.d("Template", "CardNormalSection", "onClick primary pic", null, 8);
                com.oplus.systemui.plugins.shared.template.animator.page.d dVarH = ((s) this.c).l.h();
                if (dVarH == null) {
                    com.oplus.systemui.plugins.common.util.o.d("Template", "IViewStatusListener", "requestImmersiveState FAIL, IViewStatusListener is null", null, 8);
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putInt("from", 201);
                    dVarH.onStatusChanged("onExtensionClick", bundle);
                }
                break;
            default:
                s1 s1Var = ((c1) this.c).b;
                if (s1Var != null) {
                    s1Var.k.q();
                }
                break;
        }
    }
}
