package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class we implements Runnable {
    public /* synthetic */ Context a;
    public /* synthetic */ long b;
    public /* synthetic */ AlarmManager c;
    public /* synthetic */ PendingIntent d;

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.a;
        long j = this.b;
        AlarmManager alarmManager = this.c;
        PendingIntent pendingIntent = this.d;
        nb.a("TimeUtils", "in main, new Thread to do.");
        alarmManager.cancel(pendingIntent);
        g8.I(context, "pref.last_alarm_time", j);
        alarmManager.set(0, j, pendingIntent);
    }
}
