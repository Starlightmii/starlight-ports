package com.oplus.ota.shelf;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.content.FileProvider;
import com.heytap.mcssdk.mode.CommandMessage;
import com.oplus.ota.db.PackageListInfo;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f8150a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar, Looper looper) {
        super(looper);
        this.f8150a = mVar;
    }

    public static ArrayList a(Message message) {
        Bundle data = message.getData();
        if (data == null) {
            n8.l.g("SotaRusUpdateManager", "getRusShelfInfoFromMsg: bundle is null");
            return new ArrayList();
        }
        ArrayList parcelableArrayList = data.getParcelableArrayList("rusInfo", RUSShelfInfo.class);
        return parcelableArrayList != null ? parcelableArrayList : new ArrayList();
    }

    public final void b(Message message) {
        m mVar = this.f8150a;
        mVar.f8153a.removeMessages(12027);
        n8.l.g("SotaRusUpdateManager", "handleFilterRusInfosResult");
        m.a(mVar);
        com.oplus.ota.service.g gVar = (com.oplus.ota.service.g) mVar.d.get("sotaQueryRUSInfos");
        if (gVar == null) {
            return;
        }
        ArrayList arrayListA = a(message);
        ArrayList arrayList = new ArrayList();
        mVar.f8156f.forEach(new j(0, arrayListA, arrayList));
        gVar.a(arrayList, 101);
    }

    public final void c(Message message) {
        ArrayList<? extends Parcelable> arrayList;
        Context context = this.f8150a.f8154b;
        PackageListInfo packageListInfoI = ic.b.f9933g.i();
        if (packageListInfoI == null || packageListInfoI.f7943a.isEmpty()) {
            arrayList = null;
        } else {
            arrayList = new ArrayList<>();
            for (int i9 = 0; i9 < packageListInfoI.f7943a.size(); i9++) {
                String str = hd.e.l(context) + "/" + (((String) packageListInfoI.f7943a.get(i9)) + "_" + ((String) packageListInfoI.f7944b.get(i9))) + ".zip";
                RUSShelfInfo rUSShelfInfo = new RUSShelfInfo();
                rUSShelfInfo.f8118a = (String) packageListInfoI.f7943a.get(i9);
                rUSShelfInfo.f8119b = str;
                rUSShelfInfo.f8120e = (String) packageListInfoI.f7944b.get(i9);
                rUSShelfInfo.f8121f = (String) packageListInfoI.G.get(i9);
                rUSShelfInfo.c = (String) packageListInfoI.D.get(i9);
                ArrayList arrayList2 = new ArrayList();
                try {
                    JSONArray jSONArray = new JSONArray((String) packageListInfoI.E.get(i9));
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        arrayList2.add(jSONArray.get(i9) + "");
                    }
                } catch (JSONException e3) {
                    dc.a.t(e3, new StringBuilder("parse rusPkgNames error = "), "ShelfOtaUtils");
                }
                rUSShelfInfo.f8122g = arrayList2;
                rUSShelfInfo.f8123h = ((Integer) packageListInfoI.F.get(i9)).toString();
                rUSShelfInfo.f8124i = 1;
                arrayList.add(rUSShelfInfo);
            }
            n8.l.c("ShelfOtaUtils", "getRusShelfInfo = " + arrayList);
        }
        if (arrayList != null && arrayList.isEmpty()) {
            if (n8.l.f11878b) {
                Log.w(n8.l.c, "handleRusInstall rusList is null, so install is fail");
            }
            this.f8150a.f8153a.obtainMessage(12020).sendToTarget();
            return;
        }
        Context context2 = this.f8150a.f8154b;
        n8.l.c("ShelfOtaUtils", "getRusSessionInfo");
        ArrayList arrayList3 = new ArrayList();
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<? extends Parcelable> it = arrayList.iterator();
            while (it.hasNext()) {
                RUSShelfInfo rUSShelfInfo2 = (RUSShelfInfo) it.next();
                File file = new File(rUSShelfInfo2.f8119b);
                if (file.exists()) {
                    Uri uriB = FileProvider.b(context2, "com.oplus.ota.fileprovider", file);
                    context2.grantUriPermission("com.oplus.romupdate", uriB, 65);
                    rUSShelfInfo2.f8119b = uriB.toString();
                    arrayList3.add(rUSShelfInfo2);
                    n8.l.c("ShelfOtaUtils", "uri == " + uriB.toString());
                } else {
                    n8.l.c("ShelfOtaUtils", rUSShelfInfo2.f8118a + ",apk file not found,install skip!!!");
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("sotaRUSConfig", arrayList);
        Request request = new Request();
        request.f8128b = bundle;
        request.f8127a = "sotaRusInstall";
        d(message, request, 12019, 12020, 12021);
    }

    public final void d(Message message, Request request, int i9, int i10, int i11) {
        int i12 = message.arg1;
        if (i12 > 2) {
            n8.l.c("SotaRusUpdateManager", "requestRusService retryMsg <" + i9 + "> failed, retryTime = " + i12);
            this.f8150a.f8153a.obtainMessage(i10).sendToTarget();
            return;
        }
        m mVar = this.f8150a;
        if (mVar.f8157g == null) {
            n8.l.c("SotaRusUpdateManager", "bindRUSService");
            ComponentName componentName = new ComponentName("com.oplus.romupdate", "com.oplus.ota.shelf.RUSShelfService");
            Intent intent = new Intent();
            intent.setComponent(componentName);
            mVar.f8157g = IShelfCtrl.Stub.asInterface(a.a.f(mVar.f8154b, intent, mVar.f8158h));
        }
        if (this.f8150a.f8157g != null) {
            try {
                n8.l.c("SotaRusUpdateManager", "requestIPCService request.bundle = " + request.f8128b + " methodName = " + request.f8127a);
                m mVar2 = this.f8150a;
                mVar2.f8157g.call(request, mVar2.f8159i);
                long jG = ic.i.f9941f.g("key_ota_shelf_filter_time_out", 5000L);
                n8.l.c("SotaRusUpdateManager", "LOAD_TIME_OUT = " + jG);
                this.f8150a.f8153a.sendEmptyMessageDelayed(i11, jG);
                return;
            } catch (Exception e3) {
                StringBuilder sbR = androidx.view.e.r(i9, "MSG <", "> failed");
                sbR.append(e3.getMessage());
                n8.l.c("SotaRusUpdateManager", sbR.toString());
                this.f8150a.f8153a.obtainMessage(i10).sendToTarget();
            }
        }
        this.f8150a.f8153a.obtainMessage(i9, i12 + 1, 0).sendToTarget();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        super.handleMessage(message);
        int i9 = message.what;
        dc.a.v(i9, "RUSHandler handleMessage msg = ", "SotaRusUpdateManager");
        int i10 = 0;
        switch (i9) {
            case 12019:
                c(message);
                return;
            case 12020:
                this.f8150a.f8153a.removeMessages(12021);
                Context context = this.f8150a.f8154b;
                n8.l.c("ShelfOtaUtils", "revokeRusFileUri");
                PackageListInfo packageListInfoI = ic.b.f9933g.i();
                if (packageListInfoI != null) {
                    for (int i11 = 0; i11 < packageListInfoI.f7943a.size(); i11++) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append((String) packageListInfoI.f7943a.get(i11));
                        sb2.append("_");
                        File file = new File(hd.e.l(context) + androidx.view.e.p(sb2, (String) packageListInfoI.f7944b.get(i11), ".zip"));
                        if (file.exists()) {
                            context.revokeUriPermission("com.oplus.romupdate", FileProvider.b(context, "com.oplus.ota.fileprovider", file), 1);
                        }
                    }
                }
                m.a(this.f8150a);
                ArrayList arrayListA = a(message);
                if (!arrayListA.isEmpty()) {
                    m mVar = this.f8150a;
                    mVar.getClass();
                    n8.l.g("SotaRusUpdateManager", "saveSotaRUSUpdateResult list = " + arrayListA);
                    try {
                        File file2 = new File(hd.e.l(mVar.f8154b), "rus_record.xml");
                        if (file2.exists() || file2.createNewFile()) {
                            FileOutputStream fileOutputStream = new FileOutputStream(file2);
                            try {
                                Parcel parcelObtain = Parcel.obtain();
                                parcelObtain.writeInt(arrayListA.size());
                                for (int i12 = 0; i12 < arrayListA.size(); i12++) {
                                    ((RUSShelfInfo) arrayListA.get(i12)).writeToParcel(parcelObtain, 0);
                                }
                                fileOutputStream.write(parcelObtain.marshall());
                                parcelObtain.recycle();
                                fileOutputStream.close();
                            } catch (Throwable th) {
                                try {
                                    fileOutputStream.close();
                                    break;
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        }
                    } catch (Exception e3) {
                        n8.l.c("SotaRusUpdateManager", "saveInstallRecordAppList Exception," + e3);
                    }
                    i10 = 101;
                }
                com.oplus.ota.service.g gVar = (com.oplus.ota.service.g) this.f8150a.d.get("sotaRusInstall");
                if (gVar == null) {
                    return;
                }
                gVar.b(i10, this.f8150a.f8155e);
                return;
            case 12021:
                n8.l.i("SotaRusUpdateManager", "MSG_SOTA_RUS_INSTALL_TIMEOUT");
                c(message);
                return;
            case 12022:
                Request request = new Request();
                request.f8127a = "sotaNotifyRUSUpdate";
                d(message, request, 12022, 12023, 12024);
                return;
            case 12023:
                m mVar2 = this.f8150a;
                mVar2.f8153a.removeMessages(12024);
                m.a(mVar2);
                return;
            case 12024:
                n8.l.i("SotaRusUpdateManager", "MSG_SOTA_BOOT_NOTIFY_RUS_UPDATE_TIMEOUT");
                m mVar3 = this.f8150a;
                mVar3.f8153a.removeMessages(12024);
                m.a(mVar3);
                return;
            case 12025:
                m mVar4 = this.f8150a;
                ArrayList arrayList = new ArrayList();
                String str = (String) ic.f.f9938f.l("", "new_shelf_rus_list_array");
                if (!TextUtils.isEmpty(str)) {
                    try {
                        JSONArray jSONArray = new JSONArray(str);
                        while (i10 < jSONArray.length()) {
                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                            ShelfInfo shelfInfo = new ShelfInfo();
                            shelfInfo.f8131a = jSONObjectOptJSONObject.optString("sotaVersion");
                            shelfInfo.c = jSONObjectOptJSONObject.optString("moduleName");
                            shelfInfo.f8132b = jSONObjectOptJSONObject.optInt("moduleVersion");
                            shelfInfo.f8137i = jSONObjectOptJSONObject.optString(CommandMessage.CODE);
                            arrayList.add(shelfInfo);
                            i10++;
                        }
                    } catch (JSONException e10) {
                        dc.a.t(e10, new StringBuilder("getSotaRUSList error = "), "ShelfOtaUtils");
                    }
                }
                mVar4.f8156f = arrayList;
                if (this.f8150a.f8156f.isEmpty()) {
                    this.f8150a.f8153a.sendMessage(this.f8150a.f8153a.obtainMessage(12026));
                    return;
                }
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                this.f8150a.f8156f.forEach(new i(arrayList2, 0));
                Bundle bundle = new Bundle();
                bundle.putParcelableArrayList("sotaRUSConfig", arrayList2);
                Request request2 = new Request();
                request2.f8128b = bundle;
                request2.f8127a = "sotaQueryRUSInfos";
                d(message, request2, 12025, 12026, 12027);
                return;
            case 12026:
                b(message);
                return;
            case 12027:
                n8.l.i("SotaRusUpdateManager", "MSG_SOTA_FILTER_RUS_INFOS_TIMEOUT");
                b(message);
                return;
            default:
                dc.a.v(i9, "RUSHandler unknown msg = ", "SotaRusUpdateManager");
                return;
        }
    }
}
