package com.oplus.systemui.plugins.seedling.card.animation;

import android.animation.Animator;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.card.animation.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0815e extends com.oplus.systemui.plugins.seedling.engine.animatorengine.a {
    public final /* synthetic */ int d;
    public final /* synthetic */ Animator e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0815e(Animator animator, int i) {
        super("BlankShapeAppearAnimatorScene");
        this.d = i;
        switch (i) {
            case 1:
                this.e = animator;
                super("BlankShapeDisappearAnimatorScene");
                EmptySet emptySet = EmptySet.b;
                break;
            default:
                this.e = animator;
                EmptySet emptySet2 = EmptySet.b;
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.animatorengine.k
    public final Animator g(com.oplus.systemui.plugins.seedling.engine.animatorengine.o context) {
        switch (this.d) {
            case 0:
                Intrinsics.checkNotNullParameter(context, "context");
                break;
            default:
                Intrinsics.checkNotNullParameter(context, "context");
                break;
        }
        return this.e;
    }
}
