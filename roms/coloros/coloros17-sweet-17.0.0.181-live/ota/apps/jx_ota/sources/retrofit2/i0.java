package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.MediaType;

/* JADX INFO: loaded from: classes2.dex */
public final class i0 {
    public static final Pattern x = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Pattern f12841y = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n0 f12842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f12843b;
    public final Annotation[] c;
    public final Annotation[][] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Type[] f12844e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12845f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12846g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f12847h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f12848i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f12849j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f12850k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f12851l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f12852m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f12853n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f12854o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f12855p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f12856q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f12857r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public okhttp3.v f12858s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public MediaType f12859t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public LinkedHashSet f12860u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public o[] f12861v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f12862w;

    public i0(n0 n0Var, Method method) {
        this.f12842a = n0Var;
        this.f12843b = method;
        this.c = method.getAnnotations();
        this.f12844e = method.getGenericParameterTypes();
        this.d = method.getParameterAnnotations();
    }

    public static Class a(Class cls) {
        if (Boolean.TYPE == cls) {
            return Boolean.class;
        }
        if (Byte.TYPE == cls) {
            return Byte.class;
        }
        if (Character.TYPE == cls) {
            return Character.class;
        }
        if (Double.TYPE == cls) {
            return Double.class;
        }
        if (Float.TYPE == cls) {
            return Float.class;
        }
        if (Integer.TYPE == cls) {
            return Integer.class;
        }
        if (Long.TYPE == cls) {
            return Long.class;
        }
        return Short.TYPE == cls ? Short.class : cls;
    }

    public final void b(String str, String str2, boolean z10) {
        String str3 = this.f12853n;
        Method method = this.f12843b;
        if (str3 != null) {
            throw o.j(method, null, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
        }
        this.f12853n = str;
        this.f12854o = z10;
        if (str2.isEmpty()) {
            return;
        }
        int iIndexOf = str2.indexOf(63);
        Pattern pattern = x;
        if (iIndexOf != -1 && iIndexOf < str2.length() - 1) {
            String strSubstring = str2.substring(iIndexOf + 1);
            if (pattern.matcher(strSubstring).find()) {
                throw o.j(method, null, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", strSubstring);
            }
        }
        this.f12857r = str2;
        Matcher matcher = pattern.matcher(str2);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (matcher.find()) {
            linkedHashSet.add(matcher.group(1));
        }
        this.f12860u = linkedHashSet;
    }

    public final void c(int i9, Type type) {
        if (o.h(type)) {
            throw o.k(this.f12843b, i9, "Parameter type must not include a type variable or wildcard: %s", type);
        }
    }
}
