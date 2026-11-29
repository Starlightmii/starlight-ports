package com.oplus.seedling.sdk.seedling;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import com.oplus.seedling.sdk.callback.ParseDataByEngineCallback;
import com.oplus.seedling.sdk.callback.StartActivityCallback;
import com.oplus.seedling.sdk.entity.ShortcutsConfig;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface ISeedling {
    void destroy();

    String getBusinessPkgName();

    SeedlingCardEngineType getCardEngineType();

    int getCardType();

    String getCodeContext();

    String getCurrentPageId();

    void getIntentList(StartActivityCallback startActivityCallback);

    String getServiceId();

    List<ShortcutsConfig> getShortcutsConfigInfo();

    long getTimestamp();

    SeedlingUIData getUIData();

    String getUpkVersion();

    View getView();

    View getViewBySize(int i);

    List<View> getViewListBySize(int i);

    Object getViewProperty(View view, String str);

    Bitmap getViewScreenshot();

    void interceptStartActivity(StartActivityCallback startActivityCallback);

    void notifyCanStartAnimation(View view, boolean z);

    void notifyLiteReload();

    void notifySizeChange(int i, int i2);

    void onHide();

    void onShow();

    void onTrimMemory(int i);

    void parseDataByEngine(String str, ParseDataByEngineCallback parseDataByEngineCallback);

    boolean performCardClickAction(Map<String, ? extends Object> map);

    void performClick(Map<String, ? extends Object> map);

    void setAODStatus(boolean z);

    void setAllowCardRefreshable(boolean z);

    void setDynamicConfiguration(View view, Bundle bundle);

    void setMaxHeight(int i);

    void setMaxHeight(View view, int i);

    void setMaxWidth(int i);

    void setMaxWidth(View view, int i);

    void setScreenLocked(boolean z);

    void setSecondaryScreenCapsuleDarkMode(boolean z, boolean z2, int i);

    void setViewStatusListener(View view, IViewStatusListener iViewStatusListener);

    void setWidgetColor(int i);

    void setWidgetColor(int i, boolean z);

    void updateData(String str);

    void updateData(byte[] bArr);
}
