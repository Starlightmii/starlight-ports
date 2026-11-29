package a8;

import android.view.ViewTreeObserver;
import com.oplus.cota.main.activity.GuideActivity;

/* JADX INFO: loaded from: classes.dex */
public final class s implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GuideActivity f168b;

    public /* synthetic */ s(GuideActivity guideActivity, int i7) {
        this.f167a = i7;
        this.f168b = guideActivity;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        switch (this.f167a) {
            case 0:
                GuideActivity guideActivity = this.f168b;
                if (guideActivity.B.getLineCount() >= 2) {
                    guideActivity.B.setTextSize(2, 22.0f);
                    guideActivity.B.setLineHeight(2, 24.0f);
                }
                guideActivity.B.requestLayout();
                guideActivity.B.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                break;
            case 1:
                GuideActivity guideActivity2 = this.f168b;
                if (guideActivity2.B.getLineCount() >= 2) {
                    guideActivity2.B.setTextSize(2, 22.0f);
                    guideActivity2.B.setLineHeight(2, 24.0f);
                }
                guideActivity2.B.requestLayout();
                guideActivity2.B.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                break;
            default:
                GuideActivity guideActivity3 = this.f168b;
                if (guideActivity3.B.getLineCount() >= 2) {
                    guideActivity3.B.setTextSize(2, 22.0f);
                    guideActivity3.B.setLineHeight(2, 24.0f);
                }
                guideActivity3.B.requestLayout();
                guideActivity3.B.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                break;
        }
    }
}
