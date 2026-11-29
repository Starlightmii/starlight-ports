package androidx.appcompat.app;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes.dex */
public final class d implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AlertController$RecycleListView f383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f384b;
    public final /* synthetic */ e c;

    public d(e eVar, AlertController$RecycleListView alertController$RecycleListView, h hVar) {
        this.c = eVar;
        this.f383a = alertController$RecycleListView;
        this.f384b = hVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i9, long j2) {
        e eVar = this.c;
        boolean[] zArr = eVar.f418v;
        AlertController$RecycleListView alertController$RecycleListView = this.f383a;
        if (zArr != null) {
            zArr[i9] = alertController$RecycleListView.isItemChecked(i9);
        }
        eVar.f421z.onClick(this.f384b.f452b, i9, alertController$RecycleListView.isItemChecked(i9));
    }
}
