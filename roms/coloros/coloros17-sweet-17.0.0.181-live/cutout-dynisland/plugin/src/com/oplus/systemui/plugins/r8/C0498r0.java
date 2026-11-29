package com.oplus.systemui.plugins.r8;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0498r0 {
    public final ContextThemeWrapper a;
    public final LayoutInflater b;
    public Drawable c;
    public CharSequence d;
    public View e;
    public DialogInterfaceOnKeyListenerC0097cg f;
    public Object g;
    public DialogInterface.OnClickListener h;
    public boolean i;
    public int j = -1;

    public C0498r0(ContextThemeWrapper contextThemeWrapper) {
        this.a = contextThemeWrapper;
        this.b = (LayoutInflater) contextThemeWrapper.getSystemService("layout_inflater");
    }
}
