package androidx.constraintlayout.motion.widget;

import android.util.Log;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends i0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1014f;

    @Override // androidx.constraintlayout.motion.widget.i0
    public final void c(View view, float f3) {
        Method method;
        if (view instanceof MotionLayout) {
            ((MotionLayout) view).setProgress(a(f3));
            return;
        }
        if (this.f1014f) {
            return;
        }
        try {
            method = view.getClass().getMethod("setProgress", Float.TYPE);
        } catch (NoSuchMethodException unused) {
            this.f1014f = true;
            method = null;
        }
        if (method != null) {
            try {
                method.invoke(view, Float.valueOf(a(f3)));
            } catch (IllegalAccessException e3) {
                Log.e("SplineSet", "unable to setProgress", e3);
            } catch (InvocationTargetException e10) {
                Log.e("SplineSet", "unable to setProgress", e10);
            }
        }
    }
}
