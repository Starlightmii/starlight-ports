package com.oplus.drs.core.net.request;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.drs.base.ChannelMode;
import dc.a;
import hg.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import v8.b;
import v8.c;
import v8.j;

/* JADX INFO: loaded from: classes.dex */
public class ConfigQueryRequest {
    private List<AppInfo> apps;
    private String area;
    private String brand;
    private int cv;
    private String duid;
    private int hv;
    private String model;
    private String osVersion;
    private String ouid;
    private String region;
    private String sdkVersion;

    public static class AppInfo {
        private String appId;
        private int ev;
        private int sv;

        public AppInfo() {
        }

        public String getAppId() {
            return this.appId;
        }

        public int getEv() {
            return this.ev;
        }

        public int getSv() {
            return this.sv;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("AppInfo{appId='");
            sb2.append(this.appId);
            sb2.append("', ev=");
            sb2.append(this.ev);
            sb2.append(", sv=");
            return a.g(sb2, this.sv, '}');
        }

        public AppInfo(String str, int i9, int i10) {
            this.appId = str;
            this.ev = i9;
            this.sv = i10;
        }
    }

    public ConfigQueryRequest() {
    }

    public static ConfigQueryRequest buildAppIdsRequest(List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new AppInfo(it.next(), 0, 0));
        }
        String strW = k.w();
        return new ConfigQueryRequest(resolveDuid(), resolveOuid(), k.r(strW).toString(), strW, b.b(), b.d, b.a(), resolveSdkVersion(), 0, 0, arrayList);
    }

    private static List<AppInfo> buildBootstrapApps() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new AppInfo("", 0, 0));
        return arrayList;
    }

    public static ConfigQueryRequest buildIncrementalRequest(List<String> list, Map<String, Integer> map, Map<String, Integer> map2, int i9, int i10) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            int iIntValue = 0;
            int iIntValue2 = (map == null || !map.containsKey(str)) ? 0 : map.get(str).intValue();
            if (map2 != null && map2.containsKey(str)) {
                iIntValue = map2.get(str).intValue();
            }
            arrayList.add(new AppInfo(str, iIntValue2, iIntValue));
        }
        String strW = k.w();
        return new ConfigQueryRequest(resolveDuid(), resolveOuid(), k.r(strW).toString(), strW, b.b(), b.d, b.a(), resolveSdkVersion(), i9, i10, arrayList);
    }

    public static ConfigQueryRequest buildInitialBootstrapRequest() {
        String strW = k.w();
        return new ConfigQueryRequest(resolveDuid(), resolveOuid(), k.r(strW).toString(), strW, b.b(), b.d, b.a(), resolveSdkVersion(), 0, 0, buildBootstrapApps());
    }

    @Deprecated
    public static ConfigQueryRequest buildNullRequest() {
        return buildInitialBootstrapRequest();
    }

    private static String resolveDuid() {
        try {
            String strJ = j8.b.j();
            if (strJ != null && !strJ.isEmpty()) {
                return strJ;
            }
            String strE = j.e(q8.a.f12648b);
            if (strE != null && !strE.isEmpty()) {
                j8.b.w(strE);
                return strE;
            }
        } catch (Throwable unused) {
        }
        return "EMPTY_CACHE";
    }

    private static String resolveOuid() {
        try {
            String strF = j.f(q8.a.f12648b);
            return (strF == null || strF.isEmpty()) ? "EMPTY_CACHE" : strF;
        } catch (Throwable unused) {
            return "EMPTY_CACHE";
        }
    }

    private static String resolveSdkVersion() {
        Context context;
        try {
            String strJ = ((q8.a.c != ChannelMode.STANDALONE || TextUtils.isEmpty(q8.a.d)) && (context = q8.a.f12647a) != null) ? j.j(context) : q8.a.d;
            return strJ != null ? strJ : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public List<AppInfo> getApps() {
        return this.apps;
    }

    public String getArea() {
        return this.area;
    }

    public String getBrand() {
        return this.brand;
    }

    public int getCv() {
        return this.cv;
    }

    public String getDuid() {
        return this.duid;
    }

    public int getHv() {
        return this.hv;
    }

    public String getModel() {
        return this.model;
    }

    public String getOsVersion() {
        return this.osVersion;
    }

    public String getOuid() {
        return this.ouid;
    }

    public String getRegion() {
        return this.region;
    }

    public String getSdkVersion() {
        return this.sdkVersion;
    }

    public String toString() {
        return "ConfigQueryRequest{duid='" + c.c(this.duid) + "', ouid='" + c.c(this.ouid) + "', area='" + this.area + "', region='" + this.region + "', brand='" + this.brand + "', model='" + this.model + "', osVersion='" + this.osVersion + "', sdkVersion='" + this.sdkVersion + "', cv=" + this.cv + ", hv=" + this.hv + ", apps=" + this.apps + '}';
    }

    public ConfigQueryRequest(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i9, int i10, List<AppInfo> list) {
        this.duid = str;
        this.ouid = str2;
        this.area = str3;
        this.region = str4;
        this.brand = str5;
        this.model = str6;
        this.osVersion = str7;
        this.sdkVersion = str8;
        this.cv = i9;
        this.hv = i10;
        this.apps = list;
    }
}
