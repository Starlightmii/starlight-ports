package com.oplus.systemui.plugins.r8;

import com.google.gson.JsonIOException;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.xj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0685xj extends AbstractC0657wj {
    public final InterfaceC0348lh b;

    public C0685xj(InterfaceC0348lh interfaceC0348lh, LinkedHashMap linkedHashMap) {
        super(linkedHashMap);
        this.b = interfaceC0348lh;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0657wj
    public final Object c() {
        return this.b.m();
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0657wj
    public final Object d(Object obj) {
        return obj;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0657wj
    public final void e(Object obj, C0456pd c0456pd, C0629vj c0629vj) throws IllegalAccessException {
        Object objA = c0629vj.h.a(c0456pd);
        if (objA == null && c0629vj.k) {
            return;
        }
        Field field = c0629vj.b;
        if (c0629vj.l) {
            throw new JsonIOException(com.heytap.log.a.B("Cannot set value of 'static final' ", AbstractC0601uj.d(field, false)));
        }
        field.set(obj, objA);
    }
}
