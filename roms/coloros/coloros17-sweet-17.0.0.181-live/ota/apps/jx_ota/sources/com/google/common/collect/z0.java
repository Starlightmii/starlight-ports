package com.google.common.collect;

import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z0 implements BiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6555a;

    public /* synthetic */ z0(int i9) {
        this.f6555a = i9;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        switch (this.f6555a) {
            case 0:
                ((a3) obj).d(obj2);
                break;
            case 1:
                ((u3) obj).a(obj2);
                break;
            case 2:
                t3 t3Var = (t3) obj;
                Range range = (Range) obj2;
                t3Var.getClass();
                com.google.common.base.y.i(!range.isEmpty(), "range must not be empty, but was %s", range);
                t3Var.f6497a.add(range);
                break;
            default:
                ((a4) obj).j(obj2);
                break;
        }
    }
}
