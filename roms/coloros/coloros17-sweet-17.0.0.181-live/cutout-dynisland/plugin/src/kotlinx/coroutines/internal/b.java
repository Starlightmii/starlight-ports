package kotlinx.coroutines.internal;

import com.oplus.systemui.plugins.r8.Bn;
import com.oplus.systemui.plugins.r8.C0248i0;
import com.oplus.systemui.plugins.r8.InterfaceC0717yn;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final C0248i0 a = new C0248i0(12, "NO_THREAD_ELEMENTS");
    public static final Function2 b = new Function2<Object, CoroutineContext.Element, Object>() { // from class: kotlinx.coroutines.internal.ThreadContextKt$countAll$1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, CoroutineContext.Element element) {
            CoroutineContext.Element element2 = element;
            if (!(element2 instanceof InterfaceC0717yn)) {
                return obj;
            }
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            int iIntValue = num != null ? num.intValue() : 1;
            return iIntValue == 0 ? element2 : Integer.valueOf(iIntValue + 1);
        }
    };
    public static final Function2 c = new Function2<InterfaceC0717yn, CoroutineContext.Element, InterfaceC0717yn>() { // from class: kotlinx.coroutines.internal.ThreadContextKt$findOne$1
        @Override // kotlin.jvm.functions.Function2
        public final InterfaceC0717yn invoke(InterfaceC0717yn interfaceC0717yn, CoroutineContext.Element element) {
            InterfaceC0717yn interfaceC0717yn2 = interfaceC0717yn;
            CoroutineContext.Element element2 = element;
            if (interfaceC0717yn2 != null) {
                return interfaceC0717yn2;
            }
            if (element2 instanceof InterfaceC0717yn) {
                return (InterfaceC0717yn) element2;
            }
            return null;
        }
    };
    public static final Function2 d = new Function2<Bn, CoroutineContext.Element, Bn>() { // from class: kotlinx.coroutines.internal.ThreadContextKt$updateState$1
        @Override // kotlin.jvm.functions.Function2
        public final Bn invoke(Bn bn, CoroutineContext.Element element) {
            return bn;
        }
    };

    public static final void a(CoroutineContext coroutineContext, Object obj) {
        if (obj == a) {
            return;
        }
        if (!(obj instanceof Bn)) {
            Object objFold = coroutineContext.fold(null, c);
            Intrinsics.checkNotNull(objFold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            com.heytap.log.a.s(objFold);
            throw null;
        }
        Bn bn = (Bn) obj;
        InterfaceC0717yn[] interfaceC0717ynArr = bn.c;
        int length = interfaceC0717ynArr.length - 1;
        if (length < 0) {
            return;
        }
        InterfaceC0717yn interfaceC0717yn = interfaceC0717ynArr[length];
        Intrinsics.checkNotNull(null);
        Object obj2 = bn.b[length];
        throw null;
    }

    public static final Object b(CoroutineContext coroutineContext) {
        Object objFold = coroutineContext.fold(0, b);
        Intrinsics.checkNotNull(objFold);
        return objFold;
    }

    public static final Object c(CoroutineContext coroutineContext, Object obj) {
        if (obj == null) {
            obj = b(coroutineContext);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return coroutineContext.fold(new Bn(((Number) obj).intValue(), coroutineContext), d);
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        com.heytap.log.a.s(obj);
        throw null;
    }
}
