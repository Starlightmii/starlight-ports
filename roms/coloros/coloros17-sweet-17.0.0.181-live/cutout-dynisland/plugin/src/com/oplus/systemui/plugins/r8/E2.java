package com.oplus.systemui.plugins.r8;

import java.util.Iterator;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class E2 implements InterfaceC0464pl {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ E2(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object, kotlin.coroutines.jvm.internal.RestrictedSuspendLambda, kotlin.jvm.functions.Function2] */
    @Override // com.oplus.systemui.plugins.r8.InterfaceC0464pl
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return ArrayIteratorKt.iterator((Object[]) this.b);
            case 1:
                return ((Iterable) this.b).iterator();
            case 2:
                ?? block = (RestrictedSuspendLambda) this.b;
                Intrinsics.checkNotNullParameter(block, "block");
                C0492ql c0492ql = new C0492ql();
                c0492ql.e = IntrinsicsKt.createCoroutineUnintercepted(block, c0492ql, c0492ql);
                return c0492ql;
            default:
                return (Iterator) this.b;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public E2(Function2 function2) {
        this.a = 2;
        this.b = (RestrictedSuspendLambda) function2;
    }
}
