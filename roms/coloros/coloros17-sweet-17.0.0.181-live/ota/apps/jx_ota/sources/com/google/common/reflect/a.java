package com.google.common.reflect;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Executable;
import java.lang.reflect.Member;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements AnnotatedElement, Member {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executable f6694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Member f6695b;

    static {
        try {
            Class.forName("java.lang.reflect.AnnotatedType");
        } catch (ClassNotFoundException unused) {
        }
    }

    public a(Executable executable) {
        executable.getClass();
        this.f6694a = executable;
        this.f6695b = executable;
    }

    public abstract TypeToken a();

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return a().equals(aVar.a()) && this.f6695b.equals(aVar.f6695b);
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation getAnnotation(Class cls) {
        return this.f6694a.getAnnotation(cls);
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation[] getAnnotations() {
        return this.f6694a.getAnnotations();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation[] getDeclaredAnnotations() {
        return this.f6694a.getDeclaredAnnotations();
    }

    @Override // java.lang.reflect.Member
    public final Class getDeclaringClass() {
        return this.f6695b.getDeclaringClass();
    }

    @Override // java.lang.reflect.Member
    public final int getModifiers() {
        return this.f6695b.getModifiers();
    }

    @Override // java.lang.reflect.Member
    public final String getName() {
        return this.f6695b.getName();
    }

    public final int hashCode() {
        return this.f6695b.hashCode();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final boolean isAnnotationPresent(Class cls) {
        return this.f6694a.isAnnotationPresent(cls);
    }

    @Override // java.lang.reflect.Member
    public final boolean isSynthetic() {
        return this.f6695b.isSynthetic();
    }
}
