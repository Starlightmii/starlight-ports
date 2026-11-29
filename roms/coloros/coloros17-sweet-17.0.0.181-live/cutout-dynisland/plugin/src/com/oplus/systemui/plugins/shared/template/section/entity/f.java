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
public final class f implements Ra {
    public final /* synthetic */ int b;
    public final /* synthetic */ g c;

    public /* synthetic */ f(g gVar, int i) {
        this.b = i;
        this.c = gVar;
    }

    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        switch (this.b) {
            case 0:
                g gVar = this.c;
                if (((List) obj).contains(gVar.h.f)) {
                    com.oplus.systemui.plugins.shared.template.component.module.p pVar = gVar.h;
                    L l = (L) gVar.d.n(pVar.j, pVar.f);
                    if (l != null) {
                        CustomLottieView customLottieView = gVar.g;
                        ViewGroup.LayoutParams layoutParams = customLottieView.getLayoutParams();
                        C0589u7 c0589u7 = layoutParams instanceof C0589u7 ? (C0589u7) layoutParams : null;
                        if (c0589u7 != null) {
                            c0589u7.setMarginStart(l.n() == 1 ? 0 : customLottieView.getContext().getResources().getDimensionPixelSize(R.dimen.capsule_sym_normal_pic_margin));
                        }
                    }
                }
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                g gVar2 = this.c;
                gVar2.j.q(zBooleanValue);
                gVar2.k.q(zBooleanValue);
                break;
        }
        return Unit.a;
    }
}
