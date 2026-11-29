package com.pantanal.server.content.utils;

import android.text.TextUtils;
import android.util.ArrayMap;
import com.google.gson.JsonSyntaxException;
import com.oplus.systemui.plugins.r8.AbstractC0716ym;
import com.oplus.systemui.plugins.r8.C0313ka;
import com.oplus.systemui.plugins.r8.C0606uo;
import com.oplus.systemui.plugins.r8.C0696y2;
import com.oplus.systemui.plugins.r8.Go;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Tb;
import com.pantanal.server.content.recommendlist.ServiceInfo;
import java.io.StringReader;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final InterfaceC0206ge a = kotlin.a.b(new Function0<Tb>() { // from class: com.pantanal.server.content.utils.GsonUtil$gson$2
        @Override // kotlin.jvm.functions.Function0
        public final Tb invoke() {
            C0313ka c0313ka = C0313ka.d;
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            LinkedList linkedList = new LinkedList();
            C0696y2 c0696y2 = new C0696y2();
            Go go = new Go(ArrayMap.class);
            arrayList.add(new C0606uo(c0696y2, go, go.b == go.a));
            ArrayList arrayList3 = new ArrayList(arrayList2.size() + arrayList.size() + 3);
            arrayList3.addAll(arrayList);
            Collections.reverse(arrayList3);
            ArrayList arrayList4 = new ArrayList(arrayList2);
            Collections.reverse(arrayList4);
            arrayList3.addAll(arrayList4);
            boolean z = AbstractC0716ym.a;
            HashMap map2 = new HashMap(map);
            new ArrayList(arrayList);
            new ArrayList(arrayList2);
            return new Tb(c0313ka, map2, arrayList3, new ArrayList(linkedList));
        }
    });

    public static final List a(String str) {
        Object value = a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-gson>(...)");
        Tb tb = (Tb) value;
        Type[] typeArr = {ServiceInfo.class};
        TypeVariable[] typeParameters = List.class.getTypeParameters();
        int length = typeParameters.length;
        if (1 != length) {
            throw new IllegalArgumentException(List.class.getName() + " requires " + length + " type arguments, but got 1");
        }
        for (int i = 0; i < length; i++) {
            Type type = typeArr[i];
            Class<?> clsE = com.google.gson.internal.a.e(type);
            TypeVariable typeVariable = typeParameters[i];
            for (Type type2 : typeVariable.getBounds()) {
                if (!com.google.gson.internal.a.e(type2).isAssignableFrom(clsE)) {
                    throw new IllegalArgumentException("Type argument " + type + " does not satisfy bounds for type variable " + typeVariable + " declared by " + List.class);
                }
            }
        }
        Type typeA = com.google.gson.internal.a.a(com.google.gson.internal.a.f(typeArr));
        com.google.gson.internal.a.e(typeA);
        typeA.hashCode();
        tb.getClass();
        return (List) (str == null ? null : tb.d(new StringReader(str), new Go(typeA)));
    }

    public static final Object b(String str, Type type) {
        try {
            if (!TextUtils.isEmpty(str)) {
                Object value = a.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-gson>(...)");
                Tb tb = (Tb) value;
                tb.getClass();
                Go go = new Go(type);
                if (str == null) {
                    return null;
                }
                return tb.d(new StringReader(str), go);
            }
        } catch (JsonSyntaxException | Exception unused) {
        }
        return null;
    }

    public static final String c(Object obj) {
        try {
            Object value = a.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-gson>(...)");
            String strJ = ((Tb) value).j(obj);
            Intrinsics.checkNotNullExpressionValue(strJ, "{\n            gson.toJson(obj)\n        }");
            return strJ;
        } catch (Exception unused) {
            return "";
        }
    }
}
