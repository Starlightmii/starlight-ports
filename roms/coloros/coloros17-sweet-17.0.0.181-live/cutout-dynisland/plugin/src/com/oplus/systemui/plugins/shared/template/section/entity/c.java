package com.oplus.systemui.plugins.shared.template.section.entity;

import com.oplus.systemui.plugins.r8.Ra;
import com.oplus.systemui.plugins.shared.data.model.LayoutAlign;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0856l;
import com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Ra {
    public final /* synthetic */ int b;
    public final /* synthetic */ d c;

    public /* synthetic */ c(d dVar, int i) {
        this.b = i;
        this.c = dVar;
    }

    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        switch (this.b) {
            case 0:
                this.c.j((InterfaceC0856l) obj);
                break;
            case 1:
                this.c.k((LayoutAlign) obj);
                break;
            case 2:
                d dVar = this.c;
                dVar.l((Map) dVar.c().d().getValue());
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                d dVar2 = this.c;
                com.oplus.systemui.plugins.common.util.o.d("Template", "AbstractSection", dVar2.a() + " fullScreenStateChanged: " + zBooleanValue, null, 8);
                Iterator it = dVar2.g().entrySet().iterator();
                while (it.hasNext()) {
                    ((AbstractC0863a) ((Map.Entry) it.next()).getValue()).c(zBooleanValue);
                }
                break;
        }
        return Unit.a;
    }
}
