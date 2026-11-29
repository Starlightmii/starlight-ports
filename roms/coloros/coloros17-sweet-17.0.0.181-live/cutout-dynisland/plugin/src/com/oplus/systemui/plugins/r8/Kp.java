package com.oplus.systemui.plugins.r8;

import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.os.LinearmotorVibrator;
import com.oplus.systemui.plugins.shared.template.component.media.view.LyricsRecyclerView;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Kp implements Runnable {
    public final /* synthetic */ int b = 1;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ Kp(int i, LyricsRecyclerView lyricsRecyclerView, List list, int i2) {
        this.c = i;
        this.e = lyricsRecyclerView;
        this.f = list;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        List list;
        switch (this.b) {
            case 0:
                Lp this$0 = (Lp) this.e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                LinearmotorVibrator linearMotorVibrator = (LinearmotorVibrator) this.f;
                Intrinsics.checkNotNullParameter(linearMotorVibrator, "$linearMotorVibrator");
                if (this$0.i) {
                    VibrateUtils.setLinearMotorVibratorStrength(linearMotorVibrator, VibrateUtils.TYPE_STEPABLE_REGULATE, this.c, this.d, 200, VibrateUtils.STRENGTH_MAX_STEP);
                }
                break;
            default:
                LyricsRecyclerView lyricsRecyclerView = (LyricsRecyclerView) this.e;
                int i2 = lyricsRecyclerView.v;
                int i3 = this.c;
                if (i3 == i2) {
                    com.oplus.systemui.plugins.shared.template.section.model.media.h hVar = lyricsRecyclerView.x;
                    if (hVar != null) {
                        lyricsRecyclerView.x = null;
                    } else {
                        hVar = null;
                    }
                    if (hVar != null) {
                        list = hVar.a;
                        if (list == null) {
                            list = EmptyList.b;
                        }
                        i = hVar.b;
                    } else {
                        List list2 = (List) this.f;
                        i = this.d;
                        list = list2;
                    }
                    if (!list.isEmpty()) {
                        lyricsRecyclerView.m(new com.oplus.systemui.plugins.shared.template.component.media.view.f(lyricsRecyclerView, list, i, new com.oplus.systemui.plugins.shared.template.component.media.view.e(lyricsRecyclerView, i3, 0)));
                    } else {
                        lyricsRecyclerView.m(new com.oplus.systemui.plugins.shared.template.component.media.view.f(lyricsRecyclerView, EmptyList.b, -1, (Function0) null));
                        lyricsRecyclerView.j(i3);
                    }
                    break;
                }
                break;
        }
    }

    public /* synthetic */ Kp(Lp lp, LinearmotorVibrator linearmotorVibrator, int i, int i2) {
        this.e = lp;
        this.f = linearmotorVibrator;
        this.c = i;
        this.d = i2;
    }
}
