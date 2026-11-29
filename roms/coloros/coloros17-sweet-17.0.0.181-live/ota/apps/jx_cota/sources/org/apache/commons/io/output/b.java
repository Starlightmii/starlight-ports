package org.apache.commons.io.output;

import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOTriFunction;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements IOFunction, IOTriFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Appendable f7827b;

    public /* synthetic */ b(Appendable appendable, int i7) {
        this.f7826a = i7;
        this.f7827b = appendable;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public Object apply(Object obj) {
        switch (this.f7826a) {
            case 0:
                return this.f7827b.append(((Character) obj).charValue());
            default:
                return this.f7827b.append((CharSequence) obj);
        }
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public Object apply(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Integer) obj2).intValue();
        int iIntValue2 = ((Integer) obj3).intValue();
        return this.f7827b.append((CharSequence) obj, iIntValue, iIntValue2);
    }
}
