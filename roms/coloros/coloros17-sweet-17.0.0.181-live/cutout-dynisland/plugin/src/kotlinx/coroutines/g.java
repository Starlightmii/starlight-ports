package kotlinx.coroutines;

import com.oplus.systemui.plugins.r8.En;
import com.oplus.systemui.plugins.r8.G8;
import com.oplus.systemui.plugins.r8.V6;
import com.oplus.systemui.plugins.r8.W8;
import com.oplus.systemui.plugins.r8.fr;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static final Object a(En en, Function2 function2) throws Throwable {
        Object v6;
        Object objF;
        en.D(false, true, new W8(0, G8.b(en.e.getContext()).m(en.f, en, en.d)));
        try {
            v6 = ((Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2)).invoke(en, en);
        } catch (Throwable th) {
            v6 = new V6(th, false);
        }
        if (v6 != IntrinsicsKt.getCOROUTINE_SUSPENDED() && (objF = en.F(v6)) != fr.j) {
            if (objF instanceof V6) {
                Throwable th2 = ((V6) objF).a;
                if (!(th2 instanceof TimeoutCancellationException) || ((TimeoutCancellationException) th2).b != en) {
                    throw th2;
                }
                if (v6 instanceof V6) {
                    throw ((V6) v6).a;
                }
            } else {
                v6 = fr.P(objF);
            }
            return v6;
        }
        return IntrinsicsKt.getCOROUTINE_SUSPENDED();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.oplus.systemui.plugins.r8.En] */
    public static final Object b(long j, Function2 function2, ContinuationImpl continuationImpl) throws Throwable {
        TimeoutKt$withTimeoutOrNull$1 timeoutKt$withTimeoutOrNull$1;
        Ref.ObjectRef objectRef;
        if (continuationImpl instanceof TimeoutKt$withTimeoutOrNull$1) {
            timeoutKt$withTimeoutOrNull$1 = (TimeoutKt$withTimeoutOrNull$1) continuationImpl;
            int i = timeoutKt$withTimeoutOrNull$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                timeoutKt$withTimeoutOrNull$1.label = i - Integer.MIN_VALUE;
            } else {
                timeoutKt$withTimeoutOrNull$1 = new TimeoutKt$withTimeoutOrNull$1(continuationImpl);
            }
        } else {
            timeoutKt$withTimeoutOrNull$1 = new TimeoutKt$withTimeoutOrNull$1(continuationImpl);
        }
        Object obj = timeoutKt$withTimeoutOrNull$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = timeoutKt$withTimeoutOrNull$1.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            if (j <= 0) {
                return null;
            }
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            try {
                timeoutKt$withTimeoutOrNull$1.L$0 = function2;
                timeoutKt$withTimeoutOrNull$1.L$1 = objectRef2;
                timeoutKt$withTimeoutOrNull$1.J$0 = j;
                timeoutKt$withTimeoutOrNull$1.label = 1;
                ?? en = new En(j, timeoutKt$withTimeoutOrNull$1);
                objectRef2.element = en;
                Object objA = a(en, function2);
                if (objA == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(timeoutKt$withTimeoutOrNull$1);
                }
                return objA == coroutine_suspended ? coroutine_suspended : objA;
            } catch (TimeoutCancellationException e) {
                e = e;
                objectRef = objectRef2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) timeoutKt$withTimeoutOrNull$1.L$1;
            try {
                kotlin.b.b(obj);
                return obj;
            } catch (TimeoutCancellationException e2) {
                e = e2;
            }
        }
        if (e.b == objectRef.element) {
            return null;
        }
        throw e;
    }
}
