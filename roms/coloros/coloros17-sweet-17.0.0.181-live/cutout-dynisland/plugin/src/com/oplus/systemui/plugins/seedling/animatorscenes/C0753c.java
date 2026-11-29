package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0753c implements Function0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ C0753c(int i, Object obj, Object obj2) {
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                ((com.oplus.systemui.plugins.seedling.statemachine.event.b) this.c).f(((C0757e) this.d).l);
                return Unit.a;
            case 1:
                ((com.oplus.systemui.plugins.seedling.statemachine.event.b) this.c).f(((C0759f) this.d).l);
                return Unit.a;
            case 2:
                ((com.oplus.systemui.plugins.seedling.statemachine.event.b) this.c).f(((C0773m) this.d).l);
                return Unit.a;
            case 3:
                N n = (N) this.d;
                n.o = true;
                com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = (com.oplus.systemui.plugins.seedling.statemachine.event.b) this.c;
                if (n.n) {
                    bVar.f(n.m);
                }
                return Unit.a;
            case 4:
                ((Ref.BooleanRef) this.c).element = true;
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardToAppWithCapsuleSceneBuilder", " isCondition1Met ");
                ((C0781q) this.d).invoke();
                return Unit.a;
            case 5:
                Q q = (Q) this.d;
                q.n = true;
                com.oplus.systemui.plugins.seedling.statemachine.event.b bVar2 = (com.oplus.systemui.plugins.seedling.statemachine.event.b) this.c;
                if (q.o) {
                    bVar2.f(q.m);
                }
                return Unit.a;
            case 6:
                C0768j0 c0768j0 = (C0768j0) this.d;
                c0768j0.l = true;
                com.oplus.systemui.plugins.seedling.statemachine.event.b bVar3 = (com.oplus.systemui.plugins.seedling.statemachine.event.b) this.c;
                if (c0768j0.m) {
                    bVar3.f(c0768j0.j);
                }
                return Unit.a;
            case 7:
                C0770k0 c0770k0 = (C0770k0) this.d;
                c0770k0.l = true;
                com.oplus.systemui.plugins.seedling.statemachine.event.b bVar4 = (com.oplus.systemui.plugins.seedling.statemachine.event.b) this.c;
                if (c0770k0.m) {
                    bVar4.f(c0770k0.j);
                }
                return Unit.a;
            case 8:
                ((com.oplus.systemui.plugins.seedling.statemachine.event.b) this.c).f(((t0) this.d).l);
                return Unit.a;
            case 9:
                C0 c0 = (C0) this.c;
                c0.q(c0.i(), true);
                ((v0) this.d).invoke();
                return Unit.a;
            case 10:
                H0 h0 = (H0) this.d;
                h0.l = true;
                com.oplus.systemui.plugins.seedling.statemachine.event.b bVar5 = (com.oplus.systemui.plugins.seedling.statemachine.event.b) this.c;
                if (h0.m) {
                    bVar5.f(h0.j);
                }
                return Unit.a;
            case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                I0 i0 = (I0) this.d;
                i0.l = true;
                com.oplus.systemui.plugins.seedling.statemachine.event.b bVar6 = (com.oplus.systemui.plugins.seedling.statemachine.event.b) this.c;
                if (i0.m) {
                    bVar6.f(i0.j);
                }
                return Unit.a;
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                return "tryInterrupt event:'" + ((C0822a) this.c).d + "',curTask:" + ((com.oplus.systemui.plugins.seedling.engine.statemachineengine.p) this.d).a.i;
            case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                return "tryTransferOrDoo " + ((C0822a) this.c).d + ", result=" + ((Ref.ObjectRef) this.d).element;
            case 14:
                return "interruptImpl action '" + ((com.oplus.systemui.plugins.seedling.engine.taskengine.o) this.c).i + "', runningSize=" + ((ArrayList) this.d).size();
            case 15:
                return "SequenceTask '" + ((com.oplus.systemui.plugins.seedling.engine.taskengine.q) this.c).i + "' interrupted before action '" + ((com.oplus.systemui.plugins.seedling.engine.taskengine.c) ((com.oplus.systemui.plugins.seedling.engine.taskengine.h) this.d)).i + "' run";
            case 16:
                return com.heytap.log.a.C("skip action '", ((com.oplus.systemui.plugins.seedling.engine.taskengine.c) ((com.oplus.systemui.plugins.seedling.engine.taskengine.h) ((com.oplus.systemui.plugins.seedling.engine.taskengine.q) this.c).o.get(((Ref.IntRef) this.d).element))).i, "'");
            default:
                Drawable drawableB = com.heytap.log.core.bean.b.B((Icon) this.c, (Context) this.d);
                return new com.oplus.systemui.plugins.shared.data.media.model.A(drawableB, com.heytap.log.core.bean.b.J(drawableB));
        }
    }

    public /* synthetic */ C0753c(C0 c0, com.oplus.systemui.plugins.seedling.statemachine.event.b bVar, int i) {
        this.b = i;
        this.d = c0;
        this.c = bVar;
    }
}
