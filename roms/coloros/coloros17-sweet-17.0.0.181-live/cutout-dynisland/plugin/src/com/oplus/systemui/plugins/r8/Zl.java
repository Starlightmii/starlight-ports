package com.oplus.systemui.plugins.r8;

import android.content.Context;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.statistics.comm.sender.SendResult$Code;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class Zl implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ OTrackEvent c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ String e;

    public /* synthetic */ Zl(OTrackEvent oTrackEvent, Context context, String str, int i) {
        this.b = i;
        this.c = oTrackEvent;
        this.d = context;
        this.e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                String str = this.e;
                OTrackEvent oTrackEvent = this.c;
                try {
                    C0667x1 c0667x1H = Ti.d(this.d).h(("[" + oTrackEvent.toJson() + "]").getBytes(StandardCharsets.UTF_8), UUID.randomUUID().toString());
                    if (((SendResult$Code) c0667x1H.c) == SendResult$Code.b) {
                        AbstractC0594uc.f("SimplerRouter", "insertTrack OK appCode=" + str + " group=" + oTrackEvent.event_group + " eventId=" + oTrackEvent.event_id);
                    } else {
                        AbstractC0594uc.K("SimplerRouter", "insertTrack failed, dropped. result=" + c0667x1H + " appCode=" + str);
                    }
                } catch (Throwable th) {
                    AbstractC0594uc.h("SimplerRouter", "insertTrack exception, dropped. appCode=" + str + " err=" + th);
                    return;
                }
                break;
            default:
                String str2 = this.e;
                try {
                    C0667x1 c0667x1H2 = Ti.d(this.d).h(("[" + this.c.toJson() + "]").getBytes(StandardCharsets.UTF_8), UUID.randomUUID().toString());
                    if (!(((SendResult$Code) c0667x1H2.c) == SendResult$Code.b)) {
                        AbstractC0594uc.K("SimplerRouter", "batch item DRS failed, dropped. result=" + c0667x1H2 + " appCode=" + str2);
                    }
                } catch (Throwable th2) {
                    AbstractC0594uc.h("SimplerRouter", "batch item exception, dropped. appCode=" + str2 + " err=" + th2);
                }
                break;
        }
    }
}
