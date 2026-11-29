package defpackage;

import android.graphics.Typeface;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class x2 extends uc {
    public /* synthetic */ int a;
    public /* synthetic */ int b;
    public /* synthetic */ WeakReference c;
    public /* synthetic */ y2 d;

    @Override // defpackage.uc
    public final void c(Typeface typeface) {
        int i = this.a;
        if (i != -1) {
            typeface = Typeface.create(typeface, i, (this.b & 2) != 0);
        }
        y2 y2Var = this.d;
        WeakReference weakReference = this.c;
        if (y2Var.l) {
            y2Var.k = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                textView.setTypeface(typeface, y2Var.i);
            }
        }
    }
}
