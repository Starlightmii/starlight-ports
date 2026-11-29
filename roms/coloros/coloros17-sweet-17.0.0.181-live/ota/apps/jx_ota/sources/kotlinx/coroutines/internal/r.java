package kotlinx.coroutines.internal;

import kotlin.Result;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f11180a = 0;

    static {
        Object objM48constructorimpl;
        Object objM48constructorimpl2;
        Exception exc = new Exception();
        String simpleName = a.a.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            objM48constructorimpl = Result.m48constructorimpl(BaseContinuationImpl.class.getCanonicalName());
        } catch (Throwable th) {
            objM48constructorimpl = Result.m48constructorimpl(kotlin.d.a(th));
        }
        if (Result.m51exceptionOrNullimpl(objM48constructorimpl) != null) {
            objM48constructorimpl = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        try {
            objM48constructorimpl2 = Result.m48constructorimpl(r.class.getCanonicalName());
        } catch (Throwable th2) {
            objM48constructorimpl2 = Result.m48constructorimpl(kotlin.d.a(th2));
        }
        if (Result.m51exceptionOrNullimpl(objM48constructorimpl2) != null) {
            objM48constructorimpl2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
    }
}
