package androidx.appcompat.app;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes.dex */
public final class f implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f300b;

    public f(h hVar, k kVar) {
        this.f300b = hVar;
        this.f299a = kVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i7, long j) {
        h hVar = this.f300b;
        DialogInterface.OnClickListener onClickListener = hVar.f329w;
        k kVar = this.f299a;
        onClickListener.onClick(kVar.f351b, i7);
        if (hVar.F) {
            return;
        }
        kVar.f351b.dismiss();
    }
}
