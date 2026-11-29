package com.google.common.reflect;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.a3;
import com.google.common.collect.b2;
import com.google.common.collect.c4;
import com.google.common.collect.e3;
import com.google.common.collect.h9;
import com.google.common.collect.k2;
import com.google.common.collect.u3;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class TypeToken<T> extends b implements Serializable {
    private static final long serialVersionUID = 3637540370352322684L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient j f6686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient j f6687b;
    private final Type runtimeType;

    public static final class SimpleTypeToken<T> extends TypeToken<T> {
        private static final long serialVersionUID = 0;

        public SimpleTypeToken(Type type) {
            super(type, null);
        }
    }

    public enum TypeFilter implements com.google.common.base.w {
        IGNORE_TYPE_VARIABLE_OR_WILDCARD { // from class: com.google.common.reflect.TypeToken.TypeFilter.1
            @Override // com.google.common.reflect.TypeToken.TypeFilter, com.google.common.base.w
            public boolean apply(TypeToken<?> typeToken) {
                return ((((TypeToken) typeToken).runtimeType instanceof TypeVariable) || (((TypeToken) typeToken).runtimeType instanceof WildcardType)) ? false : true;
            }
        },
        INTERFACE_ONLY { // from class: com.google.common.reflect.TypeToken.TypeFilter.2
            @Override // com.google.common.reflect.TypeToken.TypeFilter, com.google.common.base.w
            public boolean apply(TypeToken<?> typeToken) {
                return typeToken.getRawType().isInterface();
            }
        };

        TypeFilter(k kVar) {
        }

        @Override // com.google.common.base.w
        public abstract /* synthetic */ boolean apply(Object obj);
    }

    public TypeToken() {
        Type typeCapture = capture();
        this.runtimeType = typeCapture;
        com.google.common.base.y.s(!(typeCapture instanceof TypeVariable), "Cannot construct a TypeToken for a type variable.\nYou probably meant to call new TypeToken<%s>(getClass()) that can resolve the type variable for you.\nIf you do need to create a TypeToken of a type variable, please use TypeToken.of() instead.", typeCapture);
    }

    public static ImmutableList a(Type[] typeArr) {
        a3 a3VarBuilder = ImmutableList.builder();
        for (Type type : typeArr) {
            TypeToken<?> typeTokenOf = of(type);
            if (typeTokenOf.getRawType().isInterface()) {
                a3VarBuilder.d(typeTokenOf);
            }
        }
        return a3VarBuilder.b();
    }

    public static j access$000(TypeToken typeToken) {
        j jVar = typeToken.f6687b;
        if (jVar != null) {
            return jVar;
        }
        Type type = typeToken.runtimeType;
        ImmutableMap immutableMapOf = ImmutableMap.of();
        type.getClass();
        e eVar = new e();
        eVar.r(type);
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) eVar.d);
        e3 e3VarBuilder = ImmutableMap.builder();
        e3VarBuilder.i(immutableMapOf);
        Iterator it = immutableMapCopyOf.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            g gVar = (g) entry.getKey();
            Type type2 = (Type) entry.getValue();
            gVar.getClass();
            com.google.common.base.y.i(!(type2 instanceof TypeVariable ? gVar.a((TypeVariable) type2) : false), "Type variable %s bound to itself", gVar);
            e3VarBuilder.g(gVar, type2);
        }
        j jVar2 = new j(new com.coui.appcompat.progressbar.o(e3VarBuilder.d(), 4));
        typeToken.f6687b = jVar2;
        return jVar2;
    }

    public static WildcardType b(TypeVariable typeVariable, WildcardType wildcardType) {
        boolean z10;
        Type[] bounds = typeVariable.getBounds();
        ArrayList arrayList = new ArrayList();
        for (Type type : wildcardType.getUpperBounds()) {
            int length = bounds.length;
            int i9 = 0;
            while (true) {
                z10 = true;
                if (i9 >= length) {
                    z10 = !true;
                    break;
                }
                if (of(bounds[i9]).isSubtypeOf(type)) {
                    break;
                }
                i9++;
            }
            if (!z10) {
                arrayList.add(c(type));
            }
        }
        return new Types$WildcardTypeImpl(wildcardType.getLowerBounds(), (Type[]) arrayList.toArray(new Type[0]));
    }

    public static Type c(Type type) {
        if (!(type instanceof ParameterizedType)) {
            return type instanceof GenericArrayType ? y.d(c(((GenericArrayType) type).getGenericComponentType())) : type;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        Class cls = (Class) parameterizedType.getRawType();
        TypeVariable<Class<T>>[] typeParameters = cls.getTypeParameters();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        for (int i9 = 0; i9 < actualTypeArguments.length; i9++) {
            TypeVariable<Class<T>> typeVariable = typeParameters[i9];
            Type type2 = actualTypeArguments[i9];
            actualTypeArguments[i9] = type2 instanceof WildcardType ? b(typeVariable, (WildcardType) type2) : c(type2);
        }
        return y.f(parameterizedType.getOwnerType(), cls, actualTypeArguments);
    }

    public static <T> TypeToken<T> of(Class<T> cls) {
        return new SimpleTypeToken(cls);
    }

    public static <T> TypeToken<? extends T> toGenericType(Class<T> cls) {
        if (cls.isArray()) {
            return (TypeToken<? extends T>) of(y.d(toGenericType(cls.getComponentType()).runtimeType));
        }
        TypeVariable<Class<T>>[] typeParameters = cls.getTypeParameters();
        Type type = (!cls.isMemberClass() || Modifier.isStatic(cls.getModifiers())) ? null : toGenericType(cls.getEnclosingClass()).runtimeType;
        return (typeParameters.length > 0 || !(type == null || type == cls.getEnclosingClass())) ? (TypeToken<? extends T>) of(y.f(type, cls, typeParameters)) : of((Class) cls);
    }

    public final a constructor(Constructor<?> constructor) {
        com.google.common.base.y.j(constructor.getDeclaringClass() == getRawType(), "%s not declared by %s", constructor, getRawType());
        return new l(this, constructor);
    }

    public final j d() {
        j jVar = this.f6686a;
        if (jVar != null) {
            return jVar;
        }
        Type typeA = i.f6697b.a(this.runtimeType);
        ImmutableMap immutableMapOf = ImmutableMap.of();
        typeA.getClass();
        e eVar = new e();
        eVar.r(typeA);
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) eVar.d);
        e3 e3VarBuilder = ImmutableMap.builder();
        e3VarBuilder.i(immutableMapOf);
        Iterator it = immutableMapCopyOf.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            g gVar = (g) entry.getKey();
            Type type = (Type) entry.getValue();
            gVar.getClass();
            com.google.common.base.y.i(!(type instanceof TypeVariable ? gVar.a((TypeVariable) type) : false), "Type variable %s bound to itself", gVar);
            e3VarBuilder.g(gVar, type);
        }
        j jVar2 = new j(new com.coui.appcompat.progressbar.o(e3VarBuilder.d(), 4));
        this.f6686a = jVar2;
        return jVar2;
    }

    public final ImmutableSet e() {
        u3 u3VarBuilder = ImmutableSet.builder();
        new e(u3VarBuilder, 2).r(this.runtimeType);
        return u3VarBuilder.b();
    }

    public boolean equals(Object obj) {
        if (obj instanceof TypeToken) {
            return this.runtimeType.equals(((TypeToken) obj).runtimeType);
        }
        return false;
    }

    public final TypeToken f(Class cls, Type[] typeArr) {
        for (Type type : typeArr) {
            TypeToken<?> typeTokenOf = of(type);
            if (typeTokenOf.isSubtypeOf(cls)) {
                return typeTokenOf.getSupertype(cls);
            }
        }
        throw new IllegalArgumentException(cls + " isn't a super type of " + this);
    }

    public final TypeToken g(Type type) {
        j jVar = this.f6687b;
        if (jVar == null) {
            Type type2 = this.runtimeType;
            ImmutableMap immutableMapOf = ImmutableMap.of();
            type2.getClass();
            e eVar = new e();
            eVar.r(type2);
            ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) eVar.d);
            e3 e3VarBuilder = ImmutableMap.builder();
            e3VarBuilder.i(immutableMapOf);
            Iterator it = immutableMapCopyOf.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                g gVar = (g) entry.getKey();
                Type type3 = (Type) entry.getValue();
                gVar.getClass();
                com.google.common.base.y.i(!(type3 instanceof TypeVariable ? gVar.a((TypeVariable) type3) : false), "Type variable %s bound to itself", gVar);
                e3VarBuilder.g(gVar, type3);
            }
            j jVar2 = new j(new com.coui.appcompat.progressbar.o(e3VarBuilder.d(), 4));
            this.f6687b = jVar2;
            jVar = jVar2;
        }
        TypeToken<?> typeTokenOf = of(jVar.b(type));
        typeTokenOf.f6687b = this.f6687b;
        typeTokenOf.f6686a = this.f6686a;
        return typeTokenOf;
    }

    public final TypeToken<?> getComponentType() {
        Type typeC = y.c(this.runtimeType);
        if (typeC == null) {
            return null;
        }
        return of(typeC);
    }

    public final ImmutableList<TypeToken<? super T>> getGenericInterfaces() {
        Type type = this.runtimeType;
        if (type instanceof TypeVariable) {
            return a(((TypeVariable) type).getBounds());
        }
        if (type instanceof WildcardType) {
            return a(((WildcardType) type).getUpperBounds());
        }
        a3 a3VarBuilder = ImmutableList.builder();
        for (Type type2 : getRawType().getGenericInterfaces()) {
            a3VarBuilder.d(g(type2));
        }
        return a3VarBuilder.b();
    }

    public final TypeToken<? super T> getGenericSuperclass() {
        Type type = this.runtimeType;
        if (type instanceof TypeVariable) {
            TypeToken<? super T> typeToken = (TypeToken<? super T>) of(((TypeVariable) type).getBounds()[0]);
            if (typeToken.getRawType().isInterface()) {
                return null;
            }
            return typeToken;
        }
        if (type instanceof WildcardType) {
            TypeToken<? super T> typeToken2 = (TypeToken<? super T>) of(((WildcardType) type).getUpperBounds()[0]);
            if (typeToken2.getRawType().isInterface()) {
                return null;
            }
            return typeToken2;
        }
        Type genericSuperclass = getRawType().getGenericSuperclass();
        if (genericSuperclass == null) {
            return null;
        }
        return g(genericSuperclass);
    }

    public final Class<? super T> getRawType() {
        Type type = this.runtimeType;
        if (type instanceof Class) {
            return (Class) type;
        }
        return type instanceof ParameterizedType ? (Class) ((ParameterizedType) type).getRawType() : (Class) e().iterator().next();
    }

    public final TypeToken<? extends T> getSubtype(Class<?> cls) {
        Type typeB;
        com.google.common.base.y.i(!(this.runtimeType instanceof TypeVariable), "Cannot get subtype of type variable <%s>", this);
        Type type = this.runtimeType;
        if (type instanceof WildcardType) {
            Type[] lowerBounds = ((WildcardType) type).getLowerBounds();
            if (lowerBounds.length > 0) {
                return (TypeToken<? extends T>) of(lowerBounds[0]).getSubtype(cls);
            }
            throw new IllegalArgumentException(cls + " isn't a subclass of " + this);
        }
        if (isArray()) {
            Class<?> componentType = cls.getComponentType();
            if (componentType != null) {
                TypeToken<?> componentType2 = getComponentType();
                Objects.requireNonNull(componentType2);
                return (TypeToken<? extends T>) of(Types$JavaVersion.JAVA7.newArrayType(componentType2.getSubtype(componentType).runtimeType));
            }
            throw new IllegalArgumentException(cls + " does not appear to be a subtype of " + this);
        }
        com.google.common.base.y.j(getRawType().isAssignableFrom(cls), "%s isn't a subclass of %s", cls, this);
        if (!(this.runtimeType instanceof Class) || (cls.getTypeParameters().length != 0 && getRawType().getTypeParameters().length == 0)) {
            typeB = cls;
            typeB = cls;
            TypeToken genericType = toGenericType(cls);
            Type type2 = genericType.getSupertype(getRawType()).runtimeType;
            ImmutableMap immutableMapOf = ImmutableMap.of();
            Type type3 = this.runtimeType;
            HashMap map = new HashMap();
            type2.getClass();
            type3.getClass();
            j.a(map, type2, type3);
            e3 e3VarBuilder = ImmutableMap.builder();
            e3VarBuilder.i(immutableMapOf);
            for (Map.Entry entry : map.entrySet()) {
                g gVar = (g) entry.getKey();
                Type type4 = (Type) entry.getValue();
                gVar.getClass();
                com.google.common.base.y.i(!(type4 instanceof TypeVariable ? gVar.a((TypeVariable) type4) : false), "Type variable %s bound to itself", gVar);
                e3VarBuilder.g(gVar, type4);
            }
            typeB = new j(new com.coui.appcompat.progressbar.o(e3VarBuilder.d(), 4)).b(genericType.runtimeType);
        }
        typeB = cls;
        typeB = cls;
        typeB = cls;
        TypeToken<? extends T> typeToken = (TypeToken<? extends T>) of(typeB);
        com.google.common.base.y.j(typeToken.isSubtypeOf((TypeToken<?>) this), "%s does not appear to be a subtype of %s", typeToken, this);
        return typeToken;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final TypeToken<? super T> getSupertype(Class<? super T> cls) {
        com.google.common.base.y.j(h(cls), "%s is not a super class of %s", cls, this);
        Type type = this.runtimeType;
        if (type instanceof TypeVariable) {
            return f(cls, ((TypeVariable) type).getBounds());
        }
        if (type instanceof WildcardType) {
            return f(cls, ((WildcardType) type).getUpperBounds());
        }
        if (!cls.isArray()) {
            return g(toGenericType(cls).runtimeType);
        }
        TypeToken<?> componentType = getComponentType();
        if (componentType != 0) {
            Class<?> componentType2 = cls.getComponentType();
            Objects.requireNonNull(componentType2);
            return (TypeToken<? super T>) of(Types$JavaVersion.JAVA7.newArrayType(componentType.getSupertype(componentType2).runtimeType));
        }
        throw new IllegalArgumentException(cls + " isn't a super type of " + this);
    }

    public final Type getType() {
        return this.runtimeType;
    }

    public final TypeToken<T>.TypeSet getTypes() {
        return new TypeSet();
    }

    public final boolean h(Class cls) {
        h9 it = e().iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom((Class) it.next())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.runtimeType.hashCode();
    }

    public final boolean isArray() {
        return getComponentType() != null;
    }

    public final boolean isPrimitive() {
        Type type = this.runtimeType;
        return (type instanceof Class) && ((Class) type).isPrimitive();
    }

    public final boolean isSubtypeOf(TypeToken<?> typeToken) {
        return isSubtypeOf(typeToken.getType());
    }

    public final boolean isSupertypeOf(TypeToken<?> typeToken) {
        return typeToken.isSubtypeOf(getType());
    }

    public final a method(Method method) {
        com.google.common.base.y.j(h(method.getDeclaringClass()), "%s not declared by %s", method, this);
        return new k(this, method);
    }

    public final TypeToken<T> rejectTypeVariables() {
        new e(this, 1).r(this.runtimeType);
        return this;
    }

    public final TypeToken<?> resolveType(Type type) {
        type.getClass();
        return of(d().b(type));
    }

    public String toString() {
        Type type = this.runtimeType;
        com.google.common.base.r rVar = y.f6711a;
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public final TypeToken<T> unwrap() {
        Map map = com.google.common.primitives.i.f6683b;
        if (!map.keySet().contains(this.runtimeType)) {
            return this;
        }
        Class cls = (Class) this.runtimeType;
        cls.getClass();
        Class cls2 = (Class) map.get(cls);
        if (cls2 != null) {
            cls = cls2;
        }
        return of(cls);
    }

    public final <X> TypeToken<T> where(c cVar, TypeToken<X> typeToken) {
        new com.coui.appcompat.progressbar.o(4);
        throw null;
    }

    public final TypeToken<T> wrap() {
        if (!isPrimitive()) {
            return this;
        }
        Class cls = (Class) this.runtimeType;
        Map map = com.google.common.primitives.i.f6682a;
        cls.getClass();
        Class cls2 = (Class) com.google.common.primitives.i.f6682a.get(cls);
        if (cls2 != null) {
            cls = cls2;
        }
        return of(cls);
    }

    public Object writeReplace() {
        return of(new j().b(this.runtimeType));
    }

    public final class ClassSet extends TypeToken<T>.TypeSet {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public transient ImmutableSet f6688b;

        public ClassSet(k kVar) {
            super();
        }

        private Object readResolve() {
            return TypeToken.this.getTypes().classes();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeToken<T>.TypeSet classes() {
            return this;
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeToken<T>.TypeSet interfaces() {
            throw new UnsupportedOperationException("classes().interfaces() not supported.");
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public Set<Class<? super T>> rawTypes() {
            return ImmutableSet.copyOf((Collection) new o(q.f6703b).b(TypeToken.this.e()));
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet, com.google.common.collect.k2, com.google.common.collect.c2, com.google.common.collect.i2
        public Set<TypeToken<? super T>> delegate() {
            ImmutableSet immutableSet = this.f6688b;
            if (immutableSet != null) {
                return immutableSet;
            }
            b2 b2VarA = b2.a(new o(q.f6702a).b(ImmutableList.of(TypeToken.this)));
            TypeFilter typeFilter = TypeFilter.IGNORE_TYPE_VARIABLE_OR_WILDCARD;
            Iterable iterable = (Iterable) b2VarA.f6281a.or(b2VarA);
            iterable.getClass();
            typeFilter.getClass();
            b2 b2VarA2 = b2.a(new c4(iterable, typeFilter, 0));
            ImmutableSet immutableSetCopyOf = ImmutableSet.copyOf((Iterable) b2VarA2.f6281a.or(b2VarA2));
            this.f6688b = immutableSetCopyOf;
            return immutableSetCopyOf;
        }
    }

    public final class InterfaceSet extends TypeToken<T>.TypeSet {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final transient TypeSet f6689b;
        public transient ImmutableSet c;

        public InterfaceSet(TypeToken<T>.TypeSet typeSet) {
            super();
            this.f6689b = typeSet;
        }

        private Object readResolve() {
            return TypeToken.this.getTypes().interfaces();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeToken<T>.TypeSet classes() {
            throw new UnsupportedOperationException("interfaces().classes() not supported.");
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeToken<T>.TypeSet interfaces() {
            return this;
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public Set<Class<? super T>> rawTypes() {
            b2 b2VarA = b2.a(q.f6703b.b(TypeToken.this.e()));
            m mVar = new m();
            Iterable iterable = (Iterable) b2VarA.f6281a.or(b2VarA);
            iterable.getClass();
            b2 b2VarA2 = b2.a(new c4(iterable, mVar, 0));
            return ImmutableSet.copyOf((Iterable) b2VarA2.f6281a.or(b2VarA2));
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet, com.google.common.collect.k2, com.google.common.collect.c2, com.google.common.collect.i2
        public Set<TypeToken<? super T>> delegate() {
            ImmutableSet immutableSet = this.c;
            if (immutableSet != null) {
                return immutableSet;
            }
            b2 b2VarA = b2.a(this.f6689b);
            TypeFilter typeFilter = TypeFilter.INTERFACE_ONLY;
            Iterable iterable = (Iterable) b2VarA.f6281a.or(b2VarA);
            iterable.getClass();
            typeFilter.getClass();
            b2 b2VarA2 = b2.a(new c4(iterable, typeFilter, 0));
            ImmutableSet immutableSetCopyOf = ImmutableSet.copyOf((Iterable) b2VarA2.f6281a.or(b2VarA2));
            this.c = immutableSetCopyOf;
            return immutableSetCopyOf;
        }
    }

    public class TypeSet extends k2 implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public transient ImmutableSet f6691a;

        public TypeSet() {
        }

        public TypeToken<T>.TypeSet classes() {
            return new ClassSet(null);
        }

        public TypeToken<T>.TypeSet interfaces() {
            return new InterfaceSet(this);
        }

        public Set<Class<? super T>> rawTypes() {
            return ImmutableSet.copyOf((Collection) q.f6703b.b(TypeToken.this.e()));
        }

        @Override // com.google.common.collect.k2, com.google.common.collect.c2, com.google.common.collect.i2
        public Set<TypeToken<? super T>> delegate() {
            ImmutableSet immutableSet = this.f6691a;
            if (immutableSet != null) {
                return immutableSet;
            }
            b2 b2VarA = b2.a(q.f6702a.b(ImmutableList.of(TypeToken.this)));
            TypeFilter typeFilter = TypeFilter.IGNORE_TYPE_VARIABLE_OR_WILDCARD;
            Iterable iterable = (Iterable) b2VarA.f6281a.or(b2VarA);
            iterable.getClass();
            typeFilter.getClass();
            b2 b2VarA2 = b2.a(new c4(iterable, typeFilter, 0));
            ImmutableSet immutableSetCopyOf = ImmutableSet.copyOf((Iterable) b2VarA2.f6281a.or(b2VarA2));
            this.f6691a = immutableSetCopyOf;
            return immutableSetCopyOf;
        }
    }

    public static TypeToken<?> of(Type type) {
        return new SimpleTypeToken(type);
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0176  */
    public final boolean isSubtypeOf(Type type) {
        boolean z10;
        boolean zEquals;
        boolean z11;
        boolean z12;
        boolean z13;
        type.getClass();
        int i9 = 0;
        if (type instanceof WildcardType) {
            Type[] lowerBounds = ((WildcardType) type).getLowerBounds();
            TypeToken<?> typeTokenOf = of(this.runtimeType);
            int length = lowerBounds.length;
            while (i9 < length) {
                if (typeTokenOf.isSubtypeOf(lowerBounds[i9])) {
                    return true;
                }
                i9++;
            }
            return !true;
        }
        Type type2 = this.runtimeType;
        if (type2 instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type2).getUpperBounds();
            int length2 = upperBounds.length;
            while (i9 < length2) {
                if (of(upperBounds[i9]).isSubtypeOf(type)) {
                    return true;
                }
                i9++;
            }
            return !true;
        }
        if (type2 instanceof TypeVariable) {
            if (!type2.equals(type)) {
                Type[] bounds = ((TypeVariable) this.runtimeType).getBounds();
                int length3 = bounds.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length3) {
                        z13 = !true;
                        break;
                    }
                    if (of(bounds[i10]).isSubtypeOf(type)) {
                        z13 = true;
                        break;
                    }
                    i10++;
                }
                if (!z13) {
                    return false;
                }
            }
            return true;
        }
        boolean z14 = type2 instanceof GenericArrayType;
        if (z14) {
            TypeToken<?> typeTokenOf2 = of(type);
            GenericArrayType genericArrayType = (GenericArrayType) this.runtimeType;
            Type type3 = typeTokenOf2.runtimeType;
            if (type3 instanceof Class) {
                Class cls = (Class) type3;
                return !cls.isArray() ? cls.isAssignableFrom(Object[].class) : of(genericArrayType.getGenericComponentType()).isSubtypeOf(cls.getComponentType());
            }
            if (type3 instanceof GenericArrayType) {
                return of(genericArrayType.getGenericComponentType()).isSubtypeOf(((GenericArrayType) typeTokenOf2.runtimeType).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof Class) {
            return h((Class) type);
        }
        if (!(type instanceof ParameterizedType)) {
            if (!(type instanceof GenericArrayType)) {
                return false;
            }
            GenericArrayType genericArrayType2 = (GenericArrayType) type;
            if (!(type2 instanceof Class)) {
                if (z14) {
                    return of(((GenericArrayType) type2).getGenericComponentType()).isSubtypeOf(genericArrayType2.getGenericComponentType());
                }
                return false;
            }
            Class cls2 = (Class) type2;
            if (cls2.isArray()) {
                return of((Class) cls2.getComponentType()).isSubtypeOf(genericArrayType2.getGenericComponentType());
            }
            return false;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        Class<? super Object> rawType = of(parameterizedType).getRawType();
        if (!h(rawType)) {
            return false;
        }
        TypeVariable<Class<? super Object>>[] typeParameters = rawType.getTypeParameters();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        for (int i11 = 0; i11 < typeParameters.length; i11++) {
            j jVar = this.f6687b;
            if (jVar == null) {
                Type type4 = this.runtimeType;
                ImmutableMap immutableMapOf = ImmutableMap.of();
                type4.getClass();
                e eVar = new e();
                eVar.r(type4);
                ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) eVar.d);
                e3 e3VarBuilder = ImmutableMap.builder();
                e3VarBuilder.i(immutableMapOf);
                Iterator it = immutableMapCopyOf.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    g gVar = (g) entry.getKey();
                    Type type5 = (Type) entry.getValue();
                    gVar.getClass();
                    com.google.common.base.y.i(!(type5 instanceof TypeVariable ? gVar.a((TypeVariable) type5) : false), "Type variable %s bound to itself", gVar);
                    e3VarBuilder.g(gVar, type5);
                }
                j jVar2 = new j(new com.coui.appcompat.progressbar.o(e3VarBuilder.d(), 4));
                this.f6687b = jVar2;
                jVar = jVar2;
            }
            TypeToken<?> typeTokenOf3 = of(jVar.b(typeParameters[i11]));
            Type type6 = actualTypeArguments[i11];
            TypeVariable<Class<? super Object>> typeVariable = typeParameters[i11];
            if (typeTokenOf3.runtimeType.equals(type6)) {
                zEquals = true;
            } else if (type6 instanceof WildcardType) {
                WildcardType wildcardTypeB = b(typeVariable, (WildcardType) type6);
                Type[] upperBounds2 = wildcardTypeB.getUpperBounds();
                TypeToken<?> typeTokenOf4 = of(typeTokenOf3.runtimeType);
                int length4 = upperBounds2.length;
                int i12 = 0;
                while (true) {
                    if (i12 >= length4) {
                        z11 = !false;
                        break;
                    }
                    if (!typeTokenOf4.isSubtypeOf(upperBounds2[i12])) {
                        z11 = false;
                        break;
                    }
                    i12++;
                }
                if (z11) {
                    Type[] lowerBounds2 = wildcardTypeB.getLowerBounds();
                    Type type7 = typeTokenOf3.runtimeType;
                    int length5 = lowerBounds2.length;
                    int i13 = 0;
                    while (true) {
                        if (i13 >= length5) {
                            z12 = !false;
                            break;
                        }
                        if (!of(lowerBounds2[i13]).isSubtypeOf(type7)) {
                            z12 = false;
                            break;
                        }
                        i13++;
                    }
                    if (z12) {
                        zEquals = true;
                    }
                }
                zEquals = false;
            } else {
                zEquals = c(typeTokenOf3.runtimeType).equals(c(type6));
            }
            if (!zEquals) {
                return false;
            }
        }
        if (!Modifier.isStatic(((Class) parameterizedType.getRawType()).getModifiers()) && parameterizedType.getOwnerType() != null) {
            Type ownerType = parameterizedType.getOwnerType();
            Iterator<Object> it2 = getTypes().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z10 = false;
                    break;
                }
                Type type8 = ((TypeToken) it2.next()).runtimeType;
                Type ownerType2 = type8 instanceof ParameterizedType ? ((ParameterizedType) type8).getOwnerType() : type8 instanceof Class ? ((Class) type8).getEnclosingClass() : null;
                if (ownerType2 != null && of(ownerType2).isSubtypeOf(ownerType)) {
                    z10 = true;
                    break;
                }
            }
            if (!z10) {
                return false;
            }
        }
        return true;
    }

    public final boolean isSupertypeOf(Type type) {
        return of(type).isSubtypeOf(getType());
    }

    public final <X> TypeToken<T> where(c cVar, Class<X> cls) {
        return where(cVar, of((Class) cls));
    }

    public TypeToken(Class<?> cls) {
        Type typeCapture = capture();
        if (typeCapture instanceof Class) {
            this.runtimeType = typeCapture;
            return;
        }
        com.coui.appcompat.progressbar.o oVar = new com.coui.appcompat.progressbar.o(4);
        cls.getClass();
        e eVar = new e();
        eVar.r(cls);
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) eVar.d);
        e3 e3VarBuilder = ImmutableMap.builder();
        e3VarBuilder.i((ImmutableMap) oVar.f4501b);
        Iterator it = immutableMapCopyOf.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            g gVar = (g) entry.getKey();
            Type type = (Type) entry.getValue();
            gVar.getClass();
            com.google.common.base.y.i(!(type instanceof TypeVariable ? gVar.a((TypeVariable) type) : false), "Type variable %s bound to itself", gVar);
            e3VarBuilder.g(gVar, type);
        }
        this.runtimeType = new j(new com.coui.appcompat.progressbar.o(e3VarBuilder.d(), 4)).b(typeCapture);
    }

    public TypeToken(Type type, k kVar) {
        type.getClass();
        this.runtimeType = type;
    }
}
