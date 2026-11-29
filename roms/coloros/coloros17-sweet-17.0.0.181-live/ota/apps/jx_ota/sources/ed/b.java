package ed;

import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import com.oplus.drs.track.TrackApi;
import n8.h;
import n8.l;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f8751a;

    public static void a(Intent intent) {
        Object obj;
        l.c("ObusUtil", "handleUploadMainlineSession");
        JSONObject jSONObject = new JSONObject();
        try {
            String stringExtra = intent.getStringExtra("event_id");
            l.c("ObusUtil", "Using event_id: " + stringExtra);
            Bundle extras = intent.getExtras();
            if (extras != null) {
                for (String str : extras.keySet()) {
                    if (!"event_id".equals(str) && (obj = extras.get(str)) != null && (!(obj instanceof String) || !((String) obj).isEmpty())) {
                        jSONObject.put(str, obj);
                    }
                }
            }
            TrackApi.getInstance(Long.parseLong("148100")).track("Mainline_Record", stringExtra, jSONObject);
        } catch (JSONException e3) {
            throw new RuntimeException(e3);
        }
    }

    public static void b(Application application) {
        l.c("ObusUtil", "initTrackApi");
        if (h.I() && !f8751a) {
            String strC = h.C();
            TrackApi.enableNetRequest(true);
            TrackApi.staticInit(application, new TrackApi.StaticConfig.Builder(strC).enableLog(l.f11878b).forceJsonSerialization(true).build());
            TrackApi.getInstance(Long.parseLong("148100")).init(new TrackApi.Config.Builder("2342", "MurN7Nd8DnogL3WcuWLadNL57xQgZVnn").build());
        }
        f8751a = true;
    }
}
