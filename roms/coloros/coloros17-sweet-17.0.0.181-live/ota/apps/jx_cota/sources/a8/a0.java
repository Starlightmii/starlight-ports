package a8;

import android.view.ViewTreeObserver;
import com.coui.appcompat.textview.COUITextView;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUITextView f129b;

    public /* synthetic */ a0(COUITextView cOUITextView, int i7) {
        this.f128a = i7;
        this.f129b = cOUITextView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        switch (this.f128a) {
            case 0:
                COUITextView cOUITextView = this.f129b;
                if (cOUITextView.getLineCount() >= 2) {
                    cOUITextView.setTextSize(2, 22.0f);
                    cOUITextView.setLineHeight(2, 24.0f);
                }
                cOUITextView.requestLayout();
                cOUITextView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                break;
            case 1:
                COUITextView cOUITextView2 = this.f129b;
                if (cOUITextView2.getLineCount() >= 2) {
                    cOUITextView2.setTextSize(2, 22.0f);
                    cOUITextView2.setLineHeight(2, 24.0f);
                }
                cOUITextView2.requestLayout();
                cOUITextView2.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                break;
            default:
                COUITextView cOUITextView3 = this.f129b;
                if (cOUITextView3.getLineCount() >= 2) {
                    cOUITextView3.setTextSize(2, 22.0f);
                    cOUITextView3.setLineHeight(2, 24.0f);
                }
                cOUITextView3.requestLayout();
                cOUITextView3.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                break;
        }
    }
}
