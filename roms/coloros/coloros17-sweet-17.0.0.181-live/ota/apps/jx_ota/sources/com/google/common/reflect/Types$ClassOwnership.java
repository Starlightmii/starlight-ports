package com.google.common.reflect;

import java.lang.reflect.ParameterizedType;
import java.util.Objects;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'OWNED_BY_ENCLOSING_CLASS' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
abstract class Types$ClassOwnership {
    static final Types$ClassOwnership JVM_BEHAVIOR;
    public static final Types$ClassOwnership LOCAL_CLASS_HAS_NO_OWNER;
    public static final Types$ClassOwnership OWNED_BY_ENCLOSING_CLASS;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Types$ClassOwnership[] f6692a;

    static {
        int i9 = 0;
        Types$ClassOwnership types$ClassOwnership = new Types$ClassOwnership("OWNED_BY_ENCLOSING_CLASS", i9) { // from class: com.google.common.reflect.Types$ClassOwnership.1
            @Override // com.google.common.reflect.Types$ClassOwnership
            public Class<?> getOwnerType(Class<?> cls) {
                return cls.getEnclosingClass();
            }
        };
        OWNED_BY_ENCLOSING_CLASS = types$ClassOwnership;
        Types$ClassOwnership types$ClassOwnership2 = new Types$ClassOwnership("LOCAL_CLASS_HAS_NO_OWNER", 1) { // from class: com.google.common.reflect.Types$ClassOwnership.2
            @Override // com.google.common.reflect.Types$ClassOwnership
            public Class<?> getOwnerType(Class<?> cls) {
                if (cls.isLocalClass()) {
                    return null;
                }
                return cls.getEnclosingClass();
            }
        };
        LOCAL_CLASS_HAS_NO_OWNER = types$ClassOwnership2;
        f6692a = new Types$ClassOwnership[]{types$ClassOwnership, types$ClassOwnership2};
        ParameterizedType parameterizedType = (ParameterizedType) s.class.getGenericSuperclass();
        Objects.requireNonNull(parameterizedType);
        Types$ClassOwnership[] types$ClassOwnershipArrValues = values();
        int length = types$ClassOwnershipArrValues.length;
        while (i9 < length) {
            Types$ClassOwnership types$ClassOwnership3 = types$ClassOwnershipArrValues[i9];
            if (types$ClassOwnership3.getOwnerType(s.class) == parameterizedType.getOwnerType()) {
                JVM_BEHAVIOR = types$ClassOwnership3;
                return;
            }
            i9++;
        }
        throw new AssertionError();
    }

    public Types$ClassOwnership(String str, int i9, r rVar) {
        super(str, i9);
    }

    public static Types$ClassOwnership valueOf(String str) {
        return (Types$ClassOwnership) Enum.valueOf(Types$ClassOwnership.class, str);
    }

    public static Types$ClassOwnership[] values() {
        return (Types$ClassOwnership[]) f6692a.clone();
    }

    public abstract Class<?> getOwnerType(Class<?> cls);
}
