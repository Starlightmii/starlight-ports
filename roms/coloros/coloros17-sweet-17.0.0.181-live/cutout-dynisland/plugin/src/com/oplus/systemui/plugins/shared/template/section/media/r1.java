package com.oplus.systemui.plugins.shared.template.section.media;

import android.animation.LayoutTransition;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Ra;
import com.oplus.systemui.plugins.shared.data.media.model.C0844a;
import com.oplus.systemui.plugins.shared.template.component.media.view.OplusLottieAnimationView;
import com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class r1 implements Ra {
    public final /* synthetic */ int b;
    public final /* synthetic */ s1 c;

    public /* synthetic */ r1(s1 s1Var, int i) {
        this.b = i;
        this.c = s1Var;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        com.oplus.systemui.plugins.shared.data.media.model.q qVar;
        com.oplus.systemui.plugins.shared.data.media.model.A a;
        int i = 8;
        int i2 = 0;
        String str = null;
        drawable = null;
        Drawable drawable = null;
        str = null;
        String str2 = null;
        s1 s1Var = this.c;
        switch (this.b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                InterfaceC0206ge interfaceC0206ge = s1.B0;
                s1Var.C(zBooleanValue);
                break;
            case 1:
                s1Var.N(s1Var.G, ((Number) obj).intValue(), false);
                break;
            case 2:
                com.oplus.systemui.plugins.shared.data.media.model.o oVar = (com.oplus.systemui.plugins.shared.data.media.model.o) obj;
                s1Var.H(s1Var.v, oVar, false);
                k1 k1Var = s1Var.W;
                if (k1Var == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clickCallback");
                    k1Var = null;
                }
                s1Var.t(s1Var.v, oVar, null, k1Var);
                break;
            case 3:
                com.oplus.systemui.plugins.shared.data.media.model.o oVar2 = (com.oplus.systemui.plugins.shared.data.media.model.o) obj;
                s1Var.H(s1Var.w, oVar2, false);
                k1 k1Var2 = s1Var.W;
                if (k1Var2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clickCallback");
                    k1Var2 = null;
                }
                s1Var.t(s1Var.w, oVar2, null, k1Var2);
                break;
            case 4:
                com.oplus.systemui.plugins.shared.data.media.model.o oVar3 = (com.oplus.systemui.plugins.shared.data.media.model.o) obj;
                s1Var.H(s1Var.x, oVar3, false);
                k1 k1Var3 = s1Var.W;
                if (k1Var3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clickCallback");
                    k1Var3 = null;
                }
                s1Var.t(s1Var.x, oVar3, null, k1Var3);
                break;
            case 5:
                ((Boolean) obj).booleanValue();
                s1.r(s1Var);
                break;
            case 6:
                ((Boolean) obj).booleanValue();
                for (OplusLottieAnimationView oplusLottieAnimationView : H6.S(s1Var.v, s1Var.x, s1Var.y, s1Var.w)) {
                    if (oplusLottieAnimationView.isClickable()) {
                        s1Var.s(oplusLottieAnimationView);
                    }
                }
                ArrayList arrayList = s1Var.P;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    CustomLottieView customLottieView = (CustomLottieView) obj2;
                    if (customLottieView.isClickable()) {
                        s1Var.s(customLottieView);
                    }
                }
                break;
            case 7:
                if (((Boolean) obj).booleanValue()) {
                    s1Var.G.setUseMaterialEffect(1);
                } else {
                    s1Var.G.setUseMaterialEffect(0);
                }
                InterfaceC0206ge interfaceC0206ge2 = s1.B0;
                s1Var.M();
                break;
            case 8:
                com.oplus.systemui.plugins.shared.data.media.model.o oVar4 = (com.oplus.systemui.plugins.shared.data.media.model.o) obj;
                s1Var.H(s1Var.y, oVar4, false);
                k1 k1Var4 = s1Var.W;
                if (k1Var4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clickCallback");
                    k1Var4 = null;
                }
                s1Var.t(s1Var.y, oVar4, null, k1Var4);
                break;
            case 9:
                com.oplus.systemui.plugins.shared.data.media.model.o oVar5 = (com.oplus.systemui.plugins.shared.data.media.model.o) obj;
                InterfaceC0206ge interfaceC0206ge3 = s1.B0;
                if (oVar5 != null) {
                    s1Var.getClass();
                    str = oVar5.g;
                }
                s1Var.G.setContentDescription(str);
                break;
            case 10:
                String str3 = (String) obj;
                InterfaceC0206ge interfaceC0206ge4 = s1.B0;
                if (str3 != null) {
                    s1Var.l.setContentDescription(str3);
                    s1Var.r.setContentDescription(str3);
                    s1Var.u.setContentDescription(str3);
                    s1Var.s.setContentDescription(str3);
                    s1Var.t.setContentDescription(str3);
                } else {
                    s1Var.getClass();
                }
                break;
            case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                List list = (List) obj;
                if (list != null) {
                    InterfaceC0206ge interfaceC0206ge5 = s1.B0;
                    s1Var.getClass();
                    if (!list.isEmpty()) {
                        i = 0;
                    }
                }
                s1Var.O.setVisibility(i);
                s1Var.B();
                break;
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                int iIntValue = ((Number) obj).intValue();
                if (!((Boolean) ((kotlinx.coroutines.flow.p) s1Var.k.Q.b).getValue()).booleanValue()) {
                    s1Var.M();
                }
                com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerSection", AbstractC0517rj.h(iIntValue, "mediaPlayer card backgroundColor: "), null, 8);
                break;
            case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                InterfaceC0206ge interfaceC0206ge6 = s1.B0;
                s1Var.M();
                s1.r(s1Var);
                com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerSection", "mediaPlayer card primaryColor: " + ((C0844a) obj), null, 8);
                break;
            case 14:
                ((Boolean) obj).getClass();
                ArrayList arrayList2 = s1Var.Y;
                int size2 = arrayList2.size();
                while (true) {
                    K0 k0 = s1Var.k;
                    if (i2 >= size2) {
                        s1Var.L();
                        s1Var.P(s1Var.E, (Long) ((kotlinx.coroutines.flow.p) k0.s.b).getValue());
                        Long l = (Long) ((kotlinx.coroutines.flow.p) k0.t.b).getValue();
                        s1Var.P(s1Var.D, l != null ? Boxing.boxLong(l.longValue() / 1000) : null);
                        s1Var.u0 = SystemClock.elapsedRealtime();
                    } else {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        ((com.oplus.systemui.plugins.shared.template.component.media.view.u) obj3).d(((Boolean) k0.c.g().getValue()).booleanValue());
                    }
                    break;
                }
                break;
            case 15:
                com.oplus.systemui.plugins.shared.data.model.h config = (com.oplus.systemui.plugins.shared.data.model.h) obj;
                T0 t0 = s1Var.a0;
                if (t0 != null) {
                    Intrinsics.checkNotNullParameter(config, "config");
                    t0.a().e = config.C;
                }
                int i3 = s1Var.M;
                int i4 = config.D;
                if (i3 != i4) {
                    s1Var.M = i4;
                    ViewGroup viewGroup = s1Var.F;
                    LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
                    if (layoutTransition != null) {
                        s1Var.z("before_refresh");
                        viewGroup.setLayoutTransition(null);
                        viewGroup.requestLayout();
                        if (!viewGroup.isLaidOut() || viewGroup.isLayoutRequested()) {
                            viewGroup.addOnLayoutChangeListener(new Q0(2, s1Var, layoutTransition));
                        } else if (viewGroup.getLayoutTransition() == null) {
                            s1Var.z("after_layout");
                            viewGroup.setLayoutTransition(layoutTransition);
                        }
                    }
                    s1Var.B();
                }
                int i5 = s1Var.m0;
                K0 k1 = s1Var.k;
                if (i5 == ((com.oplus.systemui.plugins.shared.data.model.h) k1.b.getValue()).u) {
                    com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerSection", "mediaIndex update. pkg:" + ((kotlinx.coroutines.flow.p) k1.h.b).getValue(), null, 8);
                    s1Var.A((com.oplus.systemui.plugins.shared.data.media.model.y) ((kotlinx.coroutines.flow.p) k1.k.b).getValue());
                }
                break;
            case 16:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerSection", "canUpdateLyric: " + zBooleanValue2 + ", ntf: " + ((com.oplus.systemui.plugins.shared.data.model.h) s1Var.k.b.getValue()).x, null, 8);
                boolean z = zBooleanValue2 ^ true;
                s1Var.A.b(z);
                s1Var.B.b(z);
                if (zBooleanValue2) {
                    s1Var.O(false);
                    s1Var.N(s1Var.G, ((Number) ((kotlinx.coroutines.flow.p) s1Var.k.r.b).getValue()).intValue(), true);
                    com.oplus.systemui.plugins.shared.template.component.light.f fVar = s1Var.q.F;
                    if (fVar != null) {
                        fVar.d("MediaBackGroundView");
                    }
                }
                break;
            case 17:
                com.oplus.systemui.plugins.shared.data.media.model.y yVar = (com.oplus.systemui.plugins.shared.data.media.model.y) obj;
                if (yVar != null && (qVar = yVar.b) != null) {
                    str2 = qVar.b;
                }
                boolean z2 = str2 == null;
                OplusLottieAnimationView oplusLottieAnimationView2 = s1Var.u;
                oplusLottieAnimationView2.setClipToOutline(z2);
                if (z2) {
                    oplusLottieAnimationView2.setOutlineProvider((q1) s1Var.o0.getValue());
                } else {
                    oplusLottieAnimationView2.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
                }
                s1.I(s1Var, s1Var.u, yVar, false, 12);
                break;
            case 18:
                com.oplus.systemui.plugins.shared.data.media.model.y yVar2 = (com.oplus.systemui.plugins.shared.data.media.model.y) obj;
                CustomLottieView customLottieView2 = s1Var.C;
                if (yVar2 != null && (a = yVar2.a) != null) {
                    drawable = a.a;
                }
                customLottieView2.setImageDrawable(drawable);
                s1Var.G(yVar2);
                break;
            case 19:
                s1Var.C.setContentDescription((String) obj);
                break;
            default:
                ((Boolean) obj).getClass();
                InterfaceC0206ge interfaceC0206ge7 = s1.B0;
                s1Var.G.setEnabled(((Boolean) ((kotlinx.coroutines.flow.p) s1Var.k.v.b).getValue()).booleanValue());
                break;
        }
        return Unit.a;
    }
}
