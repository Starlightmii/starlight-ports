package com.oplus.systemui.plugins.seedling.statemachine;

import android.os.Looper;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.C0607up;
import com.oplus.systemui.plugins.seedling.animatorscenes.AnimatorSceneType;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.AbstractC0825d;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.B;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0823b;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0824c;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.D;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.EventResult;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.InterfaceC0826e;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.StateMachine$ChangeStateStrategy;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.m;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.n;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.p;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.q;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.r;
import com.oplus.systemui.plugins.seedling.engine.taskengine.SequenceTask$InterruptStrategy;
import com.oplus.systemui.plugins.seedling.engine.utils.ListenerContainer$RepeatStrategy;
import com.oplus.systemui.plugins.seedling.statemachine.event.AnimatorStatus;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0829c;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0830d;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0832f;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0834h;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0837k;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0838l;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0842p;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0843q;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.E;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.F;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents$InstantCardModel;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.G;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0831e;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0839m;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.M;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.N;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.O;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.Q;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.s;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.t;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.u;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.v;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.x;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.y;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.z;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import pantanal.annotaions.EntranceTypeKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public static final q a;
    public static final B b;
    public static final ConcurrentHashMap c;
    public static String d;
    public static x e;

    static {
        final int i = 12;
        StateMachine$ChangeStateStrategy stateMachine$ChangeStateStrategy = StateMachine$ChangeStateStrategy.b;
        SequenceTask$InterruptStrategy sequenceTask$InterruptStrategy = SequenceTask$InterruptStrategy.b;
        q qVar = new q(new com.oplus.systemui.plugins.seedling.statemachine.event.b(new m()));
        a = qVar;
        Looper mainLooper = Looper.getMainLooper();
        Intrinsics.checkNotNullExpressionValue(mainLooper, "getMainLooper(...)");
        B b2 = new B(mainLooper, qVar, new com.oplus.systemui.plugins.seedling.engine.queueengine.a(1));
        b = b2;
        c = new ConcurrentHashMap();
        d = "";
        qVar.d(new C0823b("START_STATE", 2));
        qVar.d(new com.oplus.systemui.plugins.seedling.statemachine.fluid.capsule.a());
        qVar.d(new C0823b("FLOW_WINDOW_STATE", 1));
        qVar.d(new com.oplus.systemui.plugins.seedling.statemachine.fluid.card.a());
        qVar.d(new com.oplus.systemui.plugins.seedling.statemachine.fluid.card.b());
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVar = new com.oplus.systemui.plugins.seedling.statemachine.animation.f(qVar);
        Intrinsics.checkNotNullParameter("START_TO_CAPSULE_BY_DATA", "name");
        fVar.b = "START_TO_CAPSULE_BY_DATA";
        Intrinsics.checkNotNullParameter("START_STATE", "source");
        fVar.c = "START_STATE";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "target");
        fVar.d = "CAPSULE_STATE";
        Function filter = new Function() { // from class: com.oplus.systemui.plugins.seedling.statemachine.b
            /* JADX WARN: Code duplicated, block: B:202:0x0318  */
            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:233:0x0396  */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AnimatorSceneType animatorSceneType;
                boolean z;
                boolean z2;
                boolean z3;
                r arg = (r) obj;
                switch (i) {
                    case 0:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        boolean z4 = false;
                        if (i.e(arg, false)) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                            AnimatorStatus animatorStatus = bVar.n;
                            boolean z5 = animatorStatus == AnimatorStatus.d && ((animatorSceneType = bVar.k) == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT);
                            o.t("StateMachine", "SeedlingStateMachine", "isCardToCapsuleTogglePhase last=" + bVar.k + " status=" + animatorStatus + " -> " + z5);
                            if (z5) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(z4);
                    case 1:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a = arg.b;
                        return Boolean.valueOf((c0822a instanceof u) && !((u) c0822a).e.e() && ((u) arg.b).e.u() > 0);
                    case 2:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a2 = arg.b;
                        return Boolean.valueOf((c0822a2 instanceof v) && ((v) c0822a2).e.a() > 0);
                    case 3:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a3 = arg.b;
                        return Boolean.valueOf((c0822a3 instanceof z) && ((z) c0822a3).e.v() > 0);
                    case 4:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a4 = arg.b;
                        return Boolean.valueOf((c0822a4 instanceof M) && ((M) c0822a4).e.a() == 0);
                    case 5:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a5 = arg.b;
                        if (!(c0822a5 instanceof C0832f) || ((C0832f) c0822a5).e.a() <= 0) {
                            z = false;
                        } else {
                            InterfaceC0831e interfaceC0831e = ((C0832f) arg.b).e;
                            if (!interfaceC0831e.f() || interfaceC0831e.c() <= 0 || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 6:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a6 = arg.b;
                        if ((c0822a6 instanceof E) && ((E) c0822a6).e.a() == 0) {
                            C c2 = ((E) arg.b).e;
                            if (c2.w() == FluidEvents$InstantCardModel.c) {
                                c2.getClass();
                            }
                        }
                        return false;
                    case 7:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a7 = arg.b;
                        return Boolean.valueOf((c0822a7 instanceof t) && ((t) c0822a7).e.u() > 0);
                    case 8:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a8 = arg.b;
                        if (!(c0822a8 instanceof N) || ((N) c0822a8).e.e()) {
                            z2 = false;
                        } else {
                            N n = (N) arg.b;
                            if (n.e.d() > 0 || n.e.a() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 9:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a9 = arg.b;
                        return Boolean.valueOf((c0822a9 instanceof M) && ((M) c0822a9).e.a() > 0);
                    case 10:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a10 = arg.b;
                        return Boolean.valueOf((c0822a10 instanceof z) && ((z) c0822a10).e.v() > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a11 = arg.b;
                        return Boolean.valueOf((c0822a11 instanceof C0829c) && ((C0829c) c0822a11).e.a() == 0 && ((C0829c) arg.b).e.a);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a12 = arg.b;
                        return Boolean.valueOf((c0822a12 instanceof C0830d) && ((C0830d) c0822a12).e.a() > 0 && !((C0830d) arg.b).e.g());
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a13 = arg.b;
                        return Boolean.valueOf((c0822a13 instanceof u) && !((u) c0822a13).e.e() && ((u) arg.b).e.u() == 0);
                    case 14:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a14 = arg.b;
                        return Boolean.valueOf((c0822a14 instanceof v) && ((v) c0822a14).e.a() == 0);
                    case 15:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a15 = arg.b;
                        return Boolean.valueOf((c0822a15 instanceof y) && !((y) c0822a15).e.e() && ((y) arg.b).e.a() > 0);
                    case 16:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a16 = arg.b;
                        return Boolean.valueOf((c0822a16 instanceof M) && ((M) c0822a16).e.a() > 0);
                    case 17:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a17 = arg.b;
                        return Boolean.valueOf((c0822a17 instanceof M) && ((M) c0822a17).e.a() > 0);
                    case 18:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a18 = arg.b;
                        return Boolean.valueOf((c0822a18 instanceof G) && ((G) c0822a18).e.a() > 0);
                    case 19:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a19 = arg.b;
                        return Boolean.valueOf((c0822a19 instanceof C0843q) && ((C0843q) c0822a19).e.a() == 0 && !((C0843q) arg.b).e.e());
                    case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a20 = arg.b;
                        return Boolean.valueOf((c0822a20 instanceof G) && ((G) c0822a20).e.a() == 0);
                    case 21:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a21 = arg.b;
                        return Boolean.valueOf((c0822a21 instanceof y) && !((y) c0822a21).e.e() && ((y) arg.b).e.a() == 0);
                    case 22:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a22 = arg.b;
                        return Boolean.valueOf((c0822a22 instanceof z) && ((z) c0822a22).e.v() > 0);
                    case 23:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a23 = arg.b;
                        return Boolean.valueOf((c0822a23 instanceof C0838l) && ((C0838l) c0822a23).e.u() > 0 && ((C0838l) arg.b).e.o() == 0);
                    case 24:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a24 = arg.b;
                        return Boolean.valueOf((c0822a24 instanceof t) && ((t) c0822a24).e.u() == 0);
                    case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a25 = arg.b;
                        return Boolean.valueOf((c0822a25 instanceof v) && ((v) c0822a25).e.a() == 0);
                    case 26:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a26 = arg.b;
                        return Boolean.valueOf((c0822a26 instanceof C0834h) && ((C0834h) c0822a26).e.a() == 0 && !((C0834h) arg.b).e.g());
                    case 27:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a27 = arg.b;
                        if ((c0822a27 instanceof E) && ((E) c0822a27).e.a() == 0) {
                            C c3 = ((E) arg.b).e;
                            if (c3.w() == FluidEvents$InstantCardModel.c) {
                                c3.getClass();
                            }
                        }
                        return false;
                    case 28:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a28 = arg.b;
                        if ((c0822a28 instanceof s) && ((s) c0822a28).e.u() > 0) {
                            z3 = ((s) arg.b).e.o() == 1;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a29 = arg.b;
                        return Boolean.valueOf((c0822a29 instanceof C0837k) && ((C0837k) c0822a29).e.b() && ((C0837k) arg.b).e.u() > 0);
                }
            }
        };
        Intrinsics.checkNotNullParameter(filter, "filter");
        fVar.e = filter;
        AbstractC0517rj.o("EVENT_DATA_CAPSULE", fVar, "START_TO_CAPSULE", "sceneName");
        fVar.g = "START_TO_CAPSULE";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE = AbstractC0517rj.e(fVar, qVar, "START_TO_CARD_BY_DATA", "name");
        fVarE.b = "START_TO_CARD_BY_DATA";
        Intrinsics.checkNotNullParameter("START_STATE", "source");
        fVarE.c = "START_STATE";
        Intrinsics.checkNotNullParameter("CARD_STATE", "target");
        fVarE.d = "CARD_STATE";
        C0607up filter2 = new C0607up(26);
        Intrinsics.checkNotNullParameter(filter2, "filter");
        fVarE.e = filter2;
        AbstractC0517rj.o("EVENT_DATA_CARDS", fVarE, "START_TO_CARD", "sceneName");
        fVarE.g = "START_TO_CARD";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE2 = AbstractC0517rj.e(fVarE, qVar, "START_TO_INSTANT_CARD_BY_DATA", "name");
        fVarE2.b = "START_TO_INSTANT_CARD_BY_DATA";
        Intrinsics.checkNotNullParameter("START_STATE", "source");
        fVarE2.c = "START_STATE";
        Intrinsics.checkNotNullParameter("INSTANT_CARD_STATE", "target");
        fVarE2.d = "INSTANT_CARD_STATE";
        final int i2 = 3;
        Function filter3 = new Function() { // from class: com.oplus.systemui.plugins.seedling.statemachine.b
            /* JADX WARN: Code duplicated, block: B:202:0x0318  */
            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:233:0x0396  */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AnimatorSceneType animatorSceneType;
                boolean z;
                boolean z2;
                boolean z3;
                r arg = (r) obj;
                switch (i2) {
                    case 0:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        boolean z4 = false;
                        if (i.e(arg, false)) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                            AnimatorStatus animatorStatus = bVar.n;
                            boolean z5 = animatorStatus == AnimatorStatus.d && ((animatorSceneType = bVar.k) == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT);
                            o.t("StateMachine", "SeedlingStateMachine", "isCardToCapsuleTogglePhase last=" + bVar.k + " status=" + animatorStatus + " -> " + z5);
                            if (z5) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(z4);
                    case 1:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a = arg.b;
                        return Boolean.valueOf((c0822a instanceof u) && !((u) c0822a).e.e() && ((u) arg.b).e.u() > 0);
                    case 2:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a2 = arg.b;
                        return Boolean.valueOf((c0822a2 instanceof v) && ((v) c0822a2).e.a() > 0);
                    case 3:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a3 = arg.b;
                        return Boolean.valueOf((c0822a3 instanceof z) && ((z) c0822a3).e.v() > 0);
                    case 4:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a4 = arg.b;
                        return Boolean.valueOf((c0822a4 instanceof M) && ((M) c0822a4).e.a() == 0);
                    case 5:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a5 = arg.b;
                        if (!(c0822a5 instanceof C0832f) || ((C0832f) c0822a5).e.a() <= 0) {
                            z = false;
                        } else {
                            InterfaceC0831e interfaceC0831e = ((C0832f) arg.b).e;
                            if (!interfaceC0831e.f() || interfaceC0831e.c() <= 0 || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 6:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a6 = arg.b;
                        if ((c0822a6 instanceof E) && ((E) c0822a6).e.a() == 0) {
                            C c2 = ((E) arg.b).e;
                            if (c2.w() == FluidEvents$InstantCardModel.c) {
                                c2.getClass();
                            }
                        }
                        return false;
                    case 7:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a7 = arg.b;
                        return Boolean.valueOf((c0822a7 instanceof t) && ((t) c0822a7).e.u() > 0);
                    case 8:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a8 = arg.b;
                        if (!(c0822a8 instanceof N) || ((N) c0822a8).e.e()) {
                            z2 = false;
                        } else {
                            N n = (N) arg.b;
                            if (n.e.d() > 0 || n.e.a() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 9:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a9 = arg.b;
                        return Boolean.valueOf((c0822a9 instanceof M) && ((M) c0822a9).e.a() > 0);
                    case 10:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a10 = arg.b;
                        return Boolean.valueOf((c0822a10 instanceof z) && ((z) c0822a10).e.v() > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a11 = arg.b;
                        return Boolean.valueOf((c0822a11 instanceof C0829c) && ((C0829c) c0822a11).e.a() == 0 && ((C0829c) arg.b).e.a);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a12 = arg.b;
                        return Boolean.valueOf((c0822a12 instanceof C0830d) && ((C0830d) c0822a12).e.a() > 0 && !((C0830d) arg.b).e.g());
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a13 = arg.b;
                        return Boolean.valueOf((c0822a13 instanceof u) && !((u) c0822a13).e.e() && ((u) arg.b).e.u() == 0);
                    case 14:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a14 = arg.b;
                        return Boolean.valueOf((c0822a14 instanceof v) && ((v) c0822a14).e.a() == 0);
                    case 15:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a15 = arg.b;
                        return Boolean.valueOf((c0822a15 instanceof y) && !((y) c0822a15).e.e() && ((y) arg.b).e.a() > 0);
                    case 16:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a16 = arg.b;
                        return Boolean.valueOf((c0822a16 instanceof M) && ((M) c0822a16).e.a() > 0);
                    case 17:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a17 = arg.b;
                        return Boolean.valueOf((c0822a17 instanceof M) && ((M) c0822a17).e.a() > 0);
                    case 18:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a18 = arg.b;
                        return Boolean.valueOf((c0822a18 instanceof G) && ((G) c0822a18).e.a() > 0);
                    case 19:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a19 = arg.b;
                        return Boolean.valueOf((c0822a19 instanceof C0843q) && ((C0843q) c0822a19).e.a() == 0 && !((C0843q) arg.b).e.e());
                    case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a20 = arg.b;
                        return Boolean.valueOf((c0822a20 instanceof G) && ((G) c0822a20).e.a() == 0);
                    case 21:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a21 = arg.b;
                        return Boolean.valueOf((c0822a21 instanceof y) && !((y) c0822a21).e.e() && ((y) arg.b).e.a() == 0);
                    case 22:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a22 = arg.b;
                        return Boolean.valueOf((c0822a22 instanceof z) && ((z) c0822a22).e.v() > 0);
                    case 23:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a23 = arg.b;
                        return Boolean.valueOf((c0822a23 instanceof C0838l) && ((C0838l) c0822a23).e.u() > 0 && ((C0838l) arg.b).e.o() == 0);
                    case 24:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a24 = arg.b;
                        return Boolean.valueOf((c0822a24 instanceof t) && ((t) c0822a24).e.u() == 0);
                    case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a25 = arg.b;
                        return Boolean.valueOf((c0822a25 instanceof v) && ((v) c0822a25).e.a() == 0);
                    case 26:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a26 = arg.b;
                        return Boolean.valueOf((c0822a26 instanceof C0834h) && ((C0834h) c0822a26).e.a() == 0 && !((C0834h) arg.b).e.g());
                    case 27:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a27 = arg.b;
                        if ((c0822a27 instanceof E) && ((E) c0822a27).e.a() == 0) {
                            C c3 = ((E) arg.b).e;
                            if (c3.w() == FluidEvents$InstantCardModel.c) {
                                c3.getClass();
                            }
                        }
                        return false;
                    case 28:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a28 = arg.b;
                        if ((c0822a28 instanceof s) && ((s) c0822a28).e.u() > 0) {
                            z3 = ((s) arg.b).e.o() == 1;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a29 = arg.b;
                        return Boolean.valueOf((c0822a29 instanceof C0837k) && ((C0837k) c0822a29).e.b() && ((C0837k) arg.b).e.u() > 0);
                }
            }
        };
        Intrinsics.checkNotNullParameter(filter3, "filter");
        fVarE2.e = filter3;
        fVarE2.b(AbstractC0594uc.D("EVENT_DATA_INSTANT"));
        Intrinsics.checkNotNullParameter("START_TO_INSTANT", "sceneName");
        fVarE2.g = "START_TO_INSTANT";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE3 = AbstractC0517rj.e(fVarE2, qVar, "START_TO_CAPSULE_BY_KEYGUARD_ON", "name");
        fVarE3.b = "START_TO_CAPSULE_BY_KEYGUARD_ON";
        Intrinsics.checkNotNullParameter("START_STATE", "source");
        fVarE3.c = "START_STATE";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "target");
        fVarE3.d = "CAPSULE_STATE";
        final int i3 = 16;
        Function filter4 = new Function() { // from class: com.oplus.systemui.plugins.seedling.statemachine.b
            /* JADX WARN: Code duplicated, block: B:202:0x0318  */
            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:233:0x0396  */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AnimatorSceneType animatorSceneType;
                boolean z;
                boolean z2;
                boolean z3;
                r arg = (r) obj;
                switch (i3) {
                    case 0:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        boolean z4 = false;
                        if (i.e(arg, false)) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                            AnimatorStatus animatorStatus = bVar.n;
                            boolean z5 = animatorStatus == AnimatorStatus.d && ((animatorSceneType = bVar.k) == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT);
                            o.t("StateMachine", "SeedlingStateMachine", "isCardToCapsuleTogglePhase last=" + bVar.k + " status=" + animatorStatus + " -> " + z5);
                            if (z5) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(z4);
                    case 1:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a = arg.b;
                        return Boolean.valueOf((c0822a instanceof u) && !((u) c0822a).e.e() && ((u) arg.b).e.u() > 0);
                    case 2:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a2 = arg.b;
                        return Boolean.valueOf((c0822a2 instanceof v) && ((v) c0822a2).e.a() > 0);
                    case 3:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a3 = arg.b;
                        return Boolean.valueOf((c0822a3 instanceof z) && ((z) c0822a3).e.v() > 0);
                    case 4:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a4 = arg.b;
                        return Boolean.valueOf((c0822a4 instanceof M) && ((M) c0822a4).e.a() == 0);
                    case 5:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a5 = arg.b;
                        if (!(c0822a5 instanceof C0832f) || ((C0832f) c0822a5).e.a() <= 0) {
                            z = false;
                        } else {
                            InterfaceC0831e interfaceC0831e = ((C0832f) arg.b).e;
                            if (!interfaceC0831e.f() || interfaceC0831e.c() <= 0 || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 6:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a6 = arg.b;
                        if ((c0822a6 instanceof E) && ((E) c0822a6).e.a() == 0) {
                            C c2 = ((E) arg.b).e;
                            if (c2.w() == FluidEvents$InstantCardModel.c) {
                                c2.getClass();
                            }
                        }
                        return false;
                    case 7:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a7 = arg.b;
                        return Boolean.valueOf((c0822a7 instanceof t) && ((t) c0822a7).e.u() > 0);
                    case 8:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a8 = arg.b;
                        if (!(c0822a8 instanceof N) || ((N) c0822a8).e.e()) {
                            z2 = false;
                        } else {
                            N n = (N) arg.b;
                            if (n.e.d() > 0 || n.e.a() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 9:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a9 = arg.b;
                        return Boolean.valueOf((c0822a9 instanceof M) && ((M) c0822a9).e.a() > 0);
                    case 10:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a10 = arg.b;
                        return Boolean.valueOf((c0822a10 instanceof z) && ((z) c0822a10).e.v() > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a11 = arg.b;
                        return Boolean.valueOf((c0822a11 instanceof C0829c) && ((C0829c) c0822a11).e.a() == 0 && ((C0829c) arg.b).e.a);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a12 = arg.b;
                        return Boolean.valueOf((c0822a12 instanceof C0830d) && ((C0830d) c0822a12).e.a() > 0 && !((C0830d) arg.b).e.g());
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a13 = arg.b;
                        return Boolean.valueOf((c0822a13 instanceof u) && !((u) c0822a13).e.e() && ((u) arg.b).e.u() == 0);
                    case 14:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a14 = arg.b;
                        return Boolean.valueOf((c0822a14 instanceof v) && ((v) c0822a14).e.a() == 0);
                    case 15:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a15 = arg.b;
                        return Boolean.valueOf((c0822a15 instanceof y) && !((y) c0822a15).e.e() && ((y) arg.b).e.a() > 0);
                    case 16:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a16 = arg.b;
                        return Boolean.valueOf((c0822a16 instanceof M) && ((M) c0822a16).e.a() > 0);
                    case 17:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a17 = arg.b;
                        return Boolean.valueOf((c0822a17 instanceof M) && ((M) c0822a17).e.a() > 0);
                    case 18:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a18 = arg.b;
                        return Boolean.valueOf((c0822a18 instanceof G) && ((G) c0822a18).e.a() > 0);
                    case 19:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a19 = arg.b;
                        return Boolean.valueOf((c0822a19 instanceof C0843q) && ((C0843q) c0822a19).e.a() == 0 && !((C0843q) arg.b).e.e());
                    case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a20 = arg.b;
                        return Boolean.valueOf((c0822a20 instanceof G) && ((G) c0822a20).e.a() == 0);
                    case 21:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a21 = arg.b;
                        return Boolean.valueOf((c0822a21 instanceof y) && !((y) c0822a21).e.e() && ((y) arg.b).e.a() == 0);
                    case 22:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a22 = arg.b;
                        return Boolean.valueOf((c0822a22 instanceof z) && ((z) c0822a22).e.v() > 0);
                    case 23:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a23 = arg.b;
                        return Boolean.valueOf((c0822a23 instanceof C0838l) && ((C0838l) c0822a23).e.u() > 0 && ((C0838l) arg.b).e.o() == 0);
                    case 24:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a24 = arg.b;
                        return Boolean.valueOf((c0822a24 instanceof t) && ((t) c0822a24).e.u() == 0);
                    case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a25 = arg.b;
                        return Boolean.valueOf((c0822a25 instanceof v) && ((v) c0822a25).e.a() == 0);
                    case 26:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a26 = arg.b;
                        return Boolean.valueOf((c0822a26 instanceof C0834h) && ((C0834h) c0822a26).e.a() == 0 && !((C0834h) arg.b).e.g());
                    case 27:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a27 = arg.b;
                        if ((c0822a27 instanceof E) && ((E) c0822a27).e.a() == 0) {
                            C c3 = ((E) arg.b).e;
                            if (c3.w() == FluidEvents$InstantCardModel.c) {
                                c3.getClass();
                            }
                        }
                        return false;
                    case 28:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a28 = arg.b;
                        if ((c0822a28 instanceof s) && ((s) c0822a28).e.u() > 0) {
                            z3 = ((s) arg.b).e.o() == 1;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a29 = arg.b;
                        return Boolean.valueOf((c0822a29 instanceof C0837k) && ((C0837k) c0822a29).e.b() && ((C0837k) arg.b).e.u() > 0);
                }
            }
        };
        Intrinsics.checkNotNullParameter(filter4, "filter");
        fVarE3.e = filter4;
        AbstractC0517rj.o("EVENT_KEYGUARD_ON", fVarE3, "START_TO_CAPSULE", "sceneName");
        fVarE3.g = "START_TO_CAPSULE";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE4 = AbstractC0517rj.e(fVarE3, qVar, "START_TO_CAPSULE_BY_KEYGUARD_OFF", "name");
        fVarE4.b = "START_TO_CAPSULE_BY_KEYGUARD_OFF";
        Intrinsics.checkNotNullParameter("START_STATE", "source");
        fVarE4.c = "START_STATE";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "target");
        fVarE4.d = "CAPSULE_STATE";
        C0607up filter5 = new C0607up(27);
        Intrinsics.checkNotNullParameter(filter5, "filter");
        fVarE4.e = filter5;
        AbstractC0517rj.o("EVENT_KEYGUARD_OFF", fVarE4, "START_TO_CAPSULE", "sceneName");
        fVarE4.g = "START_TO_CAPSULE";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE5 = AbstractC0517rj.e(fVarE4, qVar, "CAPSULE_TO_START_BY_CLICK", "name");
        fVarE5.b = "CAPSULE_TO_START_BY_CLICK";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "source");
        fVarE5.c = "CAPSULE_STATE";
        Intrinsics.checkNotNullParameter("START_STATE", "target");
        fVarE5.d = "START_STATE";
        final int i4 = 11;
        Function filter6 = new Function() { // from class: com.oplus.systemui.plugins.seedling.statemachine.b
            /* JADX WARN: Code duplicated, block: B:202:0x0318  */
            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:233:0x0396  */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AnimatorSceneType animatorSceneType;
                boolean z;
                boolean z2;
                boolean z3;
                r arg = (r) obj;
                switch (i4) {
                    case 0:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        boolean z4 = false;
                        if (i.e(arg, false)) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                            AnimatorStatus animatorStatus = bVar.n;
                            boolean z5 = animatorStatus == AnimatorStatus.d && ((animatorSceneType = bVar.k) == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT);
                            o.t("StateMachine", "SeedlingStateMachine", "isCardToCapsuleTogglePhase last=" + bVar.k + " status=" + animatorStatus + " -> " + z5);
                            if (z5) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(z4);
                    case 1:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a = arg.b;
                        return Boolean.valueOf((c0822a instanceof u) && !((u) c0822a).e.e() && ((u) arg.b).e.u() > 0);
                    case 2:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a2 = arg.b;
                        return Boolean.valueOf((c0822a2 instanceof v) && ((v) c0822a2).e.a() > 0);
                    case 3:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a3 = arg.b;
                        return Boolean.valueOf((c0822a3 instanceof z) && ((z) c0822a3).e.v() > 0);
                    case 4:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a4 = arg.b;
                        return Boolean.valueOf((c0822a4 instanceof M) && ((M) c0822a4).e.a() == 0);
                    case 5:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a5 = arg.b;
                        if (!(c0822a5 instanceof C0832f) || ((C0832f) c0822a5).e.a() <= 0) {
                            z = false;
                        } else {
                            InterfaceC0831e interfaceC0831e = ((C0832f) arg.b).e;
                            if (!interfaceC0831e.f() || interfaceC0831e.c() <= 0 || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 6:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a6 = arg.b;
                        if ((c0822a6 instanceof E) && ((E) c0822a6).e.a() == 0) {
                            C c2 = ((E) arg.b).e;
                            if (c2.w() == FluidEvents$InstantCardModel.c) {
                                c2.getClass();
                            }
                        }
                        return false;
                    case 7:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a7 = arg.b;
                        return Boolean.valueOf((c0822a7 instanceof t) && ((t) c0822a7).e.u() > 0);
                    case 8:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a8 = arg.b;
                        if (!(c0822a8 instanceof N) || ((N) c0822a8).e.e()) {
                            z2 = false;
                        } else {
                            N n = (N) arg.b;
                            if (n.e.d() > 0 || n.e.a() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 9:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a9 = arg.b;
                        return Boolean.valueOf((c0822a9 instanceof M) && ((M) c0822a9).e.a() > 0);
                    case 10:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a10 = arg.b;
                        return Boolean.valueOf((c0822a10 instanceof z) && ((z) c0822a10).e.v() > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a11 = arg.b;
                        return Boolean.valueOf((c0822a11 instanceof C0829c) && ((C0829c) c0822a11).e.a() == 0 && ((C0829c) arg.b).e.a);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a12 = arg.b;
                        return Boolean.valueOf((c0822a12 instanceof C0830d) && ((C0830d) c0822a12).e.a() > 0 && !((C0830d) arg.b).e.g());
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a13 = arg.b;
                        return Boolean.valueOf((c0822a13 instanceof u) && !((u) c0822a13).e.e() && ((u) arg.b).e.u() == 0);
                    case 14:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a14 = arg.b;
                        return Boolean.valueOf((c0822a14 instanceof v) && ((v) c0822a14).e.a() == 0);
                    case 15:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a15 = arg.b;
                        return Boolean.valueOf((c0822a15 instanceof y) && !((y) c0822a15).e.e() && ((y) arg.b).e.a() > 0);
                    case 16:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a16 = arg.b;
                        return Boolean.valueOf((c0822a16 instanceof M) && ((M) c0822a16).e.a() > 0);
                    case 17:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a17 = arg.b;
                        return Boolean.valueOf((c0822a17 instanceof M) && ((M) c0822a17).e.a() > 0);
                    case 18:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a18 = arg.b;
                        return Boolean.valueOf((c0822a18 instanceof G) && ((G) c0822a18).e.a() > 0);
                    case 19:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a19 = arg.b;
                        return Boolean.valueOf((c0822a19 instanceof C0843q) && ((C0843q) c0822a19).e.a() == 0 && !((C0843q) arg.b).e.e());
                    case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a20 = arg.b;
                        return Boolean.valueOf((c0822a20 instanceof G) && ((G) c0822a20).e.a() == 0);
                    case 21:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a21 = arg.b;
                        return Boolean.valueOf((c0822a21 instanceof y) && !((y) c0822a21).e.e() && ((y) arg.b).e.a() == 0);
                    case 22:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a22 = arg.b;
                        return Boolean.valueOf((c0822a22 instanceof z) && ((z) c0822a22).e.v() > 0);
                    case 23:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a23 = arg.b;
                        return Boolean.valueOf((c0822a23 instanceof C0838l) && ((C0838l) c0822a23).e.u() > 0 && ((C0838l) arg.b).e.o() == 0);
                    case 24:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a24 = arg.b;
                        return Boolean.valueOf((c0822a24 instanceof t) && ((t) c0822a24).e.u() == 0);
                    case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a25 = arg.b;
                        return Boolean.valueOf((c0822a25 instanceof v) && ((v) c0822a25).e.a() == 0);
                    case 26:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a26 = arg.b;
                        return Boolean.valueOf((c0822a26 instanceof C0834h) && ((C0834h) c0822a26).e.a() == 0 && !((C0834h) arg.b).e.g());
                    case 27:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a27 = arg.b;
                        if ((c0822a27 instanceof E) && ((E) c0822a27).e.a() == 0) {
                            C c3 = ((E) arg.b).e;
                            if (c3.w() == FluidEvents$InstantCardModel.c) {
                                c3.getClass();
                            }
                        }
                        return false;
                    case 28:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a28 = arg.b;
                        if ((c0822a28 instanceof s) && ((s) c0822a28).e.u() > 0) {
                            z3 = ((s) arg.b).e.o() == 1;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a29 = arg.b;
                        return Boolean.valueOf((c0822a29 instanceof C0837k) && ((C0837k) c0822a29).e.b() && ((C0837k) arg.b).e.u() > 0);
                }
            }
        };
        Intrinsics.checkNotNullParameter(filter6, "filter");
        fVarE5.e = filter6;
        AbstractC0517rj.o("EVENT_CAPSULE_CLICK", fVarE5, "CAPSULE_TO_START", "sceneName");
        fVarE5.g = "CAPSULE_TO_START";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE6 = AbstractC0517rj.e(fVarE5, qVar, "CAPSULE_TO_START_BY_TIME_OUT", "name");
        fVarE6.b = "CAPSULE_TO_START_BY_TIME_OUT";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "source");
        fVarE6.c = "CAPSULE_STATE";
        Intrinsics.checkNotNullParameter("START_STATE", "target");
        fVarE6.d = "START_STATE";
        final int i5 = 26;
        Function filter7 = new Function() { // from class: com.oplus.systemui.plugins.seedling.statemachine.b
            /* JADX WARN: Code duplicated, block: B:202:0x0318  */
            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:233:0x0396  */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AnimatorSceneType animatorSceneType;
                boolean z;
                boolean z2;
                boolean z3;
                r arg = (r) obj;
                switch (i5) {
                    case 0:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        boolean z4 = false;
                        if (i.e(arg, false)) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                            AnimatorStatus animatorStatus = bVar.n;
                            boolean z5 = animatorStatus == AnimatorStatus.d && ((animatorSceneType = bVar.k) == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT);
                            o.t("StateMachine", "SeedlingStateMachine", "isCardToCapsuleTogglePhase last=" + bVar.k + " status=" + animatorStatus + " -> " + z5);
                            if (z5) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(z4);
                    case 1:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a = arg.b;
                        return Boolean.valueOf((c0822a instanceof u) && !((u) c0822a).e.e() && ((u) arg.b).e.u() > 0);
                    case 2:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a2 = arg.b;
                        return Boolean.valueOf((c0822a2 instanceof v) && ((v) c0822a2).e.a() > 0);
                    case 3:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a3 = arg.b;
                        return Boolean.valueOf((c0822a3 instanceof z) && ((z) c0822a3).e.v() > 0);
                    case 4:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a4 = arg.b;
                        return Boolean.valueOf((c0822a4 instanceof M) && ((M) c0822a4).e.a() == 0);
                    case 5:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a5 = arg.b;
                        if (!(c0822a5 instanceof C0832f) || ((C0832f) c0822a5).e.a() <= 0) {
                            z = false;
                        } else {
                            InterfaceC0831e interfaceC0831e = ((C0832f) arg.b).e;
                            if (!interfaceC0831e.f() || interfaceC0831e.c() <= 0 || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 6:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a6 = arg.b;
                        if ((c0822a6 instanceof E) && ((E) c0822a6).e.a() == 0) {
                            C c2 = ((E) arg.b).e;
                            if (c2.w() == FluidEvents$InstantCardModel.c) {
                                c2.getClass();
                            }
                        }
                        return false;
                    case 7:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a7 = arg.b;
                        return Boolean.valueOf((c0822a7 instanceof t) && ((t) c0822a7).e.u() > 0);
                    case 8:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a8 = arg.b;
                        if (!(c0822a8 instanceof N) || ((N) c0822a8).e.e()) {
                            z2 = false;
                        } else {
                            N n = (N) arg.b;
                            if (n.e.d() > 0 || n.e.a() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 9:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a9 = arg.b;
                        return Boolean.valueOf((c0822a9 instanceof M) && ((M) c0822a9).e.a() > 0);
                    case 10:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a10 = arg.b;
                        return Boolean.valueOf((c0822a10 instanceof z) && ((z) c0822a10).e.v() > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a11 = arg.b;
                        return Boolean.valueOf((c0822a11 instanceof C0829c) && ((C0829c) c0822a11).e.a() == 0 && ((C0829c) arg.b).e.a);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a12 = arg.b;
                        return Boolean.valueOf((c0822a12 instanceof C0830d) && ((C0830d) c0822a12).e.a() > 0 && !((C0830d) arg.b).e.g());
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a13 = arg.b;
                        return Boolean.valueOf((c0822a13 instanceof u) && !((u) c0822a13).e.e() && ((u) arg.b).e.u() == 0);
                    case 14:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a14 = arg.b;
                        return Boolean.valueOf((c0822a14 instanceof v) && ((v) c0822a14).e.a() == 0);
                    case 15:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a15 = arg.b;
                        return Boolean.valueOf((c0822a15 instanceof y) && !((y) c0822a15).e.e() && ((y) arg.b).e.a() > 0);
                    case 16:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a16 = arg.b;
                        return Boolean.valueOf((c0822a16 instanceof M) && ((M) c0822a16).e.a() > 0);
                    case 17:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a17 = arg.b;
                        return Boolean.valueOf((c0822a17 instanceof M) && ((M) c0822a17).e.a() > 0);
                    case 18:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a18 = arg.b;
                        return Boolean.valueOf((c0822a18 instanceof G) && ((G) c0822a18).e.a() > 0);
                    case 19:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a19 = arg.b;
                        return Boolean.valueOf((c0822a19 instanceof C0843q) && ((C0843q) c0822a19).e.a() == 0 && !((C0843q) arg.b).e.e());
                    case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a20 = arg.b;
                        return Boolean.valueOf((c0822a20 instanceof G) && ((G) c0822a20).e.a() == 0);
                    case 21:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a21 = arg.b;
                        return Boolean.valueOf((c0822a21 instanceof y) && !((y) c0822a21).e.e() && ((y) arg.b).e.a() == 0);
                    case 22:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a22 = arg.b;
                        return Boolean.valueOf((c0822a22 instanceof z) && ((z) c0822a22).e.v() > 0);
                    case 23:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a23 = arg.b;
                        return Boolean.valueOf((c0822a23 instanceof C0838l) && ((C0838l) c0822a23).e.u() > 0 && ((C0838l) arg.b).e.o() == 0);
                    case 24:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a24 = arg.b;
                        return Boolean.valueOf((c0822a24 instanceof t) && ((t) c0822a24).e.u() == 0);
                    case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a25 = arg.b;
                        return Boolean.valueOf((c0822a25 instanceof v) && ((v) c0822a25).e.a() == 0);
                    case 26:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a26 = arg.b;
                        return Boolean.valueOf((c0822a26 instanceof C0834h) && ((C0834h) c0822a26).e.a() == 0 && !((C0834h) arg.b).e.g());
                    case 27:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a27 = arg.b;
                        if ((c0822a27 instanceof E) && ((E) c0822a27).e.a() == 0) {
                            C c3 = ((E) arg.b).e;
                            if (c3.w() == FluidEvents$InstantCardModel.c) {
                                c3.getClass();
                            }
                        }
                        return false;
                    case 28:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a28 = arg.b;
                        if ((c0822a28 instanceof s) && ((s) c0822a28).e.u() > 0) {
                            z3 = ((s) arg.b).e.o() == 1;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a29 = arg.b;
                        return Boolean.valueOf((c0822a29 instanceof C0837k) && ((C0837k) c0822a29).e.b() && ((C0837k) arg.b).e.u() > 0);
                }
            }
        };
        Intrinsics.checkNotNullParameter(filter7, "filter");
        fVarE6.e = filter7;
        AbstractC0517rj.o("EVENT_CAPSULE_TIME_OUT", fVarE6, "CAPSULE_TO_START", "sceneName");
        fVarE6.g = "CAPSULE_TO_START";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE7 = AbstractC0517rj.e(fVarE6, qVar, "CAPSULE_TO_START_BY_DATA", "name");
        fVarE7.b = "CAPSULE_TO_START_BY_DATA";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "source");
        fVarE7.c = "CAPSULE_STATE";
        Intrinsics.checkNotNullParameter("START_STATE", "target");
        fVarE7.d = "START_STATE";
        C0607up filter8 = new C0607up(17);
        Intrinsics.checkNotNullParameter(filter8, "filter");
        fVarE7.e = filter8;
        AbstractC0517rj.o("EVENT_DATA_CAPSULE", fVarE7, "CAPSULE_TO_START", "sceneName");
        fVarE7.g = "CAPSULE_TO_START";
        fVarE7.a();
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVar2 = new com.oplus.systemui.plugins.seedling.statemachine.animation.f(qVar);
        Intrinsics.checkNotNullParameter("CAPSULE_TO_START_BY_KEYGUARD_ON", "name");
        fVar2.b = "CAPSULE_TO_START_BY_KEYGUARD_ON";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "source");
        fVar2.c = "CAPSULE_STATE";
        Intrinsics.checkNotNullParameter("START_STATE", "target");
        fVar2.d = "START_STATE";
        C0607up filter9 = new C0607up(18);
        Intrinsics.checkNotNullParameter(filter9, "filter");
        fVar2.e = filter9;
        AbstractC0517rj.o("EVENT_KEYGUARD_ON", fVar2, "CAPSULE_TO_START", "sceneName");
        fVar2.g = "CAPSULE_TO_START";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE8 = AbstractC0517rj.e(fVar2, qVar, "CAPSULE_TO_START_BY_KEYGUARD_OFF", "name");
        fVarE8.b = "CAPSULE_TO_START_BY_KEYGUARD_OFF";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "source");
        fVarE8.c = "CAPSULE_STATE";
        Intrinsics.checkNotNullParameter("START_STATE", "target");
        fVarE8.d = "START_STATE";
        C0607up filter10 = new C0607up(19);
        Intrinsics.checkNotNullParameter(filter10, "filter");
        fVarE8.e = filter10;
        AbstractC0517rj.o("EVENT_KEYGUARD_OFF", fVarE8, "CAPSULE_TO_START", "sceneName");
        fVarE8.g = "CAPSULE_TO_START";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE9 = AbstractC0517rj.e(fVarE8, qVar, "CAPSULE_TO_CARD_BY_CLICK", "name");
        fVarE9.b = "CAPSULE_TO_CARD_BY_CLICK";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "source");
        fVarE9.c = "CAPSULE_STATE";
        Intrinsics.checkNotNullParameter("CARD_STATE", "target");
        fVarE9.d = "CARD_STATE";
        C0607up filter11 = new C0607up(9);
        Intrinsics.checkNotNullParameter(filter11, "filter");
        fVarE9.e = filter11;
        AbstractC0517rj.o("EVENT_CAPSULE_CLICK", fVarE9, "CAPSULE_TO_CARD", "sceneName");
        fVarE9.g = "CAPSULE_TO_CARD";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE10 = AbstractC0517rj.e(fVarE9, qVar, "CAPSULE_TO_CARD_BY_LONG_CLICK", "name");
        fVarE10.b = "CAPSULE_TO_CARD_BY_LONG_CLICK";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "source");
        fVarE10.c = "CAPSULE_STATE";
        Intrinsics.checkNotNullParameter("CARD_STATE", "target");
        fVarE10.d = "CARD_STATE";
        final int i6 = 5;
        Function filter12 = new Function() { // from class: com.oplus.systemui.plugins.seedling.statemachine.b
            /* JADX WARN: Code duplicated, block: B:202:0x0318  */
            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:233:0x0396  */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AnimatorSceneType animatorSceneType;
                boolean z;
                boolean z2;
                boolean z3;
                r arg = (r) obj;
                switch (i6) {
                    case 0:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        boolean z4 = false;
                        if (i.e(arg, false)) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                            AnimatorStatus animatorStatus = bVar.n;
                            boolean z5 = animatorStatus == AnimatorStatus.d && ((animatorSceneType = bVar.k) == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT);
                            o.t("StateMachine", "SeedlingStateMachine", "isCardToCapsuleTogglePhase last=" + bVar.k + " status=" + animatorStatus + " -> " + z5);
                            if (z5) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(z4);
                    case 1:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a = arg.b;
                        return Boolean.valueOf((c0822a instanceof u) && !((u) c0822a).e.e() && ((u) arg.b).e.u() > 0);
                    case 2:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a2 = arg.b;
                        return Boolean.valueOf((c0822a2 instanceof v) && ((v) c0822a2).e.a() > 0);
                    case 3:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a3 = arg.b;
                        return Boolean.valueOf((c0822a3 instanceof z) && ((z) c0822a3).e.v() > 0);
                    case 4:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a4 = arg.b;
                        return Boolean.valueOf((c0822a4 instanceof M) && ((M) c0822a4).e.a() == 0);
                    case 5:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a5 = arg.b;
                        if (!(c0822a5 instanceof C0832f) || ((C0832f) c0822a5).e.a() <= 0) {
                            z = false;
                        } else {
                            InterfaceC0831e interfaceC0831e = ((C0832f) arg.b).e;
                            if (!interfaceC0831e.f() || interfaceC0831e.c() <= 0 || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 6:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a6 = arg.b;
                        if ((c0822a6 instanceof E) && ((E) c0822a6).e.a() == 0) {
                            C c2 = ((E) arg.b).e;
                            if (c2.w() == FluidEvents$InstantCardModel.c) {
                                c2.getClass();
                            }
                        }
                        return false;
                    case 7:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a7 = arg.b;
                        return Boolean.valueOf((c0822a7 instanceof t) && ((t) c0822a7).e.u() > 0);
                    case 8:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a8 = arg.b;
                        if (!(c0822a8 instanceof N) || ((N) c0822a8).e.e()) {
                            z2 = false;
                        } else {
                            N n = (N) arg.b;
                            if (n.e.d() > 0 || n.e.a() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 9:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a9 = arg.b;
                        return Boolean.valueOf((c0822a9 instanceof M) && ((M) c0822a9).e.a() > 0);
                    case 10:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a10 = arg.b;
                        return Boolean.valueOf((c0822a10 instanceof z) && ((z) c0822a10).e.v() > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a11 = arg.b;
                        return Boolean.valueOf((c0822a11 instanceof C0829c) && ((C0829c) c0822a11).e.a() == 0 && ((C0829c) arg.b).e.a);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a12 = arg.b;
                        return Boolean.valueOf((c0822a12 instanceof C0830d) && ((C0830d) c0822a12).e.a() > 0 && !((C0830d) arg.b).e.g());
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a13 = arg.b;
                        return Boolean.valueOf((c0822a13 instanceof u) && !((u) c0822a13).e.e() && ((u) arg.b).e.u() == 0);
                    case 14:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a14 = arg.b;
                        return Boolean.valueOf((c0822a14 instanceof v) && ((v) c0822a14).e.a() == 0);
                    case 15:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a15 = arg.b;
                        return Boolean.valueOf((c0822a15 instanceof y) && !((y) c0822a15).e.e() && ((y) arg.b).e.a() > 0);
                    case 16:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a16 = arg.b;
                        return Boolean.valueOf((c0822a16 instanceof M) && ((M) c0822a16).e.a() > 0);
                    case 17:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a17 = arg.b;
                        return Boolean.valueOf((c0822a17 instanceof M) && ((M) c0822a17).e.a() > 0);
                    case 18:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a18 = arg.b;
                        return Boolean.valueOf((c0822a18 instanceof G) && ((G) c0822a18).e.a() > 0);
                    case 19:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a19 = arg.b;
                        return Boolean.valueOf((c0822a19 instanceof C0843q) && ((C0843q) c0822a19).e.a() == 0 && !((C0843q) arg.b).e.e());
                    case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a20 = arg.b;
                        return Boolean.valueOf((c0822a20 instanceof G) && ((G) c0822a20).e.a() == 0);
                    case 21:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a21 = arg.b;
                        return Boolean.valueOf((c0822a21 instanceof y) && !((y) c0822a21).e.e() && ((y) arg.b).e.a() == 0);
                    case 22:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a22 = arg.b;
                        return Boolean.valueOf((c0822a22 instanceof z) && ((z) c0822a22).e.v() > 0);
                    case 23:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a23 = arg.b;
                        return Boolean.valueOf((c0822a23 instanceof C0838l) && ((C0838l) c0822a23).e.u() > 0 && ((C0838l) arg.b).e.o() == 0);
                    case 24:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a24 = arg.b;
                        return Boolean.valueOf((c0822a24 instanceof t) && ((t) c0822a24).e.u() == 0);
                    case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a25 = arg.b;
                        return Boolean.valueOf((c0822a25 instanceof v) && ((v) c0822a25).e.a() == 0);
                    case 26:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a26 = arg.b;
                        return Boolean.valueOf((c0822a26 instanceof C0834h) && ((C0834h) c0822a26).e.a() == 0 && !((C0834h) arg.b).e.g());
                    case 27:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a27 = arg.b;
                        if ((c0822a27 instanceof E) && ((E) c0822a27).e.a() == 0) {
                            C c3 = ((E) arg.b).e;
                            if (c3.w() == FluidEvents$InstantCardModel.c) {
                                c3.getClass();
                            }
                        }
                        return false;
                    case 28:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a28 = arg.b;
                        if ((c0822a28 instanceof s) && ((s) c0822a28).e.u() > 0) {
                            z3 = ((s) arg.b).e.o() == 1;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a29 = arg.b;
                        return Boolean.valueOf((c0822a29 instanceof C0837k) && ((C0837k) c0822a29).e.b() && ((C0837k) arg.b).e.u() > 0);
                }
            }
        };
        Intrinsics.checkNotNullParameter(filter12, "filter");
        fVarE10.e = filter12;
        AbstractC0517rj.o("EVENT_CAPSULE_LONG_CLICK", fVarE10, "CAPSULE_TO_CARD", "sceneName");
        fVarE10.g = "CAPSULE_TO_CARD";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE11 = AbstractC0517rj.e(fVarE10, qVar, "CAPSULE_TO_CARD_BY_DATA", "name");
        fVarE11.b = "CAPSULE_TO_CARD_BY_DATA";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "source");
        fVarE11.c = "CAPSULE_STATE";
        Intrinsics.checkNotNullParameter("CARD_STATE", "target");
        fVarE11.d = "CARD_STATE";
        d filter13 = new d(4);
        Intrinsics.checkNotNullParameter(filter13, "filter");
        fVarE11.e = filter13;
        AbstractC0517rj.o("EVENT_DATA_CARDS", fVarE11, "CAPSULE_TO_CARD", "sceneName");
        fVarE11.g = "CAPSULE_TO_CARD";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE12 = AbstractC0517rj.e(fVarE11, qVar, "CAPSULE_TO_CARD_BY_CAPSULE_CLICK_TOGGLE_FROM_CAPSULE", "name");
        fVarE12.b = "CAPSULE_TO_CARD_BY_CAPSULE_CLICK_TOGGLE_FROM_CAPSULE";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "source");
        fVarE12.c = "CAPSULE_STATE";
        Intrinsics.checkNotNullParameter("CARD_STATE", "target");
        fVarE12.d = "CARD_STATE";
        final int i7 = 0;
        Function filter14 = new Function() { // from class: com.oplus.systemui.plugins.seedling.statemachine.b
            /* JADX WARN: Code duplicated, block: B:202:0x0318  */
            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:233:0x0396  */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AnimatorSceneType animatorSceneType;
                boolean z;
                boolean z2;
                boolean z3;
                r arg = (r) obj;
                switch (i7) {
                    case 0:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        boolean z4 = false;
                        if (i.e(arg, false)) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                            AnimatorStatus animatorStatus = bVar.n;
                            boolean z5 = animatorStatus == AnimatorStatus.d && ((animatorSceneType = bVar.k) == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT);
                            o.t("StateMachine", "SeedlingStateMachine", "isCardToCapsuleTogglePhase last=" + bVar.k + " status=" + animatorStatus + " -> " + z5);
                            if (z5) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(z4);
                    case 1:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a = arg.b;
                        return Boolean.valueOf((c0822a instanceof u) && !((u) c0822a).e.e() && ((u) arg.b).e.u() > 0);
                    case 2:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a2 = arg.b;
                        return Boolean.valueOf((c0822a2 instanceof v) && ((v) c0822a2).e.a() > 0);
                    case 3:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a3 = arg.b;
                        return Boolean.valueOf((c0822a3 instanceof z) && ((z) c0822a3).e.v() > 0);
                    case 4:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a4 = arg.b;
                        return Boolean.valueOf((c0822a4 instanceof M) && ((M) c0822a4).e.a() == 0);
                    case 5:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a5 = arg.b;
                        if (!(c0822a5 instanceof C0832f) || ((C0832f) c0822a5).e.a() <= 0) {
                            z = false;
                        } else {
                            InterfaceC0831e interfaceC0831e = ((C0832f) arg.b).e;
                            if (!interfaceC0831e.f() || interfaceC0831e.c() <= 0 || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 6:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a6 = arg.b;
                        if ((c0822a6 instanceof E) && ((E) c0822a6).e.a() == 0) {
                            C c2 = ((E) arg.b).e;
                            if (c2.w() == FluidEvents$InstantCardModel.c) {
                                c2.getClass();
                            }
                        }
                        return false;
                    case 7:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a7 = arg.b;
                        return Boolean.valueOf((c0822a7 instanceof t) && ((t) c0822a7).e.u() > 0);
                    case 8:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a8 = arg.b;
                        if (!(c0822a8 instanceof N) || ((N) c0822a8).e.e()) {
                            z2 = false;
                        } else {
                            N n = (N) arg.b;
                            if (n.e.d() > 0 || n.e.a() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 9:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a9 = arg.b;
                        return Boolean.valueOf((c0822a9 instanceof M) && ((M) c0822a9).e.a() > 0);
                    case 10:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a10 = arg.b;
                        return Boolean.valueOf((c0822a10 instanceof z) && ((z) c0822a10).e.v() > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a11 = arg.b;
                        return Boolean.valueOf((c0822a11 instanceof C0829c) && ((C0829c) c0822a11).e.a() == 0 && ((C0829c) arg.b).e.a);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a12 = arg.b;
                        return Boolean.valueOf((c0822a12 instanceof C0830d) && ((C0830d) c0822a12).e.a() > 0 && !((C0830d) arg.b).e.g());
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a13 = arg.b;
                        return Boolean.valueOf((c0822a13 instanceof u) && !((u) c0822a13).e.e() && ((u) arg.b).e.u() == 0);
                    case 14:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a14 = arg.b;
                        return Boolean.valueOf((c0822a14 instanceof v) && ((v) c0822a14).e.a() == 0);
                    case 15:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a15 = arg.b;
                        return Boolean.valueOf((c0822a15 instanceof y) && !((y) c0822a15).e.e() && ((y) arg.b).e.a() > 0);
                    case 16:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a16 = arg.b;
                        return Boolean.valueOf((c0822a16 instanceof M) && ((M) c0822a16).e.a() > 0);
                    case 17:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a17 = arg.b;
                        return Boolean.valueOf((c0822a17 instanceof M) && ((M) c0822a17).e.a() > 0);
                    case 18:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a18 = arg.b;
                        return Boolean.valueOf((c0822a18 instanceof G) && ((G) c0822a18).e.a() > 0);
                    case 19:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a19 = arg.b;
                        return Boolean.valueOf((c0822a19 instanceof C0843q) && ((C0843q) c0822a19).e.a() == 0 && !((C0843q) arg.b).e.e());
                    case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a20 = arg.b;
                        return Boolean.valueOf((c0822a20 instanceof G) && ((G) c0822a20).e.a() == 0);
                    case 21:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a21 = arg.b;
                        return Boolean.valueOf((c0822a21 instanceof y) && !((y) c0822a21).e.e() && ((y) arg.b).e.a() == 0);
                    case 22:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a22 = arg.b;
                        return Boolean.valueOf((c0822a22 instanceof z) && ((z) c0822a22).e.v() > 0);
                    case 23:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a23 = arg.b;
                        return Boolean.valueOf((c0822a23 instanceof C0838l) && ((C0838l) c0822a23).e.u() > 0 && ((C0838l) arg.b).e.o() == 0);
                    case 24:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a24 = arg.b;
                        return Boolean.valueOf((c0822a24 instanceof t) && ((t) c0822a24).e.u() == 0);
                    case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a25 = arg.b;
                        return Boolean.valueOf((c0822a25 instanceof v) && ((v) c0822a25).e.a() == 0);
                    case 26:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a26 = arg.b;
                        return Boolean.valueOf((c0822a26 instanceof C0834h) && ((C0834h) c0822a26).e.a() == 0 && !((C0834h) arg.b).e.g());
                    case 27:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a27 = arg.b;
                        if ((c0822a27 instanceof E) && ((E) c0822a27).e.a() == 0) {
                            C c3 = ((E) arg.b).e;
                            if (c3.w() == FluidEvents$InstantCardModel.c) {
                                c3.getClass();
                            }
                        }
                        return false;
                    case 28:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a28 = arg.b;
                        if ((c0822a28 instanceof s) && ((s) c0822a28).e.u() > 0) {
                            z3 = ((s) arg.b).e.o() == 1;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a29 = arg.b;
                        return Boolean.valueOf((c0822a29 instanceof C0837k) && ((C0837k) c0822a29).e.b() && ((C0837k) arg.b).e.u() > 0);
                }
            }
        };
        Intrinsics.checkNotNullParameter(filter14, "filter");
        fVarE12.e = filter14;
        fVarE12.b(AbstractC0594uc.D("EVENT_CAPSULE_LONG_CLICK"));
        Intrinsics.checkNotNullParameter("CAPSULE_TO_CARD", "sceneName");
        fVarE12.g = "CAPSULE_TO_CARD";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE13 = AbstractC0517rj.e(fVarE12, qVar, "CAPSULE_TO_INSTANT_CARD_BY_DATA", "name");
        fVarE13.b = "CAPSULE_TO_INSTANT_CARD_BY_DATA";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "source");
        fVarE13.c = "CAPSULE_STATE";
        Intrinsics.checkNotNullParameter("INSTANT_CARD_STATE", "target");
        fVarE13.d = "INSTANT_CARD_STATE";
        final int i8 = 10;
        Function filter15 = new Function() { // from class: com.oplus.systemui.plugins.seedling.statemachine.b
            /* JADX WARN: Code duplicated, block: B:202:0x0318  */
            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:233:0x0396  */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AnimatorSceneType animatorSceneType;
                boolean z;
                boolean z2;
                boolean z3;
                r arg = (r) obj;
                switch (i8) {
                    case 0:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        boolean z4 = false;
                        if (i.e(arg, false)) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                            AnimatorStatus animatorStatus = bVar.n;
                            boolean z5 = animatorStatus == AnimatorStatus.d && ((animatorSceneType = bVar.k) == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT);
                            o.t("StateMachine", "SeedlingStateMachine", "isCardToCapsuleTogglePhase last=" + bVar.k + " status=" + animatorStatus + " -> " + z5);
                            if (z5) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(z4);
                    case 1:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a = arg.b;
                        return Boolean.valueOf((c0822a instanceof u) && !((u) c0822a).e.e() && ((u) arg.b).e.u() > 0);
                    case 2:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a2 = arg.b;
                        return Boolean.valueOf((c0822a2 instanceof v) && ((v) c0822a2).e.a() > 0);
                    case 3:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a3 = arg.b;
                        return Boolean.valueOf((c0822a3 instanceof z) && ((z) c0822a3).e.v() > 0);
                    case 4:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a4 = arg.b;
                        return Boolean.valueOf((c0822a4 instanceof M) && ((M) c0822a4).e.a() == 0);
                    case 5:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a5 = arg.b;
                        if (!(c0822a5 instanceof C0832f) || ((C0832f) c0822a5).e.a() <= 0) {
                            z = false;
                        } else {
                            InterfaceC0831e interfaceC0831e = ((C0832f) arg.b).e;
                            if (!interfaceC0831e.f() || interfaceC0831e.c() <= 0 || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 6:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a6 = arg.b;
                        if ((c0822a6 instanceof E) && ((E) c0822a6).e.a() == 0) {
                            C c2 = ((E) arg.b).e;
                            if (c2.w() == FluidEvents$InstantCardModel.c) {
                                c2.getClass();
                            }
                        }
                        return false;
                    case 7:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a7 = arg.b;
                        return Boolean.valueOf((c0822a7 instanceof t) && ((t) c0822a7).e.u() > 0);
                    case 8:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a8 = arg.b;
                        if (!(c0822a8 instanceof N) || ((N) c0822a8).e.e()) {
                            z2 = false;
                        } else {
                            N n = (N) arg.b;
                            if (n.e.d() > 0 || n.e.a() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 9:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a9 = arg.b;
                        return Boolean.valueOf((c0822a9 instanceof M) && ((M) c0822a9).e.a() > 0);
                    case 10:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a10 = arg.b;
                        return Boolean.valueOf((c0822a10 instanceof z) && ((z) c0822a10).e.v() > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a11 = arg.b;
                        return Boolean.valueOf((c0822a11 instanceof C0829c) && ((C0829c) c0822a11).e.a() == 0 && ((C0829c) arg.b).e.a);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a12 = arg.b;
                        return Boolean.valueOf((c0822a12 instanceof C0830d) && ((C0830d) c0822a12).e.a() > 0 && !((C0830d) arg.b).e.g());
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a13 = arg.b;
                        return Boolean.valueOf((c0822a13 instanceof u) && !((u) c0822a13).e.e() && ((u) arg.b).e.u() == 0);
                    case 14:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a14 = arg.b;
                        return Boolean.valueOf((c0822a14 instanceof v) && ((v) c0822a14).e.a() == 0);
                    case 15:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a15 = arg.b;
                        return Boolean.valueOf((c0822a15 instanceof y) && !((y) c0822a15).e.e() && ((y) arg.b).e.a() > 0);
                    case 16:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a16 = arg.b;
                        return Boolean.valueOf((c0822a16 instanceof M) && ((M) c0822a16).e.a() > 0);
                    case 17:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a17 = arg.b;
                        return Boolean.valueOf((c0822a17 instanceof M) && ((M) c0822a17).e.a() > 0);
                    case 18:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a18 = arg.b;
                        return Boolean.valueOf((c0822a18 instanceof G) && ((G) c0822a18).e.a() > 0);
                    case 19:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a19 = arg.b;
                        return Boolean.valueOf((c0822a19 instanceof C0843q) && ((C0843q) c0822a19).e.a() == 0 && !((C0843q) arg.b).e.e());
                    case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a20 = arg.b;
                        return Boolean.valueOf((c0822a20 instanceof G) && ((G) c0822a20).e.a() == 0);
                    case 21:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a21 = arg.b;
                        return Boolean.valueOf((c0822a21 instanceof y) && !((y) c0822a21).e.e() && ((y) arg.b).e.a() == 0);
                    case 22:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a22 = arg.b;
                        return Boolean.valueOf((c0822a22 instanceof z) && ((z) c0822a22).e.v() > 0);
                    case 23:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a23 = arg.b;
                        return Boolean.valueOf((c0822a23 instanceof C0838l) && ((C0838l) c0822a23).e.u() > 0 && ((C0838l) arg.b).e.o() == 0);
                    case 24:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a24 = arg.b;
                        return Boolean.valueOf((c0822a24 instanceof t) && ((t) c0822a24).e.u() == 0);
                    case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a25 = arg.b;
                        return Boolean.valueOf((c0822a25 instanceof v) && ((v) c0822a25).e.a() == 0);
                    case 26:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a26 = arg.b;
                        return Boolean.valueOf((c0822a26 instanceof C0834h) && ((C0834h) c0822a26).e.a() == 0 && !((C0834h) arg.b).e.g());
                    case 27:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a27 = arg.b;
                        if ((c0822a27 instanceof E) && ((E) c0822a27).e.a() == 0) {
                            C c3 = ((E) arg.b).e;
                            if (c3.w() == FluidEvents$InstantCardModel.c) {
                                c3.getClass();
                            }
                        }
                        return false;
                    case 28:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a28 = arg.b;
                        if ((c0822a28 instanceof s) && ((s) c0822a28).e.u() > 0) {
                            z3 = ((s) arg.b).e.o() == 1;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a29 = arg.b;
                        return Boolean.valueOf((c0822a29 instanceof C0837k) && ((C0837k) c0822a29).e.b() && ((C0837k) arg.b).e.u() > 0);
                }
            }
        };
        Intrinsics.checkNotNullParameter(filter15, "filter");
        fVarE13.e = filter15;
        AbstractC0517rj.o("EVENT_DATA_INSTANT", fVarE13, "CAPSULE_TO_INSTANT", "sceneName");
        fVarE13.g = "CAPSULE_TO_INSTANT";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE14 = AbstractC0517rj.e(fVarE13, qVar, "INSTANT_TO_START_BY_DATA", "name");
        fVarE14.b = "INSTANT_TO_START_BY_DATA";
        Intrinsics.checkNotNullParameter("INSTANT_CARD_STATE", "source");
        fVarE14.c = "INSTANT_CARD_STATE";
        Intrinsics.checkNotNullParameter("START_STATE", "target");
        fVarE14.d = "START_STATE";
        d filter16 = new d(3);
        Intrinsics.checkNotNullParameter(filter16, "filter");
        fVarE14.e = filter16;
        AbstractC0517rj.o("EVENT_DATA_INSTANT", fVarE14, "INSTANT_TO_START", "sceneName");
        fVarE14.g = "INSTANT_TO_START";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE15 = AbstractC0517rj.e(fVarE14, qVar, "INSTANT_TO_CAPSULE_BY_DATA", "name");
        fVarE15.b = "INSTANT_TO_CAPSULE_BY_DATA";
        Intrinsics.checkNotNullParameter("INSTANT_CARD_STATE", "source");
        fVarE15.c = "INSTANT_CARD_STATE";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "target");
        fVarE15.d = "CAPSULE_STATE";
        d filter17 = new d(5);
        Intrinsics.checkNotNullParameter(filter17, "filter");
        fVarE15.e = filter17;
        AbstractC0517rj.o("EVENT_DATA_INSTANT", fVarE15, "INSTANT_TO_CAPSULE", "sceneName");
        fVarE15.g = "INSTANT_TO_CAPSULE";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE16 = AbstractC0517rj.e(fVarE15, qVar, "INSTANT_TO_CARD_BY_DATA", "name");
        fVarE16.b = "INSTANT_TO_CARD_BY_DATA";
        Intrinsics.checkNotNullParameter("INSTANT_CARD_STATE", "source");
        fVarE16.c = "INSTANT_CARD_STATE";
        Intrinsics.checkNotNullParameter("CARD_STATE", "target");
        fVarE16.d = "CARD_STATE";
        C0607up filter18 = new C0607up(21);
        Intrinsics.checkNotNullParameter(filter18, "filter");
        fVarE16.e = filter18;
        AbstractC0517rj.o("EVENT_DATA_CARDS", fVarE16, "INSTANT_TO_CARD", "sceneName");
        fVarE16.g = "INSTANT_TO_CARD";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE17 = AbstractC0517rj.e(fVarE16, qVar, "INSTANT_TO_CARD_BY_DATA", "name");
        fVarE17.b = "INSTANT_TO_CARD_BY_DATA";
        Intrinsics.checkNotNullParameter("INSTANT_CARD_STATE", "source");
        fVarE17.c = "INSTANT_CARD_STATE";
        Intrinsics.checkNotNullParameter("CARD_STATE", "target");
        fVarE17.d = "CARD_STATE";
        C0607up filter19 = new C0607up(22);
        Intrinsics.checkNotNullParameter(filter19, "filter");
        fVarE17.e = filter19;
        AbstractC0517rj.o("EVENT_DATA_INSTANT", fVarE17, "INSTANT_TO_CARD", "sceneName");
        fVarE17.g = "INSTANT_TO_CARD";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE18 = AbstractC0517rj.e(fVarE17, qVar, "INSTANT_TO_START_BY_DISPLAY_OFF", "name");
        fVarE18.b = "INSTANT_TO_START_BY_DISPLAY_OFF";
        Intrinsics.checkNotNullParameter("INSTANT_CARD_STATE", "source");
        fVarE18.c = "INSTANT_CARD_STATE";
        Intrinsics.checkNotNullParameter("START_STATE", "target");
        fVarE18.d = "START_STATE";
        final int i9 = 25;
        Function filter20 = new Function() { // from class: com.oplus.systemui.plugins.seedling.statemachine.b
            /* JADX WARN: Code duplicated, block: B:202:0x0318  */
            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:233:0x0396  */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AnimatorSceneType animatorSceneType;
                boolean z;
                boolean z2;
                boolean z3;
                r arg = (r) obj;
                switch (i9) {
                    case 0:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        boolean z4 = false;
                        if (i.e(arg, false)) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                            AnimatorStatus animatorStatus = bVar.n;
                            boolean z5 = animatorStatus == AnimatorStatus.d && ((animatorSceneType = bVar.k) == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT);
                            o.t("StateMachine", "SeedlingStateMachine", "isCardToCapsuleTogglePhase last=" + bVar.k + " status=" + animatorStatus + " -> " + z5);
                            if (z5) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(z4);
                    case 1:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a = arg.b;
                        return Boolean.valueOf((c0822a instanceof u) && !((u) c0822a).e.e() && ((u) arg.b).e.u() > 0);
                    case 2:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a2 = arg.b;
                        return Boolean.valueOf((c0822a2 instanceof v) && ((v) c0822a2).e.a() > 0);
                    case 3:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a3 = arg.b;
                        return Boolean.valueOf((c0822a3 instanceof z) && ((z) c0822a3).e.v() > 0);
                    case 4:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a4 = arg.b;
                        return Boolean.valueOf((c0822a4 instanceof M) && ((M) c0822a4).e.a() == 0);
                    case 5:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a5 = arg.b;
                        if (!(c0822a5 instanceof C0832f) || ((C0832f) c0822a5).e.a() <= 0) {
                            z = false;
                        } else {
                            InterfaceC0831e interfaceC0831e = ((C0832f) arg.b).e;
                            if (!interfaceC0831e.f() || interfaceC0831e.c() <= 0 || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 6:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a6 = arg.b;
                        if ((c0822a6 instanceof E) && ((E) c0822a6).e.a() == 0) {
                            C c2 = ((E) arg.b).e;
                            if (c2.w() == FluidEvents$InstantCardModel.c) {
                                c2.getClass();
                            }
                        }
                        return false;
                    case 7:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a7 = arg.b;
                        return Boolean.valueOf((c0822a7 instanceof t) && ((t) c0822a7).e.u() > 0);
                    case 8:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a8 = arg.b;
                        if (!(c0822a8 instanceof N) || ((N) c0822a8).e.e()) {
                            z2 = false;
                        } else {
                            N n = (N) arg.b;
                            if (n.e.d() > 0 || n.e.a() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 9:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a9 = arg.b;
                        return Boolean.valueOf((c0822a9 instanceof M) && ((M) c0822a9).e.a() > 0);
                    case 10:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a10 = arg.b;
                        return Boolean.valueOf((c0822a10 instanceof z) && ((z) c0822a10).e.v() > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a11 = arg.b;
                        return Boolean.valueOf((c0822a11 instanceof C0829c) && ((C0829c) c0822a11).e.a() == 0 && ((C0829c) arg.b).e.a);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a12 = arg.b;
                        return Boolean.valueOf((c0822a12 instanceof C0830d) && ((C0830d) c0822a12).e.a() > 0 && !((C0830d) arg.b).e.g());
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a13 = arg.b;
                        return Boolean.valueOf((c0822a13 instanceof u) && !((u) c0822a13).e.e() && ((u) arg.b).e.u() == 0);
                    case 14:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a14 = arg.b;
                        return Boolean.valueOf((c0822a14 instanceof v) && ((v) c0822a14).e.a() == 0);
                    case 15:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a15 = arg.b;
                        return Boolean.valueOf((c0822a15 instanceof y) && !((y) c0822a15).e.e() && ((y) arg.b).e.a() > 0);
                    case 16:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a16 = arg.b;
                        return Boolean.valueOf((c0822a16 instanceof M) && ((M) c0822a16).e.a() > 0);
                    case 17:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a17 = arg.b;
                        return Boolean.valueOf((c0822a17 instanceof M) && ((M) c0822a17).e.a() > 0);
                    case 18:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a18 = arg.b;
                        return Boolean.valueOf((c0822a18 instanceof G) && ((G) c0822a18).e.a() > 0);
                    case 19:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a19 = arg.b;
                        return Boolean.valueOf((c0822a19 instanceof C0843q) && ((C0843q) c0822a19).e.a() == 0 && !((C0843q) arg.b).e.e());
                    case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a20 = arg.b;
                        return Boolean.valueOf((c0822a20 instanceof G) && ((G) c0822a20).e.a() == 0);
                    case 21:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a21 = arg.b;
                        return Boolean.valueOf((c0822a21 instanceof y) && !((y) c0822a21).e.e() && ((y) arg.b).e.a() == 0);
                    case 22:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a22 = arg.b;
                        return Boolean.valueOf((c0822a22 instanceof z) && ((z) c0822a22).e.v() > 0);
                    case 23:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a23 = arg.b;
                        return Boolean.valueOf((c0822a23 instanceof C0838l) && ((C0838l) c0822a23).e.u() > 0 && ((C0838l) arg.b).e.o() == 0);
                    case 24:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a24 = arg.b;
                        return Boolean.valueOf((c0822a24 instanceof t) && ((t) c0822a24).e.u() == 0);
                    case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a25 = arg.b;
                        return Boolean.valueOf((c0822a25 instanceof v) && ((v) c0822a25).e.a() == 0);
                    case 26:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a26 = arg.b;
                        return Boolean.valueOf((c0822a26 instanceof C0834h) && ((C0834h) c0822a26).e.a() == 0 && !((C0834h) arg.b).e.g());
                    case 27:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a27 = arg.b;
                        if ((c0822a27 instanceof E) && ((E) c0822a27).e.a() == 0) {
                            C c3 = ((E) arg.b).e;
                            if (c3.w() == FluidEvents$InstantCardModel.c) {
                                c3.getClass();
                            }
                        }
                        return false;
                    case 28:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a28 = arg.b;
                        if ((c0822a28 instanceof s) && ((s) c0822a28).e.u() > 0) {
                            z3 = ((s) arg.b).e.o() == 1;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a29 = arg.b;
                        return Boolean.valueOf((c0822a29 instanceof C0837k) && ((C0837k) c0822a29).e.b() && ((C0837k) arg.b).e.u() > 0);
                }
            }
        };
        Intrinsics.checkNotNullParameter(filter20, "filter");
        fVarE18.e = filter20;
        AbstractC0517rj.o("EVENT_DISPLAY_OFF", fVarE18, "INSTANT_TO_START", "sceneName");
        fVarE18.g = "INSTANT_TO_START";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE19 = AbstractC0517rj.e(fVarE18, qVar, "INSTANT_TO_CAPSULE_BY_DISPLAY_OFF", "name");
        fVarE19.b = "INSTANT_TO_CAPSULE_BY_DISPLAY_OFF";
        Intrinsics.checkNotNullParameter("INSTANT_CARD_STATE", "source");
        fVarE19.c = "INSTANT_CARD_STATE";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "target");
        fVarE19.d = "CAPSULE_STATE";
        C0607up filter21 = new C0607up(23);
        Intrinsics.checkNotNullParameter(filter21, "filter");
        fVarE19.e = filter21;
        AbstractC0517rj.o("EVENT_DISPLAY_OFF", fVarE19, "INSTANT_TO_CAPSULE", "sceneName");
        fVarE19.g = "INSTANT_TO_CAPSULE";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE20 = AbstractC0517rj.e(fVarE19, qVar, "INSTANT_TO_START_BY_CLICK", "name");
        fVarE20.b = "INSTANT_TO_START_BY_CLICK";
        Intrinsics.checkNotNullParameter("INSTANT_CARD_STATE", "source");
        fVarE20.c = "INSTANT_CARD_STATE";
        Intrinsics.checkNotNullParameter("START_STATE", "target");
        fVarE20.d = "START_STATE";
        d filter22 = new d(1);
        Intrinsics.checkNotNullParameter(filter22, "filter");
        fVarE20.e = filter22;
        AbstractC0517rj.o("EVENT_INSTANT_CARD_CLICK", fVarE20, "INSTANT_TO_START", "sceneName");
        fVarE20.g = "INSTANT_TO_START";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE21 = AbstractC0517rj.e(fVarE20, qVar, "INSTANT_TO_CAPSULE_BY_CLICK", "name");
        fVarE21.b = "INSTANT_TO_CAPSULE_BY_CLICK";
        Intrinsics.checkNotNullParameter("INSTANT_CARD_STATE", "source");
        fVarE21.c = "INSTANT_CARD_STATE";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "target");
        fVarE21.d = "CAPSULE_STATE";
        C0607up filter23 = new C0607up(14);
        Intrinsics.checkNotNullParameter(filter23, "filter");
        fVarE21.e = filter23;
        AbstractC0517rj.o("EVENT_INSTANT_CARD_CLICK", fVarE21, "INSTANT_TO_CAPSULE", "sceneName");
        fVarE21.g = "INSTANT_TO_CAPSULE";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE22 = AbstractC0517rj.e(fVarE21, qVar, "INSTANT_TO_START_BY_NOTIFICATION", "name");
        fVarE22.b = "INSTANT_TO_START_BY_NOTIFICATION";
        Intrinsics.checkNotNullParameter("INSTANT_CARD_STATE", "source");
        fVarE22.c = "INSTANT_CARD_STATE";
        Intrinsics.checkNotNullParameter("START_STATE", "target");
        fVarE22.d = "START_STATE";
        final int i10 = 20;
        Function filter24 = new Function() { // from class: com.oplus.systemui.plugins.seedling.statemachine.b
            /* JADX WARN: Code duplicated, block: B:202:0x0318  */
            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:233:0x0396  */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AnimatorSceneType animatorSceneType;
                boolean z;
                boolean z2;
                boolean z3;
                r arg = (r) obj;
                switch (i10) {
                    case 0:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        boolean z4 = false;
                        if (i.e(arg, false)) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                            AnimatorStatus animatorStatus = bVar.n;
                            boolean z5 = animatorStatus == AnimatorStatus.d && ((animatorSceneType = bVar.k) == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT);
                            o.t("StateMachine", "SeedlingStateMachine", "isCardToCapsuleTogglePhase last=" + bVar.k + " status=" + animatorStatus + " -> " + z5);
                            if (z5) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(z4);
                    case 1:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a = arg.b;
                        return Boolean.valueOf((c0822a instanceof u) && !((u) c0822a).e.e() && ((u) arg.b).e.u() > 0);
                    case 2:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a2 = arg.b;
                        return Boolean.valueOf((c0822a2 instanceof v) && ((v) c0822a2).e.a() > 0);
                    case 3:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a3 = arg.b;
                        return Boolean.valueOf((c0822a3 instanceof z) && ((z) c0822a3).e.v() > 0);
                    case 4:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a4 = arg.b;
                        return Boolean.valueOf((c0822a4 instanceof M) && ((M) c0822a4).e.a() == 0);
                    case 5:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a5 = arg.b;
                        if (!(c0822a5 instanceof C0832f) || ((C0832f) c0822a5).e.a() <= 0) {
                            z = false;
                        } else {
                            InterfaceC0831e interfaceC0831e = ((C0832f) arg.b).e;
                            if (!interfaceC0831e.f() || interfaceC0831e.c() <= 0 || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 6:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a6 = arg.b;
                        if ((c0822a6 instanceof E) && ((E) c0822a6).e.a() == 0) {
                            C c2 = ((E) arg.b).e;
                            if (c2.w() == FluidEvents$InstantCardModel.c) {
                                c2.getClass();
                            }
                        }
                        return false;
                    case 7:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a7 = arg.b;
                        return Boolean.valueOf((c0822a7 instanceof t) && ((t) c0822a7).e.u() > 0);
                    case 8:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a8 = arg.b;
                        if (!(c0822a8 instanceof N) || ((N) c0822a8).e.e()) {
                            z2 = false;
                        } else {
                            N n = (N) arg.b;
                            if (n.e.d() > 0 || n.e.a() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 9:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a9 = arg.b;
                        return Boolean.valueOf((c0822a9 instanceof M) && ((M) c0822a9).e.a() > 0);
                    case 10:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a10 = arg.b;
                        return Boolean.valueOf((c0822a10 instanceof z) && ((z) c0822a10).e.v() > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a11 = arg.b;
                        return Boolean.valueOf((c0822a11 instanceof C0829c) && ((C0829c) c0822a11).e.a() == 0 && ((C0829c) arg.b).e.a);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a12 = arg.b;
                        return Boolean.valueOf((c0822a12 instanceof C0830d) && ((C0830d) c0822a12).e.a() > 0 && !((C0830d) arg.b).e.g());
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a13 = arg.b;
                        return Boolean.valueOf((c0822a13 instanceof u) && !((u) c0822a13).e.e() && ((u) arg.b).e.u() == 0);
                    case 14:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a14 = arg.b;
                        return Boolean.valueOf((c0822a14 instanceof v) && ((v) c0822a14).e.a() == 0);
                    case 15:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a15 = arg.b;
                        return Boolean.valueOf((c0822a15 instanceof y) && !((y) c0822a15).e.e() && ((y) arg.b).e.a() > 0);
                    case 16:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a16 = arg.b;
                        return Boolean.valueOf((c0822a16 instanceof M) && ((M) c0822a16).e.a() > 0);
                    case 17:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a17 = arg.b;
                        return Boolean.valueOf((c0822a17 instanceof M) && ((M) c0822a17).e.a() > 0);
                    case 18:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a18 = arg.b;
                        return Boolean.valueOf((c0822a18 instanceof G) && ((G) c0822a18).e.a() > 0);
                    case 19:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a19 = arg.b;
                        return Boolean.valueOf((c0822a19 instanceof C0843q) && ((C0843q) c0822a19).e.a() == 0 && !((C0843q) arg.b).e.e());
                    case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a20 = arg.b;
                        return Boolean.valueOf((c0822a20 instanceof G) && ((G) c0822a20).e.a() == 0);
                    case 21:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a21 = arg.b;
                        return Boolean.valueOf((c0822a21 instanceof y) && !((y) c0822a21).e.e() && ((y) arg.b).e.a() == 0);
                    case 22:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a22 = arg.b;
                        return Boolean.valueOf((c0822a22 instanceof z) && ((z) c0822a22).e.v() > 0);
                    case 23:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a23 = arg.b;
                        return Boolean.valueOf((c0822a23 instanceof C0838l) && ((C0838l) c0822a23).e.u() > 0 && ((C0838l) arg.b).e.o() == 0);
                    case 24:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a24 = arg.b;
                        return Boolean.valueOf((c0822a24 instanceof t) && ((t) c0822a24).e.u() == 0);
                    case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a25 = arg.b;
                        return Boolean.valueOf((c0822a25 instanceof v) && ((v) c0822a25).e.a() == 0);
                    case 26:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a26 = arg.b;
                        return Boolean.valueOf((c0822a26 instanceof C0834h) && ((C0834h) c0822a26).e.a() == 0 && !((C0834h) arg.b).e.g());
                    case 27:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a27 = arg.b;
                        if ((c0822a27 instanceof E) && ((E) c0822a27).e.a() == 0) {
                            C c3 = ((E) arg.b).e;
                            if (c3.w() == FluidEvents$InstantCardModel.c) {
                                c3.getClass();
                            }
                        }
                        return false;
                    case 28:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a28 = arg.b;
                        if ((c0822a28 instanceof s) && ((s) c0822a28).e.u() > 0) {
                            z3 = ((s) arg.b).e.o() == 1;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a29 = arg.b;
                        return Boolean.valueOf((c0822a29 instanceof C0837k) && ((C0837k) c0822a29).e.b() && ((C0837k) arg.b).e.u() > 0);
                }
            }
        };
        Intrinsics.checkNotNullParameter(filter24, "filter");
        fVarE22.e = filter24;
        AbstractC0517rj.o("EVENT_INSTANT_CARD_NOTIFICATION_ON", fVarE22, "INSTANT_TO_START", "sceneName");
        fVarE22.g = "INSTANT_TO_START";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE23 = AbstractC0517rj.e(fVarE22, qVar, "INSTANT_TO_CAPSULE_BY_NOTIFICATION", "name");
        fVarE23.b = "INSTANT_TO_CAPSULE_BY_NOTIFICATION";
        Intrinsics.checkNotNullParameter("INSTANT_CARD_STATE", "source");
        fVarE23.c = "INSTANT_CARD_STATE";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "target");
        fVarE23.d = "CAPSULE_STATE";
        final int i11 = 18;
        Function filter25 = new Function() { // from class: com.oplus.systemui.plugins.seedling.statemachine.b
            /* JADX WARN: Code duplicated, block: B:202:0x0318  */
            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:233:0x0396  */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AnimatorSceneType animatorSceneType;
                boolean z;
                boolean z2;
                boolean z3;
                r arg = (r) obj;
                switch (i11) {
                    case 0:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        boolean z4 = false;
                        if (i.e(arg, false)) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                            AnimatorStatus animatorStatus = bVar.n;
                            boolean z5 = animatorStatus == AnimatorStatus.d && ((animatorSceneType = bVar.k) == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT);
                            o.t("StateMachine", "SeedlingStateMachine", "isCardToCapsuleTogglePhase last=" + bVar.k + " status=" + animatorStatus + " -> " + z5);
                            if (z5) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(z4);
                    case 1:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a = arg.b;
                        return Boolean.valueOf((c0822a instanceof u) && !((u) c0822a).e.e() && ((u) arg.b).e.u() > 0);
                    case 2:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a2 = arg.b;
                        return Boolean.valueOf((c0822a2 instanceof v) && ((v) c0822a2).e.a() > 0);
                    case 3:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a3 = arg.b;
                        return Boolean.valueOf((c0822a3 instanceof z) && ((z) c0822a3).e.v() > 0);
                    case 4:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a4 = arg.b;
                        return Boolean.valueOf((c0822a4 instanceof M) && ((M) c0822a4).e.a() == 0);
                    case 5:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a5 = arg.b;
                        if (!(c0822a5 instanceof C0832f) || ((C0832f) c0822a5).e.a() <= 0) {
                            z = false;
                        } else {
                            InterfaceC0831e interfaceC0831e = ((C0832f) arg.b).e;
                            if (!interfaceC0831e.f() || interfaceC0831e.c() <= 0 || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 6:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a6 = arg.b;
                        if ((c0822a6 instanceof E) && ((E) c0822a6).e.a() == 0) {
                            C c2 = ((E) arg.b).e;
                            if (c2.w() == FluidEvents$InstantCardModel.c) {
                                c2.getClass();
                            }
                        }
                        return false;
                    case 7:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a7 = arg.b;
                        return Boolean.valueOf((c0822a7 instanceof t) && ((t) c0822a7).e.u() > 0);
                    case 8:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a8 = arg.b;
                        if (!(c0822a8 instanceof N) || ((N) c0822a8).e.e()) {
                            z2 = false;
                        } else {
                            N n = (N) arg.b;
                            if (n.e.d() > 0 || n.e.a() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 9:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a9 = arg.b;
                        return Boolean.valueOf((c0822a9 instanceof M) && ((M) c0822a9).e.a() > 0);
                    case 10:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a10 = arg.b;
                        return Boolean.valueOf((c0822a10 instanceof z) && ((z) c0822a10).e.v() > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a11 = arg.b;
                        return Boolean.valueOf((c0822a11 instanceof C0829c) && ((C0829c) c0822a11).e.a() == 0 && ((C0829c) arg.b).e.a);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a12 = arg.b;
                        return Boolean.valueOf((c0822a12 instanceof C0830d) && ((C0830d) c0822a12).e.a() > 0 && !((C0830d) arg.b).e.g());
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a13 = arg.b;
                        return Boolean.valueOf((c0822a13 instanceof u) && !((u) c0822a13).e.e() && ((u) arg.b).e.u() == 0);
                    case 14:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a14 = arg.b;
                        return Boolean.valueOf((c0822a14 instanceof v) && ((v) c0822a14).e.a() == 0);
                    case 15:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a15 = arg.b;
                        return Boolean.valueOf((c0822a15 instanceof y) && !((y) c0822a15).e.e() && ((y) arg.b).e.a() > 0);
                    case 16:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a16 = arg.b;
                        return Boolean.valueOf((c0822a16 instanceof M) && ((M) c0822a16).e.a() > 0);
                    case 17:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a17 = arg.b;
                        return Boolean.valueOf((c0822a17 instanceof M) && ((M) c0822a17).e.a() > 0);
                    case 18:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a18 = arg.b;
                        return Boolean.valueOf((c0822a18 instanceof G) && ((G) c0822a18).e.a() > 0);
                    case 19:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a19 = arg.b;
                        return Boolean.valueOf((c0822a19 instanceof C0843q) && ((C0843q) c0822a19).e.a() == 0 && !((C0843q) arg.b).e.e());
                    case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a20 = arg.b;
                        return Boolean.valueOf((c0822a20 instanceof G) && ((G) c0822a20).e.a() == 0);
                    case 21:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a21 = arg.b;
                        return Boolean.valueOf((c0822a21 instanceof y) && !((y) c0822a21).e.e() && ((y) arg.b).e.a() == 0);
                    case 22:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a22 = arg.b;
                        return Boolean.valueOf((c0822a22 instanceof z) && ((z) c0822a22).e.v() > 0);
                    case 23:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a23 = arg.b;
                        return Boolean.valueOf((c0822a23 instanceof C0838l) && ((C0838l) c0822a23).e.u() > 0 && ((C0838l) arg.b).e.o() == 0);
                    case 24:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a24 = arg.b;
                        return Boolean.valueOf((c0822a24 instanceof t) && ((t) c0822a24).e.u() == 0);
                    case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a25 = arg.b;
                        return Boolean.valueOf((c0822a25 instanceof v) && ((v) c0822a25).e.a() == 0);
                    case 26:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a26 = arg.b;
                        return Boolean.valueOf((c0822a26 instanceof C0834h) && ((C0834h) c0822a26).e.a() == 0 && !((C0834h) arg.b).e.g());
                    case 27:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a27 = arg.b;
                        if ((c0822a27 instanceof E) && ((E) c0822a27).e.a() == 0) {
                            C c3 = ((E) arg.b).e;
                            if (c3.w() == FluidEvents$InstantCardModel.c) {
                                c3.getClass();
                            }
                        }
                        return false;
                    case 28:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a28 = arg.b;
                        if ((c0822a28 instanceof s) && ((s) c0822a28).e.u() > 0) {
                            z3 = ((s) arg.b).e.o() == 1;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a29 = arg.b;
                        return Boolean.valueOf((c0822a29 instanceof C0837k) && ((C0837k) c0822a29).e.b() && ((C0837k) arg.b).e.u() > 0);
                }
            }
        };
        Intrinsics.checkNotNullParameter(filter25, "filter");
        fVarE23.e = filter25;
        AbstractC0517rj.o("EVENT_INSTANT_CARD_NOTIFICATION_ON", fVarE23, "INSTANT_TO_CAPSULE", "sceneName");
        fVarE23.g = "INSTANT_TO_CAPSULE";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE24 = AbstractC0517rj.e(fVarE23, qVar, "INSTANT_TO_START_BY_KEYGUARD_ON", "name");
        fVarE24.b = "INSTANT_TO_START_BY_KEYGUARD_ON";
        Intrinsics.checkNotNullParameter("INSTANT_CARD_STATE", "source");
        fVarE24.c = "INSTANT_CARD_STATE";
        Intrinsics.checkNotNullParameter("START_STATE", "target");
        fVarE24.d = "START_STATE";
        final int i12 = 4;
        Function filter26 = new Function() { // from class: com.oplus.systemui.plugins.seedling.statemachine.b
            /* JADX WARN: Code duplicated, block: B:202:0x0318  */
            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:233:0x0396  */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AnimatorSceneType animatorSceneType;
                boolean z;
                boolean z2;
                boolean z3;
                r arg = (r) obj;
                switch (i12) {
                    case 0:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        boolean z4 = false;
                        if (i.e(arg, false)) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                            AnimatorStatus animatorStatus = bVar.n;
                            boolean z5 = animatorStatus == AnimatorStatus.d && ((animatorSceneType = bVar.k) == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT);
                            o.t("StateMachine", "SeedlingStateMachine", "isCardToCapsuleTogglePhase last=" + bVar.k + " status=" + animatorStatus + " -> " + z5);
                            if (z5) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(z4);
                    case 1:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a = arg.b;
                        return Boolean.valueOf((c0822a instanceof u) && !((u) c0822a).e.e() && ((u) arg.b).e.u() > 0);
                    case 2:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a2 = arg.b;
                        return Boolean.valueOf((c0822a2 instanceof v) && ((v) c0822a2).e.a() > 0);
                    case 3:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a3 = arg.b;
                        return Boolean.valueOf((c0822a3 instanceof z) && ((z) c0822a3).e.v() > 0);
                    case 4:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a4 = arg.b;
                        return Boolean.valueOf((c0822a4 instanceof M) && ((M) c0822a4).e.a() == 0);
                    case 5:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a5 = arg.b;
                        if (!(c0822a5 instanceof C0832f) || ((C0832f) c0822a5).e.a() <= 0) {
                            z = false;
                        } else {
                            InterfaceC0831e interfaceC0831e = ((C0832f) arg.b).e;
                            if (!interfaceC0831e.f() || interfaceC0831e.c() <= 0 || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 6:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a6 = arg.b;
                        if ((c0822a6 instanceof E) && ((E) c0822a6).e.a() == 0) {
                            C c2 = ((E) arg.b).e;
                            if (c2.w() == FluidEvents$InstantCardModel.c) {
                                c2.getClass();
                            }
                        }
                        return false;
                    case 7:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a7 = arg.b;
                        return Boolean.valueOf((c0822a7 instanceof t) && ((t) c0822a7).e.u() > 0);
                    case 8:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a8 = arg.b;
                        if (!(c0822a8 instanceof N) || ((N) c0822a8).e.e()) {
                            z2 = false;
                        } else {
                            N n = (N) arg.b;
                            if (n.e.d() > 0 || n.e.a() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 9:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a9 = arg.b;
                        return Boolean.valueOf((c0822a9 instanceof M) && ((M) c0822a9).e.a() > 0);
                    case 10:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a10 = arg.b;
                        return Boolean.valueOf((c0822a10 instanceof z) && ((z) c0822a10).e.v() > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a11 = arg.b;
                        return Boolean.valueOf((c0822a11 instanceof C0829c) && ((C0829c) c0822a11).e.a() == 0 && ((C0829c) arg.b).e.a);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a12 = arg.b;
                        return Boolean.valueOf((c0822a12 instanceof C0830d) && ((C0830d) c0822a12).e.a() > 0 && !((C0830d) arg.b).e.g());
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a13 = arg.b;
                        return Boolean.valueOf((c0822a13 instanceof u) && !((u) c0822a13).e.e() && ((u) arg.b).e.u() == 0);
                    case 14:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a14 = arg.b;
                        return Boolean.valueOf((c0822a14 instanceof v) && ((v) c0822a14).e.a() == 0);
                    case 15:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a15 = arg.b;
                        return Boolean.valueOf((c0822a15 instanceof y) && !((y) c0822a15).e.e() && ((y) arg.b).e.a() > 0);
                    case 16:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a16 = arg.b;
                        return Boolean.valueOf((c0822a16 instanceof M) && ((M) c0822a16).e.a() > 0);
                    case 17:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a17 = arg.b;
                        return Boolean.valueOf((c0822a17 instanceof M) && ((M) c0822a17).e.a() > 0);
                    case 18:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a18 = arg.b;
                        return Boolean.valueOf((c0822a18 instanceof G) && ((G) c0822a18).e.a() > 0);
                    case 19:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a19 = arg.b;
                        return Boolean.valueOf((c0822a19 instanceof C0843q) && ((C0843q) c0822a19).e.a() == 0 && !((C0843q) arg.b).e.e());
                    case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a20 = arg.b;
                        return Boolean.valueOf((c0822a20 instanceof G) && ((G) c0822a20).e.a() == 0);
                    case 21:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a21 = arg.b;
                        return Boolean.valueOf((c0822a21 instanceof y) && !((y) c0822a21).e.e() && ((y) arg.b).e.a() == 0);
                    case 22:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a22 = arg.b;
                        return Boolean.valueOf((c0822a22 instanceof z) && ((z) c0822a22).e.v() > 0);
                    case 23:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a23 = arg.b;
                        return Boolean.valueOf((c0822a23 instanceof C0838l) && ((C0838l) c0822a23).e.u() > 0 && ((C0838l) arg.b).e.o() == 0);
                    case 24:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a24 = arg.b;
                        return Boolean.valueOf((c0822a24 instanceof t) && ((t) c0822a24).e.u() == 0);
                    case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a25 = arg.b;
                        return Boolean.valueOf((c0822a25 instanceof v) && ((v) c0822a25).e.a() == 0);
                    case 26:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a26 = arg.b;
                        return Boolean.valueOf((c0822a26 instanceof C0834h) && ((C0834h) c0822a26).e.a() == 0 && !((C0834h) arg.b).e.g());
                    case 27:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a27 = arg.b;
                        if ((c0822a27 instanceof E) && ((E) c0822a27).e.a() == 0) {
                            C c3 = ((E) arg.b).e;
                            if (c3.w() == FluidEvents$InstantCardModel.c) {
                                c3.getClass();
                            }
                        }
                        return false;
                    case 28:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a28 = arg.b;
                        if ((c0822a28 instanceof s) && ((s) c0822a28).e.u() > 0) {
                            z3 = ((s) arg.b).e.o() == 1;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a29 = arg.b;
                        return Boolean.valueOf((c0822a29 instanceof C0837k) && ((C0837k) c0822a29).e.b() && ((C0837k) arg.b).e.u() > 0);
                }
            }
        };
        Intrinsics.checkNotNullParameter(filter26, "filter");
        fVarE24.e = filter26;
        AbstractC0517rj.o("EVENT_KEYGUARD_ON", fVarE24, "INSTANT_TO_START", "sceneName");
        fVarE24.g = "INSTANT_TO_START";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE25 = AbstractC0517rj.e(fVarE24, qVar, "INSTANT_TO_CAPSULE_BY_KEYGUARD_ON", "name");
        fVarE25.b = "INSTANT_TO_CAPSULE_BY_KEYGUARD_ON";
        Intrinsics.checkNotNullParameter("INSTANT_CARD_STATE", "source");
        fVarE25.c = "INSTANT_CARD_STATE";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "target");
        fVarE25.d = "CAPSULE_STATE";
        final int i13 = 17;
        Function filter27 = new Function() { // from class: com.oplus.systemui.plugins.seedling.statemachine.b
            /* JADX WARN: Code duplicated, block: B:202:0x0318  */
            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:233:0x0396  */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AnimatorSceneType animatorSceneType;
                boolean z;
                boolean z2;
                boolean z3;
                r arg = (r) obj;
                switch (i13) {
                    case 0:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        boolean z4 = false;
                        if (i.e(arg, false)) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                            AnimatorStatus animatorStatus = bVar.n;
                            boolean z5 = animatorStatus == AnimatorStatus.d && ((animatorSceneType = bVar.k) == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT);
                            o.t("StateMachine", "SeedlingStateMachine", "isCardToCapsuleTogglePhase last=" + bVar.k + " status=" + animatorStatus + " -> " + z5);
                            if (z5) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(z4);
                    case 1:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a = arg.b;
                        return Boolean.valueOf((c0822a instanceof u) && !((u) c0822a).e.e() && ((u) arg.b).e.u() > 0);
                    case 2:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a2 = arg.b;
                        return Boolean.valueOf((c0822a2 instanceof v) && ((v) c0822a2).e.a() > 0);
                    case 3:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a3 = arg.b;
                        return Boolean.valueOf((c0822a3 instanceof z) && ((z) c0822a3).e.v() > 0);
                    case 4:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a4 = arg.b;
                        return Boolean.valueOf((c0822a4 instanceof M) && ((M) c0822a4).e.a() == 0);
                    case 5:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a5 = arg.b;
                        if (!(c0822a5 instanceof C0832f) || ((C0832f) c0822a5).e.a() <= 0) {
                            z = false;
                        } else {
                            InterfaceC0831e interfaceC0831e = ((C0832f) arg.b).e;
                            if (!interfaceC0831e.f() || interfaceC0831e.c() <= 0 || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 6:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a6 = arg.b;
                        if ((c0822a6 instanceof E) && ((E) c0822a6).e.a() == 0) {
                            C c2 = ((E) arg.b).e;
                            if (c2.w() == FluidEvents$InstantCardModel.c) {
                                c2.getClass();
                            }
                        }
                        return false;
                    case 7:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a7 = arg.b;
                        return Boolean.valueOf((c0822a7 instanceof t) && ((t) c0822a7).e.u() > 0);
                    case 8:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a8 = arg.b;
                        if (!(c0822a8 instanceof N) || ((N) c0822a8).e.e()) {
                            z2 = false;
                        } else {
                            N n = (N) arg.b;
                            if (n.e.d() > 0 || n.e.a() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 9:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a9 = arg.b;
                        return Boolean.valueOf((c0822a9 instanceof M) && ((M) c0822a9).e.a() > 0);
                    case 10:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a10 = arg.b;
                        return Boolean.valueOf((c0822a10 instanceof z) && ((z) c0822a10).e.v() > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a11 = arg.b;
                        return Boolean.valueOf((c0822a11 instanceof C0829c) && ((C0829c) c0822a11).e.a() == 0 && ((C0829c) arg.b).e.a);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a12 = arg.b;
                        return Boolean.valueOf((c0822a12 instanceof C0830d) && ((C0830d) c0822a12).e.a() > 0 && !((C0830d) arg.b).e.g());
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a13 = arg.b;
                        return Boolean.valueOf((c0822a13 instanceof u) && !((u) c0822a13).e.e() && ((u) arg.b).e.u() == 0);
                    case 14:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a14 = arg.b;
                        return Boolean.valueOf((c0822a14 instanceof v) && ((v) c0822a14).e.a() == 0);
                    case 15:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a15 = arg.b;
                        return Boolean.valueOf((c0822a15 instanceof y) && !((y) c0822a15).e.e() && ((y) arg.b).e.a() > 0);
                    case 16:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a16 = arg.b;
                        return Boolean.valueOf((c0822a16 instanceof M) && ((M) c0822a16).e.a() > 0);
                    case 17:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a17 = arg.b;
                        return Boolean.valueOf((c0822a17 instanceof M) && ((M) c0822a17).e.a() > 0);
                    case 18:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a18 = arg.b;
                        return Boolean.valueOf((c0822a18 instanceof G) && ((G) c0822a18).e.a() > 0);
                    case 19:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a19 = arg.b;
                        return Boolean.valueOf((c0822a19 instanceof C0843q) && ((C0843q) c0822a19).e.a() == 0 && !((C0843q) arg.b).e.e());
                    case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a20 = arg.b;
                        return Boolean.valueOf((c0822a20 instanceof G) && ((G) c0822a20).e.a() == 0);
                    case 21:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a21 = arg.b;
                        return Boolean.valueOf((c0822a21 instanceof y) && !((y) c0822a21).e.e() && ((y) arg.b).e.a() == 0);
                    case 22:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a22 = arg.b;
                        return Boolean.valueOf((c0822a22 instanceof z) && ((z) c0822a22).e.v() > 0);
                    case 23:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a23 = arg.b;
                        return Boolean.valueOf((c0822a23 instanceof C0838l) && ((C0838l) c0822a23).e.u() > 0 && ((C0838l) arg.b).e.o() == 0);
                    case 24:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a24 = arg.b;
                        return Boolean.valueOf((c0822a24 instanceof t) && ((t) c0822a24).e.u() == 0);
                    case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a25 = arg.b;
                        return Boolean.valueOf((c0822a25 instanceof v) && ((v) c0822a25).e.a() == 0);
                    case 26:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a26 = arg.b;
                        return Boolean.valueOf((c0822a26 instanceof C0834h) && ((C0834h) c0822a26).e.a() == 0 && !((C0834h) arg.b).e.g());
                    case 27:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a27 = arg.b;
                        if ((c0822a27 instanceof E) && ((E) c0822a27).e.a() == 0) {
                            C c3 = ((E) arg.b).e;
                            if (c3.w() == FluidEvents$InstantCardModel.c) {
                                c3.getClass();
                            }
                        }
                        return false;
                    case 28:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a28 = arg.b;
                        if ((c0822a28 instanceof s) && ((s) c0822a28).e.u() > 0) {
                            z3 = ((s) arg.b).e.o() == 1;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a29 = arg.b;
                        return Boolean.valueOf((c0822a29 instanceof C0837k) && ((C0837k) c0822a29).e.b() && ((C0837k) arg.b).e.u() > 0);
                }
            }
        };
        Intrinsics.checkNotNullParameter(filter27, "filter");
        fVarE25.e = filter27;
        AbstractC0517rj.o("EVENT_KEYGUARD_ON", fVarE25, "INSTANT_TO_CAPSULE", "sceneName");
        fVarE25.g = "INSTANT_TO_CAPSULE";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE26 = AbstractC0517rj.e(fVarE25, qVar, "INSTANT_TO_START_BY_TOP_SWIPE", "name");
        fVarE26.b = "INSTANT_TO_START_BY_TOP_SWIPE";
        Intrinsics.checkNotNullParameter("INSTANT_CARD_STATE", "source");
        fVarE26.c = "INSTANT_CARD_STATE";
        Intrinsics.checkNotNullParameter("START_STATE", "target");
        fVarE26.d = "START_STATE";
        C0607up filter28 = new C0607up(13);
        Intrinsics.checkNotNullParameter(filter28, "filter");
        fVarE26.e = filter28;
        AbstractC0517rj.o("EVENT_INSTANT_CARD_TOP_SWIPE", fVarE26, "INSTANT_TO_START", "sceneName");
        fVarE26.g = "INSTANT_TO_START";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE27 = AbstractC0517rj.e(fVarE26, qVar, "INSTANT_TO_CAPSULE_BY_TOP_SWIPE", "name");
        fVarE27.b = "INSTANT_TO_CAPSULE_BY_TOP_SWIPE";
        Intrinsics.checkNotNullParameter("INSTANT_CARD_STATE", "source");
        fVarE27.c = "INSTANT_CARD_STATE";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "target");
        fVarE27.d = "CAPSULE_STATE";
        C0607up filter29 = new C0607up(25);
        Intrinsics.checkNotNullParameter(filter29, "filter");
        fVarE27.e = filter29;
        AbstractC0517rj.o("EVENT_INSTANT_CARD_TOP_SWIPE", fVarE27, "INSTANT_TO_CAPSULE", "sceneName");
        fVarE27.g = "INSTANT_TO_CAPSULE";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE28 = AbstractC0517rj.e(fVarE27, qVar, "INSTANT_TO_START_BY_NAVIGATION_BAR", "name");
        fVarE28.b = "INSTANT_TO_START_BY_NAVIGATION_BAR";
        Intrinsics.checkNotNullParameter("INSTANT_CARD_STATE", "source");
        fVarE28.c = "INSTANT_CARD_STATE";
        Intrinsics.checkNotNullParameter("START_STATE", "target");
        fVarE28.d = "START_STATE";
        final int i14 = 6;
        Function filter30 = new Function() { // from class: com.oplus.systemui.plugins.seedling.statemachine.b
            /* JADX WARN: Code duplicated, block: B:202:0x0318  */
            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:233:0x0396  */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AnimatorSceneType animatorSceneType;
                boolean z;
                boolean z2;
                boolean z3;
                r arg = (r) obj;
                switch (i14) {
                    case 0:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        boolean z4 = false;
                        if (i.e(arg, false)) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                            AnimatorStatus animatorStatus = bVar.n;
                            boolean z5 = animatorStatus == AnimatorStatus.d && ((animatorSceneType = bVar.k) == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT);
                            o.t("StateMachine", "SeedlingStateMachine", "isCardToCapsuleTogglePhase last=" + bVar.k + " status=" + animatorStatus + " -> " + z5);
                            if (z5) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(z4);
                    case 1:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a = arg.b;
                        return Boolean.valueOf((c0822a instanceof u) && !((u) c0822a).e.e() && ((u) arg.b).e.u() > 0);
                    case 2:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a2 = arg.b;
                        return Boolean.valueOf((c0822a2 instanceof v) && ((v) c0822a2).e.a() > 0);
                    case 3:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a3 = arg.b;
                        return Boolean.valueOf((c0822a3 instanceof z) && ((z) c0822a3).e.v() > 0);
                    case 4:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a4 = arg.b;
                        return Boolean.valueOf((c0822a4 instanceof M) && ((M) c0822a4).e.a() == 0);
                    case 5:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a5 = arg.b;
                        if (!(c0822a5 instanceof C0832f) || ((C0832f) c0822a5).e.a() <= 0) {
                            z = false;
                        } else {
                            InterfaceC0831e interfaceC0831e = ((C0832f) arg.b).e;
                            if (!interfaceC0831e.f() || interfaceC0831e.c() <= 0 || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 6:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a6 = arg.b;
                        if ((c0822a6 instanceof E) && ((E) c0822a6).e.a() == 0) {
                            C c2 = ((E) arg.b).e;
                            if (c2.w() == FluidEvents$InstantCardModel.c) {
                                c2.getClass();
                            }
                        }
                        return false;
                    case 7:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a7 = arg.b;
                        return Boolean.valueOf((c0822a7 instanceof t) && ((t) c0822a7).e.u() > 0);
                    case 8:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a8 = arg.b;
                        if (!(c0822a8 instanceof N) || ((N) c0822a8).e.e()) {
                            z2 = false;
                        } else {
                            N n = (N) arg.b;
                            if (n.e.d() > 0 || n.e.a() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 9:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a9 = arg.b;
                        return Boolean.valueOf((c0822a9 instanceof M) && ((M) c0822a9).e.a() > 0);
                    case 10:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a10 = arg.b;
                        return Boolean.valueOf((c0822a10 instanceof z) && ((z) c0822a10).e.v() > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a11 = arg.b;
                        return Boolean.valueOf((c0822a11 instanceof C0829c) && ((C0829c) c0822a11).e.a() == 0 && ((C0829c) arg.b).e.a);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a12 = arg.b;
                        return Boolean.valueOf((c0822a12 instanceof C0830d) && ((C0830d) c0822a12).e.a() > 0 && !((C0830d) arg.b).e.g());
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a13 = arg.b;
                        return Boolean.valueOf((c0822a13 instanceof u) && !((u) c0822a13).e.e() && ((u) arg.b).e.u() == 0);
                    case 14:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a14 = arg.b;
                        return Boolean.valueOf((c0822a14 instanceof v) && ((v) c0822a14).e.a() == 0);
                    case 15:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a15 = arg.b;
                        return Boolean.valueOf((c0822a15 instanceof y) && !((y) c0822a15).e.e() && ((y) arg.b).e.a() > 0);
                    case 16:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a16 = arg.b;
                        return Boolean.valueOf((c0822a16 instanceof M) && ((M) c0822a16).e.a() > 0);
                    case 17:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a17 = arg.b;
                        return Boolean.valueOf((c0822a17 instanceof M) && ((M) c0822a17).e.a() > 0);
                    case 18:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a18 = arg.b;
                        return Boolean.valueOf((c0822a18 instanceof G) && ((G) c0822a18).e.a() > 0);
                    case 19:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a19 = arg.b;
                        return Boolean.valueOf((c0822a19 instanceof C0843q) && ((C0843q) c0822a19).e.a() == 0 && !((C0843q) arg.b).e.e());
                    case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a20 = arg.b;
                        return Boolean.valueOf((c0822a20 instanceof G) && ((G) c0822a20).e.a() == 0);
                    case 21:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a21 = arg.b;
                        return Boolean.valueOf((c0822a21 instanceof y) && !((y) c0822a21).e.e() && ((y) arg.b).e.a() == 0);
                    case 22:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a22 = arg.b;
                        return Boolean.valueOf((c0822a22 instanceof z) && ((z) c0822a22).e.v() > 0);
                    case 23:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a23 = arg.b;
                        return Boolean.valueOf((c0822a23 instanceof C0838l) && ((C0838l) c0822a23).e.u() > 0 && ((C0838l) arg.b).e.o() == 0);
                    case 24:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a24 = arg.b;
                        return Boolean.valueOf((c0822a24 instanceof t) && ((t) c0822a24).e.u() == 0);
                    case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a25 = arg.b;
                        return Boolean.valueOf((c0822a25 instanceof v) && ((v) c0822a25).e.a() == 0);
                    case 26:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a26 = arg.b;
                        return Boolean.valueOf((c0822a26 instanceof C0834h) && ((C0834h) c0822a26).e.a() == 0 && !((C0834h) arg.b).e.g());
                    case 27:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a27 = arg.b;
                        if ((c0822a27 instanceof E) && ((E) c0822a27).e.a() == 0) {
                            C c3 = ((E) arg.b).e;
                            if (c3.w() == FluidEvents$InstantCardModel.c) {
                                c3.getClass();
                            }
                        }
                        return false;
                    case 28:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a28 = arg.b;
                        if ((c0822a28 instanceof s) && ((s) c0822a28).e.u() > 0) {
                            z3 = ((s) arg.b).e.o() == 1;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a29 = arg.b;
                        return Boolean.valueOf((c0822a29 instanceof C0837k) && ((C0837k) c0822a29).e.b() && ((C0837k) arg.b).e.u() > 0);
                }
            }
        };
        Intrinsics.checkNotNullParameter(filter30, "filter");
        fVarE28.e = filter30;
        AbstractC0517rj.o("EVENT_INSTANT_NAVIGATION_BAR", fVarE28, "INSTANT_TO_START", "sceneName");
        fVarE28.g = "INSTANT_TO_START";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE29 = AbstractC0517rj.e(fVarE28, qVar, "INSTANT_TO_CAPSULE_BY_NAVIGATION_BAR", "name");
        fVarE29.b = "INSTANT_TO_CAPSULE_BY_NAVIGATION_BAR";
        Intrinsics.checkNotNullParameter("INSTANT_CARD_STATE", "source");
        fVarE29.c = "INSTANT_CARD_STATE";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "target");
        fVarE29.d = "CAPSULE_STATE";
        final int i15 = 27;
        Function filter31 = new Function() { // from class: com.oplus.systemui.plugins.seedling.statemachine.b
            /* JADX WARN: Code duplicated, block: B:202:0x0318  */
            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:233:0x0396  */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AnimatorSceneType animatorSceneType;
                boolean z;
                boolean z2;
                boolean z3;
                r arg = (r) obj;
                switch (i15) {
                    case 0:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        boolean z4 = false;
                        if (i.e(arg, false)) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                            AnimatorStatus animatorStatus = bVar.n;
                            boolean z5 = animatorStatus == AnimatorStatus.d && ((animatorSceneType = bVar.k) == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT);
                            o.t("StateMachine", "SeedlingStateMachine", "isCardToCapsuleTogglePhase last=" + bVar.k + " status=" + animatorStatus + " -> " + z5);
                            if (z5) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(z4);
                    case 1:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a = arg.b;
                        return Boolean.valueOf((c0822a instanceof u) && !((u) c0822a).e.e() && ((u) arg.b).e.u() > 0);
                    case 2:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a2 = arg.b;
                        return Boolean.valueOf((c0822a2 instanceof v) && ((v) c0822a2).e.a() > 0);
                    case 3:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a3 = arg.b;
                        return Boolean.valueOf((c0822a3 instanceof z) && ((z) c0822a3).e.v() > 0);
                    case 4:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a4 = arg.b;
                        return Boolean.valueOf((c0822a4 instanceof M) && ((M) c0822a4).e.a() == 0);
                    case 5:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a5 = arg.b;
                        if (!(c0822a5 instanceof C0832f) || ((C0832f) c0822a5).e.a() <= 0) {
                            z = false;
                        } else {
                            InterfaceC0831e interfaceC0831e = ((C0832f) arg.b).e;
                            if (!interfaceC0831e.f() || interfaceC0831e.c() <= 0 || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 6:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a6 = arg.b;
                        if ((c0822a6 instanceof E) && ((E) c0822a6).e.a() == 0) {
                            C c2 = ((E) arg.b).e;
                            if (c2.w() == FluidEvents$InstantCardModel.c) {
                                c2.getClass();
                            }
                        }
                        return false;
                    case 7:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a7 = arg.b;
                        return Boolean.valueOf((c0822a7 instanceof t) && ((t) c0822a7).e.u() > 0);
                    case 8:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a8 = arg.b;
                        if (!(c0822a8 instanceof N) || ((N) c0822a8).e.e()) {
                            z2 = false;
                        } else {
                            N n = (N) arg.b;
                            if (n.e.d() > 0 || n.e.a() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 9:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a9 = arg.b;
                        return Boolean.valueOf((c0822a9 instanceof M) && ((M) c0822a9).e.a() > 0);
                    case 10:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a10 = arg.b;
                        return Boolean.valueOf((c0822a10 instanceof z) && ((z) c0822a10).e.v() > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a11 = arg.b;
                        return Boolean.valueOf((c0822a11 instanceof C0829c) && ((C0829c) c0822a11).e.a() == 0 && ((C0829c) arg.b).e.a);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a12 = arg.b;
                        return Boolean.valueOf((c0822a12 instanceof C0830d) && ((C0830d) c0822a12).e.a() > 0 && !((C0830d) arg.b).e.g());
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a13 = arg.b;
                        return Boolean.valueOf((c0822a13 instanceof u) && !((u) c0822a13).e.e() && ((u) arg.b).e.u() == 0);
                    case 14:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a14 = arg.b;
                        return Boolean.valueOf((c0822a14 instanceof v) && ((v) c0822a14).e.a() == 0);
                    case 15:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a15 = arg.b;
                        return Boolean.valueOf((c0822a15 instanceof y) && !((y) c0822a15).e.e() && ((y) arg.b).e.a() > 0);
                    case 16:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a16 = arg.b;
                        return Boolean.valueOf((c0822a16 instanceof M) && ((M) c0822a16).e.a() > 0);
                    case 17:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a17 = arg.b;
                        return Boolean.valueOf((c0822a17 instanceof M) && ((M) c0822a17).e.a() > 0);
                    case 18:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a18 = arg.b;
                        return Boolean.valueOf((c0822a18 instanceof G) && ((G) c0822a18).e.a() > 0);
                    case 19:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a19 = arg.b;
                        return Boolean.valueOf((c0822a19 instanceof C0843q) && ((C0843q) c0822a19).e.a() == 0 && !((C0843q) arg.b).e.e());
                    case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a20 = arg.b;
                        return Boolean.valueOf((c0822a20 instanceof G) && ((G) c0822a20).e.a() == 0);
                    case 21:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a21 = arg.b;
                        return Boolean.valueOf((c0822a21 instanceof y) && !((y) c0822a21).e.e() && ((y) arg.b).e.a() == 0);
                    case 22:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a22 = arg.b;
                        return Boolean.valueOf((c0822a22 instanceof z) && ((z) c0822a22).e.v() > 0);
                    case 23:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a23 = arg.b;
                        return Boolean.valueOf((c0822a23 instanceof C0838l) && ((C0838l) c0822a23).e.u() > 0 && ((C0838l) arg.b).e.o() == 0);
                    case 24:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a24 = arg.b;
                        return Boolean.valueOf((c0822a24 instanceof t) && ((t) c0822a24).e.u() == 0);
                    case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a25 = arg.b;
                        return Boolean.valueOf((c0822a25 instanceof v) && ((v) c0822a25).e.a() == 0);
                    case 26:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a26 = arg.b;
                        return Boolean.valueOf((c0822a26 instanceof C0834h) && ((C0834h) c0822a26).e.a() == 0 && !((C0834h) arg.b).e.g());
                    case 27:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a27 = arg.b;
                        if ((c0822a27 instanceof E) && ((E) c0822a27).e.a() == 0) {
                            C c3 = ((E) arg.b).e;
                            if (c3.w() == FluidEvents$InstantCardModel.c) {
                                c3.getClass();
                            }
                        }
                        return false;
                    case 28:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a28 = arg.b;
                        if ((c0822a28 instanceof s) && ((s) c0822a28).e.u() > 0) {
                            z3 = ((s) arg.b).e.o() == 1;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a29 = arg.b;
                        return Boolean.valueOf((c0822a29 instanceof C0837k) && ((C0837k) c0822a29).e.b() && ((C0837k) arg.b).e.u() > 0);
                }
            }
        };
        Intrinsics.checkNotNullParameter(filter31, "filter");
        fVarE29.e = filter31;
        AbstractC0517rj.o("EVENT_INSTANT_NAVIGATION_BAR", fVarE29, "INSTANT_TO_CAPSULE", "sceneName");
        fVarE29.g = "INSTANT_TO_CAPSULE";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE30 = AbstractC0517rj.e(fVarE29, qVar, "INSTANT_TO_CAPSULE_WITH_BLANK_BY_DATA", "name");
        fVarE30.b = "INSTANT_TO_CAPSULE_WITH_BLANK_BY_DATA";
        Intrinsics.checkNotNullParameter("INSTANT_CARD_STATE", "source");
        fVarE30.c = "INSTANT_CARD_STATE";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "target");
        fVarE30.d = "CAPSULE_STATE";
        C0607up filter32 = new C0607up(10);
        Intrinsics.checkNotNullParameter(filter32, "filter");
        fVarE30.e = filter32;
        AbstractC0517rj.o("EVENT_DATA_CAPSULE", fVarE30, "INSTANT_TO_CAPSULE", "sceneName");
        fVarE30.g = "INSTANT_TO_CAPSULE";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE31 = AbstractC0517rj.e(fVarE30, qVar, "CARD_TO_START_BY_CLICK", "name");
        fVarE31.b = "CARD_TO_START_BY_CLICK";
        Intrinsics.checkNotNullParameter("CARD_STATE", "source");
        fVarE31.c = "CARD_STATE";
        Intrinsics.checkNotNullParameter("START_STATE", "target");
        fVarE31.d = "START_STATE";
        C0607up filter33 = new C0607up(20);
        Intrinsics.checkNotNullParameter(filter33, "filter");
        fVarE31.e = filter33;
        AbstractC0517rj.o("EVENT_CARD_CLICK", fVarE31, "CARD_TO_START", "sceneName");
        fVarE31.g = "CARD_TO_START";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE32 = AbstractC0517rj.e(fVarE31, qVar, "CARD_TO_CAPSULE_BY_CLICK", "name");
        fVarE32.b = "CARD_TO_CAPSULE_BY_CLICK";
        Intrinsics.checkNotNullParameter("CARD_STATE", "source");
        fVarE32.c = "CARD_STATE";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "target");
        fVarE32.d = "CAPSULE_STATE";
        final int i16 = 29;
        Function filter34 = new Function() { // from class: com.oplus.systemui.plugins.seedling.statemachine.b
            /* JADX WARN: Code duplicated, block: B:202:0x0318  */
            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:233:0x0396  */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AnimatorSceneType animatorSceneType;
                boolean z;
                boolean z2;
                boolean z3;
                r arg = (r) obj;
                switch (i16) {
                    case 0:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        boolean z4 = false;
                        if (i.e(arg, false)) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                            AnimatorStatus animatorStatus = bVar.n;
                            boolean z5 = animatorStatus == AnimatorStatus.d && ((animatorSceneType = bVar.k) == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT);
                            o.t("StateMachine", "SeedlingStateMachine", "isCardToCapsuleTogglePhase last=" + bVar.k + " status=" + animatorStatus + " -> " + z5);
                            if (z5) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(z4);
                    case 1:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a = arg.b;
                        return Boolean.valueOf((c0822a instanceof u) && !((u) c0822a).e.e() && ((u) arg.b).e.u() > 0);
                    case 2:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a2 = arg.b;
                        return Boolean.valueOf((c0822a2 instanceof v) && ((v) c0822a2).e.a() > 0);
                    case 3:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a3 = arg.b;
                        return Boolean.valueOf((c0822a3 instanceof z) && ((z) c0822a3).e.v() > 0);
                    case 4:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a4 = arg.b;
                        return Boolean.valueOf((c0822a4 instanceof M) && ((M) c0822a4).e.a() == 0);
                    case 5:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a5 = arg.b;
                        if (!(c0822a5 instanceof C0832f) || ((C0832f) c0822a5).e.a() <= 0) {
                            z = false;
                        } else {
                            InterfaceC0831e interfaceC0831e = ((C0832f) arg.b).e;
                            if (!interfaceC0831e.f() || interfaceC0831e.c() <= 0 || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 6:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a6 = arg.b;
                        if ((c0822a6 instanceof E) && ((E) c0822a6).e.a() == 0) {
                            C c2 = ((E) arg.b).e;
                            if (c2.w() == FluidEvents$InstantCardModel.c) {
                                c2.getClass();
                            }
                        }
                        return false;
                    case 7:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a7 = arg.b;
                        return Boolean.valueOf((c0822a7 instanceof t) && ((t) c0822a7).e.u() > 0);
                    case 8:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a8 = arg.b;
                        if (!(c0822a8 instanceof N) || ((N) c0822a8).e.e()) {
                            z2 = false;
                        } else {
                            N n = (N) arg.b;
                            if (n.e.d() > 0 || n.e.a() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 9:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a9 = arg.b;
                        return Boolean.valueOf((c0822a9 instanceof M) && ((M) c0822a9).e.a() > 0);
                    case 10:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a10 = arg.b;
                        return Boolean.valueOf((c0822a10 instanceof z) && ((z) c0822a10).e.v() > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a11 = arg.b;
                        return Boolean.valueOf((c0822a11 instanceof C0829c) && ((C0829c) c0822a11).e.a() == 0 && ((C0829c) arg.b).e.a);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a12 = arg.b;
                        return Boolean.valueOf((c0822a12 instanceof C0830d) && ((C0830d) c0822a12).e.a() > 0 && !((C0830d) arg.b).e.g());
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a13 = arg.b;
                        return Boolean.valueOf((c0822a13 instanceof u) && !((u) c0822a13).e.e() && ((u) arg.b).e.u() == 0);
                    case 14:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a14 = arg.b;
                        return Boolean.valueOf((c0822a14 instanceof v) && ((v) c0822a14).e.a() == 0);
                    case 15:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a15 = arg.b;
                        return Boolean.valueOf((c0822a15 instanceof y) && !((y) c0822a15).e.e() && ((y) arg.b).e.a() > 0);
                    case 16:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a16 = arg.b;
                        return Boolean.valueOf((c0822a16 instanceof M) && ((M) c0822a16).e.a() > 0);
                    case 17:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a17 = arg.b;
                        return Boolean.valueOf((c0822a17 instanceof M) && ((M) c0822a17).e.a() > 0);
                    case 18:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a18 = arg.b;
                        return Boolean.valueOf((c0822a18 instanceof G) && ((G) c0822a18).e.a() > 0);
                    case 19:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a19 = arg.b;
                        return Boolean.valueOf((c0822a19 instanceof C0843q) && ((C0843q) c0822a19).e.a() == 0 && !((C0843q) arg.b).e.e());
                    case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a20 = arg.b;
                        return Boolean.valueOf((c0822a20 instanceof G) && ((G) c0822a20).e.a() == 0);
                    case 21:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a21 = arg.b;
                        return Boolean.valueOf((c0822a21 instanceof y) && !((y) c0822a21).e.e() && ((y) arg.b).e.a() == 0);
                    case 22:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a22 = arg.b;
                        return Boolean.valueOf((c0822a22 instanceof z) && ((z) c0822a22).e.v() > 0);
                    case 23:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a23 = arg.b;
                        return Boolean.valueOf((c0822a23 instanceof C0838l) && ((C0838l) c0822a23).e.u() > 0 && ((C0838l) arg.b).e.o() == 0);
                    case 24:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a24 = arg.b;
                        return Boolean.valueOf((c0822a24 instanceof t) && ((t) c0822a24).e.u() == 0);
                    case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a25 = arg.b;
                        return Boolean.valueOf((c0822a25 instanceof v) && ((v) c0822a25).e.a() == 0);
                    case 26:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a26 = arg.b;
                        return Boolean.valueOf((c0822a26 instanceof C0834h) && ((C0834h) c0822a26).e.a() == 0 && !((C0834h) arg.b).e.g());
                    case 27:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a27 = arg.b;
                        if ((c0822a27 instanceof E) && ((E) c0822a27).e.a() == 0) {
                            C c3 = ((E) arg.b).e;
                            if (c3.w() == FluidEvents$InstantCardModel.c) {
                                c3.getClass();
                            }
                        }
                        return false;
                    case 28:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a28 = arg.b;
                        if ((c0822a28 instanceof s) && ((s) c0822a28).e.u() > 0) {
                            z3 = ((s) arg.b).e.o() == 1;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a29 = arg.b;
                        return Boolean.valueOf((c0822a29 instanceof C0837k) && ((C0837k) c0822a29).e.b() && ((C0837k) arg.b).e.u() > 0);
                }
            }
        };
        Intrinsics.checkNotNullParameter(filter34, "filter");
        fVarE32.e = filter34;
        AbstractC0517rj.o("EVENT_CARD_CLICK", fVarE32, "CARD_TO_CAPSULE", "sceneName");
        fVarE32.g = "CARD_TO_CAPSULE";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE33 = AbstractC0517rj.e(fVarE32, qVar, "CARD_TO_CAPSULE_BY_CAPSULE_CLICK_TOGGLE_FROM_CARD", "name");
        fVarE33.b = "CARD_TO_CAPSULE_BY_CAPSULE_CLICK_TOGGLE_FROM_CARD";
        Intrinsics.checkNotNullParameter("CARD_STATE", "source");
        fVarE33.c = "CARD_STATE";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "target");
        fVarE33.d = "CAPSULE_STATE";
        C0607up filter35 = new C0607up(8);
        Intrinsics.checkNotNullParameter(filter35, "filter");
        fVarE33.e = filter35;
        fVarE33.b(AbstractC0594uc.E("EVENT_CAPSULE_CLICK", "EVENT_CAPSULE_LONG_CLICK"));
        Intrinsics.checkNotNullParameter("CARD_TO_CAPSULE", "sceneName");
        fVarE33.g = "CARD_TO_CAPSULE";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE34 = AbstractC0517rj.e(fVarE33, qVar, "CARD_TO_INSTANT_BY_DATA", "name");
        fVarE34.b = "CARD_TO_INSTANT_BY_DATA";
        Intrinsics.checkNotNullParameter("CARD_STATE", "source");
        fVarE34.c = "CARD_STATE";
        Intrinsics.checkNotNullParameter("INSTANT_CARD_STATE", "target");
        fVarE34.d = "INSTANT_CARD_STATE";
        final int i17 = 22;
        Function filter36 = new Function() { // from class: com.oplus.systemui.plugins.seedling.statemachine.b
            /* JADX WARN: Code duplicated, block: B:202:0x0318  */
            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:233:0x0396  */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AnimatorSceneType animatorSceneType;
                boolean z;
                boolean z2;
                boolean z3;
                r arg = (r) obj;
                switch (i17) {
                    case 0:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        boolean z4 = false;
                        if (i.e(arg, false)) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                            AnimatorStatus animatorStatus = bVar.n;
                            boolean z5 = animatorStatus == AnimatorStatus.d && ((animatorSceneType = bVar.k) == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT);
                            o.t("StateMachine", "SeedlingStateMachine", "isCardToCapsuleTogglePhase last=" + bVar.k + " status=" + animatorStatus + " -> " + z5);
                            if (z5) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(z4);
                    case 1:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a = arg.b;
                        return Boolean.valueOf((c0822a instanceof u) && !((u) c0822a).e.e() && ((u) arg.b).e.u() > 0);
                    case 2:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a2 = arg.b;
                        return Boolean.valueOf((c0822a2 instanceof v) && ((v) c0822a2).e.a() > 0);
                    case 3:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a3 = arg.b;
                        return Boolean.valueOf((c0822a3 instanceof z) && ((z) c0822a3).e.v() > 0);
                    case 4:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a4 = arg.b;
                        return Boolean.valueOf((c0822a4 instanceof M) && ((M) c0822a4).e.a() == 0);
                    case 5:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a5 = arg.b;
                        if (!(c0822a5 instanceof C0832f) || ((C0832f) c0822a5).e.a() <= 0) {
                            z = false;
                        } else {
                            InterfaceC0831e interfaceC0831e = ((C0832f) arg.b).e;
                            if (!interfaceC0831e.f() || interfaceC0831e.c() <= 0 || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 6:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a6 = arg.b;
                        if ((c0822a6 instanceof E) && ((E) c0822a6).e.a() == 0) {
                            C c2 = ((E) arg.b).e;
                            if (c2.w() == FluidEvents$InstantCardModel.c) {
                                c2.getClass();
                            }
                        }
                        return false;
                    case 7:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a7 = arg.b;
                        return Boolean.valueOf((c0822a7 instanceof t) && ((t) c0822a7).e.u() > 0);
                    case 8:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a8 = arg.b;
                        if (!(c0822a8 instanceof N) || ((N) c0822a8).e.e()) {
                            z2 = false;
                        } else {
                            N n = (N) arg.b;
                            if (n.e.d() > 0 || n.e.a() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 9:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a9 = arg.b;
                        return Boolean.valueOf((c0822a9 instanceof M) && ((M) c0822a9).e.a() > 0);
                    case 10:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a10 = arg.b;
                        return Boolean.valueOf((c0822a10 instanceof z) && ((z) c0822a10).e.v() > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a11 = arg.b;
                        return Boolean.valueOf((c0822a11 instanceof C0829c) && ((C0829c) c0822a11).e.a() == 0 && ((C0829c) arg.b).e.a);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a12 = arg.b;
                        return Boolean.valueOf((c0822a12 instanceof C0830d) && ((C0830d) c0822a12).e.a() > 0 && !((C0830d) arg.b).e.g());
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a13 = arg.b;
                        return Boolean.valueOf((c0822a13 instanceof u) && !((u) c0822a13).e.e() && ((u) arg.b).e.u() == 0);
                    case 14:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a14 = arg.b;
                        return Boolean.valueOf((c0822a14 instanceof v) && ((v) c0822a14).e.a() == 0);
                    case 15:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a15 = arg.b;
                        return Boolean.valueOf((c0822a15 instanceof y) && !((y) c0822a15).e.e() && ((y) arg.b).e.a() > 0);
                    case 16:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a16 = arg.b;
                        return Boolean.valueOf((c0822a16 instanceof M) && ((M) c0822a16).e.a() > 0);
                    case 17:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a17 = arg.b;
                        return Boolean.valueOf((c0822a17 instanceof M) && ((M) c0822a17).e.a() > 0);
                    case 18:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a18 = arg.b;
                        return Boolean.valueOf((c0822a18 instanceof G) && ((G) c0822a18).e.a() > 0);
                    case 19:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a19 = arg.b;
                        return Boolean.valueOf((c0822a19 instanceof C0843q) && ((C0843q) c0822a19).e.a() == 0 && !((C0843q) arg.b).e.e());
                    case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a20 = arg.b;
                        return Boolean.valueOf((c0822a20 instanceof G) && ((G) c0822a20).e.a() == 0);
                    case 21:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a21 = arg.b;
                        return Boolean.valueOf((c0822a21 instanceof y) && !((y) c0822a21).e.e() && ((y) arg.b).e.a() == 0);
                    case 22:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a22 = arg.b;
                        return Boolean.valueOf((c0822a22 instanceof z) && ((z) c0822a22).e.v() > 0);
                    case 23:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a23 = arg.b;
                        return Boolean.valueOf((c0822a23 instanceof C0838l) && ((C0838l) c0822a23).e.u() > 0 && ((C0838l) arg.b).e.o() == 0);
                    case 24:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a24 = arg.b;
                        return Boolean.valueOf((c0822a24 instanceof t) && ((t) c0822a24).e.u() == 0);
                    case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a25 = arg.b;
                        return Boolean.valueOf((c0822a25 instanceof v) && ((v) c0822a25).e.a() == 0);
                    case 26:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a26 = arg.b;
                        return Boolean.valueOf((c0822a26 instanceof C0834h) && ((C0834h) c0822a26).e.a() == 0 && !((C0834h) arg.b).e.g());
                    case 27:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a27 = arg.b;
                        if ((c0822a27 instanceof E) && ((E) c0822a27).e.a() == 0) {
                            C c3 = ((E) arg.b).e;
                            if (c3.w() == FluidEvents$InstantCardModel.c) {
                                c3.getClass();
                            }
                        }
                        return false;
                    case 28:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a28 = arg.b;
                        if ((c0822a28 instanceof s) && ((s) c0822a28).e.u() > 0) {
                            z3 = ((s) arg.b).e.o() == 1;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a29 = arg.b;
                        return Boolean.valueOf((c0822a29 instanceof C0837k) && ((C0837k) c0822a29).e.b() && ((C0837k) arg.b).e.u() > 0);
                }
            }
        };
        Intrinsics.checkNotNullParameter(filter36, "filter");
        fVarE34.e = filter36;
        fVarE34.b(AbstractC0594uc.D("EVENT_DATA_INSTANT"));
        Intrinsics.checkNotNullParameter("CARD_TO_INSTANT", "sceneName");
        fVarE34.g = "CARD_TO_INSTANT";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE35 = AbstractC0517rj.e(fVarE34, qVar, "CARD_TO_START_BY_TIME_OUT", "name");
        fVarE35.b = "CARD_TO_START_BY_TIME_OUT";
        Intrinsics.checkNotNullParameter("CARD_STATE", "source");
        fVarE35.c = "CARD_STATE";
        Intrinsics.checkNotNullParameter("START_STATE", "target");
        fVarE35.d = "START_STATE";
        C0607up filter37 = new C0607up(7);
        Intrinsics.checkNotNullParameter(filter37, "filter");
        fVarE35.e = filter37;
        AbstractC0517rj.o("EVENT_CARD_TIME_OUT", fVarE35, "CARD_TO_START", "sceneName");
        fVarE35.g = "CARD_TO_START";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE36 = AbstractC0517rj.e(fVarE35, qVar, "CARD_TO_CAPSULE_BY_TIME_OUT", "name");
        fVarE36.b = "CARD_TO_CAPSULE_BY_TIME_OUT";
        Intrinsics.checkNotNullParameter("CARD_STATE", "source");
        fVarE36.c = "CARD_STATE";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "target");
        fVarE36.d = "CAPSULE_STATE";
        final int i18 = 28;
        Function filter38 = new Function() { // from class: com.oplus.systemui.plugins.seedling.statemachine.b
            /* JADX WARN: Code duplicated, block: B:202:0x0318  */
            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:233:0x0396  */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AnimatorSceneType animatorSceneType;
                boolean z;
                boolean z2;
                boolean z3;
                r arg = (r) obj;
                switch (i18) {
                    case 0:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        boolean z4 = false;
                        if (i.e(arg, false)) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                            AnimatorStatus animatorStatus = bVar.n;
                            boolean z5 = animatorStatus == AnimatorStatus.d && ((animatorSceneType = bVar.k) == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT);
                            o.t("StateMachine", "SeedlingStateMachine", "isCardToCapsuleTogglePhase last=" + bVar.k + " status=" + animatorStatus + " -> " + z5);
                            if (z5) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(z4);
                    case 1:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a = arg.b;
                        return Boolean.valueOf((c0822a instanceof u) && !((u) c0822a).e.e() && ((u) arg.b).e.u() > 0);
                    case 2:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a2 = arg.b;
                        return Boolean.valueOf((c0822a2 instanceof v) && ((v) c0822a2).e.a() > 0);
                    case 3:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a3 = arg.b;
                        return Boolean.valueOf((c0822a3 instanceof z) && ((z) c0822a3).e.v() > 0);
                    case 4:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a4 = arg.b;
                        return Boolean.valueOf((c0822a4 instanceof M) && ((M) c0822a4).e.a() == 0);
                    case 5:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a5 = arg.b;
                        if (!(c0822a5 instanceof C0832f) || ((C0832f) c0822a5).e.a() <= 0) {
                            z = false;
                        } else {
                            InterfaceC0831e interfaceC0831e = ((C0832f) arg.b).e;
                            if (!interfaceC0831e.f() || interfaceC0831e.c() <= 0 || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 6:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a6 = arg.b;
                        if ((c0822a6 instanceof E) && ((E) c0822a6).e.a() == 0) {
                            C c2 = ((E) arg.b).e;
                            if (c2.w() == FluidEvents$InstantCardModel.c) {
                                c2.getClass();
                            }
                        }
                        return false;
                    case 7:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a7 = arg.b;
                        return Boolean.valueOf((c0822a7 instanceof t) && ((t) c0822a7).e.u() > 0);
                    case 8:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a8 = arg.b;
                        if (!(c0822a8 instanceof N) || ((N) c0822a8).e.e()) {
                            z2 = false;
                        } else {
                            N n = (N) arg.b;
                            if (n.e.d() > 0 || n.e.a() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 9:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a9 = arg.b;
                        return Boolean.valueOf((c0822a9 instanceof M) && ((M) c0822a9).e.a() > 0);
                    case 10:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a10 = arg.b;
                        return Boolean.valueOf((c0822a10 instanceof z) && ((z) c0822a10).e.v() > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a11 = arg.b;
                        return Boolean.valueOf((c0822a11 instanceof C0829c) && ((C0829c) c0822a11).e.a() == 0 && ((C0829c) arg.b).e.a);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a12 = arg.b;
                        return Boolean.valueOf((c0822a12 instanceof C0830d) && ((C0830d) c0822a12).e.a() > 0 && !((C0830d) arg.b).e.g());
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a13 = arg.b;
                        return Boolean.valueOf((c0822a13 instanceof u) && !((u) c0822a13).e.e() && ((u) arg.b).e.u() == 0);
                    case 14:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a14 = arg.b;
                        return Boolean.valueOf((c0822a14 instanceof v) && ((v) c0822a14).e.a() == 0);
                    case 15:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a15 = arg.b;
                        return Boolean.valueOf((c0822a15 instanceof y) && !((y) c0822a15).e.e() && ((y) arg.b).e.a() > 0);
                    case 16:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a16 = arg.b;
                        return Boolean.valueOf((c0822a16 instanceof M) && ((M) c0822a16).e.a() > 0);
                    case 17:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a17 = arg.b;
                        return Boolean.valueOf((c0822a17 instanceof M) && ((M) c0822a17).e.a() > 0);
                    case 18:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a18 = arg.b;
                        return Boolean.valueOf((c0822a18 instanceof G) && ((G) c0822a18).e.a() > 0);
                    case 19:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a19 = arg.b;
                        return Boolean.valueOf((c0822a19 instanceof C0843q) && ((C0843q) c0822a19).e.a() == 0 && !((C0843q) arg.b).e.e());
                    case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a20 = arg.b;
                        return Boolean.valueOf((c0822a20 instanceof G) && ((G) c0822a20).e.a() == 0);
                    case 21:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a21 = arg.b;
                        return Boolean.valueOf((c0822a21 instanceof y) && !((y) c0822a21).e.e() && ((y) arg.b).e.a() == 0);
                    case 22:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a22 = arg.b;
                        return Boolean.valueOf((c0822a22 instanceof z) && ((z) c0822a22).e.v() > 0);
                    case 23:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a23 = arg.b;
                        return Boolean.valueOf((c0822a23 instanceof C0838l) && ((C0838l) c0822a23).e.u() > 0 && ((C0838l) arg.b).e.o() == 0);
                    case 24:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a24 = arg.b;
                        return Boolean.valueOf((c0822a24 instanceof t) && ((t) c0822a24).e.u() == 0);
                    case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a25 = arg.b;
                        return Boolean.valueOf((c0822a25 instanceof v) && ((v) c0822a25).e.a() == 0);
                    case 26:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a26 = arg.b;
                        return Boolean.valueOf((c0822a26 instanceof C0834h) && ((C0834h) c0822a26).e.a() == 0 && !((C0834h) arg.b).e.g());
                    case 27:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a27 = arg.b;
                        if ((c0822a27 instanceof E) && ((E) c0822a27).e.a() == 0) {
                            C c3 = ((E) arg.b).e;
                            if (c3.w() == FluidEvents$InstantCardModel.c) {
                                c3.getClass();
                            }
                        }
                        return false;
                    case 28:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a28 = arg.b;
                        if ((c0822a28 instanceof s) && ((s) c0822a28).e.u() > 0) {
                            z3 = ((s) arg.b).e.o() == 1;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a29 = arg.b;
                        return Boolean.valueOf((c0822a29 instanceof C0837k) && ((C0837k) c0822a29).e.b() && ((C0837k) arg.b).e.u() > 0);
                }
            }
        };
        Intrinsics.checkNotNullParameter(filter38, "filter");
        fVarE36.e = filter38;
        AbstractC0517rj.o("EVENT_CARD_TIME_OUT", fVarE36, "CARD_TO_CAPSULE", "sceneName");
        fVarE36.g = "CARD_TO_CAPSULE";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE37 = AbstractC0517rj.e(fVarE36, qVar, "CARD_TO_START_BY_TOP_SWIPE", "name");
        fVarE37.b = "CARD_TO_START_BY_TOP_SWIPE";
        Intrinsics.checkNotNullParameter("CARD_STATE", "source");
        fVarE37.c = "CARD_STATE";
        Intrinsics.checkNotNullParameter("START_STATE", "target");
        fVarE37.d = "START_STATE";
        final int i19 = 24;
        Function filter39 = new Function() { // from class: com.oplus.systemui.plugins.seedling.statemachine.b
            /* JADX WARN: Code duplicated, block: B:202:0x0318  */
            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:233:0x0396  */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AnimatorSceneType animatorSceneType;
                boolean z;
                boolean z2;
                boolean z3;
                r arg = (r) obj;
                switch (i19) {
                    case 0:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        boolean z4 = false;
                        if (i.e(arg, false)) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                            AnimatorStatus animatorStatus = bVar.n;
                            boolean z5 = animatorStatus == AnimatorStatus.d && ((animatorSceneType = bVar.k) == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT);
                            o.t("StateMachine", "SeedlingStateMachine", "isCardToCapsuleTogglePhase last=" + bVar.k + " status=" + animatorStatus + " -> " + z5);
                            if (z5) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(z4);
                    case 1:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a = arg.b;
                        return Boolean.valueOf((c0822a instanceof u) && !((u) c0822a).e.e() && ((u) arg.b).e.u() > 0);
                    case 2:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a2 = arg.b;
                        return Boolean.valueOf((c0822a2 instanceof v) && ((v) c0822a2).e.a() > 0);
                    case 3:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a3 = arg.b;
                        return Boolean.valueOf((c0822a3 instanceof z) && ((z) c0822a3).e.v() > 0);
                    case 4:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a4 = arg.b;
                        return Boolean.valueOf((c0822a4 instanceof M) && ((M) c0822a4).e.a() == 0);
                    case 5:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a5 = arg.b;
                        if (!(c0822a5 instanceof C0832f) || ((C0832f) c0822a5).e.a() <= 0) {
                            z = false;
                        } else {
                            InterfaceC0831e interfaceC0831e = ((C0832f) arg.b).e;
                            if (!interfaceC0831e.f() || interfaceC0831e.c() <= 0 || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 6:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a6 = arg.b;
                        if ((c0822a6 instanceof E) && ((E) c0822a6).e.a() == 0) {
                            C c2 = ((E) arg.b).e;
                            if (c2.w() == FluidEvents$InstantCardModel.c) {
                                c2.getClass();
                            }
                        }
                        return false;
                    case 7:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a7 = arg.b;
                        return Boolean.valueOf((c0822a7 instanceof t) && ((t) c0822a7).e.u() > 0);
                    case 8:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a8 = arg.b;
                        if (!(c0822a8 instanceof N) || ((N) c0822a8).e.e()) {
                            z2 = false;
                        } else {
                            N n = (N) arg.b;
                            if (n.e.d() > 0 || n.e.a() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 9:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a9 = arg.b;
                        return Boolean.valueOf((c0822a9 instanceof M) && ((M) c0822a9).e.a() > 0);
                    case 10:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a10 = arg.b;
                        return Boolean.valueOf((c0822a10 instanceof z) && ((z) c0822a10).e.v() > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a11 = arg.b;
                        return Boolean.valueOf((c0822a11 instanceof C0829c) && ((C0829c) c0822a11).e.a() == 0 && ((C0829c) arg.b).e.a);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a12 = arg.b;
                        return Boolean.valueOf((c0822a12 instanceof C0830d) && ((C0830d) c0822a12).e.a() > 0 && !((C0830d) arg.b).e.g());
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a13 = arg.b;
                        return Boolean.valueOf((c0822a13 instanceof u) && !((u) c0822a13).e.e() && ((u) arg.b).e.u() == 0);
                    case 14:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a14 = arg.b;
                        return Boolean.valueOf((c0822a14 instanceof v) && ((v) c0822a14).e.a() == 0);
                    case 15:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a15 = arg.b;
                        return Boolean.valueOf((c0822a15 instanceof y) && !((y) c0822a15).e.e() && ((y) arg.b).e.a() > 0);
                    case 16:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a16 = arg.b;
                        return Boolean.valueOf((c0822a16 instanceof M) && ((M) c0822a16).e.a() > 0);
                    case 17:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a17 = arg.b;
                        return Boolean.valueOf((c0822a17 instanceof M) && ((M) c0822a17).e.a() > 0);
                    case 18:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a18 = arg.b;
                        return Boolean.valueOf((c0822a18 instanceof G) && ((G) c0822a18).e.a() > 0);
                    case 19:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a19 = arg.b;
                        return Boolean.valueOf((c0822a19 instanceof C0843q) && ((C0843q) c0822a19).e.a() == 0 && !((C0843q) arg.b).e.e());
                    case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a20 = arg.b;
                        return Boolean.valueOf((c0822a20 instanceof G) && ((G) c0822a20).e.a() == 0);
                    case 21:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a21 = arg.b;
                        return Boolean.valueOf((c0822a21 instanceof y) && !((y) c0822a21).e.e() && ((y) arg.b).e.a() == 0);
                    case 22:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a22 = arg.b;
                        return Boolean.valueOf((c0822a22 instanceof z) && ((z) c0822a22).e.v() > 0);
                    case 23:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a23 = arg.b;
                        return Boolean.valueOf((c0822a23 instanceof C0838l) && ((C0838l) c0822a23).e.u() > 0 && ((C0838l) arg.b).e.o() == 0);
                    case 24:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a24 = arg.b;
                        return Boolean.valueOf((c0822a24 instanceof t) && ((t) c0822a24).e.u() == 0);
                    case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a25 = arg.b;
                        return Boolean.valueOf((c0822a25 instanceof v) && ((v) c0822a25).e.a() == 0);
                    case 26:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a26 = arg.b;
                        return Boolean.valueOf((c0822a26 instanceof C0834h) && ((C0834h) c0822a26).e.a() == 0 && !((C0834h) arg.b).e.g());
                    case 27:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a27 = arg.b;
                        if ((c0822a27 instanceof E) && ((E) c0822a27).e.a() == 0) {
                            C c3 = ((E) arg.b).e;
                            if (c3.w() == FluidEvents$InstantCardModel.c) {
                                c3.getClass();
                            }
                        }
                        return false;
                    case 28:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a28 = arg.b;
                        if ((c0822a28 instanceof s) && ((s) c0822a28).e.u() > 0) {
                            z3 = ((s) arg.b).e.o() == 1;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a29 = arg.b;
                        return Boolean.valueOf((c0822a29 instanceof C0837k) && ((C0837k) c0822a29).e.b() && ((C0837k) arg.b).e.u() > 0);
                }
            }
        };
        Intrinsics.checkNotNullParameter(filter39, "filter");
        fVarE37.e = filter39;
        AbstractC0517rj.o("EVENT_CARD_TOP_SWIPE", fVarE37, "CARD_TO_START", "sceneName");
        fVarE37.g = "CARD_TO_START";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE38 = AbstractC0517rj.e(fVarE37, qVar, "CARD_TO_CAPSULE_BY_TOP_SWIPE", "name");
        fVarE38.b = "CARD_TO_CAPSULE_BY_TOP_SWIPE";
        Intrinsics.checkNotNullParameter("CARD_STATE", "source");
        fVarE38.c = "CARD_STATE";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "target");
        fVarE38.d = "CAPSULE_STATE";
        final int i20 = 7;
        Function filter40 = new Function() { // from class: com.oplus.systemui.plugins.seedling.statemachine.b
            /* JADX WARN: Code duplicated, block: B:202:0x0318  */
            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:233:0x0396  */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AnimatorSceneType animatorSceneType;
                boolean z;
                boolean z2;
                boolean z3;
                r arg = (r) obj;
                switch (i20) {
                    case 0:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        boolean z4 = false;
                        if (i.e(arg, false)) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                            AnimatorStatus animatorStatus = bVar.n;
                            boolean z5 = animatorStatus == AnimatorStatus.d && ((animatorSceneType = bVar.k) == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT);
                            o.t("StateMachine", "SeedlingStateMachine", "isCardToCapsuleTogglePhase last=" + bVar.k + " status=" + animatorStatus + " -> " + z5);
                            if (z5) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(z4);
                    case 1:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a = arg.b;
                        return Boolean.valueOf((c0822a instanceof u) && !((u) c0822a).e.e() && ((u) arg.b).e.u() > 0);
                    case 2:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a2 = arg.b;
                        return Boolean.valueOf((c0822a2 instanceof v) && ((v) c0822a2).e.a() > 0);
                    case 3:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a3 = arg.b;
                        return Boolean.valueOf((c0822a3 instanceof z) && ((z) c0822a3).e.v() > 0);
                    case 4:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a4 = arg.b;
                        return Boolean.valueOf((c0822a4 instanceof M) && ((M) c0822a4).e.a() == 0);
                    case 5:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a5 = arg.b;
                        if (!(c0822a5 instanceof C0832f) || ((C0832f) c0822a5).e.a() <= 0) {
                            z = false;
                        } else {
                            InterfaceC0831e interfaceC0831e = ((C0832f) arg.b).e;
                            if (!interfaceC0831e.f() || interfaceC0831e.c() <= 0 || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 6:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a6 = arg.b;
                        if ((c0822a6 instanceof E) && ((E) c0822a6).e.a() == 0) {
                            C c2 = ((E) arg.b).e;
                            if (c2.w() == FluidEvents$InstantCardModel.c) {
                                c2.getClass();
                            }
                        }
                        return false;
                    case 7:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a7 = arg.b;
                        return Boolean.valueOf((c0822a7 instanceof t) && ((t) c0822a7).e.u() > 0);
                    case 8:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a8 = arg.b;
                        if (!(c0822a8 instanceof N) || ((N) c0822a8).e.e()) {
                            z2 = false;
                        } else {
                            N n = (N) arg.b;
                            if (n.e.d() > 0 || n.e.a() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 9:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a9 = arg.b;
                        return Boolean.valueOf((c0822a9 instanceof M) && ((M) c0822a9).e.a() > 0);
                    case 10:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a10 = arg.b;
                        return Boolean.valueOf((c0822a10 instanceof z) && ((z) c0822a10).e.v() > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a11 = arg.b;
                        return Boolean.valueOf((c0822a11 instanceof C0829c) && ((C0829c) c0822a11).e.a() == 0 && ((C0829c) arg.b).e.a);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a12 = arg.b;
                        return Boolean.valueOf((c0822a12 instanceof C0830d) && ((C0830d) c0822a12).e.a() > 0 && !((C0830d) arg.b).e.g());
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a13 = arg.b;
                        return Boolean.valueOf((c0822a13 instanceof u) && !((u) c0822a13).e.e() && ((u) arg.b).e.u() == 0);
                    case 14:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a14 = arg.b;
                        return Boolean.valueOf((c0822a14 instanceof v) && ((v) c0822a14).e.a() == 0);
                    case 15:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a15 = arg.b;
                        return Boolean.valueOf((c0822a15 instanceof y) && !((y) c0822a15).e.e() && ((y) arg.b).e.a() > 0);
                    case 16:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a16 = arg.b;
                        return Boolean.valueOf((c0822a16 instanceof M) && ((M) c0822a16).e.a() > 0);
                    case 17:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a17 = arg.b;
                        return Boolean.valueOf((c0822a17 instanceof M) && ((M) c0822a17).e.a() > 0);
                    case 18:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a18 = arg.b;
                        return Boolean.valueOf((c0822a18 instanceof G) && ((G) c0822a18).e.a() > 0);
                    case 19:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a19 = arg.b;
                        return Boolean.valueOf((c0822a19 instanceof C0843q) && ((C0843q) c0822a19).e.a() == 0 && !((C0843q) arg.b).e.e());
                    case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a20 = arg.b;
                        return Boolean.valueOf((c0822a20 instanceof G) && ((G) c0822a20).e.a() == 0);
                    case 21:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a21 = arg.b;
                        return Boolean.valueOf((c0822a21 instanceof y) && !((y) c0822a21).e.e() && ((y) arg.b).e.a() == 0);
                    case 22:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a22 = arg.b;
                        return Boolean.valueOf((c0822a22 instanceof z) && ((z) c0822a22).e.v() > 0);
                    case 23:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a23 = arg.b;
                        return Boolean.valueOf((c0822a23 instanceof C0838l) && ((C0838l) c0822a23).e.u() > 0 && ((C0838l) arg.b).e.o() == 0);
                    case 24:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a24 = arg.b;
                        return Boolean.valueOf((c0822a24 instanceof t) && ((t) c0822a24).e.u() == 0);
                    case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a25 = arg.b;
                        return Boolean.valueOf((c0822a25 instanceof v) && ((v) c0822a25).e.a() == 0);
                    case 26:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a26 = arg.b;
                        return Boolean.valueOf((c0822a26 instanceof C0834h) && ((C0834h) c0822a26).e.a() == 0 && !((C0834h) arg.b).e.g());
                    case 27:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a27 = arg.b;
                        if ((c0822a27 instanceof E) && ((E) c0822a27).e.a() == 0) {
                            C c3 = ((E) arg.b).e;
                            if (c3.w() == FluidEvents$InstantCardModel.c) {
                                c3.getClass();
                            }
                        }
                        return false;
                    case 28:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a28 = arg.b;
                        if ((c0822a28 instanceof s) && ((s) c0822a28).e.u() > 0) {
                            z3 = ((s) arg.b).e.o() == 1;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a29 = arg.b;
                        return Boolean.valueOf((c0822a29 instanceof C0837k) && ((C0837k) c0822a29).e.b() && ((C0837k) arg.b).e.u() > 0);
                }
            }
        };
        Intrinsics.checkNotNullParameter(filter40, "filter");
        fVarE38.e = filter40;
        AbstractC0517rj.o("EVENT_CARD_TOP_SWIPE", fVarE38, "CARD_TO_CAPSULE", "sceneName");
        fVarE38.g = "CARD_TO_CAPSULE";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE39 = AbstractC0517rj.e(fVarE38, qVar, "CARD_TO_START_BY_TOUCH_OUT", "name");
        fVarE39.b = "CARD_TO_START_BY_TOUCH_OUT";
        Intrinsics.checkNotNullParameter("CARD_STATE", "source");
        fVarE39.c = "CARD_STATE";
        Intrinsics.checkNotNullParameter("START_STATE", "target");
        fVarE39.d = "START_STATE";
        final int i21 = 13;
        Function filter41 = new Function() { // from class: com.oplus.systemui.plugins.seedling.statemachine.b
            /* JADX WARN: Code duplicated, block: B:202:0x0318  */
            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:233:0x0396  */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AnimatorSceneType animatorSceneType;
                boolean z;
                boolean z2;
                boolean z3;
                r arg = (r) obj;
                switch (i21) {
                    case 0:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        boolean z4 = false;
                        if (i.e(arg, false)) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                            AnimatorStatus animatorStatus = bVar.n;
                            boolean z5 = animatorStatus == AnimatorStatus.d && ((animatorSceneType = bVar.k) == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT);
                            o.t("StateMachine", "SeedlingStateMachine", "isCardToCapsuleTogglePhase last=" + bVar.k + " status=" + animatorStatus + " -> " + z5);
                            if (z5) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(z4);
                    case 1:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a = arg.b;
                        return Boolean.valueOf((c0822a instanceof u) && !((u) c0822a).e.e() && ((u) arg.b).e.u() > 0);
                    case 2:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a2 = arg.b;
                        return Boolean.valueOf((c0822a2 instanceof v) && ((v) c0822a2).e.a() > 0);
                    case 3:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a3 = arg.b;
                        return Boolean.valueOf((c0822a3 instanceof z) && ((z) c0822a3).e.v() > 0);
                    case 4:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a4 = arg.b;
                        return Boolean.valueOf((c0822a4 instanceof M) && ((M) c0822a4).e.a() == 0);
                    case 5:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a5 = arg.b;
                        if (!(c0822a5 instanceof C0832f) || ((C0832f) c0822a5).e.a() <= 0) {
                            z = false;
                        } else {
                            InterfaceC0831e interfaceC0831e = ((C0832f) arg.b).e;
                            if (!interfaceC0831e.f() || interfaceC0831e.c() <= 0 || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 6:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a6 = arg.b;
                        if ((c0822a6 instanceof E) && ((E) c0822a6).e.a() == 0) {
                            C c2 = ((E) arg.b).e;
                            if (c2.w() == FluidEvents$InstantCardModel.c) {
                                c2.getClass();
                            }
                        }
                        return false;
                    case 7:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a7 = arg.b;
                        return Boolean.valueOf((c0822a7 instanceof t) && ((t) c0822a7).e.u() > 0);
                    case 8:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a8 = arg.b;
                        if (!(c0822a8 instanceof N) || ((N) c0822a8).e.e()) {
                            z2 = false;
                        } else {
                            N n = (N) arg.b;
                            if (n.e.d() > 0 || n.e.a() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 9:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a9 = arg.b;
                        return Boolean.valueOf((c0822a9 instanceof M) && ((M) c0822a9).e.a() > 0);
                    case 10:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a10 = arg.b;
                        return Boolean.valueOf((c0822a10 instanceof z) && ((z) c0822a10).e.v() > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a11 = arg.b;
                        return Boolean.valueOf((c0822a11 instanceof C0829c) && ((C0829c) c0822a11).e.a() == 0 && ((C0829c) arg.b).e.a);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a12 = arg.b;
                        return Boolean.valueOf((c0822a12 instanceof C0830d) && ((C0830d) c0822a12).e.a() > 0 && !((C0830d) arg.b).e.g());
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a13 = arg.b;
                        return Boolean.valueOf((c0822a13 instanceof u) && !((u) c0822a13).e.e() && ((u) arg.b).e.u() == 0);
                    case 14:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a14 = arg.b;
                        return Boolean.valueOf((c0822a14 instanceof v) && ((v) c0822a14).e.a() == 0);
                    case 15:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a15 = arg.b;
                        return Boolean.valueOf((c0822a15 instanceof y) && !((y) c0822a15).e.e() && ((y) arg.b).e.a() > 0);
                    case 16:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a16 = arg.b;
                        return Boolean.valueOf((c0822a16 instanceof M) && ((M) c0822a16).e.a() > 0);
                    case 17:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a17 = arg.b;
                        return Boolean.valueOf((c0822a17 instanceof M) && ((M) c0822a17).e.a() > 0);
                    case 18:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a18 = arg.b;
                        return Boolean.valueOf((c0822a18 instanceof G) && ((G) c0822a18).e.a() > 0);
                    case 19:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a19 = arg.b;
                        return Boolean.valueOf((c0822a19 instanceof C0843q) && ((C0843q) c0822a19).e.a() == 0 && !((C0843q) arg.b).e.e());
                    case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a20 = arg.b;
                        return Boolean.valueOf((c0822a20 instanceof G) && ((G) c0822a20).e.a() == 0);
                    case 21:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a21 = arg.b;
                        return Boolean.valueOf((c0822a21 instanceof y) && !((y) c0822a21).e.e() && ((y) arg.b).e.a() == 0);
                    case 22:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a22 = arg.b;
                        return Boolean.valueOf((c0822a22 instanceof z) && ((z) c0822a22).e.v() > 0);
                    case 23:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a23 = arg.b;
                        return Boolean.valueOf((c0822a23 instanceof C0838l) && ((C0838l) c0822a23).e.u() > 0 && ((C0838l) arg.b).e.o() == 0);
                    case 24:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a24 = arg.b;
                        return Boolean.valueOf((c0822a24 instanceof t) && ((t) c0822a24).e.u() == 0);
                    case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a25 = arg.b;
                        return Boolean.valueOf((c0822a25 instanceof v) && ((v) c0822a25).e.a() == 0);
                    case 26:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a26 = arg.b;
                        return Boolean.valueOf((c0822a26 instanceof C0834h) && ((C0834h) c0822a26).e.a() == 0 && !((C0834h) arg.b).e.g());
                    case 27:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a27 = arg.b;
                        if ((c0822a27 instanceof E) && ((E) c0822a27).e.a() == 0) {
                            C c3 = ((E) arg.b).e;
                            if (c3.w() == FluidEvents$InstantCardModel.c) {
                                c3.getClass();
                            }
                        }
                        return false;
                    case 28:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a28 = arg.b;
                        if ((c0822a28 instanceof s) && ((s) c0822a28).e.u() > 0) {
                            z3 = ((s) arg.b).e.o() == 1;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a29 = arg.b;
                        return Boolean.valueOf((c0822a29 instanceof C0837k) && ((C0837k) c0822a29).e.b() && ((C0837k) arg.b).e.u() > 0);
                }
            }
        };
        Intrinsics.checkNotNullParameter(filter41, "filter");
        fVarE39.e = filter41;
        AbstractC0517rj.o("EVENT_CARD_TOUCH_OUT", fVarE39, "CARD_TO_START", "sceneName");
        fVarE39.g = "CARD_TO_START";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE40 = AbstractC0517rj.e(fVarE39, qVar, "CARD_TO_CAPSULE_BY_TOUCH_OUT", "name");
        fVarE40.b = "CARD_TO_CAPSULE_BY_TOUCH_OUT";
        Intrinsics.checkNotNullParameter("CARD_STATE", "source");
        fVarE40.c = "CARD_STATE";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "target");
        fVarE40.d = "CAPSULE_STATE";
        final int i22 = 1;
        Function filter42 = new Function() { // from class: com.oplus.systemui.plugins.seedling.statemachine.b
            /* JADX WARN: Code duplicated, block: B:202:0x0318  */
            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:233:0x0396  */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AnimatorSceneType animatorSceneType;
                boolean z;
                boolean z2;
                boolean z3;
                r arg = (r) obj;
                switch (i22) {
                    case 0:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        boolean z4 = false;
                        if (i.e(arg, false)) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                            AnimatorStatus animatorStatus = bVar.n;
                            boolean z5 = animatorStatus == AnimatorStatus.d && ((animatorSceneType = bVar.k) == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT);
                            o.t("StateMachine", "SeedlingStateMachine", "isCardToCapsuleTogglePhase last=" + bVar.k + " status=" + animatorStatus + " -> " + z5);
                            if (z5) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(z4);
                    case 1:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a = arg.b;
                        return Boolean.valueOf((c0822a instanceof u) && !((u) c0822a).e.e() && ((u) arg.b).e.u() > 0);
                    case 2:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a2 = arg.b;
                        return Boolean.valueOf((c0822a2 instanceof v) && ((v) c0822a2).e.a() > 0);
                    case 3:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a3 = arg.b;
                        return Boolean.valueOf((c0822a3 instanceof z) && ((z) c0822a3).e.v() > 0);
                    case 4:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a4 = arg.b;
                        return Boolean.valueOf((c0822a4 instanceof M) && ((M) c0822a4).e.a() == 0);
                    case 5:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a5 = arg.b;
                        if (!(c0822a5 instanceof C0832f) || ((C0832f) c0822a5).e.a() <= 0) {
                            z = false;
                        } else {
                            InterfaceC0831e interfaceC0831e = ((C0832f) arg.b).e;
                            if (!interfaceC0831e.f() || interfaceC0831e.c() <= 0 || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 6:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a6 = arg.b;
                        if ((c0822a6 instanceof E) && ((E) c0822a6).e.a() == 0) {
                            C c2 = ((E) arg.b).e;
                            if (c2.w() == FluidEvents$InstantCardModel.c) {
                                c2.getClass();
                            }
                        }
                        return false;
                    case 7:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a7 = arg.b;
                        return Boolean.valueOf((c0822a7 instanceof t) && ((t) c0822a7).e.u() > 0);
                    case 8:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a8 = arg.b;
                        if (!(c0822a8 instanceof N) || ((N) c0822a8).e.e()) {
                            z2 = false;
                        } else {
                            N n = (N) arg.b;
                            if (n.e.d() > 0 || n.e.a() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 9:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a9 = arg.b;
                        return Boolean.valueOf((c0822a9 instanceof M) && ((M) c0822a9).e.a() > 0);
                    case 10:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a10 = arg.b;
                        return Boolean.valueOf((c0822a10 instanceof z) && ((z) c0822a10).e.v() > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a11 = arg.b;
                        return Boolean.valueOf((c0822a11 instanceof C0829c) && ((C0829c) c0822a11).e.a() == 0 && ((C0829c) arg.b).e.a);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a12 = arg.b;
                        return Boolean.valueOf((c0822a12 instanceof C0830d) && ((C0830d) c0822a12).e.a() > 0 && !((C0830d) arg.b).e.g());
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a13 = arg.b;
                        return Boolean.valueOf((c0822a13 instanceof u) && !((u) c0822a13).e.e() && ((u) arg.b).e.u() == 0);
                    case 14:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a14 = arg.b;
                        return Boolean.valueOf((c0822a14 instanceof v) && ((v) c0822a14).e.a() == 0);
                    case 15:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a15 = arg.b;
                        return Boolean.valueOf((c0822a15 instanceof y) && !((y) c0822a15).e.e() && ((y) arg.b).e.a() > 0);
                    case 16:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a16 = arg.b;
                        return Boolean.valueOf((c0822a16 instanceof M) && ((M) c0822a16).e.a() > 0);
                    case 17:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a17 = arg.b;
                        return Boolean.valueOf((c0822a17 instanceof M) && ((M) c0822a17).e.a() > 0);
                    case 18:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a18 = arg.b;
                        return Boolean.valueOf((c0822a18 instanceof G) && ((G) c0822a18).e.a() > 0);
                    case 19:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a19 = arg.b;
                        return Boolean.valueOf((c0822a19 instanceof C0843q) && ((C0843q) c0822a19).e.a() == 0 && !((C0843q) arg.b).e.e());
                    case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a20 = arg.b;
                        return Boolean.valueOf((c0822a20 instanceof G) && ((G) c0822a20).e.a() == 0);
                    case 21:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a21 = arg.b;
                        return Boolean.valueOf((c0822a21 instanceof y) && !((y) c0822a21).e.e() && ((y) arg.b).e.a() == 0);
                    case 22:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a22 = arg.b;
                        return Boolean.valueOf((c0822a22 instanceof z) && ((z) c0822a22).e.v() > 0);
                    case 23:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a23 = arg.b;
                        return Boolean.valueOf((c0822a23 instanceof C0838l) && ((C0838l) c0822a23).e.u() > 0 && ((C0838l) arg.b).e.o() == 0);
                    case 24:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a24 = arg.b;
                        return Boolean.valueOf((c0822a24 instanceof t) && ((t) c0822a24).e.u() == 0);
                    case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a25 = arg.b;
                        return Boolean.valueOf((c0822a25 instanceof v) && ((v) c0822a25).e.a() == 0);
                    case 26:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a26 = arg.b;
                        return Boolean.valueOf((c0822a26 instanceof C0834h) && ((C0834h) c0822a26).e.a() == 0 && !((C0834h) arg.b).e.g());
                    case 27:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a27 = arg.b;
                        if ((c0822a27 instanceof E) && ((E) c0822a27).e.a() == 0) {
                            C c3 = ((E) arg.b).e;
                            if (c3.w() == FluidEvents$InstantCardModel.c) {
                                c3.getClass();
                            }
                        }
                        return false;
                    case 28:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a28 = arg.b;
                        if ((c0822a28 instanceof s) && ((s) c0822a28).e.u() > 0) {
                            z3 = ((s) arg.b).e.o() == 1;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a29 = arg.b;
                        return Boolean.valueOf((c0822a29 instanceof C0837k) && ((C0837k) c0822a29).e.b() && ((C0837k) arg.b).e.u() > 0);
                }
            }
        };
        Intrinsics.checkNotNullParameter(filter42, "filter");
        fVarE40.e = filter42;
        AbstractC0517rj.o("EVENT_CARD_TOUCH_OUT", fVarE40, "CARD_TO_CAPSULE", "sceneName");
        fVarE40.g = "CARD_TO_CAPSULE";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE41 = AbstractC0517rj.e(fVarE40, qVar, "CARD_TO_START_BY_WINDOW_STATE", "name");
        fVarE41.b = "CARD_TO_START_BY_WINDOW_STATE";
        Intrinsics.checkNotNullParameter("CARD_STATE", "source");
        fVarE41.c = "CARD_STATE";
        Intrinsics.checkNotNullParameter("START_STATE", "target");
        fVarE41.d = "START_STATE";
        C0607up filter43 = new C0607up(24);
        Intrinsics.checkNotNullParameter(filter43, "filter");
        fVarE41.e = filter43;
        AbstractC0517rj.o("EVENT_WINDOW_STATE", fVarE41, "CARD_TO_START", "sceneName");
        fVarE41.g = "CARD_TO_START";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE42 = AbstractC0517rj.e(fVarE41, qVar, "CARD_TO_START_BY_WINDOW_STATE", "name");
        fVarE42.b = "CARD_TO_START_BY_WINDOW_STATE";
        Intrinsics.checkNotNullParameter("CARD_STATE", "source");
        fVarE42.c = "CARD_STATE";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "target");
        fVarE42.d = "CAPSULE_STATE";
        C0607up filter44 = new C0607up(15);
        Intrinsics.checkNotNullParameter(filter44, "filter");
        fVarE42.e = filter44;
        AbstractC0517rj.o("EVENT_WINDOW_STATE", fVarE42, "CARD_TO_CAPSULE", "sceneName");
        fVarE42.g = "CARD_TO_CAPSULE";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE43 = AbstractC0517rj.e(fVarE42, qVar, "CARD_TO_START_BY_BOTTOM_SWIPE", "name");
        fVarE43.b = "CARD_TO_START_BY_BOTTOM_SWIPE";
        Intrinsics.checkNotNullParameter("CARD_STATE", "source");
        fVarE43.c = "CARD_STATE";
        Intrinsics.checkNotNullParameter("START_STATE", "target");
        fVarE43.d = "START_STATE";
        C0607up filter45 = new C0607up(6);
        Intrinsics.checkNotNullParameter(filter45, "filter");
        fVarE43.e = filter45;
        AbstractC0517rj.o("EVENT_CARD_BOTTOM_SWIPE", fVarE43, "CARD_TO_START", "sceneName");
        fVarE43.g = "CARD_TO_START";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE44 = AbstractC0517rj.e(fVarE43, qVar, "CARD_TO_CAPSULE_BY_BOTTOM_SWIPE", "name");
        fVarE44.b = "CARD_TO_CAPSULE_BY_BOTTOM_SWIPE";
        Intrinsics.checkNotNullParameter("CARD_STATE", "source");
        fVarE44.c = "CARD_STATE";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "target");
        fVarE44.d = "CAPSULE_STATE";
        C0607up filter46 = new C0607up(29);
        Intrinsics.checkNotNullParameter(filter46, "filter");
        fVarE44.e = filter46;
        AbstractC0517rj.o("EVENT_CARD_BOTTOM_SWIPE", fVarE44, "CARD_TO_CAPSULE", "sceneName");
        fVarE44.g = "CARD_TO_CAPSULE";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE45 = AbstractC0517rj.e(fVarE44, qVar, "CARD_TO_START_BY_DATA", "name");
        fVarE45.b = "CARD_TO_START_BY_DATA";
        Intrinsics.checkNotNullParameter("CARD_STATE", "source");
        fVarE45.c = "CARD_STATE";
        Intrinsics.checkNotNullParameter("START_STATE", "target");
        fVarE45.d = "START_STATE";
        d filter47 = new d(2);
        Intrinsics.checkNotNullParameter(filter47, "filter");
        fVarE45.e = filter47;
        AbstractC0517rj.o("EVENT_DATA_CARDS", fVarE45, "CARD_TO_START", "sceneName");
        fVarE45.g = "CARD_TO_START";
        fVarE45.a();
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVar3 = new com.oplus.systemui.plugins.seedling.statemachine.animation.f(qVar);
        Intrinsics.checkNotNullParameter("CARD_TO_CAPSULE_BY_DATA", "name");
        fVar3.b = "CARD_TO_CAPSULE_BY_DATA";
        Intrinsics.checkNotNullParameter("CARD_STATE", "source");
        fVar3.c = "CARD_STATE";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "target");
        fVar3.d = "CAPSULE_STATE";
        final int i23 = 23;
        Function filter48 = new Function() { // from class: com.oplus.systemui.plugins.seedling.statemachine.b
            /* JADX WARN: Code duplicated, block: B:202:0x0318  */
            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:233:0x0396  */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AnimatorSceneType animatorSceneType;
                boolean z;
                boolean z2;
                boolean z3;
                r arg = (r) obj;
                switch (i23) {
                    case 0:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        boolean z4 = false;
                        if (i.e(arg, false)) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                            AnimatorStatus animatorStatus = bVar.n;
                            boolean z5 = animatorStatus == AnimatorStatus.d && ((animatorSceneType = bVar.k) == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT);
                            o.t("StateMachine", "SeedlingStateMachine", "isCardToCapsuleTogglePhase last=" + bVar.k + " status=" + animatorStatus + " -> " + z5);
                            if (z5) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(z4);
                    case 1:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a = arg.b;
                        return Boolean.valueOf((c0822a instanceof u) && !((u) c0822a).e.e() && ((u) arg.b).e.u() > 0);
                    case 2:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a2 = arg.b;
                        return Boolean.valueOf((c0822a2 instanceof v) && ((v) c0822a2).e.a() > 0);
                    case 3:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a3 = arg.b;
                        return Boolean.valueOf((c0822a3 instanceof z) && ((z) c0822a3).e.v() > 0);
                    case 4:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a4 = arg.b;
                        return Boolean.valueOf((c0822a4 instanceof M) && ((M) c0822a4).e.a() == 0);
                    case 5:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a5 = arg.b;
                        if (!(c0822a5 instanceof C0832f) || ((C0832f) c0822a5).e.a() <= 0) {
                            z = false;
                        } else {
                            InterfaceC0831e interfaceC0831e = ((C0832f) arg.b).e;
                            if (!interfaceC0831e.f() || interfaceC0831e.c() <= 0 || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 6:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a6 = arg.b;
                        if ((c0822a6 instanceof E) && ((E) c0822a6).e.a() == 0) {
                            C c2 = ((E) arg.b).e;
                            if (c2.w() == FluidEvents$InstantCardModel.c) {
                                c2.getClass();
                            }
                        }
                        return false;
                    case 7:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a7 = arg.b;
                        return Boolean.valueOf((c0822a7 instanceof t) && ((t) c0822a7).e.u() > 0);
                    case 8:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a8 = arg.b;
                        if (!(c0822a8 instanceof N) || ((N) c0822a8).e.e()) {
                            z2 = false;
                        } else {
                            N n = (N) arg.b;
                            if (n.e.d() > 0 || n.e.a() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 9:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a9 = arg.b;
                        return Boolean.valueOf((c0822a9 instanceof M) && ((M) c0822a9).e.a() > 0);
                    case 10:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a10 = arg.b;
                        return Boolean.valueOf((c0822a10 instanceof z) && ((z) c0822a10).e.v() > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a11 = arg.b;
                        return Boolean.valueOf((c0822a11 instanceof C0829c) && ((C0829c) c0822a11).e.a() == 0 && ((C0829c) arg.b).e.a);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a12 = arg.b;
                        return Boolean.valueOf((c0822a12 instanceof C0830d) && ((C0830d) c0822a12).e.a() > 0 && !((C0830d) arg.b).e.g());
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a13 = arg.b;
                        return Boolean.valueOf((c0822a13 instanceof u) && !((u) c0822a13).e.e() && ((u) arg.b).e.u() == 0);
                    case 14:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a14 = arg.b;
                        return Boolean.valueOf((c0822a14 instanceof v) && ((v) c0822a14).e.a() == 0);
                    case 15:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a15 = arg.b;
                        return Boolean.valueOf((c0822a15 instanceof y) && !((y) c0822a15).e.e() && ((y) arg.b).e.a() > 0);
                    case 16:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a16 = arg.b;
                        return Boolean.valueOf((c0822a16 instanceof M) && ((M) c0822a16).e.a() > 0);
                    case 17:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a17 = arg.b;
                        return Boolean.valueOf((c0822a17 instanceof M) && ((M) c0822a17).e.a() > 0);
                    case 18:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a18 = arg.b;
                        return Boolean.valueOf((c0822a18 instanceof G) && ((G) c0822a18).e.a() > 0);
                    case 19:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a19 = arg.b;
                        return Boolean.valueOf((c0822a19 instanceof C0843q) && ((C0843q) c0822a19).e.a() == 0 && !((C0843q) arg.b).e.e());
                    case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a20 = arg.b;
                        return Boolean.valueOf((c0822a20 instanceof G) && ((G) c0822a20).e.a() == 0);
                    case 21:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a21 = arg.b;
                        return Boolean.valueOf((c0822a21 instanceof y) && !((y) c0822a21).e.e() && ((y) arg.b).e.a() == 0);
                    case 22:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a22 = arg.b;
                        return Boolean.valueOf((c0822a22 instanceof z) && ((z) c0822a22).e.v() > 0);
                    case 23:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a23 = arg.b;
                        return Boolean.valueOf((c0822a23 instanceof C0838l) && ((C0838l) c0822a23).e.u() > 0 && ((C0838l) arg.b).e.o() == 0);
                    case 24:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a24 = arg.b;
                        return Boolean.valueOf((c0822a24 instanceof t) && ((t) c0822a24).e.u() == 0);
                    case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a25 = arg.b;
                        return Boolean.valueOf((c0822a25 instanceof v) && ((v) c0822a25).e.a() == 0);
                    case 26:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a26 = arg.b;
                        return Boolean.valueOf((c0822a26 instanceof C0834h) && ((C0834h) c0822a26).e.a() == 0 && !((C0834h) arg.b).e.g());
                    case 27:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a27 = arg.b;
                        if ((c0822a27 instanceof E) && ((E) c0822a27).e.a() == 0) {
                            C c3 = ((E) arg.b).e;
                            if (c3.w() == FluidEvents$InstantCardModel.c) {
                                c3.getClass();
                            }
                        }
                        return false;
                    case 28:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a28 = arg.b;
                        if ((c0822a28 instanceof s) && ((s) c0822a28).e.u() > 0) {
                            z3 = ((s) arg.b).e.o() == 1;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a29 = arg.b;
                        return Boolean.valueOf((c0822a29 instanceof C0837k) && ((C0837k) c0822a29).e.b() && ((C0837k) arg.b).e.u() > 0);
                }
            }
        };
        Intrinsics.checkNotNullParameter(filter48, "filter");
        fVar3.e = filter48;
        AbstractC0517rj.o("EVENT_DATA_CARDS", fVar3, "CARD_TO_CAPSULE", "sceneName");
        fVar3.g = "CARD_TO_CAPSULE";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE46 = AbstractC0517rj.e(fVar3, qVar, "CARD_TO_START_BY_EXPAND", "name");
        fVarE46.b = "CARD_TO_START_BY_EXPAND";
        Intrinsics.checkNotNullParameter("CARD_STATE", "source");
        fVarE46.c = "CARD_STATE";
        Intrinsics.checkNotNullParameter("START_STATE", "target");
        fVarE46.d = "START_STATE";
        final int i24 = 21;
        Function filter49 = new Function() { // from class: com.oplus.systemui.plugins.seedling.statemachine.b
            /* JADX WARN: Code duplicated, block: B:202:0x0318  */
            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:233:0x0396  */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AnimatorSceneType animatorSceneType;
                boolean z;
                boolean z2;
                boolean z3;
                r arg = (r) obj;
                switch (i24) {
                    case 0:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        boolean z4 = false;
                        if (i.e(arg, false)) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                            AnimatorStatus animatorStatus = bVar.n;
                            boolean z5 = animatorStatus == AnimatorStatus.d && ((animatorSceneType = bVar.k) == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT);
                            o.t("StateMachine", "SeedlingStateMachine", "isCardToCapsuleTogglePhase last=" + bVar.k + " status=" + animatorStatus + " -> " + z5);
                            if (z5) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(z4);
                    case 1:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a = arg.b;
                        return Boolean.valueOf((c0822a instanceof u) && !((u) c0822a).e.e() && ((u) arg.b).e.u() > 0);
                    case 2:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a2 = arg.b;
                        return Boolean.valueOf((c0822a2 instanceof v) && ((v) c0822a2).e.a() > 0);
                    case 3:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a3 = arg.b;
                        return Boolean.valueOf((c0822a3 instanceof z) && ((z) c0822a3).e.v() > 0);
                    case 4:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a4 = arg.b;
                        return Boolean.valueOf((c0822a4 instanceof M) && ((M) c0822a4).e.a() == 0);
                    case 5:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a5 = arg.b;
                        if (!(c0822a5 instanceof C0832f) || ((C0832f) c0822a5).e.a() <= 0) {
                            z = false;
                        } else {
                            InterfaceC0831e interfaceC0831e = ((C0832f) arg.b).e;
                            if (!interfaceC0831e.f() || interfaceC0831e.c() <= 0 || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 6:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a6 = arg.b;
                        if ((c0822a6 instanceof E) && ((E) c0822a6).e.a() == 0) {
                            C c2 = ((E) arg.b).e;
                            if (c2.w() == FluidEvents$InstantCardModel.c) {
                                c2.getClass();
                            }
                        }
                        return false;
                    case 7:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a7 = arg.b;
                        return Boolean.valueOf((c0822a7 instanceof t) && ((t) c0822a7).e.u() > 0);
                    case 8:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a8 = arg.b;
                        if (!(c0822a8 instanceof N) || ((N) c0822a8).e.e()) {
                            z2 = false;
                        } else {
                            N n = (N) arg.b;
                            if (n.e.d() > 0 || n.e.a() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 9:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a9 = arg.b;
                        return Boolean.valueOf((c0822a9 instanceof M) && ((M) c0822a9).e.a() > 0);
                    case 10:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a10 = arg.b;
                        return Boolean.valueOf((c0822a10 instanceof z) && ((z) c0822a10).e.v() > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a11 = arg.b;
                        return Boolean.valueOf((c0822a11 instanceof C0829c) && ((C0829c) c0822a11).e.a() == 0 && ((C0829c) arg.b).e.a);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a12 = arg.b;
                        return Boolean.valueOf((c0822a12 instanceof C0830d) && ((C0830d) c0822a12).e.a() > 0 && !((C0830d) arg.b).e.g());
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a13 = arg.b;
                        return Boolean.valueOf((c0822a13 instanceof u) && !((u) c0822a13).e.e() && ((u) arg.b).e.u() == 0);
                    case 14:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a14 = arg.b;
                        return Boolean.valueOf((c0822a14 instanceof v) && ((v) c0822a14).e.a() == 0);
                    case 15:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a15 = arg.b;
                        return Boolean.valueOf((c0822a15 instanceof y) && !((y) c0822a15).e.e() && ((y) arg.b).e.a() > 0);
                    case 16:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a16 = arg.b;
                        return Boolean.valueOf((c0822a16 instanceof M) && ((M) c0822a16).e.a() > 0);
                    case 17:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a17 = arg.b;
                        return Boolean.valueOf((c0822a17 instanceof M) && ((M) c0822a17).e.a() > 0);
                    case 18:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a18 = arg.b;
                        return Boolean.valueOf((c0822a18 instanceof G) && ((G) c0822a18).e.a() > 0);
                    case 19:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a19 = arg.b;
                        return Boolean.valueOf((c0822a19 instanceof C0843q) && ((C0843q) c0822a19).e.a() == 0 && !((C0843q) arg.b).e.e());
                    case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a20 = arg.b;
                        return Boolean.valueOf((c0822a20 instanceof G) && ((G) c0822a20).e.a() == 0);
                    case 21:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a21 = arg.b;
                        return Boolean.valueOf((c0822a21 instanceof y) && !((y) c0822a21).e.e() && ((y) arg.b).e.a() == 0);
                    case 22:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a22 = arg.b;
                        return Boolean.valueOf((c0822a22 instanceof z) && ((z) c0822a22).e.v() > 0);
                    case 23:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a23 = arg.b;
                        return Boolean.valueOf((c0822a23 instanceof C0838l) && ((C0838l) c0822a23).e.u() > 0 && ((C0838l) arg.b).e.o() == 0);
                    case 24:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a24 = arg.b;
                        return Boolean.valueOf((c0822a24 instanceof t) && ((t) c0822a24).e.u() == 0);
                    case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a25 = arg.b;
                        return Boolean.valueOf((c0822a25 instanceof v) && ((v) c0822a25).e.a() == 0);
                    case 26:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a26 = arg.b;
                        return Boolean.valueOf((c0822a26 instanceof C0834h) && ((C0834h) c0822a26).e.a() == 0 && !((C0834h) arg.b).e.g());
                    case 27:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a27 = arg.b;
                        if ((c0822a27 instanceof E) && ((E) c0822a27).e.a() == 0) {
                            C c3 = ((E) arg.b).e;
                            if (c3.w() == FluidEvents$InstantCardModel.c) {
                                c3.getClass();
                            }
                        }
                        return false;
                    case 28:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a28 = arg.b;
                        if ((c0822a28 instanceof s) && ((s) c0822a28).e.u() > 0) {
                            z3 = ((s) arg.b).e.o() == 1;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a29 = arg.b;
                        return Boolean.valueOf((c0822a29 instanceof C0837k) && ((C0837k) c0822a29).e.b() && ((C0837k) arg.b).e.u() > 0);
                }
            }
        };
        Intrinsics.checkNotNullParameter(filter49, "filter");
        fVarE46.e = filter49;
        AbstractC0517rj.o("EVENT_EXPAND", fVarE46, "CARD_TO_START", "sceneName");
        fVarE46.g = "CARD_TO_START";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE47 = AbstractC0517rj.e(fVarE46, qVar, "CARD_TO_CAPSULE_BY_EXPAND", "name");
        fVarE47.b = "CARD_TO_CAPSULE_BY_EXPAND";
        Intrinsics.checkNotNullParameter("CARD_STATE", "source");
        fVarE47.c = "CARD_STATE";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "target");
        fVarE47.d = "CAPSULE_STATE";
        final int i25 = 15;
        Function filter50 = new Function() { // from class: com.oplus.systemui.plugins.seedling.statemachine.b
            /* JADX WARN: Code duplicated, block: B:202:0x0318  */
            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:233:0x0396  */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AnimatorSceneType animatorSceneType;
                boolean z;
                boolean z2;
                boolean z3;
                r arg = (r) obj;
                switch (i25) {
                    case 0:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        boolean z4 = false;
                        if (i.e(arg, false)) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                            AnimatorStatus animatorStatus = bVar.n;
                            boolean z5 = animatorStatus == AnimatorStatus.d && ((animatorSceneType = bVar.k) == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT);
                            o.t("StateMachine", "SeedlingStateMachine", "isCardToCapsuleTogglePhase last=" + bVar.k + " status=" + animatorStatus + " -> " + z5);
                            if (z5) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(z4);
                    case 1:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a = arg.b;
                        return Boolean.valueOf((c0822a instanceof u) && !((u) c0822a).e.e() && ((u) arg.b).e.u() > 0);
                    case 2:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a2 = arg.b;
                        return Boolean.valueOf((c0822a2 instanceof v) && ((v) c0822a2).e.a() > 0);
                    case 3:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a3 = arg.b;
                        return Boolean.valueOf((c0822a3 instanceof z) && ((z) c0822a3).e.v() > 0);
                    case 4:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a4 = arg.b;
                        return Boolean.valueOf((c0822a4 instanceof M) && ((M) c0822a4).e.a() == 0);
                    case 5:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a5 = arg.b;
                        if (!(c0822a5 instanceof C0832f) || ((C0832f) c0822a5).e.a() <= 0) {
                            z = false;
                        } else {
                            InterfaceC0831e interfaceC0831e = ((C0832f) arg.b).e;
                            if (!interfaceC0831e.f() || interfaceC0831e.c() <= 0 || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 6:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a6 = arg.b;
                        if ((c0822a6 instanceof E) && ((E) c0822a6).e.a() == 0) {
                            C c2 = ((E) arg.b).e;
                            if (c2.w() == FluidEvents$InstantCardModel.c) {
                                c2.getClass();
                            }
                        }
                        return false;
                    case 7:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a7 = arg.b;
                        return Boolean.valueOf((c0822a7 instanceof t) && ((t) c0822a7).e.u() > 0);
                    case 8:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a8 = arg.b;
                        if (!(c0822a8 instanceof N) || ((N) c0822a8).e.e()) {
                            z2 = false;
                        } else {
                            N n = (N) arg.b;
                            if (n.e.d() > 0 || n.e.a() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 9:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a9 = arg.b;
                        return Boolean.valueOf((c0822a9 instanceof M) && ((M) c0822a9).e.a() > 0);
                    case 10:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a10 = arg.b;
                        return Boolean.valueOf((c0822a10 instanceof z) && ((z) c0822a10).e.v() > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a11 = arg.b;
                        return Boolean.valueOf((c0822a11 instanceof C0829c) && ((C0829c) c0822a11).e.a() == 0 && ((C0829c) arg.b).e.a);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a12 = arg.b;
                        return Boolean.valueOf((c0822a12 instanceof C0830d) && ((C0830d) c0822a12).e.a() > 0 && !((C0830d) arg.b).e.g());
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a13 = arg.b;
                        return Boolean.valueOf((c0822a13 instanceof u) && !((u) c0822a13).e.e() && ((u) arg.b).e.u() == 0);
                    case 14:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a14 = arg.b;
                        return Boolean.valueOf((c0822a14 instanceof v) && ((v) c0822a14).e.a() == 0);
                    case 15:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a15 = arg.b;
                        return Boolean.valueOf((c0822a15 instanceof y) && !((y) c0822a15).e.e() && ((y) arg.b).e.a() > 0);
                    case 16:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a16 = arg.b;
                        return Boolean.valueOf((c0822a16 instanceof M) && ((M) c0822a16).e.a() > 0);
                    case 17:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a17 = arg.b;
                        return Boolean.valueOf((c0822a17 instanceof M) && ((M) c0822a17).e.a() > 0);
                    case 18:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a18 = arg.b;
                        return Boolean.valueOf((c0822a18 instanceof G) && ((G) c0822a18).e.a() > 0);
                    case 19:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a19 = arg.b;
                        return Boolean.valueOf((c0822a19 instanceof C0843q) && ((C0843q) c0822a19).e.a() == 0 && !((C0843q) arg.b).e.e());
                    case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a20 = arg.b;
                        return Boolean.valueOf((c0822a20 instanceof G) && ((G) c0822a20).e.a() == 0);
                    case 21:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a21 = arg.b;
                        return Boolean.valueOf((c0822a21 instanceof y) && !((y) c0822a21).e.e() && ((y) arg.b).e.a() == 0);
                    case 22:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a22 = arg.b;
                        return Boolean.valueOf((c0822a22 instanceof z) && ((z) c0822a22).e.v() > 0);
                    case 23:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a23 = arg.b;
                        return Boolean.valueOf((c0822a23 instanceof C0838l) && ((C0838l) c0822a23).e.u() > 0 && ((C0838l) arg.b).e.o() == 0);
                    case 24:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a24 = arg.b;
                        return Boolean.valueOf((c0822a24 instanceof t) && ((t) c0822a24).e.u() == 0);
                    case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a25 = arg.b;
                        return Boolean.valueOf((c0822a25 instanceof v) && ((v) c0822a25).e.a() == 0);
                    case 26:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a26 = arg.b;
                        return Boolean.valueOf((c0822a26 instanceof C0834h) && ((C0834h) c0822a26).e.a() == 0 && !((C0834h) arg.b).e.g());
                    case 27:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a27 = arg.b;
                        if ((c0822a27 instanceof E) && ((E) c0822a27).e.a() == 0) {
                            C c3 = ((E) arg.b).e;
                            if (c3.w() == FluidEvents$InstantCardModel.c) {
                                c3.getClass();
                            }
                        }
                        return false;
                    case 28:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a28 = arg.b;
                        if ((c0822a28 instanceof s) && ((s) c0822a28).e.u() > 0) {
                            z3 = ((s) arg.b).e.o() == 1;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a29 = arg.b;
                        return Boolean.valueOf((c0822a29 instanceof C0837k) && ((C0837k) c0822a29).e.b() && ((C0837k) arg.b).e.u() > 0);
                }
            }
        };
        Intrinsics.checkNotNullParameter(filter50, "filter");
        fVarE47.e = filter50;
        AbstractC0517rj.o("EVENT_EXPAND", fVarE47, "CARD_TO_CAPSULE", "sceneName");
        fVarE47.g = "CARD_TO_CAPSULE";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE48 = AbstractC0517rj.e(fVarE47, qVar, "CARD_TO_CAPSULE_BY_SHRINK", "name");
        fVarE48.b = "CARD_TO_CAPSULE_BY_SHRINK";
        Intrinsics.checkNotNullParameter("CARD_STATE", "source");
        fVarE48.c = "CARD_STATE";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "target");
        fVarE48.d = "CAPSULE_STATE";
        final int i26 = 8;
        Function filter51 = new Function() { // from class: com.oplus.systemui.plugins.seedling.statemachine.b
            /* JADX WARN: Code duplicated, block: B:202:0x0318  */
            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:233:0x0396  */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AnimatorSceneType animatorSceneType;
                boolean z;
                boolean z2;
                boolean z3;
                r arg = (r) obj;
                switch (i26) {
                    case 0:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        boolean z4 = false;
                        if (i.e(arg, false)) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                            AnimatorStatus animatorStatus = bVar.n;
                            boolean z5 = animatorStatus == AnimatorStatus.d && ((animatorSceneType = bVar.k) == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT);
                            o.t("StateMachine", "SeedlingStateMachine", "isCardToCapsuleTogglePhase last=" + bVar.k + " status=" + animatorStatus + " -> " + z5);
                            if (z5) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(z4);
                    case 1:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a = arg.b;
                        return Boolean.valueOf((c0822a instanceof u) && !((u) c0822a).e.e() && ((u) arg.b).e.u() > 0);
                    case 2:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a2 = arg.b;
                        return Boolean.valueOf((c0822a2 instanceof v) && ((v) c0822a2).e.a() > 0);
                    case 3:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a3 = arg.b;
                        return Boolean.valueOf((c0822a3 instanceof z) && ((z) c0822a3).e.v() > 0);
                    case 4:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a4 = arg.b;
                        return Boolean.valueOf((c0822a4 instanceof M) && ((M) c0822a4).e.a() == 0);
                    case 5:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a5 = arg.b;
                        if (!(c0822a5 instanceof C0832f) || ((C0832f) c0822a5).e.a() <= 0) {
                            z = false;
                        } else {
                            InterfaceC0831e interfaceC0831e = ((C0832f) arg.b).e;
                            if (!interfaceC0831e.f() || interfaceC0831e.c() <= 0 || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 6:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a6 = arg.b;
                        if ((c0822a6 instanceof E) && ((E) c0822a6).e.a() == 0) {
                            C c2 = ((E) arg.b).e;
                            if (c2.w() == FluidEvents$InstantCardModel.c) {
                                c2.getClass();
                            }
                        }
                        return false;
                    case 7:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a7 = arg.b;
                        return Boolean.valueOf((c0822a7 instanceof t) && ((t) c0822a7).e.u() > 0);
                    case 8:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a8 = arg.b;
                        if (!(c0822a8 instanceof N) || ((N) c0822a8).e.e()) {
                            z2 = false;
                        } else {
                            N n = (N) arg.b;
                            if (n.e.d() > 0 || n.e.a() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 9:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a9 = arg.b;
                        return Boolean.valueOf((c0822a9 instanceof M) && ((M) c0822a9).e.a() > 0);
                    case 10:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a10 = arg.b;
                        return Boolean.valueOf((c0822a10 instanceof z) && ((z) c0822a10).e.v() > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a11 = arg.b;
                        return Boolean.valueOf((c0822a11 instanceof C0829c) && ((C0829c) c0822a11).e.a() == 0 && ((C0829c) arg.b).e.a);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a12 = arg.b;
                        return Boolean.valueOf((c0822a12 instanceof C0830d) && ((C0830d) c0822a12).e.a() > 0 && !((C0830d) arg.b).e.g());
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a13 = arg.b;
                        return Boolean.valueOf((c0822a13 instanceof u) && !((u) c0822a13).e.e() && ((u) arg.b).e.u() == 0);
                    case 14:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a14 = arg.b;
                        return Boolean.valueOf((c0822a14 instanceof v) && ((v) c0822a14).e.a() == 0);
                    case 15:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a15 = arg.b;
                        return Boolean.valueOf((c0822a15 instanceof y) && !((y) c0822a15).e.e() && ((y) arg.b).e.a() > 0);
                    case 16:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a16 = arg.b;
                        return Boolean.valueOf((c0822a16 instanceof M) && ((M) c0822a16).e.a() > 0);
                    case 17:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a17 = arg.b;
                        return Boolean.valueOf((c0822a17 instanceof M) && ((M) c0822a17).e.a() > 0);
                    case 18:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a18 = arg.b;
                        return Boolean.valueOf((c0822a18 instanceof G) && ((G) c0822a18).e.a() > 0);
                    case 19:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a19 = arg.b;
                        return Boolean.valueOf((c0822a19 instanceof C0843q) && ((C0843q) c0822a19).e.a() == 0 && !((C0843q) arg.b).e.e());
                    case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a20 = arg.b;
                        return Boolean.valueOf((c0822a20 instanceof G) && ((G) c0822a20).e.a() == 0);
                    case 21:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a21 = arg.b;
                        return Boolean.valueOf((c0822a21 instanceof y) && !((y) c0822a21).e.e() && ((y) arg.b).e.a() == 0);
                    case 22:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a22 = arg.b;
                        return Boolean.valueOf((c0822a22 instanceof z) && ((z) c0822a22).e.v() > 0);
                    case 23:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a23 = arg.b;
                        return Boolean.valueOf((c0822a23 instanceof C0838l) && ((C0838l) c0822a23).e.u() > 0 && ((C0838l) arg.b).e.o() == 0);
                    case 24:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a24 = arg.b;
                        return Boolean.valueOf((c0822a24 instanceof t) && ((t) c0822a24).e.u() == 0);
                    case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a25 = arg.b;
                        return Boolean.valueOf((c0822a25 instanceof v) && ((v) c0822a25).e.a() == 0);
                    case 26:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a26 = arg.b;
                        return Boolean.valueOf((c0822a26 instanceof C0834h) && ((C0834h) c0822a26).e.a() == 0 && !((C0834h) arg.b).e.g());
                    case 27:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a27 = arg.b;
                        if ((c0822a27 instanceof E) && ((E) c0822a27).e.a() == 0) {
                            C c3 = ((E) arg.b).e;
                            if (c3.w() == FluidEvents$InstantCardModel.c) {
                                c3.getClass();
                            }
                        }
                        return false;
                    case 28:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a28 = arg.b;
                        if ((c0822a28 instanceof s) && ((s) c0822a28).e.u() > 0) {
                            z3 = ((s) arg.b).e.o() == 1;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a29 = arg.b;
                        return Boolean.valueOf((c0822a29 instanceof C0837k) && ((C0837k) c0822a29).e.b() && ((C0837k) arg.b).e.u() > 0);
                }
            }
        };
        Intrinsics.checkNotNullParameter(filter51, "filter");
        fVarE48.e = filter51;
        AbstractC0517rj.o("EVENT_SHRINK", fVarE48, "CARD_TO_CAPSULE", "sceneName");
        fVarE48.g = "CARD_TO_CAPSULE";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE49 = AbstractC0517rj.e(fVarE48, qVar, "CARD_TO_START_BY_SHRINK", "name");
        fVarE49.b = "CARD_TO_START_BY_SHRINK";
        Intrinsics.checkNotNullParameter("CARD_STATE", "source");
        fVarE49.c = "CARD_STATE";
        Intrinsics.checkNotNullParameter("START_STATE", "target");
        fVarE49.d = "START_STATE";
        d filter52 = new d(0);
        Intrinsics.checkNotNullParameter(filter52, "filter");
        fVarE49.e = filter52;
        AbstractC0517rj.o("EVENT_SHRINK", fVarE49, "CARD_TO_START", "sceneName");
        fVarE49.g = "CARD_TO_START";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE50 = AbstractC0517rj.e(fVarE49, qVar, "CARD_TO_START_BY_NOTIFICATION", "name");
        fVarE50.b = "CARD_TO_START_BY_NOTIFICATION";
        Intrinsics.checkNotNullParameter("CARD_STATE", "source");
        fVarE50.c = "CARD_STATE";
        Intrinsics.checkNotNullParameter("START_STATE", "target");
        fVarE50.d = "START_STATE";
        final int i27 = 19;
        Function filter53 = new Function() { // from class: com.oplus.systemui.plugins.seedling.statemachine.b
            /* JADX WARN: Code duplicated, block: B:202:0x0318  */
            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:233:0x0396  */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AnimatorSceneType animatorSceneType;
                boolean z;
                boolean z2;
                boolean z3;
                r arg = (r) obj;
                switch (i27) {
                    case 0:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        boolean z4 = false;
                        if (i.e(arg, false)) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                            AnimatorStatus animatorStatus = bVar.n;
                            boolean z5 = animatorStatus == AnimatorStatus.d && ((animatorSceneType = bVar.k) == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT);
                            o.t("StateMachine", "SeedlingStateMachine", "isCardToCapsuleTogglePhase last=" + bVar.k + " status=" + animatorStatus + " -> " + z5);
                            if (z5) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(z4);
                    case 1:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a = arg.b;
                        return Boolean.valueOf((c0822a instanceof u) && !((u) c0822a).e.e() && ((u) arg.b).e.u() > 0);
                    case 2:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a2 = arg.b;
                        return Boolean.valueOf((c0822a2 instanceof v) && ((v) c0822a2).e.a() > 0);
                    case 3:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a3 = arg.b;
                        return Boolean.valueOf((c0822a3 instanceof z) && ((z) c0822a3).e.v() > 0);
                    case 4:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a4 = arg.b;
                        return Boolean.valueOf((c0822a4 instanceof M) && ((M) c0822a4).e.a() == 0);
                    case 5:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a5 = arg.b;
                        if (!(c0822a5 instanceof C0832f) || ((C0832f) c0822a5).e.a() <= 0) {
                            z = false;
                        } else {
                            InterfaceC0831e interfaceC0831e = ((C0832f) arg.b).e;
                            if (!interfaceC0831e.f() || interfaceC0831e.c() <= 0 || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 6:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a6 = arg.b;
                        if ((c0822a6 instanceof E) && ((E) c0822a6).e.a() == 0) {
                            C c2 = ((E) arg.b).e;
                            if (c2.w() == FluidEvents$InstantCardModel.c) {
                                c2.getClass();
                            }
                        }
                        return false;
                    case 7:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a7 = arg.b;
                        return Boolean.valueOf((c0822a7 instanceof t) && ((t) c0822a7).e.u() > 0);
                    case 8:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a8 = arg.b;
                        if (!(c0822a8 instanceof N) || ((N) c0822a8).e.e()) {
                            z2 = false;
                        } else {
                            N n = (N) arg.b;
                            if (n.e.d() > 0 || n.e.a() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 9:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a9 = arg.b;
                        return Boolean.valueOf((c0822a9 instanceof M) && ((M) c0822a9).e.a() > 0);
                    case 10:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a10 = arg.b;
                        return Boolean.valueOf((c0822a10 instanceof z) && ((z) c0822a10).e.v() > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a11 = arg.b;
                        return Boolean.valueOf((c0822a11 instanceof C0829c) && ((C0829c) c0822a11).e.a() == 0 && ((C0829c) arg.b).e.a);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a12 = arg.b;
                        return Boolean.valueOf((c0822a12 instanceof C0830d) && ((C0830d) c0822a12).e.a() > 0 && !((C0830d) arg.b).e.g());
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a13 = arg.b;
                        return Boolean.valueOf((c0822a13 instanceof u) && !((u) c0822a13).e.e() && ((u) arg.b).e.u() == 0);
                    case 14:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a14 = arg.b;
                        return Boolean.valueOf((c0822a14 instanceof v) && ((v) c0822a14).e.a() == 0);
                    case 15:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a15 = arg.b;
                        return Boolean.valueOf((c0822a15 instanceof y) && !((y) c0822a15).e.e() && ((y) arg.b).e.a() > 0);
                    case 16:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a16 = arg.b;
                        return Boolean.valueOf((c0822a16 instanceof M) && ((M) c0822a16).e.a() > 0);
                    case 17:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a17 = arg.b;
                        return Boolean.valueOf((c0822a17 instanceof M) && ((M) c0822a17).e.a() > 0);
                    case 18:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a18 = arg.b;
                        return Boolean.valueOf((c0822a18 instanceof G) && ((G) c0822a18).e.a() > 0);
                    case 19:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a19 = arg.b;
                        return Boolean.valueOf((c0822a19 instanceof C0843q) && ((C0843q) c0822a19).e.a() == 0 && !((C0843q) arg.b).e.e());
                    case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a20 = arg.b;
                        return Boolean.valueOf((c0822a20 instanceof G) && ((G) c0822a20).e.a() == 0);
                    case 21:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a21 = arg.b;
                        return Boolean.valueOf((c0822a21 instanceof y) && !((y) c0822a21).e.e() && ((y) arg.b).e.a() == 0);
                    case 22:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a22 = arg.b;
                        return Boolean.valueOf((c0822a22 instanceof z) && ((z) c0822a22).e.v() > 0);
                    case 23:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a23 = arg.b;
                        return Boolean.valueOf((c0822a23 instanceof C0838l) && ((C0838l) c0822a23).e.u() > 0 && ((C0838l) arg.b).e.o() == 0);
                    case 24:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a24 = arg.b;
                        return Boolean.valueOf((c0822a24 instanceof t) && ((t) c0822a24).e.u() == 0);
                    case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a25 = arg.b;
                        return Boolean.valueOf((c0822a25 instanceof v) && ((v) c0822a25).e.a() == 0);
                    case 26:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a26 = arg.b;
                        return Boolean.valueOf((c0822a26 instanceof C0834h) && ((C0834h) c0822a26).e.a() == 0 && !((C0834h) arg.b).e.g());
                    case 27:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a27 = arg.b;
                        if ((c0822a27 instanceof E) && ((E) c0822a27).e.a() == 0) {
                            C c3 = ((E) arg.b).e;
                            if (c3.w() == FluidEvents$InstantCardModel.c) {
                                c3.getClass();
                            }
                        }
                        return false;
                    case 28:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a28 = arg.b;
                        if ((c0822a28 instanceof s) && ((s) c0822a28).e.u() > 0) {
                            z3 = ((s) arg.b).e.o() == 1;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a29 = arg.b;
                        return Boolean.valueOf((c0822a29 instanceof C0837k) && ((C0837k) c0822a29).e.b() && ((C0837k) arg.b).e.u() > 0);
                }
            }
        };
        Intrinsics.checkNotNullParameter(filter53, "filter");
        fVarE50.e = filter53;
        AbstractC0517rj.o("EVENT_CARD_NOTIFICATION_ON", fVarE50, "CARD_TO_START", "sceneName");
        fVarE50.g = "CARD_TO_START";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE51 = AbstractC0517rj.e(fVarE50, qVar, "CARD_TO_CAPSULE_BY_NOTIFICATION", "name");
        fVarE51.b = "CARD_TO_CAPSULE_BY_NOTIFICATION";
        Intrinsics.checkNotNullParameter("CARD_STATE", "source");
        fVarE51.c = "CARD_STATE";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "target");
        fVarE51.d = "CAPSULE_STATE";
        C0607up filter54 = new C0607up(16);
        Intrinsics.checkNotNullParameter(filter54, "filter");
        fVarE51.e = filter54;
        AbstractC0517rj.o("EVENT_CARD_NOTIFICATION_ON", fVarE51, "CARD_TO_CAPSULE", "sceneName");
        fVarE51.g = "CARD_TO_CAPSULE";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE52 = AbstractC0517rj.e(fVarE51, qVar, "CARD_TO_START_BY_NAVIGATION_BAR", "name");
        fVarE52.b = "CARD_TO_START_BY_NAVIGATION_BAR";
        Intrinsics.checkNotNullParameter("CARD_STATE", "source");
        fVarE52.c = "CARD_STATE";
        Intrinsics.checkNotNullParameter("START_STATE", "target");
        fVarE52.d = "START_STATE";
        C0607up filter55 = new C0607up(12);
        Intrinsics.checkNotNullParameter(filter55, "filter");
        fVarE52.e = filter55;
        AbstractC0517rj.o("EVENT_CARD_NAVIGATION_BAR", fVarE52, "CARD_TO_START", "sceneName");
        fVarE52.g = "CARD_TO_START";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE53 = AbstractC0517rj.e(fVarE52, qVar, "CARD_TO_CAPSULE_BY_NAVIGATION_BAR", "name");
        fVarE53.b = "CARD_TO_CAPSULE_BY_NAVIGATION_BAR";
        Intrinsics.checkNotNullParameter("CARD_STATE", "source");
        fVarE53.c = "CARD_STATE";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "target");
        fVarE53.d = "CAPSULE_STATE";
        C0607up filter56 = new C0607up(28);
        Intrinsics.checkNotNullParameter(filter56, "filter");
        fVarE53.e = filter56;
        AbstractC0517rj.o("EVENT_CARD_NAVIGATION_BAR", fVarE53, "CARD_TO_CAPSULE", "sceneName");
        fVarE53.g = "CARD_TO_CAPSULE";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE54 = AbstractC0517rj.e(fVarE53, qVar, "CARD_TO_START_BY_KEYGUARD_ON", "name");
        fVarE54.b = "CARD_TO_START_BY_KEYGUARD_ON";
        Intrinsics.checkNotNullParameter("CARD_STATE", "source");
        fVarE54.c = "CARD_STATE";
        Intrinsics.checkNotNullParameter("START_STATE", "target");
        fVarE54.d = "START_STATE";
        C0607up filter57 = new C0607up(11);
        Intrinsics.checkNotNullParameter(filter57, "filter");
        fVarE54.e = filter57;
        AbstractC0517rj.o("EVENT_KEYGUARD_ON", fVarE54, "CARD_TO_START", "sceneName");
        fVarE54.g = "CARD_TO_START";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE55 = AbstractC0517rj.e(fVarE54, qVar, "CARD_TO_CAPSULE_BY_KEYGUARD_ON", "name");
        fVarE55.b = "CARD_TO_CAPSULE_BY_KEYGUARD_ON";
        Intrinsics.checkNotNullParameter("CARD_STATE", "source");
        fVarE55.c = "CARD_STATE";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "target");
        fVarE55.d = "CAPSULE_STATE";
        final int i28 = 9;
        Function filter58 = new Function() { // from class: com.oplus.systemui.plugins.seedling.statemachine.b
            /* JADX WARN: Code duplicated, block: B:202:0x0318  */
            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:233:0x0396  */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AnimatorSceneType animatorSceneType;
                boolean z;
                boolean z2;
                boolean z3;
                r arg = (r) obj;
                switch (i28) {
                    case 0:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        boolean z4 = false;
                        if (i.e(arg, false)) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                            AnimatorStatus animatorStatus = bVar.n;
                            boolean z5 = animatorStatus == AnimatorStatus.d && ((animatorSceneType = bVar.k) == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT);
                            o.t("StateMachine", "SeedlingStateMachine", "isCardToCapsuleTogglePhase last=" + bVar.k + " status=" + animatorStatus + " -> " + z5);
                            if (z5) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(z4);
                    case 1:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a = arg.b;
                        return Boolean.valueOf((c0822a instanceof u) && !((u) c0822a).e.e() && ((u) arg.b).e.u() > 0);
                    case 2:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a2 = arg.b;
                        return Boolean.valueOf((c0822a2 instanceof v) && ((v) c0822a2).e.a() > 0);
                    case 3:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a3 = arg.b;
                        return Boolean.valueOf((c0822a3 instanceof z) && ((z) c0822a3).e.v() > 0);
                    case 4:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a4 = arg.b;
                        return Boolean.valueOf((c0822a4 instanceof M) && ((M) c0822a4).e.a() == 0);
                    case 5:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a5 = arg.b;
                        if (!(c0822a5 instanceof C0832f) || ((C0832f) c0822a5).e.a() <= 0) {
                            z = false;
                        } else {
                            InterfaceC0831e interfaceC0831e = ((C0832f) arg.b).e;
                            if (!interfaceC0831e.f() || interfaceC0831e.c() <= 0 || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 6:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a6 = arg.b;
                        if ((c0822a6 instanceof E) && ((E) c0822a6).e.a() == 0) {
                            C c2 = ((E) arg.b).e;
                            if (c2.w() == FluidEvents$InstantCardModel.c) {
                                c2.getClass();
                            }
                        }
                        return false;
                    case 7:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a7 = arg.b;
                        return Boolean.valueOf((c0822a7 instanceof t) && ((t) c0822a7).e.u() > 0);
                    case 8:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a8 = arg.b;
                        if (!(c0822a8 instanceof N) || ((N) c0822a8).e.e()) {
                            z2 = false;
                        } else {
                            N n = (N) arg.b;
                            if (n.e.d() > 0 || n.e.a() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 9:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a9 = arg.b;
                        return Boolean.valueOf((c0822a9 instanceof M) && ((M) c0822a9).e.a() > 0);
                    case 10:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a10 = arg.b;
                        return Boolean.valueOf((c0822a10 instanceof z) && ((z) c0822a10).e.v() > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a11 = arg.b;
                        return Boolean.valueOf((c0822a11 instanceof C0829c) && ((C0829c) c0822a11).e.a() == 0 && ((C0829c) arg.b).e.a);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a12 = arg.b;
                        return Boolean.valueOf((c0822a12 instanceof C0830d) && ((C0830d) c0822a12).e.a() > 0 && !((C0830d) arg.b).e.g());
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a13 = arg.b;
                        return Boolean.valueOf((c0822a13 instanceof u) && !((u) c0822a13).e.e() && ((u) arg.b).e.u() == 0);
                    case 14:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a14 = arg.b;
                        return Boolean.valueOf((c0822a14 instanceof v) && ((v) c0822a14).e.a() == 0);
                    case 15:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a15 = arg.b;
                        return Boolean.valueOf((c0822a15 instanceof y) && !((y) c0822a15).e.e() && ((y) arg.b).e.a() > 0);
                    case 16:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a16 = arg.b;
                        return Boolean.valueOf((c0822a16 instanceof M) && ((M) c0822a16).e.a() > 0);
                    case 17:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a17 = arg.b;
                        return Boolean.valueOf((c0822a17 instanceof M) && ((M) c0822a17).e.a() > 0);
                    case 18:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a18 = arg.b;
                        return Boolean.valueOf((c0822a18 instanceof G) && ((G) c0822a18).e.a() > 0);
                    case 19:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a19 = arg.b;
                        return Boolean.valueOf((c0822a19 instanceof C0843q) && ((C0843q) c0822a19).e.a() == 0 && !((C0843q) arg.b).e.e());
                    case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a20 = arg.b;
                        return Boolean.valueOf((c0822a20 instanceof G) && ((G) c0822a20).e.a() == 0);
                    case 21:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a21 = arg.b;
                        return Boolean.valueOf((c0822a21 instanceof y) && !((y) c0822a21).e.e() && ((y) arg.b).e.a() == 0);
                    case 22:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a22 = arg.b;
                        return Boolean.valueOf((c0822a22 instanceof z) && ((z) c0822a22).e.v() > 0);
                    case 23:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a23 = arg.b;
                        return Boolean.valueOf((c0822a23 instanceof C0838l) && ((C0838l) c0822a23).e.u() > 0 && ((C0838l) arg.b).e.o() == 0);
                    case 24:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a24 = arg.b;
                        return Boolean.valueOf((c0822a24 instanceof t) && ((t) c0822a24).e.u() == 0);
                    case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a25 = arg.b;
                        return Boolean.valueOf((c0822a25 instanceof v) && ((v) c0822a25).e.a() == 0);
                    case 26:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a26 = arg.b;
                        return Boolean.valueOf((c0822a26 instanceof C0834h) && ((C0834h) c0822a26).e.a() == 0 && !((C0834h) arg.b).e.g());
                    case 27:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a27 = arg.b;
                        if ((c0822a27 instanceof E) && ((E) c0822a27).e.a() == 0) {
                            C c3 = ((E) arg.b).e;
                            if (c3.w() == FluidEvents$InstantCardModel.c) {
                                c3.getClass();
                            }
                        }
                        return false;
                    case 28:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a28 = arg.b;
                        if ((c0822a28 instanceof s) && ((s) c0822a28).e.u() > 0) {
                            z3 = ((s) arg.b).e.o() == 1;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a29 = arg.b;
                        return Boolean.valueOf((c0822a29 instanceof C0837k) && ((C0837k) c0822a29).e.b() && ((C0837k) arg.b).e.u() > 0);
                }
            }
        };
        Intrinsics.checkNotNullParameter(filter58, "filter");
        fVarE55.e = filter58;
        AbstractC0517rj.o("EVENT_KEYGUARD_ON", fVarE55, "CARD_TO_CAPSULE", "sceneName");
        fVarE55.g = "CARD_TO_CAPSULE";
        fVarE55.a();
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVar4 = new com.oplus.systemui.plugins.seedling.statemachine.animation.f(qVar);
        Intrinsics.checkNotNullParameter("CARD_TO_START_BY_DISPLAY_OFF", "name");
        fVar4.b = "CARD_TO_START_BY_DISPLAY_OFF";
        Intrinsics.checkNotNullParameter("CARD_STATE", "source");
        fVar4.c = "CARD_STATE";
        Intrinsics.checkNotNullParameter("START_STATE", "target");
        fVar4.d = "START_STATE";
        final int i29 = 14;
        Function filter59 = new Function() { // from class: com.oplus.systemui.plugins.seedling.statemachine.b
            /* JADX WARN: Code duplicated, block: B:202:0x0318  */
            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:233:0x0396  */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AnimatorSceneType animatorSceneType;
                boolean z;
                boolean z2;
                boolean z3;
                r arg = (r) obj;
                switch (i29) {
                    case 0:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        boolean z4 = false;
                        if (i.e(arg, false)) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                            AnimatorStatus animatorStatus = bVar.n;
                            boolean z5 = animatorStatus == AnimatorStatus.d && ((animatorSceneType = bVar.k) == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT);
                            o.t("StateMachine", "SeedlingStateMachine", "isCardToCapsuleTogglePhase last=" + bVar.k + " status=" + animatorStatus + " -> " + z5);
                            if (z5) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(z4);
                    case 1:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a = arg.b;
                        return Boolean.valueOf((c0822a instanceof u) && !((u) c0822a).e.e() && ((u) arg.b).e.u() > 0);
                    case 2:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a2 = arg.b;
                        return Boolean.valueOf((c0822a2 instanceof v) && ((v) c0822a2).e.a() > 0);
                    case 3:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a3 = arg.b;
                        return Boolean.valueOf((c0822a3 instanceof z) && ((z) c0822a3).e.v() > 0);
                    case 4:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a4 = arg.b;
                        return Boolean.valueOf((c0822a4 instanceof M) && ((M) c0822a4).e.a() == 0);
                    case 5:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a5 = arg.b;
                        if (!(c0822a5 instanceof C0832f) || ((C0832f) c0822a5).e.a() <= 0) {
                            z = false;
                        } else {
                            InterfaceC0831e interfaceC0831e = ((C0832f) arg.b).e;
                            if (!interfaceC0831e.f() || interfaceC0831e.c() <= 0 || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 6:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a6 = arg.b;
                        if ((c0822a6 instanceof E) && ((E) c0822a6).e.a() == 0) {
                            C c2 = ((E) arg.b).e;
                            if (c2.w() == FluidEvents$InstantCardModel.c) {
                                c2.getClass();
                            }
                        }
                        return false;
                    case 7:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a7 = arg.b;
                        return Boolean.valueOf((c0822a7 instanceof t) && ((t) c0822a7).e.u() > 0);
                    case 8:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a8 = arg.b;
                        if (!(c0822a8 instanceof N) || ((N) c0822a8).e.e()) {
                            z2 = false;
                        } else {
                            N n = (N) arg.b;
                            if (n.e.d() > 0 || n.e.a() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 9:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a9 = arg.b;
                        return Boolean.valueOf((c0822a9 instanceof M) && ((M) c0822a9).e.a() > 0);
                    case 10:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a10 = arg.b;
                        return Boolean.valueOf((c0822a10 instanceof z) && ((z) c0822a10).e.v() > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a11 = arg.b;
                        return Boolean.valueOf((c0822a11 instanceof C0829c) && ((C0829c) c0822a11).e.a() == 0 && ((C0829c) arg.b).e.a);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a12 = arg.b;
                        return Boolean.valueOf((c0822a12 instanceof C0830d) && ((C0830d) c0822a12).e.a() > 0 && !((C0830d) arg.b).e.g());
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a13 = arg.b;
                        return Boolean.valueOf((c0822a13 instanceof u) && !((u) c0822a13).e.e() && ((u) arg.b).e.u() == 0);
                    case 14:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a14 = arg.b;
                        return Boolean.valueOf((c0822a14 instanceof v) && ((v) c0822a14).e.a() == 0);
                    case 15:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a15 = arg.b;
                        return Boolean.valueOf((c0822a15 instanceof y) && !((y) c0822a15).e.e() && ((y) arg.b).e.a() > 0);
                    case 16:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a16 = arg.b;
                        return Boolean.valueOf((c0822a16 instanceof M) && ((M) c0822a16).e.a() > 0);
                    case 17:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a17 = arg.b;
                        return Boolean.valueOf((c0822a17 instanceof M) && ((M) c0822a17).e.a() > 0);
                    case 18:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a18 = arg.b;
                        return Boolean.valueOf((c0822a18 instanceof G) && ((G) c0822a18).e.a() > 0);
                    case 19:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a19 = arg.b;
                        return Boolean.valueOf((c0822a19 instanceof C0843q) && ((C0843q) c0822a19).e.a() == 0 && !((C0843q) arg.b).e.e());
                    case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a20 = arg.b;
                        return Boolean.valueOf((c0822a20 instanceof G) && ((G) c0822a20).e.a() == 0);
                    case 21:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a21 = arg.b;
                        return Boolean.valueOf((c0822a21 instanceof y) && !((y) c0822a21).e.e() && ((y) arg.b).e.a() == 0);
                    case 22:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a22 = arg.b;
                        return Boolean.valueOf((c0822a22 instanceof z) && ((z) c0822a22).e.v() > 0);
                    case 23:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a23 = arg.b;
                        return Boolean.valueOf((c0822a23 instanceof C0838l) && ((C0838l) c0822a23).e.u() > 0 && ((C0838l) arg.b).e.o() == 0);
                    case 24:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a24 = arg.b;
                        return Boolean.valueOf((c0822a24 instanceof t) && ((t) c0822a24).e.u() == 0);
                    case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a25 = arg.b;
                        return Boolean.valueOf((c0822a25 instanceof v) && ((v) c0822a25).e.a() == 0);
                    case 26:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a26 = arg.b;
                        return Boolean.valueOf((c0822a26 instanceof C0834h) && ((C0834h) c0822a26).e.a() == 0 && !((C0834h) arg.b).e.g());
                    case 27:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a27 = arg.b;
                        if ((c0822a27 instanceof E) && ((E) c0822a27).e.a() == 0) {
                            C c3 = ((E) arg.b).e;
                            if (c3.w() == FluidEvents$InstantCardModel.c) {
                                c3.getClass();
                            }
                        }
                        return false;
                    case 28:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a28 = arg.b;
                        if ((c0822a28 instanceof s) && ((s) c0822a28).e.u() > 0) {
                            z3 = ((s) arg.b).e.o() == 1;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a29 = arg.b;
                        return Boolean.valueOf((c0822a29 instanceof C0837k) && ((C0837k) c0822a29).e.b() && ((C0837k) arg.b).e.u() > 0);
                }
            }
        };
        Intrinsics.checkNotNullParameter(filter59, "filter");
        fVar4.e = filter59;
        AbstractC0517rj.o("EVENT_DISPLAY_OFF", fVar4, "CARD_TO_START", "sceneName");
        fVar4.g = "CARD_TO_START";
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVarE56 = AbstractC0517rj.e(fVar4, qVar, "CARD_TO_CAPSULE_DISPLAY_OFF", "name");
        fVarE56.b = "CARD_TO_CAPSULE_DISPLAY_OFF";
        Intrinsics.checkNotNullParameter("CARD_STATE", "source");
        fVarE56.c = "CARD_STATE";
        Intrinsics.checkNotNullParameter("CAPSULE_STATE", "target");
        fVarE56.d = "CAPSULE_STATE";
        final int i30 = 2;
        Function filter60 = new Function() { // from class: com.oplus.systemui.plugins.seedling.statemachine.b
            /* JADX WARN: Code duplicated, block: B:202:0x0318  */
            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:233:0x0396  */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AnimatorSceneType animatorSceneType;
                boolean z;
                boolean z2;
                boolean z3;
                r arg = (r) obj;
                switch (i30) {
                    case 0:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        boolean z4 = false;
                        if (i.e(arg, false)) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                            AnimatorStatus animatorStatus = bVar.n;
                            boolean z5 = animatorStatus == AnimatorStatus.d && ((animatorSceneType = bVar.k) == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT);
                            o.t("StateMachine", "SeedlingStateMachine", "isCardToCapsuleTogglePhase last=" + bVar.k + " status=" + animatorStatus + " -> " + z5);
                            if (z5) {
                                z4 = true;
                            }
                        }
                        return Boolean.valueOf(z4);
                    case 1:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a = arg.b;
                        return Boolean.valueOf((c0822a instanceof u) && !((u) c0822a).e.e() && ((u) arg.b).e.u() > 0);
                    case 2:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a2 = arg.b;
                        return Boolean.valueOf((c0822a2 instanceof v) && ((v) c0822a2).e.a() > 0);
                    case 3:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a3 = arg.b;
                        return Boolean.valueOf((c0822a3 instanceof z) && ((z) c0822a3).e.v() > 0);
                    case 4:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a4 = arg.b;
                        return Boolean.valueOf((c0822a4 instanceof M) && ((M) c0822a4).e.a() == 0);
                    case 5:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a5 = arg.b;
                        if (!(c0822a5 instanceof C0832f) || ((C0832f) c0822a5).e.a() <= 0) {
                            z = false;
                        } else {
                            InterfaceC0831e interfaceC0831e = ((C0832f) arg.b).e;
                            if (!interfaceC0831e.f() || interfaceC0831e.c() <= 0 || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 6:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a6 = arg.b;
                        if ((c0822a6 instanceof E) && ((E) c0822a6).e.a() == 0) {
                            C c2 = ((E) arg.b).e;
                            if (c2.w() == FluidEvents$InstantCardModel.c) {
                                c2.getClass();
                            }
                        }
                        return false;
                    case 7:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a7 = arg.b;
                        return Boolean.valueOf((c0822a7 instanceof t) && ((t) c0822a7).e.u() > 0);
                    case 8:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a8 = arg.b;
                        if (!(c0822a8 instanceof N) || ((N) c0822a8).e.e()) {
                            z2 = false;
                        } else {
                            N n = (N) arg.b;
                            if (n.e.d() > 0 || n.e.a() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 9:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a9 = arg.b;
                        return Boolean.valueOf((c0822a9 instanceof M) && ((M) c0822a9).e.a() > 0);
                    case 10:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a10 = arg.b;
                        return Boolean.valueOf((c0822a10 instanceof z) && ((z) c0822a10).e.v() > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a11 = arg.b;
                        return Boolean.valueOf((c0822a11 instanceof C0829c) && ((C0829c) c0822a11).e.a() == 0 && ((C0829c) arg.b).e.a);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a12 = arg.b;
                        return Boolean.valueOf((c0822a12 instanceof C0830d) && ((C0830d) c0822a12).e.a() > 0 && !((C0830d) arg.b).e.g());
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a13 = arg.b;
                        return Boolean.valueOf((c0822a13 instanceof u) && !((u) c0822a13).e.e() && ((u) arg.b).e.u() == 0);
                    case 14:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a14 = arg.b;
                        return Boolean.valueOf((c0822a14 instanceof v) && ((v) c0822a14).e.a() == 0);
                    case 15:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a15 = arg.b;
                        return Boolean.valueOf((c0822a15 instanceof y) && !((y) c0822a15).e.e() && ((y) arg.b).e.a() > 0);
                    case 16:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a16 = arg.b;
                        return Boolean.valueOf((c0822a16 instanceof M) && ((M) c0822a16).e.a() > 0);
                    case 17:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a17 = arg.b;
                        return Boolean.valueOf((c0822a17 instanceof M) && ((M) c0822a17).e.a() > 0);
                    case 18:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a18 = arg.b;
                        return Boolean.valueOf((c0822a18 instanceof G) && ((G) c0822a18).e.a() > 0);
                    case 19:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a19 = arg.b;
                        return Boolean.valueOf((c0822a19 instanceof C0843q) && ((C0843q) c0822a19).e.a() == 0 && !((C0843q) arg.b).e.e());
                    case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a20 = arg.b;
                        return Boolean.valueOf((c0822a20 instanceof G) && ((G) c0822a20).e.a() == 0);
                    case 21:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a21 = arg.b;
                        return Boolean.valueOf((c0822a21 instanceof y) && !((y) c0822a21).e.e() && ((y) arg.b).e.a() == 0);
                    case 22:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a22 = arg.b;
                        return Boolean.valueOf((c0822a22 instanceof z) && ((z) c0822a22).e.v() > 0);
                    case 23:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a23 = arg.b;
                        return Boolean.valueOf((c0822a23 instanceof C0838l) && ((C0838l) c0822a23).e.u() > 0 && ((C0838l) arg.b).e.o() == 0);
                    case 24:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a24 = arg.b;
                        return Boolean.valueOf((c0822a24 instanceof t) && ((t) c0822a24).e.u() == 0);
                    case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a25 = arg.b;
                        return Boolean.valueOf((c0822a25 instanceof v) && ((v) c0822a25).e.a() == 0);
                    case 26:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a26 = arg.b;
                        return Boolean.valueOf((c0822a26 instanceof C0834h) && ((C0834h) c0822a26).e.a() == 0 && !((C0834h) arg.b).e.g());
                    case 27:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a27 = arg.b;
                        if ((c0822a27 instanceof E) && ((E) c0822a27).e.a() == 0) {
                            C c3 = ((E) arg.b).e;
                            if (c3.w() == FluidEvents$InstantCardModel.c) {
                                c3.getClass();
                            }
                        }
                        return false;
                    case 28:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a28 = arg.b;
                        if ((c0822a28 instanceof s) && ((s) c0822a28).e.u() > 0) {
                            z3 = ((s) arg.b).e.o() == 1;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        C0822a c0822a29 = arg.b;
                        return Boolean.valueOf((c0822a29 instanceof C0837k) && ((C0837k) c0822a29).e.b() && ((C0837k) arg.b).e.u() > 0);
                }
            }
        };
        Intrinsics.checkNotNullParameter(filter60, "filter");
        fVarE56.e = filter60;
        AbstractC0517rj.o("EVENT_DISPLAY_OFF", fVarE56, "CARD_TO_CAPSULE", "sceneName");
        fVarE56.g = "CARD_TO_CAPSULE";
        fVarE56.a();
        Intrinsics.checkNotNullParameter("STATE-START", "source");
        Intrinsics.checkNotNullParameter("START_STATE", "target");
        Intrinsics.checkNotNullParameter("INIT_EVENT", "trigger");
        Set triggers = AbstractC0594uc.D("INIT_EVENT");
        Intrinsics.checkNotNullParameter("STATE-START", "source");
        Intrinsics.checkNotNullParameter("START_STATE", "target");
        Intrinsics.checkNotNullParameter(triggers, "triggers");
        Intrinsics.checkNotNullParameter("", "name");
        Intrinsics.checkNotNullParameter("STATE-START", "source");
        Intrinsics.checkNotNullParameter("START_STATE", "target");
        Intrinsics.checkNotNullParameter(triggers, "triggers");
        qVar.e(new C0824c(triggers));
        C0822a event = new C0822a("INIT_EVENT");
        Intrinsics.checkNotNullParameter(event, "event");
        com.heytap.log.core.bean.b.g("StateMachine", new com.oplus.systemui.livealert.classic.origin.a(15, event));
        p pVar = (p) qVar.f.get();
        if (pVar == null) {
            qVar.m(event);
        } else if (Intrinsics.areEqual(pVar.b.b, event)) {
            qVar.l(event);
        } else {
            EventResult eventResult = EventResult.b;
        }
        a listener = new a();
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (b2.f == null) {
            ListenerContainer$RepeatStrategy listenerContainer$RepeatStrategy = ListenerContainer$RepeatStrategy.b;
            b2.f = new com.oplus.systemui.plugins.seedling.engine.utils.d();
        }
        com.oplus.systemui.plugins.seedling.engine.utils.d dVar = b2.f;
        if (dVar != null) {
            dVar.a(listener);
        }
        c listener2 = new c();
        Intrinsics.checkNotNullParameter(listener2, "listener");
        if (b2.g == null) {
            ListenerContainer$RepeatStrategy listenerContainer$RepeatStrategy2 = ListenerContainer$RepeatStrategy.b;
            b2.g = new com.oplus.systemui.plugins.seedling.engine.utils.d();
        }
        com.oplus.systemui.plugins.seedling.engine.utils.d dVar2 = b2.g;
        if (dVar2 != null) {
            dVar2.a(listener2);
        }
    }

    public static void a(Q q) {
        x xVarH = q != null ? q.h() : null;
        if (xVarH instanceof InterfaceC0831e) {
            e = new e((InterfaceC0831e) xVarH);
            return;
        }
        if (xVarH instanceof InterfaceC0839m) {
            e = new f((InterfaceC0839m) xVarH);
        } else if (xVarH instanceof C) {
            e = new g((C) xVarH);
        } else if (xVarH instanceof O) {
            e = new h((O) xVarH);
        }
    }

    public static String b() {
        q qVar = a;
        boolean z = qVar.h.get();
        com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = qVar.a;
        if (z) {
            AtomicReference atomicReference = qVar.e;
            n nVar = (n) atomicReference.get();
            if ((nVar != null ? nVar.c : null) != null) {
                n nVar2 = (n) atomicReference.get();
                D d2 = nVar2 != null ? nVar2.c : null;
                String str = d2 != null ? d2.f : null;
                if (str == null) {
                    str = "";
                }
                if (Intrinsics.areEqual("CARD_STATE", str)) {
                    return bVar.h ? "CARD_STATE_MANUAL" : "CARD_STATE_AUTO";
                }
                return str;
            }
        }
        String str2 = qVar.f().i;
        switch (str2.hashCode()) {
            case -1900669310:
                if (str2.equals("CARD_STATE")) {
                    return bVar.h ? "CARD_STATE_MANUAL" : "CARD_STATE_AUTO";
                }
                return "UNKNOWN_STATE";
            case -1698707520:
                return !str2.equals("INSTANT_CARD_STATE") ? "UNKNOWN_STATE" : "INSTANT_CARD_STATE";
            case 371363775:
                return !str2.equals("CAPSULE_STATE") ? "UNKNOWN_STATE" : "CAPSULE_STATE";
            case 1545617972:
                return !str2.equals("START_STATE") ? "UNKNOWN_STATE" : "START_STATE";
            default:
                return "UNKNOWN_STATE";
        }
    }

    public static void c(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        B b2 = b;
        b2.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        synchronized (b2.c) {
            try {
                if (b2.b()) {
                    block.invoke(b2);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void d() {
        q qVar = a;
        n(null, qVar.a.a() != null);
        B b2 = b;
        C0822a c0822a = (C0822a) b2.e.get();
        if (c0822a != null) {
            b2.a.l(c0822a);
        } else {
            EventResult eventResult = EventResult.b;
        }
        AbstractC0825d abstractC0825dC = qVar.a.c();
        o.d("StateMachine", "SeedlingStateMachine", com.heytap.log.a.h("raiseEventImmediatelyAndClear: preState:", abstractC0825dC != null ? abstractC0825dC.i : null, " curState:", qVar.f().i), null, 8);
    }

    public static boolean e(r rVar, boolean z) {
        boolean z2;
        com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = rVar.a;
        C0822a c0822a = rVar.b;
        Q q = c0822a instanceof Q ? (Q) c0822a : null;
        if (q != null) {
            o.t("StateMachine", "SeedlingStateMachine", "isCapsuleCardToggleClickFilter " + q.h() + ", animatorStatus: " + bVar.n);
            x xVarH = ((Q) c0822a).h();
            InterfaceC0831e interfaceC0831e = xVarH instanceof InterfaceC0831e ? (InterfaceC0831e) xVarH : null;
            if (interfaceC0831e != null) {
                if (interfaceC0831e instanceof com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) {
                    z2 = ((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) interfaceC0831e).k;
                } else {
                    z2 = z && bVar.j == AnimatorSceneType.NONE;
                }
                if (z2 && interfaceC0831e.f() && !com.oplus.systemui.plugins.seedling.statemachine.event.b.b() && interfaceC0831e.a() > 0 && interfaceC0831e.c() > 0 && !interfaceC0831e.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void f(C0822a event, com.oplus.systemui.plugins.seedling.statemachine.event.a aVar) {
        Intrinsics.checkNotNullParameter(event, "event");
        q qVar = a;
        n(event, qVar.a.a() != null);
        if (aVar != null) {
            c.put(event, aVar);
        }
        String str = event.d;
        d = str;
        a(event instanceof Q ? (Q) event : null);
        B b2 = b;
        b2.getClass();
        Intrinsics.checkNotNullParameter(event, "event");
        b2.c(event, B.j);
        AbstractC0825d abstractC0825dC = qVar.a.c();
        String str2 = abstractC0825dC != null ? abstractC0825dC.i : null;
        String str3 = qVar.f().i;
        StringBuilder sbM = AbstractC0517rj.m("raiseEventImmediatelyAndClear:", str, " preState:", str2, " curState:");
        sbM.append(str3);
        o.d("StateMachine", "SeedlingStateMachine", sbM.toString(), null, 8);
    }

    public static void g(com.oplus.systemui.plugins.seedling.engine.statemachineengine.f listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        q qVar = a;
        qVar.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (qVar.n == null) {
            ListenerContainer$RepeatStrategy listenerContainer$RepeatStrategy = ListenerContainer$RepeatStrategy.b;
            qVar.n = new com.oplus.systemui.plugins.seedling.engine.utils.d();
        }
        com.oplus.systemui.plugins.seedling.engine.utils.d dVar = qVar.n;
        if (dVar != null) {
            dVar.a(listener);
        }
    }

    public static void h(Consumer listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        B b2 = b;
        b2.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (b2.h == null) {
            ListenerContainer$RepeatStrategy listenerContainer$RepeatStrategy = ListenerContainer$RepeatStrategy.b;
            b2.h = new com.oplus.systemui.plugins.seedling.engine.utils.d();
        }
        com.heytap.log.core.bean.b.g("StateMachineHandler", new com.oplus.systemui.plugins.seedling.engine.statemachineengine.s(listener, 2));
        com.oplus.systemui.plugins.seedling.engine.utils.d dVar = b2.h;
        if (dVar != null) {
            dVar.a(listener);
        }
    }

    public static void i(InterfaceC0826e listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        q qVar = a;
        qVar.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (qVar.m == null) {
            ListenerContainer$RepeatStrategy listenerContainer$RepeatStrategy = ListenerContainer$RepeatStrategy.b;
            qVar.m = new com.oplus.systemui.plugins.seedling.engine.utils.d();
        }
        com.oplus.systemui.plugins.seedling.engine.utils.d dVar = qVar.m;
        if (dVar != null) {
            dVar.a(listener);
        }
    }

    public static void j(com.oplus.systemui.plugins.seedling.engine.statemachineengine.f listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        q qVar = a;
        qVar.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        com.oplus.systemui.plugins.seedling.engine.utils.d dVar = qVar.n;
        if (dVar != null) {
            dVar.f(listener);
        }
    }

    public static void k(Consumer listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        B b2 = b;
        b2.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        com.heytap.log.core.bean.b.g("StateMachineHandler", new com.oplus.systemui.plugins.seedling.engine.statemachineengine.s(listener, 0));
        com.oplus.systemui.plugins.seedling.engine.utils.d dVar = b2.h;
        if (dVar != null) {
            dVar.f(listener);
        }
    }

    public static void l(InterfaceC0826e listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        q qVar = a;
        qVar.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        com.oplus.systemui.plugins.seedling.engine.utils.d dVar = qVar.m;
        if (dVar != null) {
            dVar.f(listener);
        }
    }

    public static void m(Consumer consumer, Consumer consumer2) {
        B b2 = b;
        synchronized (b2.c) {
            try {
                if (b2.b()) {
                    consumer.accept(b2);
                    Unit unit = Unit.a;
                } else {
                    consumer2.accept(b2);
                    Unit unit2 = Unit.a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void n(C0822a c0822a, boolean z) {
        com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = a.a;
        if (c0822a instanceof y) {
            bVar.i = 1;
        }
        if (c0822a instanceof N) {
            bVar.i = 2;
        }
        if (!(c0822a instanceof C0843q)) {
            boolean z2 = c0822a instanceof G;
        }
        if (!(c0822a instanceof C0842p)) {
            boolean z3 = c0822a instanceof F;
        }
        if (!z) {
            c0822a = null;
        }
        bVar.g = c0822a;
    }
}
