package com.pantanal.server.content.settings;

import android.os.Bundle;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface ISetting {
    int getAddressTaxiSwitchByServiceId(String str);

    Bundle getBrandAndSubdomainSwitch(String str, String str2);

    String getBrandIcon(String str);

    List<Map<String, Object>> getBrandInfo();

    Bundle getBrandInfoByEntry(int i);

    Bundle getBrandInfoBySubDomain(String str, int i);

    Bundle getDomainInfo(String str, int i);

    List<Map<String, Object>> getSubDomainInfo();

    Bundle getSubDomainSwitch(List<Object> list);

    int getSubDomainSwitchBySubdomain(String str);

    int getSupportEntryByServiceId(String str);

    Bundle getSwitchByPackageName(String str);

    void registerFluidCloudListener();

    void registerHeadsetListener();

    void registerSubdomainChangeListener();

    void registerSubdomainSwitchListener();

    void updateBrandSwitch(String str, int i);

    void updateDomainSwitch(String str, List<String> list, int i);

    void updateEntranceSwitchByBrand(String str, int i);

    void updateEntranceSwitchBySupportEntry(int i, int i2);

    void updateSubDomainSwitch(String str, int i);
}
