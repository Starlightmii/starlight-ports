package com.oplus.systemui.plugins.r8;

import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.systemui.plugins.seedling.animatorscenes.AnimatorSceneType;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.statemachine.event.AnimatorStatus;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0829c;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0830d;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0836j;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0837k;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0838l;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0841o;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0843q;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents$InstantCardModel;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0831e;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0839m;
import java.util.function.Function;
import kotlin.jvm.internal.Intrinsics;
import pantanal.annotaions.EntranceTypeKt;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.up, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0607up implements Function {
    public final /* synthetic */ int a;

    public /* synthetic */ C0607up(int i) {
        this.a = i;
    }

    /* JADX WARN: Code duplicated, block: B:154:0x0279  */
    /* JADX WARN: Code duplicated, block: B:170:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:229:0x0390  */
    /* JADX WARN: Code duplicated, block: B:247:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:41:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0100  */
    /* JADX WARN: Code duplicated, block: B:96:0x0187  */
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        switch (this.a) {
            case 0:
                return ((C0574tk) obj).a;
            case 1:
                return ((C0574tk) obj).a;
            case 2:
                return ((C0574tk) obj).a;
            case 3:
                return ((C0574tk) obj).b;
            case 4:
                return ((C0574tk) obj).b;
            case 5:
                return ((C0574tk) obj).b;
            case 6:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.r) obj;
                Intrinsics.checkNotNullParameter(arg, "arg");
                C0822a c0822a = arg.b;
                return Boolean.valueOf((c0822a instanceof C0836j) && !((C0836j) c0822a).e.e() && ((C0836j) arg.b).e.u() == 0);
            case 7:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg2 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.r) obj;
                Intrinsics.checkNotNullParameter(arg2, "arg");
                C0822a c0822a2 = arg2.b;
                return Boolean.valueOf((c0822a2 instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.s) && ((com.oplus.systemui.plugins.seedling.statemachine.fluid.s) c0822a2).e.u() == 0);
            case 8:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg3 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.r) obj;
                Intrinsics.checkNotNullParameter(arg3, "arg");
                if (com.oplus.systemui.plugins.seedling.statemachine.i.e(arg3, true)) {
                    com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg3.a;
                    Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.event.SeedlingContext");
                    AnimatorStatus animatorStatus = bVar.n;
                    boolean z8 = (animatorStatus == AnimatorStatus.d && bVar.k == AnimatorSceneType.CAPSULE_TO_CARD) || (animatorStatus == AnimatorStatus.c && bVar.j == AnimatorSceneType.NONE);
                    com.oplus.systemui.plugins.common.util.o.t("StateMachine", "SeedlingStateMachine", "isCapsuleToCardTogglePhase current=" + bVar.j + " last=" + bVar.k + " status=" + animatorStatus + " -> " + z8);
                    z = z8;
                }
                return Boolean.valueOf(z);
            case 9:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg4 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.r) obj;
                Intrinsics.checkNotNullParameter(arg4, "arg");
                C0822a c0822a3 = arg4.b;
                if ((c0822a3 instanceof C0829c) && ((C0829c) c0822a3).e.b && !com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                    com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVar = ((C0829c) arg4.b).e;
                    if (oVar.a() <= 0 || oVar.c() <= 0 || oVar.a) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                } else {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            case 10:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg5 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.r) obj;
                Intrinsics.checkNotNullParameter(arg5, "arg");
                C0822a c0822a4 = arg5.b;
                C0830d c0830d = c0822a4 instanceof C0830d ? (C0830d) c0822a4 : null;
                if (c0830d == null) {
                    return Boolean.FALSE;
                }
                InterfaceC0831e interfaceC0831e = c0830d.e;
                com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVar2 = interfaceC0831e instanceof com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o ? (com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) interfaceC0831e : null;
                boolean z9 = false;
                if (oVar2 != null && !oVar2.g() && oVar2.d) {
                    z9 = true;
                }
                return Boolean.valueOf(z9);
            case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg6 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.r) obj;
                Intrinsics.checkNotNullParameter(arg6, "arg");
                C0822a c0822a5 = arg6.b;
                return Boolean.valueOf((c0822a5 instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.M) && ((com.oplus.systemui.plugins.seedling.statemachine.fluid.M) c0822a5).e.a() == 0);
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg7 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.r) obj;
                Intrinsics.checkNotNullParameter(arg7, "arg");
                C0822a c0822a6 = arg7.b;
                return Boolean.valueOf((c0822a6 instanceof C0841o) && ((C0841o) c0822a6).e.u() == 0);
            case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg8 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.r) obj;
                Intrinsics.checkNotNullParameter(arg8, "arg");
                C0822a c0822a7 = arg8.b;
                if ((c0822a7 instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.J) && ((com.oplus.systemui.plugins.seedling.statemachine.fluid.J) c0822a7).e.a() == 0) {
                    com.oplus.systemui.plugins.seedling.statemachine.fluid.C c = ((com.oplus.systemui.plugins.seedling.statemachine.fluid.J) arg8.b).e;
                    if (c.w() == FluidEvents$InstantCardModel.c) {
                        c.getClass();
                    }
                }
                return false;
            case 14:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg9 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.r) obj;
                Intrinsics.checkNotNullParameter(arg9, "arg");
                C0822a c0822a8 = arg9.b;
                if (!(c0822a8 instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.B) || ((com.oplus.systemui.plugins.seedling.statemachine.fluid.B) c0822a8).e.a() <= 0) {
                    z3 = false;
                } else {
                    com.oplus.systemui.plugins.seedling.statemachine.fluid.C c2 = ((com.oplus.systemui.plugins.seedling.statemachine.fluid.B) arg9.b).e;
                    if (c2.b()) {
                        Enum enumW = c2.w();
                        FluidEvents$InstantCardModel fluidEvents$InstantCardModel = FluidEvents$InstantCardModel.b;
                        if (enumW != fluidEvents$InstantCardModel || (c2.w() == fluidEvents$InstantCardModel && !c2.n())) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    } else {
                        z3 = false;
                    }
                }
                return Boolean.valueOf(z3);
            case 15:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg10 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.r) obj;
                Intrinsics.checkNotNullParameter(arg10, "arg");
                C0822a c0822a9 = arg10.b;
                if (c0822a9 instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.P) {
                    com.oplus.systemui.plugins.seedling.statemachine.fluid.x xVar = ((com.oplus.systemui.plugins.seedling.statemachine.fluid.P) c0822a9).e;
                    if (!(xVar instanceof InterfaceC0839m) || ((InterfaceC0839m) xVar).e() || ((InterfaceC0839m) ((com.oplus.systemui.plugins.seedling.statemachine.fluid.P) arg10.b).e).u() <= 0) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                } else {
                    z4 = false;
                }
                return Boolean.valueOf(z4);
            case 16:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg11 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.r) obj;
                Intrinsics.checkNotNullParameter(arg11, "arg");
                C0822a c0822a10 = arg11.b;
                return Boolean.valueOf((c0822a10 instanceof C0843q) && ((C0843q) c0822a10).e.a() > 0 && !((C0843q) arg11.b).e.e());
            case 17:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg12 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.r) obj;
                Intrinsics.checkNotNullParameter(arg12, "arg");
                C0822a c0822a11 = arg12.b;
                return Boolean.valueOf((c0822a11 instanceof C0830d) && ((C0830d) c0822a11).e.a() == 0 && !((C0830d) arg12.b).e.g());
            case 18:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg13 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.r) obj;
                Intrinsics.checkNotNullParameter(arg13, "arg");
                C0822a c0822a12 = arg13.b;
                return Boolean.valueOf((c0822a12 instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.M) && ((com.oplus.systemui.plugins.seedling.statemachine.fluid.M) c0822a12).e.a() == 0);
            case 19:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg14 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.r) obj;
                Intrinsics.checkNotNullParameter(arg14, "arg");
                C0822a c0822a13 = arg14.b;
                return Boolean.valueOf((c0822a13 instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.L) && ((com.oplus.systemui.plugins.seedling.statemachine.fluid.L) c0822a13).e.a() == 0);
            case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg15 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.r) obj;
                Intrinsics.checkNotNullParameter(arg15, "arg");
                C0822a c0822a14 = arg15.b;
                return Boolean.valueOf((c0822a14 instanceof C0837k) && ((C0837k) c0822a14).e.b() && ((C0837k) arg15.b).e.u() == 0);
            case 21:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg16 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.r) obj;
                Intrinsics.checkNotNullParameter(arg16, "arg");
                C0822a c0822a15 = arg16.b;
                if (!(c0822a15 instanceof C0838l) || ((C0838l) c0822a15).e.c() <= 0) {
                    z5 = false;
                } else {
                    InterfaceC0839m interfaceC0839m = ((C0838l) arg16.b).e;
                    if ((interfaceC0839m.d() > 0 || interfaceC0839m.e()) && !com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                }
                return Boolean.valueOf(z5);
            case 22:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg17 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.r) obj;
                Intrinsics.checkNotNullParameter(arg17, "arg");
                C0822a c0822a16 = arg17.b;
                return Boolean.valueOf((c0822a16 instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z) && ((com.oplus.systemui.plugins.seedling.statemachine.fluid.z) c0822a16).e.r() && ((com.oplus.systemui.plugins.seedling.statemachine.fluid.z) arg17.b).e.v() == 0 && !com.oplus.systemui.plugins.seedling.statemachine.event.b.b());
            case 23:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg18 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.r) obj;
                Intrinsics.checkNotNullParameter(arg18, "arg");
                C0822a c0822a17 = arg18.b;
                return Boolean.valueOf((c0822a17 instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.v) && ((com.oplus.systemui.plugins.seedling.statemachine.fluid.v) c0822a17).e.a() > 0);
            case 24:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg19 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.r) obj;
                Intrinsics.checkNotNullParameter(arg19, "arg");
                C0822a c0822a18 = arg19.b;
                if (c0822a18 instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.P) {
                    com.oplus.systemui.plugins.seedling.statemachine.fluid.x xVar2 = ((com.oplus.systemui.plugins.seedling.statemachine.fluid.P) c0822a18).e;
                    if ((xVar2 instanceof InterfaceC0839m) && !((InterfaceC0839m) xVar2).e() && ((InterfaceC0839m) ((com.oplus.systemui.plugins.seedling.statemachine.fluid.P) arg19.b).e).u() == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                } else {
                    z6 = false;
                }
                return Boolean.valueOf(z6);
            case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg20 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.r) obj;
                Intrinsics.checkNotNullParameter(arg20, "arg");
                C0822a c0822a19 = arg20.b;
                if ((c0822a19 instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.J) && ((com.oplus.systemui.plugins.seedling.statemachine.fluid.J) c0822a19).e.a() > 0) {
                    com.oplus.systemui.plugins.seedling.statemachine.fluid.C c3 = ((com.oplus.systemui.plugins.seedling.statemachine.fluid.J) arg20.b).e;
                    if (c3.w() == FluidEvents$InstantCardModel.c) {
                        c3.getClass();
                    }
                }
                return false;
            case 26:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg21 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.r) obj;
                Intrinsics.checkNotNullParameter(arg21, "arg");
                C0822a c0822a20 = arg21.b;
                if (!(c0822a20 instanceof C0838l) || ((C0838l) c0822a20).e.c() <= 0) {
                    z7 = false;
                } else {
                    InterfaceC0839m interfaceC0839m2 = ((C0838l) arg21.b).e;
                    if ((interfaceC0839m2.d() > 0 || interfaceC0839m2.e()) && !com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                }
                return Boolean.valueOf(z7);
            case 27:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg22 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.r) obj;
                Intrinsics.checkNotNullParameter(arg22, "arg");
                C0822a c0822a21 = arg22.b;
                return Boolean.valueOf((c0822a21 instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.L) && ((com.oplus.systemui.plugins.seedling.statemachine.fluid.L) c0822a21).e.a() > 0);
            case 28:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg23 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.r) obj;
                Intrinsics.checkNotNullParameter(arg23, "arg");
                C0822a c0822a22 = arg23.b;
                return Boolean.valueOf((c0822a22 instanceof C0841o) && ((C0841o) c0822a22).e.u() > 0);
            default:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg24 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.r) obj;
                Intrinsics.checkNotNullParameter(arg24, "arg");
                C0822a c0822a23 = arg24.b;
                return Boolean.valueOf((c0822a23 instanceof C0836j) && !((C0836j) c0822a23).e.e() && ((C0836j) arg24.b).e.u() > 0);
        }
    }
}
