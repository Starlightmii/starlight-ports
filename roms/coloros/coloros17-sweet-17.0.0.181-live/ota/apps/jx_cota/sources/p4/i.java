package p4;

import com.coui.appcompat.dialog.COUIGuideLayoutContentView;

/* JADX INFO: loaded from: classes.dex */
public final class i extends androidx.viewpager2.widget.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ COUIGuideLayoutContentView f8176a;

    public i(COUIGuideLayoutContentView cOUIGuideLayoutContentView) {
        this.f8176a = cOUIGuideLayoutContentView;
    }

    @Override // androidx.viewpager2.widget.l
    public final void a(int i7) {
        COUIGuideLayoutContentView cOUIGuideLayoutContentView = this.f8176a;
        cOUIGuideLayoutContentView.f3160b.onPageScrollStateChanged(i7);
        g gVar = cOUIGuideLayoutContentView.f3161c;
        gVar.f8172m = i7;
        if (i7 == 1 || i7 == 0) {
            gVar.f8171l = gVar.f8166f;
        }
    }

    @Override // androidx.viewpager2.widget.l
    public final void b(int i7, int i10, float f2) {
        COUIGuideLayoutContentView cOUIGuideLayoutContentView = this.f8176a;
        cOUIGuideLayoutContentView.f3160b.onPageScrolled(i7, f2, i10);
        g gVar = cOUIGuideLayoutContentView.f3161c;
        int i11 = gVar.f8167g;
        if (i11 <= 1) {
            return;
        }
        gVar.f8174o = gVar.f8173n;
        float f10 = (i7 + f2) - (i11 - 2);
        gVar.f8173n = f10;
        float fMax = Math.max(0.0f, Math.min(f10, 1.0f));
        gVar.f8173n = fMax;
        float interpolation = g.f8161q.getInterpolation(fMax);
        gVar.f8173n = interpolation;
        if (gVar.f8174o == interpolation) {
            return;
        }
        gVar.f8163b.k(interpolation);
        int i12 = gVar.f8171l;
        int i13 = gVar.f8167g;
        if (i12 == i13 - 1) {
            float f11 = gVar.f8173n;
            if (f11 < 1.0f) {
                gVar.b(1.0f - f11);
                return;
            }
        }
        if (i12 == i13 - 2) {
            float f12 = gVar.f8173n;
            if (f12 > 0.0f) {
                gVar.b(f12);
            }
        }
    }

    @Override // androidx.viewpager2.widget.l
    public final void c(int i7) {
        COUIGuideLayoutContentView cOUIGuideLayoutContentView = this.f8176a;
        cOUIGuideLayoutContentView.f3160b.onPageSelected(i7);
        cOUIGuideLayoutContentView.f3161c.f8166f = i7;
    }
}
