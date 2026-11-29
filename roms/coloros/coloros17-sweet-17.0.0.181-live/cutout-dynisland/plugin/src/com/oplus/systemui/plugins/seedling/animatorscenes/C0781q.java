package com.oplus.systemui.plugins.seedling.animatorscenes;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.engine.taskengine.ActionStatus;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0781q implements Function0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ C0781q(Object obj, Object obj2, Object obj3, int i) {
        this.b = i;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                if (!((C0785t) this.d).n) {
                    Iterator<T> it = ((com.oplus.systemui.plugins.seedling.card.window.d) this.e).s.getCardViews().iterator();
                    while (it.hasNext()) {
                        ((CardView) it.next()).f();
                    }
                }
                ((v0) this.c).invoke();
                return Unit.a;
            case 1:
                if (((Ref.BooleanRef) this.d).element && ((Ref.BooleanRef) this.e).element) {
                    ((v0) this.c).invoke();
                }
                return Unit.a;
            case 2:
                C0822a c0822a = ((com.oplus.systemui.plugins.seedling.statemachine.event.b) this.e).g;
                C0 c0 = (C0) this.d;
                if (!c0.r(c0822a)) {
                    c0.q(c0.i(), true);
                }
                ((v0) this.c).invoke();
                return Unit.a;
            default:
                com.oplus.systemui.plugins.seedling.engine.taskengine.c cVar = (com.oplus.systemui.plugins.seedling.engine.taskengine.c) this.d;
                String str = cVar.i;
                Intrinsics.checkNotNullParameter(",", "delimiter");
                List items = (List) this.e;
                Intrinsics.checkNotNullParameter(items, "items");
                StringBuilder sb = new StringBuilder();
                for (Object obj : items) {
                    if (sb.length() > 0) {
                        sb.append(",");
                    }
                    sb.append(obj.toString());
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Object obj2 = cVar.g.get();
                StringBuilder sbM = AbstractC0517rj.m("action '", str, "'.status can not change from ", string, " to ");
                sbM.append((ActionStatus) this.c);
                sbM.append(", current status=");
                sbM.append(obj2);
                return sbM.toString();
        }
    }
}
