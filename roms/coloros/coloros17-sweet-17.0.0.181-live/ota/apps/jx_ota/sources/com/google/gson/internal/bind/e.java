package com.google.gson.internal.bind;

import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e extends s7.b {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Object[] f7019v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f7020w;
    public String[] x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int[] f7021y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final c f7018z = new c();
    public static final Object A = new Object();

    @Override // s7.b
    public final void D() throws MalformedJsonException {
        int i9 = d.f7017a[x().ordinal()];
        if (i9 == 1) {
            I(true);
            return;
        }
        if (i9 == 2) {
            e();
            return;
        }
        if (i9 == 3) {
            f();
            return;
        }
        if (i9 != 4) {
            K();
            int i10 = this.f7020w;
            if (i10 > 0) {
                int[] iArr = this.f7021y;
                int i11 = i10 - 1;
                iArr[i11] = iArr[i11] + 1;
            }
        }
    }

    public final void F(JsonToken jsonToken) {
        if (x() == jsonToken) {
            return;
        }
        throw new IllegalStateException("Expected " + jsonToken + " but was " + x() + H());
    }

    public final String G(boolean z10) {
        StringBuilder sb2 = new StringBuilder("$");
        int i9 = 0;
        while (true) {
            int i10 = this.f7020w;
            if (i9 >= i10) {
                return sb2.toString();
            }
            Object[] objArr = this.f7019v;
            Object obj = objArr[i9];
            if (obj instanceof com.google.gson.d) {
                i9++;
                if (i9 < i10 && (objArr[i9] instanceof Iterator)) {
                    int i11 = this.f7021y[i9];
                    if (z10 && i11 > 0 && (i9 == i10 - 1 || i9 == i10 - 2)) {
                        i11--;
                    }
                    sb2.append('[');
                    sb2.append(i11);
                    sb2.append(']');
                }
            } else if ((obj instanceof com.google.gson.h) && (i9 = i9 + 1) < i10 && (objArr[i9] instanceof Iterator)) {
                sb2.append('.');
                String str = this.x[i9];
                if (str != null) {
                    sb2.append(str);
                }
            }
            i9++;
        }
    }

    public final String H() {
        return " at path " + G(false);
    }

    public final String I(boolean z10) {
        F(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) J()).next();
        String str = (String) entry.getKey();
        this.x[this.f7020w - 1] = z10 ? "<skipped>" : str;
        L(entry.getValue());
        return str;
    }

    public final Object J() {
        return this.f7019v[this.f7020w - 1];
    }

    public final Object K() {
        Object[] objArr = this.f7019v;
        int i9 = this.f7020w - 1;
        this.f7020w = i9;
        Object obj = objArr[i9];
        objArr[i9] = null;
        return obj;
    }

    public final void L(Object obj) {
        int i9 = this.f7020w;
        Object[] objArr = this.f7019v;
        if (i9 == objArr.length) {
            int i10 = i9 * 2;
            this.f7019v = Arrays.copyOf(objArr, i10);
            this.f7021y = Arrays.copyOf(this.f7021y, i10);
            this.x = (String[]) Arrays.copyOf(this.x, i10);
        }
        Object[] objArr2 = this.f7019v;
        int i11 = this.f7020w;
        this.f7020w = i11 + 1;
        objArr2[i11] = obj;
    }

    @Override // s7.b
    public final void a() {
        F(JsonToken.BEGIN_ARRAY);
        L(((com.google.gson.d) J()).f6957a.iterator());
        this.f7021y[this.f7020w - 1] = 0;
    }

    @Override // s7.b
    public final void b() {
        F(JsonToken.BEGIN_OBJECT);
        L(((com.google.gson.h) J()).f6959a.entrySet().iterator());
    }

    @Override // s7.b, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f7019v = new Object[]{A};
        this.f7020w = 1;
    }

    @Override // s7.b
    public final void e() {
        F(JsonToken.END_ARRAY);
        K();
        K();
        int i9 = this.f7020w;
        if (i9 > 0) {
            int[] iArr = this.f7021y;
            int i10 = i9 - 1;
            iArr[i10] = iArr[i10] + 1;
        }
    }

    @Override // s7.b
    public final void f() {
        F(JsonToken.END_OBJECT);
        this.x[this.f7020w - 1] = null;
        K();
        K();
        int i9 = this.f7020w;
        if (i9 > 0) {
            int[] iArr = this.f7021y;
            int i10 = i9 - 1;
            iArr[i10] = iArr[i10] + 1;
        }
    }

    @Override // s7.b
    public final String h() {
        return G(false);
    }

    @Override // s7.b
    public final String j() {
        return G(true);
    }

    @Override // s7.b
    public final boolean k() throws MalformedJsonException {
        JsonToken jsonTokenX = x();
        return (jsonTokenX == JsonToken.END_OBJECT || jsonTokenX == JsonToken.END_ARRAY || jsonTokenX == JsonToken.END_DOCUMENT) ? false : true;
    }

    @Override // s7.b
    public final boolean n() {
        F(JsonToken.BOOLEAN);
        boolean zH = ((com.google.gson.i) K()).h();
        int i9 = this.f7020w;
        if (i9 > 0) {
            int[] iArr = this.f7021y;
            int i10 = i9 - 1;
            iArr[i10] = iArr[i10] + 1;
        }
        return zH;
    }

    @Override // s7.b
    public final double o() throws MalformedJsonException {
        JsonToken jsonTokenX = x();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (jsonTokenX != jsonToken && jsonTokenX != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenX + H());
        }
        com.google.gson.i iVar = (com.google.gson.i) J();
        double dDoubleValue = iVar.f6960a instanceof Number ? iVar.i().doubleValue() : Double.parseDouble(iVar.b());
        if (!this.f13013b && (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + dDoubleValue);
        }
        K();
        int i9 = this.f7020w;
        if (i9 > 0) {
            int[] iArr = this.f7021y;
            int i10 = i9 - 1;
            iArr[i10] = iArr[i10] + 1;
        }
        return dDoubleValue;
    }

    @Override // s7.b
    public final int p() throws MalformedJsonException {
        JsonToken jsonTokenX = x();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (jsonTokenX != jsonToken && jsonTokenX != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenX + H());
        }
        com.google.gson.i iVar = (com.google.gson.i) J();
        int iIntValue = iVar.f6960a instanceof Number ? iVar.i().intValue() : Integer.parseInt(iVar.b());
        K();
        int i9 = this.f7020w;
        if (i9 > 0) {
            int[] iArr = this.f7021y;
            int i10 = i9 - 1;
            iArr[i10] = iArr[i10] + 1;
        }
        return iIntValue;
    }

    @Override // s7.b
    public final long q() throws MalformedJsonException {
        JsonToken jsonTokenX = x();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (jsonTokenX != jsonToken && jsonTokenX != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenX + H());
        }
        com.google.gson.i iVar = (com.google.gson.i) J();
        long jLongValue = iVar.f6960a instanceof Number ? iVar.i().longValue() : Long.parseLong(iVar.b());
        K();
        int i9 = this.f7020w;
        if (i9 > 0) {
            int[] iArr = this.f7021y;
            int i10 = i9 - 1;
            iArr[i10] = iArr[i10] + 1;
        }
        return jLongValue;
    }

    @Override // s7.b
    public final String r() {
        return I(false);
    }

    @Override // s7.b
    public final void t() {
        F(JsonToken.NULL);
        K();
        int i9 = this.f7020w;
        if (i9 > 0) {
            int[] iArr = this.f7021y;
            int i10 = i9 - 1;
            iArr[i10] = iArr[i10] + 1;
        }
    }

    @Override // s7.b
    public final String toString() {
        return e.class.getSimpleName() + H();
    }

    @Override // s7.b
    public final String v() throws MalformedJsonException {
        JsonToken jsonTokenX = x();
        JsonToken jsonToken = JsonToken.STRING;
        if (jsonTokenX != jsonToken && jsonTokenX != JsonToken.NUMBER) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenX + H());
        }
        String strB = ((com.google.gson.i) K()).b();
        int i9 = this.f7020w;
        if (i9 > 0) {
            int[] iArr = this.f7021y;
            int i10 = i9 - 1;
            iArr[i10] = iArr[i10] + 1;
        }
        return strB;
    }

    @Override // s7.b
    public final JsonToken x() throws MalformedJsonException {
        if (this.f7020w == 0) {
            return JsonToken.END_DOCUMENT;
        }
        Object objJ = J();
        if (objJ instanceof Iterator) {
            boolean z10 = this.f7019v[this.f7020w - 2] instanceof com.google.gson.h;
            Iterator it = (Iterator) objJ;
            if (!it.hasNext()) {
                return z10 ? JsonToken.END_OBJECT : JsonToken.END_ARRAY;
            }
            if (z10) {
                return JsonToken.NAME;
            }
            L(it.next());
            return x();
        }
        if (objJ instanceof com.google.gson.h) {
            return JsonToken.BEGIN_OBJECT;
        }
        if (objJ instanceof com.google.gson.d) {
            return JsonToken.BEGIN_ARRAY;
        }
        if (objJ instanceof com.google.gson.i) {
            Serializable serializable = ((com.google.gson.i) objJ).f6960a;
            if (serializable instanceof String) {
                return JsonToken.STRING;
            }
            if (serializable instanceof Boolean) {
                return JsonToken.BOOLEAN;
            }
            if (serializable instanceof Number) {
                return JsonToken.NUMBER;
            }
            throw new AssertionError();
        }
        if (objJ instanceof com.google.gson.g) {
            return JsonToken.NULL;
        }
        if (objJ == A) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw new MalformedJsonException("Custom JsonElement subclass " + objJ.getClass().getName() + " is not supported");
    }
}
