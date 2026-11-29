package w1;

import java.lang.reflect.Constructor;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class x extends m {
    public static Throwable m(String str, Throwable th, Class cls) {
        Constructor<?> constructor = null;
        Constructor<?> constructor2 = null;
        Constructor<?> constructor3 = null;
        for (Constructor<?> constructor4 : cls.getConstructors()) {
            Class<?>[] parameterTypes = constructor4.getParameterTypes();
            if (parameterTypes.length == 0) {
                constructor3 = constructor4;
            } else if (parameterTypes.length == 1 && parameterTypes[0] == String.class) {
                constructor2 = constructor4;
            } else if (parameterTypes.length == 2 && parameterTypes[0] == String.class && parameterTypes[1] == Throwable.class) {
                constructor = constructor4;
            }
        }
        if (constructor != null) {
            return (Throwable) constructor.newInstance(str, th);
        }
        if (constructor2 != null) {
            return (Throwable) constructor2.newInstance(str);
        }
        if (constructor3 != null) {
            return (Throwable) constructor3.newInstance(null);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0033  */
    /* JADX WARN: Code duplicated, block: B:75:0x010e  */
    @Override // w1.m, w1.r
    public final Object b(v1.b bVar, Type type, Object obj) {
        Class cls;
        v1.l lVar;
        String strS0;
        Throwable thM;
        m mVar = this;
        v1.g gVar = bVar.f9718e;
        int i7 = gVar.f9751a;
        if (i7 == 8) {
            gVar.P();
            return null;
        }
        if (bVar.j == 2) {
            bVar.j = 0;
        } else if (i7 != 12) {
            throw new s1.d("syntax error");
        }
        if (type == null || !(type instanceof Class)) {
            cls = null;
        } else {
            cls = (Class) type;
            if (!Throwable.class.isAssignableFrom(cls)) {
                cls = null;
            }
        }
        HashMap map = null;
        Throwable th = null;
        String str = null;
        StackTraceElement[] stackTraceElementArr = null;
        while (true) {
            String strN0 = gVar.n0(bVar.f9715a);
            lVar = bVar.f9716b;
            if (strN0 == null) {
                int i10 = gVar.f9751a;
                if (i10 == 13) {
                    gVar.Q(16);
                    break;
                }
                if (i10 != 16 || !gVar.J(v1.c.AllowArbitraryCommas.f9748a)) {
                }
            }
            gVar.R();
            if (s1.a.f8770c.equals(strN0)) {
                if (gVar.f9751a != 4) {
                    throw new s1.d("syntax error");
                }
                String strS1 = gVar.s0();
                lVar.getClass();
                v1.l.a(strS1);
                gVar.Q(16);
                cls = null;
            } else if (com.heytap.mcssdk.constant.b.f5033a.equals(strN0)) {
                int i11 = gVar.f9751a;
                if (i11 == 8) {
                    strS0 = null;
                } else {
                    if (i11 != 4) {
                        throw new s1.d("syntax error");
                    }
                    strS0 = gVar.s0();
                }
                gVar.P();
                str = strS0;
            } else if ("cause".equals(strN0)) {
                th = (Throwable) mVar.b(bVar, null, "cause");
            } else if ("stackTrace".equals(strN0)) {
                stackTraceElementArr = (StackTraceElement[]) bVar.M(null, StackTraceElement[].class);
            } else {
                if (map == null) {
                    map = new HashMap();
                }
                map.put(strN0, bVar.I(null));
            }
            if (gVar.f9751a == 13) {
                gVar.Q(16);
                break;
            }
        }
        if (cls == null) {
            thM = new Exception(str, th);
        } else {
            if (!Throwable.class.isAssignableFrom(cls)) {
                throw new s1.d("type not match, not Throwable. ".concat(cls.getName()));
            }
            try {
                thM = m(str, th, cls);
                if (thM == null) {
                    thM = new Exception(str, th);
                }
            } catch (Exception e10) {
                throw new s1.d("create instance error", e10);
            }
        }
        if (stackTraceElementArr != null) {
            thM.setStackTrace(stackTraceElementArr);
        }
        if (map != null) {
            if (cls == null) {
                mVar = null;
            } else if (cls != mVar.f9910c) {
                r rVarC = lVar.c(cls);
                if (rVarC instanceof m) {
                    mVar = (m) rVarC;
                } else {
                    mVar = null;
                }
            }
            if (mVar != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str2 = (String) entry.getKey();
                    Object value = entry.getValue();
                    l lVarG = mVar.g(str2, null);
                    if (lVarG != null) {
                        b2.d dVar = lVarG.f9906a;
                        if (!dVar.f2444e.isInstance(value)) {
                            value = b2.q.d(value, dVar.f2445f, lVar);
                        }
                        lVarG.d(thM, value);
                    }
                }
            }
        }
        return thM;
    }

    @Override // w1.m, w1.r
    public final int d() {
        return 12;
    }
}
