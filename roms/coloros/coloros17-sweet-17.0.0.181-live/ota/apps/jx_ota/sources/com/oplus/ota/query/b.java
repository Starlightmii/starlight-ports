package com.oplus.ota.query;

import android.text.TextUtils;
import com.oplus.ota.OTAApplication;
import com.oplus.ota.db.PackageListInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.function.BiConsumer;
import kotlin.jvm.internal.j;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements BiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8068b;

    public /* synthetic */ b(Object obj, int i9) {
        this.f8067a = i9;
        this.f8068b = obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:18:0x008f  */
    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        byte b4;
        switch (this.f8067a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f8068b;
                String str = (String) obj;
                String str2 = (String) obj2;
                l.c("CheckNewVersionDownRunnable", "opex id:" + str + " checkDownResult:" + str2);
                int iLastIndexOf = str.lastIndexOf("_");
                String strSubstring = str.substring(0, iLastIndexOf);
                String strSubstring2 = str.substring(iLastIndexOf + 1);
                com.oplus.ota.opex.c cVar = new com.oplus.ota.opex.c();
                cVar.f8049a = "";
                cVar.f8050b = "";
                cVar.c = "";
                j.g(str2, "<set-?>");
                cVar.c = str2;
                j.g(strSubstring2, "<set-?>");
                cVar.f8050b = strSubstring2;
                j.g(strSubstring, "<set-?>");
                cVar.f8049a = strSubstring;
                arrayList.add(cVar);
                switch (str2) {
                    case "0":
                        b4 = 2;
                        break;
                    case "1":
                        b4 = 0;
                        break;
                    case "2":
                        b4 = 1;
                        break;
                    default:
                        b4 = -1;
                        break;
                }
                if (b4 == 0 || b4 == 1) {
                    l.c("OpexPackageHelper", "clearOpexPkgInfoById ".concat(str));
                    ic.b bVar = ic.b.f9933g;
                    bVar.getClass();
                    PackageListInfo packageListInfo = new PackageListInfo();
                    OTAApplication oTAApplication = bVar.f9934a;
                    if (oTAApplication == null) {
                        l.c("DbHelper", "getPackageWithId the context is null");
                        packageListInfo = null;
                    } else {
                        l.c("DbHelper", "getOpexPackageListInfo");
                        ic.b.b(oTAApplication.getContentResolver().query(ic.c.f9935a, ic.b.f9930b, dc.a.u("id='", str, "'"), null, null), packageListInfo);
                    }
                    if (packageListInfo != null && packageListInfo.f7943a.size() > 0) {
                        int size = packageListInfo.f7943a.size();
                        for (int i9 = 0; i9 < size; i9++) {
                            String str3 = (String) packageListInfo.f7951p.get(i9);
                            if (!TextUtils.isEmpty(str3)) {
                                File file = new File(str3);
                                if (file.exists()) {
                                    boolean zDelete = file.delete();
                                    l.c("OpexPackageHelper", "delete downloaded opexPkgFile " + packageListInfo.f7951p.get(i9) + ", result=" + zDelete);
                                }
                            }
                        }
                    }
                    ic.b bVar2 = ic.b.f9933g;
                    bVar2.getClass();
                    try {
                        bVar2.f9934a.getContentResolver().delete(ic.c.f9935a, "id='" + str + "'", null);
                    } catch (Exception e3) {
                        l.d("DbHelper", "remove type failed: " + e3);
                    }
                    Set set = (Set) ic.f.f9938f.h(new HashSet(), "opexIdSet");
                    set.remove(str);
                    l.c("OpexPackageHelper", "lastRecordOpexIdSet " + set);
                    ic.f.f9938f.t(set, "opexIdSet");
                }
                break;
            default:
                ((String[]) this.f8068b)[((Integer) obj2).intValue()] = (String) obj;
                break;
        }
    }
}
