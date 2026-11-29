package com.oplus.systemui.plugins.shared.template.component.media.view;

import android.view.View;
import android.view.ViewConfiguration;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class y {
    public final View a;
    public float b;
    public float c;
    public boolean d;
    public final int e;
    public final int f;
    public boolean g;
    public final com.oplus.systemui.plugins.seedling.data.interactor.a h;

    public y(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        this.e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        this.f = ViewConfiguration.getLongPressTimeout();
        this.h = new com.oplus.systemui.plugins.seedling.data.interactor.a(10, this);
    }
}
