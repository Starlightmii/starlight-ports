package x1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.TimeZone;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class x extends m0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k0 f10374i;
    public final n0 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10375k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f10376l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public IdentityHashMap f10377m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public i0 f10378n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final TimeZone f10379o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Locale f10380p;

    public x(n0 n0Var, k0 k0Var) {
        this.f10375k = 0;
        this.f10376l = "\t";
        this.f10377m = null;
        this.f10379o = s1.a.f8768a;
        this.f10380p = s1.a.f8769b;
        this.j = n0Var;
        this.f10374i = k0Var;
    }

    public final boolean g(Object obj) {
        i0 i0Var;
        IdentityHashMap identityHashMap = this.f10377m;
        if (identityHashMap == null || (i0Var = (i0) identityHashMap.get(obj)) == null || obj == Collections.EMPTY_MAP) {
            return false;
        }
        Object obj2 = i0Var.f10280c;
        return obj2 == null || (obj2 instanceof Integer) || (obj2 instanceof String);
    }

    public final SimpleDateFormat h(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, this.f10380p);
        simpleDateFormat.setTimeZone(this.f10379o);
        return simpleDateFormat;
    }

    public final String i() {
        return null;
    }

    public final boolean j(Type type) {
        o0 o0Var = o0.WriteClassName;
        n0 n0Var = this.j;
        if (!n0Var.o(o0Var)) {
            return false;
        }
        if (type != null || !n0Var.o(o0.NotWriteRootClassName)) {
            return true;
        }
        i0 i0Var = this.f10378n;
        return (i0Var == null || i0Var.f10278a == null) ? false : true;
    }

    public final void k() {
        n0 n0Var = this.j;
        n0Var.write(10);
        for (int i7 = 0; i7 < this.f10375k; i7++) {
            n0Var.write(this.f10376l);
        }
    }

    public final void l(i0 i0Var, Object obj, Object obj2, int i7) {
        if (this.j.f10321g) {
            return;
        }
        this.f10378n = new i0(i0Var, obj, obj2, i7);
        if (this.f10377m == null) {
            this.f10377m = new IdentityHashMap();
        }
        this.f10377m.put(obj, this.f10378n);
    }

    public final void m(Object obj) {
        if (obj == null) {
            this.j.N();
            return;
        }
        try {
            this.f10374i.e(obj.getClass()).a(this, obj, null, null, 0);
        } catch (IOException e10) {
            throw new s1.d(e10.getMessage(), e10);
        }
    }

    public final void n(String str) {
        n0 n0Var = this.j;
        if (str == null) {
            n0Var.P(o0.WriteNullStringAsEmpty);
        } else {
            n0Var.Q(str);
        }
    }

    public final void o() {
        this.j.N();
    }

    public final void p(Object obj) {
        i0 i0Var = this.f10378n;
        Object obj2 = i0Var.f10279b;
        n0 n0Var = this.j;
        if (obj == obj2) {
            n0Var.write("{\"$ref\":\"@\"}");
            return;
        }
        i0 i0Var2 = i0Var.f10278a;
        if (i0Var2 != null && obj == i0Var2.f10279b) {
            n0Var.write("{\"$ref\":\"..\"}");
            return;
        }
        while (true) {
            i0 i0Var3 = i0Var.f10278a;
            if (i0Var3 == null) {
                break;
            } else {
                i0Var = i0Var3;
            }
        }
        if (obj == i0Var.f10279b) {
            n0Var.write("{\"$ref\":\"$\"}");
            return;
        }
        n0Var.write("{\"$ref\":\"");
        n0Var.write(((i0) this.f10377m.get(obj)).toString());
        n0Var.write("\"}");
    }

    public final void q(Object obj, Integer num) {
        try {
            if (obj == null) {
                this.j.N();
            } else {
                this.f10374i.e(obj.getClass()).a(this, obj, num, null, 0);
            }
        } catch (IOException e10) {
            throw new s1.d(e10.getMessage(), e10);
        }
    }

    public final void r(Object obj, String str) {
        SimpleDateFormat simpleDateFormatH;
        boolean z10 = obj instanceof Date;
        n0 n0Var = this.j;
        if (z10) {
            if ("unixtime".equals(str)) {
                n0Var.L((int) (((Date) obj).getTime() / 1000));
                return;
            }
            if ("millis".equals(str)) {
                n0Var.M(((Date) obj).getTime());
                return;
            }
            if (str != null) {
                try {
                    simpleDateFormatH = h(str);
                } catch (IllegalArgumentException unused) {
                    simpleDateFormatH = h(str.replaceAll("T", "'T'"));
                }
            } else {
                simpleDateFormatH = h(s1.a.f8771e);
            }
            n0Var.Q(simpleDateFormatH.format((Date) obj));
            return;
        }
        if (!(obj instanceof byte[])) {
            if (!(obj instanceof Collection)) {
                m(obj);
                return;
            }
            Collection collection = (Collection) obj;
            Iterator it = collection.iterator();
            n0Var.write(91);
            for (int i7 = 0; i7 < collection.size(); i7++) {
                Object next = it.next();
                if (i7 != 0) {
                    n0Var.write(44);
                }
                r(next, str);
            }
            n0Var.write(93);
            return;
        }
        byte[] bArr = (byte[]) obj;
        if (!"gzip".equals(str) && !"gzip,base64".equals(str)) {
            if ("hex".equals(str)) {
                n0Var.K(bArr);
                return;
            } else {
                n0Var.D(bArr);
                return;
            }
        }
        GZIPOutputStream gZIPOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                gZIPOutputStream = bArr.length < 512 ? new GZIPOutputStream(byteArrayOutputStream, bArr.length) : new GZIPOutputStream(byteArrayOutputStream);
                gZIPOutputStream.write(bArr);
                gZIPOutputStream.finish();
                n0Var.D(byteArrayOutputStream.toByteArray());
                b2.g.a(gZIPOutputStream);
            } catch (IOException e10) {
                throw new s1.d("write gzipBytes error", e10);
            }
        } catch (Throwable th) {
            b2.g.a(gZIPOutputStream);
            throw th;
        }
    }

    public final String toString() {
        return this.j.toString();
    }

    public x(n0 n0Var) {
        this(n0Var, k0.f10289h);
    }
}
