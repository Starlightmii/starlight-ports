package com.google.common.reflect;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class l extends a {
    public final Constructor c;
    public final /* synthetic */ TypeToken d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(TypeToken typeToken, Constructor constructor) {
        super(constructor);
        this.d = typeToken;
        this.c = constructor;
    }

    @Override // com.google.common.reflect.a
    public final TypeToken a() {
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x002f  */
    public final String toString() {
        boolean z10;
        StringBuilder sb2 = new StringBuilder();
        TypeToken typeToken = this.d;
        sb2.append(typeToken);
        sb2.append("(");
        com.google.common.base.s sVar = new com.google.common.base.s(", ");
        j jVarD = typeToken.d();
        Constructor constructor = this.c;
        Type[] genericParameterTypes = constructor.getGenericParameterTypes();
        if (genericParameterTypes.length > 0) {
            Class declaringClass = constructor.getDeclaringClass();
            if (declaringClass.getEnclosingConstructor() == null) {
                Method enclosingMethod = declaringClass.getEnclosingMethod();
                if (enclosingMethod != null) {
                    z10 = !Modifier.isStatic(enclosingMethod.getModifiers());
                } else if (declaringClass.getEnclosingClass() == null || Modifier.isStatic(declaringClass.getModifiers())) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            if (z10) {
                Class<?>[] parameterTypes = constructor.getParameterTypes();
                if (genericParameterTypes.length == parameterTypes.length && parameterTypes[0] == this.f6695b.getDeclaringClass().getEnclosingClass()) {
                    genericParameterTypes = (Type[]) Arrays.copyOfRange(genericParameterTypes, 1, genericParameterTypes.length);
                }
            }
        }
        jVarD.getClass();
        for (int i9 = 0; i9 < genericParameterTypes.length; i9++) {
            genericParameterTypes[i9] = jVarD.b(genericParameterTypes[i9]);
        }
        Iterator it = Arrays.asList(genericParameterTypes).iterator();
        StringBuilder sb3 = new StringBuilder();
        sVar.a(sb3, it);
        sb2.append(sb3.toString());
        sb2.append(")");
        return sb2.toString();
    }
}
