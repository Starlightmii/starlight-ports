package com.coui.appcompat.preference;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class g implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUICheckBoxWithDividerPreference f4314b;

    public /* synthetic */ g(COUICheckBoxWithDividerPreference cOUICheckBoxWithDividerPreference, int i9) {
        this.f4313a = i9;
        this.f4314b = cOUICheckBoxWithDividerPreference;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f4313a) {
            case 0:
                this.f4314b.getClass();
                break;
            default:
                this.f4314b.s();
                break;
        }
    }
}
