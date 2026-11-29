package com.oplus.systemui.plugins.shared.template.section.media;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.oplus.systemui.plugins.r8.L6;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g1 implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ s1 c;

    public /* synthetic */ g1(s1 s1Var, int i) {
        this.b = i;
        this.c = s1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list;
        int i;
        com.oplus.systemui.plugins.shared.data.media.model.r rVar;
        s1 s1Var = this.c;
        switch (this.b) {
            case 0:
                int progress = s1Var.G.getProgress();
                long jV = s1Var.v(progress);
                K0 k0 = s1Var.k;
                if (jV != s1Var.v(((Number) ((kotlinx.coroutines.flow.p) k0.r.b).getValue()).intValue())) {
                    s1Var.H = SystemClock.elapsedRealtime();
                    com.oplus.systemui.plugins.shared.data.media.model.o oVar = (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) k0.B.b).getValue();
                    if (oVar != null) {
                        long jV2 = s1Var.v(progress);
                        Bundle bundle = new Bundle();
                        bundle.putLong("option_data", jV2);
                        bundle.putString("option_action", oVar.a);
                        Unit unit = Unit.a;
                        s1Var.E(oVar, bundle);
                    }
                }
                s1Var.I = false;
                break;
            case 1:
                int width = s1Var.S.getWidth();
                int width2 = s1Var.x.getWidth();
                FrameLayout frameLayout = s1Var.T;
                int width3 = frameLayout.getWidth();
                int width4 = s1Var.y.getWidth();
                if (width <= 0 || width2 <= 0 || width3 <= 0 || width4 <= 0) {
                    com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerSection", "updatePlayPauseContainerMargin: view width is 0, skip", null, 8);
                    break;
                } else {
                    int i2 = width2 + width3 + width4;
                    int i3 = s1Var.V;
                    int iMin = Math.min((((width + i3) + i3) - i2) / 4, s1Var.U) - i3;
                    ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                    RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
                    if (layoutParams2 != null) {
                        if (layoutParams2.getMarginStart() != iMin || layoutParams2.getMarginEnd() != iMin) {
                            layoutParams2.setMarginStart(iMin);
                            layoutParams2.setMarginEnd(iMin);
                            frameLayout.setLayoutParams(layoutParams2);
                        }
                        break;
                    }
                }
                break;
            default:
                if (s1Var.d0) {
                    K0 k1 = s1Var.k;
                    if (Intrinsics.areEqual(((kotlinx.coroutines.flow.p) k1.w.b).getValue(), Boolean.TRUE) && (list = (List) ((kotlinx.coroutines.flow.p) k1.o.b).getValue()) != null && !list.isEmpty() && (i = s1Var.g0) != -1 && (rVar = (com.oplus.systemui.plugins.shared.data.media.model.r) L6.d0(list, i)) != null) {
                        s1Var.A.c(rVar.b, false);
                    }
                }
                break;
        }
    }
}
