package v5;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    static {
        new Point();
        new Rect();
        new Rect();
    }

    public static boolean a(Context context) {
        double d = context.getResources().getConfiguration().screenWidthDp;
        double d2 = f.i(context).x / context.getResources().getDisplayMetrics().density;
        return d == Math.floor(d2) || d == Math.ceil(d2);
    }
}
