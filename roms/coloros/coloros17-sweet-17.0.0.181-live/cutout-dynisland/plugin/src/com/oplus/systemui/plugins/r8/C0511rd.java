package com.oplus.systemui.plugins.r8;

import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.rd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0511rd extends C0456pd {
    public static final C0484qd u = new C0484qd();
    public static final Object v = new Object();
    public Object[] q;
    public int r;
    public String[] s;
    public int[] t;

    @Override // com.oplus.systemui.plugins.r8.C0456pd
    public final void A() {
        b0(JsonToken.c);
        g0();
        g0();
        int i = this.r;
        if (i > 0) {
            int[] iArr = this.t;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.C0456pd
    public final void B() {
        b0(JsonToken.e);
        this.s[this.r - 1] = null;
        g0();
        g0();
        int i = this.r;
        if (i > 0) {
            int[] iArr = this.t;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.C0456pd
    public final String D() {
        return c0(false);
    }

    @Override // com.oplus.systemui.plugins.r8.C0456pd
    public final String F() {
        return c0(true);
    }

    @Override // com.oplus.systemui.plugins.r8.C0456pd
    public final boolean G() {
        JsonToken jsonTokenT = T();
        return (jsonTokenT == JsonToken.e || jsonTokenT == JsonToken.c || jsonTokenT == JsonToken.k) ? false : true;
    }

    @Override // com.oplus.systemui.plugins.r8.C0456pd
    public final boolean J() {
        b0(JsonToken.i);
        boolean zA = ((C0428od) g0()).a();
        int i = this.r;
        if (i > 0) {
            int[] iArr = this.t;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return zA;
    }

    @Override // com.oplus.systemui.plugins.r8.C0456pd
    public final double K() throws MalformedJsonException {
        JsonToken jsonTokenT = T();
        JsonToken jsonToken = JsonToken.h;
        if (jsonTokenT != jsonToken && jsonTokenT != JsonToken.g) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenT + d0());
        }
        C0428od c0428od = (C0428od) f0();
        double dDoubleValue = c0428od.b instanceof Number ? c0428od.b().doubleValue() : Double.parseDouble(c0428od.c());
        if (!this.c && (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + dDoubleValue);
        }
        g0();
        int i = this.r;
        if (i > 0) {
            int[] iArr = this.t;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return dDoubleValue;
    }

    @Override // com.oplus.systemui.plugins.r8.C0456pd
    public final int L() {
        JsonToken jsonTokenT = T();
        JsonToken jsonToken = JsonToken.h;
        if (jsonTokenT != jsonToken && jsonTokenT != JsonToken.g) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenT + d0());
        }
        C0428od c0428od = (C0428od) f0();
        int iIntValue = c0428od.b instanceof Number ? c0428od.b().intValue() : Integer.parseInt(c0428od.c());
        g0();
        int i = this.r;
        if (i > 0) {
            int[] iArr = this.t;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return iIntValue;
    }

    @Override // com.oplus.systemui.plugins.r8.C0456pd
    public final long M() {
        JsonToken jsonTokenT = T();
        JsonToken jsonToken = JsonToken.h;
        if (jsonTokenT != jsonToken && jsonTokenT != JsonToken.g) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenT + d0());
        }
        C0428od c0428od = (C0428od) f0();
        long jLongValue = c0428od.b instanceof Number ? c0428od.b().longValue() : Long.parseLong(c0428od.c());
        g0();
        int i = this.r;
        if (i > 0) {
            int[] iArr = this.t;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return jLongValue;
    }

    @Override // com.oplus.systemui.plugins.r8.C0456pd
    public final String N() {
        return e0(false);
    }

    @Override // com.oplus.systemui.plugins.r8.C0456pd
    public final void P() {
        b0(JsonToken.j);
        g0();
        int i = this.r;
        if (i > 0) {
            int[] iArr = this.t;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.C0456pd
    public final String R() {
        JsonToken jsonTokenT = T();
        JsonToken jsonToken = JsonToken.g;
        if (jsonTokenT != jsonToken && jsonTokenT != JsonToken.h) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenT + d0());
        }
        String strC = ((C0428od) g0()).c();
        int i = this.r;
        if (i > 0) {
            int[] iArr = this.t;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return strC;
    }

    @Override // com.oplus.systemui.plugins.r8.C0456pd
    public final JsonToken T() {
        if (this.r == 0) {
            return JsonToken.k;
        }
        Object objF0 = f0();
        if (objF0 instanceof Iterator) {
            boolean z = this.q[this.r - 2] instanceof C0400nd;
            Iterator it = (Iterator) objF0;
            if (!it.hasNext()) {
                return z ? JsonToken.e : JsonToken.c;
            }
            if (z) {
                return JsonToken.f;
            }
            h0(it.next());
            return T();
        }
        if (objF0 instanceof C0400nd) {
            return JsonToken.d;
        }
        if (objF0 instanceof C0316kd) {
            return JsonToken.b;
        }
        if (objF0 instanceof C0428od) {
            Serializable serializable = ((C0428od) objF0).b;
            if (serializable instanceof String) {
                return JsonToken.g;
            }
            if (serializable instanceof Boolean) {
                return JsonToken.i;
            }
            if (serializable instanceof Number) {
                return JsonToken.h;
            }
            throw new AssertionError();
        }
        if (objF0 instanceof C0372md) {
            return JsonToken.j;
        }
        if (objF0 == v) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw new MalformedJsonException("Custom JsonElement subclass " + objF0.getClass().getName() + " is not supported");
    }

    @Override // com.oplus.systemui.plugins.r8.C0456pd
    public final void Z() {
        int iOrdinal = T().ordinal();
        if (iOrdinal == 1) {
            A();
            return;
        }
        if (iOrdinal != 9) {
            if (iOrdinal == 3) {
                B();
                return;
            }
            if (iOrdinal == 4) {
                e0(true);
                return;
            }
            g0();
            int i = this.r;
            if (i > 0) {
                int[] iArr = this.t;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.C0456pd
    public final void a() {
        b0(JsonToken.b);
        h0(((C0316kd) f0()).b.iterator());
        this.t[this.r - 1] = 0;
    }

    @Override // com.oplus.systemui.plugins.r8.C0456pd
    public final void b() {
        b0(JsonToken.d);
        h0(((com.google.gson.internal.b) ((C0400nd) f0()).b.entrySet()).iterator());
    }

    public final void b0(JsonToken jsonToken) {
        if (T() == jsonToken) {
            return;
        }
        throw new IllegalStateException("Expected " + jsonToken + " but was " + T() + d0());
    }

    public final String c0(boolean z) {
        StringBuilder sb = new StringBuilder("$");
        int i = 0;
        while (true) {
            int i2 = this.r;
            if (i >= i2) {
                return sb.toString();
            }
            Object[] objArr = this.q;
            Object obj = objArr[i];
            if (obj instanceof C0316kd) {
                i++;
                if (i < i2 && (objArr[i] instanceof Iterator)) {
                    int i3 = this.t[i];
                    if (z && i3 > 0 && (i == i2 - 1 || i == i2 - 2)) {
                        i3--;
                    }
                    sb.append('[');
                    sb.append(i3);
                    sb.append(']');
                }
            } else if ((obj instanceof C0400nd) && (i = i + 1) < i2 && (objArr[i] instanceof Iterator)) {
                sb.append('.');
                String str = this.s[i];
                if (str != null) {
                    sb.append(str);
                }
            }
            i++;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.C0456pd, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.q = new Object[]{v};
        this.r = 1;
    }

    public final String d0() {
        return " at path " + c0(false);
    }

    public final String e0(boolean z) {
        b0(JsonToken.f);
        Map.Entry entry = (Map.Entry) ((Iterator) f0()).next();
        String str = (String) entry.getKey();
        this.s[this.r - 1] = z ? "<skipped>" : str;
        h0(entry.getValue());
        return str;
    }

    public final Object f0() {
        return this.q[this.r - 1];
    }

    public final Object g0() {
        Object[] objArr = this.q;
        int i = this.r - 1;
        this.r = i;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    public final void h0(Object obj) {
        int i = this.r;
        Object[] objArr = this.q;
        if (i == objArr.length) {
            int i2 = i * 2;
            this.q = Arrays.copyOf(objArr, i2);
            this.t = Arrays.copyOf(this.t, i2);
            this.s = (String[]) Arrays.copyOf(this.s, i2);
        }
        Object[] objArr2 = this.q;
        int i3 = this.r;
        this.r = i3 + 1;
        objArr2[i3] = obj;
    }

    @Override // com.oplus.systemui.plugins.r8.C0456pd
    public final String toString() {
        return C0511rd.class.getSimpleName() + d0();
    }
}
