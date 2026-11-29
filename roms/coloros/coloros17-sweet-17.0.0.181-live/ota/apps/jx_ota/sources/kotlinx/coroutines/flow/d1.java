package kotlinx.coroutines.flow;

import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes2.dex */
public final class d1 implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f11072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.y f11073b;

    public d1(Ref$ObjectRef ref$ObjectRef, kotlinx.coroutines.y yVar) {
        this.f11072a = ref$ObjectRef;
        this.f11073b = yVar;
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object emit(Object obj, kotlin.coroutines.c cVar) {
        c2 c2Var = (c2) this.f11072a.element;
        if (c2Var != null) {
            ((p2) c2Var).i(obj);
            return kotlin.n.f10928a;
        }
        kotlinx.coroutines.a0.k(this.f11073b.g());
        throw null;
    }
}
