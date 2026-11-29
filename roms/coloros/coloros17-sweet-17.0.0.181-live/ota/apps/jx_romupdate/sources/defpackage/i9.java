package defpackage;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.ListPopupWindow;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class i9 implements AdapterView.OnItemSelectedListener {
    public final /* synthetic */ int a;
    public /* synthetic */ Object b;

    private final void a(AdapterView adapterView) {
    }

    private final void b(AdapterView adapterView) {
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        j6 j6Var;
        switch (this.a) {
            case 0:
                if (i == -1 || (j6Var = ((ListPopupWindow) this.b).c) == null) {
                    return;
                }
                j6Var.i = false;
                return;
            default:
                ((SearchView) this.b).p.getText();
                throw null;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
        int i = this.a;
    }
}
