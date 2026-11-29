package com.oplus.systemui.plugins.r8;

import android.content.Context;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.pantanal.plugin.Constants;
import com.oplus.seedling.sdk.SeedlingSdk;
import dalvik.system.DexClassLoader;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.bean.Configuration;
import pantanal.app.bean.Entrance;
import pantanal.decision.DecisionManager;
import pantanal.decision.IServiceDecision;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.wl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0659wl {
    /* JADX WARN: Code duplicated, block: B:40:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:41:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:43:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:46:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:48:0x0227 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0229  */
    /* JADX WARN: Code duplicated, block: B:51:0x023c  */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x01f9, please report this as an issue */
    public static IServiceDecision a(Context context, Entrance entrance, Configuration config, pantanal.client.a pantanalClient) {
        IServiceDecision companion;
        Object objA;
        Oh oh;
        int i;
        Object obj;
        String str;
        String str2;
        long currentServiceDecisionVersion;
        long currentServiceDecisionVersion2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(pantanalClient, "pantanalClient");
        ILog.DefaultImpls.d$default(Oh.b, "ServiceDecisionRouter", "getServiceDecision, begin,entrance = " + entrance + " ,config = " + config, false, null, false, 0, false, null, 252, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        Intrinsics.checkNotNullParameter(config, "config");
        IServiceDecision iServiceDecision = null;
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("decision_manager_from", "panta_sdk_embedded");
            companion = DecisionManager.Companion.getInstance(entrance.getEntranceType(), context, config.isSupportChildThread(), false, linkedHashMap);
        } catch (Throwable th) {
            Throwable thA = Result.a(kotlin.b.a(th));
            if (thA != null) {
                ILog.DefaultImpls.w$default(Oh.b, "ServiceDecisionRouter", "getServiceDecision failed: " + thA.getMessage() + ",entrance = " + entrance, false, null, false, 0, false, null, 252, null);
            }
            companion = null;
        }
        if (config.getSupportUseServiceDecisionFromPlugin() == null || Intrinsics.areEqual(config.getSupportUseServiceDecisionFromPlugin(), Boolean.FALSE)) {
            ILog.DefaultImpls.i$default(Oh.b, "ServiceDecisionRouter", "getServiceDecision,use internal sdk,because entrance not supportUseServiceDecisionFromPlugin!", false, null, false, 0, false, null, 252, null);
            return companion;
        }
        if (!pantanalClient.h) {
            ILog.DefaultImpls.i$default(Oh.b, "ServiceDecisionRouter", "getServiceDecision,use internal sdk,because seedling plugin init not finished!", false, null, false, 0, false, null, 252, null);
            return companion;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        Intrinsics.checkNotNullParameter(config, "config");
        DexClassLoader seedlingPluginClassLoader = SeedlingSdk.INSTANCE.getSeedlingPluginClassLoader();
        if (seedlingPluginClassLoader == null) {
            oh = Oh.b;
            i = 252;
            obj = null;
            str = "ServiceDecisionRouter";
            str2 = "getServiceDecisionFromPlugin return null,because classloader is null!";
        } else {
            try {
                Method[] declaredMethods = seedlingPluginClassLoader.loadClass("pantanal.decision.DecisionManager").getDeclaredMethods();
                Intrinsics.checkNotNullExpressionValue(declaredMethods, "decisionManagerClazz.declaredMethods");
                int length = declaredMethods.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        Method method = declaredMethods[i2];
                        if (Intrinsics.areEqual(method.getName(), Constants.PluginClassField.METHOD_GET_INSTANCE_SEEDLING_MANAGER)) {
                            Oh oh2 = Oh.b;
                            ILog.DefaultImpls.i$default(oh2, "ServiceDecisionRouter", "Find the method getInstance of pantanal.decision.DecisionManager", false, null, false, 0, false, null, 252, null);
                            Vh.d(IServiceDecision.class);
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            linkedHashMap2.put("decision_manager_from", "seedling_plugin");
                            Object objInvoke = method.invoke(null, Integer.valueOf(entrance.getEntranceType()), context, Boolean.valueOf(config.isSupportChildThread()), Boolean.TRUE, linkedHashMap2);
                            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type pantanal.decision.IServiceDecision");
                            IServiceDecision iServiceDecision2 = (IServiceDecision) objInvoke;
                            ILog.DefaultImpls.i$default(oh2, "ServiceDecisionRouter", "getServiceDecisionFromPlugin done, decisionManager = " + iServiceDecision2 + ",version=" + iServiceDecision2.getCurrentServiceDecisionVersion(), false, null, false, 0, false, null, 252, null);
                            iServiceDecision = iServiceDecision2;
                        } else {
                            i2++;
                        }
                    } else {
                        objA = Unit.a;
                        Throwable thA2 = Result.a(objA);
                        if (thA2 != null) {
                            ILog.DefaultImpls.i$default(Oh.b, "ServiceDecisionRouter", com.heytap.log.a.B("getServiceDecisionFromPlugin failed,msg = ", thA2.getMessage()), false, null, false, 0, false, null, 252, null);
                            thA2.printStackTrace();
                        }
                        oh = Oh.b;
                        i = 252;
                        obj = null;
                        str = "ServiceDecisionRouter";
                        str2 = "getServiceDecisionFromPlugin failed.";
                    }
                    if (companion != null) {
                        currentServiceDecisionVersion = companion.getCurrentServiceDecisionVersion();
                    } else {
                        currentServiceDecisionVersion = 0;
                    }
                    currentServiceDecisionVersion2 = iServiceDecision != null ? iServiceDecision.getCurrentServiceDecisionVersion() : 0L;
                    if (currentServiceDecisionVersion2 <= currentServiceDecisionVersion) {
                        if (iServiceDecision == null) {
                            ILog.DefaultImpls.i$default(Oh.b, "ServiceDecisionRouter", "getServiceDecision,use internal sdk,serviceDecisionFromPlugin is null!", false, null, false, 0, false, null, 252, null);
                            return companion;
                        }
                        ILog.DefaultImpls.i$default(Oh.b, "ServiceDecisionRouter", "getServiceDecision,use object from plugin!", false, null, false, 0, false, null, 252, null);
                        return iServiceDecision;
                    }
                    ILog.DefaultImpls.i$default(Oh.b, "ServiceDecisionRouter", "getServiceDecision,use internal sdk,sdkVersion = " + currentServiceDecisionVersion + " > pluginVersion = " + currentServiceDecisionVersion2, false, null, false, 0, false, null, 252, null);
                    return companion;
                }
            } catch (Throwable th2) {
                objA = kotlin.b.a(th2);
            }
        }
        ILog.DefaultImpls.i$default(oh, str, str2, false, null, false, 0, false, null, i, obj);
        if (companion != null) {
            currentServiceDecisionVersion = companion.getCurrentServiceDecisionVersion();
        } else {
            currentServiceDecisionVersion = 0;
        }
        if (iServiceDecision != null) {
        }
        if (currentServiceDecisionVersion2 <= currentServiceDecisionVersion) {
            if (iServiceDecision == null) {
                ILog.DefaultImpls.i$default(Oh.b, "ServiceDecisionRouter", "getServiceDecision,use internal sdk,serviceDecisionFromPlugin is null!", false, null, false, 0, false, null, 252, null);
                return companion;
            }
            ILog.DefaultImpls.i$default(Oh.b, "ServiceDecisionRouter", "getServiceDecision,use object from plugin!", false, null, false, 0, false, null, 252, null);
            return iServiceDecision;
        }
        ILog.DefaultImpls.i$default(Oh.b, "ServiceDecisionRouter", "getServiceDecision,use internal sdk,sdkVersion = " + currentServiceDecisionVersion + " > pluginVersion = " + currentServiceDecisionVersion2, false, null, false, 0, false, null, 252, null);
        return companion;
    }
}
