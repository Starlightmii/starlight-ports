package w1;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class u implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f9941a;

    public u(Class cls) {
        this.f9941a = cls;
    }

    @Override // w1.r
    public final Object b(v1.b bVar, Type type, Object obj) {
        String strP0;
        try {
            if (this.f9941a.newInstance() != null) {
                throw new ClassCastException();
            }
            v1.l lVar = bVar.f9716b;
            v1.g gVar = bVar.f9718e;
            int i7 = gVar.f9751a;
            if (i7 != 12) {
                String strConcat = "syntax error, expect {, actual ".concat(v1.h.h(i7));
                if (obj instanceof String) {
                    strConcat = a0.c.n(strConcat, ", fieldName ") + obj;
                }
                StringBuilder sbA = n.f.a(a0.c.n(strConcat, ", "));
                sbA.append(gVar.F());
                String string = sbA.toString();
                s1.b bVar2 = new s1.b();
                bVar.J(obj, bVar2);
                List list = bVar2.f8777i;
                if (list.size() == 1) {
                    Object obj2 = list.get(0);
                    if (obj2 instanceof s1.e) {
                        return (s1.e) obj2;
                    }
                }
                throw new s1.d(string);
            }
            v1.i iVar = bVar.f9719f;
            int i10 = 0;
            while (true) {
                try {
                    gVar.r0();
                    char c5 = gVar.d;
                    v1.c cVar = v1.c.AllowArbitraryCommas;
                    gVar.getClass();
                    if (gVar.J(cVar.f9748a)) {
                        while (c5 == ',') {
                            gVar.O();
                            gVar.r0();
                            c5 = gVar.d;
                        }
                    }
                    v1.m mVar = bVar.f9715a;
                    if (c5 == '\"') {
                        strP0 = gVar.o0(mVar, '\"');
                        gVar.r0();
                        if (gVar.d != ':') {
                            throw new s1.d("expect ':' at " + gVar.f9752b);
                        }
                    } else {
                        if (c5 == '}') {
                            gVar.O();
                            gVar.f9756g = 0;
                            gVar.Q(16);
                            bVar.U(iVar);
                            return null;
                        }
                        if (c5 == '\'') {
                            v1.c cVar2 = v1.c.AllowSingleQuotes;
                            gVar.getClass();
                            if (!gVar.J(cVar2.f9748a)) {
                                throw new s1.d("syntax error");
                            }
                            strP0 = gVar.o0(mVar, '\'');
                            gVar.r0();
                            if (gVar.d != ':') {
                                throw new s1.d("expect ':' at " + gVar.f9752b);
                            }
                        } else {
                            v1.c cVar3 = v1.c.AllowUnQuotedFieldNames;
                            gVar.getClass();
                            if (!gVar.J(cVar3.f9748a)) {
                                throw new s1.d("syntax error");
                            }
                            strP0 = gVar.p0(mVar);
                            gVar.r0();
                            char c10 = gVar.d;
                            if (c10 != ':') {
                                throw new s1.d("expect ':' at " + gVar.f9752b + ", actual " + c10);
                            }
                        }
                    }
                    gVar.O();
                    gVar.r0();
                    gVar.getClass();
                    gVar.f9756g = 0;
                    if (strP0 != s1.a.f8770c || gVar.J(v1.c.DisableSpecialKeyDetect.f9748a)) {
                        gVar.P();
                        if (i10 == 0) {
                            throw null;
                        }
                        bVar.U(iVar);
                        throw null;
                    }
                    String strO0 = gVar.o0(mVar, '\"');
                    lVar.getClass();
                    v1.l.a(strO0);
                    if (!Map.class.isAssignableFrom(null)) {
                        r rVarC = lVar.c(null);
                        gVar.Q(16);
                        bVar.j = 2;
                        if (iVar != null && !(obj instanceof Integer)) {
                            bVar.Q();
                        }
                        Map map = (Map) rVarC.b(bVar, null, obj);
                        bVar.U(iVar);
                        return map;
                    }
                    gVar.Q(16);
                    if (gVar.f9751a == 13) {
                        gVar.Q(16);
                        bVar.U(iVar);
                        return null;
                    }
                    i10++;
                } catch (Throwable th) {
                    bVar.U(iVar);
                    throw th;
                }
            }
        } catch (Exception unused) {
            throw new s1.d("craete instance error");
        }
    }

    @Override // w1.r
    public final int d() {
        return 12;
    }
}
