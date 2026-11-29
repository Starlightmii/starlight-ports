package j1;

import a2.x;
import android.content.Context;
import android.util.Log;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class p extends n {
    public static final boolean A = Log.isLoggable("COUIViewTouchAnimator", 3);

    public p(Context context, View view) {
        super(context);
        x xVar = new x(this, 1);
        c2.c cVar = new c2.c(this, 1);
        this.f10323h = view;
        if (view != null) {
            view.setOnTouchListener(cVar);
            view.addOnLayoutChangeListener(xVar);
        }
        a(new f2.b(this, 1));
    }
}
