package kotlinx.coroutines.flow;

import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.r8.X8;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class e {
    public static final Function1 a = new Function1<Object, Object>() { // from class: kotlinx.coroutines.flow.FlowKt__DistinctKt$defaultKeySelector$1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return obj;
        }
    };
    public static final Function2 b = new Function2<Object, Object, Boolean>() { // from class: kotlinx.coroutines.flow.FlowKt__DistinctKt$defaultAreEquivalent$1
        @Override // kotlin.jvm.functions.Function2
        public final Boolean invoke(Object obj, Object obj2) {
            return Boolean.valueOf(Intrinsics.areEqual(obj, obj2));
        }
    };

    public static final X8 a(Qa qa, Function1 function1, Function2 function2) {
        if (qa instanceof X8) {
            X8 x8 = (X8) qa;
            if (x8.c == function1 && x8.d == function2) {
                return (X8) qa;
            }
        }
        return new X8(qa, function1, function2);
    }
}
