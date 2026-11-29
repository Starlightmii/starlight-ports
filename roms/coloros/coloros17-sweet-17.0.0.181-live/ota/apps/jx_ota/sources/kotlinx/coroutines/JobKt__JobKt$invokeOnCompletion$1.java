package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class JobKt__JobKt$invokeOnCompletion$1 extends FunctionReferenceImpl implements sf.b {
    public JobKt__JobKt$invokeOnCompletion$1(Object obj) {
        super(1, obj, y0.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0);
    }

    @Override // sf.b
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return kotlin.n.f10928a;
    }

    public final void invoke(Throwable th) {
        ((y0) this.receiver).k(th);
    }
}
