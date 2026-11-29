package l6;

import com.google.android.material.tabs.TabLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class h implements p0.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f11357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11358b;
    public int c;

    public h(TabLayout tabLayout) {
        this.f11357a = new WeakReference(tabLayout);
    }

    @Override // p0.i
    public final void a(int i9) {
        this.f11358b = this.c;
        this.c = i9;
    }

    @Override // p0.i
    public final void b(float f3, int i9) {
        TabLayout tabLayout = (TabLayout) this.f11357a.get();
        if (tabLayout != null) {
            int i10 = this.c;
            tabLayout.h(i9, f3, i10 != 2 || this.f11358b == 1, (i10 == 2 && this.f11358b == 0) ? false : true);
        }
    }
}
