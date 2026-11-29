package com.oplus.systemui.plugins.shared.template.page.viewmodel;

import android.content.Context;
import com.oplus.systemui.plugins.r8.AbstractC0249i1;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.C0294jj;
import com.oplus.systemui.plugins.r8.Lm;
import com.oplus.systemui.plugins.r8.W7;
import com.oplus.systemui.plugins.shared.data.model.LACapsuleSectionStyle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class v extends AbstractC0249i1 {
    public final Context c;
    public final W7 d;
    public final C0294jj e;
    public final C0294jj f;
    public final kotlinx.coroutines.flow.p g;
    public final com.oplus.systemui.plugins.baseservice.common.d h;
    public final com.heytap.log.collect.auto.d i;
    public final kotlinx.coroutines.flow.p j;
    public final C0294jj k;
    public final C0294jj l;
    public final C0294jj m;
    public final C0294jj n;
    public final C0294jj o;
    public final C0294jj p;
    public final C0294jj q;
    public final C0294jj r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Context context, W7 coroutineScope, C0294jj pageInteractor, C0294jj dataRepoFlow, kotlinx.coroutines.flow.p configFlow, com.oplus.systemui.plugins.baseservice.common.d dVar, com.heytap.log.collect.auto.d dVar2) {
        super(coroutineScope, configFlow);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(pageInteractor, "pageInteractor");
        Intrinsics.checkNotNullParameter(dataRepoFlow, "dataRepoFlow");
        Intrinsics.checkNotNullParameter(configFlow, "configFlow");
        this.c = context;
        this.d = coroutineScope;
        this.e = pageInteractor;
        this.f = dataRepoFlow;
        this.g = configFlow;
        this.h = dVar;
        this.i = dVar2;
        kotlinx.coroutines.flow.p pVarA = AbstractC0423o8.a(Boolean.FALSE);
        this.j = pVarA;
        C0294jj c0294jjF = kotlinx.coroutines.flow.c.f(new u(new kotlinx.coroutines.flow.k(pVarA, pageInteractor, new CapsulePageViewModel$blockPageInteractor$1(3, null)), 0), coroutineScope, new kotlinx.coroutines.flow.o(), pageInteractor.getValue());
        this.k = c0294jjF;
        C0873i c0873i = new C0873i(c0294jjF, 1);
        kotlinx.coroutines.flow.o oVar = new kotlinx.coroutines.flow.o();
        Map map = ((com.oplus.systemui.plugins.shared.data.model.b) pageInteractor.getValue()).f;
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.a.H(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object objA = ((com.oplus.systemui.plugins.shared.data.model.f) entry.getValue()).a();
            LACapsuleSectionStyle lACapsuleSectionStyle = objA instanceof LACapsuleSectionStyle ? (LACapsuleSectionStyle) objA : null;
            if (lACapsuleSectionStyle == null) {
                lACapsuleSectionStyle = LACapsuleSectionStyle.b;
            }
            linkedHashMap.put(key, lACapsuleSectionStyle);
        }
        this.l = kotlinx.coroutines.flow.c.f(c0873i, coroutineScope, oVar, linkedHashMap);
        C0294jj c0294jj = this.e;
        this.m = kotlinx.coroutines.flow.c.f(new C0873i(c0294jj, 2), this.d, new kotlinx.coroutines.flow.o(), Integer.valueOf(((com.oplus.systemui.plugins.shared.data.model.b) c0294jj.getValue()).c));
        C0294jj c0294jj2 = this.e;
        this.n = kotlinx.coroutines.flow.c.f(new C0873i(c0294jj2, 3), this.d, new kotlinx.coroutines.flow.o(), ((com.oplus.systemui.plugins.shared.data.model.b) c0294jj2.getValue()).a);
        C0294jj c0294jj3 = this.e;
        this.o = kotlinx.coroutines.flow.c.f(new C0873i(c0294jj3, 4), this.d, new kotlinx.coroutines.flow.o(), ((com.oplus.systemui.plugins.shared.data.model.b) c0294jj3.getValue()).d);
        C0294jj c0294jj4 = this.e;
        this.p = kotlinx.coroutines.flow.c.f(new C0873i(c0294jj4, 5), this.d, new kotlinx.coroutines.flow.o(), ((com.oplus.systemui.plugins.shared.data.model.b) c0294jj4.getValue()).e);
        kotlinx.coroutines.flow.p pVar = this.g;
        this.q = kotlinx.coroutines.flow.c.f(new C0879o(pVar, this, 0), this.d, new kotlinx.coroutines.flow.o(), Integer.valueOf(com.oplus.systemui.plugins.common.util.o.f(this.c, ((com.oplus.systemui.plugins.shared.data.model.h) pVar.getValue()).e + 8.0f)));
        kotlinx.coroutines.flow.p pVar2 = this.g;
        C0879o c0879o = new C0879o(pVar2, this, 1);
        W7 w7 = this.d;
        kotlinx.coroutines.flow.o oVar2 = new kotlinx.coroutines.flow.o();
        int i = ((com.oplus.systemui.plugins.shared.data.model.h) pVar2.getValue()).l;
        int iR = com.heytap.log.core.bean.b.r(this.c);
        this.r = kotlinx.coroutines.flow.c.f(c0879o, w7, oVar2, Integer.valueOf(i > iR ? iR : i));
        C0294jj c0294jj5 = this.e;
        kotlinx.coroutines.flow.c.f(new C0873i(c0294jj5, 6), this.d, new kotlinx.coroutines.flow.o(), Integer.valueOf(((com.oplus.systemui.plugins.shared.data.model.b) c0294jj5.getValue()).b));
        kotlinx.coroutines.flow.p pVar3 = this.g;
        kotlinx.coroutines.flow.c.f(new s(pVar3, 0), this.d, new kotlinx.coroutines.flow.o(), Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) pVar3.getValue()).f));
        C0294jj c0294jj6 = this.e;
        kotlinx.coroutines.flow.c.f(new C0873i(c0294jj6, 0), this.d, new kotlinx.coroutines.flow.o(), ((com.oplus.systemui.plugins.shared.data.model.b) c0294jj6.getValue()).i);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0249i1
    public final C0294jj g() {
        return this.l;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0249i1
    public final com.oplus.systemui.plugins.shared.template.section.viewmodel.p h(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        C0870f c0870f = new C0870f(this.k, name, 0);
        kotlinx.coroutines.flow.o oVar = new kotlinx.coroutines.flow.o();
        Object obj = ((com.oplus.systemui.plugins.shared.data.model.b) this.e.getValue()).f.get(name);
        W7 w7 = this.d;
        return new com.oplus.systemui.plugins.shared.template.section.viewmodel.p(w7, kotlinx.coroutines.flow.c.f(c0870f, w7, oVar, obj), this.f, this.g, this.h, this.i);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0249i1
    public final Lm i() {
        return this.m;
    }
}
