package gb;

import android.content.Context;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.statistics.comm.sender.SendResult$Code;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ OTrackEvent f9210b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ String d;

    public /* synthetic */ d(OTrackEvent oTrackEvent, Context context, String str, int i9) {
        this.f9209a = i9;
        this.f9210b = oTrackEvent;
        this.c = context;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9209a) {
            case 0:
                String str = this.d;
                OTrackEvent oTrackEvent = this.f9210b;
                try {
                    a8.d dVarI = cb.b.d(this.c).i(UUID.randomUUID().toString(), ("[" + oTrackEvent.toJson() + "]").getBytes(StandardCharsets.UTF_8));
                    if (((SendResult$Code) dVarI.f167b) == SendResult$Code.OK) {
                        a.a.o("SimplerRouter", "insertTrack OK appCode=" + str + " group=" + oTrackEvent.event_group + " eventId=" + oTrackEvent.event_id);
                    } else {
                        a.a.T("SimplerRouter", "insertTrack failed, dropped. result=" + dVarI + " appCode=" + str);
                    }
                } catch (Throwable th) {
                    a.a.r("SimplerRouter", "insertTrack exception, dropped. appCode=" + str + " err=" + th);
                    return;
                }
                break;
            default:
                String str2 = this.d;
                try {
                    a8.d dVarI2 = cb.b.d(this.c).i(UUID.randomUUID().toString(), ("[" + this.f9210b.toJson() + "]").getBytes(StandardCharsets.UTF_8));
                    if (!(((SendResult$Code) dVarI2.f167b) == SendResult$Code.OK)) {
                        a.a.T("SimplerRouter", "batch item DRS failed, dropped. result=" + dVarI2 + " appCode=" + str2);
                    }
                } catch (Throwable th2) {
                    a.a.r("SimplerRouter", "batch item exception, dropped. appCode=" + str2 + " err=" + th2);
                }
                break;
        }
    }
}
