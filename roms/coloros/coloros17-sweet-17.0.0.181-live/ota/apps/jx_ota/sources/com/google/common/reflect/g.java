package com.google.common.reflect;

import java.lang.reflect.TypeVariable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TypeVariable f6696a;

    public g(TypeVariable typeVariable) {
        typeVariable.getClass();
        this.f6696a = typeVariable;
    }

    public final boolean a(TypeVariable typeVariable) {
        TypeVariable typeVariable2 = this.f6696a;
        return typeVariable2.getGenericDeclaration().equals(typeVariable.getGenericDeclaration()) && typeVariable2.getName().equals(typeVariable.getName());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return a(((g) obj).f6696a);
        }
        return false;
    }

    public final int hashCode() {
        TypeVariable typeVariable = this.f6696a;
        return Objects.hash(typeVariable.getGenericDeclaration(), typeVariable.getName());
    }

    public final String toString() {
        return this.f6696a.toString();
    }
}
