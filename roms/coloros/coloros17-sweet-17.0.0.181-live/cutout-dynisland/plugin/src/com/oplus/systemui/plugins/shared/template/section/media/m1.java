package com.oplus.systemui.plugins.shared.template.section.media;

import android.os.Handler;
import com.oplus.systemui.plugins.r8.U4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class m1 implements com.oplus.systemui.plugins.shared.template.component.media.view.w, U4 {
    public final /* synthetic */ s1 a;

    public /* synthetic */ m1(s1 s1Var) {
        this.a = s1Var;
    }

    public void a(com.coui.appcompat.seekbar.core.b seekBar, int i) {
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        s1 s1Var = this.a;
        if (s1Var.I) {
            s1Var.P(s1Var.D, Long.valueOf(s1Var.v(i)));
        }
    }

    public void b(com.coui.appcompat.seekbar.core.b seekBar) {
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        int progress = seekBar.getProgress();
        s1 s1Var = this.a;
        K0 k0 = s1Var.k;
        com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerSection", "onStopTrackingTouch seekbar.progress=" + progress + " vm.progress=" + ((kotlinx.coroutines.flow.p) k0.r.b).getValue() + " duration=" + ((kotlinx.coroutines.flow.p) k0.s.b).getValue(), null, 8);
        Handler handler = s1Var.e0;
        g1 g1Var = s1Var.A0;
        handler.removeCallbacks(g1Var);
        g1Var.run();
    }
}
