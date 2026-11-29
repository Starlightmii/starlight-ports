package androidx.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;

/* JADX INFO: loaded from: classes.dex */
public class ContentLoadingProgressBar extends ProgressBar {
    public static final /* synthetic */ int c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f1418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f1419b;

    public ContentLoadingProgressBar(Context context) {
        this(context, null);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        removeCallbacks(this.f1418a);
        removeCallbacks(this.f1419b);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f1418a);
        removeCallbacks(this.f1419b);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.core.widget.d] */
    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.core.widget.d] */
    public ContentLoadingProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        final int i9 = 0;
        this.f1418a = new Runnable(this) { // from class: androidx.core.widget.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ContentLoadingProgressBar f1446b;

            {
                this.f1446b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ContentLoadingProgressBar contentLoadingProgressBar = this.f1446b;
                switch (i9) {
                    case 0:
                        int i10 = ContentLoadingProgressBar.c;
                        contentLoadingProgressBar.setVisibility(8);
                        break;
                    default:
                        int i11 = ContentLoadingProgressBar.c;
                        contentLoadingProgressBar.getClass();
                        System.currentTimeMillis();
                        contentLoadingProgressBar.setVisibility(0);
                        break;
                }
            }
        };
        final int i10 = 1;
        this.f1419b = new Runnable(this) { // from class: androidx.core.widget.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ContentLoadingProgressBar f1446b;

            {
                this.f1446b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ContentLoadingProgressBar contentLoadingProgressBar = this.f1446b;
                switch (i10) {
                    case 0:
                        int i11 = ContentLoadingProgressBar.c;
                        contentLoadingProgressBar.setVisibility(8);
                        break;
                    default:
                        int i12 = ContentLoadingProgressBar.c;
                        contentLoadingProgressBar.getClass();
                        System.currentTimeMillis();
                        contentLoadingProgressBar.setVisibility(0);
                        break;
                }
            }
        };
    }
}
