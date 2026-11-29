package com.oplus.systemui.plugins.shared.template.common;

import android.view.View;
import com.oplus.systemui.plugins.r8.RunnableC0337l6;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
public final class i implements c {
    public final /* synthetic */ Ref.BooleanRef b;
    public final /* synthetic */ View c;
    public final /* synthetic */ j d;
    public final /* synthetic */ RunnableC0337l6 e;
    public final /* synthetic */ Ref.BooleanRef f;

    public i(Ref.BooleanRef booleanRef, View view, j jVar, RunnableC0337l6 runnableC0337l6, Ref.BooleanRef booleanRef2) {
        this.b = booleanRef;
        this.c = view;
        this.d = jVar;
        this.e = runnableC0337l6;
        this.f = booleanRef2;
    }

    @Override // com.oplus.systemui.plugins.shared.template.common.c
    public final void c(boolean z) {
        this.f.element = z;
    }

    @Override // com.oplus.systemui.plugins.shared.template.common.c
    public final boolean d() {
        return this.b.element;
    }

    @Override // com.oplus.systemui.plugins.shared.template.common.c
    public final void dispose() {
        j jVar = this.d;
        View view = this.c;
        view.removeCallbacks(jVar);
        view.removeCallbacks(this.e);
    }
}
