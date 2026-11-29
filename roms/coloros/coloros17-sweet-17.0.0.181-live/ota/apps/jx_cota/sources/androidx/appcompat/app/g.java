package androidx.appcompat.app;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes.dex */
public final class g implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AlertController$RecycleListView f303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f305c;

    public g(h hVar, AlertController$RecycleListView alertController$RecycleListView, k kVar) {
        this.f305c = hVar;
        this.f303a = alertController$RecycleListView;
        this.f304b = kVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i7, long j) {
        h hVar = this.f305c;
        hVar.getClass();
        hVar.H.onClick(this.f304b.f351b, i7, this.f303a.isItemChecked(i7));
    }
}
