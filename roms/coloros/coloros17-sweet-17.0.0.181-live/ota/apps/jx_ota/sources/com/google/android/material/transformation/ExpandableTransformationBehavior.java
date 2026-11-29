package com.google.android.material.transformation;

import a2.y;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class ExpandableTransformationBehavior extends ExpandableBehavior {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AnimatorSet f5919b;

    public ExpandableTransformationBehavior() {
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior
    public void a(View view, View view2, boolean z10, boolean z11) {
        AnimatorSet animatorSet = this.f5919b;
        boolean z12 = animatorSet != null;
        if (z12) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSetB = b(view, view2, z10, z12);
        this.f5919b = animatorSetB;
        animatorSetB.addListener(new y(this, 8));
        this.f5919b.start();
        if (z11) {
            return;
        }
        this.f5919b.end();
    }

    public abstract AnimatorSet b(View view, View view2, boolean z10, boolean z11);

    public ExpandableTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
