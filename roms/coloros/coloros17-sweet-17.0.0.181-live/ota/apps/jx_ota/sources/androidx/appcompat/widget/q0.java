package androidx.appcompat.widget;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes.dex */
public final class q0 implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f848b;

    public /* synthetic */ q0(Object obj, int i9) {
        this.f847a = i9;
        this.f848b = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i9, long j2) {
        switch (this.f847a) {
            case 0:
                s0 s0Var = (s0) this.f848b;
                s0Var.J.setSelection(i9);
                AppCompatSpinner appCompatSpinner = s0Var.J;
                if (appCompatSpinner.getOnItemClickListener() != null) {
                    appCompatSpinner.performItemClick(view, i9, s0Var.G.getItemId(i9));
                }
                s0Var.dismiss();
                break;
            default:
                ((SearchView) this.f848b).d(i9);
                break;
        }
    }
}
