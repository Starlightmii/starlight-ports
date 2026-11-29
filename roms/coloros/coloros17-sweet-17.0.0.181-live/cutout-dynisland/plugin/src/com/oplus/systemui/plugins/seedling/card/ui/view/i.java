package com.oplus.systemui.plugins.seedling.card.ui.view;

import android.view.View;
import com.oplus.systemui.plugins.seedling.card.ui.model.n;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class i implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ n c;

    public /* synthetic */ i(n nVar, int i) {
        this.b = i;
        this.c = nVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View p0) {
        switch (this.b) {
            case 0:
                Intrinsics.checkNotNullParameter(p0, "p0");
                com.heytap.log.collect.auto.d dVar = this.c.f;
                if (dVar != null) {
                    dVar.J(true);
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(p0, "p0");
                com.heytap.log.collect.auto.d dVar2 = this.c.f;
                if (dVar2 != null) {
                    dVar2.J(false);
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View p0) {
        switch (this.b) {
            case 0:
                Intrinsics.checkNotNullParameter(p0, "p0");
                n nVar = this.c;
                com.heytap.log.collect.auto.d dVar = nVar.f;
                if (dVar != null) {
                    dVar.F(true);
                }
                nVar.d.removeOnAttachStateChangeListener(this);
                break;
            default:
                Intrinsics.checkNotNullParameter(p0, "p0");
                n nVar2 = this.c;
                com.heytap.log.collect.auto.d dVar2 = nVar2.f;
                if (dVar2 != null) {
                    dVar2.F(false);
                }
                nVar2.c.removeOnAttachStateChangeListener(this);
                break;
        }
    }
}
