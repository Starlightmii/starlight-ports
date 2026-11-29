package com.oplus.systemui.plugins.r8;

import android.text.TextUtils;
import com.heytap.statistics.NearMeStatistics;
import com.heytap.statistics.event.CustomEvent;
import java.lang.reflect.Field;
import java.util.HashMap;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ca, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0091ca extends AbstractC0423o8 {
    public static HashMap O(C0146ea c0146ea) {
        if (c0146ea == null) {
            return null;
        }
        HashMap map = new HashMap();
        Class<C0146ea> superclass = C0146ea.class;
        do {
            for (Field field : superclass.getDeclaredFields()) {
                InterfaceC0105co interfaceC0105co = (InterfaceC0105co) field.getAnnotation(InterfaceC0105co.class);
                if (interfaceC0105co != null) {
                    String strValue = interfaceC0105co.value();
                    if (TextUtils.isEmpty(strValue)) {
                        strValue = field.getName();
                    }
                    field.setAccessible(true);
                    map.put(strValue, String.valueOf(field.get(c0146ea)));
                }
            }
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                break;
            }
        } while (superclass != Object.class);
        return map;
    }

    public final boolean P(C0146ea c0146ea) {
        try {
            NearMeStatistics.onBaseEvent(fr.u, (int) c0146ea.moduleId, new CustomEvent("01_0000", "01_0000_01", O(c0146ea)));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
