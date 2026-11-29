package com.google.common.collect;

import java.util.ArrayList;
import java.util.function.BinaryOperator;

/* JADX INFO: loaded from: classes.dex */
public final class r8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f6481a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashBasedTable f6482b = HashBasedTable.create();

    public final void a(Object obj, Object obj2, Object obj3, BinaryOperator binaryOperator) {
        HashBasedTable hashBasedTable = this.f6482b;
        s8 s8Var = (s8) hashBasedTable.get(obj, obj2);
        if (s8Var == null) {
            s8 s8Var2 = new s8(obj, obj2, obj3);
            this.f6481a.add(s8Var2);
            hashBasedTable.put(obj, obj2, s8Var2);
        } else {
            com.google.common.base.y.l(obj3, "value");
            Object objApply = binaryOperator.apply(s8Var.c, obj3);
            com.google.common.base.y.l(objApply, "mergeFunction.apply");
            s8Var.c = objApply;
        }
    }
}
