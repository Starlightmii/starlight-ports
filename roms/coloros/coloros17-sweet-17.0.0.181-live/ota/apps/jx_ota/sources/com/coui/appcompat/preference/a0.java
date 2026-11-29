package com.coui.appcompat.preference;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUISwitchWithDividerPreference f4305b;

    public /* synthetic */ a0(COUISwitchWithDividerPreference cOUISwitchWithDividerPreference, int i9) {
        this.f4304a = i9;
        this.f4305b = cOUISwitchWithDividerPreference;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f4304a) {
            case 0:
                this.f4305b.getClass();
                break;
            default:
                this.f4305b.s();
                break;
        }
    }
}
