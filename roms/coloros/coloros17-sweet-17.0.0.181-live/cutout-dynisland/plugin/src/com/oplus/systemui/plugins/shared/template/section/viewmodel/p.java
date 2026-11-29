package com.oplus.systemui.plugins.shared.template.section.viewmodel;

import com.oplus.systemui.plugins.r8.C0294jj;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Lm;
import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.shared.data.model.LayoutAlign;
import com.oplus.systemui.plugins.shared.template.component.model.v;
import com.oplus.systemui.plugins.shared.template.page.viewmodel.C0866b;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class p implements a {
    public final InterfaceC0172f8 a;
    public final C0294jj b;
    public final C0294jj c;
    public final com.oplus.systemui.plugins.shared.template.action.a d;
    public final com.oplus.systemui.plugins.shared.template.animator.page.d e;
    public final C0294jj f;
    public final C0294jj g;
    public final C0294jj h;
    public final C0294jj i;
    public final C0866b j;
    public final C0294jj k;
    public final C0294jj l;
    public final C0294jj m;
    public final C0294jj n;
    public final C0294jj o;
    public final C0294jj p;
    public final C0294jj q;

    public p(InterfaceC0172f8 coroutineScope, C0294jj sectionTemplateFlow, C0294jj dataRepoFlow, Lm configFlow, com.oplus.systemui.plugins.shared.template.action.a aVar, com.oplus.systemui.plugins.shared.template.animator.page.d dVar) {
        Map map;
        LayoutAlign layoutAlign;
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(sectionTemplateFlow, "sectionTemplateFlow");
        Intrinsics.checkNotNullParameter(dataRepoFlow, "dataRepoFlow");
        Intrinsics.checkNotNullParameter(configFlow, "configFlow");
        this.a = coroutineScope;
        this.b = sectionTemplateFlow;
        this.c = dataRepoFlow;
        this.d = aVar;
        this.e = dVar;
        C0866b c0866b = new C0866b(sectionTemplateFlow, 24);
        kotlinx.coroutines.flow.o oVar = new kotlinx.coroutines.flow.o();
        Object value = sectionTemplateFlow.getValue();
        com.oplus.systemui.plugins.shared.data.model.e eVar = value instanceof com.oplus.systemui.plugins.shared.data.model.e ? (com.oplus.systemui.plugins.shared.data.model.e) value : null;
        this.f = kotlinx.coroutines.flow.c.f(c0866b, coroutineScope, oVar, (eVar == null || (layoutAlign = eVar.a) == null) ? LayoutAlign.b : layoutAlign);
        C0866b c0866b2 = new C0866b(sectionTemplateFlow, 25);
        kotlinx.coroutines.flow.o oVar2 = new kotlinx.coroutines.flow.o();
        Object value2 = sectionTemplateFlow.getValue();
        com.oplus.systemui.plugins.shared.data.model.e eVar2 = value2 instanceof com.oplus.systemui.plugins.shared.data.model.e ? (com.oplus.systemui.plugins.shared.data.model.e) value2 : null;
        this.g = kotlinx.coroutines.flow.c.f(c0866b2, coroutineScope, oVar2, eVar2 != null ? eVar2.d : null);
        C0866b c0866b3 = new C0866b(sectionTemplateFlow, 26);
        kotlinx.coroutines.flow.o oVar3 = new kotlinx.coroutines.flow.o();
        Object value3 = sectionTemplateFlow.getValue();
        com.oplus.systemui.plugins.shared.data.model.e eVar3 = value3 instanceof com.oplus.systemui.plugins.shared.data.model.e ? (com.oplus.systemui.plugins.shared.data.model.e) value3 : null;
        this.h = kotlinx.coroutines.flow.c.f(c0866b3, coroutineScope, oVar3, (eVar3 == null || (map = eVar3.e) == null) ? kotlin.collections.a.E() : map);
        this.i = kotlinx.coroutines.flow.c.f(new C0866b(configFlow, 27), coroutineScope, new kotlinx.coroutines.flow.o(), Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) configFlow.getValue()).f));
        this.j = new C0866b(sectionTemplateFlow, 28);
        boolean z = false;
        this.k = kotlinx.coroutines.flow.c.f(new C0866b(configFlow, 29), coroutineScope, new kotlinx.coroutines.flow.o(), Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) configFlow.getValue()).g && !((com.oplus.systemui.plugins.shared.data.model.h) configFlow.getValue()).i && ((com.oplus.systemui.plugins.shared.data.model.h) configFlow.getValue()).j));
        this.l = kotlinx.coroutines.flow.c.f(new m(configFlow, 0), coroutineScope, new kotlinx.coroutines.flow.o(), Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) configFlow.getValue()).k));
        this.m = kotlinx.coroutines.flow.c.f(new m(configFlow, 1), coroutineScope, new kotlinx.coroutines.flow.o(), Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) configFlow.getValue()).g && !((com.oplus.systemui.plugins.shared.data.model.h) configFlow.getValue()).i && ((com.oplus.systemui.plugins.shared.data.model.h) configFlow.getValue()).y));
        this.n = kotlinx.coroutines.flow.c.f(new m(configFlow, 2), coroutineScope, new kotlinx.coroutines.flow.o(), Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) configFlow.getValue()).i));
        C0866b c0866b4 = new C0866b(configFlow, 20);
        kotlinx.coroutines.flow.o oVar4 = new kotlinx.coroutines.flow.o();
        if (((com.oplus.systemui.plugins.shared.data.model.h) configFlow.getValue()).v && ((com.oplus.systemui.plugins.shared.data.model.h) configFlow.getValue()).r) {
            z = true;
        }
        this.o = kotlinx.coroutines.flow.c.f(c0866b4, coroutineScope, oVar4, Boolean.valueOf(z));
        kotlinx.coroutines.flow.c.f(new C0866b(configFlow, 21), coroutineScope, new kotlinx.coroutines.flow.o(), Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) configFlow.getValue()).n));
        this.p = kotlinx.coroutines.flow.c.f(new C0866b(configFlow, 22), coroutineScope, new kotlinx.coroutines.flow.o(), Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) configFlow.getValue()).G));
        this.q = kotlinx.coroutines.flow.c.f(new C0866b(configFlow, 23), coroutineScope, new kotlinx.coroutines.flow.o(), Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) configFlow.getValue()).I));
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Qa a() {
        return this.l;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm b() {
        return this.p;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final com.oplus.systemui.plugins.shared.template.action.a c() {
        return this.d;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm d() {
        return this.h;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm e() {
        return this.m;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Qa f() {
        return this.j;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm g() {
        return this.n;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final com.oplus.systemui.plugins.shared.template.animator.page.d h() {
        return this.e;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm i() {
        return this.f;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Qa j() {
        return this.i;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm k() {
        return this.o;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm l() {
        return this.q;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm m() {
        return this.g;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final v n(Class clazz, String name) {
        Map mapB;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        com.oplus.systemui.plugins.shared.data.model.f fVar = (com.oplus.systemui.plugins.shared.data.model.f) this.b.getValue();
        v vVar = (fVar == null || (mapB = fVar.b()) == null) ? null : (v) mapB.get(name);
        if (vVar != null) {
            return vVar;
        }
        return null;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm o(Class clazz, String name) {
        Map mapB;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        SectionViewModelImpl$getModuleModelFlow$1 sectionViewModelImpl$getModuleModelFlow$1 = new SectionViewModelImpl$getModuleModelFlow$1(name, null);
        C0294jj c0294jj = this.b;
        kotlinx.coroutines.flow.k kVar = new kotlinx.coroutines.flow.k(c0294jj, this.c, sectionViewModelImpl$getModuleModelFlow$1);
        kotlinx.coroutines.flow.o oVar = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.model.f fVar = (com.oplus.systemui.plugins.shared.data.model.f) c0294jj.getValue();
        v vVar = (fVar == null || (mapB = fVar.b()) == null) ? null : (v) mapB.get(name);
        return kotlinx.coroutines.flow.c.f(kVar, this.a, oVar, vVar != null ? vVar : null);
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Qa p() {
        return this.k;
    }
}
