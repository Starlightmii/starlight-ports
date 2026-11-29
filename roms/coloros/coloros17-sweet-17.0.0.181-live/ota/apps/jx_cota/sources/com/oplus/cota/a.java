package com.oplus.cota;

import a0.c;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.operator.OplusOperatorManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.heytap.mcssdk.PushService;
import com.oplus.cota.main.activity.CompanyDownloadActivity;
import com.oplus.cota.main.receiver.BootReceiver;
import com.oplus.cota.main.service.CotaService;
import f8.b;
import java.util.ArrayList;
import ka.i;
import r8.g0;
import r8.r;
import r8.s;
import r8.t;
import r8.x;

/* JADX INFO: loaded from: classes.dex */
public final class a extends OplusOperatorManager.CotaObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CotaApplication f5249a;

    public a(CotaApplication cotaApplication) {
        this.f5249a = cotaApplication;
    }

    public final void onCotaExeFinish(int i7, int i10, Bundle bundle) {
        PackageManager packageManager;
        int i11 = (i7 * 10) + i10;
        c.w("onCotaExeFinish:", i11, "CotaApplication");
        if (i11 == 41) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("modules_that_will_be_roll_back");
            if (stringArrayList != null && !stringArrayList.isEmpty()) {
                int size = stringArrayList.size();
                int i12 = 0;
                while (i12 < size) {
                    String str = stringArrayList.get(i12);
                    i12++;
                    b bVar = b.TYPE_COMPANY;
                    if (str.contains("my_company")) {
                        h9.a.b(this.f5249a.getContentResolver(), "pref.company_clear_notify", 1);
                        CompanyDownloadActivity.z(CotaApplication.f5245c, "fromClear");
                        Context context = CotaApplication.f5245c;
                        ArrayMap arrayMap = new ArrayMap();
                        r8.a.d(arrayMap);
                        arrayMap.put("package_name", ((x) r8.a.f8516f.get(t.b().f8645m)).a("", "pref.mount_company_pkg_name") + "");
                        arrayMap.put("package_version_name", ((x) r8.a.f8516f.get(t.b().f8645m)).a("", "pref.mount_company_version_name") + "");
                        arrayMap.put("package_type", "ENT");
                        c.u(arrayMap, new StringBuilder("report sendResetCustomization : "), "StatisticsUtil");
                        r8.a.a1(context, "reset_customization", arrayMap);
                        r8.a.g(1, CotaApplication.f5245c, "UpdateDialog Dismiss");
                        r rVarE = s.e(1);
                        String str2 = (String) ((x) r8.a.f8516f.get(bVar)).b("pref.company_orderId");
                        if (!r8.a.i(rVarE) && !TextUtils.isEmpty((CharSequence) rVarE.I.d.get("orderId"))) {
                            str2 = (String) rVarE.I.d.get("orderId");
                        }
                        Intent intent = new Intent(CotaApplication.f5245c, (Class<?>) CotaService.class);
                        intent.putExtra("statusCallbackType", "revertStatus");
                        intent.putExtra("statusCallbackStatus", "1");
                        intent.putExtra("statusCallbackOrderId", str2);
                        intent.setAction("com.oplus.cota.COMPANY_STATUS_CALLBACK");
                        CotaApplication.f5245c.startService(intent);
                    }
                }
            }
            Context context2 = CotaApplication.f5245c;
            h8.a aVar = h8.b.f6274a;
            i.e(context2, "context");
            if (PushService.getInstance().isSupportPushByClient(context2)) {
                g0.a("PushUtils", "push unregister");
                PushService.getInstance().unRegister(null);
            }
            Context context3 = CotaApplication.f5245c;
            if (context3 != null && (packageManager = context3.getApplicationContext().getPackageManager()) != null) {
                packageManager.setComponentEnabledSetting(new ComponentName(context3, (Class<?>) BootReceiver.class), 1, 1);
            }
            OplusOperatorManager.getInstance().unregisterCotaObserver(this);
        }
    }
}
