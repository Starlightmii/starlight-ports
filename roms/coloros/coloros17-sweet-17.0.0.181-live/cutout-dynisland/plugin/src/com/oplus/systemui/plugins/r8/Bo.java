package com.oplus.systemui.plugins.r8;

import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.security.AccessController;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class Bo extends AbstractC0746zo {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;
    public final Object d;

    public Bo(Tb tb, AbstractC0746zo abstractC0746zo, Type type) {
        this.a = 0;
        this.b = tb;
        this.c = abstractC0746zo;
        this.d = type;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0746zo
    public final Object a(C0456pd c0456pd) throws IOException {
        switch (this.a) {
            case 0:
                return ((AbstractC0746zo) this.c).a(c0456pd);
            default:
                if (c0456pd.T() == JsonToken.j) {
                    c0456pd.P();
                    return null;
                }
                String strR = c0456pd.R();
                Enum r0 = (Enum) ((HashMap) this.b).get(strR);
                return r0 == null ? (Enum) ((HashMap) this.c).get(strR) : r0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    @Override // com.oplus.systemui.plugins.r8.AbstractC0746zo
    public final void b(C0595ud c0595ud, Object obj) throws IOException {
        AbstractC0746zo abstractC0746zoC;
        switch (this.a) {
            case 0:
                Type type = (Type) this.d;
                Type type2 = (obj == null || !((type instanceof Class) || (type instanceof TypeVariable))) ? type : obj.getClass();
                AbstractC0746zo abstractC0746zo = (AbstractC0746zo) this.c;
                if (type2 != type) {
                    AbstractC0746zo abstractC0746zoF = ((Tb) this.b).f(new Go(type2));
                    if (abstractC0746zoF instanceof AbstractC0657wj) {
                        AbstractC0746zo abstractC0746zo2 = abstractC0746zo;
                        while ((abstractC0746zo2 instanceof AbstractC0603ul) && (abstractC0746zoC = ((AbstractC0603ul) abstractC0746zo2).c()) != abstractC0746zo2) {
                            abstractC0746zo2 = abstractC0746zoC;
                        }
                        if (abstractC0746zo2 instanceof AbstractC0657wj) {
                            abstractC0746zo = abstractC0746zoF;
                        }
                    } else {
                        abstractC0746zo = abstractC0746zoF;
                    }
                }
                abstractC0746zo.b(c0595ud, obj);
                break;
            default:
                Enum r5 = (Enum) obj;
                c0595ud.K(r5 == null ? null : (String) ((HashMap) this.d).get(r5));
                break;
        }
    }

    public Bo(Class cls) {
        this.a = 1;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        try {
            for (Field field : (Field[]) AccessController.doPrivileged(new Eo(cls))) {
                Enum r4 = (Enum) field.get(null);
                String strName = r4.name();
                String string = r4.toString();
                InterfaceC0631vl interfaceC0631vl = (InterfaceC0631vl) field.getAnnotation(InterfaceC0631vl.class);
                if (interfaceC0631vl != null) {
                    strName = interfaceC0631vl.value();
                    for (String str : interfaceC0631vl.alternate()) {
                        ((HashMap) this.b).put(str, r4);
                    }
                }
                ((HashMap) this.b).put(strName, r4);
                ((HashMap) this.c).put(string, r4);
                ((HashMap) this.d).put(r4, strName);
            }
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        }
    }
}
