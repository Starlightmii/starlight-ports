package com.oplus.ota.shelf;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends ICallObserver.Stub {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f8161a;

    public o(p pVar) {
        this.f8161a = pVar;
    }

    @Override // com.oplus.ota.shelf.ICallObserver
    public final void onCallResult(Response response) {
        ArrayList arrayList;
        JSONArray jSONArray;
        int i9 = 0;
        if (response == null) {
            n8.l.c("SotaUpdateManager", "onCallResult,response == null");
            p.b(this.f8161a);
            return;
        }
        String str = response.f8129a;
        int i10 = response.f8130b;
        Bundle bundle = response.c;
        n8.l.c("SotaUpdateManager", "onCallResult methodName = " + str + ",bundle = " + bundle);
        if (TextUtils.isEmpty(str)) {
            n8.l.c("SotaUpdateManager", "methodName is null");
            p.b(this.f8161a);
            return;
        }
        str.getClass();
        switch (str) {
            case "installStageAppList":
                n8.l.c("SotaUpdateManager", "INSTALL_STAGE_APP_LIST");
                this.f8161a.f8165e.removeMessages(12008);
                p pVar = this.f8161a;
                pVar.getClass();
                n8.l.c("SotaUpdateManager", "performUpdatePreInstallProgress");
                if (bundle == null) {
                    n8.l.c("SotaUpdateManager", "performUpdatePreInstallProgress,bundle is null");
                    pVar.j(-2000);
                    return;
                }
                com.oplus.ota.service.h hVar = (com.oplus.ota.service.h) pVar.d.get("installStageAppList");
                ArrayList<ShelfInfo> parcelableArrayList = bundle.getParcelableArrayList("appList");
                n nVar = pVar.f8165e;
                if (i10 == 1) {
                    n8.l.d("SotaUpdateManager", "ShelfConstants.CALL_RESULT.SUCCESS");
                    g.w(pVar.f8164b);
                    pVar.m();
                    if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
                        n8.l.d("SotaUpdateManager", "shelfAppInfoList is empty,unzip failed");
                        pVar.j(-2000);
                        return;
                    }
                    d.b(pVar.e(parcelableArrayList));
                    g.y("done");
                    pVar.f8166f = 0.0f;
                    Message messageObtainMessage = nVar.obtainMessage();
                    messageObtainMessage.what = 12016;
                    nVar.sendMessageDelayed(messageObtainMessage, 500L);
                    return;
                }
                if (i10 != 2) {
                    pVar.j(-2000);
                    return;
                }
                n8.l.d("SotaUpdateManager", "ShelfConstants.CALL_RESULT.PROCESS");
                nVar.sendEmptyMessageDelayed(12008, 180000L);
                if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
                    n8.l.d("SotaUpdateManager", "shelfAppInfoList is empty");
                    pVar.j(-2000);
                    return;
                }
                for (ShelfInfo shelfInfo : parcelableArrayList) {
                    n8.l.c("SotaUpdateManager", "returned appInfo : " + shelfInfo);
                    if (shelfInfo.f8135g != -1000) {
                        i9++;
                    }
                }
                float size = i9 / parcelableArrayList.size();
                StringBuilder sbR = androidx.view.e.r(i9, "current = ", " ,shelfAppInfoList.size() = ");
                sbR.append(parcelableArrayList.size());
                sbR.append(" ,percent = ");
                sbR.append(size);
                n8.l.c("SotaUpdateManager", sbR.toString());
                if (hVar != null) {
                    hVar.a(size);
                    return;
                }
                return;
            case "filterAppList":
                this.f8161a.f8165e.removeMessages(12012);
                p pVar2 = this.f8161a;
                pVar2.getClass();
                n8.l.c("SotaUpdateManager", "performShelfSecondCheck");
                if (bundle == null) {
                    n8.l.c("SotaUpdateManager", "sota callback for filter,bundle == null");
                    pVar2.f8165e.sendEmptyMessage(12012);
                    return;
                }
                ArrayList<ShelfInfo> parcelableArrayList2 = bundle.getParcelableArrayList("appList");
                if (parcelableArrayList2 == null || parcelableArrayList2.isEmpty()) {
                    n8.l.c("SotaUpdateManager", "sota callback for filter,appInfoList is null!");
                    pVar2.f8165e.sendEmptyMessage(12012);
                    return;
                }
                n8.l.c("SotaUpdateManager", "sota callback for filter, appInfoList = " + parcelableArrayList2.toString());
                Context context = pVar2.f8164b;
                if (context == null || parcelableArrayList2.isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList();
                    String strI = ic.f.f9938f.i("sota_no_update_list");
                    if (strI.isEmpty()) {
                        jSONArray = new JSONArray();
                    } else {
                        try {
                            jSONArray = new JSONArray(strI);
                        } catch (JSONException e3) {
                            throw new RuntimeException(e3);
                        }
                    }
                    for (ShelfInfo shelfInfo2 : parcelableArrayList2) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(shelfInfo2);
                        sb2.append(",filterResult = ");
                        dc.a.r(sb2, shelfInfo2.f8134f, "ShelfOtaUtils");
                        int i11 = shelfInfo2.f8134f;
                        if (i11 == 1 || i11 == 64) {
                            ShelfInfo shelfInfo3 = new ShelfInfo();
                            shelfInfo3.f8131a = shelfInfo2.f8131a;
                            shelfInfo3.f8132b = g.e(context, shelfInfo2.f8131a);
                            arrayList.add(shelfInfo3);
                        }
                        if (shelfInfo2.f8134f == 64) {
                            jSONArray.put(g.a(g.d(shelfInfo2.f8131a), g.m(shelfInfo2.f8131a), shelfInfo2.f8131a));
                        }
                    }
                    ic.f.f9938f.u(jSONArray.toString(), "sota_no_update_list");
                    n8.l.c("ShelfOtaUtils", "appListInfo == " + arrayList.toString());
                }
                if (arrayList != null && !arrayList.isEmpty()) {
                    pVar2.i(arrayList, 100);
                    return;
                } else {
                    n8.l.c("SotaUpdateManager", "sota callback for filter, shelfInfoWithVersionList is null, all apps is not matched!");
                    pVar2.f8165e.sendEmptyMessage(12012);
                    return;
                }
            case "installStageApexList":
                n8.l.c("SotaUpdateManager", "INSTALL_STAGE_APEX_LIST");
                synchronized (this.f8161a.f8163a) {
                    p.c(this.f8161a, bundle, i10);
                    break;
                }
                return;
            case "abandonStageApp":
                p pVar3 = this.f8161a;
                pVar3.getClass();
                pVar3.h(ic.f.f9938f.e(-3002, "sota_abandon_reason"));
                return;
            case "abandonStageApex":
                n8.l.c("SotaUpdateManager", "ABANDON_STAGE_APEX");
                return;
            default:
                p.b(this.f8161a);
                return;
        }
    }
}
