package com.oplus.systemui.plugins.shared.template.common;

import android.view.View;
import com.oplus.systemui.plugins.r8.RunnableC0337l6;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
public final class k implements c {
    public final /* synthetic */ Ref.BooleanRef b;
    public final /* synthetic */ View c;
    public final /* synthetic */ com.oplus.systemui.plugins.seedling.data.schedule.c d;
    public final /* synthetic */ RunnableC0337l6 e;
    public final /* synthetic */ Ref.BooleanRef f;
    public final /* synthetic */ Ref.ObjectRef g;
    public final /* synthetic */ Ref.BooleanRef h;

    public k(Ref.BooleanRef booleanRef, View view, com.oplus.systemui.plugins.seedling.data.schedule.c cVar, RunnableC0337l6 runnableC0337l6, Ref.BooleanRef booleanRef2, Ref.ObjectRef objectRef, Ref.BooleanRef booleanRef3) {
        this.b = booleanRef;
        this.c = view;
        this.d = cVar;
        this.e = runnableC0337l6;
        this.f = booleanRef2;
        this.g = objectRef;
        this.h = booleanRef3;
    }

    @Override // com.oplus.systemui.plugins.shared.template.common.c
    public final void c(boolean z) {
        if (this.b.element) {
            this.h.element = z;
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.common.c
    public final boolean d() {
        return this.b.element;
    }

    @Override // com.oplus.systemui.plugins.shared.template.common.c
    public final void dispose() {
        com.oplus.systemui.plugins.seedling.data.schedule.c cVar = this.d;
        View view = this.c;
        view.removeCallbacks(cVar);
        view.removeCallbacks(this.e);
        this.f.element = false;
        this.g.element = null;
    }
}
