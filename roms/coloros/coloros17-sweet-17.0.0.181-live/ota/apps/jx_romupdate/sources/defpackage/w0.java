package defpackage;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.b;
import com.oplus.romupdate.R;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class w0 extends ka {
    public final /* synthetic */ int l = 1;
    public final /* synthetic */ b m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(b bVar, Context context, ie ieVar, View view) {
        super(context, ieVar, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = bVar;
        if ((ieVar.A.x & 32) != 32) {
            View view2 = bVar.i;
            this.e = view2 == null ? (View) bVar.h : view2;
        }
        x0 x0Var = bVar.u;
        this.h = x0Var;
        ia iaVar = this.i;
        if (iaVar != null) {
            iaVar.e(x0Var);
        }
    }

    @Override // defpackage.ka
    public final void c() {
        int i = this.l;
        b bVar = this.m;
        switch (i) {
            case 0:
                bVar.r = null;
                super.c();
                break;
            default:
                ba baVar = bVar.c;
                if (baVar != null) {
                    baVar.c(true);
                }
                bVar.q = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(b bVar, Context context, ba baVar, View view) {
        super(context, baVar, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = bVar;
        this.f = 8388613;
        x0 x0Var = bVar.u;
        this.h = x0Var;
        ia iaVar = this.i;
        if (iaVar != null) {
            iaVar.e(x0Var);
        }
    }
}
