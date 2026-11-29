package z7;

import a8.d0;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.operator.OplusOperatorManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.oplus.cota.R;
import com.oplus.cota.main.service.StartAppService;
import java.util.ArrayList;
import java.util.Timer;
import ka.i;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import r8.f0;
import r8.g0;
import r8.x;

/* JADX INFO: loaded from: classes.dex */
public final class c extends OplusOperatorManager.CotaObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f11081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f11082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f11083c;
    public final /* synthetic */ e d;

    public c(e eVar, h hVar, Context context, boolean z10) {
        this.d = eVar;
        this.f11081a = hVar;
        this.f11082b = context;
        this.f11083c = z10;
    }

    public final void onCotaExeFinish(int i7, int i10, Bundle bundle) throws Throwable {
        boolean zContainsKey;
        f8.d dVar;
        ArrayList<String> stringArrayList = bundle.getStringArrayList("modules_mount_result_info");
        if (stringArrayList == null || stringArrayList.size() > 1) {
            g0.a("DownloadHelper", "multi images callback, do not deal with.");
            return;
        }
        String str = stringArrayList.get(0).split(",")[0];
        String str2 = "";
        if (!TextUtils.isEmpty(str)) {
            f8.e eVarM = e.k().m(2);
            g0.a("DownloadHelper", eVarM.toString());
            i.e(str, "name");
            ArrayList arrayList = eVarM.f5749a;
            int size = arrayList.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    dVar = null;
                    break;
                } else {
                    if (str.equals(((f8.d) arrayList.get(i11)).f5735e)) {
                        dVar = (f8.d) arrayList.get(i11);
                        break;
                    }
                    i11++;
                }
            }
            str2 = dVar.f5736f;
        }
        String str3 = str2;
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        h hVar = this.f11081a;
        i.e(str3, "pkgName");
        synchronized (hVar.f11113n) {
            zContainsKey = hVar.f11113n.containsKey(str3);
        }
        if (zContainsKey) {
            if (i7 == 1) {
                e eVar = this.d;
                Context context = this.f11082b;
                h hVar2 = this.f11081a;
                eVar.getClass();
                g0.a("DownloadHelper", "dealWithScanStatus: " + i10);
                if (i10 == 1) {
                    g0.a("DownloadHelper", "mount failed.");
                    r8.a.X0(str3);
                    r8.a.j1(context, r8.a.T(), 0, str3, "", 0L, 2);
                    hVar2.f11116q++;
                    e.e(str3, hVar2);
                    e.n(context, str3);
                    r8.a.l(str3);
                } else if (i10 == 8) {
                    g0.a("DownloadHelper", "loading app: ".concat(str3));
                }
            } else if (i7 == 2) {
                e eVar2 = this.d;
                Context context2 = this.f11082b;
                boolean z10 = this.f11083c;
                h hVar3 = this.f11081a;
                eVar2.getClass();
                if (i10 == 5) {
                    r8.a.X0(str3);
                    r8.a.l(str3);
                    PackageInfo packageInfoU = r8.a.U(context2, str3);
                    if (packageInfoU != null) {
                        long longVersionCode = packageInfoU.getLongVersionCode();
                        String str4 = packageInfoU.versionName;
                        f0 f0VarJ = f0.j(context2);
                        f0VarJ.getClass();
                        g0.a("NotificationHelper", "notify pac has installed:".concat(str3));
                        Context context3 = f0VarJ.f8547a;
                        if (r8.a.L0()) {
                            g0.a("NotificationHelper", "silent download do not notify.");
                            z10 = z10;
                            context2 = context2;
                            str4 = str4;
                            longVersionCode = longVersionCode;
                        } else {
                            String string = context3.getString(R.string.recommended_app_install_success, r8.a.y(context3, str3));
                            try {
                                Drawable applicationIcon = context3.getPackageManager().getApplicationIcon(str3);
                                f0VarJ.b();
                                Notification.Builder smallIcon = new Notification.Builder(context3, "notify_pac_update").setAutoCancel(true).setContentTitle(string).setSmallIcon(R.drawable.notice_logo);
                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(applicationIcon.getIntrinsicWidth(), applicationIcon.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                                Canvas canvas = new Canvas(bitmapCreateBitmap);
                                applicationIcon.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                                applicationIcon.draw(canvas);
                                Notification.Builder largeIcon = smallIcon.setLargeIcon(bitmapCreateBitmap);
                                Intent intent = new Intent(context3, (Class<?>) StartAppService.class);
                                intent.putExtra("packageName", str3);
                                Notification.Builder group = largeIcon.setContentIntent(PendingIntent.getService(context3, str3.hashCode() % TarArchiveEntry.MILLIS_PER_SECOND, intent, 335544320)).setGroup("pac_install_success_group");
                                f0VarJ.x(group);
                                f0VarJ.d.notify(str3.hashCode() % TarArchiveEntry.MILLIS_PER_SECOND, group.build());
                            } catch (PackageManager.NameNotFoundException unused) {
                                g0.b("NotificationHelper", "can not find app icon, app install failed.");
                            }
                        }
                        Context context4 = context2;
                        r8.a.j1(context4, r8.a.T(), 1, str3, str4, longVersionCode, TarArchiveEntry.MILLIS_PER_SECOND);
                        if (!z10) {
                            f8.b bVar = f8.b.TYPE_PAC;
                            int iIntValue = ((Integer) ((x) r8.a.f8516f.get(bVar)).a(0, "success_count")).intValue() + 1;
                            ((x) r8.a.f8516f.get(bVar)).e(Integer.valueOf(iIntValue), "success_count");
                            int iIntValue2 = ((Integer) ((x) r8.a.f8516f.get(bVar)).a(0, "count")).intValue();
                            g0.a("DownloadHelper", "success: " + iIntValue + ", all=" + iIntValue2);
                            if (iIntValue == iIntValue2) {
                                f0 f0VarJ2 = f0.j(context4);
                                f0VarJ2.getClass();
                                g0.a(r11, "notify all packages installed.");
                                Context context5 = f0VarJ2.f8547a;
                                if (r8.a.L0()) {
                                    g0.a("NotificationHelper", "silent download, do not show notification.");
                                } else {
                                    String string2 = context5.getString(R.string.all_package_installed_tiltle);
                                    NotificationChannel notificationChannel = new NotificationChannel("notify_pac_update", "notify_pac_update", 4);
                                    NotificationManager notificationManager = f0VarJ2.d;
                                    notificationManager.createNotificationChannel(notificationChannel);
                                    f0VarJ2.b();
                                    Notification.Builder group2 = new Notification.Builder(context5, "notify_pac_update").setOngoing(true).setAutoCancel(true).setContentTitle(string2).setSmallIcon(R.drawable.notice_logo).setGroup("pac_install_success_group");
                                    f0VarJ2.x(group2);
                                    notificationManager.notify(20230705, group2.build());
                                    g0.a(r11, "auto dismiss when timeout, id: 20230705, timeout:30000");
                                    new Timer().schedule(new d0(1, f0VarJ2), 30000L);
                                }
                            }
                        }
                        hVar3.f11115p++;
                        f8.e eVarM2 = e.k().m(2);
                        g0.a("DownloadHelper", eVarM2.toString());
                        f8.d dVarE = eVarM2.e(str3);
                        g0.a("DownloadHelper", dVarE.toString());
                        q8.b.h(context4).x(dVarE);
                    } else {
                        e.n(context2, str3);
                        r8.a.j1(context2, r8.a.T(), 0, str3, "", 0L, 2);
                        hVar3.f11116q++;
                    }
                    e.e(str3, hVar3);
                }
            }
            StringBuilder sbR = a0.c.r("onCotaExeFinish, mount: ", i7, i10, ", state: ", ", bundle: ");
            sbR.append(bundle);
            g0.a("DownloadHelper", sbR.toString());
        }
    }
}
