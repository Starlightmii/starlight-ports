package ac;

import android.text.TextUtils;
import com.oplus.nearx.track.internal.db.ExceptionEntity;
import java.lang.reflect.Field;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public zb.a f229b;
    public String c;

    public static JSONObject a(ExceptionEntity exceptionEntity) throws JSONException {
        if (exceptionEntity == null) {
            return null;
        }
        Class<?> superclass = exceptionEntity.getClass();
        JSONObject jSONObject = new JSONObject();
        do {
            for (Field field : superclass.getDeclaredFields()) {
                bc.a aVar = (bc.a) field.getAnnotation(bc.a.class);
                if (aVar != null) {
                    String strValue = aVar.value();
                    if (TextUtils.isEmpty(strValue)) {
                        strValue = field.getName();
                    }
                    field.setAccessible(true);
                    jSONObject.put(strValue, String.valueOf(field.get(exceptionEntity)));
                }
            }
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                break;
            }
        } while (superclass != Object.class);
        return jSONObject;
    }
}
