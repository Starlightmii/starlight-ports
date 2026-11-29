package com.oplus.systemui.plugins.r8;

import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.wj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0657wj extends AbstractC0746zo {
    public final LinkedHashMap a;

    public AbstractC0657wj(LinkedHashMap linkedHashMap) {
        this.a = linkedHashMap;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0746zo
    public final Object a(C0456pd c0456pd) throws IOException {
        if (c0456pd.T() == JsonToken.j) {
            c0456pd.P();
            return null;
        }
        Object objC = c();
        try {
            c0456pd.b();
            while (c0456pd.G()) {
                C0629vj c0629vj = (C0629vj) this.a.get(c0456pd.N());
                if (c0629vj == null || !c0629vj.e) {
                    c0456pd.Z();
                } else {
                    e(objC, c0456pd, c0629vj);
                }
            }
            c0456pd.B();
            return d(objC);
        } catch (IllegalAccessException e) {
            AbstractC0510rc abstractC0510rc = AbstractC0601uj.a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
        } catch (IllegalStateException e2) {
            throw new JsonSyntaxException(e2);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0746zo
    public final void b(C0595ud c0595ud, Object obj) throws IOException {
        if (obj == null) {
            c0595ud.E();
            return;
        }
        c0595ud.m();
        try {
            Iterator it = this.a.values().iterator();
            while (it.hasNext()) {
                ((C0629vj) it.next()).a(c0595ud, obj);
            }
            c0595ud.B();
        } catch (IllegalAccessException e) {
            AbstractC0510rc abstractC0510rc = AbstractC0601uj.a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
        }
    }

    public abstract Object c();

    public abstract Object d(Object obj);

    public abstract void e(Object obj, C0456pd c0456pd, C0629vj c0629vj);
}
