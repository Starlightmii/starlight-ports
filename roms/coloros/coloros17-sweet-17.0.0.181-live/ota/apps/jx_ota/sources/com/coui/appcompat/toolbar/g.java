package com.coui.appcompat.toolbar;

import android.app.Activity;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4792a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f4793b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ View d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f4794e;

    public /* synthetic */ g(Activity activity, View view, boolean z10, boolean z11) {
        this.d = view;
        this.f4794e = activity;
        this.f4793b = z10;
        this.c = z11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4792a) {
            case 0:
                ((COUIToolbar) this.d).lambda$buildRegisterTitleCrossFadePreDrawRunnable$3(this.f4793b, (CharSequence) this.f4794e, this.c);
                break;
            default:
                View view = this.d;
                if (view.isAttachedToWindow()) {
                    n8.g.W1((Activity) this.f4794e, view, this.f4793b, this.c);
                }
                break;
        }
    }

    public /* synthetic */ g(COUIToolbar cOUIToolbar, boolean z10, CharSequence charSequence, boolean z11) {
        this.d = cOUIToolbar;
        this.f4793b = z10;
        this.f4794e = charSequence;
        this.c = z11;
    }
}
