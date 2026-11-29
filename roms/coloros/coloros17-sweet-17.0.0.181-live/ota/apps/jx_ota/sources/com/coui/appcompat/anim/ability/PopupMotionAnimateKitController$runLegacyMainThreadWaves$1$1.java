package com.coui.appcompat.anim.ability;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
final /* synthetic */ class PopupMotionAnimateKitController$runLegacyMainThreadWaves$1$1 extends FunctionReferenceImpl implements sf.b {
    public PopupMotionAnimateKitController$runLegacyMainThreadWaves$1$1(Object obj) {
        super(1, obj, o.class, "onWaveEnd", "onWaveEnd(Z)V", 0);
    }

    @Override // sf.b
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Boolean) obj).booleanValue());
        return kotlin.n.f10928a;
    }

    public final void invoke(boolean z10) {
        ((o) this.receiver).a(z10);
    }
}
