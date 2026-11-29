package hd;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.provider.Settings;
import android.view.ContextThemeWrapper;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import com.oplus.ota.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ContextThemeWrapper f9681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9682b;
    public final /* synthetic */ q c;

    public p(q qVar, Context context, String str) {
        this.c = qVar;
        this.f9681a = n8.g.P1(R.style.DarkDialogStyle, context);
        this.f9682b = str;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        HashMap map;
        gc.a aVar;
        ArrayList arrayList = new ArrayList();
        ContextThemeWrapper contextThemeWrapper = this.f9681a;
        ArrayList arrayListT = kotlin.reflect.w.t();
        List list = gc.d.f9219a;
        int iIndexOf = list.indexOf("packageName");
        int iIndexOf2 = list.indexOf(Fields.VERSION_CODE);
        n8.l.c("CompatibilityUtil", "packageName = " + iIndexOf + " versionCode = " + iIndexOf2);
        if (arrayListT.size() > 100) {
            n8.l.c("CompatibilityUtil", "getAllPackageInfosMap--filterSystem = true---filterVersionCodeMajor = true");
            map = new HashMap();
            List<PackageInfo> arrayList2 = new ArrayList<>();
            try {
                arrayList2 = contextThemeWrapper.getPackageManager().getInstalledPackages(0);
            } catch (Exception e3) {
                n8.l.c("CompatibilityUtil", "getPackageInfos" + e3.getMessage());
            }
            for (PackageInfo packageInfo : arrayList2) {
                if ((packageInfo.applicationInfo.flags & 1) == 0) {
                    gc.g gVar = new gc.g();
                    gVar.f9222a = String.valueOf(packageInfo.getLongVersionCode() & 4294967295L);
                    map.put(packageInfo.packageName, gVar);
                }
            }
        } else {
            map = null;
        }
        ArrayList<String> arrayList3 = new ArrayList();
        Iterator it = arrayListT.iterator();
        while (it.hasNext()) {
            try {
                String[] strArrSplit = ((String) it.next()).split("%compabilitySharedprefSeparator%");
                if (strArrSplit.length != gc.d.f9219a.size()) {
                    n8.l.i("CompatibilityUtil", "compability_result_sharedpref_order size error");
                } else {
                    String str = strArrSplit[iIndexOf];
                    gc.g gVarS = map != null ? (gc.g) map.get(str) : kotlin.reflect.w.s(contextThemeWrapper, str);
                    if (gVarS != null && strArrSplit[iIndexOf2].equals(gVarS.f9222a)) {
                        arrayList3.add(str);
                    }
                }
            } catch (Exception e10) {
                n8.l.i("CompatibilityUtil", "getIncompatibleAppList error" + e10.getMessage());
            }
        }
        for (String str2 : arrayList3) {
            String str3 = n8.g.f11863a;
            if (contextThemeWrapper == null || str2 == null) {
                aVar = null;
            } else {
                PackageManager packageManager = contextThemeWrapper.getPackageManager();
                try {
                    ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str2, 0);
                    aVar = new gc.a();
                    aVar.f9213a = applicationInfo.loadIcon(packageManager);
                    aVar.f9214b = applicationInfo.loadLabel(packageManager).toString();
                } catch (PackageManager.NameNotFoundException e11) {
                    e11.printStackTrace();
                    aVar = null;
                }
            }
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        List list = (List) obj;
        q qVar = this.c;
        androidx.appcompat.app.j jVar = (androidx.appcompat.app.j) qVar.d;
        if (jVar != null) {
            jVar.cancel();
        }
        ContextThemeWrapper contextThemeWrapper = this.f9681a;
        if (Settings.canDrawOverlays(contextThemeWrapper)) {
            qVar.d = qVar.D(contextThemeWrapper, this.f9682b, list);
        } else {
            n8.l.c("OTA_NoticeAlertDialog", "There are no overlays right to showCompatibilityDialog, so return");
        }
    }
}
