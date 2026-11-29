package androidx.appcompat.widget;

import android.database.DataSetObserver;

/* JADX INFO: loaded from: classes.dex */
public final class a2 extends DataSetObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f656b;

    public /* synthetic */ a2(int i7, Object obj) {
        this.f655a = i7;
        this.f656b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        switch (this.f655a) {
            case 0:
                d2 d2Var = (d2) this.f656b;
                if (d2Var.f706y.isShowing()) {
                    d2Var.show();
                }
                break;
            default:
                e3 e3Var = (e3) this.f656b;
                e3Var.f7209a = true;
                e3Var.notifyDataSetChanged();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        switch (this.f655a) {
            case 0:
                ((d2) this.f656b).dismiss();
                break;
            default:
                e3 e3Var = (e3) this.f656b;
                e3Var.f7209a = false;
                e3Var.notifyDataSetInvalidated();
                break;
        }
    }
}
