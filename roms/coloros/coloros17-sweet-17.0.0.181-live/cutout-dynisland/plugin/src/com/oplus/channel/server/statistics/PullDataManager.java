package com.oplus.channel.server.statistics;

import android.content.Context;
import android.os.Bundle;
import com.oplus.channel.server.api.IChannelStatisticsCallBack;
import com.oplus.channel.server.utils.ClientPackageUtils;
import com.oplus.channel.server.utils.LogUtil;
import com.oplus.channel.server.utils.WorkHandler;
import com.oplus.systemui.livealert.classic.origin.d;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class PullDataManager {
    private static final long BUSINESS_DELAY_TIME = 4000;
    private static final String CARD_PREFIX = "card:";
    private static final String CLIENT_SDK_VERSION_CODE = "ClientSdkVersionCode";
    private static final String CLIENT_VERSION_CODE = "ClientVersionCode";
    private static final int JSON = 2;
    private static final int RULES_CLIENT_AND_STATE = 1;
    private static final int RULES_WIDGETCODE = 3;
    private static final int RULES_WIDGETCODE_AND_STATE = 2;
    private static final String TAG = "PullDataManager";
    private static IChannelStatisticsCallBack statisticsCallBack;
    public static final PullDataManager INSTANCE = new PullDataManager();
    private static final ConcurrentHashMap<String, RequestActionData> pullDataStateMap = new ConcurrentHashMap<>();

    /* JADX INFO: loaded from: classes2.dex */
    public static final class RequestState {
        public static final int CREATE_CHANNEL_SUCCESS = 2;
        public static final RequestState INSTANCE = new RequestState();
        public static final int REGISTER = 0;
        public static final int START_CALL_PROVIDER = 1;
        public static final int UNINITIALIZED = -1;

        private RequestState() {
        }
    }

    private PullDataManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: createChannelState$lambda-1$lambda-0, reason: not valid java name */
    public static final void m13createChannelState$lambda1$lambda0(RequestActionData it, Context context, String clientPackage) {
        Intrinsics.checkNotNullParameter(it, "$it");
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(clientPackage, "$clientPackage");
        LogUtil.d(TAG, Intrinsics.stringPlus("createChannelState not receive uidata ", it.getWidgetCode()));
        IChannelStatisticsCallBack iChannelStatisticsCallBack = statisticsCallBack;
        if (iChannelStatisticsCallBack != null) {
            iChannelStatisticsCallBack.onReceiveUIDataError(WidgetCodeTranslaterKt.getWidgetCodeCardType(it.getWidgetCode()), INSTANCE.getExtras(context, clientPackage));
        }
        INSTANCE.removePullDataStateMap(it.getRequestData());
    }

    private final RequestActionData findMapValue(int i, String str, String str2, Integer num) {
        Iterator<Map.Entry<String, RequestActionData>> it = pullDataStateMap.entrySet().iterator();
        while (it.hasNext()) {
            RequestActionData value = it.next().getValue();
            if (i != 1) {
                if (i != 2) {
                    if (i == 3 && Intrinsics.areEqual(str, value.getWidgetCode())) {
                        return value;
                    }
                } else if (Intrinsics.areEqual(str, value.getWidgetCode())) {
                    int requestState = value.getRequestState();
                    if (num != null && requestState == num.intValue()) {
                        return value;
                    }
                } else {
                    continue;
                }
            } else if (Intrinsics.areEqual(str2, value.getClientPuller())) {
                int requestState2 = value.getRequestState();
                if (num != null && requestState2 == num.intValue()) {
                    return value;
                }
            } else {
                continue;
            }
        }
        return null;
    }

    public static /* synthetic */ RequestActionData findMapValue$default(PullDataManager pullDataManager, int i, String str, String str2, Integer num, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = "";
        }
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        return pullDataManager.findMapValue(i, str, str2, num);
    }

    private final Bundle getExtras(Context context, String str) {
        Bundle bundle = new Bundle();
        bundle.putString(CLIENT_VERSION_CODE, ClientPackageUtils.getClientVersionCode(context, str));
        bundle.putString(CLIENT_SDK_VERSION_CODE, ClientPackageUtils.getClientSdkVersionCode(context, str));
        return bundle;
    }

    private final void removePullDataByWidgetCode(String str) {
        RequestActionData requestActionDataFindMapValue$default = findMapValue$default(this, 3, str, null, null, 4, null);
        if (requestActionDataFindMapValue$default == null) {
            return;
        }
        INSTANCE.removePullDataStateMap(requestActionDataFindMapValue$default.getRequestData());
        LogUtil.d(TAG, Intrinsics.stringPlus("removePullDataByWidgetCode: remove pullDataStateMap = ", str));
    }

    private final void removePullDataStateMap(String str) {
        Runnable runnable;
        ConcurrentHashMap<String, RequestActionData> concurrentHashMap = pullDataStateMap;
        if (concurrentHashMap.containsKey(str)) {
            RequestActionData requestActionData = concurrentHashMap.get(str);
            if (requestActionData != null && (runnable = requestActionData.getRunnable()) != null) {
                WorkHandler.Companion.getInstance().removeCallbacks(runnable);
            }
            concurrentHashMap.remove(str);
            LogUtil.d(TAG, Intrinsics.stringPlus("removePullDataStateMap: remove pullDataStateMap = ", str));
        }
    }

    public final void bindWidgetCodeAndClientPuller(byte[] requestData, String clientPuller) {
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        Intrinsics.checkNotNullParameter(clientPuller, "clientPuller");
        String str = new String(requestData, Charsets.UTF_8);
        ConcurrentHashMap<String, RequestActionData> concurrentHashMap = pullDataStateMap;
        RequestActionData requestActionData = concurrentHashMap.get(str);
        if (requestActionData != null && requestActionData.getRequestState() == 0) {
            StringBuilder sb = new StringBuilder("bindWidgetCodeAndClientPuller: widgetCode = ");
            RequestActionData requestActionData2 = concurrentHashMap.get(str);
            sb.append((Object) (requestActionData2 == null ? null : requestActionData2.getWidgetCode()));
            sb.append(" clientPuller = ");
            sb.append(clientPuller);
            LogUtil.d(TAG, sb.toString());
            RequestActionData requestActionData3 = concurrentHashMap.get(str);
            if (requestActionData3 != null) {
                requestActionData3.setClientPuller(clientPuller);
            }
            RequestActionData requestActionData4 = concurrentHashMap.get(str);
            if (requestActionData4 == null) {
                return;
            }
            requestActionData4.setRequestState(1);
        }
    }

    public final void createChannelState(Context context, String clientPuller, boolean z, String clientPackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientPuller, "clientPuller");
        Intrinsics.checkNotNullParameter(clientPackage, "clientPackage");
        RequestActionData requestActionDataFindMapValue$default = findMapValue$default(this, 1, null, clientPuller, 1, 2, null);
        if (requestActionDataFindMapValue$default == null) {
            return;
        }
        if (z) {
            d dVar = new d(requestActionDataFindMapValue$default, context, clientPackage, 8);
            requestActionDataFindMapValue$default.setRunnable(dVar);
            WorkHandler.Companion.getInstance().postDelayed(dVar, BUSINESS_DELAY_TIME);
            requestActionDataFindMapValue$default.setRequestState(2);
            LogUtil.d(TAG, Intrinsics.stringPlus("createChannelState start runnable ", requestActionDataFindMapValue$default.getWidgetCode()));
            return;
        }
        PullDataManager pullDataManager = INSTANCE;
        pullDataManager.removePullDataStateMap(requestActionDataFindMapValue$default.getRequestData());
        IChannelStatisticsCallBack iChannelStatisticsCallBack = statisticsCallBack;
        if (iChannelStatisticsCallBack != null) {
            iChannelStatisticsCallBack.onCreateChannelError(WidgetCodeTranslaterKt.getWidgetCodeCardType(requestActionDataFindMapValue$default.getWidgetCode()), pullDataManager.getExtras(context, clientPackage));
        }
        LogUtil.d(TAG, Intrinsics.stringPlus("createChannelState createChannelError ", requestActionDataFindMapValue$default.getWidgetCode()));
    }

    public final void receiveUIDataState(String callbackId) {
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        RequestActionData requestActionDataFindMapValue$default = findMapValue$default(this, 2, StringsKt.p(callbackId, CARD_PREFIX) ? StringsKt.B(callbackId, CARD_PREFIX, "") : "", null, 2, 4, null);
        if (requestActionDataFindMapValue$default == null) {
            return;
        }
        LogUtil.d(TAG, Intrinsics.stringPlus("receiveUIDataState: callbackId = ", callbackId));
        INSTANCE.removePullDataStateMap(requestActionDataFindMapValue$default.getRequestData());
    }

    public final void registerOrRemovePullData(String callbackId, Map<String, String> map, byte[] requestData, int i) {
        int iHashCode;
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        String strB = StringsKt.p(callbackId, CARD_PREFIX) ? StringsKt.B(callbackId, CARD_PREFIX, "") : "";
        String str = map == null ? null : map.get("life_circle");
        if (2 == i) {
            String str2 = new String(requestData, Charsets.UTF_8);
            if (str != null && ((iHashCode = str.hashCode()) == 106440182 ? str.equals("pause") : iHashCode == 901853107 ? str.equals("unsubscribed") : iHashCode == 1557372922 && str.equals("destroy"))) {
                removePullDataByWidgetCode(strB);
            }
            if (Intrinsics.areEqual(str, "subscribed")) {
                pullDataStateMap.put(str2, new RequestActionData(strB, str, str2, 0, null, null, 48, null));
                LogUtil.d(TAG, Intrinsics.stringPlus("registerOrRemovePullData: add to pullDataStateMap = ", strB));
            }
        }
    }

    public final void registerStatisticsCallBack(IChannelStatisticsCallBack callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (statisticsCallBack == null) {
            statisticsCallBack = callBack;
        }
    }

    public final void unregisterStatisticsCallBack() {
        if (statisticsCallBack != null) {
            statisticsCallBack = null;
        }
    }
}
