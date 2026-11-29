package com.oplus.systemui.plugins.r8;

import com.oplus.vfxsdk.common.UniformType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.e6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0142e6 {
    public String a = "";
    public UniformType b = UniformType.h;
    public Object c;
    public boolean d;
    public InterfaceC0622vc e;

    public static Object b(Object obj) {
        if (TypeIntrinsics.isMutableList(obj)) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(I6.W(list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                arrayList.add(next != null ? b(next) : null);
            }
            return arrayList;
        }
        if (!TypeIntrinsics.isMutableMap(obj)) {
            if (!(obj instanceof Object[])) {
                return obj;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr = (Object[]) obj;
            ArrayList arrayList2 = new ArrayList(objArr.length);
            int length = objArr.length;
            for (int i = 0; i < length; i++) {
                Object obj2 = objArr[i];
                arrayList2.add(obj2 != null ? b(obj2) : null);
            }
            return arrayList2.toArray(new Object[0]);
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        Set<Map.Entry> setEntrySet = ((Map) obj).entrySet();
        int iH = kotlin.collections.a.H(I6.W(setEntrySet));
        if (iH < 16) {
            iH = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iH);
        for (Map.Entry entry : setEntrySet) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            linkedHashMap.put(key, value != null ? b(value) : null);
        }
        return linkedHashMap;
    }

    public final void a(int i, Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        switch (this.b.ordinal()) {
            case 0:
                if (this.c == null) {
                    this.c = new float[2];
                }
                Object obj = this.c;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.FloatArray");
                ((float[]) obj)[i] = ((Float) value).floatValue();
                break;
            case 1:
                if (this.c == null) {
                    this.c = new float[3];
                }
                Object obj2 = this.c;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.FloatArray");
                ((float[]) obj2)[i] = ((Float) value).floatValue();
                break;
            case 2:
            case 3:
                if (this.c == null) {
                    this.c = new float[4];
                }
                Object obj3 = this.c;
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.FloatArray");
                ((float[]) obj3)[i] = ((Float) value).floatValue();
                break;
            case 4:
                this.c = Integer.valueOf(Math.round(((Float) value).floatValue()));
                break;
            case 5:
            case 6:
                this.c = (Float) value;
                break;
            default:
                this.c = value;
                break;
        }
        InterfaceC0622vc interfaceC0622vc = this.e;
        if (interfaceC0622vc != null) {
            String str = this.a;
            Object obj4 = this.c;
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Any");
            interfaceC0622vc.f(obj4, str);
        }
    }

    public final Object c(int i) {
        float fFloatValue;
        switch (this.b.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 3:
                Object obj = this.c;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.FloatArray");
                return Float.valueOf(((float[]) obj)[i]);
            case 4:
                Object obj2 = this.c;
                if (!(obj2 instanceof Integer)) {
                    return 0;
                }
                Intrinsics.checkNotNull(obj2);
                return obj2;
            case 5:
            case 6:
                Object obj3 = this.c;
                if (obj3 instanceof Float) {
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Float");
                    fFloatValue = ((Float) obj3).floatValue();
                } else if (obj3 instanceof Number) {
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Number");
                    fFloatValue = ((Number) obj3).floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                return Float.valueOf(fFloatValue);
            default:
                return new Object();
        }
    }

    public final void d(Object values) {
        Intrinsics.checkNotNullParameter(values, "values");
        this.c = values;
    }
}
