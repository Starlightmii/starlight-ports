package x1;

import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class t implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b2.d f10358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10360c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f10361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f10362f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f10363g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f10364h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f10365i;
    public final boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f10366k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f10367l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f10368m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f10369n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public q8.b f10370o;

    public t(Class cls, b2.d dVar) {
        boolean z10;
        this.f10365i = false;
        this.j = false;
        this.f10366k = false;
        this.f10368m = false;
        this.f10358a = dVar;
        this.f10363g = new i(dVar);
        t1.d dVar2 = (t1.d) b2.q.w(cls, t1.d.class);
        if (dVar2 != null) {
            for (o0 o0Var : dVar2.serialzeFeatures()) {
                if (o0Var == o0.WriteEnumUsingToString) {
                    this.f10365i = true;
                } else if (o0Var == o0.WriteEnumUsingName) {
                    this.j = true;
                } else if (o0Var == o0.DisableCircularReferenceDetect) {
                    this.f10366k = true;
                } else {
                    o0 o0Var2 = o0.BrowserCompatible;
                    if (o0Var == o0Var2) {
                        this.f10360c |= o0Var2.f10352a;
                        this.f10369n = true;
                    } else {
                        o0 o0Var3 = o0.WriteMapNullValue;
                        if (o0Var == o0Var3) {
                            this.f10360c |= o0Var3.f10352a;
                        }
                    }
                }
            }
        }
        Method method = dVar.f2442b;
        if (method != null) {
            b2.q.d0(method);
        } else {
            b2.q.d0(dVar.f2443c);
        }
        this.d = a0.c.q(new StringBuilder("\""), dVar.f2441a, "\":");
        t1.b bVarC = dVar.c();
        if (bVarC != null) {
            o0[] o0VarArrSerialzeFeatures = bVarC.serialzeFeatures();
            int length = o0VarArrSerialzeFeatures.length;
            int i7 = 0;
            while (true) {
                if (i7 >= length) {
                    z10 = false;
                    break;
                } else {
                    if ((o0VarArrSerialzeFeatures[i7].f10352a & o0.E) != 0) {
                        z10 = true;
                        break;
                    }
                    i7++;
                }
            }
            String str = bVarC.format();
            this.f10364h = str;
            if (str.trim().length() == 0) {
                this.f10364h = null;
            }
            for (o0 o0Var4 : bVarC.serialzeFeatures()) {
                if (o0Var4 == o0.WriteEnumUsingToString) {
                    this.f10365i = true;
                } else if (o0Var4 == o0.WriteEnumUsingName) {
                    this.j = true;
                } else if (o0Var4 == o0.DisableCircularReferenceDetect) {
                    this.f10366k = true;
                } else if (o0Var4 == o0.BrowserCompatible) {
                    this.f10369n = true;
                }
            }
            this.f10360c = o0.c(bVarC.serialzeFeatures()) | this.f10360c;
        } else {
            z10 = false;
        }
        this.f10359b = z10;
        this.f10368m = b2.q.Q(method) || b2.q.P(method);
    }

    public final Object a(Object obj) {
        Class cls;
        b2.d dVar = this.f10358a;
        Method method = dVar.f2442b;
        Object objInvoke = method != null ? method.invoke(obj, null) : dVar.f2443c.get(obj);
        String str = this.f10364h;
        if (str == null || objInvoke == null || !((cls = dVar.f2444e) == Date.class || cls == java.sql.Date.class)) {
            return objInvoke;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, s1.a.f8769b);
        simpleDateFormat.setTimeZone(s1.a.f8768a);
        return simpleDateFormat.format(objInvoke);
    }

    public final Object b(Object obj) {
        boolean zBooleanValue;
        b2.d dVar = this.f10358a;
        Method method = dVar.f2442b;
        Object objInvoke = method != null ? method.invoke(obj, null) : dVar.f2443c.get(obj);
        if (this.f10368m) {
            if (objInvoke == null) {
                Pattern pattern = b2.q.f2499a;
                zBooleanValue = false;
            } else {
                if (b2.q.f2513q == null && !b2.q.f2514r) {
                    try {
                        b2.q.f2513q = Class.forName("org.hibernate.Hibernate").getMethod("isInitialized", Object.class);
                    } catch (Throwable unused) {
                        b2.q.f2514r = true;
                    }
                }
                Method method2 = b2.q.f2513q;
                if (method2 != null) {
                    try {
                        zBooleanValue = ((Boolean) method2.invoke(null, objInvoke)).booleanValue();
                    } catch (Throwable unused2) {
                        zBooleanValue = true;
                    }
                } else {
                    zBooleanValue = true;
                }
            }
            if (!zBooleanValue) {
                return null;
            }
        }
        return objInvoke;
    }

    public final void c(x xVar) {
        n0 n0Var = xVar.j;
        boolean z10 = n0Var.f10319e;
        b2.d dVar = this.f10358a;
        if (!z10) {
            if (this.f10362f == null) {
                this.f10362f = a0.c.q(new StringBuilder(), dVar.f2441a, ":");
            }
            n0Var.write(this.f10362f);
        } else {
            if (!o0.a(n0Var.f10318c, dVar.f2448i, o0.UseSingleQuotes)) {
                n0Var.write(this.d);
                return;
            }
            if (this.f10361e == null) {
                this.f10361e = a0.c.q(new StringBuilder("'"), dVar.f2441a, "':");
            }
            n0Var.write(this.f10361e);
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f10358a.compareTo(((t) obj).f10358a);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x008c  */
    public final void d(x xVar, Object obj) {
        Class<?> cls;
        f0 f0VarE;
        q8.b bVar = this.f10370o;
        String str = this.f10364h;
        Class<?> cls2 = Long.TYPE;
        b2.d dVar = this.f10358a;
        if (bVar == null) {
            Class<?> cls3 = Double.TYPE;
            Class<?> cls4 = Float.TYPE;
            if (obj == null) {
                cls = dVar.f2444e;
                if (cls == Byte.TYPE) {
                    cls = Byte.class;
                } else if (cls == Short.TYPE) {
                    cls = Short.class;
                } else if (cls == Integer.TYPE) {
                    cls = Integer.class;
                } else if (cls == cls2) {
                    cls = Long.class;
                } else if (cls == cls4) {
                    cls = Float.class;
                } else if (cls == cls3) {
                    cls = Double.class;
                } else if (cls == Boolean.TYPE) {
                    cls = Boolean.class;
                }
            } else {
                cls = obj.getClass();
            }
            t1.b bVarC = dVar.c();
            if (bVarC == null || bVarC.serializeUsing() == Void.class) {
                if (str == null) {
                    f0VarE = null;
                } else if (cls == cls3 || cls == Double.class) {
                    DecimalFormat decimalFormat = new DecimalFormat(str);
                    r rVar = new r();
                    rVar.f10355a = decimalFormat;
                    f0VarE = rVar;
                } else if (cls == cls4 || cls == Float.class) {
                    DecimalFormat decimalFormat2 = new DecimalFormat(str);
                    u uVar = new u();
                    uVar.f10372a = decimalFormat2;
                    f0VarE = uVar;
                } else {
                    f0VarE = null;
                }
                if (f0VarE == null) {
                    f0VarE = xVar.f10374i.e(cls);
                }
            } else {
                f0VarE = (f0) bVarC.serializeUsing().newInstance();
                this.f10367l = true;
            }
            this.f10370o = new q8.b(14, f0VarE, cls);
        }
        q8.b bVar2 = this.f10370o;
        int i7 = this.f10366k ? dVar.f2448i | o0.DisableCircularReferenceDetect.f10352a : dVar.f2448i;
        int i10 = this.f10360c;
        int i11 = i7 | i10;
        if (obj == null) {
            n0 n0Var = xVar.j;
            if (dVar.f2444e == Object.class && n0Var.n(o0.E)) {
                n0Var.N();
                return;
            }
            Class cls5 = (Class) bVar2.f8474c;
            if (Number.class.isAssignableFrom(cls5)) {
                n0Var.O(i10, o0.WriteNullNumberAsZero.f10352a);
                return;
            }
            if (String.class == cls5) {
                n0Var.O(i10, o0.WriteNullStringAsEmpty.f10352a);
                return;
            }
            if (Boolean.class == cls5) {
                n0Var.O(i10, o0.WriteNullBooleanAsFalse.f10352a);
                return;
            }
            if (Collection.class.isAssignableFrom(cls5) || cls5.isArray()) {
                n0Var.O(i10, o0.WriteNullListAsEmpty.f10352a);
                return;
            }
            boolean zN = n0Var.n(o0.E);
            f0 f0Var = (f0) bVar2.f8473b;
            if (zN && (f0Var instanceof y)) {
                n0Var.N();
                return;
            } else {
                f0Var.a(xVar, null, dVar.f2441a, dVar.f2445f, i11);
                return;
            }
        }
        if (dVar.f2452n) {
            if (this.j) {
                xVar.j.Q(((Enum) obj).name());
                return;
            } else if (this.f10365i) {
                xVar.j.Q(((Enum) obj).toString());
                return;
            }
        }
        Class<?> cls6 = obj.getClass();
        f0 f0VarE2 = (cls6 == ((Class) bVar2.f8474c) || this.f10367l) ? (f0) bVar2.f8473b : xVar.f10374i.e(cls6);
        if (str != null && !(f0VarE2 instanceof r) && !(f0VarE2 instanceof u)) {
            if (f0VarE2 instanceof o) {
                ((o) f0VarE2).c(xVar, obj, this.f10363g);
                return;
            } else {
                xVar.r(obj, str);
                return;
            }
        }
        if (dVar.f2454p) {
            if (f0VarE2 instanceof y) {
                ((y) f0VarE2).m(xVar, obj, dVar.f2441a, dVar.f2445f, i11, true);
                return;
            } else if (f0VarE2 instanceof c0) {
                ((c0) f0VarE2).g(xVar, obj, dVar.f2441a, dVar.f2445f, i11, true);
                return;
            }
        }
        int i12 = o0.WriteClassName.f10352a & i10;
        Class<?> cls7 = dVar.f2444e;
        if (i12 != 0 && cls6 != cls7 && (f0VarE2 instanceof y)) {
            ((y) f0VarE2).m(xVar, obj, dVar.f2441a, dVar.f2445f, i11, false);
            return;
        }
        if (this.f10369n && (cls7 == cls2 || cls7 == Long.class)) {
            long jLongValue = ((Long) obj).longValue();
            if (jLongValue > 9007199254740991L || jLongValue < -9007199254740991L) {
                xVar.j.Q(Long.toString(jLongValue));
                return;
            }
        }
        f0VarE2.a(xVar, obj, dVar.f2441a, dVar.f2445f, i11);
    }
}
