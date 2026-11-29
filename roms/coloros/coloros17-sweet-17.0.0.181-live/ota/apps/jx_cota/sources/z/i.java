package z;

import android.content.res.ColorStateList;
import android.content.res.Resources;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public static int a(Resources resources, int i7, Resources.Theme theme) {
        return resources.getColor(i7, theme);
    }

    public static ColorStateList b(Resources resources, int i7, Resources.Theme theme) {
        return resources.getColorStateList(i7, theme);
    }
}
