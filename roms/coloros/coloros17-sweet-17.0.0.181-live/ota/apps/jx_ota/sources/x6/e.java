package x6;

import android.content.res.ColorStateList;
import android.view.ViewStub;
import android.widget.ProgressBar;
import com.google.android.setupcompat.internal.TemplateLayout;
import com.google.android.setupdesign.R$id;

/* JADX INFO: loaded from: classes.dex */
public final class e implements s6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TemplateLayout f13574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f13575b;

    public e(TemplateLayout templateLayout) {
        this.f13574a = templateLayout;
    }

    public final void a(boolean z10) {
        TemplateLayout templateLayout = this.f13574a;
        if (!z10) {
            ProgressBar progressBar = (ProgressBar) templateLayout.b(R$id.sud_layout_progress);
            if (progressBar != null) {
                progressBar.setVisibility(8);
                return;
            }
            return;
        }
        int i9 = R$id.sud_layout_progress;
        if (((ProgressBar) templateLayout.b(i9)) == null) {
            ViewStub viewStub = (ViewStub) templateLayout.b(R$id.sud_layout_progress_stub);
            if (viewStub != null) {
                viewStub.inflate();
            }
            ColorStateList colorStateList = this.f13575b;
            this.f13575b = colorStateList;
            ProgressBar progressBar2 = (ProgressBar) templateLayout.b(i9);
            if (progressBar2 != null) {
                progressBar2.setIndeterminateTintList(colorStateList);
                progressBar2.setProgressBackgroundTintList(colorStateList);
            }
        }
        ProgressBar progressBar3 = (ProgressBar) templateLayout.b(i9);
        if (progressBar3 != null) {
            progressBar3.setVisibility(0);
        }
    }
}
