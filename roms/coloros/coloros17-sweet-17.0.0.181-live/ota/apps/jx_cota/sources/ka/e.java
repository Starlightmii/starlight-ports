package ka;

import ja.s;
import ja.t;
import ja.u;
import ja.v;
import ja.w;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import x9.x;

/* JADX INFO: loaded from: classes.dex */
public final class e implements qa.b, d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f6739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap f6740c;
    public static final LinkedHashMap d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f6741a;

    static {
        List listZ = x9.j.z(new Class[]{ja.a.class, ja.l.class, ja.p.class, ja.q.class, ja.r.class, s.class, t.class, u.class, v.class, w.class, ja.b.class, ja.c.class, ja.d.class, ja.e.class, ja.f.class, ja.g.class, ja.h.class, ja.i.class, ja.j.class, ja.k.class, ja.m.class, ja.n.class, ja.o.class});
        ArrayList arrayList = new ArrayList(x9.n.y(listZ));
        int i7 = 0;
        for (Object obj : listZ) {
            int i10 = i7 + 1;
            if (i7 < 0) {
                x9.m.x();
                throw null;
            }
            arrayList.add(new w9.f((Class) obj, Integer.valueOf(i7)));
            i7 = i10;
        }
        f6739b = x.s(arrayList);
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
        i.d(collectionValues, "<get-values>(...)");
        for (String str : collectionValues) {
            StringBuilder sb = new StringBuilder("kotlin.jvm.internal.");
            i.b(str);
            sb.append(sa.e.c0(str));
            sb.append("CompanionObject");
            map3.put(sb.toString(), str.concat(".Companion"));
        }
        for (Map.Entry entry : f6739b.entrySet()) {
            Class cls = (Class) entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            map3.put(cls.getName(), "kotlin.Function" + iIntValue);
        }
        f6740c = map3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(x.q(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            linkedHashMap.put(entry2.getKey(), sa.e.c0((String) entry2.getValue()));
        }
        d = linkedHashMap;
    }

    public e(Class cls) {
        i.e(cls, "jClass");
        this.f6741a = cls;
    }

    @Override // ka.d
    public final Class a() {
        return this.f6741a;
    }

    public final String b() {
        String str;
        Class cls = this.f6741a;
        i.e(cls, "jClass");
        String strConcat = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            boolean zIsArray = cls.isArray();
            LinkedHashMap linkedHashMap = d;
            if (!zIsArray) {
                String str2 = (String) linkedHashMap.get(cls.getName());
                return str2 == null ? cls.getSimpleName() : str2;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (str = (String) linkedHashMap.get(componentType.getName())) != null) {
                strConcat = str.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return sa.e.b0(simpleName, enclosingMethod.getName() + '$');
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor != null) {
            return sa.e.b0(simpleName, enclosingConstructor.getName() + '$');
        }
        int iO = sa.e.O(simpleName, '$', 0, 6);
        if (iO == -1) {
            return simpleName;
        }
        String strSubstring = simpleName.substring(iO + 1, simpleName.length());
        i.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof e) && pa.d.g(this).equals(pa.d.g((qa.b) obj));
    }

    public final int hashCode() {
        return pa.d.g(this).hashCode();
    }

    public final String toString() {
        return this.f6741a.toString() + " (Kotlin reflection is not available)";
    }
}
