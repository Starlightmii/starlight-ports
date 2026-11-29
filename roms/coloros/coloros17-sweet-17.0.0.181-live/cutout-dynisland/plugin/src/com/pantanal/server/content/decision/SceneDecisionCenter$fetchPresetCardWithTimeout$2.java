package com.pantanal.server.content.decision;

import android.content.Context;
import android.util.Log;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.AbstractC0510rc;
import com.oplus.systemui.plugins.r8.B6;
import com.oplus.systemui.plugins.r8.C6;
import com.oplus.systemui.plugins.r8.Hc;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Ze;
import com.oplus.wrapper.os.SystemProperties;
import com.pantanal.server.content.recommendlist.ServiceInfo;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "com.pantanal.server.content.decision.SceneDecisionCenter$fetchPresetCardWithTimeout$2", f = "SceneDecisionCenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SceneDecisionCenter$fetchPresetCardWithTimeout$2 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super List<? extends ServiceInfo>>, Object> {
    int label;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SceneDecisionCenter$fetchPresetCardWithTimeout$2(2, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super List<? extends ServiceInfo>> continuation) {
        return ((SceneDecisionCenter$fetchPresetCardWithTimeout$2) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:129:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:131:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:138:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:139:0x0304  */
    /* JADX WARN: Code duplicated, block: B:145:0x031d  */
    /* JADX WARN: Code duplicated, block: B:146:0x0334  */
    /* JADX WARN: Code duplicated, block: B:149:0x033f  */
    /* JADX WARN: Code duplicated, block: B:151:0x0360  */
    /* JADX WARN: Code duplicated, block: B:153:0x0368  */
    /* JADX WARN: Code duplicated, block: B:185:0x0413  */
    /* JADX WARN: Code duplicated, block: B:188:0x0427  */
    /* JADX WARN: Code duplicated, block: B:193:0x0442  */
    /* JADX WARN: Code duplicated, block: B:199:0x045b  */
    /* JADX WARN: Code duplicated, block: B:200:0x046b  */
    /* JADX WARN: Code duplicated, block: B:203:0x0483  */
    /* JADX WARN: Code duplicated, block: B:208:0x049e  */
    /* JADX WARN: Code duplicated, block: B:214:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:216:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:219:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:224:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:230:0x0508  */
    /* JADX WARN: Code duplicated, block: B:255:0x0438 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x0421 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:0x0455 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:? A[LOOP:2: B:192:0x0440->B:261:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x0494 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:0x047d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x04b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:? A[LOOP:4: B:207:0x049c->B:269:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x04e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x04ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:0x0502 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:? A[LOOP:6: B:223:0x04ed->B:277:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0146 A[Catch: Exception -> 0x0134, TRY_LEAVE, TryCatch #6 {Exception -> 0x0134, blocks: (B:42:0x0108, B:44:0x012d, B:52:0x0146, B:49:0x0136, B:51:0x013c), top: B:250:0x0108 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:145:0x031d, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zP;
        boolean z;
        int i;
        boolean z2;
        ArrayList arrayList;
        int size;
        ServiceInfo serviceInfo;
        Object obj2;
        HashMap map;
        String strV;
        int size2;
        ServiceInfo serviceInfo2;
        Object obj3;
        int size3;
        ServiceInfo serviceInfo3;
        Object obj4;
        InputStream inputStreamOpen;
        Object objA = "";
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        Context context = com.pantanal.server.content.sdk.a.c.h();
        Intrinsics.checkNotNullParameter(context, "context");
        Ze.e("SendNewPhoneSceneHelper", "obtainNewPhoneSceneDecisionData: ---->");
        if (AbstractC0324kl.v.length() == 0) {
            Ze.a("ServiceInfoUtil", "real get characteristics");
            String str = SystemProperties.get("ro.build.characteristics");
            Intrinsics.checkNotNullExpressionValue(str, "get(\"ro.build.characteristics\")");
            AbstractC0324kl.v = str;
        }
        int i2 = 0;
        if (AbstractC0324kl.v.length() == 0) {
            zP = false;
        } else {
            Ze.a("ServiceInfoUtil", Intrinsics.stringPlus("characteristics = ", AbstractC0324kl.v));
            zP = StringsKt.p(AbstractC0324kl.v, "tablet");
        }
        if (zP) {
            Ze.c("SendNewPhoneSceneHelper", "obtainNewPhoneSceneDecisionData: device is pad");
            return EmptyList.b;
        }
        Ze.b("SendNewPhoneSceneHelper", "loadLocalGuaranteedServiceInfoList: ---->");
        List<ServiceInfo> arrayList2 = new ArrayList();
        try {
            if (com.pantanal.server.content.sdk.a.i) {
                String lowerCase = ((String) com.pantanal.server.content.utils.b.a.getValue()).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                inputStreamOpen = StringsKt.p(lowerCase, "oppo") ? context.getAssets().open("local_export_oppo_service_info_list_json.json") : context.getAssets().open("local_export_oneplus_service_info_list_json.json");
            } else {
                inputStreamOpen = context.getAssets().open("local_guaranteed_service_info_list_json.json");
            }
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "if (StaticSdk.isExport) …_LIST_JSON)\n            }");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen));
            try {
                String strX = Hc.x(bufferedReader);
                bufferedReader.close();
                List listA = com.pantanal.server.content.utils.a.a(strX);
                if (listA == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<com.pantanal.server.content.recommendlist.ServiceInfo>");
                }
                arrayList2 = TypeIntrinsics.asMutableList(listA);
                Ze.b("SendNewPhoneSceneHelper", Intrinsics.stringPlus("loadLocalGuaranteedServiceInfoList:sceneList :", arrayList2));
                Hc.v("SendNewPhoneSceneHelper", arrayList2, "SendNewPhoneSceneHelper", "localGuaranteedSceneResultList");
                if (arrayList2.isEmpty()) {
                    Ze.c("SendNewPhoneSceneHelper", "obtainNewPhoneSceneDecisionData: localGuaranteedSceneResultList is empty");
                    return EmptyList.b;
                }
                try {
                    String strI = AbstractC0510rc.i(context, "com.oplus.pantanal.ums", "card_app_suggestion");
                    String strT = AbstractC0510rc.t(strI);
                    Ze.e("SendNewPhoneSceneHelper", "obtainNewPhoneSceneDecisionData: appSuggestionRPKPathFromUMS 2x2:" + ((Object) strI) + ", appSuggestionRPKURLModifyStrategy: " + strT);
                    if (strI != null && strI.length() != 0) {
                        AbstractC0510rc.p(strT, arrayList2, "53687709702");
                    } else if (strT.length() == 0) {
                        arrayList2.removeIf(new B6(1));
                    } else {
                        AbstractC0510rc.p(strT, arrayList2, "53687709702");
                    }
                } catch (Exception e) {
                    Ze.c("SendNewPhoneSceneHelper", "obtainNewPhoneSceneDecisionData: exception: " + ((Object) e.getMessage()) + ", remove app_suggestion card");
                    arrayList2.removeIf(new B6(2));
                }
                if ((com.pantanal.server.content.utils.b.b() >= 37) && com.pantanal.server.content.sdk.a.i) {
                    String lowerCase2 = ((String) com.pantanal.server.content.utils.b.a.getValue()).toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    boolean zP2 = StringsKt.p(lowerCase2, "oppo");
                    String str2 = zP2 ? "53687848002" : "53687850802";
                    try {
                        String strI2 = zP2 ? AbstractC0510rc.i(context, "com.coloros.alarmclock", "clock_export_quick_card_four_suggestion") : AbstractC0510rc.i(context, "com.oneplus.deskclock", "quick_card_three_suggestion_widget");
                        String strT2 = AbstractC0510rc.t(strI2);
                        Ze.a("SendNewPhoneSceneHelper", "pathTwoToTwoInfo:" + ((Object) strI2) + ",strategyTwoToTwoInfo:" + strT2 + ",strategyTwoToFourInfo:");
                        if ((strI2 == null || strI2.length() == 0) && (strT2 == null || strT2.length() == 0)) {
                            arrayList2.removeIf(new C6(str2, 4));
                        } else {
                            AbstractC0510rc.p(strT2, arrayList2, str2);
                        }
                    } catch (Exception unused) {
                        arrayList2.removeIf(new C6(str2, 5));
                    }
                } else {
                    Object obj5 = null;
                    try {
                        int iB = com.pantanal.server.content.utils.b.b();
                        Integer num = (Integer) AbstractC0510rc.g(context, "COLOR_OS_VERSION", 0);
                        String str3 = (String) AbstractC0510rc.g(context, "OS_SERVICE_TIME_VERSION", "");
                        Pair pairW = str3 == null ? null : AbstractC0510rc.w(str3);
                        if (pairW == null) {
                            pairW = new Pair(null, null);
                        }
                        Long l = (Long) pairW.a();
                        Integer num2 = (Integer) pairW.b();
                        Ze.e("SendNewPhoneSceneHelper", "currentOSVersion:" + iB + ",spColorVersion:" + num + ",spTimeAndOSVersion:" + ((Object) str3));
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long jLongValue = 0;
                        if (num == null || num.intValue() == 0) {
                            if (num2 != null) {
                                if (num2.intValue() == iB) {
                                    if (l != null) {
                                        jLongValue = l.longValue();
                                    }
                                    if (jCurrentTimeMillis - jLongValue >= 7200000) {
                                        Ze.e("SendNewPhoneSceneHelper", "isNeedSendOSVersionCard: hasUpdateOSVersion: true");
                                        z2 = false;
                                    }
                                    if (z2) {
                                        Ze.e("SendNewPhoneSceneHelper", "filterAndModifyCardsByDeviceStatus: isNeedSendOSVersionCard: true");
                                        map = new HashMap();
                                        strV = AbstractC0324kl.v("ro.product.model");
                                        Ze.a("SendNewPhoneSceneHelper", Intrinsics.stringPlus("generateCardOptionsForOSIntro: Device model name: ", strV));
                                        if ((!StringsKt__StringsJVMKt.equals("PKH110", strV, true) || StringsKt__StringsJVMKt.equals("PKH120", strV, true)) && com.pantanal.server.content.utils.b.b() == 35) {
                                            Ze.a("SendNewPhoneSceneHelper", "generateCardOptionsForOSIntro: Device is a Petrel model");
                                            map.put("pageId", "pages/indexOS15_Petrel");
                                        } else {
                                            String strV2 = AbstractC0324kl.v("ro.build.version.release");
                                            Ze.a("SendNewPhoneSceneHelper", Intrinsics.stringPlus("generateCardOptionsForOSIntro: Device is not a Petrel model, system version=", strV2));
                                            String strStringPlus = Intrinsics.stringPlus("pages/indexOS", strV2);
                                            Ze.a("SendNewPhoneSceneHelper", Intrinsics.stringPlus("generateCardOptionsForOSIntro: Using version-based page ID: ", strStringPlus));
                                            map.put("pageId", strStringPlus);
                                            if (com.pantanal.server.content.utils.b.b() >= 34) {
                                                Ze.a("SendNewPhoneSceneHelper", "generateCardOptionsForOSIntro: System version is greater than 15.0.0");
                                                try {
                                                    String strU = AbstractC0324kl.u(com.pantanal.server.content.sdk.a.c.h().getContentResolver(), "com.oplus.tips.os_recommend_page_index", "String");
                                                    if (strU == null) {
                                                        Log.e("AppFeatureProviderUtils", "getString: getStringForFeature return null");
                                                    } else {
                                                        objA = strU;
                                                    }
                                                } catch (Throwable th) {
                                                    objA = kotlin.b.a(th);
                                                }
                                                Throwable thA = Result.a(objA);
                                                if (thA != null) {
                                                    Ze.g("SendNewPhoneSceneHelper", Intrinsics.stringPlus("generateCardOptionsForOSIntro: Failed to get feature value: ", thA));
                                                    objA = null;
                                                }
                                                String str4 = (String) objA;
                                                Ze.a("SendNewPhoneSceneHelper", Intrinsics.stringPlus("generateCardOptionsForOSIntro: Feature value fetched: ", str4));
                                                if (str4 != null && !StringsKt.isBlank(str4)) {
                                                    map.put("pageId", Intrinsics.stringPlus("pages/", str4));
                                                } else if (com.pantanal.server.content.utils.b.c()) {
                                                    map.remove("pageId");
                                                } else {
                                                    Ze.c("SendNewPhoneSceneHelper", "generateCardOptionsForOSIntro:feature failed to obtain  --> return empty map");
                                                }
                                            }
                                        }
                                        if (map.isEmpty()) {
                                            Ze.g("SendNewPhoneSceneHelper", "handleOSVersionCard: cardOptions isEmpty --> show weather card");
                                            arrayList = new ArrayList();
                                            for (Object obj6 : arrayList2) {
                                                if (!Intrinsics.areEqual(((ServiceInfo) obj6).getServiceId(), "53687756602")) {
                                                    arrayList.add(obj6);
                                                }
                                            }
                                            size3 = arrayList.size();
                                            while (i2 < size3) {
                                                obj4 = arrayList.get(i2);
                                                i2++;
                                                if (Intrinsics.areEqual(((ServiceInfo) obj4).getServiceId(), "53687106002")) {
                                                    obj5 = obj4;
                                                    break;
                                                }
                                            }
                                            serviceInfo3 = (ServiceInfo) obj5;
                                            if (serviceInfo3 != null) {
                                                HashMap map2 = new HashMap();
                                                map2.put("pageId", "pages/index");
                                                serviceInfo3.setSeedlingCardOptions(com.pantanal.server.content.utils.a.c(map2));
                                            }
                                        } else {
                                            Ze.e("SendNewPhoneSceneHelper", Intrinsics.stringPlus("handleOSVersionCard, cardOptions:", map));
                                            arrayList = new ArrayList();
                                            for (Object obj7 : arrayList2) {
                                                if (!Intrinsics.areEqual(((ServiceInfo) obj7).getServiceId(), "53687106002")) {
                                                    arrayList.add(obj7);
                                                }
                                            }
                                            size2 = arrayList.size();
                                            while (i2 < size2) {
                                                obj3 = arrayList.get(i2);
                                                i2++;
                                                if (Intrinsics.areEqual(((ServiceInfo) obj3).getServiceId(), "53687756602")) {
                                                    obj5 = obj3;
                                                    break;
                                                }
                                            }
                                            serviceInfo2 = (ServiceInfo) obj5;
                                            if (serviceInfo2 != null) {
                                                serviceInfo2.setSeedlingCardOptions(com.pantanal.server.content.utils.a.c(map));
                                            }
                                        }
                                    } else {
                                        Ze.e("SendNewPhoneSceneHelper", "filterAndModifyCardsByDeviceStatus: isNeedSendOSVersionCard: false --> show weather card");
                                        arrayList = new ArrayList();
                                        for (Object obj8 : arrayList2) {
                                            if (!Intrinsics.areEqual(((ServiceInfo) obj8).getServiceId(), "53687756602")) {
                                                arrayList.add(obj8);
                                            }
                                        }
                                        size = arrayList.size();
                                        while (i2 < size) {
                                            obj2 = arrayList.get(i2);
                                            i2++;
                                            if (Intrinsics.areEqual(((ServiceInfo) obj2).getServiceId(), "53687106002")) {
                                                obj5 = obj2;
                                                break;
                                            }
                                        }
                                        serviceInfo = (ServiceInfo) obj5;
                                        if (serviceInfo != null) {
                                            HashMap map3 = new HashMap();
                                            map3.put("pageId", "pages/index");
                                            serviceInfo.setSeedlingCardOptions(com.pantanal.server.content.utils.a.c(map3));
                                        }
                                    }
                                    arrayList2 = arrayList;
                                } else {
                                    if (iB <= num2.intValue()) {
                                        Ze.e("SendNewPhoneSceneHelper", "isNeedSendOSVersionCard: hasUpdateOSVersion: true");
                                    }
                                    z2 = false;
                                    if (z2) {
                                        Ze.e("SendNewPhoneSceneHelper", "filterAndModifyCardsByDeviceStatus: isNeedSendOSVersionCard: true");
                                        map = new HashMap();
                                        strV = AbstractC0324kl.v("ro.product.model");
                                        Ze.a("SendNewPhoneSceneHelper", Intrinsics.stringPlus("generateCardOptionsForOSIntro: Device model name: ", strV));
                                        if (StringsKt__StringsJVMKt.equals("PKH110", strV, true)) {
                                            Ze.a("SendNewPhoneSceneHelper", "generateCardOptionsForOSIntro: Device is a Petrel model");
                                            map.put("pageId", "pages/indexOS15_Petrel");
                                        } else {
                                            Ze.a("SendNewPhoneSceneHelper", "generateCardOptionsForOSIntro: Device is a Petrel model");
                                            map.put("pageId", "pages/indexOS15_Petrel");
                                        }
                                        if (map.isEmpty()) {
                                            Ze.g("SendNewPhoneSceneHelper", "handleOSVersionCard: cardOptions isEmpty --> show weather card");
                                            arrayList = new ArrayList();
                                            while (r1.hasNext()) {
                                                if (!Intrinsics.areEqual(((ServiceInfo) obj6).getServiceId(), "53687756602")) {
                                                    arrayList.add(obj6);
                                                }
                                            }
                                            size3 = arrayList.size();
                                            while (i2 < size3) {
                                                obj4 = arrayList.get(i2);
                                                i2++;
                                                if (Intrinsics.areEqual(((ServiceInfo) obj4).getServiceId(), "53687106002")) {
                                                    obj5 = obj4;
                                                    break;
                                                }
                                            }
                                            serviceInfo3 = (ServiceInfo) obj5;
                                            if (serviceInfo3 != null) {
                                                HashMap map4 = new HashMap();
                                                map4.put("pageId", "pages/index");
                                                serviceInfo3.setSeedlingCardOptions(com.pantanal.server.content.utils.a.c(map4));
                                            }
                                        } else {
                                            Ze.e("SendNewPhoneSceneHelper", Intrinsics.stringPlus("handleOSVersionCard, cardOptions:", map));
                                            arrayList = new ArrayList();
                                            while (r1.hasNext()) {
                                                if (!Intrinsics.areEqual(((ServiceInfo) obj7).getServiceId(), "53687106002")) {
                                                    arrayList.add(obj7);
                                                }
                                            }
                                            size2 = arrayList.size();
                                            while (i2 < size2) {
                                                obj3 = arrayList.get(i2);
                                                i2++;
                                                if (Intrinsics.areEqual(((ServiceInfo) obj3).getServiceId(), "53687756602")) {
                                                    obj5 = obj3;
                                                    break;
                                                }
                                            }
                                            serviceInfo2 = (ServiceInfo) obj5;
                                            if (serviceInfo2 != null) {
                                                serviceInfo2.setSeedlingCardOptions(com.pantanal.server.content.utils.a.c(map));
                                            }
                                        }
                                    } else {
                                        Ze.e("SendNewPhoneSceneHelper", "filterAndModifyCardsByDeviceStatus: isNeedSendOSVersionCard: false --> show weather card");
                                        arrayList = new ArrayList();
                                        while (r1.hasNext()) {
                                            if (!Intrinsics.areEqual(((ServiceInfo) obj8).getServiceId(), "53687756602")) {
                                                arrayList.add(obj8);
                                            }
                                        }
                                        size = arrayList.size();
                                        while (i2 < size) {
                                            obj2 = arrayList.get(i2);
                                            i2++;
                                            if (Intrinsics.areEqual(((ServiceInfo) obj2).getServiceId(), "53687106002")) {
                                                obj5 = obj2;
                                                break;
                                            }
                                        }
                                        serviceInfo = (ServiceInfo) obj5;
                                        if (serviceInfo != null) {
                                            HashMap map5 = new HashMap();
                                            map5.put("pageId", "pages/index");
                                            serviceInfo.setSeedlingCardOptions(com.pantanal.server.content.utils.a.c(map5));
                                        }
                                    }
                                    arrayList2 = arrayList;
                                }
                            }
                            if (AbstractC0423o8.x().length() == 0 && !StringsKt__StringsJVMKt.equals("REALME", AbstractC0423o8.x(), true)) {
                                Intrinsics.checkNotNullParameter("ro.version.softwareconfidential", "key");
                                try {
                                    z = SystemProperties.getBoolean("ro.version.softwareconfidential", false);
                                } catch (Exception e2) {
                                    Ze.a("ServiceInfoUtil", Intrinsics.stringPlus("getStringProperty: exception msg = ", e2.getMessage()));
                                    z = false;
                                }
                                if (z) {
                                    Ze.e("SendNewPhoneSceneHelper", "isNeedSendOSVersionCard: softwareConfidential: true");
                                } else {
                                    Intrinsics.checkNotNullParameter("ro.build.version.sdk", "key");
                                    try {
                                        i = SystemProperties.getInt("ro.build.version.sdk", 0);
                                    } catch (Exception e3) {
                                        Ze.a("ServiceInfoUtil", Intrinsics.stringPlus("getStringProperty: exception msg = ", e3.getMessage()));
                                        i = 0;
                                    }
                                    if (i < 35) {
                                        Ze.e("SendNewPhoneSceneHelper", "isNeedSendOSVersionCard: lastLevel=" + i + " < 35 --> return false");
                                    } else {
                                        z2 = true;
                                    }
                                    if (z2) {
                                        Ze.e("SendNewPhoneSceneHelper", "filterAndModifyCardsByDeviceStatus: isNeedSendOSVersionCard: true");
                                        map = new HashMap();
                                        strV = AbstractC0324kl.v("ro.product.model");
                                        Ze.a("SendNewPhoneSceneHelper", Intrinsics.stringPlus("generateCardOptionsForOSIntro: Device model name: ", strV));
                                        if (StringsKt__StringsJVMKt.equals("PKH110", strV, true)) {
                                            Ze.a("SendNewPhoneSceneHelper", "generateCardOptionsForOSIntro: Device is a Petrel model");
                                            map.put("pageId", "pages/indexOS15_Petrel");
                                        } else {
                                            Ze.a("SendNewPhoneSceneHelper", "generateCardOptionsForOSIntro: Device is a Petrel model");
                                            map.put("pageId", "pages/indexOS15_Petrel");
                                        }
                                        if (map.isEmpty()) {
                                            Ze.g("SendNewPhoneSceneHelper", "handleOSVersionCard: cardOptions isEmpty --> show weather card");
                                            arrayList = new ArrayList();
                                            while (r1.hasNext()) {
                                                if (!Intrinsics.areEqual(((ServiceInfo) obj6).getServiceId(), "53687756602")) {
                                                    arrayList.add(obj6);
                                                }
                                            }
                                            size3 = arrayList.size();
                                            while (i2 < size3) {
                                                obj4 = arrayList.get(i2);
                                                i2++;
                                                if (Intrinsics.areEqual(((ServiceInfo) obj4).getServiceId(), "53687106002")) {
                                                    obj5 = obj4;
                                                    break;
                                                }
                                            }
                                            serviceInfo3 = (ServiceInfo) obj5;
                                            if (serviceInfo3 != null) {
                                                HashMap map6 = new HashMap();
                                                map6.put("pageId", "pages/index");
                                                serviceInfo3.setSeedlingCardOptions(com.pantanal.server.content.utils.a.c(map6));
                                            }
                                        } else {
                                            Ze.e("SendNewPhoneSceneHelper", Intrinsics.stringPlus("handleOSVersionCard, cardOptions:", map));
                                            arrayList = new ArrayList();
                                            while (r1.hasNext()) {
                                                if (!Intrinsics.areEqual(((ServiceInfo) obj7).getServiceId(), "53687106002")) {
                                                    arrayList.add(obj7);
                                                }
                                            }
                                            size2 = arrayList.size();
                                            while (i2 < size2) {
                                                obj3 = arrayList.get(i2);
                                                i2++;
                                                if (Intrinsics.areEqual(((ServiceInfo) obj3).getServiceId(), "53687756602")) {
                                                    obj5 = obj3;
                                                    break;
                                                }
                                            }
                                            serviceInfo2 = (ServiceInfo) obj5;
                                            if (serviceInfo2 != null) {
                                                serviceInfo2.setSeedlingCardOptions(com.pantanal.server.content.utils.a.c(map));
                                            }
                                        }
                                    } else {
                                        Ze.e("SendNewPhoneSceneHelper", "filterAndModifyCardsByDeviceStatus: isNeedSendOSVersionCard: false --> show weather card");
                                        arrayList = new ArrayList();
                                        while (r1.hasNext()) {
                                            if (!Intrinsics.areEqual(((ServiceInfo) obj8).getServiceId(), "53687756602")) {
                                                arrayList.add(obj8);
                                            }
                                        }
                                        size = arrayList.size();
                                        while (i2 < size) {
                                            obj2 = arrayList.get(i2);
                                            i2++;
                                            if (Intrinsics.areEqual(((ServiceInfo) obj2).getServiceId(), "53687106002")) {
                                                obj5 = obj2;
                                                break;
                                            }
                                        }
                                        serviceInfo = (ServiceInfo) obj5;
                                        if (serviceInfo != null) {
                                            HashMap map7 = new HashMap();
                                            map7.put("pageId", "pages/index");
                                            serviceInfo.setSeedlingCardOptions(com.pantanal.server.content.utils.a.c(map7));
                                        }
                                    }
                                    arrayList2 = arrayList;
                                }
                            } else {
                                Ze.e("SendNewPhoneSceneHelper", "isNeedSendOSVersionCard: isRealmeDevice: true");
                            }
                            z2 = false;
                            if (z2) {
                                Ze.e("SendNewPhoneSceneHelper", "filterAndModifyCardsByDeviceStatus: isNeedSendOSVersionCard: true");
                                map = new HashMap();
                                strV = AbstractC0324kl.v("ro.product.model");
                                Ze.a("SendNewPhoneSceneHelper", Intrinsics.stringPlus("generateCardOptionsForOSIntro: Device model name: ", strV));
                                if (StringsKt__StringsJVMKt.equals("PKH110", strV, true)) {
                                    Ze.a("SendNewPhoneSceneHelper", "generateCardOptionsForOSIntro: Device is a Petrel model");
                                    map.put("pageId", "pages/indexOS15_Petrel");
                                } else {
                                    Ze.a("SendNewPhoneSceneHelper", "generateCardOptionsForOSIntro: Device is a Petrel model");
                                    map.put("pageId", "pages/indexOS15_Petrel");
                                }
                                if (map.isEmpty()) {
                                    Ze.g("SendNewPhoneSceneHelper", "handleOSVersionCard: cardOptions isEmpty --> show weather card");
                                    arrayList = new ArrayList();
                                    while (r1.hasNext()) {
                                        if (!Intrinsics.areEqual(((ServiceInfo) obj6).getServiceId(), "53687756602")) {
                                            arrayList.add(obj6);
                                        }
                                    }
                                    size3 = arrayList.size();
                                    while (i2 < size3) {
                                        obj4 = arrayList.get(i2);
                                        i2++;
                                        if (Intrinsics.areEqual(((ServiceInfo) obj4).getServiceId(), "53687106002")) {
                                            obj5 = obj4;
                                            break;
                                        }
                                    }
                                    serviceInfo3 = (ServiceInfo) obj5;
                                    if (serviceInfo3 != null) {
                                        HashMap map8 = new HashMap();
                                        map8.put("pageId", "pages/index");
                                        serviceInfo3.setSeedlingCardOptions(com.pantanal.server.content.utils.a.c(map8));
                                    }
                                } else {
                                    Ze.e("SendNewPhoneSceneHelper", Intrinsics.stringPlus("handleOSVersionCard, cardOptions:", map));
                                    arrayList = new ArrayList();
                                    while (r1.hasNext()) {
                                        if (!Intrinsics.areEqual(((ServiceInfo) obj7).getServiceId(), "53687106002")) {
                                            arrayList.add(obj7);
                                        }
                                    }
                                    size2 = arrayList.size();
                                    while (i2 < size2) {
                                        obj3 = arrayList.get(i2);
                                        i2++;
                                        if (Intrinsics.areEqual(((ServiceInfo) obj3).getServiceId(), "53687756602")) {
                                            obj5 = obj3;
                                            break;
                                        }
                                    }
                                    serviceInfo2 = (ServiceInfo) obj5;
                                    if (serviceInfo2 != null) {
                                        serviceInfo2.setSeedlingCardOptions(com.pantanal.server.content.utils.a.c(map));
                                    }
                                }
                            } else {
                                Ze.e("SendNewPhoneSceneHelper", "filterAndModifyCardsByDeviceStatus: isNeedSendOSVersionCard: false --> show weather card");
                                arrayList = new ArrayList();
                                while (r1.hasNext()) {
                                    if (!Intrinsics.areEqual(((ServiceInfo) obj8).getServiceId(), "53687756602")) {
                                        arrayList.add(obj8);
                                    }
                                }
                                size = arrayList.size();
                                while (i2 < size) {
                                    obj2 = arrayList.get(i2);
                                    i2++;
                                    if (Intrinsics.areEqual(((ServiceInfo) obj2).getServiceId(), "53687106002")) {
                                        obj5 = obj2;
                                        break;
                                    }
                                }
                                serviceInfo = (ServiceInfo) obj5;
                                if (serviceInfo != null) {
                                    HashMap map9 = new HashMap();
                                    map9.put("pageId", "pages/index");
                                    serviceInfo.setSeedlingCardOptions(com.pantanal.server.content.utils.a.c(map9));
                                }
                            }
                            arrayList2 = arrayList;
                        } else if (num2 == null) {
                            if (iB <= num.intValue()) {
                                Ze.e("SendNewPhoneSceneHelper", "isNeedSendOSVersionCard: hasUpdateOSVersion: true");
                                z2 = false;
                            } else if (AbstractC0423o8.x().length() == 0) {
                                Ze.e("SendNewPhoneSceneHelper", "isNeedSendOSVersionCard: isRealmeDevice: true");
                                z2 = false;
                            } else {
                                Intrinsics.checkNotNullParameter("ro.version.softwareconfidential", "key");
                                z = SystemProperties.getBoolean("ro.version.softwareconfidential", false);
                                if (z) {
                                    Ze.e("SendNewPhoneSceneHelper", "isNeedSendOSVersionCard: softwareConfidential: true");
                                } else {
                                    Intrinsics.checkNotNullParameter("ro.build.version.sdk", "key");
                                    i = SystemProperties.getInt("ro.build.version.sdk", 0);
                                    if (i < 35) {
                                        Ze.e("SendNewPhoneSceneHelper", "isNeedSendOSVersionCard: lastLevel=" + i + " < 35 --> return false");
                                    } else {
                                        z2 = true;
                                    }
                                }
                                z2 = false;
                            }
                            if (z2) {
                                Ze.e("SendNewPhoneSceneHelper", "filterAndModifyCardsByDeviceStatus: isNeedSendOSVersionCard: true");
                                map = new HashMap();
                                strV = AbstractC0324kl.v("ro.product.model");
                                Ze.a("SendNewPhoneSceneHelper", Intrinsics.stringPlus("generateCardOptionsForOSIntro: Device model name: ", strV));
                                if (StringsKt__StringsJVMKt.equals("PKH110", strV, true)) {
                                    Ze.a("SendNewPhoneSceneHelper", "generateCardOptionsForOSIntro: Device is a Petrel model");
                                    map.put("pageId", "pages/indexOS15_Petrel");
                                } else {
                                    Ze.a("SendNewPhoneSceneHelper", "generateCardOptionsForOSIntro: Device is a Petrel model");
                                    map.put("pageId", "pages/indexOS15_Petrel");
                                }
                                if (map.isEmpty()) {
                                    Ze.g("SendNewPhoneSceneHelper", "handleOSVersionCard: cardOptions isEmpty --> show weather card");
                                    arrayList = new ArrayList();
                                    while (r1.hasNext()) {
                                        if (!Intrinsics.areEqual(((ServiceInfo) obj6).getServiceId(), "53687756602")) {
                                            arrayList.add(obj6);
                                        }
                                    }
                                    size3 = arrayList.size();
                                    while (i2 < size3) {
                                        obj4 = arrayList.get(i2);
                                        i2++;
                                        if (Intrinsics.areEqual(((ServiceInfo) obj4).getServiceId(), "53687106002")) {
                                            obj5 = obj4;
                                            break;
                                        }
                                    }
                                    serviceInfo3 = (ServiceInfo) obj5;
                                    if (serviceInfo3 != null) {
                                        HashMap map10 = new HashMap();
                                        map10.put("pageId", "pages/index");
                                        serviceInfo3.setSeedlingCardOptions(com.pantanal.server.content.utils.a.c(map10));
                                    }
                                } else {
                                    Ze.e("SendNewPhoneSceneHelper", Intrinsics.stringPlus("handleOSVersionCard, cardOptions:", map));
                                    arrayList = new ArrayList();
                                    while (r1.hasNext()) {
                                        if (!Intrinsics.areEqual(((ServiceInfo) obj7).getServiceId(), "53687106002")) {
                                            arrayList.add(obj7);
                                        }
                                    }
                                    size2 = arrayList.size();
                                    while (i2 < size2) {
                                        obj3 = arrayList.get(i2);
                                        i2++;
                                        if (Intrinsics.areEqual(((ServiceInfo) obj3).getServiceId(), "53687756602")) {
                                            obj5 = obj3;
                                            break;
                                        }
                                    }
                                    serviceInfo2 = (ServiceInfo) obj5;
                                    if (serviceInfo2 != null) {
                                        serviceInfo2.setSeedlingCardOptions(com.pantanal.server.content.utils.a.c(map));
                                    }
                                }
                            } else {
                                Ze.e("SendNewPhoneSceneHelper", "filterAndModifyCardsByDeviceStatus: isNeedSendOSVersionCard: false --> show weather card");
                                arrayList = new ArrayList();
                                while (r1.hasNext()) {
                                    if (!Intrinsics.areEqual(((ServiceInfo) obj8).getServiceId(), "53687756602")) {
                                        arrayList.add(obj8);
                                    }
                                }
                                size = arrayList.size();
                                while (i2 < size) {
                                    obj2 = arrayList.get(i2);
                                    i2++;
                                    if (Intrinsics.areEqual(((ServiceInfo) obj2).getServiceId(), "53687106002")) {
                                        obj5 = obj2;
                                        break;
                                    }
                                }
                                serviceInfo = (ServiceInfo) obj5;
                                if (serviceInfo != null) {
                                    HashMap map11 = new HashMap();
                                    map11.put("pageId", "pages/index");
                                    serviceInfo.setSeedlingCardOptions(com.pantanal.server.content.utils.a.c(map11));
                                }
                            }
                            arrayList2 = arrayList;
                        } else {
                            if (num2.intValue() <= num.intValue()) {
                                if (Intrinsics.areEqual(num2, num)) {
                                    if (l != null) {
                                        jLongValue = l.longValue();
                                    }
                                    if (jCurrentTimeMillis - jLongValue >= 7200000) {
                                    }
                                    if (z2) {
                                        Ze.e("SendNewPhoneSceneHelper", "filterAndModifyCardsByDeviceStatus: isNeedSendOSVersionCard: true");
                                        map = new HashMap();
                                        strV = AbstractC0324kl.v("ro.product.model");
                                        Ze.a("SendNewPhoneSceneHelper", Intrinsics.stringPlus("generateCardOptionsForOSIntro: Device model name: ", strV));
                                        if (StringsKt__StringsJVMKt.equals("PKH110", strV, true)) {
                                            Ze.a("SendNewPhoneSceneHelper", "generateCardOptionsForOSIntro: Device is a Petrel model");
                                            map.put("pageId", "pages/indexOS15_Petrel");
                                        } else {
                                            Ze.a("SendNewPhoneSceneHelper", "generateCardOptionsForOSIntro: Device is a Petrel model");
                                            map.put("pageId", "pages/indexOS15_Petrel");
                                        }
                                        if (map.isEmpty()) {
                                            Ze.g("SendNewPhoneSceneHelper", "handleOSVersionCard: cardOptions isEmpty --> show weather card");
                                            arrayList = new ArrayList();
                                            while (r1.hasNext()) {
                                                if (!Intrinsics.areEqual(((ServiceInfo) obj6).getServiceId(), "53687756602")) {
                                                    arrayList.add(obj6);
                                                }
                                            }
                                            size3 = arrayList.size();
                                            while (i2 < size3) {
                                                obj4 = arrayList.get(i2);
                                                i2++;
                                                if (Intrinsics.areEqual(((ServiceInfo) obj4).getServiceId(), "53687106002")) {
                                                    obj5 = obj4;
                                                    break;
                                                }
                                            }
                                            serviceInfo3 = (ServiceInfo) obj5;
                                            if (serviceInfo3 != null) {
                                                HashMap map12 = new HashMap();
                                                map12.put("pageId", "pages/index");
                                                serviceInfo3.setSeedlingCardOptions(com.pantanal.server.content.utils.a.c(map12));
                                            }
                                        } else {
                                            Ze.e("SendNewPhoneSceneHelper", Intrinsics.stringPlus("handleOSVersionCard, cardOptions:", map));
                                            arrayList = new ArrayList();
                                            while (r1.hasNext()) {
                                                if (!Intrinsics.areEqual(((ServiceInfo) obj7).getServiceId(), "53687106002")) {
                                                    arrayList.add(obj7);
                                                }
                                            }
                                            size2 = arrayList.size();
                                            while (i2 < size2) {
                                                obj3 = arrayList.get(i2);
                                                i2++;
                                                if (Intrinsics.areEqual(((ServiceInfo) obj3).getServiceId(), "53687756602")) {
                                                    obj5 = obj3;
                                                    break;
                                                }
                                            }
                                            serviceInfo2 = (ServiceInfo) obj5;
                                            if (serviceInfo2 != null) {
                                                serviceInfo2.setSeedlingCardOptions(com.pantanal.server.content.utils.a.c(map));
                                            }
                                        }
                                    } else {
                                        Ze.e("SendNewPhoneSceneHelper", "filterAndModifyCardsByDeviceStatus: isNeedSendOSVersionCard: false --> show weather card");
                                        arrayList = new ArrayList();
                                        while (r1.hasNext()) {
                                            if (!Intrinsics.areEqual(((ServiceInfo) obj8).getServiceId(), "53687756602")) {
                                                arrayList.add(obj8);
                                            }
                                        }
                                        size = arrayList.size();
                                        while (i2 < size) {
                                            obj2 = arrayList.get(i2);
                                            i2++;
                                            if (Intrinsics.areEqual(((ServiceInfo) obj2).getServiceId(), "53687106002")) {
                                                obj5 = obj2;
                                                break;
                                            }
                                        }
                                        serviceInfo = (ServiceInfo) obj5;
                                        if (serviceInfo != null) {
                                            HashMap map13 = new HashMap();
                                            map13.put("pageId", "pages/index");
                                            serviceInfo.setSeedlingCardOptions(com.pantanal.server.content.utils.a.c(map13));
                                        }
                                    }
                                    arrayList2 = arrayList;
                                }
                                Ze.e("SendNewPhoneSceneHelper", "isNeedSendOSVersionCard: hasUpdateOSVersion: true");
                                z2 = false;
                                if (z2) {
                                    Ze.e("SendNewPhoneSceneHelper", "filterAndModifyCardsByDeviceStatus: isNeedSendOSVersionCard: true");
                                    map = new HashMap();
                                    strV = AbstractC0324kl.v("ro.product.model");
                                    Ze.a("SendNewPhoneSceneHelper", Intrinsics.stringPlus("generateCardOptionsForOSIntro: Device model name: ", strV));
                                    if (StringsKt__StringsJVMKt.equals("PKH110", strV, true)) {
                                        Ze.a("SendNewPhoneSceneHelper", "generateCardOptionsForOSIntro: Device is a Petrel model");
                                        map.put("pageId", "pages/indexOS15_Petrel");
                                    } else {
                                        Ze.a("SendNewPhoneSceneHelper", "generateCardOptionsForOSIntro: Device is a Petrel model");
                                        map.put("pageId", "pages/indexOS15_Petrel");
                                    }
                                    if (map.isEmpty()) {
                                        Ze.g("SendNewPhoneSceneHelper", "handleOSVersionCard: cardOptions isEmpty --> show weather card");
                                        arrayList = new ArrayList();
                                        while (r1.hasNext()) {
                                            if (!Intrinsics.areEqual(((ServiceInfo) obj6).getServiceId(), "53687756602")) {
                                                arrayList.add(obj6);
                                            }
                                        }
                                        size3 = arrayList.size();
                                        while (i2 < size3) {
                                            obj4 = arrayList.get(i2);
                                            i2++;
                                            if (Intrinsics.areEqual(((ServiceInfo) obj4).getServiceId(), "53687106002")) {
                                                obj5 = obj4;
                                                break;
                                            }
                                        }
                                        serviceInfo3 = (ServiceInfo) obj5;
                                        if (serviceInfo3 != null) {
                                            HashMap map14 = new HashMap();
                                            map14.put("pageId", "pages/index");
                                            serviceInfo3.setSeedlingCardOptions(com.pantanal.server.content.utils.a.c(map14));
                                        }
                                    } else {
                                        Ze.e("SendNewPhoneSceneHelper", Intrinsics.stringPlus("handleOSVersionCard, cardOptions:", map));
                                        arrayList = new ArrayList();
                                        while (r1.hasNext()) {
                                            if (!Intrinsics.areEqual(((ServiceInfo) obj7).getServiceId(), "53687106002")) {
                                                arrayList.add(obj7);
                                            }
                                        }
                                        size2 = arrayList.size();
                                        while (i2 < size2) {
                                            obj3 = arrayList.get(i2);
                                            i2++;
                                            if (Intrinsics.areEqual(((ServiceInfo) obj3).getServiceId(), "53687756602")) {
                                                obj5 = obj3;
                                                break;
                                            }
                                        }
                                        serviceInfo2 = (ServiceInfo) obj5;
                                        if (serviceInfo2 != null) {
                                            serviceInfo2.setSeedlingCardOptions(com.pantanal.server.content.utils.a.c(map));
                                        }
                                    }
                                } else {
                                    Ze.e("SendNewPhoneSceneHelper", "filterAndModifyCardsByDeviceStatus: isNeedSendOSVersionCard: false --> show weather card");
                                    arrayList = new ArrayList();
                                    while (r1.hasNext()) {
                                        if (!Intrinsics.areEqual(((ServiceInfo) obj8).getServiceId(), "53687756602")) {
                                            arrayList.add(obj8);
                                        }
                                    }
                                    size = arrayList.size();
                                    while (i2 < size) {
                                        obj2 = arrayList.get(i2);
                                        i2++;
                                        if (Intrinsics.areEqual(((ServiceInfo) obj2).getServiceId(), "53687106002")) {
                                            obj5 = obj2;
                                            break;
                                        }
                                    }
                                    serviceInfo = (ServiceInfo) obj5;
                                    if (serviceInfo != null) {
                                        HashMap map15 = new HashMap();
                                        map15.put("pageId", "pages/index");
                                        serviceInfo.setSeedlingCardOptions(com.pantanal.server.content.utils.a.c(map15));
                                    }
                                }
                                arrayList2 = arrayList;
                            }
                            if (AbstractC0423o8.x().length() == 0) {
                                Ze.e("SendNewPhoneSceneHelper", "isNeedSendOSVersionCard: isRealmeDevice: true");
                                z2 = false;
                            } else {
                                Intrinsics.checkNotNullParameter("ro.version.softwareconfidential", "key");
                                z = SystemProperties.getBoolean("ro.version.softwareconfidential", false);
                                if (z) {
                                    Ze.e("SendNewPhoneSceneHelper", "isNeedSendOSVersionCard: softwareConfidential: true");
                                } else {
                                    Intrinsics.checkNotNullParameter("ro.build.version.sdk", "key");
                                    i = SystemProperties.getInt("ro.build.version.sdk", 0);
                                    if (i < 35) {
                                        Ze.e("SendNewPhoneSceneHelper", "isNeedSendOSVersionCard: lastLevel=" + i + " < 35 --> return false");
                                    } else {
                                        z2 = true;
                                    }
                                }
                                z2 = false;
                            }
                            if (z2) {
                                Ze.e("SendNewPhoneSceneHelper", "filterAndModifyCardsByDeviceStatus: isNeedSendOSVersionCard: true");
                                map = new HashMap();
                                strV = AbstractC0324kl.v("ro.product.model");
                                Ze.a("SendNewPhoneSceneHelper", Intrinsics.stringPlus("generateCardOptionsForOSIntro: Device model name: ", strV));
                                if (StringsKt__StringsJVMKt.equals("PKH110", strV, true)) {
                                    Ze.a("SendNewPhoneSceneHelper", "generateCardOptionsForOSIntro: Device is a Petrel model");
                                    map.put("pageId", "pages/indexOS15_Petrel");
                                } else {
                                    Ze.a("SendNewPhoneSceneHelper", "generateCardOptionsForOSIntro: Device is a Petrel model");
                                    map.put("pageId", "pages/indexOS15_Petrel");
                                }
                                if (map.isEmpty()) {
                                    Ze.g("SendNewPhoneSceneHelper", "handleOSVersionCard: cardOptions isEmpty --> show weather card");
                                    arrayList = new ArrayList();
                                    while (r1.hasNext()) {
                                        if (!Intrinsics.areEqual(((ServiceInfo) obj6).getServiceId(), "53687756602")) {
                                            arrayList.add(obj6);
                                        }
                                    }
                                    size3 = arrayList.size();
                                    while (i2 < size3) {
                                        obj4 = arrayList.get(i2);
                                        i2++;
                                        if (Intrinsics.areEqual(((ServiceInfo) obj4).getServiceId(), "53687106002")) {
                                            obj5 = obj4;
                                            break;
                                        }
                                    }
                                    serviceInfo3 = (ServiceInfo) obj5;
                                    if (serviceInfo3 != null) {
                                        HashMap map16 = new HashMap();
                                        map16.put("pageId", "pages/index");
                                        serviceInfo3.setSeedlingCardOptions(com.pantanal.server.content.utils.a.c(map16));
                                    }
                                } else {
                                    Ze.e("SendNewPhoneSceneHelper", Intrinsics.stringPlus("handleOSVersionCard, cardOptions:", map));
                                    arrayList = new ArrayList();
                                    while (r1.hasNext()) {
                                        if (!Intrinsics.areEqual(((ServiceInfo) obj7).getServiceId(), "53687106002")) {
                                            arrayList.add(obj7);
                                        }
                                    }
                                    size2 = arrayList.size();
                                    while (i2 < size2) {
                                        obj3 = arrayList.get(i2);
                                        i2++;
                                        if (Intrinsics.areEqual(((ServiceInfo) obj3).getServiceId(), "53687756602")) {
                                            obj5 = obj3;
                                            break;
                                        }
                                    }
                                    serviceInfo2 = (ServiceInfo) obj5;
                                    if (serviceInfo2 != null) {
                                        serviceInfo2.setSeedlingCardOptions(com.pantanal.server.content.utils.a.c(map));
                                    }
                                }
                            } else {
                                Ze.e("SendNewPhoneSceneHelper", "filterAndModifyCardsByDeviceStatus: isNeedSendOSVersionCard: false --> show weather card");
                                arrayList = new ArrayList();
                                while (r1.hasNext()) {
                                    if (!Intrinsics.areEqual(((ServiceInfo) obj8).getServiceId(), "53687756602")) {
                                        arrayList.add(obj8);
                                    }
                                }
                                size = arrayList.size();
                                while (i2 < size) {
                                    obj2 = arrayList.get(i2);
                                    i2++;
                                    if (Intrinsics.areEqual(((ServiceInfo) obj2).getServiceId(), "53687106002")) {
                                        obj5 = obj2;
                                        break;
                                    }
                                }
                                serviceInfo = (ServiceInfo) obj5;
                                if (serviceInfo != null) {
                                    HashMap map17 = new HashMap();
                                    map17.put("pageId", "pages/index");
                                    serviceInfo.setSeedlingCardOptions(com.pantanal.server.content.utils.a.c(map17));
                                }
                            }
                            arrayList2 = arrayList;
                        }
                    } catch (Exception e4) {
                        Ze.c("SendNewPhoneSceneHelper", Intrinsics.stringPlus("hasBeenUpdateColorOS: error retrieving OS version,message:", e4.getMessage()));
                    }
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                for (ServiceInfo serviceInfo4 : arrayList2) {
                    serviceInfo4.setSceneCreateTime(jCurrentTimeMillis2);
                    serviceInfo4.setSceneUpdateTime(jCurrentTimeMillis2);
                    serviceInfo4.setTimeStamp(jCurrentTimeMillis2);
                }
                Hc.v("SendNewPhoneSceneHelper", arrayList2, "sendNewPhoneSceneDecisionData", "localGuaranteedListFilterByDeviceStatus");
                return arrayList2;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC0423o8.g(bufferedReader, th2);
                    throw th3;
                }
            }
        } catch (Exception e5) {
            Ze.c("SendNewPhoneSceneHelper", Intrinsics.stringPlus("loadLocalGuaranteedServiceInfoList:Error parsing JSON, e:", e5));
        }
    }
}
