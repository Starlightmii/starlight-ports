package com.oplus.pantanal.plugin;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.heytap.log.a;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.pantanal.plugin.bean.ConfigBean;
import com.oplus.pantanal.plugin.bean.HashEntity;
import com.oplus.pantanal.plugin.bean.PluginUpdateBean;
import com.oplus.pantanal.plugin.bean.SoHashEntity;
import com.oplus.systemui.plugins.r8.AbstractC0264ih;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.C0349li;
import com.oplus.systemui.plugins.r8.Ga;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.Oh;
import com.oplus.systemui.plugins.r8.Tb;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class PluginFileUtils {
    public static final PluginFileUtils INSTANCE = new PluginFileUtils();
    public static final String TAG = "PluginFileUtils";

    private PluginFileUtils() {
    }

    @JvmStatic
    public static final Pair<Boolean, Boolean> checkFileIntegrity(HashEntity hashEntity, String parent, String child, String soFile) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(soFile, "soFile");
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, "Start checkFileIntegrity", false, null, false, 0, false, null, 252, null);
        if (hashEntity == null) {
            ILog.DefaultImpls.e$default(oh, TAG, "checkFileIntegrity hashEntity null", false, null, false, 0, false, null, 252, null);
            Boolean bool = Boolean.FALSE;
            return new Pair<>(bool, bool);
        }
        boolean zVerify = verify(hashEntity.getHash(), new File(parent, child));
        boolean zCheckSoFileIntegrity = checkSoFileIntegrity(hashEntity, soFile);
        ILog.DefaultImpls.i$default(oh, TAG, "checkFileIntegrity,apkFileIntegrity:" + zVerify + ",soFileIntegrity:" + zCheckSoFileIntegrity, false, null, false, 0, false, null, 252, null);
        return new Pair<>(Boolean.valueOf(zVerify), Boolean.valueOf(zCheckSoFileIntegrity));
    }

    public static /* synthetic */ Pair checkFileIntegrity$default(HashEntity hashEntity, String str, String str2, String str3, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = "";
        }
        return checkFileIntegrity(hashEntity, str, str2, str3);
    }

    @JvmStatic
    public static final boolean checkIfNeedRestart(Long l, ConfigBean configBean) {
        ILog.DefaultImpls.i$default(Oh.b, TAG, "checkIfNeedRestart,remoteRestartVersion= " + l + ", localRestartVersion= " + (configBean != null ? configBean.getRestartVersion() : null), false, null, false, 0, false, null, 252, null);
        if (l == null || l.longValue() == 0 || configBean == null) {
            return false;
        }
        Long restartVersion = configBean.getRestartVersion();
        if (restartVersion == null) {
            return l.longValue() > 0;
        }
        return l.longValue() > restartVersion.longValue();
    }

    @JvmStatic
    public static final boolean checkIfNeedUpdate(PluginUpdateBean pluginUpdateBean, Function1<? super String, Unit> function1, Context context, int i) {
        Intrinsics.checkNotNullParameter(pluginUpdateBean, "pluginUpdateBean");
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, "Start check update,entranceType = " + i + ",pluginUpdateBean = " + pluginUpdateBean + ",", false, null, false, 0, false, null, 252, null);
        if (pluginUpdateBean.getRemoteConfig() == null) {
            ILog.DefaultImpls.w$default(oh, TAG, "remoteConfig config is null.", false, null, false, 0, false, null, 252, null);
            return false;
        }
        if (pluginUpdateBean.getLocalConfig() == null) {
            ILog.DefaultImpls.w$default(oh, TAG, "Local config is null.", false, null, false, 0, false, null, 252, null);
            return true;
        }
        int version = pluginUpdateBean.getLocalConfig().getVersion();
        int version2 = pluginUpdateBean.getRemoteConfig().getVersion();
        boolean checkForceCopySwitch = pluginUpdateBean.getCheckForceCopySwitch();
        StringBuilder sbN = a.n("checkIfUpdate, Local version = ", version, version2, " , Remote version is ", ",checkForceCopySwitch = ");
        sbN.append(checkForceCopySwitch);
        ILog.DefaultImpls.i$default(oh, TAG, sbN.toString(), false, null, false, 0, false, null, 252, null);
        if (pluginUpdateBean.getCheckForceCopySwitch() && queryForceCopySwitchStatus(context, i)) {
            ILog.DefaultImpls.i$default(oh, TAG, "checkIfNeedUpdate return true,because force copy plugin is on.", false, null, false, 0, false, null, 252, null);
            return true;
        }
        if (pluginUpdateBean.getLocalConfig().getVersion() < pluginUpdateBean.getRemoteConfig().getVersion()) {
            return true;
        }
        if (pluginUpdateBean.getLocalConfig().getVersion() == pluginUpdateBean.getRemoteConfig().getVersion()) {
            return checkWhenVersionEqual(pluginUpdateBean, function1);
        }
        if (function1 != null) {
            function1.invoke("the plugin version of the entrance is greater than ums");
        }
        return false;
    }

    public static /* synthetic */ boolean checkIfNeedUpdate$default(PluginUpdateBean pluginUpdateBean, Function1 function1, Context context, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function1 = null;
        }
        if ((i2 & 4) != 0) {
            context = null;
        }
        if ((i2 & 8) != 0) {
            i = -1;
        }
        return checkIfNeedUpdate(pluginUpdateBean, function1, context, i);
    }

    @JvmStatic
    private static final boolean checkSoFileIntegrity(HashEntity hashEntity, String str) {
        List<SoHashEntity> soHash = hashEntity.getSoHash();
        if (soHash == null) {
            return true;
        }
        for (SoHashEntity soHashEntity : soHash) {
            if (!verify(soHashEntity.getHash(), new File(a.g(str, File.separator, soHashEntity.getSoName())))) {
                ILog.DefaultImpls.e$default(Oh.b, TAG, a.C("checkFileIntegrity ", soHashEntity.getSoName(), " fail"), false, null, false, 0, false, null, 252, null);
                return false;
            }
        }
        return true;
    }

    @JvmStatic
    private static final boolean checkWhenVersionEqual(PluginUpdateBean pluginUpdateBean, Function1<? super String, Unit> function1) {
        Pair<Boolean, Boolean> pairCheckFileIntegrity = checkFileIntegrity(pluginUpdateBean.getHashEntity(), pluginUpdateBean.getParent(), pluginUpdateBean.getChild(), pluginUpdateBean.getSoFile());
        boolean zBooleanValue = ((Boolean) pairCheckFileIntegrity.c()).booleanValue();
        boolean z = !zBooleanValue;
        boolean zBooleanValue2 = ((Boolean) pairCheckFileIntegrity.d()).booleanValue();
        boolean z2 = !zBooleanValue2;
        ILog.DefaultImpls.i$default(Oh.b, TAG, "checkWhenVersionEqual,localConfig.version == remoteConfig.version,isApkFileDamage = " + z + ",isSoFileDamage = " + z2, false, null, false, 0, false, null, 252, null);
        if (!zBooleanValue || !zBooleanValue2) {
            String str = "plugin file damage. isApkFileDamage:" + z + " isSoFileDamage:" + z2;
            if (function1 != null) {
                function1.invoke(str);
            }
        }
        return (zBooleanValue && zBooleanValue2) ? false : true;
    }

    public static /* synthetic */ boolean checkWhenVersionEqual$default(PluginUpdateBean pluginUpdateBean, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        return checkWhenVersionEqual(pluginUpdateBean, function1);
    }

    @JvmStatic
    public static final List<Pair<String, Integer>> choiceMaxVersion(PluginUpdateBean pluginUpdateBean, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(pluginUpdateBean, "pluginUpdateBean");
        ConfigBean localConfig = pluginUpdateBean.getLocalConfig();
        Integer numValueOf = localConfig != null ? Integer.valueOf(localConfig.getVersion()) : null;
        ConfigBean remoteConfig = pluginUpdateBean.getRemoteConfig();
        Integer numValueOf2 = remoteConfig != null ? Integer.valueOf(remoteConfig.getVersion()) : null;
        ConfigBean builtInConfig = pluginUpdateBean.getBuiltInConfig();
        String str = "checkIfUpdate, Local version = " + numValueOf + " , Remote version is " + numValueOf2 + " , built-in version is " + (builtInConfig != null ? Integer.valueOf(builtInConfig.getVersion()) : null);
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, str, false, null, false, 0, false, null, 252, null);
        ArrayList arrayList = new ArrayList();
        if (pluginUpdateBean.getLocalConfig() != null) {
            arrayList.add(new Pair(Constants.PluginType.LOCAL_PLUGIN_VERSION, Integer.valueOf(pluginUpdateBean.getLocalConfig().getVersion())));
        }
        if (pluginUpdateBean.getRemoteConfig() != null) {
            arrayList.add(new Pair(Constants.PluginType.REMOTE_PLUGIN_VERSION, Integer.valueOf(pluginUpdateBean.getRemoteConfig().getVersion())));
        }
        if (pluginUpdateBean.getBuiltInConfig() != null) {
            arrayList.add(new Pair(Constants.PluginType.BUILT_IN_PLUGIN_VERSION, Integer.valueOf(pluginUpdateBean.getBuiltInConfig().getVersion())));
        }
        if (arrayList.size() >= 2) {
            I6.X(arrayList, new C0349li(new Function2<Pair<? extends String, ? extends Integer>, Pair<? extends String, ? extends Integer>, Integer>() { // from class: com.oplus.pantanal.plugin.PluginFileUtils.choiceMaxVersion.1
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final Integer invoke2(Pair<String, Integer> pair, Pair<String, Integer> pair2) {
                    return Integer.valueOf(Intrinsics.compare(((Number) pair2.d()).intValue(), ((Number) pair.d()).intValue()));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Pair<? extends String, ? extends Integer> pair, Pair<? extends String, ? extends Integer> pair2) {
                    return invoke2((Pair<String, Integer>) pair, (Pair<String, Integer>) pair2);
                }
            }, 0));
            if (((Number) ((Pair) arrayList.get(0)).d()).intValue() == ((Number) ((Pair) arrayList.get(1)).d()).intValue() && Intrinsics.areEqual(((Pair) arrayList.get(0)).c(), Constants.PluginType.LOCAL_PLUGIN_VERSION) && checkWhenVersionEqual(pluginUpdateBean, function1)) {
                arrayList.remove(0);
            }
        }
        ILog.DefaultImpls.i$default(oh, TAG, "versionList = " + arrayList, false, null, false, 0, false, null, 252, null);
        return arrayList;
    }

    public static /* synthetic */ List choiceMaxVersion$default(PluginUpdateBean pluginUpdateBean, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        return choiceMaxVersion(pluginUpdateBean, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int choiceMaxVersion$lambda$0(Function2 tmp0, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return ((Number) tmp0.invoke(obj, obj2)).intValue();
    }

    @JvmStatic
    public static final void copyConfigFile(Context context, String pluginFilePath, String fileName) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pluginFilePath, "pluginFilePath");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, "Start copy plugin files.", false, null, false, 0, false, null, 252, null);
        File file = new File(pluginFilePath);
        if (file.exists()) {
            file.delete();
        }
        file.createNewFile();
        InputStream inputStream = context.getResources().getAssets().open(fileName);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                Intrinsics.checkNotNullExpressionValue(inputStream, "inputStream");
                AbstractC0324kl.o(inputStream, fileOutputStream);
                ILog.DefaultImpls.i$default(oh, TAG, "Success copy config file.", false, null, false, 0, false, null, 252, null);
                Unit unit = Unit.a;
                fileOutputStream.close();
                inputStream.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC0423o8.g(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                AbstractC0423o8.g(inputStream, th3);
                throw th4;
            }
        }
    }

    @JvmStatic
    public static final int copyPluginFiles(Context context, HashEntity hashEntity, String remotePlugin, String parent, String child) throws IOException {
        FileOutputStream fileOutputStream;
        Throwable th;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(remotePlugin, "remotePlugin");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, a.B("Start copy plugin files.remotePlugin=", remotePlugin), false, null, false, 0, false, null, 252, null);
        File file = new File(parent, child);
        if (file.exists()) {
            file.delete();
        }
        file.createNewFile();
        InputStream inputStream = context.getResources().getAssets().open(remotePlugin);
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                if (AbstractC0264ih.a(true)) {
                    try {
                        file.setReadOnly();
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = fileOutputStream2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            AbstractC0423o8.g(fileOutputStream, th);
                            throw th3;
                        }
                    }
                }
                Intrinsics.checkNotNullExpressionValue(inputStream, "inputStream");
                AbstractC0324kl.o(inputStream, fileOutputStream2);
                try {
                    fileOutputStream = fileOutputStream2;
                    try {
                        ILog.DefaultImpls.i$default(oh, TAG, "Success copy " + remotePlugin + ".", false, null, false, 0, false, null, 252, null);
                        Unit unit = Unit.a;
                        fileOutputStream.close();
                        inputStream.close();
                        if (verify(hashEntity != null ? hashEntity.getHash() : null, file)) {
                            return 1012;
                        }
                        ILog.DefaultImpls.e$default(oh, TAG, a.B("copyPluginFiles error, because verify failed for ", child), false, null, false, 0, false, null, 252, null);
                        return 1001;
                    } catch (Throwable th4) {
                        th = th4;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    fileOutputStream = fileOutputStream2;
                }
            } catch (Throwable th6) {
                th = th6;
                fileOutputStream = fileOutputStream2;
            }
        } catch (Throwable th7) {
            try {
                throw th7;
            } catch (Throwable th8) {
                AbstractC0423o8.g(inputStream, th7);
                throw th8;
            }
        }
    }

    @JvmStatic
    public static final int copySoFiles(Context context, HashEntity hashEntity, String path, String remoteSoPath, PluginUpdateBean pluginUpdateBean, int i, boolean z) throws IOException {
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(remoteSoPath, "remoteSoPath");
        Intrinsics.checkNotNullParameter(pluginUpdateBean, "pluginUpdateBean");
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, "Start copy so files,isEngineLite=" + z + ", remoteSoPath=" + remoteSoPath, false, null, false, 0, false, null, 252, null);
        if (z) {
            ILog.DefaultImpls.w$default(oh, TAG, "lite engines do not need to copy So!", false, null, false, 0, false, null, 252, null);
            return 1012;
        }
        String[] list = context.getResources().getAssets().list(remoteSoPath);
        if (list == null || list.length == 0) {
            ILog.DefaultImpls.w$default(oh, TAG, "Abandon copy so via list is empty.", false, null, false, 0, false, null, 252, null);
            return 1012;
        }
        createNewFolder(path);
        Iterator it = ArrayIteratorKt.iterator(list);
        while (it.hasNext()) {
            String str = (String) it.next();
            Oh oh2 = Oh.b;
            ILog.DefaultImpls.i$default(oh2, TAG, a.B("Start copy ", str), false, null, false, 0, false, null, 252, null);
            String str2 = File.separator;
            File file = new File(a.g(path, str2, str));
            if (file.exists()) {
                file.delete();
            }
            file.createNewFile();
            InputStream inputStream2 = context.getResources().getAssets().open(remoteSoPath + str2 + str);
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    Intrinsics.checkNotNullExpressionValue(inputStream2, "inputStream");
                    AbstractC0324kl.o(inputStream2, fileOutputStream2);
                    try {
                        inputStream = inputStream2;
                        fileOutputStream = fileOutputStream2;
                        try {
                            ILog.DefaultImpls.i$default(oh2, TAG, "Success copy " + str + ".", false, null, false, 0, false, null, 252, null);
                            Unit unit = Unit.a;
                            try {
                                fileOutputStream.close();
                                inputStream.close();
                                if (!verifySo(hashEntity, file, pluginUpdateBean, i)) {
                                    ILog.DefaultImpls.e$default(oh2, TAG, a.C("copySoFiles error, because verify failed for ", file.getName(), "."), false, null, false, 0, false, null, 252, null);
                                    return 1001;
                                }
                            } catch (Throwable th) {
                                th = th;
                                Throwable th2 = th;
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    AbstractC0423o8.g(inputStream, th2);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            Throwable th5 = th;
                            try {
                                throw th5;
                            } catch (Throwable th6) {
                                AbstractC0423o8.g(fileOutputStream, th5);
                                throw th6;
                            }
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        fileOutputStream = fileOutputStream2;
                        inputStream = inputStream2;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    inputStream = inputStream2;
                    fileOutputStream = fileOutputStream2;
                }
            } catch (Throwable th9) {
                th = th9;
                inputStream = inputStream2;
            }
        }
        return 1012;
    }

    public static /* synthetic */ int copySoFiles$default(Context context, HashEntity hashEntity, String str, String str2, PluginUpdateBean pluginUpdateBean, int i, boolean z, int i2, Object obj) {
        if ((i2 & 64) != 0) {
            z = false;
        }
        return copySoFiles(context, hashEntity, str, str2, pluginUpdateBean, i, z);
    }

    @JvmStatic
    public static final void createNewFolder(String folderName) {
        Intrinsics.checkNotNullParameter(folderName, "folderName");
        ILog.DefaultImpls.i$default(Oh.b, TAG, a.C("Start create new folder : ", folderName, "."), false, null, false, 0, false, null, 252, null);
        File file = new File(folderName);
        if (file.exists()) {
            Ga.U(file);
        }
        file.mkdir();
    }

    @JvmStatic
    public static final void deleteInvalidCacheFiles(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        File file = new File(path);
        if (!file.exists()) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, "deleteInvalidCacheFiles,cache folder is not exists,no need to delete!", false, null, false, 0, false, null, 252, null);
            return;
        }
        boolean zU = Ga.U(file);
        ILog.DefaultImpls.i$default(Oh.b, TAG, "deleteInvalidCacheFiles,Start delete cache folder,Delete result is " + zU + ".", false, null, false, 0, false, null, 252, null);
    }

    @JvmStatic
    public static final void deleteInvalidFiles(String cachePath, String resultPath) {
        Intrinsics.checkNotNullParameter(cachePath, "cachePath");
        Intrinsics.checkNotNullParameter(resultPath, "resultPath");
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, "deleteInvalidFiles,start delete invalid files.", false, null, false, 0, false, null, 252, null);
        File file = new File(cachePath);
        if (file.exists()) {
            File file2 = new File(resultPath);
            if (file2.exists()) {
                ILog.DefaultImpls.i$default(oh, TAG, "Start delete old folder.", false, null, false, 0, false, null, 252, null);
                ILog.DefaultImpls.i$default(oh, TAG, "Delete result is " + Ga.U(file2) + ".", false, null, false, 0, false, null, 252, null);
            }
            ILog.DefaultImpls.i$default(oh, TAG, "Rename result is " + file.renameTo(file2) + ".", false, null, false, 0, false, null, 252, null);
        }
    }

    @JvmStatic
    public static final boolean isSameHash(String str, String str2) {
        if (str == null) {
            return true;
        }
        return Intrinsics.areEqual(str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v6, types: [T, java.lang.Object] */
    @JvmStatic
    public static final /* synthetic */ <T> T loadBuiltInConfig(Context context, String path) {
        Exception exc;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
        Oh oh = Oh.b;
        String strC = a.C("Start built in config for ", path, ".");
        ?? r3 = TAG;
        ILog.DefaultImpls.i$default(oh, TAG, strC, false, null, false, 0, false, null, 252, null);
        T t = null;
        try {
            InputStream inputStreamOpen = context.getResources().getAssets().open(path);
            try {
                try {
                    Tb tb = new Tb();
                    InputStreamReader inputStreamReader = new InputStreamReader(inputStreamOpen);
                    Intrinsics.reifiedOperationMarker(4, "T");
                    r3 = (T) tb.c(inputStreamReader, Object.class);
                    try {
                        Unit unit = Unit.a;
                        InlineMarker.finallyStart(1);
                        AbstractC0423o8.g(inputStreamOpen, null);
                        InlineMarker.finallyEnd(1);
                        return r3;
                    } catch (Throwable th) {
                        th = th;
                        Throwable th2 = th;
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            InlineMarker.finallyStart(1);
                            AbstractC0423o8.g(inputStreamOpen, th2);
                            InlineMarker.finallyEnd(1);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    r3 = (T) null;
                }
            } catch (Exception e) {
                exc = e;
                t = (T) r3;
                ILog.DefaultImpls.e$default(Oh.b, TAG, a.C("Exception while read config : ", exc.getMessage(), "."), false, null, false, 0, false, null, 252, null);
                return t;
            }
        } catch (Exception e2) {
            exc = e2;
        }
    }

    @JvmStatic
    public static final <T> T loadLocalConfig(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, a.C("Start load local config for ", path, "."), false, null, false, 0, false, null, 252, null);
        File file = new File(path);
        T t = null;
        if (!file.exists()) {
            ILog.DefaultImpls.w$default(oh, TAG, "File is not exist.", false, null, false, 0, false, null, 252, null);
            return null;
        }
        try {
            FileReader fileReader = new FileReader(file);
            try {
                Tb tb = new Tb();
                Intrinsics.reifiedOperationMarker(4, "T");
                t = (T) tb.c(fileReader, Object.class);
                Unit unit = Unit.a;
                InlineMarker.finallyStart(1);
                fileReader.close();
                InlineMarker.finallyEnd(1);
                return t;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    InlineMarker.finallyStart(1);
                    AbstractC0423o8.g(fileReader, th);
                    InlineMarker.finallyEnd(1);
                    throw th2;
                }
            }
        } catch (Exception e) {
            ILog.DefaultImpls.e$default(Oh.b, TAG, a.C("Exception while read config : ", e.getMessage(), "."), false, null, false, 0, false, null, 252, null);
            return t;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v6, types: [T, java.lang.Object] */
    @JvmStatic
    public static final /* synthetic */ <T> T loadRemoteConfig(Context context, String path) {
        Exception exc;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
        Oh oh = Oh.b;
        String strC = a.C("Start load remote config for ", path, ".");
        ?? r3 = TAG;
        ILog.DefaultImpls.i$default(oh, TAG, strC, false, null, false, 0, false, null, 252, null);
        T t = null;
        try {
            InputStream inputStreamOpen = context.getResources().getAssets().open(path);
            try {
                try {
                    Tb tb = new Tb();
                    InputStreamReader inputStreamReader = new InputStreamReader(inputStreamOpen);
                    Intrinsics.reifiedOperationMarker(4, "T");
                    r3 = (T) tb.c(inputStreamReader, Object.class);
                    try {
                        Unit unit = Unit.a;
                        InlineMarker.finallyStart(1);
                        AbstractC0423o8.g(inputStreamOpen, null);
                        InlineMarker.finallyEnd(1);
                        return r3;
                    } catch (Throwable th) {
                        th = th;
                        Throwable th2 = th;
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            InlineMarker.finallyStart(1);
                            AbstractC0423o8.g(inputStreamOpen, th2);
                            InlineMarker.finallyEnd(1);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    r3 = (T) null;
                }
            } catch (Exception e) {
                exc = e;
                t = (T) r3;
                ILog.DefaultImpls.e$default(Oh.b, TAG, a.C("Exception while read config : ", exc.getMessage(), "."), false, null, false, 0, false, null, 252, null);
                return t;
            }
        } catch (Exception e2) {
            exc = e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006b  */
    /* JADX WARN: Instruction removed from duplicated block: B:27:0x006b, please report this as an issue */
    @JvmStatic
    private static final boolean queryForceCopySwitchStatus(Context context, int i) {
        Throwable thA;
        ContentResolver contentResolver;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        try {
            Uri uri = Uri.parse("content://com.oplus.seedlingsdk.developer/query_force_copy_switch");
            if (context != null && (contentResolver = context.getContentResolver()) != null && (contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri)) != null) {
                try {
                    Bundle bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call("query_force_copy_switch", String.valueOf(i), null);
                    if (bundleCall != null) {
                        String string = bundleCall.getString(PluginFileUtilsKt.KEY_FORCE_COPY_STATUS);
                        ILog.DefaultImpls.i$default(Oh.b, TAG, "queryForceCopySwitchStatus result = " + string, false, null, false, 0, false, null, 252, null);
                        boolean zAreEqual = Intrinsics.areEqual(string, PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON);
                        AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient, null);
                        return zAreEqual;
                    }
                    AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient, th);
                        throw th2;
                    }
                }
                thA = Result.a(b.a(th));
                if (thA != null) {
                    ILog.DefaultImpls.i$default(Oh.b, TAG, "queryForceCopySwitchStatus onFailure,msg = " + thA, false, null, false, 0, false, null, 252, null);
                }
                return false;
            }
            return false;
        } catch (Throwable th3) {
            thA = Result.a(b.a(th3));
            if (thA != null) {
                ILog.DefaultImpls.i$default(Oh.b, TAG, "queryForceCopySwitchStatus onFailure,msg = " + thA, false, null, false, 0, false, null, 252, null);
            }
            return false;
        }
    }

    @JvmStatic
    public static final boolean verify(String str, File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, a.C("Start verify ", file.getName(), "."), false, null, false, 0, false, null, 252, null);
        if (str == null) {
            ILog.DefaultImpls.e$default(oh, TAG, "original hash is null.", false, null, false, 0, false, null, 252, null);
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strSha256 = DigestUtils.sha256(file);
        ILog.DefaultImpls.i$default(oh, TAG, a.h("verify: hash:", strSha256, ", originalHash:", str), false, null, false, 0, false, null, 252, null);
        boolean zAreEqual = Intrinsics.areEqual(strSha256, str);
        ILog.DefaultImpls.i$default(oh, TAG, "Verify result is " + zAreEqual + ",cost time:" + (System.currentTimeMillis() - jCurrentTimeMillis), false, null, false, 0, false, null, 252, null);
        return zAreEqual;
    }

    @JvmStatic
    public static final boolean verifySo(HashEntity hashEntity, File file, PluginUpdateBean pluginUpdateBean, int i) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(pluginUpdateBean, "pluginUpdateBean");
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, a.B("Start verify so for ", file.getName()), false, null, false, 0, false, null, 252, null);
        List<SoHashEntity> soHash = hashEntity != null ? hashEntity.getSoHash() : null;
        if (soHash == null || soHash.isEmpty()) {
            ILog.DefaultImpls.e$default(oh, TAG, "Original so hash list is empty.", false, null, false, 0, false, null, 252, null);
            return false;
        }
        for (SoHashEntity soHashEntity : soHash) {
            if (Intrinsics.areEqual(soHashEntity.getSoName(), file.getName())) {
                if (verifySoHash(soHashEntity, pluginUpdateBean, i)) {
                    return verify(soHashEntity.getHash(), file);
                }
                ILog.DefaultImpls.i$default(Oh.b, TAG, "verify so hash failed, do not update.", false, null, false, 0, false, null, 252, null);
                return false;
            }
        }
        return false;
    }

    @JvmStatic
    private static final boolean verifySoHash(SoHashEntity soHashEntity, PluginUpdateBean pluginUpdateBean, int i) {
        if (pluginUpdateBean.getRemoteConfig() == null) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, "verifySoHash, remoteConfig is null", false, null, false, 0, false, null, 252, null);
            return false;
        }
        if (pluginUpdateBean.getRemoteConfig().getVersion() < i) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, "verifySoHash, not needn't verify so hash.", false, null, false, 0, false, null, 252, null);
            return true;
        }
        String oaepHash = soHashEntity.getOaepHash();
        boolean z = oaepHash != null && oaepHash.length() > 0;
        String oaepHash2 = z ? soHashEntity.getOaepHash() : soHashEntity.getEncryptedHash();
        if (oaepHash2 == null || oaepHash2.length() == 0) {
            ILog.DefaultImpls.e$default(Oh.b, TAG, "verifySoHash, remote encryptedHash is empty, verify so failed!", false, null, false, 0, false, null, 252, null);
            return false;
        }
        if (Intrinsics.areEqual(soHashEntity.getHash(), DigestUtils.decryptData(oaepHash2, z))) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, "verifySoHash, success!", false, null, false, 0, false, null, 252, null);
            return true;
        }
        ILog.DefaultImpls.i$default(Oh.b, TAG, "verifySoHash, failed!", false, null, false, 0, false, null, 252, null);
        return false;
    }
}
