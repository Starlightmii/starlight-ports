package com.coui.appcompat.preference;

import android.view.MenuItem;
import androidx.appcompat.app.h0;

/* JADX INFO: loaded from: classes.dex */
public final class a extends h0 {
    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i9, MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onMenuItemSelected(i9, menuItem);
        }
        dismiss();
        return true;
    }
}
