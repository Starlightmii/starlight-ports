package xf;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;
import kotlin.Result;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {
    private static volatile Choreographer choreographer;

    static {
        Object objM48constructorimpl;
        try {
            objM48constructorimpl = Result.m48constructorimpl(new d(a(Looper.getMainLooper())));
        } catch (Throwable th) {
            objM48constructorimpl = Result.m48constructorimpl(kotlin.d.a(th));
        }
        if (Result.m53isFailureimpl(objM48constructorimpl)) {
            objM48constructorimpl = null;
        }
    }

    public static final Handler a(Looper looper) throws IllegalAccessException, InvocationTargetException {
        Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
        j.e(objInvoke, "null cannot be cast to non-null type android.os.Handler");
        return (Handler) objInvoke;
    }
}
