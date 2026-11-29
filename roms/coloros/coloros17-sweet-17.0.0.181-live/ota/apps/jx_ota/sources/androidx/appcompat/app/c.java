package androidx.appcompat.app;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes.dex */
public final class c implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f382b;

    public c(e eVar, h hVar) {
        this.f382b = eVar;
        this.f381a = hVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i9, long j2) {
        e eVar = this.f382b;
        DialogInterface.OnClickListener onClickListener = eVar.f415s;
        h hVar = this.f381a;
        onClickListener.onClick(hVar.f452b, i9);
        if (eVar.x) {
            return;
        }
        hVar.f452b.dismiss();
    }
}
