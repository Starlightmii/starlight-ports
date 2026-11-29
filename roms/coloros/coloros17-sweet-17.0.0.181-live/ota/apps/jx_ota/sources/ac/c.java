package ac;

import android.text.TextUtils;
import com.heytap.statistics.NearMeStatistics;
import com.heytap.statistics.event.CustomEvent;
import com.oplus.nearx.track.internal.db.ExceptionEntity;
import java.lang.reflect.Field;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c extends s4.a {
    public static HashMap k0(ExceptionEntity exceptionEntity) {
        if (exceptionEntity == null) {
            return null;
        }
        Class<?> superclass = exceptionEntity.getClass();
        HashMap map = new HashMap();
        do {
            for (Field field : superclass.getDeclaredFields()) {
                bc.a aVar = (bc.a) field.getAnnotation(bc.a.class);
                if (aVar != null) {
                    String strValue = aVar.value();
                    if (TextUtils.isEmpty(strValue)) {
                        strValue = field.getName();
                    }
                    field.setAccessible(true);
                    map.put(strValue, String.valueOf(field.get(exceptionEntity)));
                }
            }
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                break;
            }
        } while (superclass != Object.class);
        return map;
    }

    public final boolean l0(ExceptionEntity exceptionEntity) {
        try {
            NearMeStatistics.onBaseEvent(b.a(), (int) exceptionEntity.moduleId, new CustomEvent("01_0000", "01_0000_01", k0(exceptionEntity)));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
