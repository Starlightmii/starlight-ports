package com.oplus.systemui.plugins.r8;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.xi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0684xi {
    public static final String a;
    public static final HashMap b;
    public static final HashMap c;
    public static final HashMap d;

    static {
        StringBuilder sb = new StringBuilder();
        String str = File.separator;
        sb.append(str);
        sb.append("store");
        sb.append((Object) str);
        a = Intrinsics.stringPlus(com.pantanal.server.content.sdk.a.c.h().getFilesDir().toString(), sb.toString());
        b = kotlin.collections.a.G(new Pair("53687756602", "OS_version_introduce_release.upk"), new Pair("53687106002", "WeatherSeedling-release.upk"));
        c = kotlin.collections.a.G(new Pair("53687756602", "upk/OsRecommendCard.upk"), new Pair("53687106002", "WeatherSeedling.upk"));
        d = kotlin.collections.a.G(new Pair("53687756602", "com.coloros.operationManual"), new Pair("53687106002", "com.coloros.weather2"));
    }

    public static File a(Context context, String serviceID) {
        Context contextCreatePackageContext;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(serviceID, "serviceID");
        Ze.a("PresetCardHelper", Intrinsics.stringPlus("copyUPKFromHost: Start processing serviceID: ", serviceID));
        HashMap map = d;
        String str = (String) map.get(serviceID);
        if (str == null || str.length() == 0) {
            Ze.c("PresetCardHelper", "copyUPKFromHost: No host package mapping found for serviceID: " + serviceID + " -->return null");
            return null;
        }
        try {
            String str2 = (String) AbstractC0510rc.g(context, str, "");
            String strD = d(str);
            Ze.a("PresetCardHelper", "copyUPKFromHost: Version check [Cached:" + ((Object) str2) + " vs Installed:" + strD + ']');
            boolean z = str2 == null || StringsKt.isBlank(str2) || StringsKt.isBlank(strD) || !Intrinsics.areEqual(strD, str2);
            if (Intrinsics.areEqual(str, context.getPackageName())) {
                contextCreatePackageContext = context;
            } else {
                contextCreatePackageContext = context.createPackageContext(str, 2);
                Intrinsics.checkNotNullExpressionValue(contextCreatePackageContext, "{\n                    co…CURITY)\n                }");
            }
            File fileB = b(contextCreatePackageContext, serviceID, z);
            if (fileB != null) {
                Ze.e("PresetCardHelper", Intrinsics.stringPlus("copyUPKFromHost: upk copy success, file absolutePath: ", fileB.getAbsolutePath()));
                Object obj = map.get(serviceID);
                Intrinsics.checkNotNull(obj);
                Intrinsics.checkNotNullExpressionValue(obj, "PRESET_SERVICE_ID_TO_HOST[serviceID]!!");
                AbstractC0510rc.x(context, (String) obj, strD, 24);
                return fileB;
            }
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("copyUPKFromHost: Error - ");
            String message = e.getMessage();
            if (message == null) {
                message = "unknown error";
            }
            sb.append(message);
            sb.append(" -->return null");
            Ze.c("PresetCardHelper", sb.toString());
        }
        return null;
    }

    public static File b(Context context, String str, boolean z) {
        Ze.e("PresetCardHelper", "copyUPKFromHostInner:forceUpdate=" + z + " serviceId=" + str);
        String str2 = (String) c.get(str);
        if (str2 == null || str2.length() == 0) {
            Ze.c("PresetCardHelper", "copyUPKFromHostInner: No UPK path mapping found for serviceID: " + str + " -->return null");
            return null;
        }
        String str3 = (String) b.get(str);
        if (str3 == null || str3.length() == 0) {
            Ze.c("PresetCardHelper", Intrinsics.stringPlus("copyUPKFromHostInner: No asset file name found for serviceId: ", str));
            return null;
        }
        String str4 = a;
        File file = new File(str4);
        if (!file.exists() && !file.mkdirs()) {
            Ze.c("PresetCardHelper", Intrinsics.stringPlus("copyUPKFromHostInner: Failed to create directory at ", str4));
            return null;
        }
        File file2 = new File(file, str3);
        if (file2.exists() && !z) {
            Ze.e("PresetCardHelper", Intrinsics.stringPlus("copyUPKFromHostInner: File already exists at ", file2.getAbsolutePath()));
            return file2;
        }
        try {
            Ze.a("PresetCardHelper", "copyUPKFromHostInner: copy upk from Host:(" + ((Object) context.getPackageName()) + ") ");
            InputStream inputStreamOpen = context.getAssets().open(str2);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStreamOpen.read(bArr);
                        if (i == -1) {
                            Unit unit = Unit.a;
                            fileOutputStream.close();
                            inputStreamOpen.close();
                            Ze.a("PresetCardHelper", Intrinsics.stringPlus("copyUPKFromHostInner: File copied successfully to ", file2.getAbsolutePath()));
                            return file2;
                        }
                        fileOutputStream.write(bArr, 0, i);
                        try {
                            throw th;
                        } catch (Throwable th) {
                            AbstractC0423o8.g(inputStreamOpen, th);
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC0423o8.g(fileOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        } catch (Exception e) {
            Ze.c("PresetCardHelper", Intrinsics.stringPlus("copyUPKFromHostInner: Exception occurred while copying file: ", e.getMessage()));
            return null;
        }
    }

    public static File c(Context context, String serviceId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Ze.a("PresetCardHelper", Intrinsics.stringPlus("copyUPKFromLocalAssets: Start processing serviceId: ", serviceId));
        String str = (String) b.get(serviceId);
        Ze.e("PresetCardHelper", "copyUPKFromLocalAssets: serviceId=" + serviceId + ", localUPKPathName=" + ((Object) str));
        if (serviceId.length() == 0 || str == null || str.length() == 0) {
            Ze.c("PresetCardHelper", "copyUPKFromLocalAssets: Invalid serviceId or assetFileName");
            return null;
        }
        String str2 = a;
        File file = new File(str2);
        if (!file.exists() && !file.mkdirs()) {
            Ze.c("PresetCardHelper", Intrinsics.stringPlus("copyUPKFromLocalAssets: Failed to create directory at ", str2));
            return null;
        }
        File file2 = new File(file, str);
        if (file2.exists()) {
            Ze.e("PresetCardHelper", Intrinsics.stringPlus("copyUPKFromLocalAssets: File already exists at ", file2.getAbsolutePath()));
            return file2;
        }
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStreamOpen.read(bArr);
                        if (i == -1) {
                            Unit unit = Unit.a;
                            fileOutputStream.close();
                            inputStreamOpen.close();
                            Ze.e("PresetCardHelper", Intrinsics.stringPlus("copyUPKFromLocalAssets: File copied successfully to ", file2.getAbsolutePath()));
                            return file2;
                        }
                        fileOutputStream.write(bArr, 0, i);
                        try {
                            throw th;
                        } catch (Throwable th) {
                            AbstractC0423o8.g(inputStreamOpen, th);
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC0423o8.g(fileOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        } catch (Exception e) {
            Ze.c("PresetCardHelper", Intrinsics.stringPlus("copyUPKFromLocalAssets: Exception occurred while copying file: ", e.getMessage()));
            return null;
        }
    }

    public static String d(String str) {
        try {
            String str2 = com.pantanal.server.content.sdk.a.c.h().getPackageManager().getPackageInfo(str, 0).versionName;
            Ze.a("PresetCardHelper", "getInstallHostVersion: Success [" + str + " version " + ((Object) str2) + ']');
            Intrinsics.checkNotNullExpressionValue(str2, "{\n            val pm = S…        version\n        }");
            return str2;
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "unknown error";
            }
            Ze.c("PresetCardHelper", Intrinsics.stringPlus("getInstallHostVersion: Error - ", message));
            return "";
        }
    }
}
