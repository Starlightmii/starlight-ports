package com.oplus.systemui.plugins.r8;

import com.google.gson.ToNumberPolicy;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.mh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0376mh extends AbstractC0746zo {
    public static final C2 b = new C2(2);
    public final Tb a;

    public C0376mh(Tb tb) {
        this.a = tb;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0746zo
    public final Object a(C0456pd c0456pd) throws IOException {
        Object arrayList;
        Serializable arrayList2;
        JsonToken jsonTokenT = c0456pd.T();
        int iOrdinal = jsonTokenT.ordinal();
        if (iOrdinal == 0) {
            c0456pd.a();
            arrayList = new ArrayList();
        } else if (iOrdinal != 2) {
            arrayList = null;
        } else {
            c0456pd.b();
            arrayList = new LinkedTreeMap();
        }
        if (arrayList == null) {
            return c(c0456pd, jsonTokenT);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (c0456pd.G()) {
                String strN = arrayList instanceof Map ? c0456pd.N() : null;
                JsonToken jsonTokenT2 = c0456pd.T();
                int iOrdinal2 = jsonTokenT2.ordinal();
                if (iOrdinal2 == 0) {
                    c0456pd.a();
                    arrayList2 = new ArrayList();
                } else if (iOrdinal2 != 2) {
                    arrayList2 = null;
                } else {
                    c0456pd.b();
                    arrayList2 = new LinkedTreeMap();
                }
                boolean z = arrayList2 != null;
                if (arrayList2 == null) {
                    arrayList2 = c(c0456pd, jsonTokenT2);
                }
                if (arrayList instanceof List) {
                    ((List) arrayList).add(arrayList2);
                } else {
                    ((Map) arrayList).put(strN, arrayList2);
                }
                if (z) {
                    arrayDeque.addLast(arrayList);
                    arrayList = arrayList2;
                }
            } else {
                if (arrayList instanceof List) {
                    c0456pd.A();
                } else {
                    c0456pd.B();
                }
                if (arrayDeque.isEmpty()) {
                    return arrayList;
                }
                arrayList = arrayDeque.removeLast();
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0746zo
    public final void b(C0595ud c0595ud, Object obj) throws IOException {
        if (obj == null) {
            c0595ud.E();
            return;
        }
        Class<?> cls = obj.getClass();
        Tb tb = this.a;
        tb.getClass();
        AbstractC0746zo abstractC0746zoF = tb.f(new Go(cls));
        if (!(abstractC0746zoF instanceof C0376mh)) {
            abstractC0746zoF.b(c0595ud, obj);
        } else {
            c0595ud.m();
            c0595ud.B();
        }
    }

    public final Serializable c(C0456pd c0456pd, JsonToken jsonToken) throws IOException {
        int iOrdinal = jsonToken.ordinal();
        if (iOrdinal == 5) {
            return c0456pd.R();
        }
        if (iOrdinal == 6) {
            return ToNumberPolicy.b.a(c0456pd);
        }
        if (iOrdinal == 7) {
            return Boolean.valueOf(c0456pd.J());
        }
        if (iOrdinal == 8) {
            c0456pd.P();
            return null;
        }
        throw new IllegalStateException("Unexpected token: " + jsonToken);
    }
}
