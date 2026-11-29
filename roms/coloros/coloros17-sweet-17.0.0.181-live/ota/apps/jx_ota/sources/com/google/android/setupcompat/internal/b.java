package com.google.android.setupcompat.internal;

import android.content.res.Resources;
import android.view.ContextThemeWrapper;

/* JADX INFO: loaded from: classes.dex */
public final class b extends ContextThemeWrapper {
    @Override // android.view.ContextThemeWrapper
    public final void onApplyThemeResource(Resources.Theme theme, int i9, boolean z10) {
        theme.applyStyle(i9, false);
    }
}
