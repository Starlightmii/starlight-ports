package com.oplus.systemui.plugins.shared.template.section.media;

import android.app.PendingIntent;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.C0294jj;
import com.oplus.systemui.plugins.r8.C0730z8;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.Lg;
import com.oplus.systemui.plugins.r8.Lm;
import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.r8.Sl;
import com.oplus.systemui.plugins.r8.X8;
import com.oplus.systemui.plugins.shared.data.media.model.C0844a;
import com.oplus.systemui.plugins.shared.template.page.viewmodel.C0866b;
import com.oplus.systemui.plugins.shared.template.page.viewmodel.C0873i;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class K0 implements com.oplus.systemui.plugins.shared.template.section.viewmodel.a {
    public final C0294jj A;
    public final C0294jj B;
    public final C0294jj C;
    public final C0294jj D;
    public final C0294jj E;
    public final C0294jj F;
    public final C0294jj G;
    public final C0294jj H;
    public final C0294jj I;
    public final C0294jj J;
    public final C0294jj K;
    public final C0294jj L;
    public final C0294jj M;
    public final C0294jj N;
    public final C0294jj O;
    public final C0294jj P;
    public final C0294jj Q;
    public final C0294jj R;
    public final C0294jj S;
    public final C0294jj T;
    public final C0294jj U;
    public final C0294jj V;
    public final C0294jj W;
    public final C0294jj X;
    public final C0294jj Y;
    public final C0294jj Z;
    public final InterfaceC0172f8 a;
    public final C0294jj a0;
    public final Lm b;
    public final com.oplus.systemui.plugins.shared.template.section.viewmodel.a c;
    public final kotlinx.coroutines.flow.p d;
    public final kotlinx.coroutines.flow.p e;
    public final C0294jj f;
    public final C0294jj g;
    public final C0294jj h;
    public final C0294jj i;
    public final C0294jj j;
    public final C0294jj k;
    public final C0294jj l;
    public final C0294jj m;
    public final C0294jj n;
    public final C0294jj o;
    public final C0294jj p;
    public final C0294jj q;
    public final C0294jj r;
    public final C0294jj s;
    public final C0294jj t;
    public final C0294jj u;
    public final C0294jj v;
    public final C0294jj w;
    public final C0294jj x;
    public final C0294jj y;
    public final C0294jj z;

    /* JADX WARN: Code duplicated, block: B:219:0x0858  */
    /* JADX WARN: Code duplicated, block: B:83:0x02a6  */
    public K0(InterfaceC0172f8 coroutineScope, Lm configFlow, com.oplus.systemui.plugins.shared.template.section.viewmodel.a sectionViewModelImpl, Lg lg, kotlinx.coroutines.flow.p userRequestLyricMode) {
        boolean z;
        com.oplus.systemui.plugins.shared.data.media.model.t tVar;
        boolean z2;
        com.oplus.systemui.plugins.shared.data.media.model.A a;
        com.oplus.systemui.plugins.shared.data.media.model.b bVar;
        List list;
        List list2;
        List list3;
        List list4;
        List list5;
        List list6;
        List list7;
        List list8;
        List list9;
        List list10;
        List list11;
        List list12;
        com.oplus.systemui.plugins.shared.data.media.model.s sVar;
        int i = 19;
        int i2 = 25;
        int i3 = 24;
        int i4 = 27;
        int i5 = 26;
        int i6 = 6;
        int i7 = 3;
        int i8 = 2;
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(configFlow, "configFlow");
        Intrinsics.checkNotNullParameter(sectionViewModelImpl, "sectionViewModelImpl");
        Intrinsics.checkNotNullParameter(userRequestLyricMode, "userRequestLyricMode");
        this.a = coroutineScope;
        this.b = configFlow;
        this.c = sectionViewModelImpl;
        this.d = userRequestLyricMode;
        Boolean bool = Boolean.FALSE;
        kotlinx.coroutines.flow.p pVarA = AbstractC0423o8.a(bool);
        Lm lmO = lg == null ? o(com.oplus.systemui.plugins.shared.data.media.model.k.class, "mpModule") : lg;
        this.e = AbstractC0423o8.a(bool);
        com.oplus.systemui.plugins.baseservice.common.d dVar = new com.oplus.systemui.plugins.baseservice.common.d(i3, new kotlinx.coroutines.flow.j(new Qa[]{pVarA, lmO, configFlow}, new MPSectionViewModel$blockModelFlow$1(4, null)));
        C0730z8 c0730z8 = Sl.a;
        C0294jj c0294jjF = kotlinx.coroutines.flow.c.f(dVar, coroutineScope, c0730z8, lmO.getValue());
        this.f = c0294jjF;
        V v = new V(c0294jjF, i6);
        com.oplus.systemui.livealert.classic.origin.m mVar = new com.oplus.systemui.livealert.classic.origin.m(i2);
        Function2 function2 = kotlinx.coroutines.flow.e.b;
        X8 x8A = kotlinx.coroutines.flow.e.a(v, mVar, function2);
        com.oplus.systemui.plugins.shared.data.media.model.k kVar = (com.oplus.systemui.plugins.shared.data.media.model.k) c0294jjF.getValue();
        C0294jj c0294jjF2 = kotlinx.coroutines.flow.c.f(x8A, coroutineScope, c0730z8, kVar != null ? kVar.c.a : null);
        this.g = c0294jjF2;
        Qa qaC = kotlinx.coroutines.flow.c.c(new V(c0294jjF, 17));
        com.oplus.systemui.plugins.shared.data.media.model.k kVar2 = (com.oplus.systemui.plugins.shared.data.media.model.k) c0294jjF.getValue();
        C0294jj c0294jjF3 = kotlinx.coroutines.flow.c.f(qaC, coroutineScope, c0730z8, kVar2 != null ? kVar2.c.b : null);
        V v2 = new V(c0294jjF2, 23);
        kotlinx.coroutines.flow.o oVar = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.t tVar2 = (com.oplus.systemui.plugins.shared.data.media.model.t) c0294jjF2.getValue();
        this.h = kotlinx.coroutines.flow.c.f(v2, coroutineScope, oVar, tVar2 != null ? tVar2.m : null);
        V v3 = new V(c0294jjF2, i5);
        com.oplus.systemui.plugins.shared.data.media.model.t tVar3 = (com.oplus.systemui.plugins.shared.data.media.model.t) c0294jjF2.getValue();
        this.i = kotlinx.coroutines.flow.c.f(v3, coroutineScope, c0730z8, tVar3 != null ? tVar3.c : null);
        this.j = kotlinx.coroutines.flow.c.f(new C0866b(configFlow, i), coroutineScope, new kotlinx.coroutines.flow.o(), Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) configFlow.getValue()).f));
        V v4 = new V(c0294jjF2, i4);
        kotlinx.coroutines.flow.o oVar2 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.t tVar4 = (com.oplus.systemui.plugins.shared.data.media.model.t) c0294jjF2.getValue();
        this.k = kotlinx.coroutines.flow.c.f(v4, coroutineScope, oVar2, tVar4 != null ? tVar4.d : null);
        V v5 = new V(c0294jjF2, 28);
        kotlinx.coroutines.flow.o oVar3 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.t tVar5 = (com.oplus.systemui.plugins.shared.data.media.model.t) c0294jjF2.getValue();
        this.l = kotlinx.coroutines.flow.c.f(v5, coroutineScope, oVar3, tVar5 != null ? tVar5.f : null);
        V v6 = new V(c0294jjF2, 29);
        kotlinx.coroutines.flow.o oVar4 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.t tVar6 = (com.oplus.systemui.plugins.shared.data.media.model.t) c0294jjF2.getValue();
        this.m = kotlinx.coroutines.flow.c.f(v6, coroutineScope, oVar4, tVar6 != null ? tVar6.j : null);
        I0 i0 = new I0(c0294jjF2, 0);
        kotlinx.coroutines.flow.o oVar5 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.t tVar7 = (com.oplus.systemui.plugins.shared.data.media.model.t) c0294jjF2.getValue();
        this.n = kotlinx.coroutines.flow.c.f(i0, coroutineScope, oVar5, tVar7 != null ? tVar7.k : null);
        C0873i c0873i = new C0873i(c0294jjF2, i5);
        kotlinx.coroutines.flow.o oVar6 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.t tVar8 = (com.oplus.systemui.plugins.shared.data.media.model.t) c0294jjF2.getValue();
        this.o = kotlinx.coroutines.flow.c.f(c0873i, coroutineScope, oVar6, (tVar8 == null || (sVar = tVar8.p) == null) ? null : sVar.a);
        C0873i c0873i2 = new C0873i(c0294jjF2, i4);
        kotlinx.coroutines.flow.o oVar7 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.t tVar9 = (com.oplus.systemui.plugins.shared.data.media.model.t) c0294jjF2.getValue();
        this.p = kotlinx.coroutines.flow.c.f(c0873i2, coroutineScope, oVar7, tVar9 != null ? tVar9.h : null);
        C0873i c0873i3 = new C0873i(c0294jjF2, 28);
        kotlinx.coroutines.flow.o oVar8 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.t tVar10 = (com.oplus.systemui.plugins.shared.data.media.model.t) c0294jjF2.getValue();
        this.q = kotlinx.coroutines.flow.c.f(c0873i3, coroutineScope, oVar8, tVar10 != null ? tVar10.i : null);
        I0 i1 = new I0(c0294jjF3, 1);
        kotlinx.coroutines.flow.o oVar9 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.v vVar = (com.oplus.systemui.plugins.shared.data.media.model.v) c0294jjF3.getValue();
        this.r = kotlinx.coroutines.flow.c.f(i1, coroutineScope, oVar9, Integer.valueOf(vVar != null ? vVar.a : 0));
        V v7 = new V(c0294jjF3, 0);
        kotlinx.coroutines.flow.o oVar10 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.v vVar2 = (com.oplus.systemui.plugins.shared.data.media.model.v) c0294jjF3.getValue();
        this.s = kotlinx.coroutines.flow.c.f(v7, coroutineScope, oVar10, vVar2 != null ? vVar2.b : null);
        V v8 = new V(c0294jjF3, 1);
        kotlinx.coroutines.flow.o oVar11 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.v vVar3 = (com.oplus.systemui.plugins.shared.data.media.model.v) c0294jjF3.getValue();
        this.t = kotlinx.coroutines.flow.c.f(v8, coroutineScope, oVar11, vVar3 != null ? vVar3.c : null);
        V v9 = new V(c0294jjF3, i8);
        kotlinx.coroutines.flow.o oVar12 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.v vVar4 = (com.oplus.systemui.plugins.shared.data.media.model.v) c0294jjF3.getValue();
        C0294jj c0294jjF4 = kotlinx.coroutines.flow.c.f(v9, coroutineScope, oVar12, Boolean.valueOf(vVar4 != null ? vVar4.e : true));
        V v10 = new V(c0294jjF3, i7);
        kotlinx.coroutines.flow.o oVar13 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.v vVar5 = (com.oplus.systemui.plugins.shared.data.media.model.v) c0294jjF3.getValue();
        C0294jj c0294jjF5 = kotlinx.coroutines.flow.c.f(v10, coroutineScope, oVar13, Boolean.valueOf(vVar5 != null ? vVar5.f : true));
        this.u = c0294jjF5;
        kotlinx.coroutines.flow.k kVar3 = new kotlinx.coroutines.flow.k(c0294jjF4, c0294jjF5, new MPSectionViewModel$seekBarManualEnabled$1(3, null));
        kotlinx.coroutines.flow.o oVar14 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.v vVar6 = (com.oplus.systemui.plugins.shared.data.media.model.v) c0294jjF3.getValue();
        if (vVar6 != null ? vVar6.e : true) {
            com.oplus.systemui.plugins.shared.data.media.model.v vVar7 = (com.oplus.systemui.plugins.shared.data.media.model.v) c0294jjF3.getValue();
            if (vVar7 != null ? vVar7.f : true) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        this.v = kotlinx.coroutines.flow.c.f(kVar3, coroutineScope, oVar14, Boolean.valueOf(z));
        V v11 = new V(c0294jjF3, 4);
        InterfaceC0172f8 interfaceC0172f8 = this.a;
        kotlinx.coroutines.flow.o oVar15 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.v vVar8 = (com.oplus.systemui.plugins.shared.data.media.model.v) c0294jjF3.getValue();
        this.w = kotlinx.coroutines.flow.c.f(v11, interfaceC0172f8, oVar15, vVar8 != null ? Boolean.valueOf(vVar8.d) : null);
        X8 x8A2 = kotlinx.coroutines.flow.e.a(new V(c0294jjF2, 5), new N(2), function2);
        InterfaceC0172f8 interfaceC0172f9 = this.a;
        kotlinx.coroutines.flow.o oVar16 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.t tVar11 = (com.oplus.systemui.plugins.shared.data.media.model.t) c0294jjF2.getValue();
        this.x = kotlinx.coroutines.flow.c.f(x8A2, interfaceC0172f9, oVar16, (tVar11 == null || (list12 = tVar11.n) == null) ? null : (com.oplus.systemui.plugins.shared.data.media.model.o) L6.d0(list12, 0));
        X8 x8A3 = kotlinx.coroutines.flow.e.a(new V(c0294jjF2, 7), new N(3), function2);
        InterfaceC0172f8 interfaceC0172f10 = this.a;
        kotlinx.coroutines.flow.o oVar17 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.t tVar12 = (com.oplus.systemui.plugins.shared.data.media.model.t) c0294jjF2.getValue();
        this.y = kotlinx.coroutines.flow.c.f(x8A3, interfaceC0172f10, oVar17, (tVar12 == null || (list11 = tVar12.n) == null) ? null : (com.oplus.systemui.plugins.shared.data.media.model.o) L6.d0(list11, 1));
        X8 x8A4 = kotlinx.coroutines.flow.e.a(new V(c0294jjF2, 8), new N(4), function2);
        InterfaceC0172f8 interfaceC0172f11 = this.a;
        kotlinx.coroutines.flow.o oVar18 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.t tVar13 = (com.oplus.systemui.plugins.shared.data.media.model.t) c0294jjF2.getValue();
        this.z = kotlinx.coroutines.flow.c.f(x8A4, interfaceC0172f11, oVar18, (tVar13 == null || (list10 = tVar13.n) == null) ? null : (com.oplus.systemui.plugins.shared.data.media.model.o) L6.d0(list10, 2));
        X8 x8A5 = kotlinx.coroutines.flow.e.a(new V(c0294jjF2, 9), new N(5), function2);
        InterfaceC0172f8 interfaceC0172f12 = this.a;
        kotlinx.coroutines.flow.o oVar19 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.t tVar14 = (com.oplus.systemui.plugins.shared.data.media.model.t) c0294jjF2.getValue();
        this.A = kotlinx.coroutines.flow.c.f(x8A5, interfaceC0172f12, oVar19, (tVar14 == null || (list9 = tVar14.n) == null) ? null : (com.oplus.systemui.plugins.shared.data.media.model.o) L6.d0(list9, 3));
        X8 x8A6 = kotlinx.coroutines.flow.e.a(new V(c0294jjF2, 10), new N(6), function2);
        InterfaceC0172f8 interfaceC0172f13 = this.a;
        kotlinx.coroutines.flow.o oVar20 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.t tVar15 = (com.oplus.systemui.plugins.shared.data.media.model.t) c0294jjF2.getValue();
        this.B = kotlinx.coroutines.flow.c.f(x8A6, interfaceC0172f13, oVar20, (tVar15 == null || (list8 = tVar15.n) == null) ? null : (com.oplus.systemui.plugins.shared.data.media.model.o) L6.d0(list8, 4));
        X8 x8A7 = kotlinx.coroutines.flow.e.a(new V(c0294jjF2, 11), new N(7), function2);
        InterfaceC0172f8 interfaceC0172f14 = this.a;
        kotlinx.coroutines.flow.o oVar21 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.t tVar16 = (com.oplus.systemui.plugins.shared.data.media.model.t) this.g.getValue();
        this.C = kotlinx.coroutines.flow.c.f(x8A7, interfaceC0172f14, oVar21, (tVar16 == null || (list7 = tVar16.n) == null) ? null : (com.oplus.systemui.plugins.shared.data.media.model.o) L6.d0(list7, 5));
        V v12 = new V(this.g, 12);
        InterfaceC0172f8 interfaceC0172f15 = this.a;
        kotlinx.coroutines.flow.o oVar22 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.t tVar17 = (com.oplus.systemui.plugins.shared.data.media.model.t) this.g.getValue();
        this.D = kotlinx.coroutines.flow.c.f(v12, interfaceC0172f15, oVar22, tVar17 != null ? tVar17.b : null);
        V v13 = new V(this.g, 13);
        InterfaceC0172f8 interfaceC0172f16 = this.a;
        kotlinx.coroutines.flow.o oVar23 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.t tVar18 = (com.oplus.systemui.plugins.shared.data.media.model.t) this.g.getValue();
        this.E = kotlinx.coroutines.flow.c.f(v13, interfaceC0172f16, oVar23, tVar18 != null ? tVar18.e : null);
        kotlinx.coroutines.flow.k kVar4 = new kotlinx.coroutines.flow.k(this.g, this.b, new MPSectionViewModel$picList$1(3, null));
        MPSectionViewModel$picList$2 mPSectionViewModel$picList$2 = new MPSectionViewModel$picList$2(2, com.oplus.systemui.plugins.shared.data.media.model.o.k, com.oplus.systemui.plugins.shared.data.media.model.n.class, "listHashCodeEquals", "listHashCodeEquals(Ljava/util/List;Ljava/util/List;)Z", 0);
        Function1 function1 = kotlinx.coroutines.flow.e.a;
        Intrinsics.checkNotNull(mPSectionViewModel$picList$2, "null cannot be cast to non-null type kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Boolean>");
        this.F = kotlinx.coroutines.flow.c.f(kotlinx.coroutines.flow.e.a(kVar4, function1, (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(mPSectionViewModel$picList$2, 2)), this.a, new kotlinx.coroutines.flow.o(), (((com.oplus.systemui.plugins.shared.data.model.h) this.b.getValue()).x || (tVar = (com.oplus.systemui.plugins.shared.data.media.model.t) this.g.getValue()) == null) ? null : tVar.o);
        X8 x8A8 = kotlinx.coroutines.flow.e.a(new V(this.g, 14), new com.oplus.systemui.livealert.classic.origin.m(i5), function2);
        InterfaceC0172f8 interfaceC0172f17 = this.a;
        kotlinx.coroutines.flow.o oVar24 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.t tVar19 = (com.oplus.systemui.plugins.shared.data.media.model.t) this.g.getValue();
        this.G = kotlinx.coroutines.flow.c.f(x8A8, interfaceC0172f17, oVar24, (tVar19 == null || (list6 = tVar19.o) == null) ? null : (com.oplus.systemui.plugins.shared.data.media.model.o) L6.d0(list6, 0));
        X8 x8A9 = kotlinx.coroutines.flow.e.a(new V(this.g, 15), new com.oplus.systemui.livealert.classic.origin.m(i4), function2);
        InterfaceC0172f8 interfaceC0172f18 = this.a;
        kotlinx.coroutines.flow.o oVar25 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.t tVar20 = (com.oplus.systemui.plugins.shared.data.media.model.t) this.g.getValue();
        this.H = kotlinx.coroutines.flow.c.f(x8A9, interfaceC0172f18, oVar25, (tVar20 == null || (list5 = tVar20.o) == null) ? null : (com.oplus.systemui.plugins.shared.data.media.model.o) L6.d0(list5, 1));
        X8 x8A10 = kotlinx.coroutines.flow.e.a(new V(this.g, 16), new com.oplus.systemui.livealert.classic.origin.m(28), function2);
        InterfaceC0172f8 interfaceC0172f19 = this.a;
        kotlinx.coroutines.flow.o oVar26 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.t tVar21 = (com.oplus.systemui.plugins.shared.data.media.model.t) this.g.getValue();
        this.I = kotlinx.coroutines.flow.c.f(x8A10, interfaceC0172f19, oVar26, (tVar21 == null || (list4 = tVar21.o) == null) ? null : (com.oplus.systemui.plugins.shared.data.media.model.o) L6.d0(list4, 2));
        X8 x8A11 = kotlinx.coroutines.flow.e.a(new V(this.g, 18), new com.oplus.systemui.livealert.classic.origin.m(29), function2);
        InterfaceC0172f8 interfaceC0172f20 = this.a;
        kotlinx.coroutines.flow.o oVar27 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.t tVar22 = (com.oplus.systemui.plugins.shared.data.media.model.t) this.g.getValue();
        this.J = kotlinx.coroutines.flow.c.f(x8A11, interfaceC0172f20, oVar27, (tVar22 == null || (list3 = tVar22.o) == null) ? null : (com.oplus.systemui.plugins.shared.data.media.model.o) L6.d0(list3, 3));
        X8 x8A12 = kotlinx.coroutines.flow.e.a(new V(this.g, i), new N(0), function2);
        InterfaceC0172f8 interfaceC0172f21 = this.a;
        kotlinx.coroutines.flow.o oVar28 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.t tVar23 = (com.oplus.systemui.plugins.shared.data.media.model.t) this.g.getValue();
        this.K = kotlinx.coroutines.flow.c.f(x8A12, interfaceC0172f21, oVar28, (tVar23 == null || (list2 = tVar23.o) == null) ? null : (com.oplus.systemui.plugins.shared.data.media.model.o) L6.d0(list2, 4));
        X8 x8A13 = kotlinx.coroutines.flow.e.a(new V(this.g, 20), new N(1), function2);
        InterfaceC0172f8 interfaceC0172f22 = this.a;
        kotlinx.coroutines.flow.o oVar29 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.t tVar24 = (com.oplus.systemui.plugins.shared.data.media.model.t) this.g.getValue();
        this.L = kotlinx.coroutines.flow.c.f(x8A13, interfaceC0172f22, oVar29, (tVar24 == null || (list = tVar24.o) == null) ? null : (com.oplus.systemui.plugins.shared.data.media.model.o) L6.d0(list, 5));
        V v14 = new V(this.f, 21);
        InterfaceC0172f8 interfaceC0172f23 = this.a;
        kotlinx.coroutines.flow.o oVar30 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.k kVar5 = (com.oplus.systemui.plugins.shared.data.media.model.k) this.f.getValue();
        this.M = kotlinx.coroutines.flow.c.f(v14, interfaceC0172f23, oVar30, Integer.valueOf(kVar5 != null ? kVar5.b : 0));
        V v15 = new V(this.k, 22);
        InterfaceC0172f8 interfaceC0172f24 = this.a;
        kotlinx.coroutines.flow.o oVar31 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.y yVar = (com.oplus.systemui.plugins.shared.data.media.model.y) this.k.getValue();
        this.N = kotlinx.coroutines.flow.c.f(v15, interfaceC0172f24, oVar31, (yVar == null || (a = yVar.a) == null || (bVar = a.e) == null) ? new C0844a(0, 0, 0, 0, 0, 0, 0) : bVar.b);
        Lm lm = this.b;
        this.O = kotlinx.coroutines.flow.c.f(new com.oplus.systemui.plugins.shared.template.page.viewmodel.F(lm, 6), this.a, new kotlinx.coroutines.flow.o(), Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) lm.getValue()).v));
        this.P = kotlinx.coroutines.flow.c.f(new com.oplus.systemui.plugins.shared.template.page.viewmodel.F(this.b, 7), this.a, c0730z8, Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) this.b.getValue()).r));
        this.Q = kotlinx.coroutines.flow.c.f(new com.oplus.systemui.plugins.shared.template.page.viewmodel.F(this.b, 8), this.a, new kotlinx.coroutines.flow.o(), Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) this.b.getValue()).A == 2));
        this.R = kotlinx.coroutines.flow.c.f(new com.oplus.systemui.plugins.shared.template.page.viewmodel.F(this.b, 9), this.a, new kotlinx.coroutines.flow.o(), Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) this.b.getValue()).G));
        this.S = kotlinx.coroutines.flow.c.f(new com.oplus.systemui.plugins.shared.template.page.viewmodel.F(this.b, 10), this.a, new kotlinx.coroutines.flow.o(), Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) this.b.getValue()).H));
        this.T = kotlinx.coroutines.flow.c.f(new com.oplus.systemui.plugins.shared.template.page.viewmodel.F(this.b, 11), this.a, new kotlinx.coroutines.flow.o(), Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) this.b.getValue()).I));
        C0294jj c0294jjF6 = kotlinx.coroutines.flow.c.f(new com.oplus.systemui.plugins.shared.template.page.viewmodel.F(this.b, 12), this.a, new kotlinx.coroutines.flow.o(), Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) this.b.getValue()).x));
        this.U = c0294jjF6;
        this.V = kotlinx.coroutines.flow.c.f(new com.oplus.systemui.plugins.shared.template.page.viewmodel.F(this.b, 13), this.a, new kotlinx.coroutines.flow.o(), Integer.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) this.b.getValue()).o));
        kotlinx.coroutines.flow.internal.c cVarG = kotlinx.coroutines.flow.c.g(new kotlinx.coroutines.flow.k(this.o, kotlinx.coroutines.flow.c.c(new V(this.g, 24)), new MPSectionViewModel$hasLyricFlow$2(3, null)), new MPSectionViewModel$hasLyricFlow$3(3, null));
        InterfaceC0172f8 interfaceC0172f25 = this.a;
        List list13 = (List) this.o.getValue();
        C0294jj c0294jjF7 = kotlinx.coroutines.flow.c.f(cVarG, interfaceC0172f25, c0730z8, Boolean.valueOf(list13 == null || (!list13.isEmpty() && list13.size() > 3)));
        this.W = c0294jjF7;
        this.X = kotlinx.coroutines.flow.c.f(new kotlinx.coroutines.flow.j(new Qa[]{c0294jjF6, this.g, this.b, this.d, c0294jjF7}, new MPSectionViewModel$lyricIconModel$1(null)), this.a, new kotlinx.coroutines.flow.o(), com.oplus.systemui.plugins.shared.template.section.model.media.l.a);
        kotlinx.coroutines.flow.j jVar = new kotlinx.coroutines.flow.j(new Qa[]{c0294jjF7, this.g, this.b, this.d}, new MPSectionViewModel$lyricUiMode$1(5, null));
        InterfaceC0172f8 interfaceC0172f26 = this.a;
        if (((com.oplus.systemui.plugins.shared.data.model.h) this.b.getValue()).C || !((Boolean) this.d.getValue()).booleanValue()) {
            z2 = false;
        } else {
            List list14 = (List) this.o.getValue();
            if (list14 == null || list14.size() > 3) {
                com.oplus.systemui.plugins.shared.data.media.model.t tVar25 = (com.oplus.systemui.plugins.shared.data.media.model.t) this.g.getValue();
                if (tVar25 != null && tVar25.q) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
        }
        this.Y = kotlinx.coroutines.flow.c.f(jVar, interfaceC0172f26, c0730z8, Boolean.valueOf(z2));
        this.Z = kotlinx.coroutines.flow.c.f(new V(this.g, 25), this.a, new kotlinx.coroutines.flow.o(), bool);
        this.a0 = kotlinx.coroutines.flow.c.f(new kotlinx.coroutines.flow.j(new Qa[]{this.b, this.c.p(), this.e}, new MPSectionViewModel$canUpdateLyric$1(4, null)), this.a, new kotlinx.coroutines.flow.o(), bool);
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Qa a() {
        return this.c.a();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm b() {
        return this.R;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final com.oplus.systemui.plugins.shared.template.action.a c() {
        return this.c.c();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm d() {
        return this.c.d();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm e() {
        return this.c.e();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Qa f() {
        return this.c.f();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm g() {
        return this.c.g();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final com.oplus.systemui.plugins.shared.template.animator.page.d h() {
        return this.c.h();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm i() {
        return this.c.i();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Qa j() {
        return this.c.j();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm k() {
        return this.c.k();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm l() {
        return this.T;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm m() {
        return this.c.m();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final com.oplus.systemui.plugins.shared.template.component.model.v n(Class clazz, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return this.c.n(clazz, name);
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm o(Class clazz, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return this.c.o(clazz, name);
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Qa p() {
        return this.c.p();
    }

    public final boolean q() {
        PendingIntent pendingIntent = (PendingIntent) ((kotlinx.coroutines.flow.p) this.i.b).getValue();
        if (pendingIntent == null) {
            return false;
        }
        try {
            if (!pendingIntent.isActivity()) {
                pendingIntent.send();
                return true;
            }
            com.oplus.systemui.plugins.shared.template.action.a aVarC = this.c.c();
            if (aVarC != null && aVarC.f(pendingIntent)) {
                return true;
            }
            pendingIntent.send();
            return true;
        } catch (PendingIntent.CanceledException unused) {
            return false;
        }
    }
}
