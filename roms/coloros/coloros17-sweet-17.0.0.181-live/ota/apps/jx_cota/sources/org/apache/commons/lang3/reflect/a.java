package org.apache.commons.lang3.reflect;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Class f7956b;

    public /* synthetic */ a(int i7, Class cls) {
        this.f7955a = i7;
        this.f7956b = cls;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i7 = this.f7955a;
        Class cls = this.f7956b;
        switch (i7) {
            case 0:
                return FieldUtils.lambda$getFieldsListWithAnnotation$0(cls, (Field) obj);
            case 1:
                return MethodUtils.lambda$getMethodsListWithAnnotation$6(cls, (Method) obj);
            default:
                return cls.isInstance(obj);
        }
    }
}
