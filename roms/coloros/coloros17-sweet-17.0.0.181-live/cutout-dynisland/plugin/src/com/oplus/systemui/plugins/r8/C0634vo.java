package com.oplus.systemui.plugins.r8;

import android.util.ArrayMap;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.vo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0634vo extends AbstractC0603ul {
    public final C0696y2 a;
    public final Tb b;
    public final Go c;
    public final C0606uo d;
    public final C0248i0 e = new C0248i0(13, this);
    public final boolean f;
    public volatile AbstractC0746zo g;

    public C0634vo(C0696y2 c0696y2, Tb tb, Go go, C0606uo c0606uo, boolean z) {
        this.a = c0696y2;
        this.b = tb;
        this.c = go;
        this.d = c0606uo;
        this.f = z;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0746zo
    public final Object a(C0456pd c0456pd) {
        boolean z;
        Object json;
        Object objB;
        if (this.a == null) {
            AbstractC0746zo abstractC0746zoG = this.g;
            if (abstractC0746zoG == null) {
                abstractC0746zoG = this.b.g(this.d, this.c);
                this.g = abstractC0746zoG;
            }
            return abstractC0746zoG.a(c0456pd);
        }
        try {
            try {
                c0456pd.T();
                try {
                    json = (AbstractC0344ld) Fo.z.a(c0456pd);
                } catch (EOFException e) {
                    e = e;
                    z = false;
                    if (!z) {
                        throw new JsonSyntaxException(e);
                    }
                    json = C0372md.b;
                }
            } catch (EOFException e2) {
                e = e2;
                z = true;
            }
            if (this.f) {
                json.getClass();
                if (json instanceof C0372md) {
                    return null;
                }
            }
            Type typeOfT = this.c.b;
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
            C0248i0 context = this.e;
            Intrinsics.checkNotNullParameter(context, "context");
            ArrayMap arrayMap = new ArrayMap();
            json.getClass();
            if (!(json instanceof C0400nd)) {
                throw new IllegalStateException("Not a JSON Object: " + json);
            }
            Iterator it = ((com.google.gson.internal.b) ((C0400nd) json).b.entrySet()).iterator();
            while (((com.google.gson.internal.d) it).hasNext()) {
                C0736ze c0736zeA = ((C0708ye) it).a();
                Intrinsics.checkNotNullExpressionValue(c0736zeA, "jsonObject.entrySet()");
                String str = (String) c0736zeA.getKey();
                AbstractC0344ld abstractC0344ld = (AbstractC0344ld) c0736zeA.getValue();
                Tb tb = ((C0634vo) context.c).b;
                tb.getClass();
                Go go = new Go(Object.class);
                if (abstractC0344ld == null) {
                    objB = null;
                } else {
                    C0511rd c0511rd = new C0511rd(C0511rd.u);
                    c0511rd.q = new Object[32];
                    c0511rd.r = 0;
                    c0511rd.s = new String[32];
                    c0511rd.t = new int[32];
                    c0511rd.h0(abstractC0344ld);
                    objB = tb.b(c0511rd, go);
                }
                arrayMap.put(str, objB);
            }
            return arrayMap;
        } catch (MalformedJsonException e3) {
            throw new JsonSyntaxException(e3);
        } catch (IOException e4) {
            throw new JsonIOException(e4);
        } catch (NumberFormatException e5) {
            throw new JsonSyntaxException(e5);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0746zo
    public final void b(C0595ud c0595ud, Object obj) {
        AbstractC0746zo abstractC0746zoG = this.g;
        if (abstractC0746zoG == null) {
            abstractC0746zoG = this.b.g(this.d, this.c);
            this.g = abstractC0746zoG;
        }
        abstractC0746zoG.b(c0595ud, obj);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0603ul
    public final AbstractC0746zo c() {
        AbstractC0746zo abstractC0746zo = this.g;
        if (abstractC0746zo != null) {
            return abstractC0746zo;
        }
        AbstractC0746zo abstractC0746zoG = this.b.g(this.d, this.c);
        this.g = abstractC0746zoG;
        return abstractC0746zoG;
    }
}
