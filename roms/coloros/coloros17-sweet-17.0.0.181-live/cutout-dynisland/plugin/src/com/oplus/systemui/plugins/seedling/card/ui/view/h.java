package com.oplus.systemui.plugins.seedling.card.ui.view;

import android.view.MotionEvent;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Function2 {
    public final /* synthetic */ InstantContainer b;

    public /* synthetic */ h(InstantContainer instantContainer) {
        this.b = instantContainer;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View view;
        k kVar;
        int actionMasked;
        View touchedView = (View) obj;
        MotionEvent ev = (MotionEvent) obj2;
        int i = InstantContainer.x;
        Intrinsics.checkNotNullParameter(touchedView, "touchedView");
        Intrinsics.checkNotNullParameter(ev, "ev");
        InstantContainer instantContainer = this.b;
        if (instantContainer.l() && (view = instantContainer.g) != null && touchedView == view && (kVar = instantContainer.r) != null && ((actionMasked = ev.getActionMasked()) == 1 || actionMasked == 2 || actionMasked == 3)) {
            instantContainer.m(view, ev, kVar);
        }
        return Unit.a;
    }
}
