package com.oplus.systemui.plugins.shared.template.component.view;

import android.os.CountDownTimer;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends CountDownTimer {
    public final /* synthetic */ r a;
    public final /* synthetic */ boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(long j, long j2, r rVar, boolean z) {
        super(j, j2);
        this.a = rVar;
        this.b = z;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        r rVar = this.a;
        rVar.f = 0L;
        rVar.e(0L);
        rVar.getClass();
        rVar.c();
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        r rVar = this.a;
        rVar.e(j);
        rVar.f = j;
        if (!this.b || j >= 3660000) {
            return;
        }
        cancel();
        rVar.j = null;
        long jElapsedRealtime = rVar.g - SystemClock.elapsedRealtime();
        if (jElapsedRealtime > 0) {
            rVar.j = new q(jElapsedRealtime, 1000L, rVar, false).start();
        } else {
            rVar.f = 0L;
            rVar.e(0L);
        }
    }
}
