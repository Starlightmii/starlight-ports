package com.oplus.systemui.plugins.shared.template.page.entity;

import android.view.ViewGroup;
import com.oplus.systemui.plugins.r8.Ra;
import com.oplus.systemui.plugins.shared.template.component.model.C0846b;
import com.oplus.systemui.plugins.shared.template.component.model.C0853i;
import com.oplus.systemui.plugins.shared.template.component.model.C0854j;
import com.oplus.systemui.plugins.shared.template.component.model.C0855k;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0852h;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0856l;
import com.oplus.systemui.plugins.shared.template.section.entity.w;
import java.util.Collection;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Ra {
    public final /* synthetic */ int b;
    public final /* synthetic */ k c;

    public /* synthetic */ j(k kVar, int i) {
        this.b = i;
        this.c = kVar;
    }

    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        Map mapG;
        Collection<Object> collectionValues;
        switch (this.b) {
            case 0:
                com.oplus.systemui.plugins.shared.data.model.h hVar = (com.oplus.systemui.plugins.shared.data.model.h) obj;
                for (w wVar : this.c.n.values()) {
                    if (wVar != null && (mapG = wVar.g()) != null && (collectionValues = mapG.values()) != null) {
                        for (Object obj2 : collectionValues) {
                            if (obj2 instanceof com.oplus.systemui.plugins.shared.template.action.b) {
                                ((com.oplus.systemui.plugins.shared.template.action.b) obj2).a(hVar.p, hVar.q);
                            }
                        }
                    }
                }
                return Unit.a;
            default:
                InterfaceC0856l interfaceC0856l = (InterfaceC0856l) obj;
                k kVar = this.c;
                kVar.k.setBackground(null);
                boolean z = interfaceC0856l instanceof C0854j;
                ViewGroup viewGroup = kVar.k;
                if (z) {
                    viewGroup.setBackgroundColor(((C0854j) interfaceC0856l).a);
                } else if (interfaceC0856l instanceof C0855k) {
                    viewGroup.setBackground(((C0855k) interfaceC0856l).a);
                } else {
                    if (!(interfaceC0856l instanceof C0853i)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    InterfaceC0852h interfaceC0852h = ((C0853i) interfaceC0856l).a;
                    if (interfaceC0852h instanceof C0846b) {
                        viewGroup.setBackground(((C0846b) interfaceC0852h).a);
                    }
                }
                return Unit.a;
        }
    }
}
