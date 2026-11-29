package com.oplus.feedback.common.view;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.customer.feedback.sdk.R;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/feedback/common/view/FbLoadingView;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0})
public final class FbLoadingView extends RelativeLayout {
    public FbLoadingView(Context context, AttributeSet attributeSet) {
        Drawable indeterminateDrawable;
        super(context, attributeSet);
        View.inflate(context, R.layout.fb_loading_view, this);
        View viewFindViewById = findViewById(R.id.rl_loading);
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.pb_loading);
        Drawable drawable = getContext().getDrawable(R.drawable.fb_progress_anim);
        Rect bounds = (progressBar == null || (indeterminateDrawable = progressBar.getIndeterminateDrawable()) == null) ? null : indeterminateDrawable.getBounds();
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(getContext().getColor(R.color.fb_loading_container_background_color));
        }
        if (progressBar != null) {
            progressBar.setIndeterminateDrawable(drawable);
        }
        Drawable indeterminateDrawable2 = progressBar != null ? progressBar.getIndeterminateDrawable() : null;
        if (indeterminateDrawable2 == null) {
            return;
        }
        indeterminateDrawable2.setBounds(bounds == null ? new Rect() : bounds);
    }
}
