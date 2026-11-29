package com.oplus.systemui.plugins.seedling.card.ui.view;

import android.os.Bundle;
import com.oplus.systemui.plugins.r8.C0057b4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class g implements com.oplus.systemui.plugins.seedling.state.d {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // com.oplus.systemui.plugins.seedling.state.d
    public final void a(Bundle res) {
        Object obj = this.b;
        int i = this.a;
        Intrinsics.checkNotNullParameter(res, "res");
        switch (i) {
            case 0:
                C0057b4 c0057b4 = CardView.l;
                ((CardView) obj).n();
                break;
            case 1:
                int i2 = InstantContainer.x;
                ((InstantContainer) obj).q();
                break;
            default:
                ((com.oplus.systemui.plugins.seedling.state.g) obj).g();
                break;
        }
    }
}
