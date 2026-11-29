package com.google.android.gms.common.internal;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.Button;

/* JADX INFO: loaded from: classes.dex */
public final class zaaa extends Button {
    public zaaa(Context context, AttributeSet attributeSet) {
        super(context, null, R.attr.buttonStyle);
    }

    public static final int a(int i9, int i10, int i11, int i12) {
        if (i9 == 0) {
            return i10;
        }
        if (i9 == 1) {
            return i11;
        }
        if (i9 == 2) {
            return i12;
        }
        throw new IllegalStateException(androidx.view.e.f(i9, "Unknown color scheme: "));
    }
}
