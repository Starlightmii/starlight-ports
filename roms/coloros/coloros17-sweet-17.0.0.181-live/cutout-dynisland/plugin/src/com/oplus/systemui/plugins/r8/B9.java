package com.oplus.systemui.plugins.r8;

import android.text.Editable;

/* JADX INFO: loaded from: classes2.dex */
public final class B9 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile B9 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new C0242hm(cls, charSequence) : super.newEditable(charSequence);
    }
}
