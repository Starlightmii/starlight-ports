package com.oplusos.romupdate.service;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Process;
import android.os.SystemClock;
import com.heytap.mcssdk.constant.a;
import defpackage.bc;
import defpackage.g8;
import defpackage.nb;
import defpackage.xe;
import defpackage.ye;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class KillSelfService extends Service {
    public KillSelfService a;
    public bc b;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.a = this;
        this.b = bc.f(this);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006f  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:39:0x010b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0110  */
    /* JADX WARN: Code duplicated, block: B:45:0x0123  */
    /* JADX WARN: Code duplicated, block: B:49:0x0130  */
    /* JADX WARN: Code duplicated, block: B:54:0x0144  */
    /* JADX WARN: Code duplicated, block: B:55:0x0158  */
    /* JADX WARN: Code duplicated, block: B:57:0x0170  */
    /* JADX WARN: Code duplicated, block: B:60:0x0184  */
    /* JADX WARN: Code duplicated, block: B:65:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x011a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x017d A[SYNTHETIC] */
    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        KillSelfService killSelfService;
        long j;
        long jCurrentTimeMillis;
        long jElapsedRealtime;
        Iterator it;
        PendingIntent service;
        AlarmManager alarmManager;
        Map.Entry entry;
        boolean z;
        long j2;
        String str;
        long j3;
        long j4;
        String str2;
        PendingIntent broadcast;
        boolean z2;
        if (intent != null && "oplus.intent.action.RUS_KILL_SELF_WHEN_IDLE".equals(intent.getAction())) {
            if (!ye.a) {
                if (!ye.b) {
                    if (!ye.c) {
                        if (!ye.d) {
                            if (!ye.e) {
                                bc bcVar = this.b;
                                if (bcVar == null) {
                                    killSelfService = this.a;
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    linkedHashMap.put("com.oplusos.romupdate.correct_time", new xe("pref.correct_last_alarm_time", g8.q(killSelfService, "pref.correct_last_alarm_time"), false));
                                    j = 0;
                                    linkedHashMap.put("com.oplus.romupdate.pre_romupdate", new xe("pref.pre_rom_last_alarm_time", g8.A(killSelfService).getLong("pref.pre_rom_last_alarm_time", 0L), true));
                                    linkedHashMap.put("oplus.intent.action.RUS_OTA_UPGRADE_WORK", new xe("pref.ota_up_last_alarm_time", g8.A(killSelfService).getLong("pref.ota_up_last_alarm_time", 0L), false));
                                    linkedHashMap.put("com.oplusos.romupdate.post_romupdate", new xe("pref.post_check_last_alarm_time", g8.A(killSelfService).getLong("pref.post_check_last_alarm_time", 0L), true));
                                    linkedHashMap.put("com.oplus.romupdate.broadcast.rom_update_filter_check", new xe("pref.last_alarm_time", g8.A(killSelfService).getLong("pref.last_alarm_time", 0L), false));
                                    jCurrentTimeMillis = System.currentTimeMillis();
                                    jElapsedRealtime = SystemClock.elapsedRealtime();
                                    it = linkedHashMap.entrySet().iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            KillSelfService killSelfService2 = this.a;
                                            Intent intent2 = new Intent(killSelfService2, (Class<?>) KillSelfService.class);
                                            intent2.setAction("oplus.intent.action.RUS_KILL_SELF_WHEN_IDLE");
                                            service = PendingIntent.getService(killSelfService2, 0, intent2, 67108864);
                                            alarmManager = (AlarmManager) killSelfService2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(service);
                                                nb.a("TimeUtils", "cancel rus kill self alarm when killself!");
                                            }
                                            nb.a("KillSelfService", "kill self!!!");
                                            nb.a("Utils", "kill self!!!");
                                            Process.killProcess(Process.myPid());
                                            break;
                                        }
                                        entry = (Map.Entry) it.next();
                                        xe xeVar = (xe) entry.getValue();
                                        j = j;
                                        z = xeVar.c;
                                        j2 = xeVar.b;
                                        str = xeVar.a;
                                        if (z) {
                                            jCurrentTimeMillis = jCurrentTimeMillis;
                                            j3 = jElapsedRealtime;
                                        } else {
                                            j3 = jCurrentTimeMillis;
                                            jCurrentTimeMillis = j3;
                                        }
                                        j4 = j2 - j3;
                                        if (j2 > j) {
                                            if (z) {
                                                if (j4 <= 300000) {
                                                    str2 = (String) entry.getKey();
                                                    if ("oplus.intent.action.RUS_OTA_UPGRADE_WORK".equals(str2)) {
                                                        Intent intent3 = new Intent(killSelfService, (Class<?>) UpdateService.class);
                                                        intent3.setAction(str2);
                                                        broadcast = PendingIntent.getService(killSelfService, 1, intent3, 603979776);
                                                    } else {
                                                        Intent intent4 = new Intent(str2);
                                                        intent4.setPackage(killSelfService.getPackageName());
                                                        broadcast = PendingIntent.getBroadcast(killSelfService, 0, intent4, 603979776);
                                                    }
                                                    if (broadcast != null) {
                                                        if (j4 < -300000) {
                                                            g8.F(killSelfService, str);
                                                        }
                                                        nb.a("TimeUtils", "alarm: " + ((String) entry.getKey()) + " toggleTime: " + j2 + ", diff: " + j4);
                                                        nb.a("KillSelfService", "exist other alarm");
                                                        ye.k(this.a);
                                                        break;
                                                    }
                                                    g8.F(killSelfService, str);
                                                    it = it;
                                                }
                                            } else if (j4 <= 300000) {
                                                str2 = (String) entry.getKey();
                                                if ("oplus.intent.action.RUS_OTA_UPGRADE_WORK".equals(str2)) {
                                                    Intent intent5 = new Intent(killSelfService, (Class<?>) UpdateService.class);
                                                    intent5.setAction(str2);
                                                    broadcast = PendingIntent.getService(killSelfService, 1, intent5, 603979776);
                                                } else {
                                                    Intent intent6 = new Intent(str2);
                                                    intent6.setPackage(killSelfService.getPackageName());
                                                    broadcast = PendingIntent.getBroadcast(killSelfService, 0, intent6, 603979776);
                                                }
                                                if (broadcast != null) {
                                                    if (j4 < -300000) {
                                                        g8.F(killSelfService, str);
                                                    }
                                                    nb.a("TimeUtils", "alarm: " + ((String) entry.getKey()) + " toggleTime: " + j2 + ", diff: " + j4);
                                                    nb.a("KillSelfService", "exist other alarm");
                                                    ye.k(this.a);
                                                    break;
                                                }
                                                g8.F(killSelfService, str);
                                                it = it;
                                            }
                                        } else {
                                            g8.F(killSelfService, str);
                                        }
                                    }
                                } else {
                                    synchronized (bcVar.e) {
                                        z2 = bcVar.b;
                                    }
                                    if (!z2) {
                                        killSelfService = this.a;
                                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                        linkedHashMap2.put("com.oplusos.romupdate.correct_time", new xe("pref.correct_last_alarm_time", g8.q(killSelfService, "pref.correct_last_alarm_time"), false));
                                        j = 0;
                                        linkedHashMap2.put("com.oplus.romupdate.pre_romupdate", new xe("pref.pre_rom_last_alarm_time", g8.A(killSelfService).getLong("pref.pre_rom_last_alarm_time", 0L), true));
                                        linkedHashMap2.put("oplus.intent.action.RUS_OTA_UPGRADE_WORK", new xe("pref.ota_up_last_alarm_time", g8.A(killSelfService).getLong("pref.ota_up_last_alarm_time", 0L), false));
                                        linkedHashMap2.put("com.oplusos.romupdate.post_romupdate", new xe("pref.post_check_last_alarm_time", g8.A(killSelfService).getLong("pref.post_check_last_alarm_time", 0L), true));
                                        linkedHashMap2.put("com.oplus.romupdate.broadcast.rom_update_filter_check", new xe("pref.last_alarm_time", g8.A(killSelfService).getLong("pref.last_alarm_time", 0L), false));
                                        jCurrentTimeMillis = System.currentTimeMillis();
                                        jElapsedRealtime = SystemClock.elapsedRealtime();
                                        it = linkedHashMap2.entrySet().iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                KillSelfService killSelfService3 = this.a;
                                                Intent intent7 = new Intent(killSelfService3, (Class<?>) KillSelfService.class);
                                                intent7.setAction("oplus.intent.action.RUS_KILL_SELF_WHEN_IDLE");
                                                service = PendingIntent.getService(killSelfService3, 0, intent7, 67108864);
                                                alarmManager = (AlarmManager) killSelfService3.getSystemService("alarm");
                                                if (alarmManager != null) {
                                                    alarmManager.cancel(service);
                                                    nb.a("TimeUtils", "cancel rus kill self alarm when killself!");
                                                }
                                                nb.a("KillSelfService", "kill self!!!");
                                                nb.a("Utils", "kill self!!!");
                                                Process.killProcess(Process.myPid());
                                                break;
                                            }
                                            entry = (Map.Entry) it.next();
                                            xe xeVar2 = (xe) entry.getValue();
                                            j = j;
                                            z = xeVar2.c;
                                            j2 = xeVar2.b;
                                            str = xeVar2.a;
                                            if (z) {
                                                jCurrentTimeMillis = jCurrentTimeMillis;
                                                j3 = jElapsedRealtime;
                                            } else {
                                                j3 = jCurrentTimeMillis;
                                                jCurrentTimeMillis = j3;
                                            }
                                            j4 = j2 - j3;
                                            if (j2 > j) {
                                                g8.F(killSelfService, str);
                                            } else if (z && j4 > a.f) {
                                                g8.F(killSelfService, str);
                                            } else if (j4 <= 300000) {
                                                str2 = (String) entry.getKey();
                                                if ("oplus.intent.action.RUS_OTA_UPGRADE_WORK".equals(str2)) {
                                                    Intent intent8 = new Intent(killSelfService, (Class<?>) UpdateService.class);
                                                    intent8.setAction(str2);
                                                    broadcast = PendingIntent.getService(killSelfService, 1, intent8, 603979776);
                                                } else {
                                                    Intent intent9 = new Intent(str2);
                                                    intent9.setPackage(killSelfService.getPackageName());
                                                    broadcast = PendingIntent.getBroadcast(killSelfService, 0, intent9, 603979776);
                                                }
                                                if (broadcast != null) {
                                                    if (j4 < -300000) {
                                                        g8.F(killSelfService, str);
                                                    }
                                                    nb.a("TimeUtils", "alarm: " + ((String) entry.getKey()) + " toggleTime: " + j2 + ", diff: " + j4);
                                                    nb.a("KillSelfService", "exist other alarm");
                                                    ye.k(this.a);
                                                    break;
                                                }
                                                g8.F(killSelfService, str);
                                                it = it;
                                            }
                                        }
                                    } else {
                                        nb.a("KillSelfService", "online update is running, delay kill self");
                                        ye.k(this.a);
                                    }
                                }
                            } else {
                                nb.a("TimeUtils", "alarm is running: com.oplus.romupdate.broadcast.rom_update_filter_check");
                            }
                        } else {
                            nb.a("TimeUtils", "alarm is running: com.oplusos.romupdate.post_romupdate");
                        }
                    } else {
                        nb.a("TimeUtils", "alarm is running: oplus.intent.action.RUS_OTA_UPGRADE_WORK");
                    }
                } else {
                    nb.a("TimeUtils", "alarm is running: com.oplus.romupdate.pre_romupdate");
                }
            } else {
                nb.a("TimeUtils", "alarm is running: com.oplusos.romupdate.correct_time");
            }
            nb.a("KillSelfService", "alarm task is running, delay kill self");
            ye.k(this.a);
        }
        stopSelf(i2);
        return 2;
    }
}
