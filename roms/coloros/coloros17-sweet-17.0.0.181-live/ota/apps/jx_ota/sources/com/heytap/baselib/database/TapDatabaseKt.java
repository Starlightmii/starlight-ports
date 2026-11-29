package com.heytap.baselib.database;

import j0.a;
import k0.b;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lj0/a;", "Lkotlin/n;", "endTransactionSafety", "(Lj0/a;)V", "TapDatabase"}, k = 2, mv = {1, 4, 0})
public final class TapDatabaseKt {
    public static final void endTransactionSafety(a endTransactionSafety) {
        j.h(endTransactionSafety, "$this$endTransactionSafety");
        try {
            if (((b) endTransactionSafety).f10581a.inTransaction()) {
                ((b) endTransactionSafety).f10581a.endTransaction();
            }
        } catch (Throwable unused) {
        }
    }
}
