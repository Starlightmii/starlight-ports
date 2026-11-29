package com.oplus.systemui.plugins.shared.template.common;

import android.view.View;
import com.oplus.systemui.plugins.r8.RunnableC0337l6;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Runnable {
    public Function0 b;
    public final /* synthetic */ View c;
    public final /* synthetic */ RunnableC0337l6 d;

    public j(Ref.BooleanRef booleanRef, com.oplus.systemui.plugins.shared.template.component.module.d dVar, com.oplus.systemui.plugins.shared.template.component.module.d dVar2, View view, RunnableC0337l6 runnableC0337l6) {
        this.c = view;
        this.d = runnableC0337l6;
        this.b = booleanRef.element ? dVar : dVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.invoke();
        this.c.postDelayed(this.d, 500L);
    }
}
