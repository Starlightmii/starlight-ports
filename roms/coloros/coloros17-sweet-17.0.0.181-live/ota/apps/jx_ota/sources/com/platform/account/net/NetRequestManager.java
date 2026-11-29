package com.platform.account.net;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Keep;
import com.platform.account.net.app.AppConfig;
import com.platform.account.net.log.CloudLogLevel;
import com.platform.account.net.netrequest.bean.DynamicHostResponse;
import com.platform.account.net.utils.b;
import com.platform.account.net.utils.d;
import java.lang.reflect.Method;
import java.util.Map;
import ke.c;
import ke.e;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class NetRequestManager {
    private static final String TAG = "NetRequestManager";

    public static NetRequestManager getInstance() {
        return e.f10837a;
    }

    public AppConfig getAppConfig() {
        return ke.a.f10836b;
    }

    public String getDefaultHost(String str) {
        if (ke.a.a(str) == null) {
            return null;
        }
        return (String) ke.a.a(str).f11463a.get("default");
    }

    public String getHostByCurrentRegion(String str) {
        AppConfig appConfig = ke.a.f10836b;
        return (appConfig == null || TextUtils.isEmpty(appConfig.getRegion())) ? getDefaultHost(str) : getHostByRegion(str, ke.a.f10836b.getRegion());
    }

    public String getHostByRegion(String str, String str2) {
        if (ke.a.a(str) == null) {
            return null;
        }
        return TextUtils.isEmpty(str2) ? getDefaultHost(str) : ke.a.a(str).a(str2, "default");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0083  */
    /* JADX WARN: Code duplicated, block: B:24:0x0085  */
    public void init(Context context, AppConfig appConfig) {
        boolean zBooleanValue;
        Boolean boolValueOf;
        DynamicHostResponse dynamicHostResponse;
        boolean z10;
        boolean z11;
        if (context == null || appConfig == null) {
            Log.e(TAG, "context or appConfig is null");
            return;
        }
        ke.a.f10835a = context;
        ke.a.f10836b = appConfig;
        if (!d.f8416e) {
            d.f8416e = true;
            d.d = b.g();
            String strC = b.c("zmidem");
            d.f8417f = strC.equalsIgnoreCase(Build.BRAND) || strC.equalsIgnoreCase(d.b("ro.product.brand.sub", b.c("gxxg")));
            d.f8418g = b.o(context);
            d.f8419h = b.l();
            boolean zEqualsIgnoreCase = "OverSeas".equalsIgnoreCase(d.b("persist.sys.oem.region", ""));
            int i9 = d.d;
            if (i9 > 18) {
                z11 = !"CN".equalsIgnoreCase(d.f8419h);
                z10 = false;
            } else {
                if (i9 > 9) {
                    PackageManager packageManager = context.getPackageManager();
                    String str = com.platform.account.net.utils.e.f8420a;
                    if (packageManager.hasSystemFeature(b.c("gxxg&~mz{agf&mpx")) || zEqualsIgnoreCase) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else {
                    String str2 = com.platform.account.net.utils.e.f8420a;
                    if ("US".equalsIgnoreCase(d.b(b.c("zg&gxxg&~mz{agf"), "")) || zEqualsIgnoreCase) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                z11 = false;
            }
            d.c = zEqualsIgnoreCase || z10 || z11;
        }
        CloudLogLevel logLevel = appConfig.getLogLevel();
        appConfig.getLogProvider();
        ne.a.f11913a = logLevel;
        if (TextUtils.isEmpty("persist.sys.assert.panic")) {
            Log.e("CloudSysPropertiesUtil", "getBoolean failed. param exception. return default = false");
            boolValueOf = Boolean.FALSE;
        } else {
            Class<?>[] clsArr = {String.class, Boolean.TYPE};
            Object[] objArr = {"persist.sys.assert.panic", Boolean.FALSE};
            if (TextUtils.isEmpty("android.os.SystemProperties") || TextUtils.isEmpty("getBoolean")) {
                Log.e("CloudSysPropertiesUtil", "getBooleanInvokeMethod failed. param exception. return default = false");
            } else {
                try {
                    Class<?> clsLoadClass = context.getClassLoader().loadClass("android.os.SystemProperties");
                    Method declaredMethod = clsLoadClass.getDeclaredMethod("getBoolean", clsArr);
                    declaredMethod.setAccessible(true);
                    zBooleanValue = ((Boolean) declaredMethod.invoke(clsLoadClass, objArr)).booleanValue();
                } catch (Exception e3) {
                    e3.printStackTrace();
                    Log.e("CloudSysPropertiesUtil", "getBooleanInvokeMethod");
                    zBooleanValue = false;
                }
                boolValueOf = Boolean.valueOf(zBooleanValue);
            }
            zBooleanValue = false;
            boolValueOf = Boolean.valueOf(zBooleanValue);
        }
        ne.a.f11914b = boolValueOf.booleanValue();
        for (Map.Entry<String, ?> entry : ke.a.f10835a.getSharedPreferences("net_request", 0).getAll().entrySet()) {
            if (entry.getKey() != null && entry.getKey().startsWith("key_host_config_")) {
                String strSubstring = entry.getKey().substring(16);
                String str3 = (String) entry.getValue();
                if (TextUtils.isEmpty(str3)) {
                    ne.a.c("HostConfigManager", "init, hostConfigContent is null or empty");
                } else {
                    try {
                        dynamicHostResponse = (DynamicHostResponse) new com.google.gson.b().d(str3, new a().f12770b);
                    } catch (Exception e10) {
                        ne.a.c("HostConfigManager", "init, exception = " + e10.getMessage());
                        dynamicHostResponse = null;
                    }
                    if (dynamicHostResponse == null) {
                        ne.a.c("HostConfigManager", "init, dynamicHost is null");
                    } else {
                        long j2 = ke.a.f10835a.getSharedPreferences("net_request", 0).getLong(androidx.view.e.D("key_pre_success_time_", strSubstring), 0L);
                        long jCurrentTimeMillis = (System.currentTimeMillis() - j2) / 1000;
                        ne.a.c("HostConfigManager", "init, currentTimeMillis is: " + System.currentTimeMillis());
                        ne.a.c("HostConfigManager", "init, preSuccessTimeMillis is: " + j2);
                        ne.a.c("HostConfigManager", "init, intervalInSecond is: " + jCurrentTimeMillis);
                        if (jCurrentTimeMillis <= dynamicHostResponse.getRefreshInterval() * 60) {
                            ne.a.c("HostConfigManager", "init, dynamic host is not expired");
                            if (TextUtils.isEmpty(dynamicHostResponse.getCountryDomainMapping())) {
                                ne.a.c("HostConfigManager", "init, dynamicHost.getCountryDomainMapping() is null or empty");
                            } else {
                                le.b bVarA = c.a(dynamicHostResponse, j2);
                                if (bVarA != null) {
                                    if (strSubstring != null) {
                                        ke.a.c.put(strSubstring, bVarA);
                                    } else {
                                        ne.a.e("AppContext", "baseUrl or hostConfig is null");
                                    }
                                }
                            }
                        } else {
                            ne.a.c("HostConfigManager", "init, dynamic host is expired");
                        }
                    }
                }
            }
        }
    }

    public void setAppConfig(AppConfig appConfig) {
        if (appConfig != null) {
            ke.a.f10836b = appConfig;
        }
    }

    private NetRequestManager() {
    }

    public String getHostByRegion(String str, String str2, String str3) {
        if (ke.a.a(str) == null) {
            return null;
        }
        if (TextUtils.isEmpty(str2)) {
            return getDefaultHost(str);
        }
        return ke.a.a(str).a(str2, str3);
    }
}
