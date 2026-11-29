package kotlinx.coroutines.channels;

import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class BufferedChannel$bindCancellationFun$2 extends FunctionReferenceImpl implements sf.d {
    public BufferedChannel$bindCancellationFun$2(Object obj) {
        super(3, obj, e.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
    }

    @Override // sf.d
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws IllegalAccessException, InvocationTargetException {
        invoke((Throwable) obj, obj2, (kotlin.coroutines.i) obj3);
        return kotlin.n.f10928a;
    }

    public final void invoke(Throwable th, Object obj, kotlin.coroutines.i iVar) throws IllegalAccessException, InvocationTargetException {
        sf.b bVar = ((e) this.receiver).f11026b;
        kotlin.jvm.internal.j.d(bVar);
        kotlinx.coroutines.internal.a.a(bVar, obj, iVar);
    }
}
