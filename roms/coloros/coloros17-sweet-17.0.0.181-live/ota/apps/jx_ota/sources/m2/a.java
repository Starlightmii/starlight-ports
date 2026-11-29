package m2;

import com.coui.appcompat.searchview.COUIHintAnimationLayout;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUIHintAnimationLayout f11521b;

    public /* synthetic */ a(COUIHintAnimationLayout cOUIHintAnimationLayout, int i9) {
        this.f11520a = i9;
        this.f11521b = cOUIHintAnimationLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11520a) {
            case 0:
                COUIHintAnimationLayout cOUIHintAnimationLayout = this.f11521b;
                if (!cOUIHintAnimationLayout.f4575a.isEmpty()) {
                    int size = (cOUIHintAnimationLayout.f4576b + 1) % cOUIHintAnimationLayout.f4575a.size();
                    cOUIHintAnimationLayout.f4576b = size;
                    if (cOUIHintAnimationLayout.f4588v) {
                        COUIHintAnimationLayout.b(cOUIHintAnimationLayout, (String) cOUIHintAnimationLayout.f4575a.get(size));
                    }
                    cOUIHintAnimationLayout.postDelayed(this, 3000L);
                    break;
                }
                break;
            default:
                this.f11521b.f4581i.start();
                break;
        }
    }
}
