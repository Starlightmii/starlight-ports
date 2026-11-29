package h3;

import com.customer.feedback.sdk.FeedbackHelper;
import com.customer.feedback.sdk.feedbacka;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements feedbacka.feedbackb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FeedbackHelper.DataCallBack f9373b;

    public /* synthetic */ d(FeedbackHelper.DataCallBack dataCallBack, int i9) {
        this.f9372a = i9;
        this.f9373b = dataCallBack;
    }

    @Override // com.customer.feedback.sdk.feedbacka.feedbackb
    public final void onResult(boolean z10, String str, Object obj) {
        int i9 = this.f9372a;
        FeedbackHelper.DataCallBack dataCallBack = this.f9373b;
        switch (i9) {
            case 0:
                FeedbackHelper.Companion.getUnreadCount$lambda$4$lambda$3(dataCallBack, z10, str, (Integer) obj);
                break;
            default:
                FeedbackHelper.Companion.uploadFeedbackToFms$lambda$7(dataCallBack, z10, str, (String) obj);
                break;
        }
    }
}
