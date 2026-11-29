package com.oplus.systemui.plugins.r8;

import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class Uf extends AbstractC0746zo {
    public final Bo a;
    public final Bo b;
    public final InterfaceC0348lh c;
    public final /* synthetic */ G6 d;

    public Uf(G6 g6, Tb tb, Type type, AbstractC0746zo abstractC0746zo, Type type2, AbstractC0746zo abstractC0746zo2, InterfaceC0348lh interfaceC0348lh) {
        this.d = g6;
        this.a = new Bo(tb, abstractC0746zo, type);
        this.b = new Bo(tb, abstractC0746zo2, type2);
        this.c = interfaceC0348lh;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0746zo
    public final Object a(C0456pd c0456pd) throws IOException {
        JsonToken jsonTokenT = c0456pd.T();
        if (jsonTokenT == JsonToken.j) {
            c0456pd.P();
            return null;
        }
        Map map = (Map) this.c.m();
        JsonToken jsonToken = JsonToken.b;
        Bo bo = this.b;
        Bo bo2 = this.a;
        AbstractC0746zo abstractC0746zo = (AbstractC0746zo) bo.c;
        AbstractC0746zo abstractC0746zo2 = (AbstractC0746zo) bo2.c;
        if (jsonTokenT == jsonToken) {
            c0456pd.a();
            while (c0456pd.G()) {
                c0456pd.a();
                Object objA = abstractC0746zo2.a(c0456pd);
                if (map.put(objA, abstractC0746zo.a(c0456pd)) != null) {
                    throw new JsonSyntaxException("duplicate key: " + objA);
                }
                c0456pd.A();
            }
            c0456pd.A();
            return map;
        }
        c0456pd.b();
        while (c0456pd.G()) {
            P3.l.getClass();
            if (c0456pd instanceof C0511rd) {
                C0511rd c0511rd = (C0511rd) c0456pd;
                c0511rd.b0(JsonToken.f);
                Map.Entry entry = (Map.Entry) ((Iterator) c0511rd.f0()).next();
                c0511rd.h0(entry.getValue());
                c0511rd.h0(new C0428od((String) entry.getKey()));
            } else {
                int iP = c0456pd.i;
                if (iP == 0) {
                    iP = c0456pd.p();
                }
                if (iP == 13) {
                    c0456pd.i = 9;
                } else if (iP == 12) {
                    c0456pd.i = 8;
                } else {
                    if (iP != 14) {
                        throw new IllegalStateException("Expected a name but was " + c0456pd.T() + c0456pd.I());
                    }
                    c0456pd.i = 10;
                }
            }
            Object objA2 = abstractC0746zo2.a(c0456pd);
            if (map.put(objA2, abstractC0746zo.a(c0456pd)) != null) {
                throw new JsonSyntaxException("duplicate key: " + objA2);
            }
        }
        c0456pd.B();
        return map;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0746zo
    public final void b(C0595ud c0595ud, Object obj) throws IOException {
        Map map = (Map) obj;
        if (map == null) {
            c0595ud.E();
            return;
        }
        this.d.getClass();
        Bo bo = this.b;
        c0595ud.m();
        for (Map.Entry entry : map.entrySet()) {
            c0595ud.C(String.valueOf(entry.getKey()));
            bo.b(c0595ud, entry.getValue());
        }
        c0595ud.B();
    }
}
