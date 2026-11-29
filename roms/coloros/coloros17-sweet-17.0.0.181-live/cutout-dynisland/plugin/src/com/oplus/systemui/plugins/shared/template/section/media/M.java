package com.oplus.systemui.plugins.shared.template.section.media;

import android.content.Context;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.C0294jj;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Lm;
import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.r8.Sl;
import com.oplus.systemui.plugins.shared.template.page.viewmodel.C0866b;
import com.oplus.systemui.plugins.shared.template.page.viewmodel.C0873i;
import com.oplus.wrapper.os.UserHandle;
import com.oplus.wrapper.provider.Settings;
import java.util.ArrayList;
import java.util.List;
import java.util.RandomAccess;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class M implements com.oplus.systemui.plugins.shared.template.section.viewmodel.a {
    public final InterfaceC0172f8 a;
    public final Lm b;
    public final com.oplus.systemui.plugins.shared.template.section.viewmodel.a c;
    public final C0294jj d;
    public final C0294jj e;
    public final C0294jj f;
    public final kotlinx.coroutines.flow.p g;
    public final C0294jj h;
    public final C0294jj i;

    public M(Context vmContext, InterfaceC0172f8 coroutineScope, Lm configFlow, com.oplus.systemui.plugins.shared.template.section.viewmodel.a sectionViewModelImpl) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(vmContext, "vmContext");
        Intrinsics.checkNotNullParameter(configFlow, "configFlow");
        Intrinsics.checkNotNullParameter(sectionViewModelImpl, "sectionViewModelImpl");
        this.a = coroutineScope;
        this.b = configFlow;
        this.c = sectionViewModelImpl;
        Lm lmO = o(com.oplus.systemui.plugins.shared.data.media.model.k.class, "mpModule");
        C0866b c0866b = new C0866b(lmO, 15);
        kotlinx.coroutines.flow.o oVar = new kotlinx.coroutines.flow.o();
        ArrayList arrayList = new ArrayList();
        com.oplus.systemui.plugins.shared.data.media.model.k kVar = (com.oplus.systemui.plugins.shared.data.media.model.k) lmO.getValue();
        if (kVar != null) {
            arrayList.add(kVar);
            RandomAccess randomAccess = kVar.d;
            arrayList.addAll(randomAccess == null ? EmptyList.b : randomAccess);
        }
        Unit unit = Unit.a;
        C0294jj c0294jjF = kotlinx.coroutines.flow.c.f(c0866b, coroutineScope, oVar, arrayList);
        this.d = c0294jjF;
        C0294jj c0294jjF2 = kotlinx.coroutines.flow.c.f(new C0873i(c0294jjF, 24), coroutineScope, new kotlinx.coroutines.flow.o(), Integer.valueOf(((List) c0294jjF.getValue()).size()));
        boolean z = false;
        C0294jj c0294jjF3 = kotlinx.coroutines.flow.c.f(new C0866b(configFlow, 16), coroutineScope, new kotlinx.coroutines.flow.o(), Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) configFlow.getValue()).A == 2));
        this.e = kotlinx.coroutines.flow.c.f(new C0866b(configFlow, 17), coroutineScope, new kotlinx.coroutines.flow.o(), Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) configFlow.getValue()).v));
        C0294jj c0294jjF4 = kotlinx.coroutines.flow.c.f(new C0873i(c0294jjF2, 25), coroutineScope, Sl.a, Boolean.valueOf(((Number) c0294jjF2.getValue()).intValue() > 1));
        this.f = c0294jjF4;
        this.g = AbstractC0423o8.a(Boolean.valueOf(Settings.System.getIntForUser(vmContext.getContentResolver(), "la_lyric_mode", 1, UserHandle.USER_CURRENT) == 2));
        kotlinx.coroutines.flow.k kVar2 = new kotlinx.coroutines.flow.k(c0294jjF3, c0294jjF4, new MPMultiCardSectionViewModel$isUserInputEnable$1(3, null));
        kotlinx.coroutines.flow.o oVar2 = new kotlinx.coroutines.flow.o();
        if (!((Boolean) c0294jjF3.getValue()).booleanValue() && ((Boolean) c0294jjF4.getValue()).booleanValue()) {
            z = true;
        }
        this.h = kotlinx.coroutines.flow.c.f(kVar2, coroutineScope, oVar2, Boolean.valueOf(z));
        this.i = kotlinx.coroutines.flow.c.f(new C0866b(configFlow, 18), coroutineScope, new kotlinx.coroutines.flow.o(), Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) configFlow.getValue()).C));
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Qa a() {
        return this.c.a();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm b() {
        return this.c.b();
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
        return this.c.l();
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
}
