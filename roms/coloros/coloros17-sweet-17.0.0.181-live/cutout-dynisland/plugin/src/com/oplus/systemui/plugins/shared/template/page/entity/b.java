package com.oplus.systemui.plugins.shared.template.page.entity;

import android.os.Bundle;
import com.oplus.systemui.plugins.r8.C0057b4;
import com.oplus.systemui.plugins.r8.Ra;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Ra {
    public final /* synthetic */ int b;
    public final /* synthetic */ c c;

    public /* synthetic */ b(c cVar, int i) {
        this.b = i;
        this.c = cVar;
    }

    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        c cVar = this.c;
        switch (this.b) {
            case 0:
                if (!((Boolean) obj).booleanValue() || cVar.i()) {
                    cVar.d().setLayoutTransition(null);
                    C0057b4 c0057b4 = c.f;
                    ((com.oplus.systemui.plugins.shared.template.animator.transition.c) cVar.c.getValue()).d();
                } else {
                    cVar.d().setLayoutTransition(cVar.b);
                    ((com.oplus.systemui.plugins.shared.template.animator.transition.c) cVar.c.getValue()).a();
                }
                break;
            default:
                int iIntValue = ((Number) obj).intValue();
                com.oplus.systemui.plugins.shared.template.animator.page.d dVar = cVar.d;
                if (dVar != null) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("color", iIntValue);
                    Unit unit = Unit.a;
                    dVar.onStatusChanged("StrokeColorChange", bundle);
                }
                break;
        }
        return Unit.a;
    }
}
