package com.oplus.systemui.plugins.r8;

import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class U6 {
    public final Object a;
    public final A5 b;
    public final Function1 c;
    public final Object d;
    public final Throwable e;

    public U6(Object obj, A5 a5, Function1 function1, Object obj2, Throwable th) {
        this.a = obj;
        this.b = a5;
        this.c = function1;
        this.d = obj2;
        this.e = th;
    }

    public static U6 a(U6 u6, A5 a5, CancellationException cancellationException, int i) {
        Object obj = u6.a;
        if ((i & 2) != 0) {
            a5 = u6.b;
        }
        A5 a6 = a5;
        Function1 function1 = u6.c;
        Object obj2 = u6.d;
        Throwable th = cancellationException;
        if ((i & 16) != 0) {
            th = u6.e;
        }
        u6.getClass();
        return new U6(obj, a6, function1, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U6)) {
            return false;
        }
        U6 u6 = (U6) obj;
        return Intrinsics.areEqual(this.a, u6.a) && Intrinsics.areEqual(this.b, u6.b) && Intrinsics.areEqual(this.c, u6.c) && Intrinsics.areEqual(this.d, u6.d) && Intrinsics.areEqual(this.e, u6.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        A5 a5 = this.b;
        int iHashCode2 = (iHashCode + (a5 == null ? 0 : a5.hashCode())) * 31;
        Function1 function1 = this.c;
        int iHashCode3 = (iHashCode2 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public /* synthetic */ U6(Object obj, A5 a5, Function1 function1, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : a5, (i & 4) != 0 ? null : function1, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }
}
