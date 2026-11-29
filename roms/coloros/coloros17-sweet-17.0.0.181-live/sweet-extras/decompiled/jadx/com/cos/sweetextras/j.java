package com.cos.sweetextras;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ SweetExtrasActivity b;

    public /* synthetic */ j(SweetExtrasActivity sweetExtrasActivity, int i) {
        this.a = i;
        this.b = sweetExtrasActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Map statusMap = ExtrasClient.getStatusMap();
                a config = ExtrasClient.getConfig("keybox_active");
                boolean zA = config.a();
                String str = config.b;
                this.b.runOnUiThread(new i(this, statusMap, (!zA || str.isEmpty()) ? null : KeyboxValidator.parseAndValidate(str), ExtrasClient.getConfig("pif"), ExtrasClient.getConfig("patch"), ExtrasClient.getConfig("targets")));
                break;
            case M3E.ICON_BACK /* 1 */:
                a config2 = ExtrasClient.getConfig("pif");
                boolean zA2 = config2.a();
                String str2 = config2.b;
                if (!zA2 || str2.trim().isEmpty()) {
                    str2 = "{\n  \"BRAND\": \"google\",\n  \"MANUFACTURER\": \"Google\",\n  \"MODEL\": \"Pixel 9 Pro\",\n  \"PRODUCT\": \"caiman_beta\",\n  \"DEVICE\": \"caiman\",\n  \"FINGERPRINT\": \"\",\n  \"SECURITY_PATCH\": \"2026-11-05\",\n  \"spoofBuild\": true,\n  \"spoofProps\": true,\n  \"spoofProvider\": true\n}";
                }
                this.b.runOnUiThread(new p(this, str2, 3));
                break;
            case M3E.ICON_SHIELD /* 2 */:
                a config3 = ExtrasClient.getConfig("patch");
                this.b.runOnUiThread(new p(this, config3.a() ? config3.b : "", 5));
                break;
            case M3E.ICON_CLOUD /* 3 */:
                a config4 = ExtrasClient.getConfig("targets");
                Map targetsText = SweetExtrasActivity.parseTargetsText(config4.a() ? config4.b : "");
                SweetExtrasActivity sweetExtrasActivity = this.b;
                PackageManager packageManager = sweetExtrasActivity.getPackageManager();
                List<ApplicationInfo> installedApplications = packageManager.getInstalledApplications(0);
                ArrayList arrayList = new ArrayList();
                for (ApplicationInfo applicationInfo : installedApplications) {
                    boolean z = true;
                    boolean z2 = (applicationInfo.flags & 1) == 0;
                    if (!"com.google.android.gms".equals(applicationInfo.packageName) && !"com.android.vending".equals(applicationInfo.packageName) && !"com.google.android.apps.walletnfcrel".equals(applicationInfo.packageName) && !targetsText.containsKey(applicationInfo.packageName)) {
                        z = false;
                    }
                    if (z2 || z) {
                        arrayList.add(applicationInfo);
                    }
                }
                Collections.sort(arrayList, new s(targetsText, packageManager));
                sweetExtrasActivity.runOnUiThread(new u(this, arrayList, packageManager, targetsText));
                break;
            default:
                a config5 = ExtrasClient.getConfig("targets");
                this.b.runOnUiThread(new p(this, config5.a() ? config5.b : "", 8));
                break;
        }
    }
}
