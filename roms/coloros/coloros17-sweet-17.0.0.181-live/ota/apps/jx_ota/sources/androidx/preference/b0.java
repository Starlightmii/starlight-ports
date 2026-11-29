package androidx.preference;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.y1;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RecyclerView f1930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.core.view.c f1931b;
    public final a0 c;

    public b0(RecyclerView recyclerView) {
        super(recyclerView);
        this.f1931b = super.getItemDelegate();
        this.c = new a0(this, 0);
        this.f1930a = recyclerView;
    }

    @Override // androidx.recyclerview.widget.y1
    public final androidx.core.view.c getItemDelegate() {
        return this.c;
    }
}
