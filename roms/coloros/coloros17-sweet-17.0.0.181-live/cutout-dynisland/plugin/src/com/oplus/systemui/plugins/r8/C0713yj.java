package com.oplus.systemui.plugins.r8;

import com.google.gson.JsonParseException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.yj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0713yj extends AbstractC0657wj {
    public static final HashMap e;
    public final Constructor b;
    public final Object[] c;
    public final HashMap d;

    static {
        HashMap map = new HashMap();
        map.put(Byte.TYPE, (byte) 0);
        map.put(Short.TYPE, (short) 0);
        map.put(Integer.TYPE, 0);
        map.put(Long.TYPE, 0L);
        map.put(Float.TYPE, Float.valueOf(0.0f));
        map.put(Double.TYPE, Double.valueOf(0.0d));
        map.put(Character.TYPE, (char) 0);
        map.put(Boolean.TYPE, Boolean.FALSE);
        e = map;
    }

    public C0713yj(Class cls, LinkedHashMap linkedHashMap) {
        super(linkedHashMap);
        this.d = new HashMap();
        AbstractC0510rc abstractC0510rc = AbstractC0601uj.a;
        Constructor constructorK = abstractC0510rc.k(cls);
        this.b = constructorK;
        AbstractC0601uj.e(constructorK);
        String[] strArrN = abstractC0510rc.n(cls);
        for (int i = 0; i < strArrN.length; i++) {
            this.d.put(strArrN[i], Integer.valueOf(i));
        }
        Class<?>[] parameterTypes = this.b.getParameterTypes();
        this.c = new Object[parameterTypes.length];
        for (int i2 = 0; i2 < parameterTypes.length; i2++) {
            this.c[i2] = e.get(parameterTypes[i2]);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0657wj
    public final Object c() {
        return (Object[]) this.c.clone();
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0657wj
    public final Object d(Object obj) {
        Object[] objArr = (Object[]) obj;
        Constructor constructor = this.b;
        try {
            return constructor.newInstance(objArr);
        } catch (IllegalAccessException e2) {
            AbstractC0510rc abstractC0510rc = AbstractC0601uj.a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e2);
        } catch (IllegalArgumentException | InstantiationException e3) {
            throw new RuntimeException("Failed to invoke constructor '" + AbstractC0601uj.b(constructor) + "' with args " + Arrays.toString(objArr), e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException("Failed to invoke constructor '" + AbstractC0601uj.b(constructor) + "' with args " + Arrays.toString(objArr), e4.getCause());
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0657wj
    public final void e(Object obj, C0456pd c0456pd, C0629vj c0629vj) {
        Object[] objArr = (Object[]) obj;
        HashMap map = this.d;
        String str = c0629vj.c;
        Integer num = (Integer) map.get(str);
        if (num == null) {
            throw new IllegalStateException("Could not find the index in the constructor '" + AbstractC0601uj.b(this.b) + "' for field with name '" + str + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
        }
        int iIntValue = num.intValue();
        Object objA = c0629vj.h.a(c0456pd);
        if (objA != null || !c0629vj.k) {
            objArr[iIntValue] = objA;
        } else {
            StringBuilder sbO = com.heytap.log.a.o("null is not allowed as value for record component '", str, "' of primitive type; at path ");
            sbO.append(c0456pd.D());
            throw new JsonParseException(sbO.toString());
        }
    }
}
