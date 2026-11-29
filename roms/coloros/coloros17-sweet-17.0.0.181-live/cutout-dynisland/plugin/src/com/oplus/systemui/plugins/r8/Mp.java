package com.oplus.systemui.plugins.r8;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class Mp extends Qf {
    public final /* synthetic */ int f;

    public Mp(int i, Class cls, int i2, int i3, int i4) {
        this.f = i4;
        this.b = i;
        this.e = cls;
        this.d = i2;
        this.c = i3;
    }

    @Override // com.oplus.systemui.plugins.r8.Qf
    public final Object c(View view) {
        switch (this.f) {
            case 0:
                return Up.b(view);
            default:
                return Wp.b(view);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Qf
    public final void d(View view, Object obj) {
        switch (this.f) {
            case 0:
                Up.h(view, (CharSequence) obj);
                break;
            default:
                Wp.e(view, (CharSequence) obj);
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Qf
    public final boolean g(Object obj, Object obj2) {
        switch (this.f) {
            case 0:
                break;
        }
        return !TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
    }
}
