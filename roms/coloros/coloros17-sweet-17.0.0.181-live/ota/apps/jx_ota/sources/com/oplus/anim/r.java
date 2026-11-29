package com.oplus.anim;

/* JADX INFO: loaded from: classes.dex */
public final class r implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EffectiveAnimationView f7356a;

    public r(EffectiveAnimationView effectiveAnimationView) {
        this.f7356a = effectiveAnimationView;
    }

    @Override // com.oplus.anim.j
    public final void onResult(Object obj) {
        Throwable th = (Throwable) obj;
        EffectiveAnimationView effectiveAnimationView = this.f7356a;
        int i9 = effectiveAnimationView.f7220i;
        if (i9 != 0) {
            effectiveAnimationView.setImageResource(i9);
        }
        j jVar = effectiveAnimationView.f7219h;
        if (jVar == null) {
            jVar = effectiveAnimationView.f7216e;
        }
        jVar.onResult(th);
    }
}
