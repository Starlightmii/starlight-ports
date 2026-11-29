package org.apache.commons.lang3;

import java.util.function.BiPredicate;
import org.apache.commons.lang3.function.Failable;
import org.apache.commons.lang3.function.FailableBiPredicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements BiPredicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7942b;

    public /* synthetic */ k(int i7, Object obj) {
        this.f7941a = i7;
        this.f7942b = obj;
    }

    @Override // java.util.function.BiPredicate
    public final boolean test(Object obj, Object obj2) {
        int i7 = this.f7941a;
        Object obj3 = this.f7942b;
        switch (i7) {
            case 0:
                return Functions.test((Functions.FailableBiPredicate) obj3, obj, obj2);
            default:
                return Failable.test((FailableBiPredicate) obj3, obj, obj2);
        }
    }
}
