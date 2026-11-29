package com.heytap.backup.sdk.common.load;

import android.content.Context;
import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import com.heytap.backup.sdk.common.utils.BRLog;
import com.heytap.backup.sdk.common.utils.FileUtils;
import java.io.File;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class BRPluginLoader {
    private static final String TAG = "BRPluginLoader";
    private HashMap<BRPluginConfig, ClassLoader> mPluginMap = new HashMap<>();

    public Class<?> findClass(BRPluginConfig bRPluginConfig, ClassLoader classLoader, int i9) {
        Class<?> clsLoadClass = null;
        try {
            String[] pluginClass = bRPluginConfig.getPluginClass();
            if (pluginClass != null && pluginClass.length > i9) {
                clsLoadClass = classLoader.loadClass(pluginClass[i9]);
            }
        } catch (ClassNotFoundException e3) {
            e3.printStackTrace();
        }
        if (clsLoadClass != null) {
            BRLog.d(TAG, "findClass success:" + clsLoadClass + ", in classLoader: " + classLoader);
        } else {
            BRLog.d(TAG, "findClass failed:" + clsLoadClass + ", in classLoader: " + classLoader);
        }
        return clsLoadClass;
    }

    public BRPluginConfig[] getLoadedPlugins() {
        Set<BRPluginConfig> setKeySet = this.mPluginMap.keySet();
        if (setKeySet == null || setKeySet.size() <= 0) {
            return null;
        }
        return (BRPluginConfig[]) setKeySet.toArray(new BRPluginConfig[0]);
    }

    public void getLocalPlugin() {
    }

    public ClassLoader load(Context context, BRPluginConfig bRPluginConfig) {
        return load(context, bRPluginConfig, false);
    }

    public boolean unload(BRPluginConfig bRPluginConfig) {
        this.mPluginMap.remove(bRPluginConfig);
        FileUtils.deleteFileOrFolder(new File(bRPluginConfig.getOptimizedDirectory()));
        return true;
    }

    public ClassLoader load(Context context, BRPluginConfig bRPluginConfig, boolean z10) {
        if (bRPluginConfig == null) {
            BRLog.e(TAG, "pluginConfig is null!");
            return null;
        }
        if (this.mPluginMap.containsKey(bRPluginConfig)) {
            if (!z10) {
                return this.mPluginMap.get(bRPluginConfig);
            }
            unload(bRPluginConfig);
        }
        BRLog.w(TAG, "pluginConfig no dexPaths!");
        ClassLoader classLoader = context.getClassLoader();
        this.mPluginMap.put(bRPluginConfig, classLoader);
        return classLoader;
    }
}
