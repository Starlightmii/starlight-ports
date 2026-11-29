package kotlin.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p;
import kotlin.collections.x;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements kotlin.reflect.c, d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f10919b;
    public static final HashMap c;
    public static final LinkedHashMap d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f10920a;

    static {
        List listS0 = kotlin.collections.o.s0(sf.a.class, sf.b.class, sf.c.class, sf.d.class, sf.e.class, sf.f.class, sf.g.class, sf.h.class, FunctionImpl.class, FunctionImpl.class, FunctionImpl.class, FunctionImpl.class, FunctionImpl.class, FunctionImpl.class, FunctionImpl.class, FunctionImpl.class, FunctionImpl.class, FunctionImpl.class, FunctionImpl.class, FunctionImpl.class, FunctionImpl.class, FunctionImpl.class, FunctionImpl.class);
        ArrayList arrayList = new ArrayList(p.u0(listS0));
        int i9 = 0;
        for (Object obj : listS0) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                kotlin.collections.o.t0();
                throw null;
            }
            arrayList.add(new Pair((Class) obj, Integer.valueOf(i9)));
            i9 = i10;
        }
        f10919b = x.t0(arrayList);
        HashMap map = new HashMap();
        map.put("boolean", "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put("float", "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        HashMap map2 = new HashMap();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        HashMap map3 = new HashMap();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map3.putAll(map);
        map3.putAll(map2);
        Collection<String> collectionValues = map.values();
        j.f(collectionValues, "<get-values>(...)");
        for (String str : collectionValues) {
            StringBuilder sb2 = new StringBuilder("kotlin.jvm.internal.");
            j.d(str);
            sb2.append(kotlin.text.o.u0(str));
            sb2.append("CompanionObject");
            Pair pair = new Pair(sb2.toString(), str.concat(".Companion"));
            map3.put(pair.getFirst(), pair.getSecond());
        }
        for (Map.Entry entry : f10919b.entrySet()) {
            Class cls = (Class) entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            map3.put(cls.getName(), "kotlin.Function" + iIntValue);
        }
        c = map3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(x.o0(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            linkedHashMap.put(entry2.getKey(), kotlin.text.o.u0((String) entry2.getValue()));
        }
        d = linkedHashMap;
    }

    public e(Class jClass) {
        j.g(jClass, "jClass");
        this.f10920a = jClass;
    }

    @Override // kotlin.jvm.internal.d
    public final Class a() {
        return this.f10920a;
    }

    public final String b() {
        String str;
        Class jClass = this.f10920a;
        j.g(jClass, "jClass");
        String strConcat = null;
        if (jClass.isAnonymousClass()) {
            return null;
        }
        if (!jClass.isLocalClass()) {
            boolean zIsArray = jClass.isArray();
            LinkedHashMap linkedHashMap = d;
            if (!zIsArray) {
                String str2 = (String) linkedHashMap.get(jClass.getName());
                return str2 == null ? jClass.getSimpleName() : str2;
            }
            Class<?> componentType = jClass.getComponentType();
            if (componentType.isPrimitive() && (str = (String) linkedHashMap.get(componentType.getName())) != null) {
                strConcat = str.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = jClass.getSimpleName();
        Method enclosingMethod = jClass.getEnclosingMethod();
        if (enclosingMethod != null) {
            return kotlin.text.o.t0(simpleName, enclosingMethod.getName() + '$');
        }
        Constructor<?> enclosingConstructor = jClass.getEnclosingConstructor();
        if (enclosingConstructor != null) {
            return kotlin.text.o.t0(simpleName, enclosingConstructor.getName() + '$');
        }
        int iE0 = kotlin.text.o.e0(simpleName, '$', 0, false, 6);
        if (iE0 == -1) {
            return simpleName;
        }
        String strSubstring = simpleName.substring(iE0 + 1, simpleName.length());
        j.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof e) && a.a.v(this).equals(a.a.v((kotlin.reflect.c) obj));
    }

    public final int hashCode() {
        return a.a.v(this).hashCode();
    }

    public final String toString() {
        return this.f10920a.toString() + " (Kotlin reflection is not available)";
    }
}
