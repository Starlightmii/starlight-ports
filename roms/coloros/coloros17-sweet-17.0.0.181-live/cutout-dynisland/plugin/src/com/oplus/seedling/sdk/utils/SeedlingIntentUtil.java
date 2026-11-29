package com.oplus.seedling.sdk.utils;

import android.app.ActivityManager;
import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.UserHandle;
import android.os.UserManager;
import com.heytap.log.a;
import com.oplus.channel.server.IUserContext;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.SeedlingSdk;
import com.oplus.systemui.plugins.r8.AbstractC0264ih;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.Oh;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class SeedlingIntentUtil {
    private static final String AUTHORITIES = "com.oplus.pantanal.ums.IntentProvider";
    private static final String BUNDLE_KEY_CALL_RESULT = "result";
    private static final String BUNDLE_KEY_FLUID_CLOUD_SUPPORT = "is_fluid_cloud_support";
    private static final String BUNDLE_KEY_SEEDLING_SUPPORT = "is_seedling_support";
    private static final String BUNDLE_KEY_SYSTEM_INTENT_SUPPORT = "is_system_send_intent_support";
    private static final long CACHE_TIME_DURING = 3000;
    private static final String CANCEL_INTENT = "content://com.oplus.pantanal.ums.IntentProvider";
    public static final SeedlingIntentUtil INSTANCE = new SeedlingIntentUtil();
    private static final Uri INTENT_PROVIDER_URI;
    private static final String KEY_CANCEL_PACKAGE = "packageName";
    private static final String KEY_IS_USER_UNLOCKED = "isUserUnlocked";
    private static final String META_KEY_SEEDLING_CARD_SUPPORT = "isSeedlingCardSupport";
    private static final String METHOD_CANCEL_INTENTS = "cancel_intents";
    private static final String METHOD_FLUID_CLOUD_SUPPORT = "isFluidCloudSupport";
    private static final int METHOD_INTENT_ERROR = 0;
    private static final String METHOD_SEEDLING_SUPPORT = "isSeedlingSupport";
    private static final String METHOD_SYSTEM_INTENT_SUPPORT = "isSystemSendIntentSupport";
    private static final String TAG = "SeedlingIntentUtil";
    private static final ConcurrentHashMap<String, Long> keyCacheTimeMap;

    static {
        Uri uri = Uri.parse(CANCEL_INTENT);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(CANCEL_INTENT)");
        INTENT_PROVIDER_URI = uri;
        keyCacheTimeMap = new ConcurrentHashMap<>();
    }

    private SeedlingIntentUtil() {
    }

    @JvmStatic
    public static final ContentProviderClient acquireUnstableContentProviderClient$pantanal_client_release(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String str = "acquireUnstableContentProviderClient, uri:" + uri + ", pgkName:" + context.getPackageName();
        SeedlingSdk seedlingSdk = SeedlingSdk.INSTANCE;
        if (seedlingSdk.getCurUserContext$pantanal_client_release() == null) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, a.f(str, ", use normal context"), false, null, false, 0, false, null, 252, null);
            return context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }
        ILog.DefaultImpls.i$default(Oh.b, TAG, a.f(str, ", use userContext"), false, null, false, 0, false, null, 252, null);
        IUserContext curUserContext$pantanal_client_release = seedlingSdk.getCurUserContext$pantanal_client_release();
        if (curUserContext$pantanal_client_release != null) {
            return curUserContext$pantanal_client_release.acquireUnstableContentProviderClient(uri);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:34:0x0102  */
    @JvmStatic
    private static final int cancelIntent(Context context, String str) {
        int i;
        Object objA;
        Throwable thA;
        String strB = a.B("cancelIntent entrancePkgName:", context.getPackageName());
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, a.g(strB, ", host be killed cancel: ", str), false, null, false, 0, false, null, 252, null);
        try {
            Bundle bundle = new Bundle();
            bundle.putString(KEY_CANCEL_PACKAGE, StringsKt.B(StringsKt.B(str, "[", ""), "]", ""));
            Uri uri = Uri.parse(CANCEL_INTENT);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(CANCEL_INTENT)");
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient$pantanal_client_release = acquireUnstableContentProviderClient$pantanal_client_release(context, uri);
            if (contentProviderClientAcquireUnstableContentProviderClient$pantanal_client_release == null) {
                ILog.DefaultImpls.e$default(oh, TAG, strB + " error, providerClient is null", false, null, false, 0, false, null, 252, null);
            } else {
                try {
                    Bundle bundleCall = contentProviderClientAcquireUnstableContentProviderClient$pantanal_client_release.call(METHOD_CANCEL_INTENTS, null, bundle);
                    AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient$pantanal_client_release, null);
                    if (bundleCall != null && bundleCall.containsKey("result")) {
                        i = bundleCall.getInt("result", 0);
                        try {
                            ILog.DefaultImpls.i$default(oh, TAG, strB + " result:" + i, false, null, false, 0, false, null, 252, null);
                            objA = Unit.a;
                        } catch (Throwable th) {
                            th = th;
                            objA = b.a(th);
                        }
                        thA = Result.a(objA);
                        if (thA != null) {
                            return i;
                        }
                        ILog.DefaultImpls.e$default(Oh.b, TAG, a.g(strB, " onFailure, errorMsg:", thA.getMessage()), false, null, false, 0, false, null, 252, null);
                        return 0;
                    }
                    ILog.DefaultImpls.e$default(oh, TAG, strB + " error, resultBundle:" + bundleCall, false, null, false, 0, false, null, 252, null);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient$pantanal_client_release, th2);
                        throw th3;
                    }
                }
            }
            i = 0;
            objA = Unit.a;
        } catch (Throwable th4) {
            th = th4;
            i = 0;
        }
        thA = Result.a(objA);
        if (thA != null) {
            return i;
        }
        ILog.DefaultImpls.e$default(Oh.b, TAG, a.g(strB, " onFailure, errorMsg:", thA.getMessage()), false, null, false, 0, false, null, 252, null);
        return 0;
    }

    @JvmStatic
    private static final boolean getBooleanMetaValue(Context context, String str, String str2, boolean z) {
        Object objA;
        try {
            boolean z2 = context.getPackageManager().getApplicationInfo(str, 128).metaData.getBoolean(str2);
            ILog.DefaultImpls.i$default(Oh.b, TAG, "getBooleanMetaValue, key:" + str2 + ", value:" + z2, false, null, false, 0, false, null, 252, null);
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, TAG, a.h("getBooleanMetaValue error, key:", str2, ", errorMsg:", thA.getMessage()), false, null, false, 0, false, null, 252, null);
        }
        return z;
    }

    public static /* synthetic */ boolean getBooleanMetaValue$default(Context context, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return getBooleanMetaValue(context, str, str2, z);
    }

    @JvmStatic
    private static final boolean getIsSupportSeedlingMetaValue(Context context) {
        return getBooleanMetaValue$default(context, "com.oplus.pantanal.ums", META_KEY_SEEDLING_CARD_SUPPORT, false, 8, null);
    }

    @JvmStatic
    public static final int hostBeKilled(Context context, List<String> packageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        int iCancelIntent = cancelIntent(context, packageName.toString());
        ILog.DefaultImpls.i$default(Oh.b, TAG, AbstractC0517rj.h(iCancelIntent, "hostBeKilled, cancelIntent:"), false, null, false, 0, false, null, 252, null);
        return iCancelIntent;
    }

    @JvmStatic
    private static final boolean isInCacheTime(String str, long j) {
        Long l = keyCacheTimeMap.get(str);
        if (l == null || Math.abs(j - l.longValue()) >= CACHE_TIME_DURING) {
            return false;
        }
        ILog.DefaultImpls.i$default(Oh.b, TAG, "isInCacheTime,key:" + str + " true, lastCacheTime=" + l + ", currentTimeFromBoot=" + j, false, null, false, 0, false, null, 252, null);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:42:0x0107  */
    /* JADX WARN: Code duplicated, block: B:44:0x010a  */
    @JvmStatic
    private static final boolean isSupportFeatureFromUms(Context context, String str, String str2) {
        boolean z;
        Object objA;
        Throwable thA;
        String strH = a.h("isSupportFeatureFromUms pgName:", context.getPackageName(), ",callMethodName: ", str);
        boolean z2 = false;
        if (!isUserUnlocked(context)) {
            ILog.DefaultImpls.e$default(Oh.b, TAG, a.f(strH, " error, because isUserUnlocked is false"), false, null, false, 0, false, null, 252, null);
            return false;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (isInCacheTime(str2, jElapsedRealtime)) {
            return true;
        }
        try {
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient$pantanal_client_release = acquireUnstableContentProviderClient$pantanal_client_release(context, INTENT_PROVIDER_URI);
            if (contentProviderClientAcquireUnstableContentProviderClient$pantanal_client_release == null) {
                ILog.DefaultImpls.e$default(Oh.b, TAG, strH + " error, because providerClient is null", false, null, false, 0, false, null, 252, null);
            } else {
                try {
                    Bundle bundleCall = contentProviderClientAcquireUnstableContentProviderClient$pantanal_client_release.call(str, null, null);
                    AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient$pantanal_client_release, null);
                    if (bundleCall != null && bundleCall.containsKey(str2)) {
                        z = bundleCall.getBoolean(str2);
                        try {
                            ILog.DefaultImpls.i$default(Oh.b, TAG, strH + " isSupport = " + z, false, null, false, 0, false, null, 252, null);
                            objA = Unit.a;
                        } catch (Throwable th) {
                            th = th;
                            objA = b.a(th);
                        }
                        thA = Result.a(objA);
                        if (thA != null) {
                            ILog.DefaultImpls.e$default(Oh.b, TAG, a.g(strH, " error errorMsg = ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
                        } else {
                            z2 = z;
                        }
                        if (z2) {
                            keyCacheTimeMap.put(str2, Long.valueOf(jElapsedRealtime));
                        }
                        return z2;
                    }
                    ILog.DefaultImpls.e$default(Oh.b, TAG, strH + " error, resultBundle:" + bundleCall + ", bundleKey:" + str2, false, null, false, 0, false, null, 252, null);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient$pantanal_client_release, th2);
                        throw th3;
                    }
                }
            }
            z = false;
            objA = Unit.a;
        } catch (Throwable th4) {
            th = th4;
            z = false;
        }
        thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, TAG, a.g(strH, " error errorMsg = ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
        } else {
            z2 = z;
        }
        if (z2) {
            keyCacheTimeMap.put(str2, Long.valueOf(jElapsedRealtime));
        }
        return z2;
    }

    @JvmStatic
    private static final boolean isSystemUser(Context context) {
        Object objA;
        String packageName = context.getPackageName();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        boolean zIsSystemUser = true;
        booleanRef.element = true;
        try {
            Object obj = UserHandle.class.getField("USER_SYSTEM").get(null);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj).intValue();
            Object objInvoke = ActivityManager.class.getDeclaredMethod("getCurrentUser", null).invoke(null, null);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue2 = ((Integer) objInvoke).intValue();
            boolean z = iIntValue2 == iIntValue;
            booleanRef.element = z;
            ILog.DefaultImpls.i$default(Oh.b, TAG, "by reflection, isSystemUser = " + z + ", packageName:" + packageName + ", userId:" + iIntValue2 + ", userSystem:" + iIntValue, false, null, false, 0, false, null, 252, null);
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            String strH = a.h("isSystemUser error, packageName:", packageName, ", errorMsg:", thA.getMessage());
            Oh oh = Oh.b;
            ILog.DefaultImpls.e$default(oh, TAG, strH, false, null, false, 0, false, null, 252, null);
            Object systemService = context.getSystemService("user");
            UserManager userManager = systemService instanceof UserManager ? (UserManager) systemService : null;
            if (userManager != null) {
                zIsSystemUser = userManager.isSystemUser();
            } else {
                ILog.DefaultImpls.w$default(oh, TAG, "isSystemUser = null, default = true ", false, null, false, 0, false, null, 252, null);
            }
            booleanRef.element = zIsSystemUser;
            ILog.DefaultImpls.i$default(oh, TAG, "by getService, isSystemUser = " + zIsSystemUser + ", packageName:" + packageName, false, null, false, 0, false, null, 252, null);
        }
        return booleanRef.element;
    }

    @JvmStatic
    public static final boolean isUserUnlocked(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strB = a.B("isUserUnlocked, pkgName:", context.getPackageName());
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zBooleanValue = true;
        if (isInCacheTime(KEY_IS_USER_UNLOCKED, jElapsedRealtime)) {
            return true;
        }
        Object systemService = context.getSystemService("user");
        Boolean boolValueOf = null;
        UserManager userManager = systemService instanceof UserManager ? (UserManager) systemService : null;
        IUserContext curUserContext$pantanal_client_release = SeedlingSdk.INSTANCE.getCurUserContext$pantanal_client_release();
        UserHandle userHandle = curUserContext$pantanal_client_release != null ? curUserContext$pantanal_client_release.getUserHandle() : null;
        if (userHandle != null) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, strB + " with userHandle:" + userHandle, false, null, false, 0, false, null, 252, null);
            if (userManager != null) {
                boolValueOf = Boolean.valueOf(userManager.isUserUnlocked(userHandle));
            }
        } else {
            ILog.DefaultImpls.i$default(Oh.b, TAG, a.f(strB, " without userHandle"), false, null, false, 0, false, null, 252, null);
            if (userManager != null) {
                boolValueOf = Boolean.valueOf(userManager.isUserUnlocked());
            }
        }
        if (boolValueOf != null) {
            zBooleanValue = boolValueOf.booleanValue();
        } else {
            ILog.DefaultImpls.w$default(Oh.b, TAG, a.f(strB, " isUserUnlocked = null, default = true"), false, null, false, 0, false, null, 252, null);
        }
        if (zBooleanValue) {
            keyCacheTimeMap.put(KEY_IS_USER_UNLOCKED, Long.valueOf(jElapsedRealtime));
        }
        ILog.DefaultImpls.i$default(Oh.b, TAG, strB + " isUserUnlocked = " + zBooleanValue, false, null, false, 0, false, null, 252, null);
        return zBooleanValue;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f3  */
    @JvmStatic
    public static final boolean queryIsSeedlingSupport$pantanal_client_release(Context context) {
        boolean z;
        boolean z2;
        Object objA;
        Throwable thA;
        boolean isSupportSeedlingMetaValue;
        Intrinsics.checkNotNullParameter(context, "context");
        String strB = a.B("queryIsSeedlingSupport pgName:", context.getPackageName());
        boolean z3 = false;
        if (!isUserUnlocked(context)) {
            ILog.DefaultImpls.e$default(Oh.b, TAG, a.f(strB, " error, because isUserUnlocked is false"), false, null, false, 0, false, null, 252, null);
            return false;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (isInCacheTime(BUNDLE_KEY_SEEDLING_SUPPORT, jElapsedRealtime)) {
            return true;
        }
        try {
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient$pantanal_client_release = acquireUnstableContentProviderClient$pantanal_client_release(context, INTENT_PROVIDER_URI);
            try {
                if (contentProviderClientAcquireUnstableContentProviderClient$pantanal_client_release != null) {
                    try {
                        Bundle bundleCall = contentProviderClientAcquireUnstableContentProviderClient$pantanal_client_release.call(METHOD_SEEDLING_SUPPORT, null, null);
                        AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient$pantanal_client_release, null);
                        if (bundleCall == null || !bundleCall.containsKey(BUNDLE_KEY_SEEDLING_SUPPORT)) {
                            ILog.DefaultImpls.e$default(Oh.b, TAG, strB + " error, bundle:" + bundleCall, false, null, false, 0, false, null, 252, null);
                        } else {
                            try {
                                z2 = true;
                                z = bundleCall.getBoolean(BUNDLE_KEY_SEEDLING_SUPPORT);
                            } catch (Throwable th) {
                                th = th;
                                z2 = true;
                                z = false;
                                objA = b.a(th);
                                thA = Result.a(objA);
                                if (thA != null) {
                                    ILog.DefaultImpls.e$default(Oh.b, TAG, a.g(strB, " error, because call ums provider error, errorMsg = ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
                                    z = false;
                                } else {
                                    z3 = z2;
                                }
                                if (z3) {
                                    isSupportSeedlingMetaValue = z;
                                } else {
                                    isSupportSeedlingMetaValue = getIsSupportSeedlingMetaValue(context);
                                }
                                if (isSupportSeedlingMetaValue) {
                                    keyCacheTimeMap.put(BUNDLE_KEY_SEEDLING_SUPPORT, Long.valueOf(jElapsedRealtime));
                                }
                                ILog.DefaultImpls.i$default(Oh.b, TAG, strB + " isSeedlingSupport:" + isSupportSeedlingMetaValue + ", isBundleKeyExist:" + z3 + ", isSupportFromUms:" + z, false, null, false, 0, false, null, 252, null);
                                return isSupportSeedlingMetaValue;
                            }
                        }
                        objA = Unit.a;
                        thA = Result.a(objA);
                        if (thA != null) {
                            ILog.DefaultImpls.e$default(Oh.b, TAG, a.g(strB, " error, because call ums provider error, errorMsg = ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
                            z = false;
                        } else {
                            z3 = z2;
                        }
                        if (z3) {
                            isSupportSeedlingMetaValue = z;
                        } else {
                            isSupportSeedlingMetaValue = getIsSupportSeedlingMetaValue(context);
                        }
                        if (isSupportSeedlingMetaValue) {
                            keyCacheTimeMap.put(BUNDLE_KEY_SEEDLING_SUPPORT, Long.valueOf(jElapsedRealtime));
                        }
                        ILog.DefaultImpls.i$default(Oh.b, TAG, strB + " isSeedlingSupport:" + isSupportSeedlingMetaValue + ", isBundleKeyExist:" + z3 + ", isSupportFromUms:" + z, false, null, false, 0, false, null, 252, null);
                        return isSupportSeedlingMetaValue;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient$pantanal_client_release, th2);
                            throw th3;
                        }
                    }
                }
                ILog.DefaultImpls.e$default(Oh.b, TAG, strB + " error, because providerClient is null", false, null, false, 0, false, null, 252, null);
                objA = Unit.a;
            } catch (Throwable th4) {
                th = th4;
                objA = b.a(th);
            }
            z = false;
            z2 = false;
        } catch (Throwable th5) {
            th = th5;
            z = false;
            z2 = false;
        }
        thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, TAG, a.g(strB, " error, because call ums provider error, errorMsg = ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
            z = false;
        } else {
            z3 = z2;
        }
        if (z3) {
            isSupportSeedlingMetaValue = z;
        } else {
            isSupportSeedlingMetaValue = getIsSupportSeedlingMetaValue(context);
        }
        if (isSupportSeedlingMetaValue) {
            keyCacheTimeMap.put(BUNDLE_KEY_SEEDLING_SUPPORT, Long.valueOf(jElapsedRealtime));
        }
        ILog.DefaultImpls.i$default(Oh.b, TAG, strB + " isSeedlingSupport:" + isSupportSeedlingMetaValue + ", isBundleKeyExist:" + z3 + ", isSupportFromUms:" + z, false, null, false, 0, false, null, 252, null);
        return isSupportSeedlingMetaValue;
    }

    @JvmStatic
    public static final boolean queryIsSupportFluidCloud$pantanal_client_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return isSupportFeatureFromUms(context, METHOD_FLUID_CLOUD_SUPPORT, BUNDLE_KEY_FLUID_CLOUD_SUPPORT);
    }

    @JvmStatic
    public static final boolean queryIsSystemSendIntentSupport$pantanal_client_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zIsSupportFeatureFromUms = true;
        if (AbstractC0264ih.a(true)) {
            zIsSupportFeatureFromUms = isSupportFeatureFromUms(context, METHOD_SYSTEM_INTENT_SUPPORT, BUNDLE_KEY_SYSTEM_INTENT_SUPPORT);
        } else if (!isSystemUser(context) || !isSupportFeatureFromUms(context, METHOD_SYSTEM_INTENT_SUPPORT, BUNDLE_KEY_SYSTEM_INTENT_SUPPORT)) {
            zIsSupportFeatureFromUms = false;
        }
        ILog.DefaultImpls.d$default(Oh.b, TAG, AbstractC0517rj.j("queryIsSystemSendIntentSupport, result: ", zIsSupportFeatureFromUms), false, null, false, 0, false, null, 252, null);
        return zIsSupportFeatureFromUms;
    }
}
