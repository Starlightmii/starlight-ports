package org.apache.commons.lang3;

import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7845a;

    public /* synthetic */ b(int i7) {
        this.f7845a = i7;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f7845a) {
            case 0:
                return AnnotationUtils.AnonymousClass1.lambda$getShortClassName$0((Class) obj);
            case 1:
                return (String) ((Map.Entry) obj).getValue();
            case 2:
                return (String) ((Map.Entry) obj).getKey();
            case 3:
                return ClassUtils.lambda$convertClassesToClassNames$2((Class) obj);
            case 4:
                return ((Enum) obj).name();
            case 5:
                return ObjectUtils.lambda$getFirstNonNull$0((Supplier) obj);
            case 6:
                return StringUtils.toStringOrEmpty(obj);
            case 7:
                return ((ThreadGroup) obj).getName();
            default:
                return ((Thread) obj).getName();
        }
    }
}
