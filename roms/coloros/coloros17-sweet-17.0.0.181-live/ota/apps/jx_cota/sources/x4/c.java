package x4;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f10480b;

    public /* synthetic */ c(j jVar, int i7) {
        this.f10479a = i7;
        this.f10480b = jVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i7, long j) {
        switch (this.f10479a) {
            case 0:
                j.a(this.f10480b, adapterView, view, i7, j);
                break;
            default:
                j.b(this.f10480b, adapterView, view, i7, j);
                break;
        }
    }
}
