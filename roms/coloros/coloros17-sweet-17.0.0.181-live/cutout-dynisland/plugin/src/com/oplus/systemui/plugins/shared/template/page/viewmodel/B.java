package com.oplus.systemui.plugins.shared.template.page.viewmodel;

import android.content.Context;
import com.oplus.systemui.plugins.r8.AbstractC0249i1;
import com.oplus.systemui.plugins.r8.C0294jj;
import com.oplus.systemui.plugins.r8.Lm;
import com.oplus.systemui.plugins.r8.P3;
import com.oplus.systemui.plugins.r8.W7;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class B extends AbstractC0249i1 {
    public final Context c;
    public final W7 d;
    public final C0294jj e;
    public final C0294jj f;
    public final kotlinx.coroutines.flow.p g;
    public final com.oplus.systemui.plugins.shared.template.wrapper.impl.l h;
    public final com.oplus.systemui.plugins.shared.template.animator.page.d i;
    public final C0294jj j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(Context context, W7 coroutineScope, C0294jj pageInteractor, C0294jj dataRepoFlow, kotlinx.coroutines.flow.p configFlow, com.oplus.systemui.plugins.shared.template.wrapper.impl.l lVar, com.oplus.systemui.plugins.shared.template.animator.page.d dVar) {
        super(coroutineScope, configFlow);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(pageInteractor, "pageInteractor");
        Intrinsics.checkNotNullParameter(dataRepoFlow, "dataRepoFlow");
        Intrinsics.checkNotNullParameter(configFlow, "configFlow");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(dataRepoFlow, "dataRepoFlow");
        Intrinsics.checkNotNullParameter(configFlow, "configFlow");
        this.c = context;
        this.d = coroutineScope;
        this.e = pageInteractor;
        this.f = dataRepoFlow;
        this.g = configFlow;
        this.h = lVar;
        this.i = dVar;
        this.j = kotlinx.coroutines.flow.c.f(new C0866b(pageInteractor, 3), coroutineScope, new kotlinx.coroutines.flow.o(), Integer.valueOf(((com.oplus.systemui.plugins.shared.data.model.c) pageInteractor.getValue()).a()));
        kotlinx.coroutines.flow.c.f(new C0866b(pageInteractor, 4), coroutineScope, new kotlinx.coroutines.flow.o(), ((com.oplus.systemui.plugins.shared.data.model.c) pageInteractor.getValue()).d());
        kotlinx.coroutines.flow.c.f(new C0866b(pageInteractor, 5), coroutineScope, new kotlinx.coroutines.flow.o(), Integer.valueOf(((com.oplus.systemui.plugins.shared.data.model.b) ((com.oplus.systemui.plugins.shared.data.model.c) pageInteractor.getValue()).b().get(0)).b));
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0249i1
    public final C0294jj g() {
        return kotlinx.coroutines.flow.c.f(P3.i, this.d, new kotlinx.coroutines.flow.o(), kotlin.collections.a.E());
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0249i1
    public final com.oplus.systemui.plugins.shared.template.section.viewmodel.p h(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        P3 p3 = P3.i;
        kotlinx.coroutines.flow.o oVar = new kotlinx.coroutines.flow.o();
        W7 w7 = this.d;
        return new com.oplus.systemui.plugins.shared.template.section.viewmodel.p(w7, kotlinx.coroutines.flow.c.f(p3, w7, oVar, null), this.f, this.g, this.h, this.i);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0249i1
    public final Lm i() {
        return this.j;
    }

    public final C0294jj q() {
        C0294jj c0294jj = this.e;
        return kotlinx.coroutines.flow.c.f(new C0873i(c0294jj, 7), this.d, new kotlinx.coroutines.flow.o(), Integer.valueOf(((com.oplus.systemui.plugins.shared.data.model.c) c0294jj.getValue()).b().size()));
    }
}
