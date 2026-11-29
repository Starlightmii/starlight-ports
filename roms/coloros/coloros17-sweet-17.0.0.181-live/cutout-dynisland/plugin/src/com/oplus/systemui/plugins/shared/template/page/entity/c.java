package com.oplus.systemui.plugins.shared.template.page.entity;

import android.animation.LayoutTransition;
import android.os.Bundle;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.C0057b4;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.shared.data.media.model.w;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements g {
    public static final C0057b4 f = new C0057b4(2);
    public com.oplus.systemui.plugins.shared.template.common.a a;
    public final LayoutTransition b;
    public final InterfaceC0206ge c;
    public com.oplus.systemui.plugins.shared.template.animator.page.d d;
    public final kotlinx.coroutines.flow.p e;

    public c() {
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(200L);
        C0057b4 c0057b4 = f;
        layoutTransition.setInterpolator(2, c0057b4);
        layoutTransition.setInterpolator(3, c0057b4);
        layoutTransition.setInterpolator(4, c0057b4);
        layoutTransition.setInterpolator(0, c0057b4);
        layoutTransition.setInterpolator(1, c0057b4);
        this.b = layoutTransition;
        this.c = kotlin.a.b(new w(10, this));
        this.e = AbstractC0423o8.a(Boolean.FALSE);
        layoutTransition.setAnimateParentHierarchy(false);
        layoutTransition.enableTransitionType(4);
        layoutTransition.addTransitionListener(new a(0, this));
    }

    public final void h(Bundle bundle, String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        com.oplus.systemui.plugins.shared.template.animator.page.d dVar = this.d;
        if (dVar != null) {
            dVar.onStatusChanged(event, bundle);
        }
    }

    public boolean i() {
        return false;
    }

    public final void j(com.oplus.systemui.plugins.shared.template.animator.page.d statusListener) {
        Intrinsics.checkNotNullParameter(statusListener, "statusListener");
        this.d = statusListener;
        Bundle bundle = new Bundle();
        bundle.putInt("color", ((Number) c().i().getValue()).intValue());
        Unit unit = Unit.a;
        statusListener.onStatusChanged("StrokeColorChange", bundle);
    }
}
