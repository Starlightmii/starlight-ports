package s1;

import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import x1.o0;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements j0, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TimeZone f8768a = TimeZone.getDefault();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Locale f8769b = Locale.getDefault();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f8770c = "@type";
    public static final x1.l0[] d = new x1.l0[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f8771e = "yyyy-MM-dd HH:mm:ss";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ConcurrentHashMap f8774h = new ConcurrentHashMap(16);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f8772f = ((((((v1.c.AutoCloseSource.f9748a | v1.c.InternFieldNames.f9748a) | v1.c.UseBigDecimal.f9748a) | v1.c.AllowUnQuotedFieldNames.f9748a) | v1.c.AllowSingleQuotes.f9748a) | v1.c.AllowArbitraryCommas.f9748a) | v1.c.SortFeidFastMatch.f9748a) | v1.c.IgnoreNotMatch.f9748a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f8773g = ((o0.QuoteFieldNames.f10352a | o0.SkipTransientField.f10352a) | o0.WriteEnumUsingName.f10352a) | o0.SortField.f10352a;

    static {
        Properties properties = b2.g.f2459a;
        String property = properties.getProperty("fastjson.serializerFeatures.MapSortField");
        int i7 = o0.MapSortField.f10352a;
        if ("true".equals(property)) {
            f8773g |= i7;
        } else if ("false".equals(property)) {
            f8773g &= ~i7;
        }
        if ("true".equals(properties.getProperty("parser.features.NonStringKeyAsString"))) {
            f8772f |= v1.c.NonStringKeyAsString.f9748a;
        }
        if ("true".equals(properties.getProperty("parser.features.ErrorOnEnumNotMatch")) || "true".equals(properties.getProperty("fastjson.parser.features.ErrorOnEnumNotMatch"))) {
            f8772f |= v1.c.ErrorOnEnumNotMatch.f9748a;
        }
        if ("false".equals(properties.getProperty("fastjson.asmEnable"))) {
            v1.l.f9776p.f9784c = false;
            x1.k0 k0Var = x1.k0.f10289h;
            k0Var.getClass();
            if (!b2.c.f2440a) {
                k0Var.f10295a = false;
            }
        }
        new ThreadLocal();
        new ThreadLocal();
    }

    public static Type b(Type type) {
        if (type != null) {
            return (Type) f8774h.get(type);
        }
        return null;
    }

    public static Object c(String str) {
        return d(str, v1.l.f9776p, f8772f);
    }

    public static Object d(String str, v1.l lVar, int i7) {
        if (str == null) {
            return null;
        }
        v1.b bVar = new v1.b(str, lVar, i7);
        Object objI = bVar.I(null);
        bVar.G(objI);
        bVar.close();
        return objI;
    }

    public static Object e(Class cls, String str) {
        v1.l lVar = v1.l.f9776p;
        int i7 = f8772f;
        if (str.length() == 0) {
            return null;
        }
        v1.b bVar = new v1.b(str, lVar, i7);
        Object objM = bVar.M(null, cls);
        bVar.G(objM);
        bVar.close();
        return objM;
    }

    public static e f(String str) {
        Object objC = c(str);
        if (objC instanceof e) {
            return (e) objC;
        }
        try {
            return (e) g(objC, x1.k0.f10289h);
        } catch (RuntimeException e10) {
            throw new d("can not cast to JSONObject.", e10);
        }
    }

    public static Object g(Object obj, x1.k0 k0Var) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof a) {
            return obj;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            int size = map.size();
            e eVar = new e(map instanceof LinkedHashMap ? new LinkedHashMap(size) : map instanceof TreeMap ? new TreeMap() : new HashMap(size));
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                Pattern pattern = b2.q.f2499a;
                eVar.f8783i.put(key == null ? null : key.toString(), g(entry.getValue(), k0Var));
            }
            return eVar;
        }
        if (obj instanceof Collection) {
            Collection collection = (Collection) obj;
            b bVar = new b(collection.size());
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                bVar.add(g(it.next(), k0Var));
            }
            return bVar;
        }
        if (obj instanceof x1.w) {
            return c(h(obj));
        }
        Class<?> cls = obj.getClass();
        if (cls.isEnum()) {
            return ((Enum) obj).name();
        }
        if (cls.isArray()) {
            int length = Array.getLength(obj);
            b bVar2 = new b(length);
            for (int i7 = 0; i7 < length; i7++) {
                bVar2.add(g(Array.get(obj, i7), x1.k0.f10289h));
            }
            return bVar2;
        }
        if (v1.l.g(cls)) {
            return obj;
        }
        x1.f0 f0VarE = k0Var.e(cls);
        if (!(f0VarE instanceof x1.y)) {
            return c(i(obj, k0Var, new x1.l0[]{null}, f8773g, new o0[0]));
        }
        x1.y yVar = (x1.y) f0VarE;
        x1.j0 j0Var = yVar.f10382k;
        e eVar2 = new e(false);
        try {
            for (Map.Entry entry2 : yVar.k(obj).entrySet()) {
                eVar2.f8783i.put((String) entry2.getKey(), g(entry2.getValue(), k0Var));
            }
            return eVar2;
        } catch (Exception e10) {
            throw new d("toJSON error", e10);
        }
    }

    public static String h(Object obj) {
        x1.k0 k0Var = x1.k0.f10289h;
        int i7 = f8773g;
        return i(obj, k0Var, d, i7, new o0[0]);
    }

    public static String i(Object obj, x1.k0 k0Var, x1.l0[] l0VarArr, int i7, o0... o0VarArr) {
        x1.n0 n0Var = new x1.n0(i7, o0VarArr);
        try {
            x1.x xVar = new x1.x(n0Var, k0Var);
            if (l0VarArr != null) {
                for (x1.l0 l0Var : l0VarArr) {
                }
            }
            xVar.m(obj);
            return n0Var.toString();
        } finally {
            n0Var.close();
        }
    }

    public static String j(e eVar, o0... o0VarArr) {
        x1.n0 n0Var = new x1.n0(f8773g, o0VarArr);
        try {
            new x1.x(n0Var).m(eVar);
            String string = n0Var.toString();
            int length = string.length();
            if (length > 0) {
                string.charAt(length - 1);
            }
            return string;
        } finally {
            n0Var.close();
        }
    }

    @Override // s1.c
    public final String a() {
        x1.n0 n0Var = new x1.n0();
        try {
            new x1.x(n0Var).m(this);
            return n0Var.toString();
        } finally {
            n0Var.close();
        }
    }

    public final String toString() {
        return a();
    }
}
