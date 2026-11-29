package a8;

import com.oplus.cota.main.activity.GuideActivity;
import java.util.TimerTask;
import r8.g0;

/* JADX INFO: loaded from: classes.dex */
public final class v extends TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GuideActivity f175b;

    public /* synthetic */ v(GuideActivity guideActivity, int i7) {
        this.f174a = i7;
        this.f175b = guideActivity;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        GuideActivity guideActivity = this.f175b;
        switch (this.f174a) {
            case 0:
                g0.a("GuideActivity", "timeout, close intercept activity.");
                int i7 = GuideActivity.f5255g0;
                guideActivity.A();
                break;
            default:
                g0.a("GuideActivity", "intercept timeout.");
                int i10 = GuideActivity.f5255g0;
                guideActivity.A();
                break;
        }
    }
}
