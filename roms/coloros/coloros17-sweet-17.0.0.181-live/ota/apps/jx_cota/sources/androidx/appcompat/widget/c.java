package androidx.appcompat.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f663b;

    public /* synthetic */ c(int i7, Object obj) {
        this.f662a = i7;
        this.f663b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f662a) {
            case 0:
                ((g.b) this.f663b).a();
                break;
            default:
                ((Toolbar) this.f663b).collapseActionView();
                break;
        }
    }
}
