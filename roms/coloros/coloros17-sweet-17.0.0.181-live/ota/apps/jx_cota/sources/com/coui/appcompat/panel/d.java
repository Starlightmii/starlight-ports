package com.coui.appcompat.panel;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUIPanelPressHelper f3396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f3397c;

    public /* synthetic */ d(COUIPanelPressHelper cOUIPanelPressHelper, View view, int i7) {
        this.f3395a = i7;
        this.f3396b = cOUIPanelPressHelper;
        this.f3397c = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f3395a) {
            case 0:
                this.f3396b.lambda$startAnim$0(this.f3397c, valueAnimator);
                break;
            default:
                this.f3396b.lambda$endAnim$1(this.f3397c, valueAnimator);
                break;
        }
    }
}
