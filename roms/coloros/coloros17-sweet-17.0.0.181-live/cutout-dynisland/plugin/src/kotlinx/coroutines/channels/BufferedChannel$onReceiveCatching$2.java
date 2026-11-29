package kotlinx.coroutines.channels;

import com.oplus.systemui.plugins.r8.AbstractC0474q3;
import com.oplus.systemui.plugins.r8.C0226h6;
import com.oplus.systemui.plugins.r8.C0281j6;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class BufferedChannel$onReceiveCatching$2 extends FunctionReferenceImpl implements Function3<a, Object, Object, Object> {
    public static final BufferedChannel$onReceiveCatching$2 b = new BufferedChannel$onReceiveCatching$2();

    public BufferedChannel$onReceiveCatching$2() {
        super(3, a.class, "processResultSelectReceiveCatching", "processResultSelectReceiveCatching(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(a aVar, Object obj, Object obj2) {
        a aVar2 = aVar;
        AtomicLongFieldUpdater atomicLongFieldUpdater = a.d;
        aVar2.getClass();
        if (obj2 == AbstractC0474q3.l) {
            obj2 = new C0226h6(aVar2.r());
        }
        return new C0281j6(obj2);
    }
}
