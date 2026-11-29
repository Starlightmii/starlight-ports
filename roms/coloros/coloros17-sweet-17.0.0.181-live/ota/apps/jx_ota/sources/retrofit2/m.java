package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.net.URI;
import java.util.ArrayList;
import java.util.Map;
import okhttp3.MediaType;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0 f12879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final okhttp3.e f12880b;
    public final j c;
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f12881e;

    public m(j0 j0Var, okhttp3.e eVar, j jVar, e eVar2, int i9) {
        this.d = i9;
        this.f12879a = j0Var;
        this.f12880b = eVar;
        this.c = jVar;
        this.f12881e = eVar2;
    }

    /* JADX WARN: Code duplicated, block: B:386:0x0937 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:387:0x0939  */
    /* JADX WARN: Code duplicated, block: B:572:0x0957 A[SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static m a(n0 n0Var, Method method) {
        Type genericReturnType;
        boolean z10;
        Annotation[][] annotationArr;
        int i9;
        int i10;
        String str;
        Type type;
        o[] oVarArr;
        Method method2;
        o oVar;
        o[] oVarArr2;
        String str2;
        int i11;
        Annotation[] annotationArr2;
        Type type2;
        o e0Var;
        o vVar;
        o vVar2;
        u uVar;
        int i12 = -1;
        int i13 = 0;
        int i14 = 1;
        i0 i0Var = new i0(n0Var, method);
        Annotation[] annotationArr3 = i0Var.c;
        int length = annotationArr3.length;
        int i15 = 0;
        while (true) {
            String str3 = "HEAD";
            Method method3 = i0Var.f12843b;
            if (i15 >= length) {
                if (i0Var.f12853n == null) {
                    throw o.j(method3, null, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
                }
                if (!i0Var.f12854o) {
                    if (i0Var.f12856q) {
                        throw o.j(method3, null, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                    if (i0Var.f12855p) {
                        throw o.j(method3, null, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                }
                Annotation[][] annotationArr4 = i0Var.d;
                int length2 = annotationArr4.length;
                i0Var.f12861v = new o[length2];
                int i16 = length2 - 1;
                int i17 = 0;
                while (i17 < length2) {
                    o[] oVarArr3 = i0Var.f12861v;
                    Type type3 = i0Var.f12844e[i17];
                    Annotation[] annotationArr5 = annotationArr4[i17];
                    int i18 = i17 == i16 ? i14 : i13;
                    if (annotationArr5 != null) {
                        int length3 = annotationArr5.length;
                        oVar = null;
                        while (i13 < length3) {
                            Annotation annotation = annotationArr5[i13];
                            Annotation[][] annotationArr6 = annotationArr4;
                            int i19 = length2;
                            int i20 = i16;
                            if (annotation instanceof ch.y) {
                                i0Var.c(i17, type3);
                                if (i0Var.f12852m) {
                                    throw o.k(method3, i17, "Multiple @Url method annotations found.", new Object[0]);
                                }
                                if (i0Var.f12848i) {
                                    throw o.k(method3, i17, "@Path parameters may not be used with @Url.", new Object[0]);
                                }
                                if (i0Var.f12849j) {
                                    throw o.k(method3, i17, "A @Url parameter must not come after a @Query.", new Object[0]);
                                }
                                if (i0Var.f12850k) {
                                    throw o.k(method3, i17, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                                }
                                if (i0Var.f12851l) {
                                    throw o.k(method3, i17, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                                }
                                if (i0Var.f12857r != null) {
                                    throw o.k(method3, i17, "@Url cannot be used with @%s URL", i0Var.f12853n);
                                }
                                i0Var.f12852m = true;
                                if (type3 != okhttp3.x.class && type3 != String.class && type3 != URI.class && (!(type3 instanceof Class) || !"android.net.Uri".equals(((Class) type3).getName()))) {
                                    throw o.k(method3, i17, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
                                }
                                e0Var = new z(method3, i17, 1);
                                str2 = str3;
                                i11 = length3;
                                oVarArr2 = oVarArr3;
                            } else {
                                boolean z11 = annotation instanceof ch.s;
                                int i21 = length3;
                                n0 n0Var2 = i0Var.f12842a;
                                if (z11) {
                                    i0Var.c(i17, type3);
                                    if (i0Var.f12849j) {
                                        throw o.k(method3, i17, "A @Path parameter must not come after a @Query.", new Object[0]);
                                    }
                                    if (i0Var.f12850k) {
                                        throw o.k(method3, i17, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                                    }
                                    if (i0Var.f12851l) {
                                        throw o.k(method3, i17, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                                    }
                                    if (i0Var.f12852m) {
                                        throw o.k(method3, i17, "@Path parameters may not be used with @Url.", new Object[0]);
                                    }
                                    if (i0Var.f12857r == null) {
                                        throw o.k(method3, i17, "@Path can only be used with relative url on @%s", i0Var.f12853n);
                                    }
                                    i0Var.f12848i = true;
                                    ch.s sVar = (ch.s) annotation;
                                    String strValue = sVar.value();
                                    if (!i0.f12841y.matcher(strValue).matches()) {
                                        throw o.k(method3, i17, "@Path parameter name must match %s. Found: %s", i0.x.pattern(), strValue);
                                    }
                                    if (!i0Var.f12860u.contains(strValue)) {
                                        throw o.k(method3, i17, "URL \"%s\" does not contain \"{%s}\".", i0Var.f12857r, strValue);
                                    }
                                    e0Var = new b0(i0Var.f12843b, i17, strValue, n0Var2.e(type3, annotationArr5), sVar.encoded());
                                    str2 = str3;
                                    oVarArr2 = oVarArr3;
                                } else {
                                    oVarArr2 = oVarArr3;
                                    if (annotation instanceof ch.t) {
                                        i0Var.c(i17, type3);
                                        ch.t tVar = (ch.t) annotation;
                                        String strValue2 = tVar.value();
                                        boolean zEncoded = tVar.encoded();
                                        Class clsF = o.f(type3);
                                        str2 = str3;
                                        i0Var.f12849j = true;
                                        if (Iterable.class.isAssignableFrom(clsF)) {
                                            if (!(type3 instanceof ParameterizedType)) {
                                                throw o.k(method3, i17, clsF.getSimpleName() + " must include generic type (e.g., " + clsF.getSimpleName() + "<String>)", new Object[0]);
                                            }
                                            uVar = new u(new w(strValue2, n0Var2.e(o.e(0, (ParameterizedType) type3), annotationArr5), zEncoded, 1), 0);
                                        } else if (clsF.isArray()) {
                                            uVar = new u(new w(strValue2, n0Var2.e(i0.a(clsF.getComponentType()), annotationArr5), zEncoded, 1), 1);
                                        } else {
                                            e0Var = new w(strValue2, n0Var2.e(type3, annotationArr5), zEncoded, 1);
                                        }
                                        e0Var = uVar;
                                    } else {
                                        str2 = str3;
                                        if (annotation instanceof ch.v) {
                                            i0Var.c(i17, type3);
                                            boolean zEncoded2 = ((ch.v) annotation).encoded();
                                            Class clsF2 = o.f(type3);
                                            i0Var.f12850k = true;
                                            if (Iterable.class.isAssignableFrom(clsF2)) {
                                                if (!(type3 instanceof ParameterizedType)) {
                                                    throw o.k(method3, i17, clsF2.getSimpleName() + " must include generic type (e.g., " + clsF2.getSimpleName() + "<String>)", new Object[0]);
                                                }
                                                uVar = new u(new c0(n0Var2.e(o.e(0, (ParameterizedType) type3), annotationArr5), zEncoded2), 0);
                                            } else if (clsF2.isArray()) {
                                                uVar = new u(new c0(n0Var2.e(i0.a(clsF2.getComponentType()), annotationArr5), zEncoded2), 1);
                                            } else {
                                                e0Var = new c0(n0Var2.e(type3, annotationArr5), zEncoded2);
                                            }
                                            e0Var = uVar;
                                        } else if (annotation instanceof ch.u) {
                                            i0Var.c(i17, type3);
                                            Class clsF3 = o.f(type3);
                                            i0Var.f12851l = true;
                                            if (!Map.class.isAssignableFrom(clsF3)) {
                                                throw o.k(method3, i17, "@QueryMap parameter type must be Map.", new Object[0]);
                                            }
                                            Type typeG = o.g(type3, clsF3);
                                            if (!(typeG instanceof ParameterizedType)) {
                                                throw o.k(method3, i17, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                            }
                                            ParameterizedType parameterizedType = (ParameterizedType) typeG;
                                            Type typeE = o.e(0, parameterizedType);
                                            if (String.class != typeE) {
                                                throw o.k(method3, i17, "@QueryMap keys must be of type String: " + typeE, new Object[0]);
                                            }
                                            i11 = i21;
                                            Type type4 = type3;
                                            e0Var = new x(method3, i17, n0Var2.e(o.e(1, parameterizedType), annotationArr5), ((ch.u) annotation).encoded(), 1);
                                            i13 = i13;
                                            annotationArr2 = annotationArr5;
                                            type2 = type4;
                                            method3 = method3;
                                        } else {
                                            method3 = method3;
                                            i11 = i21;
                                            Type type5 = type3;
                                            annotationArr2 = annotationArr5;
                                            if (annotation instanceof ch.i) {
                                                i0Var.c(i17, type5);
                                                String strValue3 = ((ch.i) annotation).value();
                                                Class clsF4 = o.f(type5);
                                                if (Iterable.class.isAssignableFrom(clsF4)) {
                                                    if (!(type5 instanceof ParameterizedType)) {
                                                        throw o.k(method3, i17, clsF4.getSimpleName() + " must include generic type (e.g., " + clsF4.getSimpleName() + "<String>)", new Object[0]);
                                                    }
                                                    e0Var = new u(new y(strValue3, n0Var2.e(o.e(0, (ParameterizedType) type5), annotationArr2)), 0);
                                                } else if (clsF4.isArray()) {
                                                    e0Var = new u(new y(strValue3, n0Var2.e(i0.a(clsF4.getComponentType()), annotationArr2)), 1);
                                                } else {
                                                    vVar2 = new y(strValue3, n0Var2.e(type5, annotationArr2));
                                                    e0Var = vVar2;
                                                    type2 = type5;
                                                }
                                                type2 = type5;
                                            } else {
                                                if (annotation instanceof ch.j) {
                                                    if (type5 == okhttp3.v.class) {
                                                        e0Var = new z(method3, i17, 0);
                                                    } else {
                                                        i0Var.c(i17, type5);
                                                        Class clsF5 = o.f(type5);
                                                        if (!Map.class.isAssignableFrom(clsF5)) {
                                                            throw o.k(method3, i17, "@HeaderMap parameter type must be Map.", new Object[0]);
                                                        }
                                                        Type typeG2 = o.g(type5, clsF5);
                                                        if (!(typeG2 instanceof ParameterizedType)) {
                                                            throw o.k(method3, i17, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                        }
                                                        ParameterizedType parameterizedType2 = (ParameterizedType) typeG2;
                                                        Type typeE2 = o.e(0, parameterizedType2);
                                                        if (String.class != typeE2) {
                                                            throw o.k(method3, i17, "@HeaderMap keys must be of type String: " + typeE2, new Object[0]);
                                                        }
                                                        vVar2 = new v(method3, i17, n0Var2.e(o.e(1, parameterizedType2), annotationArr2), 1);
                                                        e0Var = vVar2;
                                                        type2 = type5;
                                                    }
                                                } else if (annotation instanceof ch.c) {
                                                    i0Var.c(i17, type5);
                                                    if (!i0Var.f12855p) {
                                                        throw o.k(method3, i17, "@Field parameters can only be used with form encoding.", new Object[0]);
                                                    }
                                                    ch.c cVar = (ch.c) annotation;
                                                    String strValue4 = cVar.value();
                                                    boolean zEncoded3 = cVar.encoded();
                                                    i0Var.f12845f = true;
                                                    Class clsF6 = o.f(type5);
                                                    if (!Iterable.class.isAssignableFrom(clsF6)) {
                                                        if (clsF6.isArray()) {
                                                            e0Var = new u(new w(strValue4, n0Var2.e(i0.a(clsF6.getComponentType()), annotationArr2), zEncoded3, 0), 1);
                                                        } else {
                                                            e0Var = new w(strValue4, n0Var2.e(type5, annotationArr2), zEncoded3, 0);
                                                        }
                                                        type2 = type5;
                                                    } else {
                                                        if (!(type5 instanceof ParameterizedType)) {
                                                            throw o.k(method3, i17, clsF6.getSimpleName() + " must include generic type (e.g., " + clsF6.getSimpleName() + "<String>)", new Object[0]);
                                                        }
                                                        e0Var = new u(new w(strValue4, n0Var2.e(o.e(0, (ParameterizedType) type5), annotationArr2), zEncoded3, 0), 0);
                                                    }
                                                } else if (annotation instanceof ch.d) {
                                                    i0Var.c(i17, type5);
                                                    if (!i0Var.f12855p) {
                                                        throw o.k(method3, i17, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                                                    }
                                                    Class clsF7 = o.f(type5);
                                                    if (!Map.class.isAssignableFrom(clsF7)) {
                                                        throw o.k(method3, i17, "@FieldMap parameter type must be Map.", new Object[0]);
                                                    }
                                                    Type typeG3 = o.g(type5, clsF7);
                                                    if (!(typeG3 instanceof ParameterizedType)) {
                                                        throw o.k(method3, i17, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                    }
                                                    ParameterizedType parameterizedType3 = (ParameterizedType) typeG3;
                                                    Type typeE3 = o.e(0, parameterizedType3);
                                                    if (String.class != typeE3) {
                                                        throw o.k(method3, i17, "@FieldMap keys must be of type String: " + typeE3, new Object[0]);
                                                    }
                                                    j jVarE = n0Var2.e(o.e(1, parameterizedType3), annotationArr2);
                                                    i0Var.f12845f = true;
                                                    e0Var = new x(method3, i17, jVarE, ((ch.d) annotation).encoded(), 0);
                                                    i13 = i13;
                                                    annotationArr2 = annotationArr2;
                                                    type2 = type5;
                                                } else {
                                                    type2 = type5;
                                                    i13 = i13;
                                                    if (annotation instanceof ch.q) {
                                                        i0Var.c(i17, type2);
                                                        if (!i0Var.f12856q) {
                                                            throw o.k(method3, i17, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                                                        }
                                                        ch.q qVar = (ch.q) annotation;
                                                        i0Var.f12846g = true;
                                                        String strValue5 = qVar.value();
                                                        Class clsF8 = o.f(type2);
                                                        if (strValue5.isEmpty()) {
                                                            boolean zIsAssignableFrom = Iterable.class.isAssignableFrom(clsF8);
                                                            vVar = d0.f12824b;
                                                            if (zIsAssignableFrom) {
                                                                if (!(type2 instanceof ParameterizedType)) {
                                                                    throw o.k(method3, i17, clsF8.getSimpleName() + " must include generic type (e.g., " + clsF8.getSimpleName() + "<String>)", new Object[0]);
                                                                }
                                                                if (!okhttp3.c0.class.isAssignableFrom(o.f(o.e(0, (ParameterizedType) type2)))) {
                                                                    throw o.k(method3, i17, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                                }
                                                                e0Var = new u(vVar, 0);
                                                            } else if (clsF8.isArray()) {
                                                                if (!okhttp3.c0.class.isAssignableFrom(clsF8.getComponentType())) {
                                                                    throw o.k(method3, i17, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                                }
                                                                e0Var = new u(vVar, 1);
                                                            } else if (!okhttp3.c0.class.isAssignableFrom(clsF8)) {
                                                                throw o.k(method3, i17, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                            }
                                                        } else {
                                                            okhttp3.v vVarE = okhttp3.t.e("Content-Disposition", dc.a.u("form-data; name=\"", strValue5, "\""), "Content-Transfer-Encoding", qVar.encoding());
                                                            if (Iterable.class.isAssignableFrom(clsF8)) {
                                                                if (!(type2 instanceof ParameterizedType)) {
                                                                    throw o.k(method3, i17, clsF8.getSimpleName() + " must include generic type (e.g., " + clsF8.getSimpleName() + "<String>)", new Object[0]);
                                                                }
                                                                Type typeE4 = o.e(0, (ParameterizedType) type2);
                                                                if (okhttp3.c0.class.isAssignableFrom(o.f(typeE4))) {
                                                                    throw o.k(method3, i17, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                                }
                                                                e0Var = new u(new a0(method3, i17, vVarE, n0Var2.c(typeE4, annotationArr2, annotationArr3)), 0);
                                                            } else if (clsF8.isArray()) {
                                                                Class clsA = i0.a(clsF8.getComponentType());
                                                                if (okhttp3.c0.class.isAssignableFrom(clsA)) {
                                                                    throw o.k(method3, i17, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                                }
                                                                e0Var = new u(new a0(method3, i17, vVarE, n0Var2.c(clsA, annotationArr2, annotationArr3)), 1);
                                                            } else {
                                                                if (okhttp3.c0.class.isAssignableFrom(clsF8)) {
                                                                    throw o.k(method3, i17, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                                }
                                                                e0Var = new a0(method3, i17, vVarE, n0Var2.c(type2, annotationArr2, annotationArr3));
                                                            }
                                                        }
                                                    } else if (annotation instanceof ch.r) {
                                                        i0Var.c(i17, type2);
                                                        if (!i0Var.f12856q) {
                                                            throw o.k(method3, i17, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                                                        }
                                                        i0Var.f12846g = true;
                                                        Class clsF9 = o.f(type2);
                                                        if (!Map.class.isAssignableFrom(clsF9)) {
                                                            throw o.k(method3, i17, "@PartMap parameter type must be Map.", new Object[0]);
                                                        }
                                                        Type typeG4 = o.g(type2, clsF9);
                                                        if (!(typeG4 instanceof ParameterizedType)) {
                                                            throw o.k(method3, i17, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                        }
                                                        ParameterizedType parameterizedType4 = (ParameterizedType) typeG4;
                                                        Type typeE5 = o.e(0, parameterizedType4);
                                                        if (String.class != typeE5) {
                                                            throw o.k(method3, i17, "@PartMap keys must be of type String: " + typeE5, new Object[0]);
                                                        }
                                                        Type typeE6 = o.e(1, parameterizedType4);
                                                        if (okhttp3.c0.class.isAssignableFrom(o.f(typeE6))) {
                                                            throw o.k(method3, i17, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                                                        }
                                                        vVar = new a0(method3, i17, n0Var2.c(typeE6, annotationArr2, annotationArr3), ((ch.r) annotation).encoding());
                                                    } else if (annotation instanceof ch.a) {
                                                        i0Var.c(i17, type2);
                                                        if (i0Var.f12855p || i0Var.f12856q) {
                                                            throw o.k(method3, i17, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                                                        }
                                                        if (i0Var.f12847h) {
                                                            throw o.k(method3, i17, "Multiple @Body method annotations found.", new Object[0]);
                                                        }
                                                        try {
                                                            j jVarC = n0Var2.c(type2, annotationArr2, annotationArr3);
                                                            i0Var.f12847h = true;
                                                            vVar = new v(method3, i17, jVarC, 0);
                                                        } catch (RuntimeException e3) {
                                                            throw o.l(method3, e3, i17, "Unable to create @Body converter for %s", type2);
                                                        }
                                                    } else if (annotation instanceof ch.x) {
                                                        i0Var.c(i17, type2);
                                                        Class clsF10 = o.f(type2);
                                                        for (int i22 = i17 - 1; i22 >= 0; i22--) {
                                                            o oVar2 = i0Var.f12861v[i22];
                                                            if ((oVar2 instanceof e0) && ((e0) oVar2).f12825b.equals(clsF10)) {
                                                                throw o.k(method3, i17, "@Tag type " + clsF10.getName() + " is duplicate of parameter #" + (i22 + 1) + " and would always overwrite its value.", new Object[0]);
                                                            }
                                                        }
                                                        e0Var = new e0(clsF10);
                                                    } else {
                                                        e0Var = null;
                                                    }
                                                    e0Var = vVar;
                                                }
                                                type2 = type5;
                                            }
                                        }
                                    }
                                    if (e0Var != null) {
                                        if (oVar == null) {
                                            throw o.k(method3, i17, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                                        }
                                        oVar = e0Var;
                                    }
                                    i13++;
                                    method3 = method3;
                                    oVarArr3 = oVarArr2;
                                    str3 = str2;
                                    length3 = i11;
                                    annotationArr4 = annotationArr6;
                                    length2 = i19;
                                    i16 = i20;
                                    Annotation[] annotationArr7 = annotationArr2;
                                    type3 = type2;
                                    annotationArr5 = annotationArr7;
                                }
                                i11 = i21;
                            }
                            Type type6 = type3;
                            annotationArr2 = annotationArr5;
                            type2 = type6;
                            if (e0Var != null) {
                                if (oVar == null) {
                                    throw o.k(method3, i17, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                                }
                                oVar = e0Var;
                            }
                            i13++;
                            method3 = method3;
                            oVarArr3 = oVarArr2;
                            str3 = str2;
                            length3 = i11;
                            annotationArr4 = annotationArr6;
                            length2 = i19;
                            i16 = i20;
                            Annotation[] annotationArr8 = annotationArr2;
                            type3 = type2;
                            annotationArr5 = annotationArr8;
                        }
                        annotationArr = annotationArr4;
                        i9 = length2;
                        i10 = i16;
                        str = str3;
                        type = type3;
                        oVarArr = oVarArr3;
                        method2 = method3;
                    } else {
                        annotationArr = annotationArr4;
                        i9 = length2;
                        i10 = i16;
                        str = str3;
                        type = type3;
                        oVarArr = oVarArr3;
                        method2 = method3;
                        oVar = null;
                    }
                    if (oVar == null) {
                        if (i18 != 0) {
                            try {
                                if (o.f(type) == kotlin.coroutines.c.class) {
                                    i0Var.f12862w = true;
                                    oVar = null;
                                }
                            } catch (NoClassDefFoundError unused) {
                            }
                        }
                        throw o.k(method2, i17, "No Retrofit annotation found.", new Object[0]);
                    }
                    oVarArr[i17] = oVar;
                    i17++;
                    i14 = 1;
                    method3 = method2;
                    str3 = str;
                    annotationArr4 = annotationArr;
                    length2 = i9;
                    i16 = i10;
                    i13 = 0;
                }
                String str4 = str3;
                Method method4 = method3;
                if (i0Var.f12857r == null && !i0Var.f12852m) {
                    throw o.j(method4, null, "Missing either @%s URL or @Url parameter.", i0Var.f12853n);
                }
                boolean z12 = i0Var.f12855p;
                if (!z12 && !i0Var.f12856q && !i0Var.f12854o && i0Var.f12847h) {
                    throw o.j(method4, null, "Non-body HTTP method cannot contain @Body.", new Object[0]);
                }
                if (z12 && !i0Var.f12845f) {
                    throw o.j(method4, null, "Form-encoded method must contain at least one @Field.", new Object[0]);
                }
                if (i0Var.f12856q && !i0Var.f12846g) {
                    throw o.j(method4, null, "Multipart method must contain at least one @Part.", new Object[0]);
                }
                j0 j0Var = new j0(i0Var);
                Type genericReturnType2 = method.getGenericReturnType();
                if (o.h(genericReturnType2)) {
                    throw o.j(method, null, "Method return type must not include a type variable or wildcard: %s", genericReturnType2);
                }
                if (genericReturnType2 == Void.TYPE) {
                    throw o.j(method, null, "Service methods cannot return void.", new Object[0]);
                }
                Annotation[] annotations = method.getAnnotations();
                boolean z13 = j0Var.f12871k;
                if (z13) {
                    Type[] genericParameterTypes = method.getGenericParameterTypes();
                    Type typeE7 = ((ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]).getActualTypeArguments()[0];
                    if (typeE7 instanceof WildcardType) {
                        typeE7 = ((WildcardType) typeE7).getLowerBounds()[0];
                    }
                    if (o.f(typeE7) == k0.class && (typeE7 instanceof ParameterizedType)) {
                        typeE7 = o.e(0, (ParameterizedType) typeE7);
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    genericReturnType = new r0(null, c.class, typeE7);
                    if (!o.i(annotations, o0.class)) {
                        Annotation[] annotationArr9 = new Annotation[annotations.length + 1];
                        annotationArr9[0] = p0.f12893a;
                        System.arraycopy(annotations, 0, annotationArr9, 1, annotations.length);
                        annotations = annotationArr9;
                    }
                } else {
                    genericReturnType = method.getGenericReturnType();
                    z10 = false;
                }
                try {
                    e eVarA = n0Var.a(genericReturnType, annotations);
                    Type typeResponseType = eVarA.responseType();
                    if (typeResponseType == okhttp3.k0.class) {
                        throw o.j(method, null, "'" + o.f(typeResponseType).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
                    }
                    if (typeResponseType == k0.class) {
                        throw o.j(method, null, "Response must include generic type (e.g., Response<String>)", new Object[0]);
                    }
                    if (j0Var.c.equals(str4) && !Void.class.equals(typeResponseType)) {
                        throw o.j(method, null, "HEAD method must use Void as response type.", new Object[0]);
                    }
                    try {
                        j jVarD = n0Var.d(typeResponseType, method.getAnnotations());
                        okhttp3.e eVar = n0Var.f12888b;
                        if (z13) {
                            return z10 ? new m(j0Var, eVar, jVarD, eVarA, 1) : new m(j0Var, eVar, jVarD, eVarA, 0);
                        }
                        return new m(j0Var, eVar, jVarD, eVarA, 2);
                    } catch (RuntimeException e10) {
                        throw o.j(method, e10, "Unable to create converter for %s", typeResponseType);
                    }
                } catch (RuntimeException e11) {
                    throw o.j(method, e11, "Unable to create call adapter for %s", genericReturnType);
                }
            }
            Annotation annotation2 = annotationArr3[i15];
            if (annotation2 instanceof ch.b) {
                i0Var.b("DELETE", ((ch.b) annotation2).value(), false);
            } else if (annotation2 instanceof ch.f) {
                i0Var.b("GET", ((ch.f) annotation2).value(), false);
            } else if (annotation2 instanceof ch.g) {
                i0Var.b("HEAD", ((ch.g) annotation2).value(), false);
            } else if (annotation2 instanceof ch.n) {
                i0Var.b("PATCH", ((ch.n) annotation2).value(), true);
            } else if (annotation2 instanceof ch.o) {
                i0Var.b("POST", ((ch.o) annotation2).value(), true);
            } else if (annotation2 instanceof ch.p) {
                i0Var.b("PUT", ((ch.p) annotation2).value(), true);
            } else if (annotation2 instanceof ch.m) {
                i0Var.b("OPTIONS", ((ch.m) annotation2).value(), false);
            } else if (annotation2 instanceof ch.h) {
                ch.h hVar = (ch.h) annotation2;
                i0Var.b(hVar.method(), hVar.path(), hVar.hasBody());
            } else if (annotation2 instanceof ch.k) {
                String[] strArrValue = ((ch.k) annotation2).value();
                if (strArrValue.length == 0) {
                    throw o.j(method3, null, "@Headers annotation is empty.", new Object[0]);
                }
                ArrayList arrayList = new ArrayList(20);
                int length4 = strArrValue.length;
                int i23 = 0;
                while (i23 < length4) {
                    String str5 = strArrValue[i23];
                    int iIndexOf = str5.indexOf(58);
                    if (iIndexOf == i12 || iIndexOf == 0 || iIndexOf == str5.length() - 1) {
                        throw o.j(method3, null, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str5);
                    }
                    String name = str5.substring(0, iIndexOf);
                    String value = str5.substring(iIndexOf + 1).trim();
                    if ("Content-Type".equalsIgnoreCase(name)) {
                        try {
                            i0Var.f12859t = MediaType.get(value);
                        } catch (IllegalArgumentException e12) {
                            throw o.j(method3, e12, "Malformed content type: %s", value);
                        }
                    } else {
                        kotlin.jvm.internal.j.g(name, "name");
                        kotlin.jvm.internal.j.g(value, "value");
                        okhttp3.t.a(name);
                        okhttp3.t.b(value, name);
                        arrayList.add(name);
                        arrayList.add(kotlin.text.o.w0(value).toString());
                    }
                    i23++;
                    i12 = -1;
                }
                i0Var.f12858s = new okhttp3.v((String[]) arrayList.toArray(new String[0]));
            } else if (annotation2 instanceof ch.l) {
                if (i0Var.f12855p) {
                    throw o.j(method3, null, "Only one encoding annotation is allowed.", new Object[0]);
                }
                i0Var.f12856q = true;
            } else if (!(annotation2 instanceof ch.e)) {
                continue;
            } else {
                if (i0Var.f12856q) {
                    throw o.j(method3, null, "Only one encoding annotation is allowed.", new Object[0]);
                }
                i0Var.f12855p = true;
            }
            i15++;
            i12 = -1;
        }
    }
}
