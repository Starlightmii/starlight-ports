package pantanal.app.bean;

import com.heytap.log.a;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.utils.Constants;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0567td;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.M5;
import com.oplus.systemui.plugins.r8.Oh;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import pantanal.decision.ServiceInfo;

/* JADX INFO: loaded from: classes.dex */
public final class CardViewInfoKt {
    public static final String ACTION_KEY_PAGE_ID = "page_id";
    public static final String ACTION_VERSION_CODE = "upk_version_code";
    public static final String CREATE_BUSINESS_DATA = "business_data";
    public static final String KEY_CARD_UI_DATA = "systemInitData";
    public static final String OBSERVE_KEY_CARD_CREATE_TYPE = "card_create_type";
    public static final String OBSERVE_KEY_CARD_ENTRANCE = "seedling_entrance";
    public static final String OBSERVE_KEY_CARD_SIZE = "card_size";
    public static final String OBSERVE_KEY_CARD_UNIQUE_KEY = "card_unique_key";
    public static final String OBSERVE_KEY_IS_SUPPORT_MULTI_INSTANCE = "is_support_multi_instance";
    public static final String OBSERVE_KEY_SERVICE_ID = "service_id";
    public static final String OBSERVE_KEY_SERVICE_INSTANCE_ID = "service_instance_id";
    public static final String TAG = "CardViewInfo";

    public static final String buildLogPreMsg(CardViewInfo cardViewInfo) {
        Intrinsics.checkNotNullParameter(cardViewInfo, "<this>");
        Entrance entrance = cardViewInfo.getEntrance();
        String strGenerateUniqueCardKey = generateUniqueCardKey(cardViewInfo);
        String serviceId = cardViewInfo.getServiceId();
        StringBuilder sb = new StringBuilder("entrance:");
        sb.append(entrance);
        sb.append(",cardTag:[");
        sb.append(strGenerateUniqueCardKey);
        sb.append("&_serviceId=");
        return a.j(sb, serviceId, "]");
    }

    public static final CardViewInfo generateDefaultCardViewInfo(CardViewInfo cardViewInfo, Entrance entrance, int i, CardCategory category) {
        Intrinsics.checkNotNullParameter(cardViewInfo, "<this>");
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        Intrinsics.checkNotNullParameter(category, "category");
        return new CardViewInfo(entrance, i, -1, -1, category, -1, AbstractC0324kl.B(-1), 0, null, 0, 0, null, false, false, null, false, 0L, false, false, null, null, false, "", "", null, null, 0, 0, null, null, null, false, false, false, null, false, -14680192, 15, null);
    }

    public static final String generateUniqueCardKey(CardViewInfo cardViewInfo) {
        Intrinsics.checkNotNullParameter(cardViewInfo, "<this>");
        return cardViewInfo.getType() + "&" + cardViewInfo.getCardId() + "&" + cardViewInfo.getHostId();
    }

    private static final int getDataChannelSize(int i) {
        if (i == 1 || i == 2 || i == 3 || i == 5 || i == 6) {
            return i;
        }
        return 1000;
    }

    public static final M5 getLoadEvent(CardViewInfo cardViewInfo) {
        Intrinsics.checkNotNullParameter(cardViewInfo, "<this>");
        return com.pantanal.fundation.internal.track.a.f.i().b(cardViewInfo.getType(), CardCategoryKt.toCategoryInt(cardViewInfo.getCardCategory()), cardViewInfo.getCardId(), cardViewInfo.getServiceId(), cardViewInfo.getHostId(), cardViewInfo.getEntrance().getEntranceType());
    }

    public static final JSONObject getObserveParamsJSONObject(CardViewInfo cardViewInfo, String cardUniqueKey) throws JSONException {
        Map<Integer, String> sizeToCardConfig;
        String str;
        Intrinsics.checkNotNullParameter(cardViewInfo, "<this>");
        Intrinsics.checkNotNullParameter(cardUniqueKey, "cardUniqueKey");
        Integer num = (Integer) L6.c0(cardViewInfo.getSizeList());
        int iIntValue = num != null ? num.intValue() : 1000;
        if (iIntValue == 1000) {
            ILog.DefaultImpls.e$default(Oh.b, TAG, "getObserveParamsJSONObject error, size is default size:" + iIntValue + ", sizeList:" + cardViewInfo.getSizeList(), false, null, false, 0, false, null, 252, null);
        }
        cardViewInfo.setSizeCode(getDataChannelSize(iIntValue));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(OBSERVE_KEY_CARD_UNIQUE_KEY, cardUniqueKey);
        jSONObject.put("service_id", cardViewInfo.getServiceId());
        jSONObject.put(OBSERVE_KEY_CARD_SIZE, cardViewInfo.getSizeCode());
        jSONObject.put(OBSERVE_KEY_CARD_CREATE_TYPE, EntranceKt.toCreateType(cardViewInfo.isRecommend()));
        jSONObject.put(OBSERVE_KEY_CARD_ENTRANCE, cardViewInfo.getEntrance().getEntranceType());
        ServiceInfo serviceInfo = cardViewInfo.getServiceInfo();
        if (serviceInfo != null && (sizeToCardConfig = serviceInfo.getSizeToCardConfig()) != null && (str = sizeToCardConfig.get(Integer.valueOf(iIntValue))) != null) {
            jSONObject.put(Constants.DECISION_CARD_CONFIG, str);
        }
        jSONObject.put("SecondTermTraceContext", (Object) null);
        jSONObject.put(OBSERVE_KEY_SERVICE_INSTANCE_ID, cardViewInfo.getServiceInstanceId());
        jSONObject.put(OBSERVE_KEY_IS_SUPPORT_MULTI_INSTANCE, cardViewInfo.isSupportMultiInstance());
        ILog.DefaultImpls.v$default(Oh.b, TAG, "getObserveParamsJSONObject, " + jSONObject, false, null, false, 0, false, null, 252, null);
        return jSONObject;
    }

    public static final String toUTraceIntentString(CardViewInfo cardViewInfo) {
        Intrinsics.checkNotNullParameter(cardViewInfo, "<this>");
        Entrance entrance = cardViewInfo.getEntrance();
        String serviceId = cardViewInfo.getServiceId();
        int type = cardViewInfo.getType();
        int hostId = cardViewInfo.getHostId();
        int cardId = cardViewInfo.getCardId();
        int size = cardViewInfo.getSize();
        List<Integer> sizeList = cardViewInfo.getSizeList();
        int length = cardViewInfo.getInitData().length();
        String strA = AbstractC0567td.a(cardViewInfo.getInitData());
        String strName = cardViewInfo.getCardCategory().name();
        StringBuilder sb = new StringBuilder("CardViewInfo[entrance:");
        sb.append(entrance);
        sb.append("; serviceId:");
        sb.append(serviceId);
        sb.append("; cardType:");
        a.x(sb, type, ";hostId:", hostId, ";cardId:");
        a.x(sb, cardId, "; size:", size, "; sizeList:");
        sb.append(sizeList);
        sb.append("; initDataSize:");
        sb.append(length);
        sb.append(";policyName:");
        sb.append(strA);
        sb.append("; cardCategory:");
        sb.append(strName);
        sb.append("]");
        return sb.toString();
    }
}
