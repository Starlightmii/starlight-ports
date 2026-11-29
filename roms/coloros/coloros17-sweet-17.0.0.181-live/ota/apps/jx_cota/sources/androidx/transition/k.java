package androidx.transition;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class k implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f2195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f2196b;

    public k(View view, ArrayList arrayList) {
        this.f2195a = view;
        this.f2196b = arrayList;
    }

    @Override // androidx.transition.t
    public final void a() {
    }

    @Override // androidx.transition.t
    public final void b(u uVar) {
        uVar.removeListener(this);
        uVar.addListener(this);
    }

    @Override // androidx.transition.t
    public final void c() {
    }

    @Override // androidx.transition.t
    public final void d() {
    }

    @Override // androidx.transition.t
    public final void e(u uVar) {
        uVar.removeListener(this);
        this.f2195a.setVisibility(8);
        ArrayList arrayList = this.f2196b;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((View) arrayList.get(i7)).setVisibility(0);
        }
    }
}
