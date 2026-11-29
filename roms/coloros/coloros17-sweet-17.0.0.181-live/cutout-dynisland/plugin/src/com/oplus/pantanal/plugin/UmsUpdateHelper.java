package com.oplus.pantanal.plugin;

import android.content.Context;
import com.heytap.log.a;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.pantanal.plugin.bean.HashEntity;
import com.oplus.pantanal.plugin.bean.PluginUpdateBean;
import com.oplus.seedling.sdk.plugin.SeedlingConstants;
import com.oplus.systemui.plugins.r8.AbstractC0422o7;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.Oh;
import com.oplus.systemui.plugins.r8.Tb;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class UmsUpdateHelper {
    public static final UmsUpdateHelper INSTANCE = new UmsUpdateHelper();
    private static final String TAG = "UmsUpdateHelper";

    private UmsUpdateHelper() {
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x00be  */
    /* JADX WARN: Code duplicated, block: B:44:0x013c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0146  */
    /* JADX WARN: Code duplicated, block: B:48:0x0149  */
    /* JADX WARN: Code duplicated, block: B:50:0x0172  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @JvmStatic
    private static final int checkCardGroupIfNeedUpdate(Context context, Context context2) {
        Object objC;
        CardGroupConfigBean cardGroupConfigBean;
        int i;
        String strF;
        Oh oh;
        File file;
        FileReader fileReader;
        CardGroupConfigBean cardGroupConfigBean2;
        boolean zCheckIfNeedRestart;
        int i2;
        Throwable th;
        Object obj;
        String str = AbstractC0422o7.a;
        ILog.DefaultImpls.i$default(Oh.b, PluginFileUtils.TAG, a.C("Start load remote config for ", str, "."), false, null, false, 0, false, null, 252, null);
        Object objC2 = null;
        try {
            InputStream inputStreamOpen = context.getResources().getAssets().open(str);
            try {
                objC = new Tb().c(new InputStreamReader(inputStreamOpen), CardGroupConfigBean.class);
                try {
                    Unit unit = Unit.a;
                    try {
                        AbstractC0423o8.g(inputStreamOpen, null);
                    } catch (Exception e) {
                        e = e;
                        ILog.DefaultImpls.e$default(Oh.b, PluginFileUtils.TAG, a.C("Exception while read config : ", e.getMessage(), "."), false, null, false, 0, false, null, 252, null);
                    }
                } catch (Throwable th2) {
                    obj = objC;
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        try {
                            AbstractC0423o8.g(inputStreamOpen, th);
                            throw th3;
                        } catch (Exception e2) {
                            e = e2;
                            objC = obj;
                            ILog.DefaultImpls.e$default(Oh.b, PluginFileUtils.TAG, a.C("Exception while read config : ", e.getMessage(), "."), false, null, false, 0, false, null, 252, null);
                            cardGroupConfigBean = (CardGroupConfigBean) objC;
                            i = 0;
                            if (cardGroupConfigBean == null) {
                                return 0;
                            }
                            String absolutePath = context2.getFilesDir().getAbsolutePath();
                            String str2 = File.separator;
                            strF = a.f(a.f(absolutePath, str2), "card_group_plugin");
                            String strG = a.g(strF, str2, Constants.PluginFilePath.FILE_CONFIG);
                            oh = Oh.b;
                            ILog.DefaultImpls.i$default(oh, PluginFileUtils.TAG, a.C("Start load local config for ", strG, "."), false, null, false, 0, false, null, 252, null);
                            file = new File(strG);
                            if (file.exists()) {
                                try {
                                    fileReader = new FileReader(file);
                                    try {
                                        objC2 = new Tb().c(fileReader, CardGroupConfigBean.class);
                                        Unit unit2 = Unit.a;
                                        fileReader.close();
                                    } catch (Throwable th4) {
                                        try {
                                            throw th4;
                                        } catch (Throwable th5) {
                                            AbstractC0423o8.g(fileReader, th4);
                                            throw th5;
                                        }
                                    }
                                } catch (Exception e3) {
                                    ILog.DefaultImpls.e$default(Oh.b, PluginFileUtils.TAG, a.C("Exception while read config : ", e3.getMessage(), "."), false, null, false, 0, false, null, 252, null);
                                }
                            } else {
                                ILog.DefaultImpls.w$default(oh, PluginFileUtils.TAG, "File is not exist.", false, null, false, 0, false, null, 252, null);
                            }
                            cardGroupConfigBean2 = (CardGroupConfigBean) objC2;
                            if (PluginFileUtils.checkIfNeedUpdate$default(new PluginUpdateBean(cardGroupConfigBean.getHashCardGroup(), cardGroupConfigBean, cardGroupConfigBean2, strF, "PantanalCardGroupSdk.apk", null, false, null, 224, null), null, null, 0, 14, null)) {
                                zCheckIfNeedRestart = PluginFileUtils.checkIfNeedRestart(cardGroupConfigBean.getRestartVersion(), cardGroupConfigBean2);
                                if (zCheckIfNeedRestart) {
                                    i2 = 2;
                                } else {
                                    i2 = 1;
                                }
                                i = i2;
                                ILog.DefaultImpls.i$default(Oh.b, TAG, "onUmsUpdated,checkCardGroupIfNeedUpdate pluginUpdateState= " + i + ", checkIfNeedRestart= " + zCheckIfNeedRestart, false, null, false, 0, false, null, 252, null);
                            } else {
                                ILog.DefaultImpls.i$default(Oh.b, TAG, "onUmsUpdated,checkCardGroupIfNeedUpdate checkIfNeedUpdate is false", false, null, false, 0, false, null, 252, null);
                            }
                            return i;
                        }
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                obj = null;
            }
        } catch (Exception e4) {
            e = e4;
            objC = null;
        }
        cardGroupConfigBean = (CardGroupConfigBean) objC;
        i = 0;
        if (cardGroupConfigBean == null) {
            return 0;
        }
        String absolutePath2 = context2.getFilesDir().getAbsolutePath();
        String str3 = File.separator;
        strF = a.f(a.f(absolutePath2, str3), "card_group_plugin");
        String strG2 = a.g(strF, str3, Constants.PluginFilePath.FILE_CONFIG);
        oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, PluginFileUtils.TAG, a.C("Start load local config for ", strG2, "."), false, null, false, 0, false, null, 252, null);
        file = new File(strG2);
        if (file.exists()) {
            ILog.DefaultImpls.w$default(oh, PluginFileUtils.TAG, "File is not exist.", false, null, false, 0, false, null, 252, null);
        } else {
            fileReader = new FileReader(file);
            objC2 = new Tb().c(fileReader, CardGroupConfigBean.class);
            Unit unit3 = Unit.a;
            fileReader.close();
        }
        cardGroupConfigBean2 = (CardGroupConfigBean) objC2;
        if (PluginFileUtils.checkIfNeedUpdate$default(new PluginUpdateBean(cardGroupConfigBean.getHashCardGroup(), cardGroupConfigBean, cardGroupConfigBean2, strF, "PantanalCardGroupSdk.apk", null, false, null, 224, null), null, null, 0, 14, null)) {
            zCheckIfNeedRestart = PluginFileUtils.checkIfNeedRestart(cardGroupConfigBean.getRestartVersion(), cardGroupConfigBean2);
            if (zCheckIfNeedRestart) {
                i2 = 2;
            } else {
                i2 = 1;
            }
            i = i2;
            ILog.DefaultImpls.i$default(Oh.b, TAG, "onUmsUpdated,checkCardGroupIfNeedUpdate pluginUpdateState= " + i + ", checkIfNeedRestart= " + zCheckIfNeedRestart, false, null, false, 0, false, null, 252, null);
        } else {
            ILog.DefaultImpls.i$default(Oh.b, TAG, "onUmsUpdated,checkCardGroupIfNeedUpdate checkIfNeedUpdate is false", false, null, false, 0, false, null, 252, null);
        }
        return i;
    }

    @JvmStatic
    public static final void checkPluginIfNeedUpdate(Context umsContext, Context appContext, Function1<? super String, Unit> function1, PluginUpdateCallback pluginUpdateCallback, boolean z) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(umsContext, "umsContext");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        int iCheckSeedlingSdkIfNeedUpdate = checkSeedlingSdkIfNeedUpdate(umsContext, appContext, function1, pluginUpdateCallback, z);
        int iCheckCardGroupIfNeedUpdate = checkCardGroupIfNeedUpdate(umsContext, appContext);
        if (iCheckSeedlingSdkIfNeedUpdate == 0 && iCheckCardGroupIfNeedUpdate == 0) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, "checkPluginIfNeedUpdate,both plugin is not need update", false, null, false, 0, false, null, 252, null);
            i2 = 0;
            i = -1;
        } else {
            i = 1;
            if (iCheckSeedlingSdkIfNeedUpdate == 0 || iCheckCardGroupIfNeedUpdate != 0) {
                i2 = 2;
                if (iCheckSeedlingSdkIfNeedUpdate != 0 || iCheckCardGroupIfNeedUpdate == 0) {
                    ILog.DefaultImpls.i$default(Oh.b, TAG, "checkPluginIfNeedUpdate, both plugins need update.", false, null, false, 0, false, null, 252, null);
                    if (iCheckSeedlingSdkIfNeedUpdate != 2 && iCheckCardGroupIfNeedUpdate != 2) {
                        i2 = 1;
                    }
                    i = 3;
                } else {
                    ILog.DefaultImpls.i$default(Oh.b, TAG, "checkPluginIfNeedUpdate, card group plugin need update", false, null, false, 0, false, null, 252, null);
                    i = 2;
                    i2 = iCheckCardGroupIfNeedUpdate;
                }
            } else {
                ILog.DefaultImpls.i$default(Oh.b, TAG, "checkPluginIfNeedUpdate, seed plugin need update", false, null, false, 0, false, null, 252, null);
                i2 = iCheckSeedlingSdkIfNeedUpdate;
            }
        }
        ILog.DefaultImpls.i$default(Oh.b, TAG, AbstractC0517rj.k(a.n("checkPluginIfNeedUpdate seedPluginUpdateState=", iCheckSeedlingSdkIfNeedUpdate, iCheckCardGroupIfNeedUpdate, ",cardGroupUpdateState=", ", pluginUpdateState="), i2, i, ",pluginType="), false, null, false, 0, false, null, 252, null);
        if (i2 == 0 || pluginUpdateCallback == null) {
            return;
        }
        pluginUpdateCallback.onPluginCheckUpdateResult(i2, i);
    }

    public static /* synthetic */ void checkPluginIfNeedUpdate$default(Context context, Context context2, Function1 function1, PluginUpdateCallback pluginUpdateCallback, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        if ((i & 8) != 0) {
            pluginUpdateCallback = null;
        }
        checkPluginIfNeedUpdate(context, context2, function1, pluginUpdateCallback, z);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @JvmStatic
    private static final int checkSeedlingSdkIfNeedUpdate(Context context, Context context2, Function1<? super String, Unit> function1, PluginUpdateCallback pluginUpdateCallback, boolean z) {
        Object objC;
        SeedlingSdkConfigBean seedlingSdkConfigBean;
        Oh oh;
        File file;
        FileReader fileReader;
        long assetsFileSize;
        Throwable th;
        Object obj;
        String path_remote_config = SeedlingConstants.PluginFilePath.INSTANCE.getPATH_REMOTE_CONFIG();
        ILog.DefaultImpls.i$default(Oh.b, PluginFileUtils.TAG, a.C("Start load remote config for ", path_remote_config, "."), false, null, false, 0, false, null, 252, null);
        Object objC2 = null;
        try {
            InputStream inputStreamOpen = context.getResources().getAssets().open(path_remote_config);
            try {
                objC = new Tb().c(new InputStreamReader(inputStreamOpen), SeedlingSdkConfigBean.class);
                try {
                    Unit unit = Unit.a;
                    try {
                        AbstractC0423o8.g(inputStreamOpen, null);
                    } catch (Exception e) {
                        e = e;
                        ILog.DefaultImpls.e$default(Oh.b, PluginFileUtils.TAG, a.C("Exception while read config : ", e.getMessage(), "."), false, null, false, 0, false, null, 252, null);
                    }
                    seedlingSdkConfigBean = (SeedlingSdkConfigBean) objC;
                    if (seedlingSdkConfigBean == null) {
                        return 0;
                    }
                    String pathLocalConfig = SeedlingConstants.PluginFilePath.getPathLocalConfig(context2);
                    oh = Oh.b;
                    ILog.DefaultImpls.i$default(oh, PluginFileUtils.TAG, a.C("Start load local config for ", pathLocalConfig, "."), false, null, false, 0, false, null, 252, null);
                    file = new File(pathLocalConfig);
                    if (file.exists()) {
                        try {
                            fileReader = new FileReader(file);
                            try {
                                objC2 = new Tb().c(fileReader, SeedlingSdkConfigBean.class);
                                Unit unit2 = Unit.a;
                                fileReader.close();
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    AbstractC0423o8.g(fileReader, th2);
                                    throw th3;
                                }
                            }
                        } catch (Exception e2) {
                            ILog.DefaultImpls.e$default(Oh.b, PluginFileUtils.TAG, a.C("Exception while read config : ", e2.getMessage(), "."), false, null, false, 0, false, null, 252, null);
                        }
                    } else {
                        ILog.DefaultImpls.w$default(oh, PluginFileUtils.TAG, "File is not exist.", false, null, false, 0, false, null, 252, null);
                    }
                    SeedlingSdkConfigBean seedlingSdkConfigBean2 = (SeedlingSdkConfigBean) objC2;
                    UmsUpdateHelper umsUpdateHelper = INSTANCE;
                    SeedlingConstants.PluginFilePath pluginFilePath = SeedlingConstants.PluginFilePath.INSTANCE;
                    assetsFileSize = umsUpdateHelper.getAssetsFileSize(context, pluginFilePath.getPATH_REMOTE_SDK_STANDARD());
                    long assetsFileSize2 = umsUpdateHelper.getAssetsFileSize(context, pluginFilePath.getPATH_REMOTE_SO_STANDARD());
                    if (assetsFileSize >= 0 || assetsFileSize2 < 0) {
                        ILog.DefaultImpls.i$default(Oh.b, TAG, "onUmsUpdated. soSize or sdkSize is -1", false, null, false, 0, false, null, 252, null);
                        return 0;
                    }
                    if (!PluginFileUtils.checkIfNeedUpdate$default(new PluginUpdateBean(gainHashConfig(seedlingSdkConfigBean, z), seedlingSdkConfigBean, seedlingSdkConfigBean2, SeedlingConstants.PluginFilePath.getPathFolderSdk(context2), SeedlingConstants.PluginFilePath.FILE_PLUGIN, SeedlingConstants.PluginFilePath.getPathFolderSo(context2), false, null, 192, null), function1, null, 0, 12, null)) {
                        ILog.DefaultImpls.i$default(Oh.b, TAG, "onUmsUpdated. checkSeedlingSdkIfNeedUpdate, checkIfNeedUpdate is false", false, null, false, 0, false, null, 252, null);
                        return 0;
                    }
                    boolean zCheckIfNeedRestart = PluginFileUtils.checkIfNeedRestart(seedlingSdkConfigBean.getRestartVersion(), seedlingSdkConfigBean2);
                    int i = zCheckIfNeedRestart ? 2 : 1;
                    ILog.DefaultImpls.i$default(Oh.b, TAG, "onUmsUpdated. sdkAvailable = " + assetsFileSize + ", soAvailable = " + assetsFileSize2 + ", pluginUpdateState = " + i + ", checkIfNeedRestart= " + zCheckIfNeedRestart, false, null, false, 0, false, null, 252, null);
                    if (seedlingSdkConfigBean2 != null && pluginUpdateCallback != null) {
                        pluginUpdateCallback.onPluginCheckUpdateResult(i, seedlingSdkConfigBean.getVersion(), seedlingSdkConfigBean2.getVersion(), assetsFileSize + assetsFileSize2);
                    }
                    return i;
                } catch (Throwable th4) {
                    obj = objC;
                    th = th4;
                    try {
                        throw th;
                    } catch (Throwable th5) {
                        try {
                            AbstractC0423o8.g(inputStreamOpen, th);
                            throw th5;
                        } catch (Exception e3) {
                            e = e3;
                            objC = obj;
                            ILog.DefaultImpls.e$default(Oh.b, PluginFileUtils.TAG, a.C("Exception while read config : ", e.getMessage(), "."), false, null, false, 0, false, null, 252, null);
                            seedlingSdkConfigBean = (SeedlingSdkConfigBean) objC;
                            if (seedlingSdkConfigBean == null) {
                                return 0;
                            }
                            String pathLocalConfig2 = SeedlingConstants.PluginFilePath.getPathLocalConfig(context2);
                            oh = Oh.b;
                            ILog.DefaultImpls.i$default(oh, PluginFileUtils.TAG, a.C("Start load local config for ", pathLocalConfig2, "."), false, null, false, 0, false, null, 252, null);
                            file = new File(pathLocalConfig2);
                            if (file.exists()) {
                                ILog.DefaultImpls.w$default(oh, PluginFileUtils.TAG, "File is not exist.", false, null, false, 0, false, null, 252, null);
                            } else {
                                fileReader = new FileReader(file);
                                objC2 = new Tb().c(fileReader, SeedlingSdkConfigBean.class);
                                Unit unit3 = Unit.a;
                                fileReader.close();
                            }
                            SeedlingSdkConfigBean seedlingSdkConfigBean3 = (SeedlingSdkConfigBean) objC2;
                            UmsUpdateHelper umsUpdateHelper2 = INSTANCE;
                            SeedlingConstants.PluginFilePath pluginFilePath2 = SeedlingConstants.PluginFilePath.INSTANCE;
                            assetsFileSize = umsUpdateHelper2.getAssetsFileSize(context, pluginFilePath2.getPATH_REMOTE_SDK_STANDARD());
                            long assetsFileSize3 = umsUpdateHelper2.getAssetsFileSize(context, pluginFilePath2.getPATH_REMOTE_SO_STANDARD());
                            if (assetsFileSize >= 0) {
                            }
                            ILog.DefaultImpls.i$default(Oh.b, TAG, "onUmsUpdated. soSize or sdkSize is -1", false, null, false, 0, false, null, 252, null);
                            return 0;
                        }
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                obj = null;
            }
        } catch (Exception e4) {
            e = e4;
            objC = null;
        }
    }

    public static /* synthetic */ int checkSeedlingSdkIfNeedUpdate$default(Context context, Context context2, Function1 function1, PluginUpdateCallback pluginUpdateCallback, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        if ((i & 8) != 0) {
            pluginUpdateCallback = null;
        }
        return checkSeedlingSdkIfNeedUpdate(context, context2, function1, pluginUpdateCallback, z);
    }

    @JvmStatic
    private static final HashEntity gainHashConfig(SeedlingSdkConfigBean seedlingSdkConfigBean, boolean z) {
        HashEntity hashLite = seedlingSdkConfigBean.getHashLite();
        String hash = hashLite != null ? hashLite.getHash() : null;
        HashEntity hashStandard = seedlingSdkConfigBean.getHashStandard();
        boolean zIsSameHash = PluginFileUtils.isSameHash(hash, hashStandard != null ? hashStandard.getHash() : null);
        ILog.DefaultImpls.i$default(Oh.b, TAG, "start gain hash config isEngineLite= " + z + ", isSameHash=" + zIsSameHash + ".", false, null, false, 0, false, null, 252, null);
        if (!zIsSameHash && z) {
            return seedlingSdkConfigBean.getHashLite();
        }
        return seedlingSdkConfigBean.getHashStandard();
    }

    private final long getAssetsFileSize(Context context, String str) {
        try {
            return context.getResources().getAssets().open(str).available();
        } catch (IOException e) {
            ILog.DefaultImpls.e$default(Oh.b, TAG, a.B("getAssetsFileSize fail: ", e.getMessage()), false, null, false, 0, false, null, 252, null);
            return -1L;
        }
    }
}
