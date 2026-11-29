package org.apache.commons.lang3;

import java.lang.annotation.Annotation;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12349a;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f12349a) {
            case 0:
                return Annotation.class.isAssignableFrom((Class) obj);
            default:
                return e.a(null, obj);
        }
    }
}
