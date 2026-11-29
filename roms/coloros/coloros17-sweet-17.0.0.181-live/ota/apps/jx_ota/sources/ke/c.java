package ke;

import android.content.Context;
import android.text.TextUtils;
import com.platform.account.net.netrequest.bean.DynamicHostResponse;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static le.b a(DynamicHostResponse dynamicHostResponse, long j2) {
        Map map;
        String countryDomainMapping = dynamicHostResponse.getCountryDomainMapping();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        if (TextUtils.isEmpty(countryDomainMapping)) {
            map = concurrentHashMap;
        } else {
            try {
                map = (Map) new com.google.gson.b().d(countryDomainMapping, new b().f12770b);
            } catch (Exception e3) {
                ne.a.a("HostConfigManager", e3.toString());
                map = concurrentHashMap;
            }
        }
        ne.a.c("HostConfigManager", "createHostConfig, host config map = " + map);
        if (map.isEmpty()) {
            return null;
        }
        return new le.b(map, dynamicHostResponse.getRefreshInterval(), j2);
    }

    public static boolean b(String str) {
        try {
            le.b bVarA = a.a(str);
            if (bVarA != null) {
                long j2 = bVarA.c;
                ne.a.c("HostConfigManager", "loadHostConfig, host config is in memory");
                long jCurrentTimeMillis = (System.currentTimeMillis() - j2) / 1000;
                ne.a.c("HostConfigManager", "loadHostConfig, currentTimeMillis is: " + System.currentTimeMillis());
                ne.a.c("HostConfigManager", "loadHostConfig, preSuccessTime is: " + j2);
                ne.a.c("HostConfigManager", "loadHostConfig, intervalInSecond is: " + jCurrentTimeMillis);
                if (jCurrentTimeMillis <= bVarA.f11464b * 60) {
                    ne.a.c("HostConfigManager", "loadHostConfig, dynamic host is not expired");
                    return true;
                }
                ne.a.c("HostConfigManager", "loadHostConfig, dynamic host is expired");
            } else {
                ne.a.c("HostConfigManager", "loadHostConfig, host config is not in memory");
            }
            DynamicHostResponse dynamicHostResponseU = a.a.u(str);
            if (dynamicHostResponseU != null && !TextUtils.isEmpty(dynamicHostResponseU.getCountryDomainMapping())) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                ne.a.c("HostConfigManager", "loadHostConfig, preSuccessTimeMillis is: " + jCurrentTimeMillis2);
                le.b bVarA2 = a(dynamicHostResponseU, jCurrentTimeMillis2);
                if (bVarA2 == null) {
                    ne.a.c("HostConfigManager", "loadHostConfig, hostConfig is null");
                    return false;
                }
                c(str, dynamicHostResponseU, jCurrentTimeMillis2);
                if (str != null) {
                    a.c.put(str, bVarA2);
                } else {
                    ne.a.e("AppContext", "baseUrl or hostConfig is null");
                }
                return true;
            }
            ne.a.c("HostConfigManager", "loadHostConfig, response is null or country domain content is empty");
            return false;
        } catch (Exception e3) {
            ne.a.c("HostConfigManager", "loadHostConfig, exception = " + e3.getMessage());
            return false;
        }
    }

    public static void c(String str, DynamicHostResponse dynamicHostResponse, long j2) {
        com.google.gson.b bVar = new com.google.gson.b();
        Context context = a.f10835a;
        context.getSharedPreferences("net_request", 0).edit().putString(androidx.view.e.D("key_host_config_", str), bVar.j(dynamicHostResponse)).apply();
        Context context2 = a.f10835a;
        context2.getSharedPreferences("net_request", 0).edit().putLong(androidx.view.e.D("key_pre_success_time_", str), j2).apply();
    }
}
