package androidx.appcompat.widget;

import android.database.DataSetObserver;

/* JADX INFO: loaded from: classes.dex */
public final class a2 extends DataSetObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f694b;

    public /* synthetic */ a2(Object obj, int i9) {
        this.f693a = i9;
        this.f694b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        switch (this.f693a) {
            case 0:
                d2 d2Var = (d2) this.f694b;
                if (d2Var.E.isShowing()) {
                    d2Var.show();
                }
                break;
            default:
                f3 f3Var = (f3) this.f694b;
                f3Var.f2692a = true;
                f3Var.notifyDataSetChanged();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        switch (this.f693a) {
            case 0:
                ((d2) this.f694b).dismiss();
                break;
            default:
                f3 f3Var = (f3) this.f694b;
                f3Var.f2692a = false;
                f3Var.notifyDataSetInvalidated();
                break;
        }
    }
}
