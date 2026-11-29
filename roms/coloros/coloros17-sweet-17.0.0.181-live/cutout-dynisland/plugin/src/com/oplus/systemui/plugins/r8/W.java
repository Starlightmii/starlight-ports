package com.oplus.systemui.plugins.r8;

import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: loaded from: classes2.dex */
public final class W implements View.OnClickListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ W(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.b) {
            case 0:
                ((AbstractC0387n0) this.c).a();
                break;
            case 1:
                C0582u0 c0582u0 = (C0582u0) this.c;
                Button button = c0582u0.f;
                c0582u0.v.obtainMessage(1, c0582u0.b).sendToTarget();
                break;
            default:
                Mn mn = ((Toolbar) this.c).L;
                C0180fg c0180fg = mn == null ? null : mn.c;
                if (c0180fg != null) {
                    c0180fg.collapseActionView();
                }
                break;
        }
    }
}
