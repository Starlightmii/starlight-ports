package org.apache.commons.lang3;

import java.lang.annotation.Annotation;
import java.util.Objects;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7844a;

    public /* synthetic */ a(int i7) {
        this.f7844a = i7;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f7844a) {
            case 0:
                return Annotation.class.isAssignableFrom((Class) obj);
            case 1:
                return StringUtils.isEmpty((String) obj);
            case 2:
                return Objects.nonNull(obj);
            case 3:
                return Objects.isNull(obj);
            default:
                return ThreadUtils.lambda$static$0(obj);
        }
    }
}
