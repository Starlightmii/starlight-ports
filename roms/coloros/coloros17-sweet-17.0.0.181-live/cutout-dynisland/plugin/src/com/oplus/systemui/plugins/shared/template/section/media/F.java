package com.oplus.systemui.plugins.shared.template.section.media;

import com.oplus.systemui.plugins.r8.C0294jj;
import com.oplus.systemui.plugins.r8.C0730z8;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.Lm;
import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.r8.Sl;
import com.oplus.systemui.plugins.r8.X8;
import com.oplus.systemui.plugins.shared.data.media.model.C0844a;
import com.oplus.systemui.plugins.shared.template.page.viewmodel.C0866b;
import com.oplus.systemui.plugins.shared.template.page.viewmodel.C0873i;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class F implements com.oplus.systemui.plugins.shared.template.section.viewmodel.a {
    public final Lm a;
    public final com.oplus.systemui.plugins.shared.template.section.viewmodel.a b;
    public final C0294jj c;
    public final C0294jj d;
    public final C0294jj e;
    public final C0294jj f;
    public final C0294jj g;
    public final C0294jj h;
    public final C0294jj i;
    public final C0294jj j;
    public final C0294jj k;
    public final C0294jj l;
    public final C0294jj m;
    public final C0294jj n;

    public F(InterfaceC0172f8 coroutineScope, Lm configFlow, com.oplus.systemui.plugins.shared.template.section.viewmodel.a sectionViewModelImpl) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(configFlow, "configFlow");
        Intrinsics.checkNotNullParameter(sectionViewModelImpl, "sectionViewModelImpl");
        this.a = configFlow;
        this.b = sectionViewModelImpl;
        Lm lmO = o(com.oplus.systemui.plugins.shared.data.media.model.m.class, "mpModule");
        com.oplus.systemui.plugins.shared.template.page.viewmodel.u uVar = new com.oplus.systemui.plugins.shared.template.page.viewmodel.u(new kotlinx.coroutines.flow.k(lmO, configFlow, new MPMiniSectionViewModel$itemFlow$1(3, null)), 1);
        C0730z8 c0730z8 = Sl.a;
        com.oplus.systemui.plugins.shared.data.media.model.m mVar = (com.oplus.systemui.plugins.shared.data.media.model.m) lmO.getValue();
        C0294jj c0294jjF = kotlinx.coroutines.flow.c.f(uVar, coroutineScope, c0730z8, (mVar == null || (arrayList = mVar.a) == null) ? null : (com.oplus.systemui.plugins.shared.data.media.model.x) L6.d0(arrayList, ((com.oplus.systemui.plugins.shared.data.model.h) configFlow.getValue()).u));
        Qa qaC = kotlinx.coroutines.flow.c.c(new C0873i(c0294jjF, 18));
        kotlinx.coroutines.flow.o oVar = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.x xVar = (com.oplus.systemui.plugins.shared.data.media.model.x) c0294jjF.getValue();
        this.c = kotlinx.coroutines.flow.c.f(qaC, coroutineScope, oVar, xVar != null ? xVar.c : null);
        Qa qaC2 = kotlinx.coroutines.flow.c.c(new C0873i(c0294jjF, 19));
        kotlinx.coroutines.flow.o oVar2 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.x xVar2 = (com.oplus.systemui.plugins.shared.data.media.model.x) c0294jjF.getValue();
        this.d = kotlinx.coroutines.flow.c.f(qaC2, coroutineScope, oVar2, xVar2 != null ? xVar2.d : "");
        Qa qaC3 = kotlinx.coroutines.flow.c.c(new C0873i(c0294jjF, 20));
        kotlinx.coroutines.flow.o oVar3 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.x xVar3 = (com.oplus.systemui.plugins.shared.data.media.model.x) c0294jjF.getValue();
        this.e = kotlinx.coroutines.flow.c.f(qaC3, coroutineScope, oVar3, xVar3 != null ? xVar3.e : null);
        this.f = kotlinx.coroutines.flow.c.f(new C0866b(configFlow, 12), coroutineScope, new kotlinx.coroutines.flow.o(), Integer.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) configFlow.getValue()).p));
        this.g = kotlinx.coroutines.flow.c.f(new C0866b(configFlow, 13), coroutineScope, new kotlinx.coroutines.flow.o(), Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) configFlow.getValue()).q));
        this.h = kotlinx.coroutines.flow.c.f(new C0866b(configFlow, 14), coroutineScope, new kotlinx.coroutines.flow.o(), Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) configFlow.getValue()).r));
        X8 x8A = kotlinx.coroutines.flow.e.a(new C0873i(c0294jjF, 21), new com.oplus.systemui.livealert.classic.origin.m(24), kotlinx.coroutines.flow.e.b);
        kotlinx.coroutines.flow.o oVar4 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.x xVar4 = (com.oplus.systemui.plugins.shared.data.media.model.x) c0294jjF.getValue();
        this.i = kotlinx.coroutines.flow.c.f(x8A, coroutineScope, oVar4, xVar4 != null ? xVar4.g : null);
        Qa qaC4 = kotlinx.coroutines.flow.c.c(new C0873i(c0294jjF, 22));
        kotlinx.coroutines.flow.o oVar5 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.x xVar5 = (com.oplus.systemui.plugins.shared.data.media.model.x) c0294jjF.getValue();
        this.j = kotlinx.coroutines.flow.c.f(qaC4, coroutineScope, oVar5, xVar5 != null ? Boolean.valueOf(xVar5.h) : null);
        Qa qaC5 = kotlinx.coroutines.flow.c.c(new C0873i(c0294jjF, 23));
        kotlinx.coroutines.flow.o oVar6 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.x xVar6 = (com.oplus.systemui.plugins.shared.data.media.model.x) c0294jjF.getValue();
        this.k = kotlinx.coroutines.flow.c.f(qaC5, coroutineScope, oVar6, xVar6 != null ? xVar6.f : null);
        Qa qaC6 = kotlinx.coroutines.flow.c.c(new C0873i(c0294jjF, 16));
        kotlinx.coroutines.flow.o oVar7 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.x xVar7 = (com.oplus.systemui.plugins.shared.data.media.model.x) c0294jjF.getValue();
        this.l = kotlinx.coroutines.flow.c.f(qaC6, coroutineScope, oVar7, xVar7 != null ? xVar7.i : new C0844a(0, 0, 0, 0, 0, 0, 0));
        Qa qaC7 = kotlinx.coroutines.flow.c.c(new C0873i(c0294jjF, 17));
        kotlinx.coroutines.flow.o oVar8 = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.media.model.x xVar8 = (com.oplus.systemui.plugins.shared.data.media.model.x) c0294jjF.getValue();
        this.m = kotlinx.coroutines.flow.c.f(qaC7, coroutineScope, oVar8, xVar8 != null ? xVar8.b : null);
        this.n = kotlinx.coroutines.flow.c.f(new C0866b(configFlow, 10), coroutineScope, new kotlinx.coroutines.flow.o(), Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) configFlow.getValue()).G));
        kotlinx.coroutines.flow.c.f(new C0866b(configFlow, 11), coroutineScope, new kotlinx.coroutines.flow.o(), Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) configFlow.getValue()).H));
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Qa a() {
        return this.b.a();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm b() {
        return this.n;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final com.oplus.systemui.plugins.shared.template.action.a c() {
        return this.b.c();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm d() {
        return this.b.d();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm e() {
        return this.b.e();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Qa f() {
        return this.b.f();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm g() {
        return this.b.g();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final com.oplus.systemui.plugins.shared.template.animator.page.d h() {
        return this.b.h();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm i() {
        return this.b.i();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Qa j() {
        return this.b.j();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm k() {
        return this.b.k();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm l() {
        return this.b.l();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm m() {
        return this.b.m();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final com.oplus.systemui.plugins.shared.template.component.model.v n(Class clazz, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return this.b.n(clazz, name);
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm o(Class clazz, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return this.b.o(clazz, name);
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Qa p() {
        return this.b.p();
    }
}
