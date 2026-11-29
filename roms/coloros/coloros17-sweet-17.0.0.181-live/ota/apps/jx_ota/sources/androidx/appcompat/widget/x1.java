package androidx.appcompat.widget;

import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes.dex */
public abstract class x1 {
    public static int a(PopupWindow popupWindow, View view, int i9, boolean z10) {
        return popupWindow.getMaxAvailableHeight(view, i9, z10);
    }
}
