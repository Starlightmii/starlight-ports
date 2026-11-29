package com.coui.appcompat.progressbar;

import android.view.View;
import com.coui.appcompat.snackbar.COUISnackBar;

/* JADX INFO: loaded from: classes.dex */
public final class l extends androidx.appcompat.app.b {
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f3680e;

    public /* synthetic */ l(View view, int i7) {
        this.d = i7;
        this.f3680e = view;
    }

    @Override // androidx.appcompat.app.b
    public final float d(Object obj) {
        switch (this.d) {
            case 0:
                return 0.0f;
            default:
                return ((COUISnackBar) this.f3680e).f3936y;
        }
    }

    @Override // androidx.appcompat.app.b
    public final void n(Object obj, float f2) {
        switch (this.d) {
            case 0:
                COUILoadProgress cOUILoadProgress = (COUILoadProgress) this.f3680e;
                cOUILoadProgress.f3612i = f2;
                cOUILoadProgress.invalidate();
                break;
            default:
                ((COUISnackBar) this.f3680e).setSnackBarProgress(f2);
                break;
        }
    }
}
