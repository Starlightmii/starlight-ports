package com.oplus.systemui.plugins.shared.template.section.entity;

import android.view.ViewGroup;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.C0589u7;
import com.oplus.systemui.plugins.r8.Ra;
import com.oplus.systemui.plugins.shared.template.component.model.L;
import com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Ra {
    public final /* synthetic */ int b;
    public final /* synthetic */ i c;

    public /* synthetic */ h(i iVar, int i) {
        this.b = i;
        this.c = iVar;
    }

    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        switch (this.b) {
            case 0:
                i iVar = this.c;
                if (((List) obj).contains(iVar.h.f)) {
                    com.oplus.systemui.plugins.shared.template.component.module.p pVar = iVar.h;
                    L l = (L) iVar.d.n(pVar.j, pVar.f);
                    if (l != null) {
                        CustomLottieView customLottieView = iVar.g;
                        ViewGroup.LayoutParams layoutParams = customLottieView.getLayoutParams();
                        C0589u7 c0589u7 = layoutParams instanceof C0589u7 ? (C0589u7) layoutParams : null;
                        if (c0589u7 != null) {
                            c0589u7.setMarginEnd(l.n() == 1 ? 0 : customLottieView.getContext().getResources().getDimensionPixelSize(R.dimen.capsule_sym_normal_pic_margin));
                        }
                    }
                }
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                i iVar2 = this.c;
                iVar2.j.q(zBooleanValue);
                iVar2.k.q(zBooleanValue);
                break;
        }
        return Unit.a;
    }
}
