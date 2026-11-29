package z;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static Drawable a(Resources resources, int i7, Resources.Theme theme) {
        return resources.getDrawable(i7, theme);
    }

    public static Drawable b(Resources resources, int i7, int i10, Resources.Theme theme) {
        return resources.getDrawableForDensity(i7, i10, theme);
    }
}
