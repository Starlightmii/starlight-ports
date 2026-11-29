package com.oplus.systemui.plugins.shared.template.section.entity;

import com.oplus.systemui.plugins.r8.Ra;
import com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Ra {
    public final /* synthetic */ int b;
    public final /* synthetic */ Map.Entry c;

    public /* synthetic */ b(Map.Entry entry, int i) {
        this.b = i;
        this.c = entry;
    }

    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        switch (this.b) {
            case 0:
                ((AbstractC0863a) this.c.getValue()).f(((Boolean) obj).booleanValue());
                break;
            case 1:
                ((AbstractC0863a) this.c.getValue()).h(((Boolean) obj).booleanValue());
                break;
            case 2:
                ((AbstractC0863a) this.c.getValue()).g(((Boolean) obj).booleanValue());
                break;
            default:
                ((AbstractC0863a) this.c.getValue()).m(((Boolean) obj).booleanValue());
                break;
        }
        return Unit.a;
    }
}
