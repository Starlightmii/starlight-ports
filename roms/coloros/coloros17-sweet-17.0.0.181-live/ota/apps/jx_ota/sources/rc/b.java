package rc;

import aa.e;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import hg.k;
import ic.f;
import n8.l;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f12800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f12801b;
    public String c;
    public String d;

    public final void a(JSONObject jSONObject) {
        Context context = this.f12800a;
        try {
            try {
                JSONObject jSONObject2 = new JSONObject(jSONObject.getJSONObject(ClientDataEntity.COL_DATA).optString("decentralize"));
                String string = jSONObject2.getString("strategyVersion");
                int i9 = jSONObject2.getInt("round");
                int i10 = jSONObject2.getInt("offset");
                if (i10 >= 86400 || i10 < 0 || i9 <= 0) {
                    throw new IllegalArgumentException("server checkCycle date abnormal, offset : " + i10 + ", round : " + i9);
                }
                f fVar = new f(context);
                fVar.r(i9, "check_cycle_round");
                fVar.r(i10, "check_cycle_offset");
                fVar.u(string, "check_cycle_stregy_version");
                k.I(context);
            } catch (Exception e3) {
                l.c("NetworkRequestRunnable", "no cycle date : " + e3.getMessage());
            }
        } catch (Exception e10) {
            l.c("NetworkRequestRunnable", "check cycle date exception : " + e10.getMessage());
        }
    }

    public final void b(int i9, JSONObject jSONObject) {
        e eVar = this.f12801b;
        Message messageObtainMessage = eVar.obtainMessage(i9);
        Bundle bundle = new Bundle();
        bundle.putBoolean("isPush", 1 == jSONObject.optInt("pushFlag", 0));
        bundle.putString("companyName", jSONObject.optString("companyName", ""));
        messageObtainMessage.setData(bundle);
        eVar.sendMessage(messageObtainMessage);
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 9481. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:99)
        */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        /*
            Method dump skipped, instruction units count: 948
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rc.b.run():void");
    }
}
