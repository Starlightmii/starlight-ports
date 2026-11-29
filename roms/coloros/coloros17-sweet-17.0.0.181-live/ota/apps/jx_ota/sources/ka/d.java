package ka;

import android.content.Context;
import com.oplus.drs.base.ChannelMode;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f10761b;

    public /* synthetic */ d(e eVar, int i9) {
        this.f10760a = i9;
        this.f10761b = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChannelMode channelMode;
        switch (this.f10760a) {
            case 0:
                e eVar = this.f10761b;
                eVar.getClass();
                ChannelMode channelMode2 = q8.a.c;
                Context context = eVar.d;
                if (context == null) {
                    context = q8.a.f12647a;
                }
                if (context == null) {
                    v8.d.k("BizTrackDailyStats-Sched", "executeOnce: ctx null, skip");
                    if (channelMode2 == ChannelMode.DRS) {
                        eVar.e();
                        return;
                    }
                    return;
                }
                long jF = b.f(System.currentTimeMillis());
                long jC = eVar.c();
                if (jC >= jF) {
                    long j2 = 86400000 + jF;
                    if (jC <= j2) {
                        v8.d.j("BizTrackDailyStats-Sched", "executeOnce: already ran today, lastRunDay=" + jC);
                        if (channelMode2 == ChannelMode.DRS) {
                            eVar.e();
                            return;
                        }
                        return;
                    }
                    StringBuilder sbK = dc.a.k("executeOnce: lastRunDay=", jC, " > todayStart+1d=");
                    sbK.append(j2);
                    sbK.append(", suspect system clock rolled back, reset and re-run");
                    v8.d.k("BizTrackDailyStats-Sched", sbK.toString());
                    eVar.g(0L);
                }
                try {
                    String strB = eVar.b(false, false);
                    eVar.g(jF);
                    v8.d.j("BizTrackDailyStats-Sched", "executeOnce: " + strB);
                    if (channelMode2 != ChannelMode.DRS) {
                        return;
                    }
                } catch (Throwable th) {
                    try {
                        v8.d.d(5, "BizTrackDailyStats-Sched", "executeOnce failed", th);
                        if (channelMode2 != channelMode) {
                            return;
                        }
                    } finally {
                        if (channelMode2 == ChannelMode.DRS) {
                            eVar.e();
                        }
                    }
                }
                return;
            case 1:
                e eVar2 = this.f10761b;
                eVar2.getClass();
                try {
                    if (eVar2.c() < b.f(System.currentTimeMillis())) {
                        eVar2.c.removeCallbacks(eVar2.f10765e);
                        eVar2.c.post(eVar2.f10765e);
                    }
                    break;
                } catch (Throwable th2) {
                    try {
                        v8.d.k("BizTrackDailyStats-Sched", "heartbeatCheck failed: " + th2.getMessage());
                    } finally {
                        eVar2.d();
                    }
                    break;
                }
                return;
            default:
                try {
                    if (this.f10761b.c() < b.f(System.currentTimeMillis())) {
                        this.f10761b.c.removeCallbacks(this.f10761b.f10765e);
                        this.f10761b.c.post(this.f10761b.f10765e);
                        return;
                    }
                    return;
                } catch (Throwable th3) {
                    v8.d.d(5, "BizTrackDailyStats-Sched", "tryRunIfStaleAsync failed", th3);
                    return;
                }
        }
    }
}
