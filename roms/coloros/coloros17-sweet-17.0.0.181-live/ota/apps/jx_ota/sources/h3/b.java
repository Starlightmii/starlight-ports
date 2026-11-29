package h3;

import com.customer.feedback.sdk.FeedbackHelper;
import com.customer.feedback.sdk.util.UploadListener;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements UploadListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FeedbackHelper.UploadListener f9370b;

    public /* synthetic */ b(FeedbackHelper.UploadListener uploadListener, int i9) {
        this.f9369a = i9;
        this.f9370b = uploadListener;
    }

    @Override // com.customer.feedback.sdk.util.UploadListener
    public final void onUploaded(boolean z10) {
        int i9 = this.f9369a;
        FeedbackHelper.UploadListener uploadListener = this.f9370b;
        switch (i9) {
            case 0:
                FeedbackHelper.openFeedBackUpLog$lambda$5$lambda$4(uploadListener, z10);
                break;
            case 1:
                FeedbackHelper.openFeedBackUpLogWithCode$lambda$8$lambda$7(uploadListener, z10);
                break;
            default:
                FeedbackHelper.Companion.setUploadListener$lambda$0(uploadListener, z10);
                break;
        }
    }
}
