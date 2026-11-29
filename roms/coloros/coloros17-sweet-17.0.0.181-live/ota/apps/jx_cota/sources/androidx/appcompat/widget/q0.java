package androidx.appcompat.widget;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes.dex */
public final class q0 implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f837b;

    public /* synthetic */ q0(int i7, Object obj) {
        this.f836a = i7;
        this.f837b = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i7, long j) {
        switch (this.f836a) {
            case 0:
                s0 s0Var = (s0) this.f837b;
                s0Var.D.setSelection(i7);
                AppCompatSpinner appCompatSpinner = s0Var.D;
                if (appCompatSpinner.getOnItemClickListener() != null) {
                    appCompatSpinner.performItemClick(view, i7, s0Var.A.getItemId(i7));
                }
                s0Var.dismiss();
                break;
            default:
                ((SearchView) this.f837b).d(i7);
                break;
        }
    }
}
