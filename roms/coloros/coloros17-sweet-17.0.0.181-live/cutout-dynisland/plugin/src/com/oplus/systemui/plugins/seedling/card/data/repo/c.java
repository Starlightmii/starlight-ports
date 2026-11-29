package com.oplus.systemui.plugins.seedling.card.data.repo;

import android.app.PendingIntent;
import android.os.Bundle;
import android.view.View;
import com.oplus.systemui.plugins.livealert.lib.i;
import com.oplus.systemui.plugins.livealert.lib.m;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.C;
import com.oplus.systemui.plugins.seedling.data.interactor.n;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c implements i {
    public final /* synthetic */ int b;
    public final /* synthetic */ e c;
    public final /* synthetic */ com.oplus.systemui.plugins.seedling.card.data.model.b d;
    public final /* synthetic */ n e;

    public /* synthetic */ c(e eVar, com.oplus.systemui.plugins.seedling.card.data.model.b bVar, n nVar, int i) {
        this.b = i;
        this.c = eVar;
        this.d = bVar;
        this.e = nVar;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.i
    public final boolean f(m model, View view, List intentList, boolean z, PendingIntent pendingIntent, Bundle bundle) {
        switch (this.b) {
            case 0:
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(intentList, "intentList");
                C.H.x(this.c.a);
                boolean zL = C.L(model.q());
                return this.d.c(model.getKey(), view, intentList, zL, this.e.O(), pendingIntent, bundle);
            default:
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(intentList, "intentList");
                C.H.x(this.c.a);
                boolean zL2 = C.L(model.q());
                return this.d.b(model.getKey(), view, intentList, zL2, this.e.O(), pendingIntent, bundle);
        }
    }
}
