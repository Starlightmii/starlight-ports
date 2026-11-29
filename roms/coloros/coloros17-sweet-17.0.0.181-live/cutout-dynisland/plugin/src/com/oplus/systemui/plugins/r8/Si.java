package com.oplus.systemui.plugins.r8;

import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.seedling.NewSeedlingCardOptions;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;
import pantanal.app.bean.CardViewInfo;
import pantanal.app.bean.CardViewInfoKt;
import pantanal.app.bean.Entrance;
import pantanal.app.bean.PantanalUIData;
import pantanal.app.nano.CardActionProto;
import pantanal.app.nano.UIDataProto;
import pantanal.internal.datachannel.CardAction;

/* JADX INFO: loaded from: classes.dex */
public abstract class Si {
    public static final SeedlingUIData a(byte[] bArr, Entrance entrance) {
        NewSeedlingCardOptions newSeedlingCardOptionsB;
        String data = new String(bArr, Charsets.UTF_8);
        Oh oh = Oh.b;
        ILog.DefaultImpls.v$default(oh, "CardManagerProxy", AbstractC0517rj.h(data.length(), "parseJson PantanalUIData.data = "), false, data, false, 0, false, null, 244, null);
        int entranceType = entrance.getEntranceType();
        Intrinsics.checkNotNullParameter(data, "data");
        JSONObject jSONObjectC = AbstractC0367m8.c(data);
        JSONObject jSONObject = null;
        if (jSONObjectC == null || jSONObjectC.isNull("options")) {
            ILog.DefaultImpls.d$default(oh, "DataUtils", "has no key:options or value is null", false, null, false, 0, false, null, 252, null);
        } else {
            Object objOpt = jSONObjectC.opt("options");
            if (objOpt instanceof JSONObject) {
                jSONObject = (JSONObject) objOpt;
            }
        }
        if (jSONObject == null) {
            ILog.DefaultImpls.w$default(oh, "DataUtils", AbstractC0517rj.h(data.length(), "parseData fail, because optionsObject is null. data.length:"), false, null, false, 0, false, null, 252, null);
            newSeedlingCardOptionsB = new NewSeedlingCardOptions(null, false, null, false, null, null, null, null, null, null, null, 0, false, null, null, null, false, 131071, null);
        } else {
            ILog.DefaultImpls.v$default(oh, "DataUtils", "parseData optionsObject:" + jSONObject, false, null, false, 0, false, null, 252, null);
            newSeedlingCardOptionsB = AbstractC0367m8.b(jSONObject, entranceType);
        }
        boolean zIsMilestone = newSeedlingCardOptionsB.isMilestone();
        Integer grade = newSeedlingCardOptionsB.getGrade();
        SeedlingUIData seedlingUIData = new SeedlingUIData(null, null, null, zIsMilestone, grade != null ? grade.intValue() : -1, newSeedlingCardOptionsB.getShouldShow(), newSeedlingCardOptionsB.isRequestShowPanel(), null, null, null, newSeedlingCardOptionsB.getNotificationIdList(), newSeedlingCardOptionsB.getShowHostMap(), newSeedlingCardOptionsB.getDataSourcePkgName(), newSeedlingCardOptionsB.getRequestHideStatusBar(), newSeedlingCardOptionsB.getLockScreenShowHostMap(), newSeedlingCardOptionsB.getCancelPanelActionConfig(), newSeedlingCardOptionsB.getPanelActionConfigMap(), newSeedlingCardOptionsB.getControlAction(), newSeedlingCardOptionsB.getRemindLevel(), newSeedlingCardOptionsB.getShouldFocus(), newSeedlingCardOptionsB.getFocusTimestamp(), newSeedlingCardOptionsB.getExtensibleActionMap(), null, null, null, null, null, 130024320, null);
        seedlingUIData.setData(bArr);
        return seedlingUIData;
    }

