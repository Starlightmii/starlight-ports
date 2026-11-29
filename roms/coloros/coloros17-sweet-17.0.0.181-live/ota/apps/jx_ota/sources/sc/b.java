package sc;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.drs.rom.sdk.comm.router.IpcChannelChooser$Transport;
import com.oplus.ota.R;
import ic.f;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import n8.g;
import n8.l;
import r3.e;
import u3.h;
import xa.d;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements com.google.android.datatransport.runtime.dagger.internal.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile b f13061f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f13062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f13063b;
    public Object c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f13064e;

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f13062a = obj;
        this.f13063b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f13064e = obj5;
    }

    public static b e(Context context) {
        if (f13061f == null) {
            synchronized (b.class) {
                try {
                    if (f13061f == null) {
                        f13061f = new b(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f13061f;
    }

    public void a() {
        l.c("EnterpriseNotificationHelper", "cancel the Notification");
        this.c = null;
        ((NotificationManager) this.f13063b).cancel(56214);
    }

    public void b() {
        boolean zA;
        Object obj;
        ua.a aVar = (ua.a) this.f13063b;
        IpcChannelChooser$Transport ipcChannelChooser$TransportA = aVar.a();
        long j2 = aVar.d.get();
        if (ipcChannelChooser$TransportA != IpcChannelChooser$Transport.LOCAL_STANDALONE) {
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_StandaloneDbConsumer", "drainLoop: not LOCAL_STANDALONE (current=%s), exit", ipcChannelChooser$TransportA);
            return;
        }
        oa.b bVar = (oa.b) this.f13062a;
        bVar.j(j2);
        Throwable th = null;
        int i9 = 0;
        if (((sb.a) d.f13611a.get()) == null) {
            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_StandaloneDbConsumer", "drainLoop: StandaloneEventConsumer not ready, exit", null, new Object[0]);
            return;
        }
        while (!((AtomicBoolean) this.f13064e).get()) {
            if (!aVar.e(ipcChannelChooser$TransportA, j2)) {
                com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMM_StandaloneDbConsumer", "drainLoop: transport/epoch mismatch, exit", new Object[i9]);
                return;
            }
            if (bVar.c(j2) <= 0) {
                com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_StandaloneDbConsumer", "drainLoop: nothing to claim, exit", new Object[i9]);
                return;
            }
            List<ClientDataEntity> listH = bVar.h(j2);
            if (listH == null || listH.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList(listH.size());
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList(listH.size());
            for (ClientDataEntity clientDataEntity : listH) {
                if (clientDataEntity != null) {
                    if (clientDataEntity.getData() == null) {
                        com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_ClientDataCacheManager", "Entity or entity data is null", th, new Object[i9]);
                        obj = th;
                    } else {
                        try {
                            OTrackEvent oTrackEventFromJson = OTrackEvent.fromJson(clientDataEntity.getData());
                            if (oTrackEventFromJson == null) {
                                com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_ClientDataCacheManager", "Failed to deserialize OTrackEvent from JSON, id=%s", th, Long.valueOf(clientDataEntity.getId()));
                            }
                            obj = oTrackEventFromJson;
                        } catch (Exception e3) {
                            com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_ClientDataCacheManager", "Failed to reconstruct OTrackEvent, id=%s", e3, Long.valueOf(clientDataEntity.getId()));
                            obj = null;
                        }
                    }
                    if (obj == null) {
                        arrayList2.add(Long.valueOf(clientDataEntity.getId()));
                    } else {
                        arrayList.add(Long.valueOf(clientDataEntity.getId()));
                        arrayList3.add(obj);
                    }
                    th = null;
                    i9 = 0;
                }
            }
            if (!arrayList2.isEmpty()) {
                int iD = bVar.d(arrayList2, j2);
                com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_StandaloneDbConsumer", "drop %s poison rows (reconstruct failed), deleted=%s", null, Integer.valueOf(arrayList2.size()), Integer.valueOf(iD));
                if (iD < arrayList2.size()) {
                    com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMM_StandaloneDbConsumer", "poison delete partial: expected=%s, deleted=%s", null, Integer.valueOf(arrayList2.size()), Integer.valueOf(iD));
                }
            }
            if (arrayList3.isEmpty()) {
                th = null;
                i9 = 0;
            } else {
                try {
                    zA = sb.a.a(arrayList3);
                    i9 = 0;
                } catch (Throwable th2) {
                    i9 = 0;
                    com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMM_StandaloneDbConsumer", "consumer.consume threw", th2, new Object[0]);
                    zA = false;
                }
                if (!zA) {
                    bVar.k(arrayList, j2);
                    com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_StandaloneDbConsumer", "drainLoop: consumer failed, release %s rows", null, Integer.valueOf(arrayList.size()));
                    return;
                }
                int iD2 = bVar.d(arrayList, j2);
                if (iD2 < arrayList.size()) {
                    com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMM_StandaloneDbConsumer", "delete after consume partial: expected=%s, deleted=%s, force release to retry", null, Integer.valueOf(arrayList.size()), Integer.valueOf(iD2));
                    bVar.k(arrayList, j2);
                }
                com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_StandaloneDbConsumer", "drainLoop: consumed %s rows, deleted=%s", Integer.valueOf(arrayList.size()), Integer.valueOf(iD2));
                th = null;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.ViewGroup, u5.e] */
    public void c(Canvas canvas) {
        u5.d dVar = (u5.d) this.d;
        boolean z10 = dVar == null || dVar.c == Float.MAX_VALUE;
        Paint paint = (Paint) this.c;
        ?? r1 = (ViewGroup) this.f13062a;
        View view = (View) this.f13063b;
        if (z10) {
            r1.e(canvas);
            if (Color.alpha(paint.getColor()) != 0) {
                canvas.drawRect(0.0f, 0.0f, view.getWidth(), view.getHeight(), paint);
            }
        } else {
            r1.e(canvas);
            if (Color.alpha(paint.getColor()) != 0) {
                canvas.drawRect(0.0f, 0.0f, view.getWidth(), view.getHeight(), paint);
            }
        }
        Drawable drawable = (Drawable) this.f13064e;
        if (drawable == null || ((u5.d) this.d) == null) {
            return;
        }
        Rect bounds = drawable.getBounds();
        float fWidth = ((u5.d) this.d).f13278a - (bounds.width() / 2.0f);
        float fHeight = ((u5.d) this.d).f13279b - (bounds.height() / 2.0f);
        canvas.translate(fWidth, fHeight);
        ((Drawable) this.f13064e).draw(canvas);
        canvas.translate(-fWidth, -fHeight);
    }

    public Notification.Builder d(Context context) {
        Notification.Builder builder = new Notification.Builder(context);
        builder.setSmallIcon(R.drawable.notice_logo).setWhen(System.currentTimeMillis()).setTicker(((Context) this.f13062a).getString(R.string.update_package)).setStyle(new Notification.BigTextStyle());
        if (g.s1()) {
            builder.setChannelId("ota_enterprise_channel_default_id");
        } else {
            builder.setChannelId("ota_enterprise_notify_channel_id");
        }
        return builder;
    }

    public u5.d f() {
        u5.d dVar = (u5.d) this.d;
        if (dVar == null) {
            return null;
        }
        u5.d dVar2 = new u5.d(dVar);
        if (dVar2.c == Float.MAX_VALUE) {
            float f3 = dVar2.f13278a;
            float f10 = dVar2.f13279b;
            View view = (View) this.f13063b;
            dVar2.c = hg.c.l(f3, f10, view.getWidth(), view.getHeight());
        }
        return dVar2;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.ViewGroup, u5.e] */
    public boolean g() {
        if (!((ViewGroup) this.f13062a).h()) {
            return false;
        }
        u5.d dVar = (u5.d) this.d;
        return dVar == null || (dVar.c > Float.MAX_VALUE ? 1 : (dVar.c == Float.MAX_VALUE ? 0 : -1)) == 0;
    }

    @Override // lf.a
    public Object get() {
        return new t3.a((Executor) ((lf.a) this.f13062a).get(), (e) ((lf.a) this.f13063b).get(), (u3.c) ((sd.a) this.c).get(), (v3.c) ((lf.a) this.d).get(), (w3.b) ((lf.a) this.f13064e).get());
    }

    public void h() {
        l.c("EnterpriseNotificationHelper", "NotificationHelper notifyABUpdateProgress");
        Notification.Builder builder = (Notification.Builder) this.c;
        Context context = (Context) this.f13062a;
        if (builder == null) {
            l.c("EnterpriseNotificationHelper", "NotificationHelper initABUpdateNotificationBuilder");
            Intent intentK = g.K(context, new Intent("com.oplus.otaui.action.enterprise.download"));
            if (intentK == null) {
                l.c("EnterpriseNotificationHelper", "entry ui is not exist!!");
                return;
            }
            Intent intent = new Intent(intentK);
            intent.setPackage("com.oplus.ota");
            Notification.Builder builderD = d(context);
            this.c = builderD;
            builderD.setOngoing(true).setOnlyAlertOnce(true).setPriority(1).setContentIntent(PendingIntent.getActivity(context, 0, intent, 335544320));
        }
        ((Notification.Builder) this.c).setContentText(context.getString(R.string.vab_unzipping_notice_os16));
        Notification notificationBuild = ((Notification.Builder) this.c).build();
        notificationBuild.flags |= 32;
        ((NotificationManager) this.f13063b).notify(56214, notificationBuild);
    }

    public void i() {
        Intent intent = new Intent("com.oplus.otaui.action.enterprise.packageinfo");
        Context context = (Context) this.f13062a;
        Intent intentK = g.K(context, intent);
        if (intentK == null) {
            l.c("EnterpriseNotificationHelper", "entry ui is not exist!!");
            return;
        }
        Intent intent2 = new Intent(intentK);
        intent2.setFlags(268435456);
        intent2.setPackage("com.oplus.ota");
        Notification.Builder builderD = d(context);
        builderD.setContentIntent(PendingIntent.getActivity(context, 0, intent2, 335544320)).setContentText(context.getString(R.string.open_platform_push_message)).setAutoCancel(true);
        ((NotificationManager) this.f13063b).notify(56214, builderD.build());
    }

    public void j(Object obj) {
        if (((AtomicBoolean) this.f13062a).compareAndSet(false, true)) {
            ScheduledFuture scheduledFuture = ((ScheduledFuture[]) this.f13063b)[0];
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            OTrackEvent oTrackEvent = (OTrackEvent) this.c;
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_DrsTrackImpl", "RT IPC direct send success, eventGroup=%s, eventId=%s", oTrackEvent.event_group, oTrackEvent.event_id);
            ((a8.d) this.d).f(0L);
        }
    }

    public void k(Drawable drawable) {
        this.f13064e = drawable;
        ((View) this.f13063b).invalidate();
    }

    public void l(int i9) {
        ((Paint) this.c).setColor(i9);
        ((View) this.f13063b).invalidate();
    }

    public void m(u5.d dVar) {
        View view = (View) this.f13063b;
        if (dVar == null) {
            this.d = null;
        } else {
            u5.d dVar2 = (u5.d) this.d;
            if (dVar2 == null) {
                this.d = new u5.d(dVar);
            } else {
                float f3 = dVar.f13278a;
                float f10 = dVar.f13279b;
                float f11 = dVar.c;
                dVar2.f13278a = f3;
                dVar2.f13279b = f10;
                dVar2.c = f11;
            }
            if (dVar.c + 1.0E-4f >= hg.c.l(dVar.f13278a, dVar.f13279b, view.getWidth(), view.getHeight())) {
                ((u5.d) this.d).c = Float.MAX_VALUE;
            }
        }
        view.invalidate();
    }

    public void n() {
        if (((AtomicBoolean) this.f13064e).get()) {
            return;
        }
        ((Handler) this.c).post(new h(this, 3));
    }

    public b(Context context) {
        this.f13062a = context;
        new f(context);
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.f13063b = notificationManager;
        new Notification().icon = android.R.drawable.stat_sys_download;
        if (notificationManager.getNotificationChannel("ota_enterprise_notify_channel_id") == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("ota_enterprise_notify_channel_id", context.getResources().getText(R.string.channel_name), 4));
        }
        if (notificationManager.getNotificationChannel("ota_enterprise_channel_default_id") == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("ota_enterprise_channel_default_id", context.getResources().getText(R.string.install_notice_middle), 3));
        }
    }

    public b(oa.b bVar, ua.a aVar) {
        this.d = new AtomicBoolean(false);
        this.f13064e = new AtomicBoolean(false);
        this.f13062a = bVar;
        this.f13063b = aVar;
        HandlerThread handlerThread = new HandlerThread("drs-sdk-standalone-consumer");
        handlerThread.start();
        this.c = new Handler(handlerThread.getLooper());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(u5.e eVar) {
        this.f13062a = (ViewGroup) eVar;
        View view = (View) eVar;
        this.f13063b = view;
        view.setWillNotDraw(false);
        new Path();
        new Paint(7);
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setColor(0);
    }
}
