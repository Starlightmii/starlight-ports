package com.oplus.drs.rom.sdk.comm;

import android.content.Context;
import v8.j;
import v8.k;

/* JADX INFO: loaded from: classes.dex */
public class DrsSdkCore {
    static final String TAG = "DrsSdkCore";
    private static volatile boolean isInit = false;
    private static volatile b sAppConfig = null;
    private static volatile boolean sEnableNetRequest = false;
    private static volatile String sFeedbackRegion = "";
    private static volatile boolean sNetRequestExplicitlySet = false;
    private static volatile String sRegion = "";

    public static void enableNetRequest(boolean z10) {
        com.oplus.drs.rom.sdk.comm.log.c.e(TAG, "enableNetRequest called: " + z10 + ", before=" + sEnableNetRequest, new Object[0]);
        sNetRequestExplicitlySet = true;
        sEnableNetRequest = z10;
        com.oplus.drs.rom.sdk.comm.log.c.e(TAG, "enableNetRequest set: sEnableNetRequest=" + sEnableNetRequest + ", sNetRequestExplicitlySet=" + sNetRequestExplicitlySet, new Object[0]);
    }

    public static b getAppConfig() {
        return sAppConfig;
    }

    public static String getFeedbackRegion() {
        return sFeedbackRegion == null ? "" : sFeedbackRegion;
    }

    public static String getRegion() {
        return sRegion == null ? "" : sRegion;
    }

    public static void init(Context context, b bVar) {
        Context contextU = a8.e.u(context);
        if (isInit) {
            com.oplus.drs.rom.sdk.comm.log.c.g(TAG, "already init", null, new Object[0]);
            if (a8.e.c == null) {
                a8.e.D(contextU);
            }
            d.c(contextU, bVar.f7697n, bVar.f7691h);
            com.oplus.drs.rom.sdk.comm.util.c.i(contextU);
            return;
        }
        com.oplus.drs.rom.sdk.comm.log.c.f(TAG, "config = " + bVar, new Object[0]);
        sAppConfig = bVar;
        String str = bVar.f7686a;
        if (str == null) {
            str = "";
        }
        sRegion = str;
        String str2 = bVar.f7687b;
        String str3 = str2 != null ? str2 : "";
        if (str3.isEmpty()) {
            str3 = sRegion;
        }
        sFeedbackRegion = str3;
        String str4 = sFeedbackRegion;
        String str5 = k.f13406a;
        if (str4 != null && !str4.isEmpty()) {
            k.f13406a = str4;
        }
        com.oplus.drs.rom.sdk.comm.log.c.e(TAG, "init: sNetRequestExplicitlySet=" + sNetRequestExplicitlySet + ", sEnableNetRequest(before)=" + sEnableNetRequest + ", config.isEnableNetRequest()=" + bVar.f7692i, new Object[0]);
        if (sNetRequestExplicitlySet) {
            com.oplus.drs.rom.sdk.comm.log.c.e(TAG, "init: keeping explicitly set sEnableNetRequest: " + sEnableNetRequest, new Object[0]);
        } else {
            sEnableNetRequest = bVar.f7692i;
            com.oplus.drs.rom.sdk.comm.log.c.e(TAG, "init: updated sEnableNetRequest from config: " + sEnableNetRequest, new Object[0]);
        }
        boolean z10 = bVar.c;
        if (!com.oplus.drs.rom.sdk.comm.log.c.f7717b) {
            com.oplus.drs.rom.sdk.comm.log.c.f7716a = z10;
        }
        if (a8.e.c == null) {
            if (bVar.f7688e) {
                a8.e.D(j.i(contextU));
            } else {
                a8.e.D(contextU);
            }
        }
        d.c(contextU, bVar.f7697n, bVar.f7691h);
        com.oplus.drs.rom.sdk.comm.util.c.i(contextU);
        isInit = true;
    }

    public static boolean isEnableNetRequest() {
        com.oplus.drs.rom.sdk.comm.log.c.f(TAG, "isEnableNetRequest called: returning " + sEnableNetRequest, new Object[0]);
        return sEnableNetRequest;
    }

    public static void setFeedbackRegion(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        sFeedbackRegion = str;
        String str2 = k.f13406a;
        if (!str.isEmpty()) {
            k.f13406a = str;
        }
        com.oplus.drs.rom.sdk.comm.log.c.f(TAG, "setFeedbackRegion feedbackRegion ".concat(str), new Object[0]);
    }
}
