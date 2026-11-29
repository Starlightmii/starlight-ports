package f5;

import com.coui.appcompat.searchview.COUIHintAnimationLayout;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUIHintAnimationLayout f5673b;

    public /* synthetic */ a(COUIHintAnimationLayout cOUIHintAnimationLayout, int i7) {
        this.f5672a = i7;
        this.f5673b = cOUIHintAnimationLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5672a) {
            case 0:
                COUIHintAnimationLayout cOUIHintAnimationLayout = this.f5673b;
                if (!cOUIHintAnimationLayout.f3778a.isEmpty()) {
                    int size = (cOUIHintAnimationLayout.f3779b + 1) % cOUIHintAnimationLayout.f3778a.size();
                    cOUIHintAnimationLayout.f3779b = size;
                    if (cOUIHintAnimationLayout.f3791p) {
                        COUIHintAnimationLayout.b(cOUIHintAnimationLayout, (String) cOUIHintAnimationLayout.f3778a.get(size));
                    }
                    cOUIHintAnimationLayout.postDelayed(this, 3000L);
                    break;
                }
                break;
            default:
                this.f5673b.f3785i.start();
                break;
        }
    }
}
