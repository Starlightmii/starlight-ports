package com.oplus.seedling.sdk.plugin;

import android.content.Context;
import com.heytap.log.a;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.pantanal.plugin.Constants;
import com.oplus.pantanal.plugin.DigestUtils;
import com.oplus.pantanal.plugin.PluginFileUtils;
import com.oplus.pantanal.plugin.bean.HashEntity;
import com.oplus.pantanal.plugin.bean.PluginUpdateBean;
import com.oplus.seedling.sdk.SeedlingInitConfig;
import com.oplus.seedling.sdk.SeedlingSdk;
import com.oplus.seedling.sdk.entity.EngineType;
import com.oplus.seedling.sdk.plugin.bean.SeedlingSdkConfigBean;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.Oh;
import com.oplus.systemui.plugins.r8.Tb;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class SeedlingSdkPluginFileUtils {
    private static final int ENCRYPTED_SEEDLING_VERSION = 15000022;
    public static final SeedlingSdkPluginFileUtils INSTANCE = new SeedlingSdkPluginFileUtils();
    private static final String TAG = "SeedlingSdkPluginFileUtils";

    private SeedlingSdkPluginFileUtils() {
    }

    @JvmStatic
    public static final HashEntity gainHashConfig$pantanal_client_release(SeedlingSdkConfigBean remoteConfig) {
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        HashEntity hashLite = remoteConfig.getHashLite();
        String hash = hashLite != null ? hashLite.getHash() : null;
        HashEntity hashStandard = remoteConfig.getHashStandard();
        boolean zIsSameHash = PluginFileUtils.isSameHash(hash, hashStandard != null ? hashStandard.getHash() : null);
        Oh oh = Oh.b;
        SeedlingSdk seedlingSdk = SeedlingSdk.INSTANCE;
        ILog.DefaultImpls.i$default(oh, TAG, "Start gain hash config for " + seedlingSdk.getSEngineType$pantanal_client_release() + ", isSameHash=" + zIsSameHash + ".", false, null, false, 0, false, null, 252, null);
        if (!zIsSameHash && seedlingSdk.getSEngineType$pantanal_client_release() == EngineType.LITE) {
            return remoteConfig.getHashLite();
        }
        return remoteConfig.getHashStandard();
    }

    @JvmStatic
    private static final String gainRemotePluginName(boolean z) {
        Oh oh = Oh.b;
        SeedlingSdk seedlingSdk = SeedlingSdk.INSTANCE;
        ILog.DefaultImpls.i$default(oh, TAG, "Start gain remote plugin name for " + seedlingSdk.getSEngineType$pantanal_client_release() + ",isSameHash=" + z + ".", false, null, false, 0, false, null, 252, null);
        if (!z && seedlingSdk.getSEngineType$pantanal_client_release() == EngineType.LITE) {
            return SeedlingConstants.PluginFilePath.INSTANCE.getPATH_REMOTE_SDK_LITE();
        }
        return SeedlingConstants.PluginFilePath.INSTANCE.getPATH_REMOTE_SDK_STANDARD();
    }

    @JvmStatic
    private static final String gainRemoteSoFolderName(boolean z) {
        Oh oh = Oh.b;
        SeedlingSdk seedlingSdk = SeedlingSdk.INSTANCE;
        ILog.DefaultImpls.i$default(oh, TAG, "Start gain remote so folder name for " + seedlingSdk.getSEngineType$pantanal_client_release() + ",isSameHash=" + z + ".", false, null, false, 0, false, null, 252, null);
        if (!z && seedlingSdk.getSEngineType$pantanal_client_release() == EngineType.LITE) {
            return SeedlingConstants.PluginFilePath.INSTANCE.getPATH_REMOTE_SO_FOLDER_LITE();
        }
        return SeedlingConstants.PluginFilePath.INSTANCE.getPATH_REMOTE_SO_FOLDER_STANDARD();
    }

    @JvmStatic
    public static final int initPluginFiles(SeedlingInitConfig seedlingInitConfig) {
        ILog.DefaultImpls.i$default(Oh.b, TAG, "initPluginFiles", false, null, false, 0, false, null, 252, null);
        try {
            Context urtContext = SeedlingSdk.INSTANCE.getSAppContext$pantanal_client_release().createPackageContext("com.oplus.pantanal.ums", 2);
            Intrinsics.checkNotNullExpressionValue(urtContext, "urtContext");
            return initSeedlingSdkPluginFiles(urtContext, seedlingInitConfig);
        } catch (Throwable th) {
            Throwable thA = Result.a(b.a(th));
            if (thA == null) {
                return 1002;
            }
            ILog.DefaultImpls.e$default(Oh.b, TAG, a.C("Exception while init plugin files : ", thA.getMessage(), "."), false, null, false, 0, false, null, 252, null);
            return 1002;
        }
    }

    @JvmStatic
    private static final int initSeedlingSdkPluginFiles(Context context, SeedlingInitConfig seedlingInitConfig) {
        Object objC;
        String path_remote_config = SeedlingConstants.PluginFilePath.INSTANCE.getPATH_REMOTE_CONFIG();
        ILog.DefaultImpls.i$default(Oh.b, PluginFileUtils.TAG, a.C("Start load remote config for ", path_remote_config, "."), false, null, false, 0, false, null, 252, null);
        Object objC2 = null;
        try {
            InputStream inputStreamOpen = context.getResources().getAssets().open(path_remote_config);
            try {
                objC = new Tb().c(new InputStreamReader(inputStreamOpen), SeedlingSdkConfigBean.class);
                try {
                    AbstractC0423o8.g(inputStreamOpen, null);
                } catch (Exception e) {
                    e = e;
                    ILog.DefaultImpls.e$default(Oh.b, PluginFileUtils.TAG, a.C("Exception while read config : ", e.getMessage(), "."), false, null, false, 0, false, null, 252, null);
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC0423o8.g(inputStreamOpen, th);
                    throw th2;
                }
            }
        } catch (Exception e2) {
            e = e2;
            objC = null;
        }
        SeedlingSdkConfigBean seedlingSdkConfigBean = (SeedlingSdkConfigBean) objC;
        if (seedlingSdkConfigBean == null) {
            ILog.DefaultImpls.e$default(Oh.b, TAG, "Remote config is null.", false, null, false, 0, false, null, 252, null);
            return 1000;
        }
        String pathLocalConfig = SeedlingConstants.PluginFilePath.getPathLocalConfig(SeedlingSdk.INSTANCE.getSAppContext$pantanal_client_release());
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, PluginFileUtils.TAG, a.C("Start load local config for ", pathLocalConfig, "."), false, null, false, 0, false, null, 252, null);
        File file = new File(pathLocalConfig);
        if (file.exists()) {
            try {
                FileReader fileReader = new FileReader(file);
                try {
                    objC2 = new Tb().c(fileReader, SeedlingSdkConfigBean.class);
                    fileReader.close();
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        AbstractC0423o8.g(fileReader, th3);
                        throw th4;
                    }
                }
            } catch (Exception e3) {
                ILog.DefaultImpls.e$default(Oh.b, PluginFileUtils.TAG, a.C("Exception while read config : ", e3.getMessage(), "."), false, null, false, 0, false, null, 252, null);
            }
        } else {
            ILog.DefaultImpls.w$default(oh, PluginFileUtils.TAG, "File is not exist.", false, null, false, 0, false, null, 252, null);
        }
        return startUpdatePluginFiles(context, seedlingSdkConfigBean, (SeedlingSdkConfigBean) objC2, seedlingInitConfig);
    }

    @JvmStatic
    private static final int startUpdatePluginFiles(Context context, SeedlingSdkConfigBean seedlingSdkConfigBean, SeedlingSdkConfigBean seedlingSdkConfigBean2, SeedlingInitConfig seedlingInitConfig) throws IOException {
        SeedlingSdkPluginFileUtils$startUpdatePluginFiles$reportPluginFileInitExecution$1 seedlingSdkPluginFileUtils$startUpdatePluginFiles$reportPluginFileInitExecution$1 = new Function1<String, Unit>() { // from class: com.oplus.seedling.sdk.plugin.SeedlingSdkPluginFileUtils$startUpdatePluginFiles$reportPluginFileInitExecution$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                PluginManager.Companion.getSInstance().reportPluginFileInitExecution(errorMessage);
            }
        };
        HashEntity hashEntityGainHashConfig$pantanal_client_release = gainHashConfig$pantanal_client_release(seedlingSdkConfigBean);
        SeedlingSdk seedlingSdk = SeedlingSdk.INSTANCE;
        PluginUpdateBean pluginUpdateBean = new PluginUpdateBean(hashEntityGainHashConfig$pantanal_client_release, seedlingSdkConfigBean, seedlingSdkConfigBean2, SeedlingConstants.PluginFilePath.getPathFolderSdk(seedlingSdk.getSAppContext$pantanal_client_release()), SeedlingConstants.PluginFilePath.FILE_PLUGIN, SeedlingConstants.PluginFilePath.getPathFolderSo(seedlingSdk.getSAppContext$pantanal_client_release()), seedlingInitConfig != null ? seedlingInitConfig.getCheckForceCopySwitch() : false, null, 128, null);
        if (!PluginFileUtils.checkIfNeedUpdate(pluginUpdateBean, seedlingSdkPluginFileUtils$startUpdatePluginFiles$reportPluginFileInitExecution$1, context, seedlingInitConfig != null ? seedlingInitConfig.getEntranceType() : -1)) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, "Do not need to update.", false, null, false, 0, false, null, 252, null);
            return 1010;
        }
        if (!verifySeedlingHash(seedlingSdkConfigBean)) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, "verify seedling hash failed, do not update.", false, null, false, 0, false, null, 252, null);
            return 1001;
        }
        int iUpdateFiles = updateFiles(context, seedlingSdkConfigBean, pluginUpdateBean);
        if (!AbstractC0594uc.E(1000, 1001).contains(Integer.valueOf(iUpdateFiles))) {
            return iUpdateFiles;
        }
        ILog.DefaultImpls.e$default(Oh.b, TAG, "initPluginFiles, updateFiles fail first, try again internal", false, null, false, 0, false, null, 252, null);
        return updateFiles(context, seedlingSdkConfigBean, pluginUpdateBean);
    }

    @JvmStatic
    private static final int updateFiles(Context context, SeedlingSdkConfigBean seedlingSdkConfigBean, PluginUpdateBean pluginUpdateBean) throws IOException {
        Object objA;
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, "Start update files.", false, null, false, 0, false, null, 252, null);
        SeedlingSdk seedlingSdk = SeedlingSdk.INSTANCE;
        String pathFolderSdkCache = SeedlingConstants.PluginFilePath.getPathFolderSdkCache(seedlingSdk.getSAppContext$pantanal_client_release());
        PluginFileUtils.createNewFolder(pathFolderSdkCache);
        String str = File.separator;
        PluginFileUtils.copyConfigFile(context, a.g(pathFolderSdkCache, str, Constants.PluginFilePath.FILE_CONFIG), SeedlingConstants.PluginFilePath.FOLDER_SDK + str + Constants.PluginFilePath.FILE_CONFIG);
        HashEntity hashEntityGainHashConfig$pantanal_client_release = gainHashConfig$pantanal_client_release(seedlingSdkConfigBean);
        if (hashEntityGainHashConfig$pantanal_client_release == null) {
            ILog.DefaultImpls.e$default(oh, TAG, "remote hash config is null.", false, null, false, 0, false, null, 252, null);
            PluginFileUtils.deleteInvalidCacheFiles(pathFolderSdkCache);
            return 1000;
        }
        HashEntity hashLite = seedlingSdkConfigBean.getHashLite();
        String hash = hashLite != null ? hashLite.getHash() : null;
        HashEntity hashStandard = seedlingSdkConfigBean.getHashStandard();
        boolean zIsSameHash = PluginFileUtils.isSameHash(hash, hashStandard != null ? hashStandard.getHash() : null);
        int iCopyPluginFiles = PluginFileUtils.copyPluginFiles(context, hashEntityGainHashConfig$pantanal_client_release, gainRemotePluginName(zIsSameHash), pathFolderSdkCache, SeedlingConstants.PluginFilePath.FILE_PLUGIN);
        if (iCopyPluginFiles != 1012) {
            ILog.DefaultImpls.e$default(oh, TAG, "Copy plugin file failed.", false, null, false, 0, false, null, 252, null);
            PluginFileUtils.deleteInvalidCacheFiles(pathFolderSdkCache);
            return iCopyPluginFiles;
        }
        int iCopySoFiles = PluginFileUtils.copySoFiles(context, hashEntityGainHashConfig$pantanal_client_release, SeedlingConstants.PluginFilePath.getPathFolderSoCache(seedlingSdk.getSAppContext$pantanal_client_release()), gainRemoteSoFolderName(zIsSameHash), pluginUpdateBean, ENCRYPTED_SEEDLING_VERSION, seedlingSdk.getSEngineType$pantanal_client_release() == EngineType.LITE);
        if (iCopySoFiles != 1012) {
            ILog.DefaultImpls.e$default(oh, TAG, "Copy so file failed.", false, null, false, 0, false, null, 252, null);
            PluginFileUtils.deleteInvalidCacheFiles(pathFolderSdkCache);
            return iCopySoFiles;
        }
        try {
            File file = new File(SeedlingConstants.PluginFilePath.getPathFolderSo(seedlingSdk.getSAppContext$pantanal_client_release()));
            if (file.exists() && !file.canWrite()) {
                file.setWritable(true);
            }
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        if (Result.a(objA) != null) {
            ILog.DefaultImpls.e$default(Oh.b, TAG, "setWritable Failure", false, null, false, 0, false, null, 252, null);
        }
        PluginFileUtils.deleteInvalidFiles(pathFolderSdkCache, SeedlingConstants.PluginFilePath.getPathFolderSdk(SeedlingSdk.INSTANCE.getSAppContext$pantanal_client_release()));
        return 1011;
    }

    @JvmStatic
    private static final boolean verifySeedlingHash(SeedlingSdkConfigBean seedlingSdkConfigBean) {
        if (seedlingSdkConfigBean.getVersion() < ENCRYPTED_SEEDLING_VERSION) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, "verifySeedlingHash, not needn't verify hash.", false, null, false, 0, false, null, 252, null);
            return true;
        }
        HashEntity hashEntityGainHashConfig$pantanal_client_release = gainHashConfig$pantanal_client_release(seedlingSdkConfigBean);
        if (hashEntityGainHashConfig$pantanal_client_release == null) {
            ILog.DefaultImpls.e$default(Oh.b, TAG, "verifySeedlingHash, remote hash config is null.", false, null, false, 0, false, null, 252, null);
            PluginFileUtils.deleteInvalidCacheFiles(SeedlingConstants.PluginFilePath.getPathFolderSdkCache(SeedlingSdk.INSTANCE.getSAppContext$pantanal_client_release()));
            return false;
        }
        String oaepHash = hashEntityGainHashConfig$pantanal_client_release.getOaepHash();
        boolean z = oaepHash != null && oaepHash.length() > 0;
        String oaepHash2 = z ? hashEntityGainHashConfig$pantanal_client_release.getOaepHash() : hashEntityGainHashConfig$pantanal_client_release.getEncryptedHash();
        if (oaepHash2 == null || oaepHash2.length() == 0) {
            ILog.DefaultImpls.e$default(Oh.b, TAG, "verifySeedlingHash, remote encryptedHash is empty.", false, null, false, 0, false, null, 252, null);
            return false;
        }
        if (Intrinsics.areEqual(hashEntityGainHashConfig$pantanal_client_release.getHash(), DigestUtils.decryptData(oaepHash2, z))) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, "verifySeedlingHash, success!", false, null, false, 0, false, null, 252, null);
            return true;
        }
        ILog.DefaultImpls.i$default(Oh.b, TAG, "verifySeedlingHash, failed!", false, null, false, 0, false, null, 252, null);
        return false;
    }
}
