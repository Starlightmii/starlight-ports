package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class m1 implements AdapterView.OnItemClickListener {
    public /* synthetic */ q1 a;
    public /* synthetic */ n1 b;

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        n1 n1Var = this.b;
        DialogInterface.OnClickListener onClickListener = n1Var.h;
        s1 s1Var = this.a.b;
        onClickListener.onClick(s1Var, i);
        if (n1Var.i) {
            return;
        }
        s1Var.dismiss();
    }
}
