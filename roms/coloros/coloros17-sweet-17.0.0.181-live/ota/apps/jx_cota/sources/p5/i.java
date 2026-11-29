package p5;

import com.coui.appcompat.tablayout.COUITabLayout;
import com.google.android.material.tabs.TabLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class i implements e1.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8214a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f8215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8216c;
    public int d;

    public i(COUITabLayout cOUITabLayout) {
        this.f8215b = new WeakReference(cOUITabLayout);
    }

    @Override // e1.i
    public final void a(int i7) {
        switch (this.f8214a) {
            case 0:
                this.f8216c = this.d;
                this.d = i7;
                break;
            default:
                this.f8216c = this.d;
                this.d = i7;
                break;
        }
    }

    @Override // e1.i
    public final void b(float f2, int i7) {
        switch (this.f8214a) {
            case 0:
                COUITabLayout cOUITabLayout = (COUITabLayout) this.f8215b.get();
                if (cOUITabLayout != null) {
                    int i10 = this.d;
                    cOUITabLayout.o(i7, f2, i10 != 2 || this.f8216c == 1, (i10 == 2 && this.f8216c == 0) ? false : true);
                }
                break;
            default:
                TabLayout tabLayout = (TabLayout) this.f8215b.get();
                if (tabLayout != null) {
                    int i11 = this.d;
                    tabLayout.h(i7, f2, i11 != 2 || this.f8216c == 1, (i11 == 2 && this.f8216c == 0) ? false : true);
                }
                break;
        }
    }

    public i(TabLayout tabLayout) {
        this.f8215b = new WeakReference(tabLayout);
    }
}
