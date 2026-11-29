package pb;

import a8.e;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.rom.sdk.comm.util.c;
import com.oplus.drs.track.ITrackEventCallBack;
import java.util.ArrayList;
import jc.i;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class b extends com.oplus.drs.track.impl.b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f12567o;

    public b(long j2) {
        super("DirectTrackApiImpl", j2);
        this.f12567o = j2;
    }

    public static boolean f(String str) {
        return str == null || str.length() == 0 || str.equals("0000");
    }

    @Override // com.oplus.drs.track.impl.b
    public final void d(i iVar) {
        com.coloros.operationmanual.sdk.b bVar = new com.coloros.operationmanual.sdk.b(7);
        if (j.b(Looper.myLooper(), Looper.getMainLooper())) {
            bVar.run();
        } else {
            new Handler(Looper.getMainLooper()).post(bVar);
        }
        Log.i("DirectTrackApiImpl", "DirectTrackApiImpl initialized for appId=" + this.f12567o);
    }

    @Override // com.oplus.drs.track.impl.b
    public final void e(OTrackEvent oTrackEvent, ITrackEventCallBack iTrackEventCallBack) {
        oTrackEvent.pkgName = e.s().getPackageName();
        try {
            Context contextS = e.s();
            String str = oTrackEvent.duid;
            if (str == null || str.length() == 0) {
                oTrackEvent.duid = c.e(contextS);
            }
            String str2 = oTrackEvent.ouid;
            if (str2 == null || str2.length() == 0) {
                oTrackEvent.ouid = c.h(contextS);
            }
            if (f(oTrackEvent.duid) || f(oTrackEvent.ouid)) {
                c.d(contextS);
                if (f(oTrackEvent.duid)) {
                    oTrackEvent.duid = c.e(contextS);
                }
                if (f(oTrackEvent.ouid)) {
                    oTrackEvent.ouid = c.h(contextS);
                }
            }
        } catch (Throwable th) {
            Log.w("DirectTrackApiImpl", "fillDeviceIds failed: " + th.getMessage());
        }
        Log.d("DirectTrackApiImpl", "Direct track: eventGroup=" + oTrackEvent.getEventGroup() + ", eventId=" + oTrackEvent.getEventId());
        com.oplus.drs.track.routing.remote.b bVar = new com.oplus.drs.track.routing.remote.b(oTrackEvent, iTrackEventCallBack);
        k9.a.k().getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(oTrackEvent);
        k9.a.p(arrayList, bVar);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void flush() {
        if (this.d) {
            Log.i("DirectTrackApiImpl", "Direct mode: flush is not supported in direct mode.");
        } else {
            Log.e("DirectTrackApiImpl", "DrsSdk not init, init() first");
        }
    }
}
