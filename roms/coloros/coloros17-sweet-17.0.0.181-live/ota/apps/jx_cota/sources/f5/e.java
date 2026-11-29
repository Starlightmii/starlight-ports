package f5;

import android.view.View;
import com.coui.appcompat.searchview.COUISearchBar;

/* JADX INFO: loaded from: classes.dex */
public final class e implements y3.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f5679b;

    public /* synthetic */ e(View view, int i7) {
        this.f5678a = i7;
        this.f5679b = view;
    }

    @Override // y3.f
    public final void onAnimationUpdate(y3.g gVar, float f2, float f10) {
        View view = this.f5679b;
        switch (this.f5678a) {
            case 0:
                float f11 = f2 / 1000.0f;
                String[] strArr = COUISearchBar.f3796g0;
                COUISearchBar cOUISearchBar = (COUISearchBar) view;
                if (cOUISearchBar.W) {
                    cOUISearchBar.v(f11);
                }
                COUISearchBar.s(cOUISearchBar, f11);
                float f12 = 1.0f - f11;
                cOUISearchBar.setToolBarAlpha(f12);
                cOUISearchBar.setToolBarScale(f12);
                break;
            default:
                view.setAlpha(f2);
                break;
        }
    }
}
