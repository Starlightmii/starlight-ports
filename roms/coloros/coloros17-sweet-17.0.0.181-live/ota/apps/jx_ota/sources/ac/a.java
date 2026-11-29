package ac;

import android.util.Log;
import com.oplus.drs.track.TrackApi;
import com.oplus.drs.track.routing.TrackApiRouter;
import com.oplus.nearx.track.internal.db.ExceptionEntity;
import java.lang.reflect.Field;
import kotlin.jvm.internal.j;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class a extends s4.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f217i;

    public /* synthetic */ a(int i9) {
        this.f217i = i9;
    }

    public final boolean k0(ExceptionEntity entity) {
        switch (this.f217i) {
            case 0:
                a aVar = s4.a.f12973h;
                if (aVar == null) {
                    return b.f218a.l0(entity);
                }
                aVar.k0(entity);
                return true;
            default:
                j.g(entity, "entity");
                Log.v("s1", "crash ok");
                kb.b bVar = TrackApi.Companion;
                long j2 = entity.moduleId;
                bVar.getClass();
                TrackApi trackApiRouter = TrackApiRouter.f7871a.getInstance(j2);
                JSONObject jSONObject = new JSONObject();
                try {
                    Class<?> superclass = entity.getClass();
                    do {
                        Field[] declaredFields = superclass.getDeclaredFields();
                        j.f(declaredFields, "currentClazz.declaredFields");
                        for (Field field : declaredFields) {
                            bc.a aVar2 = (bc.a) field.getAnnotation(bc.a.class);
                            if (aVar2 != null) {
                                String strValue = aVar2.value();
                                if (strValue.length() == 0) {
                                    strValue = field.getName();
                                }
                                field.setAccessible(true);
                                jSONObject.put(strValue, field.get(entity));
                            }
                        }
                        superclass = superclass.getSuperclass();
                        j.e(superclass, "null cannot be cast to non-null type java.lang.Class<*>");
                    } while (!superclass.equals(Object.class));
                } catch (Throwable th) {
                    com.oplus.drs.rom.sdk.comm.log.c.g("JSON", "convertToJsonByTrackField", th, new Object[0]);
                }
                trackApiRouter.track("$preset_event", "$app_crash", jSONObject);
                com.oplus.drs.rom.sdk.comm.log.c.b("TrackCrash", "recordException----->" + entity.exception, new Object[0]);
                return true;
        }
    }
}
