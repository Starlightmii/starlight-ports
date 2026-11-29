package com.oplus.systemui.plugins.shared.template.component.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.shared.template.component.module.z;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class NotificationProgressBarView extends LinearLayout {
    public static final /* synthetic */ int l = 0;
    public final NotificationProgressSubView b;
    public final ImageView c;
    public final ImageView d;
    public final ImageView e;
    public int f;
    public int g;
    public float h;
    public ArrayList i;
    public ValueAnimator j;
    public l k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationProgressBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = new ArrayList();
        LayoutInflater.from(context).inflate(R.layout.notification_progress_view, (ViewGroup) this, true);
        this.b = (NotificationProgressSubView) findViewById(R.id.notification_progressBar);
        this.c = (ImageView) findViewById(R.id.notification_tracker_icon);
        this.d = (ImageView) findViewById(R.id.start_progress_icon);
        this.e = (ImageView) findViewById(R.id.end_progress_icon);
        setOrientation(1);
        NotificationProgressSubView notificationProgressSubView = this.b;
        if (notificationProgressSubView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            notificationProgressSubView = null;
        }
        notificationProgressSubView.setOnProgressListener(new com.oplus.systemui.plugins.baseservice.common.d(22, this));
    }

    public final int getCurrentProgress() {
        return this.g;
    }

    public final float getProgressBarFraction() {
        return this.h;
    }

    public final ImageView getTrackerIconView() {
        ImageView imageView = this.c;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("trackerIcon");
        return null;
    }

    public final void setCanStartAnimation(boolean z) {
        ValueAnimator valueAnimator;
        NotificationProgressSubView notificationProgressSubView = this.b;
        NotificationProgressSubView notificationProgressSubView2 = null;
        if (notificationProgressSubView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            notificationProgressSubView = null;
        }
        notificationProgressSubView.setCanStartAnimation(z);
        if (z) {
            NotificationProgressSubView notificationProgressSubView3 = this.b;
            if (notificationProgressSubView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                notificationProgressSubView3 = null;
            }
            if (notificationProgressSubView3.isAttachedToWindow()) {
                NotificationProgressSubView notificationProgressSubView4 = this.b;
                if (notificationProgressSubView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                } else {
                    notificationProgressSubView2 = notificationProgressSubView4;
                }
                if (notificationProgressSubView2.H || (valueAnimator = notificationProgressSubView2.G) == null) {
                    return;
                }
                valueAnimator.start();
                notificationProgressSubView2.H = true;
            }
        }
    }

    public final void setCurProgress(int i) {
        this.g = i;
    }

    public final void setEndIcon(Drawable drawable) {
        ImageView imageView = null;
        if (drawable == null) {
            ImageView imageView2 = this.e;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("endIcon");
            } else {
                imageView = imageView2;
            }
            imageView.setVisibility(8);
            return;
        }
        ImageView imageView3 = this.e;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endIcon");
            imageView3 = null;
        }
        imageView3.setImageDrawable(drawable);
        ImageView imageView4 = this.e;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endIcon");
        } else {
            imageView = imageView4;
        }
        imageView.setVisibility(0);
    }

    public final void setIndeterminateColor(int i) {
    }

    public final void setOnProgressListener(l listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.k = listener;
    }

    public final void setProgressFromModel(z progressData) {
        Intrinsics.checkNotNullParameter(progressData, "progressData");
        this.i = progressData.a;
        NotificationProgressSubView notificationProgressSubView = this.b;
        if (notificationProgressSubView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            notificationProgressSubView = null;
        }
        int i = this.f;
        notificationProgressSubView.setProgressBarViewData(new g(progressData.a, progressData.b, progressData.c, i, progressData.e, progressData.f, progressData.g, progressData.h, progressData.i));
    }

    public final void setProgressMax(int i) {
    }

    public final void setStartIcon(Drawable drawable) {
        ImageView imageView = null;
        if (drawable == null) {
            ImageView imageView2 = this.d;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("startIcon");
            } else {
                imageView = imageView2;
            }
            imageView.setVisibility(8);
            return;
        }
        ImageView imageView3 = this.d;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startIcon");
            imageView3 = null;
        }
        imageView3.setImageDrawable(drawable);
        ImageView imageView4 = this.d;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startIcon");
        } else {
            imageView = imageView4;
        }
        imageView.setVisibility(0);
    }
}
