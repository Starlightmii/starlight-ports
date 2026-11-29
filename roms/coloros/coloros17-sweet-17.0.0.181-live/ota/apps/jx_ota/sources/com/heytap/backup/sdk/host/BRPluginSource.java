package com.heytap.backup.sdk.host;

import android.content.Context;
import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import com.heytap.backup.sdk.common.plugin.BRPluginConfigParser;
import com.heytap.backup.sdk.common.utils.BRLog;
import com.heytap.backup.sdk.common.utils.FileUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class BRPluginSource {
    private static final String ASSETS_PLUGINS_PATH = "br_plugins";
    public static final String BR_BASE_DIR = "br_cache";
    public static final String LOCAL_PLUGINS_DIR = "local_plugins";
    private static final String TAG = "BRPluginSource";
    private static BRPluginConfig[] sBRPluginConfigs;

    public static BRPluginConfig[] getLocalBRPlugins(Context context, String str) throws Throwable {
        String[] list;
        String[] list2;
        Throwable th;
        InputStream inputStreamOpen;
        BRPluginConfig[] bRPluginConfigArr = sBRPluginConfigs;
        if (bRPluginConfigArr != null) {
            return bRPluginConfigArr;
        }
        initBaseFolder(context);
        BRPluginConfig[] bRPluginConfigArr2 = new BRPluginConfig[0];
        ArrayList arrayList = new ArrayList();
        InputStream inputStream = null;
        try {
            list = context.getAssets().list(ASSETS_PLUGINS_PATH);
        } catch (IOException e3) {
            BRLog.w(TAG, "get local br plugins path error." + e3.getMessage());
            list = null;
        }
        if (list == null) {
            return bRPluginConfigArr2;
        }
        int length = list.length;
        for (int i9 = 0; i9 < length; i9++) {
            BRLog.d(TAG, list[i9]);
            try {
                list2 = context.getAssets().list("br_plugins/" + list[i9]);
            } catch (IOException e10) {
                BRLog.w(TAG, "list local br plugins path error." + e10.getMessage());
                list2 = null;
            }
            if (list2 == null) {
                return bRPluginConfigArr2;
            }
            int length2 = list2.length;
            for (int i10 = 0; i10 < length2; i10++) {
                if (list2[i10].endsWith(".config")) {
                    BRLog.d(TAG, list2[i10]);
                    try {
                        inputStreamOpen = context.getAssets().open("br_plugins/" + list[i9] + "/" + list2[i10]);
                        try {
                            try {
                                BRPluginConfig bRPluginConfig = BRPluginConfigParser.parse(inputStreamOpen);
                                if (bRPluginConfig != null) {
                                    arrayList.add(bRPluginConfig);
                                    BRLog.d(TAG, "add success");
                                } else {
                                    BRLog.w(TAG, "BRPluginConfigParser.parse(inputStream) failed:" + list[i9] + "/" + list2[i10]);
                                }
                                if (inputStreamOpen != null) {
                                    try {
                                        inputStreamOpen.close();
                                    } catch (IOException e11) {
                                        e11.printStackTrace();
                                    }
                                }
                            } catch (IOException e12) {
                                e = e12;
                                e.printStackTrace();
                                if (inputStreamOpen != null) {
                                    inputStreamOpen.close();
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            inputStream = inputStreamOpen;
                            if (inputStream == null) {
                                throw th;
                            }
                            try {
                                inputStream.close();
                                throw th;
                            } catch (IOException e13) {
                                e13.printStackTrace();
                                throw th;
                            }
                        }
                    } catch (IOException e14) {
                        e = e14;
                        inputStreamOpen = null;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            }
        }
        BRPluginConfig[] bRPluginConfigArr3 = (BRPluginConfig[]) arrayList.toArray(new BRPluginConfig[arrayList.size()]);
        sBRPluginConfigs = bRPluginConfigArr3;
        return bRPluginConfigArr3;
    }

    public static File initBaseFolder(Context context) {
        File dir = context.getDir(BR_BASE_DIR, 0);
        FileUtils.setPermissionsReadOnly(dir.getAbsolutePath());
        return dir;
    }

    public static BRPluginConfig[] getLocalBRPlugins(Context context) {
        return getLocalBRPlugins(context, LOCAL_PLUGINS_DIR);
    }
}
