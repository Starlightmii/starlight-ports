package com.oplus.ota.service;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.os.Process;
import android.os.RemoteException;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.allawn.cryptography.util.cbor.CborTagType;
import com.customer.feedback.sdk.model.RequestData;
import com.google.android.managementapi.oemsystemupdate.model.Instruction;
import com.google.android.managementapi.oemsystemupdate.model.SystemUpdate;
import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.mspsdk.constants.MspSdkCode;
import com.heytap.nearx.tangramconfig.stat.Const;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.drs.statistics.DataTypeConstants;
import com.oplus.drs.statistics.OplusTrack;
import com.oplus.ota.amapi.OtaAmapiOemClientHooks;
import com.oplus.ota.db.PackageListInfo;
import com.oplus.ota.enterprise.EnterpriseOTAService;
import hd.q;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import kotlin.reflect.w;
import n8.l;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OTAService f8116a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(OTAService oTAService, Looper looper) {
        super(looper);
        this.f8116a = oTAService;
    }

    public final void a(int i9) {
        PackageListInfo packageListInfoC = ic.b.f9933g.c();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < packageListInfoC.f7943a.size(); i10++) {
            arrayList.add("component:" + ((String) packageListInfoC.f7943a.get(i10)) + ":" + ((String) packageListInfoC.f7944b.get(i10)) + ";url:" + ((String) packageListInfoC.f7947g.get(i10)) + ";manualUrl:" + ((String) packageListInfoC.f7948h.get(i10)) + ";type:" + packageListInfoC.c.get(i10) + Constants.DataMigration.SPLIT_TAG);
        }
        b(arrayList, i9);
    }

    public final void b(ArrayList arrayList, int i9) {
        String str;
        Context context = this.f8116a.f8096i;
        String strI = ic.f.f9938f.i("downLoadFailureUrl");
        long jG = ic.f.f9938f.g("total_download_time", -1L) / 1000;
        String strI2 = ic.f.f9938f.i("cdn_header_field");
        if (TextUtils.isEmpty(strI2)) {
            strI2 = n8.g.P(strI);
        }
        long jM = ic.b.f9933g.m();
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("download_failed_reason", String.valueOf(i9));
        if (com.oplus.ota.shelf.g.q()) {
            arrayMap.put("upgrade_type", String.valueOf(1));
        } else {
            arrayMap.put("upgrade_type", String.valueOf(0));
        }
        arrayMap.put("failed_component_info", String.valueOf(arrayList));
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = n8.g.f11863a;
        arrayMap.put("downLoadFailureTime", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(jCurrentTimeMillis)));
        arrayMap.put("downLoadFailureUrl", strI);
        arrayMap.put(RequestData.TYPE_BRAND, n8.h.c());
        arrayMap.put("CDNVendor", strI2);
        int iB = u4.d.B(context);
        if (iB == 1) {
            str = "WIFI";
        } else if (iB != 2) {
            str = iB != 6 ? "OTHER" : "BLUETOOTH";
        } else {
            str = "MOBILE";
        }
        arrayMap.put("networkType", str);
        arrayMap.put("avgDownloadSpeed", u4.d.q(jG, jM));
        ed.a.b(arrayMap, "report ota download failed: ");
        ed.a.c(context, arrayMap);
        OplusTrack.getInstance("2002").onCommon(context, "ota_report", "ota_download_failed", arrayMap);
        OtaAmapiOemClientHooks.onDownloadFailed(this.f8116a.f8096i, i9, null);
        n8.g.M2(this.f8116a.f8096i, "download_job", false);
    }

    public final void c() {
        Context context = this.f8116a.f8096i;
        ArrayMap arrayMap = new ArrayMap();
        long jG = ic.f.f9938f.g("download_begin_time", System.currentTimeMillis());
        ic.f.f9938f.m("download_begin_time");
        long jCurrentTimeMillis = System.currentTimeMillis();
        arrayMap.put("download_start_time", String.valueOf(jG));
        arrayMap.put("download_finish_time", String.valueOf(jCurrentTimeMillis));
        long jM = ic.b.f9933g.m();
        arrayMap.put("package_size", String.valueOf(jM));
        long jG2 = ic.f.f9938f.g("total_download_time", -1L) / 1000;
        arrayMap.put("total_time", String.valueOf(jG2));
        if (jG2 != 0) {
            arrayMap.put("average_speed", new DecimalFormat("0").format((jM / 1024) / jG2) + " KB/s");
        } else {
            arrayMap.put("average_speed", "0 KB/s");
        }
        arrayMap.put("auto_install_switch_value", String.valueOf(Settings.Global.getInt(context.getContentResolver(), "can_update_at_night", 0)));
        arrayMap.put("auto_install_time_range", dd.a.y(context));
        if (com.oplus.ota.shelf.g.q()) {
            arrayMap.put("upgrade_type", String.valueOf(1));
        } else {
            arrayMap.put("upgrade_type", String.valueOf(0));
            arrayMap.put(ClientDataEntity.COL_RETRY_COUNT, String.valueOf(ic.f.f9938f.e(0, "flow_query_refuse_download_total_count")));
        }
        ed.a.b(arrayMap, "report ota download success: ");
        ed.a.c(context, arrayMap);
        OplusTrack.getInstance("2002").onCommon(context, "ota_report", "ota_download_success", arrayMap);
        OtaAmapiOemClientHooks.onDownloadFinishedSuccess(this.f8116a.f8096i);
        n8.g.M2(this.f8116a.f8096i, "download_job", false);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        boolean z10;
        boolean z11;
        boolean z12;
        super.handleMessage(message);
        int i9 = message.what;
        OTAService oTAService = this.f8116a;
        if (i9 == 1001) {
            l.g("OTAService", "MSG_OTA_START_QUERY_UPDATE");
            n8.g.M2(oTAService.f8096i, "query_job", true);
            long jCurrentTimeMillis = System.currentTimeMillis();
            dd.a.Z(oTAService.f8096i);
            if (Settings.Secure.getInt(oTAService.f8096i.getContentResolver(), "user_setup_complete", 0) == 1) {
                a8.e.j(oTAService.f8096i);
            }
            if (ec.g.s()) {
                l.c("OTAService", "VAB is Merging, No need to query update and start to query description!");
                sendEmptyMessage(1002);
                return;
            }
            long jG = jCurrentTimeMillis - ic.f.v().g("ota_last_check_time", 0L);
            if (jG >= 0 && jG <= 1000) {
                l.c("OTAService", "The new update distance is 1 seconds less than last check OR localUpdate return!");
                return;
            }
            if (ic.f.v().b("is_local_update")) {
                if (oTAService.f8098p != null) {
                    try {
                        oTAService.f8098p.hasUpdate(-1);
                        return;
                    } catch (RemoteException e3) {
                        l.d("OTAService", "remote has exception:" + e3.getMessage());
                        return;
                    }
                }
                return;
            }
            if (n8.g.o1(oTAService.f8096i)) {
                l.c("OTAService", "under roaming do not trigger");
                return;
            }
            if (dd.a.I(oTAService.f8096i)) {
                ic.f.v().s("ota_last_check_time", jCurrentTimeMillis);
                Bundle data = message.getData();
                oTAService.C(new com.oplus.ota.query.g(oTAService.f8096i, this, "query_version_update", data != null ? data.getString("query_update_mode", "manual") : "manual"));
                return;
            } else {
                if (oTAService.f8098p == null) {
                    dc.a.m(i9, "mUiObserver is empty , can`t deal with the msg ", "OTAService");
                    return;
                }
                try {
                    oTAService.f8098p.hasUpdate(-1);
                    return;
                } catch (RemoteException e10) {
                    e10.printStackTrace();
                    return;
                }
            }
        }
        if (i9 == 1002) {
            if (com.oplus.ota.shelf.g.r()) {
                l.c("OTAService", "start check shelf ota description!");
                oTAService.C(new com.oplus.ota.shelf.query.b(oTAService.f8096i, this, 0));
                return;
            } else {
                l.c("OTAService", "start update new description!");
                oTAService.C(new com.oplus.ota.query.g(oTAService.f8096i, this, "query_description", "manual"));
                return;
            }
        }
        if (i9 == 7002) {
            Bundle data2 = message.getData();
            if (data2 == null) {
                l.c("OTAService", "bundle is empty");
                data2 = new Bundle();
            }
            int i10 = data2.getInt("reason", 7002);
            if (oTAService.f8098p == null) {
                dc.a.m(i9, "mUiObserver is empty , can`t deal with the msg ", "OTAService");
                return;
            }
            try {
                oTAService.f8098p.showVerifyResult(i9, i10);
                return;
            } catch (RemoteException e11) {
                e11.printStackTrace();
                return;
            }
        }
        if (i9 == 7003) {
            if (oTAService.f8098p != null) {
                try {
                    oTAService.f8098p.changeLoadingFragment();
                } catch (RemoteException e12) {
                    e12.printStackTrace();
                }
            }
            n8.g.j(oTAService.f8096i);
            n8.g.z(oTAService.f8096i, true);
            n8.g.C(oTAService.f8096i);
            sendEmptyMessage(DataTypeConstants.USER_ACTION);
            return;
        }
        if (i9 == 11001) {
            a(message.getData().getInt("failedReason"));
            if (oTAService.f8098p == null) {
                dc.a.m(i9, "mUiObserver is empty , can`t deal with the msg ", "OTAService");
                return;
            }
            try {
                oTAService.f8098p.hasUpdate(1);
                return;
            } catch (RemoteException e13) {
                e13.printStackTrace();
                return;
            }
        }
        if (i9 == 11002) {
            try {
                Bundle data3 = message.getData();
                String string = data3 != null ? data3.getString(ClientDataEntity.COL_DATA, "") : "";
                l.h("OTAService", "push result feedbackStr = " + string, null);
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                oTAService.C(new a5.e(oTAService.f8096i, 1, new JSONObject(string), false));
                return;
            } catch (Exception e14) {
                e14.printStackTrace();
                return;
            }
        }
        if (i9 == 11201) {
            oTAService.C(new ad.c(oTAService.f8096i, 2));
            return;
        }
        if (i9 != 11202) {
            if (i9 == 12001) {
                l.c("OTAService", "MSG_OTA_START_FILTER_APP_LIST");
                oTAService.B = true;
                String str = n8.g.f11863a;
                Bundle data4 = message.getData();
                ic.f.v().o("shelf_query_mode", data4 != null ? data4.getString("query_update_mode", "manual") : "manual");
                oTAService.f8105y.addStageProtectInfo(oTAService.f8096i.getPackageName(), 7200000L);
                oTAService.E = 2;
                oTAService.C.k(oTAService.L);
                oTAService.D.e(oTAService.K);
                return;
            }
            if (i9 == 12002) {
                l.c("OTAService", "MSG_OTA_START_CHECK_SHELF_OTA");
                if (OTAService.B(oTAService, message)) {
                    OTAService.w(oTAService);
                    return;
                }
                return;
            }
            if (i9 == 1004) {
                l.g("OTAService", "MSG_OTA_START_DB_TASTE");
                ic.f fVarV = ic.f.v();
                String strJ = fVarV.j("taste_version_data", "");
                String strJ2 = fVarV.j("taste_sota_version_data", "");
                if (!strJ.isEmpty()) {
                    oTAService.C(new com.oplus.ota.query.f(oTAService.f8096i, this, 2));
                    return;
                } else if (!strJ2.isEmpty()) {
                    oTAService.C(new com.oplus.ota.shelf.query.b(oTAService.f8096i, this, 1));
                    return;
                } else {
                    l.i("OTAService", "No valid OTA data found in shared preferences");
                    oTAService.c.obtainMessage(MspSdkCode.EXCEPTION_CODE_2001_DOWN_APP).sendToTarget();
                    return;
                }
            }
            if (i9 == 2001) {
                int iF = ic.f.v().f("update_state");
                if (1 > iF || iF >= 14) {
                    l.c("OTAService", "ota never query the update or after install wait for report!");
                    hd.g.j(oTAService.f8096i).b();
                    n8.g.D(oTAService.f8096i);
                    if (oTAService.f8098p != null) {
                        try {
                            oTAService.f8098p.hasUpdate(0);
                        } catch (RemoteException e15) {
                            e15.printStackTrace();
                        }
                    } else {
                        dc.a.m(i9, "mUiObserver is empty , can`t deal with the msg ", "OTAService");
                    }
                    sendEmptyMessage(1002);
                } else {
                    Message message2 = new Message();
                    message2.what = 10003;
                    Bundle bundle = new Bundle();
                    bundle.putInt("checkDownType", 1);
                    message2.setData(bundle);
                    sendMessage(message2);
                }
                ic.i.v().m("ota_push_action_flags");
                ic.i.v().m("ota_push_expect_version_code");
                return;
            }
            if (i9 == 12010) {
                com.oplus.ota.shelf.g.y("none");
                if (oTAService.f8098p != null) {
                    try {
                        oTAService.f8098p.hasUpdate(4);
                    } catch (RemoteException e16) {
                        e16.printStackTrace();
                    }
                } else {
                    dc.a.m(i9, "sota mUiObserver is empty , can`t deal with the msg ", "OTAService");
                }
                oTAService.f8105y.addStageProtectInfo(oTAService.f8096i.getPackageName(), 7200000L);
                oTAService.C.d(null, -3000, oTAService.L);
                sendEmptyMessage(1002);
                return;
            }
            if (i9 == 12014) {
                l.c("OTAService", "MSG_SOTA_START_INSTALL");
                if (!com.oplus.ota.shelf.g.s().booleanValue()) {
                    com.oplus.ota.shelf.g.y("active");
                }
                boolean zC = ic.f.v().c("is_night_install", false);
                if (!n8.g.B1()) {
                    l.c("OTAService", "reboot to install...");
                    ic.f.v().p("sota_update_reboot", true);
                    n8.h.Q(true);
                    oTAService.C(new db.c(oTAService.f8096i, oTAService.c, oTAService.A, zC));
                    return;
                }
                String strJ3 = ic.f.v().j("install_entry", "");
                boolean z13 = "global_dialog_install".equals(strJ3) || "ui_install".equals(strJ3) || "notification_install".equals(strJ3);
                if (!qd.a.c(oTAService.f8096i) && !z13) {
                    dd.a.l0(oTAService.f8096i, "at_night_install_entry");
                    return;
                }
                ic.f.v().m("key_sell_mode_sota_upgrade_alarm_time");
                l.c("OTAService", "reboot to install...");
                ic.f.v().p("sota_update_reboot", true);
                n8.h.Q(true);
                oTAService.C(new db.c(oTAService.f8096i, oTAService.c, oTAService.A, zC));
                return;
            }
            if (i9 == 12017) {
                n8.g.f(-1, oTAService.f8096i);
                n8.g.j(oTAService.f8096i);
                oTAService.f8097j.execute(new bd.a(oTAService.f8096i, "", "", "INSTALL_INVALID", null));
                n8.g.z(oTAService.f8096i, true);
                n8.g.C(oTAService.f8096i);
                ic.f.v().p("clearDown_clean_data", true);
                oTAService.c.sendEmptyMessage(12010);
                return;
            }
            if (i9 == 12004) {
                String string2 = "";
                try {
                    Bundle data5 = message.getData();
                    string2 = data5 != null ? data5.getString(ClientDataEntity.COL_DATA, string2) : "";
                    l.h("OTAService", "shelf result feedbackStr = " + string2, null);
                    if (TextUtils.isEmpty(string2)) {
                        return;
                    }
                    oTAService.C(new bd.a(oTAService.f8096i, string2));
                    return;
                } catch (Exception e17) {
                    e17.printStackTrace();
                    return;
                }
            }
            if (i9 == 12005) {
                OTAService.v(oTAService, message);
                return;
            }
            switch (i9) {
                case 10002:
                    String string3 = "";
                    try {
                        Bundle data6 = message.getData();
                        string3 = data6 != null ? data6.getString(ClientDataEntity.COL_DATA, string3) : "";
                        l.h("OTAService", "downaload result feedbackStr = " + string3, null);
                        if (TextUtils.isEmpty(string3)) {
                            return;
                        }
                        oTAService.C(new fd.b(oTAService.f8096i, string3));
                        return;
                    } catch (Exception e18) {
                        e18.printStackTrace();
                        return;
                    }
                case 10003:
                    Bundle data7 = message.getData();
                    if (data7 != null) {
                        int i11 = data7.getInt("checkDownType", -1);
                        boolean z14 = data7.getBoolean("is_night_install", false);
                        if (com.oplus.ota.shelf.g.q()) {
                            oTAService.C(new com.oplus.ota.shelf.query.c(oTAService.f8096i, this, i11, z14));
                            return;
                        } else {
                            oTAService.C(new com.oplus.ota.query.c(oTAService.f8096i, this, i11, z14));
                            return;
                        }
                    }
                    return;
                case 10004:
                    if (oTAService.f8098p != null) {
                        try {
                            oTAService.f8098p.hasUpdate(4);
                        } catch (RemoteException e19) {
                            e19.printStackTrace();
                        }
                        break;
                    } else {
                        dc.a.m(i9, "mUiObserver is empty , can`t deal with the msg ", "OTAService");
                    }
                    sendEmptyMessage(1002);
                    return;
                case 10005:
                    Bundle data8 = message.getData();
                    int iF2 = ic.f.v().f("update_state");
                    if (data8 == null && oTAService.f8094g) {
                        l.c("OTAService", "new version still there, start install new package!");
                        if (com.oplus.ota.shelf.g.q() && (iF2 == 7 || iF2 == 10 || iF2 == 30)) {
                            OTAService.z(oTAService);
                            return;
                        } else {
                            oTAService.c.sendEmptyMessage(6003);
                            oTAService.f8094g = false;
                            return;
                        }
                    }
                    if (data8 == null) {
                        l.c("OTAService", "new version still there, start install new package!");
                        oTAService.c.sendEmptyMessage(MspSdkCode.EXCEPTION_CODE_2004_IPC_BUNDLE_NULL);
                        return;
                    }
                    int i12 = data8.getInt("checkDownType", 1);
                    boolean z15 = data8.getBoolean("is_night_install", false);
                    if (i12 != 2) {
                        l.c("OTAService", "new version still there, so show same version!");
                        oTAService.c.sendEmptyMessage(MspSdkCode.EXCEPTION_CODE_2004_IPC_BUNDLE_NULL);
                        return;
                    } else {
                        if (com.oplus.ota.shelf.g.q() && (iF2 == 7 || iF2 == 10 || iF2 == 30)) {
                            OTAService.z(oTAService);
                            return;
                        }
                        l.c("OTAService", "new version still there, start install new package!");
                        ArrayList arrayList = OTAService.M;
                        oTAService.O(6003, z15);
                        return;
                    }
                case 10006:
                    int iF3 = ic.f.v().f("update_state");
                    l.c("OTAService", "try to kill self if idle! state = " + iF3);
                    if (n8.g.s1()) {
                        l.c("OTAService", "ota in front, so return!!");
                        return;
                    }
                    if (oTAService.f8098p != null) {
                        l.c("OTAService", "mUiObserver is not empty, user is in ota activity return!!");
                        return;
                    }
                    if (iF3 > 1 && iF3 != 16 && iF3 != 15 && iF3 != 35) {
                        l.c("OTAService", "ota is in process, so return!!");
                        return;
                    }
                    if (q.l().p()) {
                        l.c("OTAService", "dialog is showing, return");
                        return;
                    }
                    if (EnterpriseOTAService.f7979t != null) {
                        l.c("OTAService", "EnterpriseOTAService.mEntryObserver ota is in process, so return!!");
                        return;
                    }
                    if (oc.a.e(oTAService.f8096i) > 1) {
                        l.c("OTAService", "enterprise ota is in process, so return!!");
                        return;
                    }
                    if (ub.a.e()) {
                        l.c("OTAService", "Enterprise ota is busy, so return!!");
                        return;
                    } else if (oTAService.B) {
                        l.c("OTAService", "sota is querying or installing, so return!!");
                        return;
                    } else {
                        l.c("OTAService", "Process.killProcess(Process.myPid())");
                        Process.killProcess(Process.myPid());
                        return;
                    }
                case 10007:
                    l.d("OTAService", "try to delete ota item!");
                    int iF4 = ic.f.v().f("update_state");
                    if (iF4 >= 2 && iF4 <= 5) {
                        l.c("OTAService", "ota is in on cancel.");
                        oTAService.f8090a = true;
                        oTAService.f8092e.a();
                    }
                    n8.g.j(oTAService.f8096i);
                    n8.g.z(oTAService.f8096i, true);
                    n8.g.C(oTAService.f8096i);
                    if (oTAService.f8098p == null) {
                        dc.a.m(i9, "mUiObserver is empty , can`t deal with the msg ", "OTAService");
                        return;
                    }
                    try {
                        oTAService.f8098p.hasUpdate(4);
                        return;
                    } catch (RemoteException unused) {
                        l.d("OTAService", "RemoteException error");
                        return;
                    }
                case 10008:
                    if (dd.a.I(oTAService.f8096i)) {
                        oTAService.C(new com.oplus.ota.query.f(oTAService.f8096i, this, 1));
                        return;
                    } else {
                        l.c("OTAService", "handle MSG_OTA_CHECK_QUESTIONNAIRE_STATUS not allow query");
                        return;
                    }
                case 10009:
                    Object obj = message.obj;
                    int i13 = obj instanceof com.oplus.ota.query.h ? ((com.oplus.ota.query.h) obj).f8089b : 7;
                    l.c("OTAService", "handle MSG_OTA_QUESTIONNAIRE_ON delayDays =" + i13);
                    dd.a.q0(i13, oTAService.f8096i);
                    return;
                case 10010:
                    long jG2 = ic.i.v().g("expect_show_questionnaire_time", 0L);
                    l.c("OTAService", "handle MSG_OTA_QUESTIONNAIRE_OFF expectShowTime =" + jG2);
                    if (jG2 > 0) {
                        ic.i.v().m("expect_show_questionnaire_time");
                        dd.a.j(oTAService.f8096i);
                    }
                    if (dd.a.A(oTAService.f8096i) > 0) {
                        Settings.Secure.putInt(oTAService.f8096i.getContentResolver(), "settings_need_start_ota_questionnaire", 0);
                        return;
                    }
                    return;
                case 10011:
                    if (oTAService.f8098p != null) {
                        try {
                            oTAService.f8098p.refreshUIBystate();
                            return;
                        } catch (RemoteException e20) {
                            e20.printStackTrace();
                            return;
                        }
                    }
                    return;
                case 10012:
                    String string4 = "";
                    try {
                        Bundle data9 = message.getData();
                        string4 = data9 != null ? data9.getString(ClientDataEntity.COL_DATA, string4) : "";
                        l.h("OTAService", "install result feedbackStr = " + string4, null);
                        if (TextUtils.isEmpty(string4)) {
                            return;
                        }
                        oTAService.C(new ab.f(oTAService.f8096i, string4));
                        return;
                    } catch (Exception e21) {
                        e21.printStackTrace();
                        return;
                    }
                case 10013:
                    l.c("OTAService", "get MSG_HANDLE_UPLOAD_MAINLINE_SESSION");
                    ed.b.b(oTAService.getApplication());
                    ed.b.a((Intent) message.obj);
                    return;
                default:
                    switch (i9) {
                        case 13001:
                            l.c("OTAService", "MSG_QUERY_RECRUIT_INFO");
                            oTAService.C(new ab.f(oTAService.f8096i, oTAService.c));
                            return;
                        case 13002:
                            l.c("OTAService", "MSG_QUERY_RECRUIT_INFO_RESULT");
                            if (oTAService.f8099r != null) {
                                try {
                                    oTAService.f8099r.updateRecruitInfo(message.getData().getString("bodyString"));
                                    return;
                                } catch (RemoteException e22) {
                                    l.c("OTAService", "MSG_QUERY_RECRUIT_INFO_RESULT RemoteException" + e22.getMessage());
                                    return;
                                }
                            }
                            return;
                        case 13003:
                            l.c("OTAService", "MSG_QUERY_ACCOUNT_INFO");
                            Bundle data10 = message.getData();
                            if (data10 != null) {
                                String string5 = data10.getString("account_auth_code");
                                if (string5 != null) {
                                    oTAService.C(new com.oplus.ota.query.e(oTAService.f8096i, oTAService.c, string5));
                                    return;
                                }
                                return;
                            }
                            if (oTAService.f8099r != null) {
                                try {
                                    oTAService.f8099r.updateAccountInfo("", 0);
                                    return;
                                } catch (RemoteException e23) {
                                    l.c("OTAService", "MSG_QUERY_ACCOUNT_INFO RemoteException" + e23.getMessage());
                                    return;
                                }
                            }
                            return;
                        case 13004:
                            l.c("OTAService", "MSG_QUERY_ACCOUNT_INFO_RESULT");
                            if (oTAService.f8099r != null) {
                                try {
                                    oTAService.f8099r.updateAccountInfo(message.getData().getString("accountInfo"), message.getData().getInt("responseCode"));
                                    return;
                                } catch (RemoteException e24) {
                                    l.c("OTAService", "MSG_QUERY_ACCOUNT_INFO_RESULT RemoteException" + e24.getMessage());
                                    return;
                                }
                            }
                            return;
                        default:
                            switch (i9) {
                                case 13006:
                                    l.c("OTAService", "flowcontrol MSG_FLOW_CONTROL_QUERY_SUCCESS");
                                    if (a8.e.G()) {
                                        l.c("OTAService", "flowcontrol can not go flow control, so go on to download");
                                        PackageListInfo packageListInfoC = ic.b.e().c();
                                        ic.f.v().c("have_manually_download", false);
                                        ArrayList arrayList2 = OTAService.M;
                                        oTAService.N(packageListInfoC, "autoDownloadContinue");
                                        return;
                                    }
                                    if (ic.f.v().c("flow_control_is_passed", false)) {
                                        l.c("OTAService", "flowcontrol flow control is passed ,so prepare start download");
                                        oTAService.c.sendEmptyMessage(13009);
                                        return;
                                    }
                                    long jG3 = ic.f.v().g("flow_control_interval", 60000L);
                                    l.c("OTAService", "flowcontrol flow control is not passed, so delay " + ((jG3 / 60) / 1000) + " minute to check again");
                                    ic.f.v().p("flow_control_need_delay_start", true);
                                    oTAService.f8092e.h(true);
                                    dd.a.i0(oTAService.f8096i, jG3);
                                    return;
                                case 13007:
                                    l.c("OTAService", "flowcontrol MSG_FLOW_CONTROL_QUERY_FAILED");
                                    if (a8.e.G()) {
                                        l.c("OTAService", "flowcontrol can not go flow control, so go on to download");
                                        PackageListInfo packageListInfoC2 = ic.b.e().c();
                                        ic.f.v().c("have_manually_download", false);
                                        ArrayList arrayList3 = OTAService.M;
                                        oTAService.N(packageListInfoC2, "autoDownloadContinue");
                                        return;
                                    }
                                    int iE = ic.f.v().e(0, "flow_query_retry_count");
                                    if (iE > 3) {
                                        l.c("OTAService", "flowcontrol the query retry count is more than 3, reset retry count and prepare start download now");
                                        oTAService.c.sendEmptyMessage(13009);
                                        return;
                                    }
                                    l.c("OTAService", "flowcontrol the query retry count is" + iE + " less than 3, so delay 5 min to query flow control");
                                    ic.f.v().p("flow_control_need_delay_start", true);
                                    oTAService.f8092e.h(true);
                                    dd.a.i0(oTAService.f8096i, 300000L);
                                    return;
                                case 13008:
                                    l.c("OTAService", "flowcontrol MSG_START_FLOW_CONTROL_QUERY");
                                    dd.a.i(oTAService.f8096i);
                                    oTAService.C(new com.oplus.ota.query.f(oTAService.f8096i, this, 0));
                                    return;
                                case 13009:
                                    l.c("OTAService", "flowcontrol MSG_PREPARE_START_DOWNLOAD");
                                    if (oTAService.f8092e.e()) {
                                        l.c("OTAService", "flowcontrol start processEveryShardsStartDownloadEvent");
                                        dd.a.i(oTAService.f8096i);
                                        oTAService.f8092e.j();
                                        return;
                                    } else {
                                        l.c("OTAService", "flowcontrol is not downloading, so prepareStartDownload");
                                        PackageListInfo packageListInfoC3 = ic.b.e().c();
                                        ic.f.v().c("have_manually_download", false);
                                        oTAService.N(packageListInfoC3, "autoDownloadContinue");
                                        return;
                                    }
                                case 13010:
                                    l.c("OTAService", "get MSG_DESCRIPTION_ERR_FEEDBACK");
                                    Bundle data11 = message.getData();
                                    oTAService.C(new fd.a(oTAService.f8096i, data11.getString("url"), data11.getString("finalFailReason"), 0));
                                    return;
                                case 13011:
                                    l.c("OTAService", "get MSG_TASTE_RECORD_FEEDBACK");
                                    String string6 = message.getData().getString("taste_record_event_id");
                                    String string7 = message.getData().getString("taste_record_recruit_id");
                                    if (TextUtils.isEmpty(string6)) {
                                        return;
                                    }
                                    oTAService.C(new fd.a(oTAService.f8096i, string6, string7, 1));
                                    return;
                                default:
                                    switch (i9) {
                                        case MspSdkCode.EXCEPTION_CODE_2003_MISS_SDK_KIT_NAME /* 2003 */:
                                            l.d("OTAService", "MSG_OTA_HAS_UPDATE");
                                            if (!com.oplus.ota.shelf.g.q()) {
                                                oTAService.C(new ad.c(oTAService.f8096i));
                                            }
                                            com.oplus.ota.shelf.g.y("none");
                                            oTAService.C.d(null, -3002, oTAService.L);
                                            n8.g.p2(oTAService.f8096i, true);
                                            hd.d dVarB = hd.d.b(oTAService.f8096i);
                                            dVarB.getClass();
                                            new Thread(new hd.c(dVarB, 0)).start();
                                            ic.f.v().s("receiver_new_version_time", System.currentTimeMillis());
                                            oTAService.f8097j.execute(new androidx.view.b(this, 15));
                                            if (dd.a.W()) {
                                                n8.g.D(oTAService.f8096i);
                                            } else {
                                                Context context = oTAService.f8096i;
                                                n8.g.e2(1, context);
                                                n8.g.u2(context, true);
                                                n8.g.t2(oTAService.f8096i);
                                                boolean zU0 = n8.g.U0(oTAService.f8096i);
                                                boolean zN1 = n8.g.n1(oTAService.f8096i);
                                                l.c("OTAService", "notifyDownload Conditions isAutoDownloadEnabled:" + zU0 + ",isNightUpdateEnabledByUserAndServer:" + zN1);
                                                if (!zU0 || !zN1) {
                                                    hd.g.j(oTAService.f8096i).w();
                                                }
                                            }
                                            if (oTAService.f8098p != null) {
                                                try {
                                                    oTAService.f8098p.hasUpdate(1);
                                                } catch (RemoteException e25) {
                                                    e25.printStackTrace();
                                                }
                                                z10 = false;
                                                n8.g.j2(0, oTAService.f8096i);
                                            } else {
                                                z10 = false;
                                                if (!dd.a.W()) {
                                                    n8.g.j2(1, oTAService.f8096i);
                                                }
                                                dc.a.m(i9, "mUiObserver is empty , can`t deal with the msg ", "OTAService");
                                            }
                                            boolean zC2 = ic.i.v().c("ota_push_action_flags", z10);
                                            if (n8.i.b(oTAService.f8096i) == 2 && zC2) {
                                                l.c("OTAService", "the push update action flags is true, we wait 10 mins to download!");
                                                if (ic.i.v().e(CborTagType.MAX_VALUE, "ota_push_expect_version_code") == a8.d.y(ic.f.v().i("new_otaVersion")) && !n8.g.h1()) {
                                                    dd.a.p0(oTAService.f8096i);
                                                }
                                                ic.i.v().m("ota_push_action_flags");
                                                ic.i.v().m("ota_push_expect_version_code");
                                            } else if (!n8.g.h1()) {
                                                dd.a.h0(oTAService.f8096i, System.currentTimeMillis());
                                            }
                                            n8.g.M2(oTAService.f8096i, "query_job", false);
                                            n8.g.g(oTAService.f8096i);
                                            w.G(oTAService.getApplicationContext(), 0L);
                                            if (n8.g.g1(oTAService.f8096i)) {
                                                n8.g.w2(oTAService.f8096i, 1, "FZTJ0003", 13);
                                            }
                                            break;
                                        case MspSdkCode.EXCEPTION_CODE_2004_IPC_BUNDLE_NULL /* 2004 */:
                                            l.d("OTAService", "MSG_OTA_HAS_SAME_UPDATE");
                                            if (dd.a.W()) {
                                                n8.g.D(oTAService.f8096i);
                                            } else {
                                                Context context2 = oTAService.f8096i;
                                                n8.g.e2(1, context2);
                                                n8.g.u2(context2, true);
                                            }
                                            if (oTAService.f8098p != null) {
                                                try {
                                                    oTAService.f8098p.hasUpdate(2);
                                                } catch (RemoteException e26) {
                                                    e26.printStackTrace();
                                                }
                                            } else {
                                                dc.a.m(i9, "mUiObserver is empty , can`t deal with the msg ", "OTAService");
                                            }
                                            boolean zC3 = ic.i.v().c("ota_push_action_flags", false);
                                            if (n8.i.b(oTAService.f8096i) == 2 && zC3) {
                                                l.c("OTAService", "the push update action flags is true, we wait 10 mins to download!");
                                                if (ic.i.v().e(CborTagType.MAX_VALUE, "ota_push_expect_version_code") == a8.d.y(ic.f.v().i("new_otaVersion")) && !n8.g.h1()) {
                                                    dd.a.p0(oTAService.f8096i);
                                                }
                                                ic.i.v().m("ota_push_action_flags");
                                                ic.i.v().m("ota_push_expect_version_code");
                                            }
                                            n8.g.M2(oTAService.f8096i, "query_job", false);
                                            break;
                                        case MspSdkCode.EXCEPTION_CODE_2005_NOT_INSTALL_MSP /* 2005 */:
                                        case MspSdkCode.EXCEPTION_CODE_2007_NO_VALID_ANNOTATION /* 2007 */:
                                            break;
                                        case MspSdkCode.EXCEPTION_CODE_2006_NO_EXIST_GUIDE_SDK /* 2006 */:
                                            if (oTAService.f8098p != null) {
                                                try {
                                                    oTAService.f8098p.hasUpdate(3);
                                                } catch (RemoteException e27) {
                                                    e27.printStackTrace();
                                                }
                                            } else {
                                                dc.a.m(i9, "mUiObserver is empty , can`t deal with the msg ", "OTAService");
                                            }
                                            n8.g.M2(oTAService.f8096i, "query_job", false);
                                            dd.a.n0(oTAService.f8096i);
                                            break;
                                        default:
                                            switch (i9) {
                                                case MspSdkCode.CODE_NO_NETWORK /* 3001 */:
                                                    if (!ic.f.v().b("clear_data_query_again")) {
                                                        n8.g.M2(oTAService.f8096i, "download_job", true);
                                                        try {
                                                            Thread.sleep(1000L);
                                                        } catch (InterruptedException e28) {
                                                            e28.printStackTrace();
                                                        }
                                                        dd.a.f(oTAService.f8096i);
                                                        a8.d.i(oTAService.f8096i, "queryOtaUpdateBeforeDownload");
                                                        a8.d.i(oTAService.f8096i, "downloadOta");
                                                        int iF5 = ic.f.v().f("update_state");
                                                        dc.a.m(iF5, "MSG_OTA_START_AUTO_DOWNLOAD , state = ", "OTAService");
                                                        if (iF5 == 3) {
                                                            l.c("OTAService", "already download failed ,need reset download record and re-download");
                                                            if (!ec.g.c()) {
                                                                oTAService.c.sendEmptyMessage(7003);
                                                            } else {
                                                                z11 = true;
                                                                ic.b.e().p(null, true);
                                                                ic.f.v().r(1, "update_state");
                                                                oTAService.f8092e.a();
                                                            }
                                                        } else {
                                                            z11 = true;
                                                        }
                                                        if (OtaAmapiOemClientHooks.isUucDownloadBlocked(oTAService.f8096i, z11)) {
                                                            l.c("OTAService", "UUC blocks auto download");
                                                        } else if (!dd.a.F(oTAService.f8096i)) {
                                                            l.c("OTAService", "ota auto download not allow!");
                                                            OtaAmapiOemClientHooks.reportDownloadPreventedBeforeStart(oTAService.f8096i, SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType.OEM_PREVENTION, OtaAmapiOemClientHooks.OEM_PREVENTED_AUTO_BATTERY_OR_GATE, "Auto download not allowed (battery or version gate)");
                                                        } else if (iF5 == 1 || iF5 == 4 || iF5 == 5) {
                                                            PackageListInfo packageListInfoC4 = ic.b.e().c();
                                                            if (packageListInfoC4.f7943a.size() == 0) {
                                                                l.c("OTAService", "info.packageName.size() == 0 ,return");
                                                                OtaAmapiOemClientHooks.reportDownloadPreventedBeforeStart(oTAService.f8096i, SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType.OEM_PREVENTION, OtaAmapiOemClientHooks.OEM_PREVENTED_AUTO_NO_PACKAGES, "No packages in update list");
                                                            } else if (dd.a.H(oTAService.f8096i) != 0) {
                                                                boolean z16 = OtaAmapiOemClientHooks.shouldRunAmapiUucHooks(oTAService.f8096i) && fc.e.c() == Instruction.InstructionType.FORCE;
                                                                int i14 = Settings.Global.getInt(oTAService.f8096i.getContentResolver(), "auto_download_network_type", 1);
                                                                int iB = n8.i.b(oTAService.f8096i);
                                                                StringBuilder sbT = androidx.view.e.t("netWorkType = ", iB, " ,data type choose item: ", i14, " skipUserNetworkForUucForce=");
                                                                sbT.append(z16);
                                                                l.c("OTAService", sbT.toString());
                                                                if (iB != 2) {
                                                                    if (iB != 1) {
                                                                        l.c("OTAService", "NetWork is not unknown, no need to download!");
                                                                    } else if (!z16 && i14 != 2 && i14 != 0) {
                                                                        l.c("OTAService", "Network type is mobile, but user not agree auto download at mobile.");
                                                                    } else if (!dd.a.K(oTAService.f8096i)) {
                                                                        ic.f.v().r(0, "speed_mode");
                                                                        ic.f.v().r(0, "support_mobile");
                                                                        ic.f.v().p("auto_download", true);
                                                                        ic.f.v().o("shelf_download_entry", "auto_download");
                                                                        if (!a8.e.G()) {
                                                                            l.c("OTAService", "flowcontrol network mobile, do check flow control");
                                                                            oTAService.c.sendEmptyMessage(13008);
                                                                        } else {
                                                                            l.c("OTAService", "flowcontrol network mobile, start prepareStartDownload");
                                                                            ic.f.v().c("have_manually_download", false);
                                                                            oTAService.N(packageListInfoC4, "autoDownloadContinue");
                                                                        }
                                                                    } else {
                                                                        l.c("OTAService", "mobile auto download and user has manual downloaded, return false, big version upgrade and not has enough space");
                                                                        ed.a.p(4, oTAService.f8096i);
                                                                        OtaAmapiOemClientHooks.reportDownloadPreventedBeforeStart(oTAService.f8096i, SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType.INSUFFICIENT_STORAGE, OtaAmapiOemClientHooks.OEM_PREVENTED_AUTO_BIGVERSION_MOBILE, "Big version auto download: insufficient space (mobile path)");
                                                                    }
                                                                } else if (!z16 && i14 != 1 && i14 != 0) {
                                                                    l.c("OTAService", "Network type is Wifi, but user not agree auto download at wifi.");
                                                                } else if (!dd.a.K(oTAService.f8096i)) {
                                                                    ic.f.v().r(0, "speed_mode");
                                                                    if (i14 == 0) {
                                                                        ic.f.v().r(0, "support_mobile");
                                                                        z12 = true;
                                                                    } else {
                                                                        z12 = true;
                                                                        ic.f.v().r(1, "support_mobile");
                                                                    }
                                                                    ic.f.v().p("auto_download", z12);
                                                                    ic.f.v().o("shelf_download_entry", "auto_download");
                                                                    if (!a8.e.G()) {
                                                                        l.c("OTAService", "flowcontrol network wifi, do check flow control");
                                                                        oTAService.c.sendEmptyMessage(13008);
                                                                    } else {
                                                                        l.c("OTAService", "flowcontrol network wifi start prepareStartDownload");
                                                                        ic.f.v().c("have_manually_download", false);
                                                                        oTAService.N(packageListInfoC4, "autoDownloadContinue");
                                                                    }
                                                                } else {
                                                                    l.c("OTAService", "wifi auto download, return false, big version upgrade and not has enough space");
                                                                    ed.a.p(4, oTAService.f8096i);
                                                                    OtaAmapiOemClientHooks.reportDownloadPreventedBeforeStart(oTAService.f8096i, SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType.INSUFFICIENT_STORAGE, OtaAmapiOemClientHooks.OEM_PREVENTED_AUTO_BIGVERSION_WIFI, "Big version auto download: insufficient space (Wi-Fi path)");
                                                                }
                                                            } else {
                                                                l.c("OTAService", "ota download space not enough!");
                                                                OtaAmapiOemClientHooks.reportDownloadPreventedBeforeStart(oTAService.f8096i, SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType.INSUFFICIENT_STORAGE, OtaAmapiOemClientHooks.OEM_PREVENTED_AUTO_STORAGE, "Insufficient storage for OTA download");
                                                            }
                                                        } else if (iF5 != 7 && iF5 != 30) {
                                                            l.c("OTAService", "unknown state ,can not catch");
                                                        } else if (!com.oplus.ota.shelf.g.q()) {
                                                            OTAService.x(oTAService, true, true);
                                                        } else {
                                                            OTAService.z(oTAService);
                                                        }
                                                    } else {
                                                        oTAService.c.sendEmptyMessage(7003);
                                                    }
                                                    break;
                                                case MspSdkCode.CODE_REFUSE_GUIDE /* 3002 */:
                                                    oTAService.f8105y.removeStageProtectInfo(oTAService.f8096i.getPackageName());
                                                    if (!OTAService.E(oTAService.f8096i)) {
                                                        Bundle data12 = message.getData();
                                                        if (!data12.getBoolean("result")) {
                                                            n8.g.p2(oTAService.f8096i, false);
                                                            b(data12.getStringArrayList("failedComponentInfo"), data12.getInt("failedReason"));
                                                        } else {
                                                            c();
                                                            if (com.oplus.ota.shelf.g.q()) {
                                                                oTAService.c.sendEmptyMessage(6002);
                                                            } else if (!ec.g.q()) {
                                                                OTAService.A(oTAService, oTAService.f8096i);
                                                            } else {
                                                                oTAService.c.sendEmptyMessage(6002);
                                                            }
                                                        }
                                                        break;
                                                    }
                                                    break;
                                                case MspSdkCode.CODE_FAILED_GET_DOWNLOAD_INFO /* 3003 */:
                                                    Bundle data13 = message.getData();
                                                    boolean z17 = data13.getBoolean("result");
                                                    int i15 = data13.getInt("failedReason");
                                                    boolean z18 = data13.getBoolean("autoDownload");
                                                    if (z17) {
                                                        ic.f.v().r(7, "update_state");
                                                        ArrayList arrayList4 = dd.a.f8590a;
                                                        ic.f.f9938f.r(0, "ab_update_retry_times");
                                                        oTAService.C(new fd.b(1, oTAService.f8096i, null));
                                                        oTAService.C(new com.oplus.ota.query.c(1, oTAService.f8096i, new ArrayList()));
                                                    } else {
                                                        ic.f.v().r(3, "update_state");
                                                        boolean zC4 = ic.f.v().c("have_manually_download", false);
                                                        if (dd.a.W() || !zC4) {
                                                            hd.g.j(oTAService.f8096i).b();
                                                        } else {
                                                            hd.g.j(oTAService.f8096i).x();
                                                        }
                                                        oTAService.C(new fd.b(i15, oTAService.f8096i, null));
                                                        oTAService.C(new com.oplus.ota.query.c(i15, oTAService.f8096i, new ArrayList()));
                                                        if (oTAService.f8098p != null) {
                                                            try {
                                                                oTAService.f8098p.downloadFailed();
                                                            } catch (RemoteException unused2) {
                                                                l.d("OTAService", "download finish error!");
                                                            }
                                                        }
                                                    }
                                                    Message messageObtainMessage = oTAService.c.obtainMessage(MspSdkCode.CODE_REFUSE_GUIDE);
                                                    Bundle bundle2 = new Bundle();
                                                    bundle2.putBoolean("result", z17);
                                                    bundle2.putInt("failedReason", i15);
                                                    bundle2.putBoolean("autoDownload", z18);
                                                    messageObtainMessage.setData(bundle2);
                                                    oTAService.c.sendMessage(messageObtainMessage);
                                                    break;
                                                default:
                                                    switch (i9) {
                                                        case 6001:
                                                            if (!ic.f.v().b("clear_data_query_again")) {
                                                                if (OtaAmapiOemClientHooks.shouldRunAmapiUucHooks(oTAService.f8096i)) {
                                                                    OtaAmapiOemClientHooks.getSystemUpdateSyncOnWorkerThread(oTAService.f8096i);
                                                                    if (fc.e.b() == Instruction.InstructionType.BLOCK) {
                                                                        l.c("OTAService", "UUC APPLY BLOCK, skip delay auto install");
                                                                    }
                                                                }
                                                                if (!dd.a.G(oTAService.f8096i)) {
                                                                    dd.a.u(oTAService.f8096i);
                                                                } else if (!ic.f.v().b("is_local_update")) {
                                                                    oTAService.O(6002, true);
                                                                } else {
                                                                    oTAService.c.sendEmptyMessage(6003);
                                                                }
                                                            } else {
                                                                oTAService.c.sendEmptyMessage(7003);
                                                            }
                                                            break;
                                                        case 6002:
                                                            if (!OTAService.E(oTAService.f8096i)) {
                                                                Bundle data14 = message.getData();
                                                                boolean z19 = data14 != null ? data14.getBoolean("is_night_install", false) : false;
                                                                if (n8.i.b(oTAService.f8096i) != 0) {
                                                                    Message message3 = new Message();
                                                                    message3.what = 10003;
                                                                    Bundle bundle3 = new Bundle();
                                                                    bundle3.putInt("checkDownType", 2);
                                                                    bundle3.putBoolean("is_night_install", z19);
                                                                    message3.setData(bundle3);
                                                                    sendMessage(message3);
                                                                } else {
                                                                    l.c("OTAService", "no network, so start install!");
                                                                    int iF6 = ic.f.v().f("update_state");
                                                                    if (com.oplus.ota.shelf.g.q() && (iF6 == 7 || iF6 == 10 || iF6 == 30)) {
                                                                        OTAService.z(oTAService);
                                                                    } else {
                                                                        oTAService.O(6003, z19);
                                                                    }
                                                                }
                                                                break;
                                                            }
                                                            break;
                                                        case 6003:
                                                            PowerManager.WakeLock wakeLockNewWakeLock = oTAService.f8095h.newWakeLock(1, "ota:ota_start_install");
                                                            wakeLockNewWakeLock.acquire();
                                                            l.c("OTAService", "MSG_OTA_START_INSTALL");
                                                            int iF7 = ic.f.v().f("update_state");
                                                            Bundle data15 = message.getData();
                                                            boolean z20 = data15 != null ? data15.getBoolean("is_night_install", false) : false;
                                                            if (!com.oplus.ota.shelf.g.q()) {
                                                                n8.g.s2(ic.f.v().i("real_otaVersion"), ic.f.v().i("recruitType"));
                                                                boolean zB = ic.f.v().b("is_local_update");
                                                                l.c("OTAService", "otaState = " + iF7 + " ,isLocalUpdate = " + zB);
                                                                if (!ec.g.m()) {
                                                                    l.c("OTAService", "None AB update install...");
                                                                    ed.a.y(oTAService.f8096i);
                                                                    if (zB) {
                                                                        l.c("OTAService", "start None AB local update");
                                                                        oTAService.C(new aa.f(oTAService.f8096i, this));
                                                                    } else {
                                                                        oTAService.C(new tc.b(oTAService.f8096i, this, oTAService.A, z20));
                                                                    }
                                                                } else if (iF7 == 6 && ec.g.r()) {
                                                                    l.c("OTAService", "streaming download install...");
                                                                    oTAService.C(new tc.b(oTAService.f8096i, this, oTAService.A, z20));
                                                                } else if (iF7 == 12) {
                                                                    l.c("OTAService", "reboot to install...");
                                                                    oTAService.C(new db.c(oTAService.f8096i, oTAService.c, oTAService.A, z20));
                                                                } else if (iF7 == 7 || iF7 == 10 || iF7 == 30) {
                                                                    if (zB) {
                                                                        l.c("OTAService", "local update not allow auto install...");
                                                                    } else {
                                                                        l.c("OTAService", "start ab update...");
                                                                        if (dd.a.c()) {
                                                                            OTAService.x(oTAService, false, false);
                                                                        }
                                                                    }
                                                                } else if (iF7 == 8 || iF7 == 9 || iF7 == 34 || iF7 == 11) {
                                                                    l.c("OTAService", "current is installing...");
                                                                } else {
                                                                    l.c("OTAService", "other un-catch state...");
                                                                    Message messageObtainMessage2 = oTAService.c.obtainMessage(7002);
                                                                    Bundle bundle4 = new Bundle();
                                                                    bundle4.putInt("reason", 7005);
                                                                    messageObtainMessage2.setData(bundle4);
                                                                    sendMessage(messageObtainMessage2);
                                                                }
                                                                wakeLockNewWakeLock.release();
                                                            } else {
                                                                OTAService.t(oTAService, z20);
                                                                wakeLockNewWakeLock.release();
                                                            }
                                                            break;
                                                        case 6004:
                                                            PowerManager.WakeLock wakeLockNewWakeLock2 = oTAService.f8095h.newWakeLock(1, "ota:ota_start_install");
                                                            wakeLockNewWakeLock2.acquire();
                                                            l.c("OTAService", "MSG_OTA_INSTALL_SOTA");
                                                            Bundle data16 = message.getData();
                                                            boolean z21 = data16 != null ? data16.getBoolean("is_night_install", false) : false;
                                                            if (com.oplus.ota.shelf.g.q()) {
                                                                OTAService.u(oTAService, z21);
                                                            }
                                                            wakeLockNewWakeLock2.release();
                                                            break;
                                                        default:
                                                            int i16 = Const.STEP_CHECK_UPDATE_FAILED;
                                                            switch (i9) {
                                                                case 11100:
                                                                    int i17 = message.getData().getInt("result");
                                                                    dc.a.m(i17, "MSG_OTA_LOCAL_PKG_CHECK_RESULT result = ", "OTAService");
                                                                    if (i17 == 2) {
                                                                        oTAService.C(new uc.d(oTAService.f8096i, oTAService.c, message.getData().getString(Constants.MessagerConstants.PATH_KEY), message.getData().getInt("requestSource")));
                                                                    } else {
                                                                        if (i17 == 0) {
                                                                            String strI = ic.f.v().i("local_pkg_ota_type");
                                                                            if (ec.g.m() && strI.equalsIgnoreCase("AB")) {
                                                                                l.c("OTAService", "file is AB package");
                                                                                ic.f.v().r(7, "update_state");
                                                                            } else if (!ec.g.m()) {
                                                                                strI.equalsIgnoreCase("BLOCK");
                                                                                l.c("OTAService", "file is NONE AB package");
                                                                                ic.f.v().r(6, "update_state");
                                                                            }
                                                                            i16 = i17;
                                                                        } else {
                                                                            i16 = i17;
                                                                        }
                                                                        if (i16 != 0) {
                                                                            ic.f.v().r(15, "update_state");
                                                                            ic.f.v().r(i16, "local_update_failed_error_code");
                                                                            if (oTAService.f8098p != null) {
                                                                                try {
                                                                                    oTAService.f8098p.localUpdateFailed(i16);
                                                                                } catch (RemoteException e29) {
                                                                                    e29.printStackTrace();
                                                                                    return;
                                                                                }
                                                                            }
                                                                        } else if (oTAService.f8098p != null) {
                                                                            try {
                                                                                oTAService.f8098p.localPackageMatched();
                                                                            } catch (RemoteException e30) {
                                                                                e30.printStackTrace();
                                                                                return;
                                                                            }
                                                                        }
                                                                    }
                                                                    break;
                                                                case 11101:
                                                                    int i18 = message.getData().getInt("result");
                                                                    l.c("OTAService", "MSG_OTA_LOCAL_PKG_COPY_RESULT copyResult = " + i18);
                                                                    n8.g.C(oTAService.f8096i);
                                                                    q.l().t();
                                                                    if (i18 == 1) {
                                                                        String strI2 = ic.f.v().i("local_pkg_ota_type");
                                                                        if (ec.g.m() && "AB".equalsIgnoreCase(strI2)) {
                                                                            oTAService.F();
                                                                        } else if (!ec.g.m()) {
                                                                            "BLOCK".equalsIgnoreCase(strI2);
                                                                            oTAService.c.sendEmptyMessage(6003);
                                                                        } else {
                                                                            oTAService.f8105y.removeStageProtectInfo(oTAService.f8096i.getPackageName());
                                                                            Context unused3 = oTAService.f8096i;
                                                                            hd.e.d();
                                                                            if (ec.g.m()) {
                                                                                hd.g.j(oTAService.f8096i).n();
                                                                            }
                                                                            ic.f.v().r(15, "update_state");
                                                                            ic.f.v().r(Const.STEP_CHECK_UPDATE_FAILED, "local_update_failed_error_code");
                                                                            if (oTAService.f8098p == null) {
                                                                                dc.a.m(i9, "mUiObserver is empty , can`t deal with the msg ", "OTAService");
                                                                            } else {
                                                                                try {
                                                                                    oTAService.f8098p.localUpdateFailed(Const.STEP_CHECK_UPDATE_FAILED);
                                                                                } catch (RemoteException e31) {
                                                                                    e31.printStackTrace();
                                                                                    return;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        oTAService.f8105y.removeStageProtectInfo(oTAService.f8096i.getPackageName());
                                                                        if (i18 == -115) {
                                                                            ic.f.v().r(32, "update_state");
                                                                            if (oTAService.f8098p != null) {
                                                                                try {
                                                                                    oTAService.f8098p.showUpdateLowPower();
                                                                                } catch (RemoteException unused4) {
                                                                                    l.d("OTAService", "RemoteException error");
                                                                                    return;
                                                                                }
                                                                            }
                                                                        } else if (i18 != -104) {
                                                                            Context unused5 = oTAService.f8096i;
                                                                            hd.e.d();
                                                                            if (ec.g.m()) {
                                                                                hd.g.j(oTAService.f8096i).n();
                                                                            }
                                                                            ic.f.v().r(15, "update_state");
                                                                            ic.f.v().r(i18, "local_update_failed_error_code");
                                                                            if (oTAService.f8098p == null) {
                                                                                dc.a.m(i9, "mUiObserver is empty , can`t deal with the msg ", "OTAService");
                                                                            } else {
                                                                                try {
                                                                                    oTAService.f8098p.localUpdateFailed(i18);
                                                                                } catch (RemoteException e32) {
                                                                                    e32.printStackTrace();
                                                                                    return;
                                                                                }
                                                                            }
                                                                        } else if (oTAService.f8098p != null) {
                                                                            try {
                                                                                if (ec.g.m()) {
                                                                                    ic.f.v().r(30, "update_state");
                                                                                    hd.g.j(oTAService.f8096i).o();
                                                                                    oTAService.f8098p.abUpdateLowMemory();
                                                                                } else {
                                                                                    ic.f.v().r(33, "update_state");
                                                                                    oTAService.f8098p.noneAbUpdateLowMemory();
                                                                                }
                                                                            } catch (RemoteException unused6) {
                                                                                l.d("OTAService", "RemoteException error");
                                                                                return;
                                                                            }
                                                                        }
                                                                    }
                                                                    break;
                                                                case 11102:
                                                                    q.l().F(oTAService.f8096i);
                                                                    break;
                                                                case 11103:
                                                                    int i19 = message.getData().getInt("result");
                                                                    dc.a.m(i19, "MSG_OTA_LOCAL_PKG_COMPONENT_UNZIP result = ", "OTAService");
                                                                    if (i19 == 0) {
                                                                        String strI3 = ic.f.v().i("local_pkg_ota_type");
                                                                        if (!ec.g.m()) {
                                                                            strI3.equalsIgnoreCase("BLOCK");
                                                                            l.c("OTAService", "file is NONE AB package");
                                                                            ic.f.v().r(6, "update_state");
                                                                        } else if (ec.g.m() && strI3.equalsIgnoreCase("AB")) {
                                                                            l.c("OTAService", "file is AB package");
                                                                            ic.f.v().r(7, "update_state");
                                                                        }
                                                                        i16 = i19;
                                                                    } else {
                                                                        i16 = i19;
                                                                    }
                                                                    if (i16 == 0) {
                                                                        if (oTAService.f8098p != null) {
                                                                            try {
                                                                                oTAService.f8098p.localPackageMatched();
                                                                            } catch (RemoteException e33) {
                                                                                e33.printStackTrace();
                                                                                return;
                                                                            }
                                                                        }
                                                                    } else if (i16 != -104) {
                                                                        ic.f.v().r(15, "update_state");
                                                                        ic.f.v().r(i16, "local_update_failed_error_code");
                                                                        if (oTAService.f8098p != null) {
                                                                            try {
                                                                                oTAService.f8098p.localUpdateFailed(i16);
                                                                            } catch (RemoteException e34) {
                                                                                e34.printStackTrace();
                                                                                return;
                                                                            }
                                                                        }
                                                                    } else if (oTAService.f8098p != null) {
                                                                        try {
                                                                            ic.f.v().r(33, "update_state");
                                                                            oTAService.f8098p.noneAbUpdateLowMemory();
                                                                        } catch (RemoteException unused7) {
                                                                            l.d("OTAService", "RemoteException error");
                                                                            return;
                                                                        }
                                                                    }
                                                                    break;
                                                                case 11104:
                                                                    int i20 = message.getData().getInt("result");
                                                                    dc.a.m(i20, "MSG_OTA_LOCAL_PKG_FORBID_RESULT checkResult = ", "OTAService");
                                                                    if (i20 == -200 || i20 == -149) {
                                                                        String strI4 = ic.f.v().i("local_pkg_ota_type");
                                                                        if (ec.g.m() && "AB".equalsIgnoreCase(strI4)) {
                                                                            OTAService.y(oTAService, i20);
                                                                        } else if (!ec.g.m()) {
                                                                            "BLOCK".equalsIgnoreCase(strI4);
                                                                            oTAService.c.sendEmptyMessage(6003);
                                                                        } else {
                                                                            oTAService.f8105y.removeStageProtectInfo(oTAService.f8096i.getPackageName());
                                                                            Context unused8 = oTAService.f8096i;
                                                                            hd.e.d();
                                                                            if (ec.g.m()) {
                                                                                hd.g.j(oTAService.f8096i).n();
                                                                            }
                                                                            ic.f.v().r(15, "update_state");
                                                                            ic.f.v().r(Const.STEP_CHECK_UPDATE_FAILED, "local_update_failed_error_code");
                                                                            if (oTAService.f8098p == null) {
                                                                                dc.a.m(i9, "mUiObserver is empty , can`t deal with the msg ", "OTAService");
                                                                            } else {
                                                                                try {
                                                                                    oTAService.f8098p.localUpdateFailed(Const.STEP_CHECK_UPDATE_FAILED);
                                                                                } catch (RemoteException e35) {
                                                                                    l.d("OTAService", "remote has exception:" + e35.getMessage());
                                                                                    return;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        ic.f.v().r(35, "update_state");
                                                                        ic.f.v().r(i20, "local_update_forbid_error_code");
                                                                        if (oTAService.f8098p != null) {
                                                                            try {
                                                                                oTAService.f8098p.localUpdateForbid(i20);
                                                                            } catch (RemoteException e36) {
                                                                                l.d("OTAService", "remote has exception:" + e36.getMessage());
                                                                                return;
                                                                            }
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    return;
                            }
                    }
            }
        }
        int iF8 = ic.f.v().f("update_state");
        if (1 > iF8 || iF8 >= 14) {
            l.c("OTAService", "no update, so we query the description for current version!!");
            if (oTAService.f8098p != null) {
                try {
                    oTAService.f8098p.hasUpdate(0);
                } catch (RemoteException e37) {
                    e37.printStackTrace();
                }
            }
            sendEmptyMessage(1002);
            return;
        }
        l.c("OTAService", "has the update, so we just check down!");
        Message message4 = new Message();
        message4.what = 10003;
        Bundle bundle5 = new Bundle();
        bundle5.putInt("checkDownType", 1);
        message4.setData(bundle5);
        sendMessage(message4);
        if (oTAService.f8098p != null) {
            try {
                oTAService.f8098p.hasUpdate(2);
            } catch (RemoteException e38) {
                e38.printStackTrace();
            }
        }
    }
}
