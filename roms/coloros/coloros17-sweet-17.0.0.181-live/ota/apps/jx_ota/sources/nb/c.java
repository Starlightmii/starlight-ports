package nb;

import com.oplus.drs.track.TrackApi;
import com.oplus.drs.track.init.m;
import com.oplus.drs.track.routing.TrackApiRouter;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f11903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f11904b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f11905e;
    public static final Object c = new Object();
    public static final ArrayList d = new ArrayList(4);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final te.a f11906f = new te.a(20);

    public static void a(String str, JSONObject jSONObject) {
        synchronized (c) {
            d.add(new b(str, jSONObject));
            if (!f11905e) {
                f11905e = true;
                te.a aVar = f11906f;
                if (aVar == null) {
                    CopyOnWriteArrayList copyOnWriteArrayList = mb.a.f11560a;
                } else {
                    mb.a.f11560a.add(aVar);
                }
            }
        }
        com.oplus.drs.rom.sdk.comm.log.c.b("ClientVisitHelper", "AppModuleId not ready, cache preset event: ".concat(str), new Object[0]);
    }

    public static void b() {
        Object obj = c;
        synchronized (obj) {
            ArrayList arrayList = d;
            if (arrayList.isEmpty()) {
                return;
            }
            com.oplus.drs.rom.sdk.comm.log.c.b("ClientVisitHelper", "retryFlushPendingEvents after SDK init", new Object[0]);
            synchronized (obj) {
                if (arrayList.isEmpty()) {
                    f11905e = false;
                    return;
                }
                ArrayList arrayList2 = new ArrayList(arrayList);
                arrayList.clear();
                f11905e = false;
                TrackApi.Companion.getClass();
                if (!m.e()) {
                    synchronized (obj) {
                        arrayList.addAll(0, arrayList2);
                    }
                    com.oplus.drs.rom.sdk.comm.log.c.b("ClientVisitHelper", "SDK not init yet, keep " + arrayList2.size() + " preset events cached", new Object[0]);
                    return;
                }
                TrackApi instanceForApp = TrackApiRouter.f7871a.getInstanceForApp();
                if (instanceForApp == null) {
                    synchronized (obj) {
                        arrayList.addAll(0, arrayList2);
                        if (!f11905e) {
                            f11905e = true;
                            te.a aVar = f11906f;
                            if (aVar == null) {
                                CopyOnWriteArrayList copyOnWriteArrayList = mb.a.f11560a;
                            } else {
                                mb.a.f11560a.add(aVar);
                            }
                        }
                    }
                    return;
                }
                int size = arrayList2.size();
                for (int i9 = 0; i9 < size; i9++) {
                    b bVar = (b) arrayList2.get(i9);
                    instanceForApp.track("$preset_event", bVar.f11901a, bVar.f11902b);
                }
                com.oplus.drs.rom.sdk.comm.log.c.b("ClientVisitHelper", "flush preset events success, size=" + arrayList2.size(), new Object[0]);
            }
        }
    }

    public static void c(String str, JSONObject jSONObject) {
        TrackApi.Companion.getClass();
        if (!m.e()) {
            a(str, jSONObject);
            return;
        }
        TrackApi instanceForApp = TrackApiRouter.f7871a.getInstanceForApp();
        if (instanceForApp == null) {
            a(str, jSONObject);
        } else {
            instanceForApp.track("$preset_event", str, jSONObject);
        }
    }
}
