package com.coui.appcompat.preference;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class n implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUIMarkWithDividerPreference f4323b;

    public /* synthetic */ n(COUIMarkWithDividerPreference cOUIMarkWithDividerPreference, int i9) {
        this.f4322a = i9;
        this.f4323b = cOUIMarkWithDividerPreference;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f4322a) {
            case 0:
                this.f4323b.getClass();
                break;
            default:
                this.f4323b.s();
                break;
        }
    }
}
