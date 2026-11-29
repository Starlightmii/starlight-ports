package z6;

import androidx.recyclerview.widget.v0;

/* JADX INFO: loaded from: classes.dex */
public final class c extends v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f13784a;

    public c(d dVar) {
        this.f13784a = dVar;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void a() {
        this.f13784a.notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.v0
    public final void b(int i9, int i10) {
        d dVar = this.f13784a;
        if (dVar.f13786b != null) {
            i9++;
        }
        dVar.notifyItemRangeChanged(i9, i10);
    }

    @Override // androidx.recyclerview.widget.v0
    public final void d(int i9, int i10) {
        d dVar = this.f13784a;
        if (dVar.f13786b != null) {
            i9++;
        }
        dVar.notifyItemRangeInserted(i9, i10);
    }

    @Override // androidx.recyclerview.widget.v0
    public final void e(int i9, int i10) {
        d dVar = this.f13784a;
        if (dVar.f13786b != null) {
            i9++;
            i10++;
        }
        dVar.notifyItemMoved(i9, i10);
    }

    @Override // androidx.recyclerview.widget.v0
    public final void f(int i9, int i10) {
        d dVar = this.f13784a;
        if (dVar.f13786b != null) {
            i9++;
        }
        dVar.notifyItemRangeRemoved(i9, i10);
    }
}
