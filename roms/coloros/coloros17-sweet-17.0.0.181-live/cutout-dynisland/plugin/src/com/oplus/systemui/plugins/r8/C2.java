package com.oplus.systemui.plugins.r8;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public final class C2 implements Ao {
    public final /* synthetic */ int b;

    public /* synthetic */ C2(int i) {
        this.b = i;
    }

    @Override // com.oplus.systemui.plugins.r8.Ao
    public final AbstractC0746zo a(Tb tb, Go go) {
        switch (this.b) {
            case 0:
                Type type = go.b;
                boolean z = type instanceof GenericArrayType;
                if (!z && (!(type instanceof Class) || !((Class) type).isArray())) {
                    return null;
                }
                Type genericComponentType = z ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
                return new D2(tb, tb.f(new Go(genericComponentType)), com.google.gson.internal.a.e(genericComponentType));
            case 1:
                if (go.a == Date.class) {
                    return new C0660wm(2);
                }
                return null;
            case 2:
                if (go.a == Object.class) {
                    return new C0376mh(tb);
                }
                return null;
            case 3:
                if (go.a == java.sql.Date.class) {
                    return new C0660wm(0);
                }
                return null;
            case 4:
                if (go.a == Time.class) {
                    return new C0660wm(1);
                }
                return null;
            case 5:
                if (go.a != Timestamp.class) {
                    return null;
                }
                tb.getClass();
                return new C0688xm(tb.f(new Go(Date.class)), 0);
            default:
                Class superclass = go.a;
                if (!Enum.class.isAssignableFrom(superclass) || superclass == Enum.class) {
                    return null;
                }
                if (!superclass.isEnum()) {
                    superclass = superclass.getSuperclass();
                }
                return new Bo(superclass);
        }
    }
}
