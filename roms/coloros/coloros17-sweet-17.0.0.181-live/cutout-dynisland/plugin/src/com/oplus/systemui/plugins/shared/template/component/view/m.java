package com.oplus.systemui.plugins.shared.template.component.view;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m implements Function0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ ProgressBarSubView c;

    public /* synthetic */ m(ProgressBarSubView progressBarSubView, int i) {
        this.b = i;
        this.c = progressBarSubView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ProgressBarSubView progressBarSubView = this.c;
        switch (this.b) {
            case 0:
                Function0 function0 = progressBarSubView.B;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            default:
                int i = ProgressBarSubView.Q;
                progressBarSubView.invalidate();
                break;
        }
        return Unit.a;
    }
}
