package com.coui.appcompat.anim.ability;

import android.graphics.PointF;
import android.view.View;
import com.coui.appcompat.poplist.RoundFrameLayout;
import com.oplus.animation.OplusAsyncAnimatorUtils;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f3206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f3207b;
    public final /* synthetic */ p c;

    public /* synthetic */ h(boolean z10, boolean z11, p pVar) {
        this.f3206a = z10;
        this.f3207b = z11;
        this.c = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10 = this.f3206a;
        boolean z11 = this.f3207b;
        p pVar = this.c;
        if (z10) {
            return;
        }
        if (z11) {
            pVar.f3223h.f3197a = 0.0f;
            pVar.f3224i.f3184a = 0.0f;
            pVar.f3225j.f3241a = 0.0f;
            p.a(pVar, 0.0f);
            pVar.e(null, 0.0f);
            pVar.b(null, 0.0f);
            return;
        }
        RoundFrameLayout roundFrameLayout = pVar.c;
        if (roundFrameLayout != null && roundFrameLayout.isAttachedToWindow()) {
            float f3 = pVar.f3223h.f3197a;
            f1.a aVar = pVar.f3226k;
            if (aVar != null) {
                PointF pointF = pVar.f3221f;
                v6.a.U(f3, aVar, pointF);
                f fVar = pVar.f3219b;
                float f10 = pointF.x;
                float f11 = pointF.y;
                fVar.c = f10;
                fVar.d = f11;
            }
            pVar.d(pVar.f3223h.f3197a);
            s4.a.T(roundFrameLayout, pVar.f3225j.f3241a, pVar.f3225j.f3241a, true);
            View viewJ = pVar.j();
            if (viewJ == null || !viewJ.isAttachedToWindow()) {
                return;
            }
            float f12 = pVar.f3224i.f3184a;
            if (!s4.a.W(viewJ, true)) {
                viewJ.setAlpha(f12);
            } else {
                OplusAsyncAnimatorUtils.setAlpha(viewJ, f12);
                s4.a.I(viewJ);
            }
        }
    }
}
