package androidx.transition;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f2287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f2288b;
    public final /* synthetic */ View c;
    public final /* synthetic */ i d;

    public b0(i iVar, ViewGroup viewGroup, View view, View view2) {
        this.d = iVar;
        this.f2287a = viewGroup;
        this.f2288b = view;
        this.c = view2;
    }

    @Override // androidx.transition.q, androidx.transition.o
    public final void b() {
        this.f2287a.getOverlay().remove(this.f2288b);
    }

    @Override // androidx.transition.q, androidx.transition.o
    public final void c() {
        View view = this.f2288b;
        if (view.getParent() == null) {
            this.f2287a.getOverlay().add(view);
        } else {
            this.d.cancel();
        }
    }

    @Override // androidx.transition.o
    public final void e(p pVar) {
        this.c.setTag(R$id.save_overlay_view, null);
        this.f2287a.getOverlay().remove(this.f2288b);
        pVar.removeListener(this);
    }
}
