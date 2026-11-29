package p000if;

import android.view.View;
import android.view.WindowInsets;
import com.customer.feedback.sdk.activity.FeedbackActivity;
import com.customer.feedback.sdk.widget.ContainerView;
import e9.a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FeedbackActivity f9957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ContainerView f9958b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ b(FeedbackActivity feedbackActivity, ContainerView containerView, boolean z10) {
        this.f9957a = feedbackActivity;
        this.f9958b = containerView;
        this.c = z10;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        int systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
        FeedbackActivity feedbackActivity = this.f9957a;
        if (systemWindowInsetBottom <= a.r(feedbackActivity)) {
            a.f8719n = systemWindowInsetBottom;
        }
        boolean z10 = systemWindowInsetBottom - a.f8719n > 0;
        if (a.f8718m != z10) {
            feedbackActivity.setWebEvaluateJS("javascript:setWebInputState(" + z10 + ")");
        }
        a.f8718m = z10;
        ContainerView containerView = this.f9958b;
        if (z10) {
            if (a.v(feedbackActivity)) {
                view.setPadding(0, view.getPaddingTop(), 0, 0);
            } else {
                view.setPadding(windowInsets.getSystemWindowInsetLeft(), view.getPaddingTop(), windowInsets.getSystemWindowInsetRight(), 0);
            }
            containerView.setNavigationBarViewHeight(systemWindowInsetBottom);
        } else if (a.v(feedbackActivity)) {
            view.setPadding(0, view.getPaddingTop(), 0, 0);
            if (!this.c) {
                systemWindowInsetBottom = 0;
            }
            containerView.setNavigationBarViewHeight(systemWindowInsetBottom);
        } else {
            view.setPadding(windowInsets.getSystemWindowInsetLeft(), view.getPaddingTop(), windowInsets.getSystemWindowInsetRight(), 0);
            containerView.setNavigationBarViewHeight(systemWindowInsetBottom);
        }
        return windowInsets;
    }
}
