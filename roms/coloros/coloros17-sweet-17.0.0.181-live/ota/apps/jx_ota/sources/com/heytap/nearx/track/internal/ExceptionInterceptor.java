package com.heytap.nearx.track.internal;

import android.text.TextUtils;
import android.util.Log;
import com.heytap.nearx.track.IExceptionProcess;
import com.heytap.nearx.track.internal.db.ExceptionEntity;
import com.heytap.nearx.visulization_assist.TrackField;
import com.heytap.nearx.visulization_assist.TrackSerializable;
import java.lang.reflect.Field;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ExceptionInterceptor {
    private IExceptionProcess mExceptionProcess;
    private long mModuleId;
    private String mThrowable;

    public ExceptionInterceptor(long j2, IExceptionProcess iExceptionProcess) {
        this.mModuleId = j2;
        this.mExceptionProcess = iExceptionProcess;
    }

    private JSONObject convertToJson(TrackSerializable trackSerializable) throws JSONException, IllegalAccessException {
        if (trackSerializable == null) {
            return null;
        }
        Class<?> superclass = trackSerializable.getClass();
        JSONObject jSONObject = new JSONObject();
        do {
            for (Field field : superclass.getDeclaredFields()) {
                TrackField trackField = (TrackField) field.getAnnotation(TrackField.class);
                if (trackField != null) {
                    String strValue = trackField.value();
                    if (TextUtils.isEmpty(strValue)) {
                        strValue = field.getName();
                    }
                    field.setAccessible(true);
                    jSONObject.put(strValue, String.valueOf(field.get(trackSerializable)));
                }
            }
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                break;
            }
        } while (superclass != Object.class);
        return jSONObject;
    }

    public boolean filter(Thread thread, Throwable th) {
        this.mThrowable = Log.getStackTraceString(th);
        return this.mExceptionProcess.filter(thread, th);
    }

    public IExceptionProcess getExceptionProcess() {
        return this.mExceptionProcess;
    }

    public ExceptionEntity obtainExceptionEntity() {
        ExceptionEntity exceptionEntity = new ExceptionEntity();
        exceptionEntity.moduleId = this.mModuleId;
        try {
            exceptionEntity.kvProperties = convertToJson(this.mExceptionProcess.getKvProperties()).toString();
        } catch (Exception unused) {
        }
        exceptionEntity.moduleVersion = this.mExceptionProcess.getModuleVersion();
        String str = this.mThrowable;
        exceptionEntity.exception = str;
        exceptionEntity.md5 = MD5Util.getMD5String(str);
        exceptionEntity.eventTime = System.currentTimeMillis();
        return exceptionEntity;
    }
}
