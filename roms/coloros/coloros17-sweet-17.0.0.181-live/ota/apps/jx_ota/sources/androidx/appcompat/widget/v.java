package androidx.appcompat.widget;

import android.database.DataSetObserver;

/* JADX INFO: loaded from: classes.dex */
public final class v extends DataSetObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityChooserView f880b;

    public /* synthetic */ v(ActivityChooserView activityChooserView, int i9) {
        this.f879a = i9;
        this.f880b = activityChooserView;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        switch (this.f879a) {
            case 0:
                super.onChanged();
                this.f880b.f586a.notifyDataSetChanged();
                return;
            default:
                super.onChanged();
                this.f880b.f586a.getClass();
                throw null;
        }
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        switch (this.f879a) {
            case 0:
                super.onInvalidated();
                this.f880b.f586a.notifyDataSetInvalidated();
                break;
            default:
                super.onInvalidated();
                break;
        }
    }
}
