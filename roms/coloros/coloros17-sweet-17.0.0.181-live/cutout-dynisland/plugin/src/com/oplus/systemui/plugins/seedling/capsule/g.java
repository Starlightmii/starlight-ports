package com.oplus.systemui.plugins.seedling.capsule;

import android.content.Context;
import android.graphics.Rect;
import android.view.AttachedSurfaceControl;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.appcompat.widget.AppCompatTextView;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import com.oplus.systemui.plugins.shared.template.component.media.view.LyricsRecyclerView;
import com.oplus.systemui.plugins.shared.template.section.media.N0;
import com.oplus.systemui.plugins.shared.template.section.media.s1;
import com.oplus.view.ViewRootManager;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class g implements View.OnLayoutChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View v, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = 0;
        Object obj = this.b;
        switch (this.a) {
            case 0:
                v.removeOnLayoutChangeListener(this);
                ((h) obj).C("animator_scene_end_on_layout");
                break;
            case 1:
                v.removeOnLayoutChangeListener(this);
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "InstantContainer", "setTouchableRegion.");
                InstantContainer instantContainer = (InstantContainer) obj;
                AttachedSurfaceControl rootSurfaceControl = instantContainer.getRootSurfaceControl();
                if (rootSurfaceControl != null) {
                    rootSurfaceControl.setTouchableRegion(InstantContainer.d(instantContainer));
                }
                com.oplus.systemui.plugins.seedling.card.ui.model.n nVar = instantContainer.n;
                if (nVar != null && nVar.b && nVar.d != null) {
                    com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "InstantContainer", "setBackground.");
                    if (instantContainer.o) {
                        instantContainer.p = new ViewRootManager(instantContainer.g);
                    }
                    Context context = instantContainer.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    new com.heytap.log.nx.obus.a(context, 3).b(instantContainer.g, instantContainer.p);
                    break;
                }
                break;
            case 2:
                boolean z = true;
                boolean z2 = i8 - i6 > 0 && i7 - i5 > 0;
                if (i2 == i6 && i4 == i8) {
                    z = false;
                }
                com.oplus.systemui.plugins.shared.template.animator.transition.c cVar = (com.oplus.systemui.plugins.shared.template.animator.transition.c) obj;
                if (Intrinsics.areEqual(v, cVar.a) && z && z2) {
                    boolean zIsRunning = cVar.b.isRunning();
                    Rect rect = cVar.e;
                    Rect rect2 = cVar.d;
                    if (zIsRunning) {
                        cVar.b.cancel();
                        float animatedFraction = cVar.b.getAnimatedFraction();
                        rect2.set(i, (int) com.oplus.systemui.plugins.common.util.o.v(rect2.top, rect.top, animatedFraction), i3, (int) com.oplus.systemui.plugins.common.util.o.v(rect2.bottom, rect.bottom, animatedFraction));
                    } else {
                        rect2.set(i, i6, i3, i8);
                    }
                    rect.set(i, i2, i3, i4);
                    ViewTreeObserver viewTreeObserver = cVar.a.getViewTreeObserver();
                    if (viewTreeObserver != null) {
                        viewTreeObserver.addOnPreDrawListener(new com.oplus.systemui.plugins.shared.template.animator.transition.b(i9, cVar));
                    }
                    break;
                }
                break;
            case 3:
                Intrinsics.checkNotNullParameter(v, "v");
                if (v.getWidth() > 0 && v.getHeight() > 0) {
                    LyricsRecyclerView.d(((com.oplus.systemui.plugins.shared.template.component.media.view.m) obj).c, (AppCompatTextView) v);
                    break;
                }
                break;
            case 4:
                v.removeOnLayoutChangeListener(this);
                N0 n0 = (N0) obj;
                com.oplus.systemui.plugins.shared.template.component.light.f fVar = n0.p;
                if (fVar != null) {
                    fVar.c(n0.c);
                }
                com.oplus.systemui.plugins.shared.template.component.light.f fVar2 = n0.p;
                if (fVar2 != null) {
                    fVar2.m(2, Float.valueOf(114.0f), Float.valueOf(2.0f));
                }
                break;
            default:
                v.removeOnLayoutChangeListener(this);
                InterfaceC0206ge interfaceC0206ge = s1.B0;
                ((s1) obj).z("width_fixed");
                break;
        }
    }
}
