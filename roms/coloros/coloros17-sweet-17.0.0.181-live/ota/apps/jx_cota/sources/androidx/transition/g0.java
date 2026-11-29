package androidx.transition;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f2174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f2175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f2176c;
    public final /* synthetic */ i d;

    public g0(i iVar, ViewGroup viewGroup, View view, View view2) {
        this.d = iVar;
        this.f2174a = viewGroup;
        this.f2175b = view;
        this.f2176c = view2;
    }

    @Override // androidx.transition.v, androidx.transition.t
    public final void a() {
        this.f2174a.getOverlay().remove(this.f2175b);
    }

    @Override // androidx.transition.v, androidx.transition.t
    public final void c() {
        View view = this.f2175b;
        if (view.getParent() == null) {
            this.f2174a.getOverlay().add(view);
        } else {
            this.d.cancel();
        }
    }

    @Override // androidx.transition.t
    public final void e(u uVar) {
        this.f2176c.setTag(R$id.save_overlay_view, null);
        this.f2174a.getOverlay().remove(this.f2175b);
        uVar.removeListener(this);
    }
}
