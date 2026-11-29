package androidx.core.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.PointerIcon;

/* JADX INFO: loaded from: classes.dex */
public abstract class y {
    public static PointerIcon a(Bitmap bitmap, float f3, float f10) {
        return PointerIcon.create(bitmap, f3, f10);
    }

    public static PointerIcon b(Context context, int i9) {
        return PointerIcon.getSystemIcon(context, i9);
    }

    public static PointerIcon c(Resources resources, int i9) {
        return PointerIcon.load(resources, i9);
    }
}
