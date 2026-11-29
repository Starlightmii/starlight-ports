package org.apache.commons.lang3;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7846a;

    public /* synthetic */ c(int i7) {
        this.f7846a = i7;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f7846a) {
            case 0:
                return ((Comparable) obj).compareTo((Comparable) obj2);
            case 1:
                return ClassUtils.lambda$static$0((Class) obj, (Class) obj2);
            default:
                return ((String) obj).compareTo((String) obj2);
        }
    }
}
