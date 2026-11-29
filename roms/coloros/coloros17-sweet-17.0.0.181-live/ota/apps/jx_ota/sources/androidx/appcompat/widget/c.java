package androidx.appcompat.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f715b;

    public /* synthetic */ c(Object obj, int i9) {
        this.f714a = i9;
        this.f715b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f714a) {
            case 0:
                ((g.a) this.f715b).a();
                break;
            default:
                ((Toolbar) this.f715b).collapseActionView();
                break;
        }
    }
}
