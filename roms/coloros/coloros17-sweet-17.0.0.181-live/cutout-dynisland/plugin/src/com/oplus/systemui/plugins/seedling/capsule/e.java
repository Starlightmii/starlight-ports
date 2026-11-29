package com.oplus.systemui.plugins.seedling.capsule;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class e implements View.OnLayoutChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ com.oplus.systemui.plugins.seedling.engine.utils.a b;

    public /* synthetic */ e(com.oplus.systemui.plugins.seedling.engine.utils.a aVar, int i) {
        this.a = i;
        this.b = aVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        switch (this.a) {
            case 0:
                view.removeOnLayoutChangeListener(this);
                this.b.a();
                break;
            case 1:
                view.removeOnLayoutChangeListener(this);
                this.b.a();
                break;
            default:
                view.removeOnLayoutChangeListener(this);
                this.b.a();
                break;
        }
    }
}
