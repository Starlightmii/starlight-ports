package androidx.constraintlayout.motion.widget;

import android.util.Log;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class m0 extends n0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1027g;

    @Override // androidx.constraintlayout.motion.widget.n0
    public final boolean b(float f3, long j2, View view, w wVar) {
        Method method;
        if (view instanceof MotionLayout) {
            ((MotionLayout) view).setProgress(a(f3, j2, view, wVar));
        } else {
            if (this.f1027g) {
                return false;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f1027g = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(a(f3, j2, view, wVar)));
                } catch (IllegalAccessException e3) {
                    Log.e("SplineSet", "unable to setProgress", e3);
                } catch (InvocationTargetException e10) {
                    Log.e("SplineSet", "unable to setProgress", e10);
                }
            }
        }
        return this.d;
    }
}