    public static final CardActionProto b(CardAction cardAction, int i, int i2, int i3, CardViewInfo cardViewInfo, String cardUniqueKeyWithSubKey) {
        Intrinsics.checkNotNullParameter(cardAction, "<this>");
        Intrinsics.checkNotNullParameter(cardUniqueKeyWithSubKey, "cardUniqueKeyWithSubKey");
        CardActionProto cardActionProto = new CardActionProto();
        cardActionProto.action = cardAction.getAction();
        cardActionProto.cardId = i2;
        cardActionProto.cardType = i;
        cardActionProto.hostId = i3;
        ArrayList arrayList = new ArrayList();
        ConcurrentHashMap<String, String> param = cardAction.getParam();
        if (param != null) {
            param.put(CardViewInfoKt.OBSERVE_KEY_CARD_UNIQUE_KEY, cardUniqueKeyWithSubKey);
        }
        if (cardViewInfo != null) {
            ConcurrentHashMap<String, String> param2 = cardAction.getParam();
            if (param2 != null) {
                param2.put(CardViewInfoKt.OBSERVE_KEY_IS_SUPPORT_MULTI_INSTANCE, String.valueOf(cardViewInfo.isSupportMultiInstance()));
            }
            ConcurrentHashMap<String, String> param3 = cardAction.getParam();
            if (param3 != null) {
                param3.put(CardViewInfoKt.OBSERVE_KEY_SERVICE_INSTANCE_ID, cardViewInfo.getServiceInstanceId());
            }
        }
        ConcurrentHashMap<String, String> param4 = cardAction.getParam();
        if (param4 != null) {
            for (Map.Entry<String, String> entry : param4.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                CardActionProto.ParamEntry paramEntry = new CardActionProto.ParamEntry();
                paramEntry.key = key;
                paramEntry.value = value;
                arrayList.add(paramEntry);
            }
        }
        cardActionProto.param = (CardActionProto.ParamEntry[]) arrayList.toArray(new CardActionProto.ParamEntry[0]);
        return cardActionProto;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0057  */
    /* JADX WARN: Code duplicated, block: B:22:0x00ca  */
    public static final void c(UIDataProto uIDataProto, Entrance entrance, int i, boolean z, Function1 cb) {
        HashMap map;
        String str;
        Object objA;
        Intrinsics.checkNotNullParameter(uIDataProto, "<this>");
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        Intrinsics.checkNotNullParameter(cb, "cb");
        UIDataProto.IdMapsEntry[] idMapsEntryArr = uIDataProto.idMaps;
        if (idMapsEntryArr != null) {
            Intrinsics.checkNotNullExpressionValue(idMapsEntryArr, "this.idMaps");
            if (idMapsEntryArr.length == 0) {
                map = null;
            } else {
                UIDataProto.IdMapsEntry[] idMapsEntryArr2 = uIDataProto.idMaps;
                Intrinsics.checkNotNullExpressionValue(idMapsEntryArr2, "this.idMaps");
                HashMap map2 = null;
                for (UIDataProto.IdMapsEntry idMapsEntry : AbstractC0423o8.b(idMapsEntryArr2)) {
                    HashMap map3 = new HashMap();
                    String str2 = idMapsEntry.key;
                    Intrinsics.checkNotNullExpressionValue(str2, "it.key");
                    map3.put(str2, Integer.valueOf(idMapsEntry.value));
                    map2 = map3;
                }
                map = map2;
            }
        } else {
            map = null;
        }
        byte[] data = uIDataProto.data;
        String str3 = uIDataProto.name;
        long j = uIDataProto.version;
        int i2 = uIDataProto.themeId;
        byte[] bArr = uIDataProto.value;
        boolean z2 = uIDataProto.forceChangeCardUI;
        String layoutName = uIDataProto.layoutName;
        String extraMsg = uIDataProto.extraMsg;
        ILog.DefaultImpls.v$default(Oh.b, "CardManagerProxy", "toUiData entrance:" + entrance + " cardType:" + i + " shouldParseSeedlingUIData:" + z, false, null, false, 0, false, null, 252, null);
        Intrinsics.checkNotNullExpressionValue(data, "data");
        JSONObject jSONObjectC = AbstractC0367m8.c(new String(data, Charsets.UTF_8));
        if (jSONObjectC == null || jSONObjectC.isNull(CardViewInfoKt.OBSERVE_KEY_CARD_UNIQUE_KEY)) {
            str = "";
        } else {
            Object objOpt = jSONObjectC.opt(CardViewInfoKt.OBSERVE_KEY_CARD_UNIQUE_KEY);
            if (!(objOpt instanceof String)) {
                objOpt = null;
            }
            String str4 = (String) objOpt;
            if (str4 == null) {
                str = "";
            } else {
                str = str4;
            }
        }
        Long lValueOf = Long.valueOf(j);
        Integer numValueOf = Integer.valueOf(i2);
        Intrinsics.checkNotNullExpressionValue(layoutName, "layoutName");
        Intrinsics.checkNotNullExpressionValue(extraMsg, "extraMsg");
        PantanalUIData pantanalUIData = new PantanalUIData(data, i, map, str3, lValueOf, numValueOf, bArr, z2, layoutName, extraMsg, null, str);
        if (!z) {
            cb.invoke(pantanalUIData);
            return;
        }
        try {
            cb.invoke(new PantanalUIData(data, i, map, str3, Long.valueOf(j), Integer.valueOf(i2), bArr, z2, layoutName, extraMsg, a(data, entrance), str));
            objA = Unit.a;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, "CardManagerProxy", com.heytap.log.a.B("parse seedlingUIDataToEntrance error = ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
            cb.invoke(pantanalUIData);
        }
    }
}
