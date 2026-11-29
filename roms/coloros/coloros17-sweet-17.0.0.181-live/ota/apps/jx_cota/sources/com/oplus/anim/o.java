package com.oplus.anim;

/* JADX INFO: loaded from: classes.dex */
public final class o implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EffectiveAnimationView f5217a;

    public o(EffectiveAnimationView effectiveAnimationView) {
        this.f5217a = effectiveAnimationView;
    }

    @Override // com.oplus.anim.j
    public final void a(Object obj) {
        Throwable th = (Throwable) obj;
        EffectiveAnimationView effectiveAnimationView = this.f5217a;
        int i7 = effectiveAnimationView.f5116i;
        if (i7 != 0) {
            effectiveAnimationView.setImageResource(i7);
        }
        j jVar = effectiveAnimationView.f5115h;
        if (jVar == null) {
            jVar = effectiveAnimationView.f5112e;
        }
        jVar.a(th);
    }
}
