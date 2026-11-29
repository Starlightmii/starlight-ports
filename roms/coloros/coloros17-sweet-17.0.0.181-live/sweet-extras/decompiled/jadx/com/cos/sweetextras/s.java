package com.cos.sweetextras;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import java.util.Comparator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class s implements Comparator {
    public final /* synthetic */ Map a;
    public final /* synthetic */ PackageManager b;

    public s(Map map, PackageManager packageManager) {
        this.a = map;
        this.b = packageManager;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        ApplicationInfo applicationInfo = (ApplicationInfo) obj;
        ApplicationInfo applicationInfo2 = (ApplicationInfo) obj2;
        String str = applicationInfo.packageName;
        Map map = this.a;
        boolean zContainsKey = map.containsKey(str);
        if (zContainsKey != map.containsKey(applicationInfo2.packageName)) {
            return zContainsKey ? -1 : 1;
        }
        PackageManager packageManager = this.b;
        return String.valueOf(packageManager.getApplicationLabel(applicationInfo)).compareToIgnoreCase(String.valueOf(packageManager.getApplicationLabel(applicationInfo2)));
    }
}
