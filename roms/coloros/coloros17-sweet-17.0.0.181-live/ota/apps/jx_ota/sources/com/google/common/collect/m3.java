package com.google.common.collect;

import java.util.function.ToIntFunction;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m3 implements ToIntFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6424a;

    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        switch (this.f6424a) {
            case 0:
                int i9 = ImmutableMultiset.d;
                break;
            default:
                int i10 = ImmutableSortedMultiset.f6218e;
                break;
        }
        return 1;
    }
}
