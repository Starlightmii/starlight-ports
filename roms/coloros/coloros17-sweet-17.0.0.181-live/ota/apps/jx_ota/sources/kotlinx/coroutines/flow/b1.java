package kotlinx.coroutines.flow;

import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: loaded from: classes2.dex */
public final class b1 implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f11067a;

    public b1(Ref$ObjectRef ref$ObjectRef) {
        this.f11067a = ref$ObjectRef;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.google.gson.internal.b] */
    @Override // kotlinx.coroutines.flow.g
    public final Object emit(Object obj, kotlin.coroutines.c cVar) {
        Ref$ObjectRef ref$ObjectRef = this.f11067a;
        T t4 = ref$ObjectRef.element;
        ?? r1 = kotlinx.coroutines.flow.internal.b.f11092b;
        if (t4 == r1) {
            ref$ObjectRef.element = obj;
            return kotlin.n.f10928a;
        }
        ref$ObjectRef.element = r1;
        throw new AbortFlowException(this);
    }
}
