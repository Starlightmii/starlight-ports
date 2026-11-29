package pantanal.decision;

import android.util.ArrayMap;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.seedling.NewSeedlingCardOptions;
import com.oplus.seedling.sdk.utils.Constants;
import com.oplus.systemui.plugins.r8.AbstractC0367m8;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.Oh;
import com.oplus.systemui.plugins.r8.Tb;
import com.oplus.utrace.sdk.UTraceContext;
import com.pantanal.fundation.internal.track.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.EmptyList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pantanal.app.bean.Entrance;

/* JADX INFO: loaded from: classes.dex */
public final class DecisionHelper {
    public static final DecisionHelper INSTANCE = new DecisionHelper();
    private static final String KEY_FILTER_ENTRANCE = "inValidEntrance";
    private static final String KEY_FILTER_SIZE = "inValidSize";
    private static final String TAG = "DecisionUtils";

    private DecisionHelper() {
    }

    @JvmStatic
    public static final List<com.pantanal.server.content.recommendlist.ServiceInfo> filterStaticServiceList(int i, CopyOnWriteArrayList<com.pantanal.server.content.recommendlist.ServiceInfo> recommendList, Integer num, JSONObject jSONObject) throws JSONException {
        LinkedHashSet linkedHashSet;
        Intrinsics.checkNotNullParameter(recommendList, "recommendList");
        Entrance entranceFindByType = Entrance.Companion.findByType(i);
        DecisionHelper decisionHelper = INSTANCE;
        List<String> serviceIds = decisionHelper.getServiceIds(recommendList);
        List<com.pantanal.server.content.recommendlist.ServiceInfo> listFilterStaticServiceListByEntrance = filterStaticServiceListByEntrance(recommendList, i, jSONObject);
        List<String> serviceIds2 = decisionHelper.getServiceIds(listFilterStaticServiceListByEntrance);
        Collection<?> elements = L6.u0(serviceIds2);
        Intrinsics.checkNotNullParameter(serviceIds, "<this>");
        Intrinsics.checkNotNullParameter(elements, "other");
        Intrinsics.checkNotNullParameter(serviceIds, "<this>");
        if (serviceIds != null) {
            linkedHashSet = new LinkedHashSet(serviceIds);
        } else {
            linkedHashSet = new LinkedHashSet();
            L6.p0(serviceIds, linkedHashSet);
        }
        Intrinsics.checkNotNullParameter(linkedHashSet, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(elements, "<this>");
        if (elements == null) {
            elements = L6.r0(elements);
        }
        linkedHashSet.removeAll(elements);
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        for (Object obj : listFilterStaticServiceListByEntrance) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                H6.V();
                throw null;
            }
            com.pantanal.server.content.recommendlist.ServiceInfo serviceInfo = (com.pantanal.server.content.recommendlist.ServiceInfo) obj;
            sb.append(ServiceInfoExtKt.getCardSizeListDesc(serviceInfo));
            ILog.DefaultImpls.v$default(Oh.b, TAG, "filterStaticServiceList entrance:" + entranceFindByType + ", receive from static sdk after filter, index:" + i2 + ", Info:" + ServiceInfoExtKt.infoMsg(serviceInfo), false, null, false, 0, false, null, 252, null);
            i2 = i3;
        }
        if (num != null) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, "filterStaticServiceList observers count = " + num.intValue() + ", entrance:" + entranceFindByType + ", after filter finally to entrance list size = " + listFilterStaticServiceListByEntrance.size() + ", serviceIds:" + serviceIds2 + ", serviceIdsBeforeFilter size:" + serviceIds.size() + ", serviceIds:" + serviceIds + ", filtered serviceIds:" + linkedHashSet, false, null, false, 0, false, null, 252, null);
        }
        a.f.i().d(i).j(sb.toString(), L6.r0(linkedHashSet), 1);
        return listFilterStaticServiceListByEntrance;
    }

    public static /* synthetic */ List filterStaticServiceList$default(int i, CopyOnWriteArrayList copyOnWriteArrayList, Integer num, JSONObject jSONObject, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            jSONObject = null;
        }
        return filterStaticServiceList(i, copyOnWriteArrayList, num, jSONObject);
    }

    @JvmStatic
    public static final List<com.pantanal.server.content.recommendlist.ServiceInfo> filterStaticServiceListByEntrance(List<com.pantanal.server.content.recommendlist.ServiceInfo> originalList, int i, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(originalList, "originalList");
        boolean z = jSONObject != null;
        ArrayList arrayList = z ? new ArrayList() : null;
        ArrayList arrayList2 = z ? new ArrayList() : null;
        Entrance entranceFindByType = Entrance.Companion.findByType(i);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : originalList) {
            com.pantanal.server.content.recommendlist.ServiceInfo serviceInfo = (com.pantanal.server.content.recommendlist.ServiceInfo) obj;
            boolean zIsSupportEntrance = isSupportEntrance(serviceInfo, i);
            boolean zIsContainValidSize = isContainValidSize(serviceInfo, Entrance.Companion.findByType(i));
            boolean z2 = zIsSupportEntrance && zIsContainValidSize;
            if (!z2) {
                Oh oh = Oh.b;
                com.pantanal.server.content.recommendlist.ServiceInfo serviceInfo2 = serviceInfo != null ? serviceInfo : null;
                ILog.DefaultImpls.i$default(oh, TAG, "getFilterList, entrance:" + entranceFindByType + " isSupported:" + zIsSupportEntrance + ", isContainValidSize:" + zIsContainValidSize + " info:" + (serviceInfo2 != null ? ServiceInfoExtKt.infoMsg(serviceInfo2) : null), false, null, false, 0, false, null, 252, null);
                if (z) {
                    if (!zIsSupportEntrance && arrayList != null) {
                        arrayList.add(serviceInfo.getServiceId());
                    }
                    if (!zIsContainValidSize && arrayList2 != null) {
                        arrayList2.add(serviceInfo.getServiceId());
                    }
                }
            }
            if (z2) {
                arrayList3.add(obj);
            }
        }
        List<com.pantanal.server.content.recommendlist.ServiceInfo> listAsMutableList = TypeIntrinsics.asMutableList(arrayList3);
        if (z) {
            if (arrayList != null && (!arrayList.isEmpty()) && jSONObject != null) {
                jSONObject.put(KEY_FILTER_ENTRANCE, new JSONArray((Collection) arrayList).toString());
            }
            if (arrayList2 != null && (!arrayList2.isEmpty()) && jSONObject != null) {
                jSONObject.put(KEY_FILTER_SIZE, new JSONArray((Collection) arrayList2).toString());
            }
        }
        return listAsMutableList;
    }

    public static /* synthetic */ List filterStaticServiceListByEntrance$default(List list, int i, JSONObject jSONObject, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            jSONObject = null;
        }
        return filterStaticServiceListByEntrance(list, i, jSONObject);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0193 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x0172 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0165  */
    /* JADX WARN: Code duplicated, block: B:58:0x0178  */
    @JvmStatic
    private static final List<Integer> filterSupportSizesByEntrance(Entrance entrance, com.pantanal.server.content.recommendlist.ServiceInfo serviceInfo, Function2<? super Integer, ? super String, Unit> function2) {
        List arrayList;
        List supportCardSizesForCarLauncher;
        int entranceType = entrance.getEntranceType();
        if (entranceType != 1 && entranceType != 2) {
            switch (entranceType) {
                case 4:
                case 256:
                case 512:
                    List<Integer> supportCardSizes = serviceInfo.getSupportCardSizes();
                    arrayList = new ArrayList();
                    for (Object obj : supportCardSizes) {
                        if (((Number) obj).intValue() == 8) {
                            arrayList.add(obj);
                        }
                    }
                    supportCardSizesForCarLauncher = arrayList;
                    break;
                case 8:
                    List<Integer> supportCardSizes2 = serviceInfo.getSupportCardSizes();
                    arrayList = new ArrayList();
                    for (Object obj2 : supportCardSizes2) {
                        int iIntValue = ((Number) obj2).intValue();
                        if (iIntValue == 7 || iIntValue == 9 || iIntValue == 8) {
                            arrayList.add(obj2);
                        }
                    }
                    supportCardSizesForCarLauncher = arrayList;
                    break;
                case 16:
                case 64:
                    List<Integer> supportCardSizes3 = serviceInfo.getSupportCardSizes();
                    arrayList = new ArrayList();
                    for (Object obj3 : supportCardSizes3) {
                        int iIntValue2 = ((Number) obj3).intValue();
                        if (iIntValue2 == 8 || iIntValue2 == 9) {
                            arrayList.add(obj3);
                        }
                    }
                    supportCardSizesForCarLauncher = arrayList;
                    break;
                case 128:
                case 2048:
                    List<Integer> supportCardSizes4 = serviceInfo.getSupportCardSizes();
                    arrayList = new ArrayList();
                    for (Object obj4 : supportCardSizes4) {
                        if (Constants.Size.Companion.getSIZE_TO_LITE().containsKey(Integer.valueOf(((Number) obj4).intValue()))) {
                            arrayList.add(obj4);
                        }
                    }
                    supportCardSizesForCarLauncher = arrayList;
                    break;
                case 4096:
                    supportCardSizesForCarLauncher = getSupportCardSizesForCarLauncher(serviceInfo);
                    break;
                case 8192:
                case 16384:
                case 65536:
                case 131072:
                case 262144:
                    List<Integer> supportCardSizes5 = serviceInfo.getSupportCardSizes();
                    arrayList = new ArrayList();
                    for (Object obj5 : supportCardSizes5) {
                        if (Constants.Size.Companion.getSIZE_TO_STANDARD().containsKey(Integer.valueOf(((Number) obj5).intValue()))) {
                            arrayList.add(obj5);
                        }
                    }
                    supportCardSizesForCarLauncher = arrayList;
                    break;
                case 32768:
                    List<Integer> supportCardSizes6 = serviceInfo.getSupportCardSizes();
                    List arrayList2 = new ArrayList();
                    for (Object obj6 : supportCardSizes6) {
                        int iIntValue3 = ((Number) obj6).intValue();
                        if (iIntValue3 == 1 || iIntValue3 == 2) {
                            arrayList2.add(obj6);
                        }
                    }
                    supportCardSizesForCarLauncher = arrayList2;
                    break;
                case 1073741824:
                    List<Integer> supportCardSizes7 = serviceInfo.getSupportCardSizes();
                    arrayList = new ArrayList();
                    for (Object obj7 : supportCardSizes7) {
                        if (Constants.Size.Companion.getALL_VALID_SIZE_MAP().containsKey(Integer.valueOf(((Number) obj7).intValue()))) {
                            arrayList.add(obj7);
                        }
                    }
                    supportCardSizesForCarLauncher = arrayList;
                    break;
                default:
                    ILog.DefaultImpls.w$default(Oh.b, Entrance.TAG, "getSupportCardSizesFromService error, entrance:" + serviceInfo + " is invalid", false, null, false, 0, false, null, 252, null);
                    if (function2 != null) {
                        function2.invoke(9220142, "entrance:" + serviceInfo + " is invalid");
                    }
                    supportCardSizesForCarLauncher = EmptyList.b;
                    break;
            }
        } else {
            List<Integer> supportCardSizes8 = serviceInfo.getSupportCardSizes();
            arrayList = new ArrayList();
            while (r2.hasNext()) {
                if (Constants.Size.Companion.getSIZE_TO_STANDARD().containsKey(Integer.valueOf(((Number) obj5).intValue()))) {
                    arrayList.add(obj5);
                }
            }
            supportCardSizesForCarLauncher = arrayList;
        }
        if (supportCardSizesForCarLauncher.isEmpty()) {
            if (function2 != null) {
                function2.invoke(9220143, "entrance:" + INSTANCE + " supportSizes is empty");
            }
            ILog.DefaultImpls.w$default(Oh.b, Entrance.TAG, "getSupportCardSizesFromService error, entrance:" + INSTANCE + ", supportSizes is empty", false, null, false, 0, false, null, 252, null);
        }
        ILog.DefaultImpls.i$default(Oh.b, Entrance.TAG, "getSupportCardSizesFromService entrance:" + INSTANCE + ", static origin supportCardSizes:" + serviceInfo.getSupportCardSizes() + ", after filter, supportCardSizes:" + supportCardSizesForCarLauncher, false, null, false, 0, false, null, 252, null);
        return supportCardSizesForCarLauncher;
    }

    public static /* synthetic */ List filterSupportSizesByEntrance$default(Entrance entrance, com.pantanal.server.content.recommendlist.ServiceInfo serviceInfo, Function2 function2, int i, Object obj) {
        if ((i & 4) != 0) {
            function2 = null;
        }
        return filterSupportSizesByEntrance(entrance, serviceInfo, function2);
    }

    @JvmStatic
    public static final String getSensitiveMessageOfServiceList(List<com.pantanal.server.content.recommendlist.ServiceInfo> newList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        StringBuilder sb = new StringBuilder();
        int iH = kotlin.collections.a.H(I6.W(newList));
        if (iH < 16) {
            iH = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iH);
        for (com.pantanal.server.content.recommendlist.ServiceInfo serviceInfo : newList) {
            Pair pair = new Pair(serviceInfo.getServiceId(), serviceInfo.getInitData());
            linkedHashMap.put(pair.c(), pair.d());
        }
        if (!linkedHashMap.isEmpty()) {
            sb.append("initDataMap:" + linkedHashMap);
        }
        int iH2 = kotlin.collections.a.H(I6.W(newList));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iH2 >= 16 ? iH2 : 16);
        for (com.pantanal.server.content.recommendlist.ServiceInfo serviceInfo2 : newList) {
            Pair pair2 = new Pair(serviceInfo2.getServiceId(), serviceInfo2.getExtras());
            linkedHashMap2.put(pair2.c(), pair2.d());
        }
        if (!linkedHashMap2.isEmpty()) {
            sb.append("extrasMap:" + linkedHashMap2);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sensitiveMsg.toString()");
        return string;
    }

    @JvmStatic
    public static final List<com.pantanal.server.content.recommendlist.ServiceInfo> getSimplifyServiceList(List<com.pantanal.server.content.recommendlist.ServiceInfo> newList) {
        com.pantanal.server.content.recommendlist.ServiceInfo serviceInfoCopy$default;
        Intrinsics.checkNotNullParameter(newList, "newList");
        ArrayList arrayList = new ArrayList(I6.W(newList));
        for (com.pantanal.server.content.recommendlist.ServiceInfo serviceInfo : newList) {
            String initData = serviceInfo.getInitData();
            String strValueOf = String.valueOf(initData != null ? initData.length() : 0);
            ArrayMap<String, Object> extras = serviceInfo.getExtras();
            if (extras != null) {
                ArrayMap arrayMap = new ArrayMap();
                for (Map.Entry<String, Object> entry : extras.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value == null) {
                        value = 0;
                    }
                    arrayMap.put(key, Integer.valueOf(value.toString().length()));
                }
                serviceInfoCopy$default = com.pantanal.server.content.recommendlist.ServiceInfo.copy$default(serviceInfo, null, null, 0, null, 0.0f, 0, strValueOf, 0L, 0L, null, 0, false, false, 0, 0, 0, false, 0, 0, arrayMap, null, null, null, null, null, null, null, null, null, 0, false, null, 0, false, false, null, 0L, 0, 0L, 0L, 0, 0, 0.0f, false, 0, false, 0L, 0, 0, false, 0, 0, false, null, 0, 0L, -524353, 16777215, null);
            } else {
                serviceInfoCopy$default = com.pantanal.server.content.recommendlist.ServiceInfo.copy$default(serviceInfo, null, null, 0, null, 0.0f, 0, strValueOf, 0L, 0L, null, 0, false, false, 0, 0, 0, false, 0, 0, null, null, null, null, null, null, null, null, null, null, 0, false, null, 0, false, false, null, 0L, 0, 0L, 0L, 0, 0, 0.0f, false, 0, false, 0L, 0, 0, false, 0, 0, false, null, 0, 0L, -65, 16777215, null);
            }
            arrayList.add(serviceInfoCopy$default);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00ba  */
    @JvmStatic
    public static final List<Integer> getSupportCardSizesForCarLauncher(com.pantanal.server.content.recommendlist.ServiceInfo serviceInfo) {
        ArrayList arrayList;
        List<Integer> list;
        Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
        String serviceId = serviceInfo.getServiceId();
        int useTemplate = serviceInfo.getUseTemplate();
        List<Integer> supportCardSizes = serviceInfo.getSupportCardSizes();
        StringBuilder sbL = com.heytap.log.a.l(useTemplate, "getSupportCardSizesForCarLauncher, serviceId:", serviceId, ", useTemplate:", ", static origin supportCardSizes:");
        sbL.append(supportCardSizes);
        String string = sbL.toString();
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, string, false, null, false, 0, false, null, 252, null);
        if (serviceInfo.getServiceType() != 100) {
            return serviceInfo.getSupportCardSizes();
        }
        int useTemplate2 = serviceInfo.getUseTemplate();
        if (useTemplate2 != 1) {
            if (useTemplate2 != 2) {
                ILog.DefaultImpls.w$default(oh, Entrance.TAG, AbstractC0517rj.h(serviceInfo.getUseTemplate(), "getSupportCardSizesForCarLauncher error, useTemplate:"), false, null, false, 0, false, null, 252, null);
                list = EmptyList.b;
            } else {
                List<Integer> supportCardSizes2 = serviceInfo.getSupportCardSizes();
                arrayList = new ArrayList();
                for (Object obj : supportCardSizes2) {
                    if (((Number) obj).intValue() == 9) {
                        arrayList.add(obj);
                    }
                }
            }
            if (list.isEmpty()) {
                ILog.DefaultImpls.w$default(Oh.b, Entrance.TAG, AbstractC0517rj.h(serviceInfo.getUseTemplate(), "getSupportCardSizesForCarLauncher error, useTemplate:"), false, null, false, 0, false, null, 252, null);
            }
            ILog.DefaultImpls.i$default(Oh.b, Entrance.TAG, "getSupportCardSizesForCarLauncher, after filter, supportCardSizes:" + list, false, null, false, 0, false, null, 252, null);
            return list;
        }
        List<Integer> supportCardSizes3 = serviceInfo.getSupportCardSizes();
        arrayList = new ArrayList();
        for (Object obj2 : supportCardSizes3) {
            if (((Number) obj2).intValue() == 2) {
                arrayList.add(obj2);
            }
        }
        list = arrayList;
        if (list.isEmpty()) {
            ILog.DefaultImpls.w$default(Oh.b, Entrance.TAG, AbstractC0517rj.h(serviceInfo.getUseTemplate(), "getSupportCardSizesForCarLauncher error, useTemplate:"), false, null, false, 0, false, null, 252, null);
        }
        ILog.DefaultImpls.i$default(Oh.b, Entrance.TAG, "getSupportCardSizesForCarLauncher, after filter, supportCardSizes:" + list, false, null, false, 0, false, null, 252, null);
        return list;
    }

    @JvmStatic
    public static final boolean isContainValidSize(com.pantanal.server.content.recommendlist.ServiceInfo entity, Entrance entrance) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        return !filterSupportSizesByEntrance$default(entrance, entity, null, 4, null).isEmpty();
    }

    @JvmStatic
    private static final boolean isSupportEntrance(com.pantanal.server.content.recommendlist.ServiceInfo serviceInfo, int i) {
        if (i == 1 || i == 2) {
            return serviceInfo.isSupportEntrance(1) || serviceInfo.isSupportEntrance(2);
        }
        if (i == 16 || i == 64) {
            return serviceInfo.isSupportEntrance(16) || serviceInfo.isSupportEntrance(64);
        }
        return serviceInfo.isSupportEntrance(i);
    }

    @JvmStatic
    public static final ServiceInfo toDecisionServiceInfo(com.pantanal.server.content.recommendlist.ServiceInfo serviceInfo, int i, Function2<? super Integer, ? super String, Unit> function2) {
        Intrinsics.checkNotNullParameter(serviceInfo, "<this>");
        return toDecisionServiceInfo(serviceInfo, filterSupportSizesByEntrance(Entrance.Companion.findByType(i), serviceInfo, function2), i);
    }

    public static /* synthetic */ ServiceInfo toDecisionServiceInfo$default(com.pantanal.server.content.recommendlist.ServiceInfo serviceInfo, int i, Function2 function2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function2 = null;
        }
        return toDecisionServiceInfo(serviceInfo, i, (Function2<? super Integer, ? super String, Unit>) function2);
    }

    public final List<String> getServiceIds(List<com.pantanal.server.content.recommendlist.ServiceInfo> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList(I6.W(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((com.pantanal.server.content.recommendlist.ServiceInfo) it.next()).getServiceId());
        }
        return arrayList;
    }

    public static /* synthetic */ ServiceInfo toDecisionServiceInfo$default(com.pantanal.server.content.recommendlist.ServiceInfo serviceInfo, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = serviceInfo.getSupportCardSizes();
        }
        return toDecisionServiceInfo(serviceInfo, (List<Integer>) list, i);
    }

    @JvmStatic
    public static final ServiceInfo toDecisionServiceInfo(com.pantanal.server.content.recommendlist.ServiceInfo serviceInfo, List<Integer> localSizes, int i) {
        NewSeedlingCardOptions newSeedlingCardOptionsA;
        Object objA;
        Object objE;
        Intrinsics.checkNotNullParameter(serviceInfo, "<this>");
        Intrinsics.checkNotNullParameter(localSizes, "localSizes");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strB = com.heytap.log.a.B("toDecisionServiceInfo, serviceId:", serviceInfo.getServiceId());
        UTraceContext utraceContext = serviceInfo.getUtraceContext();
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap<String, Object> extras = serviceInfo.getExtras();
        if (extras != null) {
            arrayMap.putAll((ArrayMap) extras);
        }
        arrayMap.put("uTraceIntentContext", utraceContext);
        try {
            String seedlingCardOptions = serviceInfo.getSeedlingCardOptions();
            if (seedlingCardOptions != null) {
                newSeedlingCardOptionsA = AbstractC0367m8.a(i, seedlingCardOptions);
                try {
                    String pageId = newSeedlingCardOptionsA.getPageId();
                    if (pageId == null) {
                        pageId = "";
                    }
                    arrayMap.put("pageId", pageId);
                    Oh oh = Oh.b;
                    ILog.DefaultImpls.d$default(oh, TAG, strB + ",pageId:" + pageId + ",extras after put pageId", false, null, false, 0, false, null, 252, null);
                    boolean z = true;
                    if (serviceInfo.getSeedlingType() == 1) {
                        int remindLevel = newSeedlingCardOptionsA.getRemindLevel();
                        ILog.DefaultImpls.v$default(oh, TAG, strB + ",remindLevel:" + remindLevel + ",cloudRemindSwitch:" + serviceInfo.getCloudRemindSwitch(), false, null, false, 0, false, null, 252, null);
                        if (serviceInfo.getCloudRemindSwitch() != 2) {
                            z = false;
                        }
                        ILog.DefaultImpls.d$default(oh, TAG, strB + ",remindLevel:" + remindLevel + ",,cloudRemindSwitch:" + serviceInfo.getCloudRemindSwitch() + " ,isSupportStrongRemind = " + z, false, null, false, 0, false, null, 252, null);
                        if (!z && remindLevel != 0) {
                            ILog.DefaultImpls.v$default(oh, TAG, "remindLevel after handle = 0", false, null, false, 0, false, null, 252, null);
                            newSeedlingCardOptionsA.setRemindLevel(0);
                        }
                    } else {
                        ILog.DefaultImpls.d$default(oh, TAG, strB + ",seedlingType is not live", false, null, false, 0, false, null, 252, null);
                    }
                    objA = Unit.a;
                } catch (Throwable th) {
                    th = th;
                    objA = b.a(th);
                }
            } else {
                objA = null;
                newSeedlingCardOptionsA = null;
            }
        } catch (Throwable th2) {
            th = th2;
            newSeedlingCardOptionsA = null;
        }
        NewSeedlingCardOptions newSeedlingCardOptions = newSeedlingCardOptionsA;
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, TAG, com.heytap.log.a.g(strB, ",  seedlingCardOptions field error ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
        }
        Map<Integer, String> sizeToCardConfig = serviceInfo.getSizeToCardConfig();
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.a.H(sizeToCardConfig.size()));
        Iterator<T> it = sizeToCardConfig.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            String json = (String) entry.getValue();
            InterfaceC0206ge interfaceC0206ge = com.pantanal.fundation.internal.json.a.a;
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(DecisionCardConfig.class, "clazz");
            try {
                objE = ((Tb) com.pantanal.fundation.internal.json.a.a.getValue()).e(DecisionCardConfig.class, json);
            } catch (Exception e) {
                ILog.DefaultImpls.e$default(Oh.b, "JsonUtils", com.heytap.log.a.B("fromJson failed: ", e.getMessage()), false, null, false, 0, false, null, 252, null);
                objE = null;
            }
            linkedHashMap.put(key, (DecisionCardConfig) objE);
        }
        ILog.DefaultImpls.d$default(Oh.b, TAG, strB + ", const time = " + (System.currentTimeMillis() - jCurrentTimeMillis) + ",sizeToCardConfig size=" + serviceInfo.getSizeToCardConfig().size(), false, null, false, 0, false, null, 252, null);
        String serviceId = serviceInfo.getServiceId();
        int serviceType = serviceInfo.getServiceType();
        float score = serviceInfo.getScore();
        int supportEntrance = serviceInfo.getSupportEntrance();
        String initData = serviceInfo.getInitData();
        long timeStamp = serviceInfo.getTimeStamp();
        long versionCode = serviceInfo.getVersionCode();
        int iIsParamsSendToSeedling = serviceInfo.isParamsSendToSeedling();
        boolean cannotReduceRecommend = serviceInfo.getCannotReduceRecommend();
        boolean forceRebuild = serviceInfo.getForceRebuild();
        int serviceCategory = serviceInfo.getServiceCategory();
        int channelType = serviceInfo.getChannelType();
        int intentCategory = serviceInfo.getIntentCategory();
        boolean zIsGuaranteedCard = serviceInfo.isGuaranteedCard();
        int seedlingType = serviceInfo.getSeedlingType();
        String subdomain = serviceInfo.getSubdomain();
        Long intentId = serviceInfo.getIntentId();
        String policy = serviceInfo.getPolicy();
        Long instanceId = serviceInfo.getInstanceId();
        String hostPackage = serviceInfo.getHostPackage();
        Map<Integer, Integer> sizeToCardType = serviceInfo.getSizeToCardType();
        int cloudRemindSwitch = serviceInfo.getCloudRemindSwitch();
        int groupPriority = serviceInfo.getGroupPriority();
        return new ServiceInfo(serviceId, serviceType, localSizes, score, supportEntrance, initData, timeStamp, versionCode, iIsParamsSendToSeedling, cannotReduceRecommend, forceRebuild, serviceCategory, channelType, intentCategory, zIsGuaranteedCard, seedlingType, subdomain, arrayMap, intentId, policy, instanceId, newSeedlingCardOptions, hostPackage, sizeToCardType, cloudRemindSwitch, serviceInfo.getSizeToCardConfig(), linkedHashMap, groupPriority, serviceInfo.isSupportMultiInstance(), serviceInfo.getServiceInstanceId(), serviceInfo.getNeedToWaitCardData(), serviceInfo.getSceneId(), serviceInfo.getServiceLevel(), serviceInfo.isSceneFocus(), serviceInfo.getIntentPosition(), serviceInfo.getUpdateTime(), serviceInfo.getSwitchType(), serviceInfo.getBrandCode());
    }
}
