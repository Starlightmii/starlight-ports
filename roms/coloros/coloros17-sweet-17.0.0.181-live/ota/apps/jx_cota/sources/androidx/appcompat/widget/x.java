package androidx.appcompat.widget;

import android.database.DataSetObserver;

/* JADX INFO: loaded from: classes.dex */
public final class x extends DataSetObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityChooserView f896b;

    public /* synthetic */ x(ActivityChooserView activityChooserView, int i7) {
        this.f895a = i7;
        this.f896b = activityChooserView;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        switch (this.f895a) {
            case 0:
                super.onChanged();
                this.f896b.f513a.notifyDataSetChanged();
                return;
            default:
                super.onChanged();
                this.f896b.f513a.getClass();
                throw null;
        }
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        switch (this.f895a) {
            case 0:
                super.onInvalidated();
                this.f896b.f513a.notifyDataSetInvalidated();
                break;
            default:
                super.onInvalidated();
                break;
        }
    }
}
