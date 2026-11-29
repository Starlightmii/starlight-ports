package com.oplus.systemui.plugins.r8;

import androidx.lifecycle.Lifecycle$Event;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.x6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0672x6 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public C0672x6(HashMap map) {
        this.b = map;
        for (Map.Entry entry : map.entrySet()) {
            Lifecycle$Event lifecycle$Event = (Lifecycle$Event) entry.getValue();
            List arrayList = (List) this.a.get(lifecycle$Event);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.a.put(lifecycle$Event, arrayList);
            }
            arrayList.add((C0700y6) entry.getKey());
        }
    }

    public static void a(List list, InterfaceC0457pe interfaceC0457pe, Lifecycle$Event lifecycle$Event, InterfaceC0429oe interfaceC0429oe) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                C0700y6 c0700y6 = (C0700y6) list.get(size);
                c0700y6.getClass();
                try {
                    int i = c0700y6.a;
                    Method method = c0700y6.b;
                    if (i == 0) {
                        method.invoke(interfaceC0429oe, null);
                    } else if (i == 1) {
                        method.invoke(interfaceC0429oe, interfaceC0457pe);
                    } else if (i == 2) {
                        method.invoke(interfaceC0429oe, interfaceC0457pe, lifecycle$Event);
                    }
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                } catch (InvocationTargetException e2) {
                    throw new RuntimeException("Failed to call observer method", e2.getCause());
                }
            }
        }
    }
}
