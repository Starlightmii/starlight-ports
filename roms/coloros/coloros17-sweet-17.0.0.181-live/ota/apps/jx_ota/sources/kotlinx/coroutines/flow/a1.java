package kotlinx.coroutines.flow;

import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes2.dex */
public final class a1 implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f11064a;

    public a1(Ref$ObjectRef ref$ObjectRef) {
        this.f11064a = ref$ObjectRef;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.flow.g
    public final Object emit(Object obj, kotlin.coroutines.c cVar) {
        Ref$ObjectRef ref$ObjectRef = this.f11064a;
        if (ref$ObjectRef.element != kotlinx.coroutines.flow.internal.b.f11092b) {
            throw new IllegalArgumentException("Flow has more than one element");
        }
        ref$ObjectRef.element = obj;
        return kotlin.n.f10928a;
    }
}
