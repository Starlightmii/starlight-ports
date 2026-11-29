package org.apache.commons.lang3.builder;

import com.google.common.math.o;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends c {
    /* JADX WARN: Code duplicated, block: B:13:0x0040  */
    public final void a(Class cls) {
        boolean z10;
        boolean zIsArray = cls.isArray();
        StringBuffer stringBuffer = this.f12354a;
        ToStringStyle toStringStyle = this.c;
        Object obj = this.f12355b;
        if (zIsArray) {
            toStringStyle.reflectionAppendArrayDetail(stringBuffer, null, obj);
            return;
        }
        Field[] declaredFields = cls.getDeclaredFields();
        Comparator comparatorComparing = Comparator.comparing(new o(3));
        if (declaredFields != null) {
            Arrays.sort(declaredFields, comparatorComparing);
        }
        AccessibleObject.setAccessible(declaredFields, true);
        for (Field field : declaredFields) {
            String name = field.getName();
            if (field.getName().indexOf(36) != -1 || Modifier.isTransient(field.getModifiers()) || Modifier.isStatic(field.getModifiers())) {
                z10 = false;
            } else if (org.apache.commons.lang3.e.c(null)) {
                z10 = !field.isAnnotationPresent(d.class);
            } else if (Arrays.binarySearch((Object[]) null, field.getName()) >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                try {
                    toStringStyle.append(stringBuffer, name, field.get(obj), Boolean.valueOf(!field.isAnnotationPresent(e.class)));
                } catch (IllegalAccessException e3) {
                    throw new IllegalStateException(e3);
                }
            }
        }
    }

    @Override // org.apache.commons.lang3.builder.c
    public final String toString() {
        Object obj = this.f12355b;
        if (obj == null) {
            return this.c.getNullText();
        }
        if (Stream.empty().anyMatch(new org.apache.commons.lang3.a(1))) {
            ToStringStyle.unregister(obj);
            throw new IllegalStateException("includeFieldNames and excludeFieldNames must not intersect");
        }
        Class<?> superclass = obj.getClass();
        a(superclass);
        while (superclass.getSuperclass() != null) {
            superclass = superclass.getSuperclass();
            a(superclass);
        }
        return super.toString();
    }
}
