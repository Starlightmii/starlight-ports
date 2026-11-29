package com.oplus.systemui.plugins.r8;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
public final class G6 implements Ao {
    public final /* synthetic */ int b;
    public final C0667x1 c;

    public /* synthetic */ G6(C0667x1 c0667x1, int i) {
        this.b = i;
        this.c = c0667x1;
    }

    public static AbstractC0746zo b(C0667x1 c0667x1, Tb tb, Go go, InterfaceC0288jd interfaceC0288jd) {
        AbstractC0746zo abstractC0746zoA;
        Object objM = c0667x1.i(new Go(interfaceC0288jd.value())).m();
        boolean zNullSafe = interfaceC0288jd.nullSafe();
        if (objM instanceof AbstractC0746zo) {
            abstractC0746zoA = (AbstractC0746zo) objM;
        } else if (objM instanceof Ao) {
            abstractC0746zoA = ((Ao) objM).a(tb, go);
        } else {
            if (!(objM instanceof C0696y2)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objM.getClass().getName() + " as a @JsonAdapter for " + com.google.gson.internal.a.h(go.b) + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            C0634vo c0634vo = new C0634vo(objM != null ? (C0696y2) objM : null, tb, go, null, zNullSafe);
            zNullSafe = false;
            abstractC0746zoA = c0634vo;
        }
        return (abstractC0746zoA == null || !zNullSafe) ? abstractC0746zoA : new C0688xm(abstractC0746zoA, 3);
    }

    @Override // com.oplus.systemui.plugins.r8.Ao
    public final AbstractC0746zo a(Tb tb, Go go) {
        Type[] actualTypeArguments;
        Type type = Object.class;
        C0667x1 c0667x1 = this.c;
        switch (this.b) {
            case 0:
                Class cls = go.a;
                if (!Collection.class.isAssignableFrom(cls)) {
                    return null;
                }
                Type type2 = go.b;
                if (type2 instanceof WildcardType) {
                    type2 = ((WildcardType) type2).getUpperBounds()[0];
                }
                fr.g(Collection.class.isAssignableFrom(cls));
                Type typeG = com.google.gson.internal.a.g(type2, cls, com.google.gson.internal.a.d(type2, cls, Collection.class), new HashMap());
                type = typeG instanceof ParameterizedType ? ((ParameterizedType) typeG).getActualTypeArguments()[0] : Object.class;
                return new D2(tb, type, tb.f(new Go(type)), c0667x1.i(go));
            case 1:
                InterfaceC0288jd interfaceC0288jd = (InterfaceC0288jd) go.a.getAnnotation(InterfaceC0288jd.class);
                if (interfaceC0288jd == null) {
                    return null;
                }
                return b(c0667x1, tb, go, interfaceC0288jd);
            default:
                Class cls2 = go.a;
                if (!Map.class.isAssignableFrom(cls2)) {
                    return null;
                }
                Type type3 = go.b;
                if (type3 == Properties.class) {
                    actualTypeArguments = new Type[]{String.class, String.class};
                } else {
                    if (type3 instanceof WildcardType) {
                        type3 = ((WildcardType) type3).getUpperBounds()[0];
                    }
                    fr.g(Map.class.isAssignableFrom(cls2));
                    Type typeG2 = com.google.gson.internal.a.g(type3, cls2, com.google.gson.internal.a.d(type3, cls2, Map.class), new HashMap());
                    actualTypeArguments = typeG2 instanceof ParameterizedType ? ((ParameterizedType) typeG2).getActualTypeArguments() : new Type[]{type, type};
                }
                Type type4 = actualTypeArguments[0];
                AbstractC0746zo abstractC0746zoF = (type4 == Boolean.TYPE || type4 == Boolean.class) ? Fo.c : tb.f(new Go(type4));
                AbstractC0746zo abstractC0746zoF2 = tb.f(new Go(actualTypeArguments[1]));
                InterfaceC0348lh interfaceC0348lhI = c0667x1.i(go);
                Type[] typeArr = actualTypeArguments;
                return new Uf(this, tb, typeArr[0], abstractC0746zoF, typeArr[1], abstractC0746zoF2, interfaceC0348lhI);
        }
    }
}
