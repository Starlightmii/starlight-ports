package com.google.common.collect;

import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.ToIntFunction;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d1 implements BiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function f6303b;
    public final /* synthetic */ ToIntFunction c;

    public /* synthetic */ d1(Function function, ToIntFunction toIntFunction, int i9) {
        this.f6302a = i9;
        this.f6303b = function;
        this.c = toIntFunction;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        ToIntFunction toIntFunction = this.c;
        Function function = this.f6303b;
        a7 a7Var = (a7) obj;
        switch (this.f6302a) {
            case 0:
                Object objApply = function.apply(obj2);
                objApply.getClass();
                a7Var.add(objApply, toIntFunction.applyAsInt(obj2));
                break;
            default:
                int i9 = ImmutableSortedMultiset.f6218e;
                Object objApply2 = function.apply(obj2);
                objApply2.getClass();
                a7Var.add(objApply2, toIntFunction.applyAsInt(obj2));
                break;
        }
    }
}
