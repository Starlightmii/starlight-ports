package z7;

import a8.d0;
import android.app.AlarmManager;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.operator.OplusOperatorManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.SparseArray;
import com.oplus.cota.CotaApplication;
import com.oplus.cota.R;
import com.oplus.cota.main.receiver.AlarmReceiver;
import com.oplus.cota.main.service.CotaService;
import com.oplus.wrapper.os.SystemProperties;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Timer;
import ka.i;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import org.json.JSONObject;
import r8.c0;
import r8.f0;
import r8.g0;
import r8.h0;
import r8.r;
import r8.s;
import r8.t;
import r8.u;
import r8.x;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ArrayList f11088m = new ArrayList(2);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static volatile e f11089n = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f11090a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c0 f11096h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile int f11098k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile int f11099l = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f11091b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f11092c = 0;
    public long d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile SparseArray f11093e = new SparseArray();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile int f11094f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f11095g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile SparseArray f11097i = new SparseArray();
    public final SparseArray j = new SparseArray();

    public static void a(a8.d dVar) {
        synchronized (d.class) {
            if (dVar != null) {
                try {
                    ArrayList arrayList = f11088m;
                    if (arrayList != null && !arrayList.contains(dVar)) {
                        arrayList.add(dVar);
                        int size = arrayList.size();
                        if (size > 1) {
                            for (int i7 = size - 2; i7 >= 0; i7--) {
                                switch (((a8.d) f11088m.get(i7)).f140a) {
                                    case 0:
                                    case 1:
                                        break;
                                    default:
                                        f0.j(CotaApplication.f5245c).c();
                                        break;
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        g0.a("DownloadHelper", "addDownloadListener, downloadListener=" + dVar);
    }

    public static ArrayList b(ArrayList arrayList, int i7) {
        g8.a aVar;
        ArrayList arrayList2 = new ArrayList();
        HashMap mapH = r8.a.H();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            f8.d dVar = (f8.d) arrayList.get(i10);
            String str = i7 == -1 ? dVar.f5740k : dVar.f5739i;
            long j = i7 == -1 ? dVar.f5742m : dVar.f5741l;
            String str2 = i7 == -1 ? dVar.f5745p : dVar.f5743n;
            if (mapH.isEmpty()) {
                aVar = new g8.a(str, dVar.f5736f, j, 0L, i10, str2);
            } else {
                aVar = (g8.a) mapH.get(dVar.f5736f);
                if (aVar == null) {
                    aVar = new g8.a(str, dVar.f5736f, j, 0L, i10, str2);
                }
            }
            arrayList2.add(aVar);
        }
        return arrayList2;
    }

    public static void d(Context context) {
        Intent intent = new Intent("oplus.cota.action.ALARM_RECEIVER");
        intent.setClass(context, AlarmReceiver.class);
        intent.putExtra("from", "ResumeDownload");
        ((AlarmManager) context.getSystemService("alarm")).cancel(PendingIntent.getBroadcast(context, 2, intent, 201326592));
        g0.a("DownloadHelper", "cancel resume alarm");
    }

    public static void e(String str, h hVar) {
        synchronized (hVar.f11113n) {
            try {
                if (hVar.f11113n.containsKey(str)) {
                    Timer timer = (Timer) hVar.f11113n.get(str);
                    if (timer != null) {
                        timer.cancel();
                    }
                    hVar.f11113n.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int i7 = hVar.f11114o;
        if (i7 <= 0 || hVar.f11115p + hVar.f11116q != i7) {
            return;
        }
        hVar.f11122w = 10;
    }

    public static void f(a8.d dVar) {
        synchronized (d.class) {
            if (dVar != null) {
                try {
                    ArrayList arrayList = f11088m;
                    if (arrayList != null) {
                        arrayList.remove(dVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        g0.a("DownloadHelper", "clearDownloadListener,downloadListener = " + dVar);
    }

    public static e k() {
        if (f11089n == null) {
            synchronized (e.class) {
                try {
                    if (f11089n == null) {
                        f11089n = new e();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f11089n;
    }

    public static String l(String str) {
        try {
            try {
                str = new URL(str).getHost();
            } catch (MalformedURLException unused) {
                g0.b("DownloadHelper", "getIpAddress Exception");
            }
            return InetAddress.getByName(str).getHostAddress();
        } catch (UnknownHostException unused2) {
            g0.b("DownloadHelper", "getIpAddress Exception");
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0115 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void n(Context context, String str) throws Throwable {
        BufferedInputStream bufferedInputStream;
        StringBuilder sb;
        g0.a("DownloadHelper", str.concat(" install failed."));
        if (!r8.a.o0() || r8.a.L0()) {
            return;
        }
        f0 f0VarJ = f0.j(context);
        f0VarJ.getClass();
        g0.a("NotificationHelper", "notifyPacInstallFail: ".concat(str));
        Context context2 = f0VarJ.f8547a;
        if (r8.a.L0()) {
            g0.a("NotificationHelper", "silent download, do not show notification.");
            return;
        }
        String string = context2.getString(R.string.pac_install_fail, k().m(2).e(str).b(context2));
        String string2 = context2.getString(R.string.pac_install_error);
        String strO = a0.c.o("/data/cota//", str, ".png");
        BufferedInputStream bufferedInputStream2 = null;
        bitmapDecodeStream = null;
        bitmapDecodeStream = null;
        Bitmap bitmapDecodeStream = null;
        try {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(strO));
            try {
                try {
                    bitmapDecodeStream = BitmapFactory.decodeStream(bufferedInputStream);
                    try {
                        bufferedInputStream.close();
                    } catch (IOException e10) {
                        e = e10;
                        sb = new StringBuilder("close buffer stream error:");
                        sb.append(e);
                        g0.b("CommonUtil", sb.toString());
                    }
                } catch (FileNotFoundException unused) {
                    g0.b("CommonUtil", "png file not found:" + strO);
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e11) {
                            e = e11;
                            sb = new StringBuilder("close buffer stream error:");
                            sb.append(e);
                            g0.b("CommonUtil", sb.toString());
                        }
                    }
                }
            } catch (Throwable th) {
                th = th;
                bufferedInputStream2 = bufferedInputStream;
                if (bufferedInputStream2 != null) {
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException e12) {
                        g0.b("CommonUtil", "close buffer stream error:" + e12);
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException unused2) {
            bufferedInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (bufferedInputStream2 != null) {
                bufferedInputStream2.close();
            }
            throw th;
        }
        f0VarJ.b();
        Notification.Builder style = new Notification.Builder(context2, "notify_pac_update").setAutoCancel(true).setOngoing(true).setContentTitle(string).setContentText(string2).setLargeIcon(bitmapDecodeStream).setSmallIcon(R.drawable.notice_logo).setGroup("pac_install_success_group").setStyle(new Notification.BigTextStyle().bigText(string2));
        f0VarJ.x(style);
        g0.a("NotificationHelper", "package notification id:" + (str.hashCode() % TarArchiveEntry.MILLIS_PER_SECOND));
        f0VarJ.d.notify(str.hashCode() % TarArchiveEntry.MILLIS_PER_SECOND, style.build());
    }

    public static void p(Context context, int i7) {
        h9.a.c(context.getContentResolver(), "pref.query_Cota_Type" + i7, "full");
    }

    public static void r(Context context) {
        Intent intent = new Intent("oplus.cota.action.ALARM_RECEIVER");
        intent.setClass(context, AlarmReceiver.class);
        intent.putExtra("from", "ResumeDownload");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 2, intent, 201326592);
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        alarmManager.cancel(broadcast);
        alarmManager.setInexactRepeating(3, SystemClock.elapsedRealtime() + 28800000, 28800000L, broadcast);
        g0.a("DownloadHelper", "set resume alarm");
    }

    public final void c(int i7, String str) {
        int i10;
        g0.a("DownloadHelper", "callbackFromFw result:" + i7 + ",module:" + str);
        f8.b bVar = f8.b.TYPE_CARRIER;
        f8.b bVar2 = f8.b.TYPE_COMPANY;
        if ("my_company".equals(str)) {
            bVar = bVar2;
        }
        Context context = CotaApplication.f5245c;
        if (i7 != 21) {
            switch (i7) {
                case 11:
                    this.f11098k = 8;
                    r8.a.p1(context);
                    if (!"my_company".equals(str)) {
                        r8.a.y1(false);
                        r8.a.z1(false);
                        if (r8.a.h0() && r8.a.O0(context)) {
                            g0.a("DownloadHelper", "cota has been mounted failed. try to install pac.");
                            f0.j(context).m();
                        }
                    } else if (!r8.a.r0()) {
                        r8.a.y1(false);
                        if (s.a() == null) {
                            r8.a.z1(false);
                            if (r8.a.h0() && r8.a.O0(context)) {
                                g0.a("DownloadHelper", "cota has been mounted failed. try to install pac.");
                                f0.j(context).m();
                            }
                        }
                    }
                    break;
                case 12:
                    this.f11098k = 7;
                    d.o();
                    h0.l(false);
                    r8.a.z1(false);
                    break;
                case 13:
                    StringBuilder sb = new StringBuilder("set resource time out: ");
                    int i11 = 40000;
                    try {
                        i10 = SystemProperties.getInt("persist.sys.cota.resource_timeout", 40000);
                    } catch (Exception unused) {
                        g0.b("CommonUtil", "getResourceTimeoutFromProperties exception");
                        i10 = 40000;
                    }
                    sb.append(i10);
                    g0.a("DownloadHelper", sb.toString());
                    try {
                        i11 = SystemProperties.getInt("persist.sys.cota.resource_timeout", 40000);
                    } catch (Exception unused2) {
                        g0.b("CommonUtil", "getResourceTimeoutFromProperties exception");
                    }
                    new Timer().schedule(new d0(2, this), i11);
                    break;
                default:
                    g0.a("DownloadHelper", "callbackFromFw default");
                    break;
            }
        } else {
            r rVarC = s.c(bVar.f5727a);
            if (r8.a.i(rVarC)) {
                g0.d("DownloadHelper", "cotaInfo is null return");
                return;
            }
            ((x) r8.a.f8516f.get(bVar)).c("pref.query_result_json_data");
            ((x) r8.a.f8516f.get(bVar)).e(0, "pref.cota_has_new_ver");
            r8.a.f8515e.d(Integer.valueOf(bVar.f5727a), "pref.last_mount_type");
            this.f11098k = 10;
            d.o();
            h0.l(false);
            r8.a.i1(context, (String) ((x) r8.a.f8516f.get(bVar)).a("install_from_normal", "pref.install_from"), "" + ((x) r8.a.f8516f.get(bVar)).a(1, "pref.prompt_update_times"));
            ((x) r8.a.f8516f.get(bVar)).e("", "pref.pending_verity_version");
            r8.a.y1(false);
            if ("my_company".equals(str)) {
                h9.a.c(context.getContentResolver(), "pref.query_result_new_ver", rVarC.f8619n);
                h9.a.c(context.getContentResolver(), "pref.query_result_company_usernickname", rVarC.f8620o);
                ((x) r8.a.f8516f.get(bVar)).e(rVarC.f8623r, "pref.mount_company_pkg_name");
                ((x) r8.a.f8516f.get(bVar)).e(rVarC.f8624s, "pref.mount_company_version_name");
                r rVarE = s.e(bVar.f5727a);
                String str2 = (String) ((x) r8.a.f8516f.get(bVar)).b("pref.company_orderId");
                if (!r8.a.i(rVarE) && !TextUtils.isEmpty((CharSequence) rVarE.I.d.get("orderId"))) {
                    str2 = (String) rVarE.I.d.get("orderId");
                }
                Intent intent = new Intent(context, (Class<?>) CotaService.class);
                intent.putExtra("statusCallbackType", "upgradeStatus");
                intent.putExtra("statusCallbackStatus", "1");
                intent.putExtra("statusCallbackOrderId", str2);
                intent.setAction("com.oplus.cota.COMPANY_STATUS_CALLBACK");
                context.startService(intent);
                if (r8.a.r0()) {
                    ((x) r8.a.f8516f.get(bVar2)).e(Boolean.FALSE, "pref.company_force_upgrade");
                    ((x) r8.a.f8516f.get(bVar2)).e("", "pref.company_force_upgrade_resume_from");
                }
                if (s.a() == null) {
                    r8.a.z1(false);
                    if (r8.a.h0() && r8.a.O0(context)) {
                        g0.a("DownloadHelper", "cota has been install success. try to install pac.");
                        f0.j(context).m();
                    }
                }
            } else {
                r8.a.z1(false);
                if (r8.a.h0() && r8.a.O0(context)) {
                    g0.a("DownloadHelper", "cota has been install success. try to install pac.");
                    f0.j(context).m();
                }
                String string = Settings.Global.getString(context.getContentResolver(), "rsa_version");
                if (SystemProperties.getInt("persist.sys.clientid_config", 0) == 5 && string != null) {
                    com.bumptech.glide.d.r(context, false);
                }
            }
        }
        if (this.f11098k == 8 || this.f11098k == 6) {
            d.n();
        }
    }

    public final void g(Context context, String str, SparseArray sparseArray) {
        f8.e eVar;
        synchronized (this.j) {
            eVar = (f8.e) this.j.get(2);
        }
        if (eVar == null) {
            g0.a("DownloadHelper", "parser is null");
            return;
        }
        ArrayList arrayListA = eVar.a(context);
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < arrayListA.size(); i7++) {
            if (str.equals(((f8.d) arrayListA.get(i7)).f5736f)) {
                arrayList.add((f8.d) arrayListA.get(i7));
                break;
            }
        }
        g0.a("DownloadHelper", "try to start download image with domainType: 2, package: " + str);
        if (arrayList.isEmpty()) {
            g0.a("DownloadHelper", "moduleInfo is empty");
            return;
        }
        h hVar = new h(context, 2);
        hVar.h(b(arrayList, 2));
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            hVar.a(sparseArray.keyAt(i10), (a) sparseArray.valueAt(i10));
        }
        o(context, 2, hVar, true);
        hVar.start();
    }

    public final void h(Context context, int i7, SparseArray sparseArray) {
        f8.e eVar;
        int i10;
        String str;
        long longVersionCode;
        synchronized (this.j) {
            eVar = (f8.e) this.j.get(i7);
        }
        if (eVar == null && i7 == -1) {
            synchronized (this.j) {
                eVar = (f8.e) this.j.get(2);
            }
        }
        if (eVar == null) {
            g0.a("DownloadHelper", "parser is null");
            return;
        }
        f8.b bVar = f8.b.TYPE_PAC;
        int i11 = 3;
        if (i7 != 2 || ((Boolean) ((x) r8.a.f8516f.get(bVar)).a(Boolean.FALSE, "user_uninstall_reported")).booleanValue()) {
            i10 = 3;
        } else {
            ArrayList arrayListC = m(2).c(context);
            String str2 = (String) ((x) r8.a.f8516f.get(bVar)).a("", "apk_icon_download_failure_list");
            if (arrayListC.isEmpty()) {
                i10 = 3;
            } else {
                String string = Integer.toString(3);
                int i12 = 0;
                while (i12 < arrayListC.size()) {
                    f8.d dVar = (f8.d) arrayListC.get(i12);
                    int i13 = i11;
                    if (str2.contains(dVar.f5736f)) {
                        g0.a("DownloadHelper", "Icon download for " + dVar.f5736f + " failed,ignore it");
                    } else {
                        StringBuilder sbB = n.f.b(string, ",");
                        sbB.append(dVar.f5733b);
                        string = sbB.toString();
                        q8.b.h(context).x(dVar);
                        r8.a.k1(context, dVar.f5736f);
                    }
                    i12++;
                    i11 = i13;
                }
                i10 = i11;
                LinkedHashSet linkedHashSet = u.f8647a;
                i.e(string, "packageInfo");
                HashMap map = new HashMap();
                map.put("activity_user_motion", string);
                map.put("user_completed", String.valueOf(!r8.a.O0(context)));
                r8.a.a1(context, "pac_activity_user_motion", map);
            }
            ((x) r8.a.f8516f.get(f8.b.TYPE_PAC)).e(Boolean.TRUE, "user_uninstall_reported");
        }
        f8.b.f5722b.getClass();
        f8.b bVarV = w6.e.v(i7);
        ArrayList arrayListA = eVar.a(context);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListD = f8.e.d(context);
        ArrayList arrayList2 = eVar.f5749a;
        int size = arrayList2.size();
        int i14 = 0;
        while (i14 < size) {
            Object obj = arrayList2.get(i14);
            i14++;
            f8.d dVar2 = (f8.d) obj;
            if (arrayListD.contains(dVar2.f5736f)) {
                arrayList.add(dVar2.f5736f);
            }
        }
        if (i7 == 2 && !arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i15 = 0;
            while (i15 < size2) {
                int i16 = i15 + 1;
                String str3 = (String) arrayList.get(i15);
                g0.a("StatisticsUtil", "recording already install app: " + str3);
                r8.a.y(context, str3);
                PackageInfo packageInfoU = r8.a.U(context, str3);
                if (packageInfoU != null) {
                    longVersionCode = packageInfoU.getLongVersionCode();
                    str = packageInfoU.versionName;
                } else {
                    str = "";
                    longVersionCode = 0;
                }
                ArrayList arrayList3 = arrayList;
                r8.a.j1(context, r8.a.T(), 0, str3, str, longVersionCode, 1);
                i15 = i16;
                size2 = size2;
                arrayList = arrayList3;
            }
        }
        if (arrayListA.isEmpty()) {
            g0.a("DownloadHelper", "moduleInfo is empty");
            return;
        }
        int iIntValue = ((Integer) ((x) r8.a.f8516f.get(bVarV)).a(Integer.valueOf(i10), "status")).intValue();
        if (iIntValue == 1 || iIntValue == 2) {
            a0.c.w("download assume success, status = ", iIntValue, "DownloadHelper");
            return;
        }
        g0.a("DownloadHelper", "try to start download images with domainType: " + i7);
        h hVar = new h(context, i7);
        synchronized (this.f11097i) {
            this.f11097i.put(i7, hVar);
        }
        hVar.h(b(arrayListA, i7));
        if (i7 == -1) {
            hVar.f11112m = true;
        }
        if (sparseArray != null) {
            for (int i17 = 0; i17 < sparseArray.size(); i17++) {
                hVar.a(sparseArray.keyAt(i17), (a) sparseArray.valueAt(i17));
            }
        }
        o(context, i7, hVar, false);
        hVar.start();
    }

    public final boolean i() {
        Boolean bool = (Boolean) this.f11093e.get(0);
        g0.a("DownloadHelper", "getAllowDownloadWithCellular mAllowDownloadWithCellular=" + bool);
        return bool != null && bool.booleanValue();
    }

    public final boolean j(int i7) {
        Boolean bool = (Boolean) this.f11093e.get(i7);
        g0.a("DownloadHelper", "get allow download with cellular = " + bool + ", domainType=" + i7);
        return bool != null && bool.booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:51:0x017f  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b9 A[Catch: all -> 0x0147, TryCatch #2 {all -> 0x0147, blocks: (B:9:0x0021, B:25:0x0131, B:27:0x0137, B:29:0x013d, B:32:0x014a, B:60:0x01a2, B:62:0x01a8, B:64:0x01ae, B:66:0x01b9, B:67:0x01bc, B:41:0x0160, B:43:0x0166, B:45:0x016c), top: B:78:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0197 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final f8.e m(int i7) {
        f8.e eVar;
        ArrayList arrayList;
        Cursor cursorRawQuery;
        Exception e10;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        e eVarK;
        synchronized (this.j) {
            eVar = (f8.e) this.j.get(i7);
        }
        if (eVar != null) {
            return eVar;
        }
        g0.a("DownloadHelper", "get parser null, try load from database");
        f8.e eVar2 = new f8.e();
        q8.b bVarH = q8.b.h(CotaApplication.f5245c);
        synchronized (bVarH) {
            try {
                arrayList = new ArrayList();
                try {
                    try {
                        try {
                            SQLiteDatabase readableDatabase = ((q8.a) bVarH.f8473b).getReadableDatabase();
                            bVarH.f8474c = readableDatabase;
                            cursorRawQuery = readableDatabase.rawQuery("SELECT * FROM module_infos", null);
                            while (cursorRawQuery.moveToNext()) {
                                try {
                                    try {
                                        f8.d dVar = new f8.d();
                                        String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("iconDownloadUrl"));
                                        i.e(string, "<set-?>");
                                        dVar.f5733b = string;
                                        String string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("moduleType"));
                                        i.e(string2, "<set-?>");
                                        dVar.d = string2;
                                        String string3 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("pkgName"));
                                        i.e(string3, "<set-?>");
                                        dVar.f5736f = string3;
                                        String string4 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("zipDownloadUrl"));
                                        i.e(string4, "<set-?>");
                                        dVar.f5739i = string4;
                                        dVar.f5741l = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("zipSize"));
                                        String string5 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("imgMd5"));
                                        i.e(string5, "<set-?>");
                                        dVar.f5744o = string5;
                                        String string6 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("zipMd5"));
                                        i.e(string6, "<set-?>");
                                        dVar.f5743n = string6;
                                        String string7 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("iconDownloadUrl"));
                                        i.e(string7, "<set-?>");
                                        dVar.f5740k = string7;
                                        dVar.f5742m = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("iconSize"));
                                        String string8 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("iconMd5"));
                                        i.e(string8, "<set-?>");
                                        dVar.f5745p = string8;
                                        String string9 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("multiLangAppNames"));
                                        i.e(string9, "<set-?>");
                                        dVar.f5747r = string9;
                                        JSONObject jSONObject = new JSONObject(string9);
                                        HashMap map = new HashMap();
                                        Iterator<String> itKeys = jSONObject.keys();
                                        while (itKeys.hasNext()) {
                                            String next = itKeys.next();
                                            map.put(next, jSONObject.optString(next));
                                        }
                                        dVar.f5746q = map;
                                        dVar.f5748s = Boolean.parseBoolean(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("choose")));
                                        arrayList.add(dVar);
                                    } catch (Exception e11) {
                                        e10 = e11;
                                        g0.d("DBUtil", e10.getMessage());
                                        sQLiteDatabase2 = (SQLiteDatabase) bVarH.f8474c;
                                        if (sQLiteDatabase2 != null && sQLiteDatabase2.isOpen()) {
                                            ((SQLiteDatabase) bVarH.f8474c).close();
                                            bVarH.f8474c = null;
                                        }
                                        if (cursorRawQuery != null) {
                                        }
                                        if (!arrayList.isEmpty()) {
                                            g0.a("ModuleParser", "load from database success.");
                                            eVar2.f5749a.clear();
                                            eVar2.f5749a.addAll(arrayList);
                                            eVarK = k();
                                            synchronized (eVarK.j) {
                                                eVarK.j.put(i7, eVar2);
                                            }
                                        }
                                        return eVar2;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    sQLiteDatabase = (SQLiteDatabase) bVarH.f8474c;
                                    if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                                        ((SQLiteDatabase) bVarH.f8474c).close();
                                        bVarH.f8474c = null;
                                    }
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    throw th;
                                }
                            }
                            SQLiteDatabase sQLiteDatabase3 = (SQLiteDatabase) bVarH.f8474c;
                            if (sQLiteDatabase3 != null && sQLiteDatabase3.isOpen()) {
                                ((SQLiteDatabase) bVarH.f8474c).close();
                                bVarH.f8474c = null;
                            }
                        } catch (Exception e12) {
                            e10 = e12;
                            cursorRawQuery = null;
                            g0.d("DBUtil", e10.getMessage());
                            sQLiteDatabase2 = (SQLiteDatabase) bVarH.f8474c;
                            if (sQLiteDatabase2 != null) {
                                ((SQLiteDatabase) bVarH.f8474c).close();
                                bVarH.f8474c = null;
                            }
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            if (!arrayList.isEmpty()) {
                                g0.a("ModuleParser", "load from database success.");
                                eVar2.f5749a.clear();
                                eVar2.f5749a.addAll(arrayList);
                                eVarK = k();
                                synchronized (eVarK.j) {
                                    eVarK.j.put(i7, eVar2);
                                }
                            }
                            return eVar2;
                        }
                    } catch (Exception e13) {
                        e10 = e13;
                    }
                    cursorRawQuery.close();
                } catch (Throwable th2) {
                    th = th2;
                    cursorRawQuery = null;
                    sQLiteDatabase = (SQLiteDatabase) bVarH.f8474c;
                    if (sQLiteDatabase != null) {
                        ((SQLiteDatabase) bVarH.f8474c).close();
                        bVarH.f8474c = null;
                    }
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (!arrayList.isEmpty()) {
            g0.a("ModuleParser", "load from database success.");
            eVar2.f5749a.clear();
            eVar2.f5749a.addAll(arrayList);
            eVarK = k();
            synchronized (eVarK.j) {
                eVarK.j.put(i7, eVar2);
            }
        }
        return eVar2;
    }

    public final void o(Context context, int i7, h hVar, boolean z10) {
        if (i7 == 2) {
            g0.a("DownloadHelper", "setCotaInstallObserver, oneshot:" + z10);
            OplusOperatorManager.getInstance().registerCotaObserver(new c(this, hVar, context, z10));
        }
    }

    public final void q() {
        this.d = 0L;
        this.f11092c = 0;
        ((x) r8.a.f8516f.get(t.b().f8645m)).e(0L, "pref.downloaded_size");
    }

    public final void s(int i7, boolean z10) {
        this.f11093e.put(i7, Boolean.valueOf(z10));
        g0.a("DownloadHelper", "set allow download with cellular = " + z10 + ", domainType=" + i7);
    }

    public final void t(boolean z10) {
        this.f11093e.put(0, Boolean.valueOf(z10));
        g0.a("DownloadHelper", "setAllowDownloadWithCellular mAllowDownloadWithCellular=" + z10);
    }

    /* JADX WARN: Code duplicated, block: B:92:0x0212 A[Catch: all -> 0x04f2, Exception -> 0x04f9, TRY_ENTER, TRY_LEAVE, TryCatch #15 {all -> 0x04f2, blocks: (B:74:0x01d6, B:93:0x0219, B:92:0x0212), top: B:496:0x01d6 }] */
    /* JADX WARN: Type inference failed for: r0v270, types: [java.lang.Object, w9.c] */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:116:0x02e5
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void u(android.content.Context r44) {
        /*
            Method dump skipped, instruction units count: 2985
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z7.e.u(android.content.Context):void");
    }
}
