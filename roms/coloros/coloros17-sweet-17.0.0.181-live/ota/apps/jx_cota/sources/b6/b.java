package b6;

import a6.g;
import com.facebook.rebound.ui.SpringConfiguratorView;

/* JADX INFO: loaded from: classes.dex */
public final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SpringConfiguratorView f2624a;

    public b(SpringConfiguratorView springConfiguratorView) {
        this.f2624a = springConfiguratorView;
    }

    @Override // a6.g
    public final void onSpringActivate(a6.d dVar) {
    }

    @Override // a6.g
    public final void onSpringAtRest(a6.d dVar) {
    }

    @Override // a6.g
    public final void onSpringEndStateChange(a6.d dVar) {
    }

    @Override // a6.g
    public final void onSpringUpdate(a6.d dVar) {
        float f2 = (float) dVar.f110c.f105a;
        SpringConfiguratorView springConfiguratorView = this.f2624a;
        float f10 = springConfiguratorView.d;
        float f11 = springConfiguratorView.f4192e;
        springConfiguratorView.setTranslationY(((f10 - f11) * f2) + f11);
    }
}
