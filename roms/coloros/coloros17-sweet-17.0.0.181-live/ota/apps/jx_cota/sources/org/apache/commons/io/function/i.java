package org.apache.commons.io.function;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IOComparator f7750b;

    public /* synthetic */ i(IOComparator iOComparator, int i7) {
        this.f7749a = i7;
        this.f7750b = iOComparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i7 = this.f7749a;
        IOComparator iOComparator = this.f7750b;
        switch (i7) {
            case 0:
                return iOComparator.lambda$asComparator$0(obj, obj2);
            case 1:
                return Erase.compare(iOComparator, obj, obj2);
            case 2:
                return Erase.compare(iOComparator, obj, obj2);
            default:
                return Erase.compare(iOComparator, obj, obj2);
        }
    }
}
