package com.heytap.nearx.track.internal;

import android.text.TextUtils;
import com.heytap.nearx.track.ExceptionAdapter;
import com.heytap.nearx.track.internal.db.ExceptionEntity;
import com.heytap.nearx.visulization_assist.TrackField;
import com.heytap.nearx.visulization_assist.TrackSerializable;
import com.heytap.statistics.NearMeStatistics;
import com.heytap.statistics.event.CustomEvent;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class ExceptionAdapterV1 extends ExceptionAdapter {

    public static class Holder {
        private static final ExceptionAdapterV1 INSTANCE = new ExceptionAdapterV1();

        private Holder() {
        }
    }

    private Map<String, String> convertToMap(TrackSerializable trackSerializable) throws IllegalAccessException {
        if (trackSerializable == null) {
            return null;
        }
        Class<?> superclass = trackSerializable.getClass();
        HashMap map = new HashMap();
        do {
            for (Field field : superclass.getDeclaredFields()) {
                TrackField trackField = (TrackField) field.getAnnotation(TrackField.class);
                if (trackField != null) {
                    String strValue = trackField.value();
                    if (TextUtils.isEmpty(strValue)) {
                        strValue = field.getName();
                    }
                    field.setAccessible(true);
                    map.put(strValue, String.valueOf(field.get(trackSerializable)));
                }
            }
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                break;
            }
        } while (superclass != Object.class);
        return map;
    }

    public static ExceptionAdapter getInstance() {
        return Holder.INSTANCE;
    }

    @Override // com.heytap.nearx.track.ExceptionAdapter
    public boolean recordException(ExceptionEntity exceptionEntity) {
        try {
            NearMeStatistics.onBaseEvent(ContextHelper.getAppContext(), (int) exceptionEntity.moduleId, new CustomEvent("01_0000", "01_0000_01", convertToMap(exceptionEntity)));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
