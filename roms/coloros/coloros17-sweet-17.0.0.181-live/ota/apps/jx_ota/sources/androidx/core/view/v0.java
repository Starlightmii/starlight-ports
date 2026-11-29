package androidx.core.view;

import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public abstract class v0 {
    public static int a(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHoverSlop();
    }

    public static boolean b(ViewConfiguration viewConfiguration) {
        return viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
    }
}
