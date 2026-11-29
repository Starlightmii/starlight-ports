package i3;

import android.view.View;
import com.customer.feedback.sdk.activity.FeedbackActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FeedbackActivity f9744b;

    public /* synthetic */ a(FeedbackActivity feedbackActivity, int i9) {
        this.f9743a = i9;
        this.f9744b = feedbackActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i9 = this.f9743a;
        FeedbackActivity feedbackActivity = this.f9744b;
        switch (i9) {
            case 0:
                feedbackActivity.lambda$createNoticeWebView$2(view);
                break;
            case 1:
                feedbackActivity.lambda$onCreate$0(view);
                break;
            default:
                feedbackActivity.lambda$onCreate$1(view);
                break;
        }
    }
}
