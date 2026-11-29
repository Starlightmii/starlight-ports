package com.oplus.systemui.plugins.shared.data.parse;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.service.notification.StatusBarNotification;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.pantanal.plugin.PluginFileUtilsKt;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0547sl;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.shared.data.model.LACapsuleSectionStyle;
import com.oplus.systemui.plugins.shared.data.model.LACardSectionStyle;
import com.oplus.systemui.plugins.shared.data.model.LayoutAlign;
import com.oplus.systemui.plugins.shared.template.component.model.C0857m;
import com.oplus.systemui.plugins.shared.template.component.model.C0859o;
import com.oplus.systemui.plugins.shared.template.component.model.DividerLabelsLayout;
import com.oplus.systemui.plugins.shared.template.component.model.DividerType;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0856l;
import com.oplus.systemui.plugins.shared.template.component.model.L;
import com.oplus.systemui.plugins.shared.template.component.model.O;
import com.oplus.utrace.db.UTraceSQLiteHelperKt;
import com.oplus.utrace.lib.HLogConst;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class n extends v {
    public final Context a;
    public final Context b;
    public final InterfaceC0206ge c;

    public n(Context context, Context hostContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        this.a = context;
        this.b = hostContext;
        this.c = kotlin.a.b(new com.oplus.systemui.plugins.seedling.notification.rule.c(11));
    }

    @Override // com.oplus.systemui.plugins.shared.data.parse.v
    public final com.oplus.systemui.plugins.shared.data.model.c b(StatusBarNotification statusBarNotification, LinkedHashMap dataRepo) {
        com.oplus.systemui.plugins.shared.template.component.model.r rVarB;
        JSONObject jSONObjectOptJSONObject;
        L lE;
        Pair pair;
        LiveAreaType liveAreaType;
        i iVar;
        L lE2;
        StatusBarNotification data = statusBarNotification;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dataRepo, "dataRepo");
        String string = data.getNotification().extras.getString("oplus.livealert.capsule");
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "context");
        Context hostContext = this.b;
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        i iVar2 = new i(context, hostContext);
        o oVar = iVar2.f;
        if (string == null || string.length() <= 0) {
            String string2 = data.getNotification().extras.getString("oplus.livealert.card");
            if (string2 == null) {
                return null;
            }
            com.oplus.systemui.plugins.common.util.o.d("Template", "LA-CustomUiParser", null, new k(string2, 1), 4);
            JSONObject capsuleData = new JSONObject(string2).optJSONObject("primaryData");
            if (capsuleData == null) {
                int i = CustomUIParseException.b;
                throw com.heytap.log.core.bean.b.D("capsuleTemplateData", "primaryData", "no capsuleData in extras, fallback from card.primaryData");
            }
            if (!Intrinsics.areEqual(capsuleData.optString(UTraceSQLiteHelperKt.COL_TYPE), "t_standard")) {
                int i2 = CustomUIParseException.b;
                throw com.heytap.log.core.bean.b.E("capsuleTemplateData", "unsupported fallback primaryData type, only t_standard is supported", "actual=" + capsuleData.optString(UTraceSQLiteHelperKt.COL_TYPE));
            }
            LiveAreaType areaType = LiveAreaType.b;
            Intrinsics.checkNotNullParameter(capsuleData, "capsuleData");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(areaType, "areaType");
            JSONObject jSONObjectOptJSONObject2 = capsuleData.optJSONObject("title");
            JSONObject jSONObjectOptJSONObject3 = capsuleData.optJSONObject("icon");
            com.oplus.systemui.plugins.shared.data.model.d dVar = new com.oplus.systemui.plugins.shared.data.model.d(LACapsuleSectionStyle.c, kotlin.collections.a.I(new Pair("pic", jSONObjectOptJSONObject3 != null ? iVar2.e(jSONObjectOptJSONObject3, data, null, areaType) : null)));
            com.oplus.systemui.plugins.shared.template.component.model.r rVarB2 = jSONObjectOptJSONObject2 != null ? iVar2.b(jSONObjectOptJSONObject2, data, areaType, oVar.h, 0) : null;
            LACapsuleSectionStyle lACapsuleSectionStyle = LACapsuleSectionStyle.d;
            if (rVarB2 != null) {
                InterfaceC0206ge interfaceC0206ge = f.a;
                rVarB = f.b(rVarB2, oVar.h);
            } else {
                rVarB = null;
            }
            return i(new Pair(dVar, new com.oplus.systemui.plugins.shared.data.model.d(lACapsuleSectionStyle, kotlin.collections.a.I(new Pair("title", rVarB)))), data, dataRepo, null);
        }
        com.oplus.systemui.plugins.common.util.o.d("Template", "LA-CustomUiParser", null, new k(string, 0), 4);
        JSONObject capsuleData2 = new JSONObject(string).optJSONObject("capsuleData");
        JSONObject jSONObjectOptJSONObject4 = new JSONObject(string).optJSONObject("attr");
        String strOptString = capsuleData2 != null ? capsuleData2.optString(UTraceSQLiteHelperKt.COL_TYPE) : null;
        if (Intrinsics.areEqual(strOptString, "t_sym")) {
            LiveAreaType areaType2 = LiveAreaType.b;
            Intrinsics.checkNotNullParameter(capsuleData2, "capsuleData");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(dataRepo, "dataRepo");
            Intrinsics.checkNotNullParameter(areaType2, "areaType");
            com.oplus.systemui.plugins.shared.data.model.d dVarK = i.k(iVar2, capsuleData2, data, dataRepo);
            JSONObject jSONObjectOptJSONObject5 = capsuleData2.optJSONObject("lastContent");
            JSONObject jSONObjectOptJSONObject6 = capsuleData2.optJSONObject("lastTitle");
            JSONObject jSONObjectOptJSONObject7 = capsuleData2.optJSONObject("lastIcon");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (jSONObjectOptJSONObject7 != null && (lE2 = iVar2.e(jSONObjectOptJSONObject7, data, null, areaType2)) != null) {
                linkedHashMap.put("pic", lE2);
            }
            if (jSONObjectOptJSONObject6 != null) {
                liveAreaType = areaType2;
                C0859o c0859o = oVar.h;
                iVar = iVar2;
                linkedHashMap.put("title", iVar.b(jSONObjectOptJSONObject6, data, liveAreaType, c0859o, 0));
            } else {
                liveAreaType = areaType2;
                iVar = iVar2;
            }
            if (jSONObjectOptJSONObject5 != null) {
                data = statusBarNotification;
                linkedHashMap.put("content", iVar.b(jSONObjectOptJSONObject5, data, liveAreaType, oVar.i, 0));
            } else {
                data = statusBarNotification;
            }
            pair = new Pair(dVarK, new com.oplus.systemui.plugins.shared.data.model.d(LACapsuleSectionStyle.d, linkedHashMap));
        } else {
            if (!Intrinsics.areEqual(strOptString, "t_sym_action")) {
                int i3 = CustomUIParseException.b;
                throw com.heytap.log.core.bean.b.E("capsuleTemplateData", "unknown capsule layout type", "type=" + strOptString);
            }
            LiveAreaType areaType3 = LiveAreaType.b;
            Intrinsics.checkNotNullParameter(capsuleData2, "capsuleData");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(dataRepo, "dataRepo");
            Intrinsics.checkNotNullParameter(areaType3, "areaType");
            com.oplus.systemui.plugins.shared.data.model.d dVarK2 = i.k(iVar2, capsuleData2, data, dataRepo);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            JSONArray jSONArrayOptJSONArray = capsuleData2.optJSONArray("lastIcons");
            C0857m c0857mA = iVar2.a(capsuleData2, "lastBtns", data, areaType3);
            if (c0857mA != null) {
                linkedHashMap2.put("buttonList", c0857mA);
            } else if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0 && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null && (lE = iVar2.e(jSONObjectOptJSONObject, data, null, areaType3)) != null) {
                linkedHashMap2.put("picModule", lE);
            }
            pair = new Pair(dVarK2, new com.oplus.systemui.plugins.shared.data.model.d(LACapsuleSectionStyle.e, linkedHashMap2));
        }
        return i(pair, data, dataRepo, jSONObjectOptJSONObject4);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x022e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0230  */
    /* JADX WARN: Code duplicated, block: B:105:0x0237  */
    /* JADX WARN: Code duplicated, block: B:106:0x023e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0241  */
    /* JADX WARN: Code duplicated, block: B:110:0x0260  */
    /* JADX WARN: Code duplicated, block: B:112:0x0265  */
    /* JADX WARN: Code duplicated, block: B:115:0x026c  */
    /* JADX WARN: Code duplicated, block: B:117:0x0288  */
    /* JADX WARN: Code duplicated, block: B:120:0x0293  */
    /* JADX WARN: Code duplicated, block: B:121:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:124:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:126:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:127:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:130:0x02df  */
    /* JADX WARN: Code duplicated, block: B:132:0x02ee A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:137:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:140:0x0322  */
    /* JADX WARN: Code duplicated, block: B:142:0x032f  */
    /* JADX WARN: Code duplicated, block: B:144:0x0337 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:146:0x033c  */
    /* JADX WARN: Code duplicated, block: B:148:0x033f  */
    /* JADX WARN: Code duplicated, block: B:150:0x0348  */
    /* JADX WARN: Code duplicated, block: B:152:0x0350 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:154:0x0355  */
    /* JADX WARN: Code duplicated, block: B:156:0x0358  */
    /* JADX WARN: Code duplicated, block: B:158:0x035e  */
    /* JADX WARN: Code duplicated, block: B:162:0x0368  */
    /* JADX WARN: Code duplicated, block: B:163:0x0398  */
    /* JADX WARN: Code duplicated, block: B:164:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:167:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:183:0x042a  */
    /* JADX WARN: Code duplicated, block: B:185:0x0453  */
    /* JADX WARN: Code duplicated, block: B:187:0x046b  */
    /* JADX WARN: Code duplicated, block: B:190:0x048c  */
    /* JADX WARN: Code duplicated, block: B:192:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:194:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:197:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:210:0x0539  */
    /* JADX WARN: Code duplicated, block: B:212:0x054c  */
    /* JADX WARN: Code duplicated, block: B:223:0x0595  */
    /* JADX WARN: Code duplicated, block: B:227:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:229:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:230:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:233:0x060c  */
    /* JADX WARN: Code duplicated, block: B:234:0x060f  */
    /* JADX WARN: Code duplicated, block: B:235:0x0613  */
    /* JADX WARN: Code duplicated, block: B:238:0x061f  */
    /* JADX WARN: Code duplicated, block: B:241:0x062b  */
    /* JADX WARN: Code duplicated, block: B:244:0x0636  */
    /* JADX WARN: Code duplicated, block: B:247:0x0641  */
    /* JADX WARN: Code duplicated, block: B:250:0x064a  */
    /* JADX WARN: Code duplicated, block: B:253:0x0655 A[PHI: r33
      0x0655: PHI (r33v13 java.lang.String) = (r33v8 java.lang.String), (r33v27 java.lang.String) binds: [B:251:0x0652, B:236:0x061b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:255:0x065a  */
    /* JADX WARN: Code duplicated, block: B:258:0x0665 A[PHI: r33
      0x0665: PHI (r33v12 java.lang.String) = (r33v7 java.lang.String), (r33v26 java.lang.String) binds: [B:256:0x0662, B:239:0x0627] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:259:0x0668  */
    /* JADX WARN: Code duplicated, block: B:262:0x0673 A[PHI: r33
      0x0673: PHI (r33v9 java.lang.String) = (r33v6 java.lang.String), (r33v23 java.lang.String) binds: [B:260:0x0670, B:248:0x0647] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:263:0x0676  */
    /* JADX WARN: Code duplicated, block: B:266:0x0681 A[PHI: r33
      0x0681: PHI (r33v10 java.lang.String) = (r33v5 java.lang.String), (r33v24 java.lang.String) binds: [B:264:0x067e, B:245:0x063e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:267:0x0684  */
    /* JADX WARN: Code duplicated, block: B:269:0x068e A[PHI: r33
      0x068e: PHI (r33v22 java.lang.String) = 
      (r33v4 java.lang.String)
      (r33v5 java.lang.String)
      (r33v6 java.lang.String)
      (r33v7 java.lang.String)
      (r33v8 java.lang.String)
      (r33v23 java.lang.String)
      (r33v24 java.lang.String)
      (r33v25 java.lang.String)
      (r33v26 java.lang.String)
      (r33v27 java.lang.String)
      (r33v28 java.lang.String)
     binds: [B:268:0x068c, B:264:0x067e, B:260:0x0670, B:256:0x0662, B:251:0x0652, B:248:0x0647, B:245:0x063e, B:242:0x0633, B:239:0x0627, B:236:0x061b, B:234:0x060f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:270:0x0691 A[PHI: r33
      0x0691: PHI (r33v11 java.lang.String) = (r33v4 java.lang.String), (r33v25 java.lang.String) binds: [B:268:0x068c, B:242:0x0633] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:273:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:276:0x06e4  */
    /* JADX WARN: Code duplicated, block: B:278:0x06f2  */
    /* JADX WARN: Code duplicated, block: B:280:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:282:0x0727  */
    /* JADX WARN: Code duplicated, block: B:286:0x07af  */
    /* JADX WARN: Code duplicated, block: B:289:0x07c0  */
    /* JADX WARN: Code duplicated, block: B:290:0x07ca  */
    /* JADX WARN: Code duplicated, block: B:293:0x07d3  */
    /* JADX WARN: Code duplicated, block: B:295:0x07d8  */
    /* JADX WARN: Code duplicated, block: B:298:0x07fd  */
    /* JADX WARN: Code duplicated, block: B:300:0x0803  */
    /* JADX WARN: Code duplicated, block: B:302:0x080a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:303:0x080c  */
    /* JADX WARN: Code duplicated, block: B:304:0x080e  */
    /* JADX WARN: Code duplicated, block: B:305:0x0813  */
    /* JADX WARN: Code duplicated, block: B:307:0x081a  */
    /* JADX WARN: Code duplicated, block: B:309:0x0821 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:311:0x0824  */
    /* JADX WARN: Code duplicated, block: B:312:0x0829  */
    /* JADX WARN: Code duplicated, block: B:315:0x0834  */
    /* JADX WARN: Code duplicated, block: B:316:0x083d  */
    /* JADX WARN: Code duplicated, block: B:318:0x087b  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:321:0x0895  */
    /* JADX WARN: Code duplicated, block: B:322:0x089a  */
    /* JADX WARN: Code duplicated, block: B:324:0x089d  */
    /* JADX WARN: Code duplicated, block: B:326:0x08a4  */
    /* JADX WARN: Code duplicated, block: B:327:0x08a8  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:330:0x08b1  */
    /* JADX WARN: Code duplicated, block: B:332:0x08d4  */
    /* JADX WARN: Code duplicated, block: B:333:0x08db  */
    /* JADX WARN: Code duplicated, block: B:336:0x08fa  */
    /* JADX WARN: Code duplicated, block: B:341:0x090a  */
    /* JADX WARN: Code duplicated, block: B:343:0x0916  */
    /* JADX WARN: Code duplicated, block: B:345:0x091d  */
    /* JADX WARN: Code duplicated, block: B:348:0x0921  */
    /* JADX WARN: Code duplicated, block: B:350:0x0924  */
    /* JADX WARN: Code duplicated, block: B:352:0x092b  */
    /* JADX WARN: Code duplicated, block: B:355:0x0940  */
    /* JADX WARN: Code duplicated, block: B:358:0x0956  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:360:0x095a  */
    /* JADX WARN: Code duplicated, block: B:362:0x0977  */
    /* JADX WARN: Code duplicated, block: B:365:0x0982  */
    /* JADX WARN: Code duplicated, block: B:367:0x098a  */
    /* JADX WARN: Code duplicated, block: B:370:0x0995  */
    /* JADX WARN: Code duplicated, block: B:371:0x099c  */
    /* JADX WARN: Code duplicated, block: B:374:0x09a7  */
    /* JADX WARN: Code duplicated, block: B:378:0x09bb  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:380:0x09d4  */
    /* JADX WARN: Code duplicated, block: B:381:0x09d9  */
    /* JADX WARN: Code duplicated, block: B:383:0x09e7  */
    /* JADX WARN: Code duplicated, block: B:386:0x0a01  */
    /* JADX WARN: Code duplicated, block: B:389:0x0a1e  */
    /* JADX WARN: Code duplicated, block: B:392:0x0a25  */
    /* JADX WARN: Code duplicated, block: B:393:0x0a2a  */
    /* JADX WARN: Code duplicated, block: B:399:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:400:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:401:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:402:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:403:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:404:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:47:0x0117  */
    /* JADX WARN: Code duplicated, block: B:50:0x011e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0125  */
    /* JADX WARN: Code duplicated, block: B:54:0x012e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0145  */
    /* JADX WARN: Code duplicated, block: B:57:0x014a  */
    /* JADX WARN: Code duplicated, block: B:60:0x015e  */
    /* JADX WARN: Code duplicated, block: B:65:0x016f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0177  */
    /* JADX WARN: Code duplicated, block: B:69:0x017e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0182  */
    /* JADX WARN: Code duplicated, block: B:72:0x018e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0194  */
    /* JADX WARN: Code duplicated, block: B:75:0x019e  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:81:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:86:0x0209  */
    /* JADX WARN: Code duplicated, block: B:89:0x0216  */
    /* JADX WARN: Code duplicated, block: B:92:0x021b  */
    /* JADX WARN: Code duplicated, block: B:93:0x021e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0221  */
    /* JADX WARN: Code duplicated, block: B:98:0x022a  */
    /* JADX WARN: Failed to find 'out' block for switch in B:232:0x0609. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:233:0x060c. Please report as an issue. */
    /* JADX WARN: Instruction removed from duplicated block: B:185:0x0453, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:81:0x01cd, please report this as an issue */
    /* JADX WARN: Not found block with instruction: 0x04cf: MOVE (r7v12 ?? I:??[OBJECT, ARRAY]) A[DONT_GENERATE, REMOVE] */
    @Override // com.oplus.systemui.plugins.shared.data.parse.v
    public final com.oplus.systemui.plugins.shared.data.model.c c(StatusBarNotification statusBarNotification, LinkedHashMap dataRepo) {
        Context context;
        com.oplus.systemui.plugins.shared.data.model.e eVarN;
        String strOptString;
        com.oplus.systemui.plugins.shared.data.model.e eVar;
        o oVar;
        Context context2;
        String str;
        String str2;
        Object obj;
        String str3;
        String str4;
        String str5;
        com.oplus.systemui.plugins.shared.data.model.e eVar2;
        com.oplus.systemui.plugins.shared.template.component.model.v vVar;
        C0857m c0857m;
        int size;
        boolean z;
        String str6;
        String strOptString2;
        String str7;
        String strOptString3;
        com.oplus.systemui.plugins.shared.data.model.e eVar3;
        Object obj2;
        String str8;
        String str9;
        boolean z2;
        String str10;
        String str11;
        String str12;
        Object obj3;
        String str13;
        JSONObject jSONObjectOptJSONObject;
        String str14;
        String strOptString4;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        com.oplus.systemui.plugins.shared.data.model.e eVar4;
        LiveAreaType areaType;
        JSONObject jSONObjectOptJSONObject2;
        InterfaceC0856l interfaceC0856lG;
        String str15;
        String strOptString5;
        JSONArray jSONArrayOptJSONArray3;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4;
        LinkedHashMap linkedHashMap3;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        Object obj4;
        Context context3;
        Object obj5;
        int length;
        JSONArray jSONArray;
        JSONArray jSONArrayOptJSONArray4;
        String str16;
        JSONArray jSONArrayOptJSONArray5;
        int length2;
        JSONArray jSONArray2;
        int length3;
        com.oplus.systemui.plugins.shared.data.model.e eVarN2;
        String str17;
        o oVar2;
        String str18;
        String str19;
        String str20;
        Context context4;
        String str21;
        String str22;
        String str23;
        String str24;
        String str25;
        com.oplus.systemui.plugins.shared.data.model.e eVar5;
        String strOptString6;
        String str26;
        com.oplus.systemui.plugins.shared.data.model.e eVar6;
        Context context5;
        int color;
        String str27;
        Integer num;
        com.oplus.systemui.plugins.shared.data.model.e eVarN3;
        LiveAreaType liveAreaType;
        JSONObject jSONObjectOptJSONObject5;
        String strOptString7;
        LinkedHashMap linkedHashMap4;
        JSONObject jSONObjectOptJSONObject6;
        JSONObject jSONObjectOptJSONObject7;
        String str28;
        JSONObject jSONObjectOptJSONObject8;
        JSONArray jSONArrayOptJSONArray6;
        o oVar3;
        int length4;
        JSONObject jSONObjectOptJSONObject9;
        JSONObject jSONObjectOptJSONObject10;
        L lE;
        JSONObject jSONObjectOptJSONObject11;
        String str29;
        String strOptString8;
        String str30;
        String str31;
        String str32;
        String upperCase;
        int iHashCode;
        String str33;
        String str34;
        DividerType dividerType;
        DividerType dividerType2;
        String str35;
        JSONArray jSONArrayOptJSONArray7;
        String str36;
        ListBuilder listBuilder;
        j jVar;
        String str37;
        DividerType dividerType3;
        String strOptString9;
        String upperCase2;
        DividerLabelsLayout dividerLabelsLayout;
        String string;
        int iOrdinal;
        Float fValueOf;
        JSONObject jSONObjectOptJSONObject12;
        O oF;
        int iOrdinal2;
        String str38;
        int iMin;
        int i;
        JSONObject jSONObjectOptJSONObject13;
        j jVar2;
        String str39;
        String str40;
        ListBuilder listBuilder2;
        List list;
        Map map;
        int iHashCode2;
        LiveAreaType areaType2;
        JSONObject jSONObjectOptJSONObject14;
        String strOptString10;
        LinkedHashMap linkedHashMap5;
        JSONObject jSONObjectI;
        JSONObject jSONObjectI2;
        L lE2;
        JSONObject jSONObjectI3;
        L lE3;
        StatusBarNotification data = statusBarNotification;
        String str41 = "data";
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dataRepo, "dataRepo");
        String string2 = data.getNotification().extras.getString("oplus.livealert.card");
        if (string2 == null) {
            throw new IllegalArgumentException("card is null");
        }
        com.oplus.systemui.plugins.common.util.o.d("Template", "LA-CustomUiParser", null, new k(string2, 2), 4);
        JSONObject jSONObject3 = new JSONObject(string2);
        Context context6 = this.a;
        Context context7 = this.b;
        j jVar3 = new j(context6, context7);
        JSONObject jSONObjectOptJSONObject15 = jSONObject3.optJSONObject("headerData");
        JSONObject cardData = jSONObject3.optJSONObject("primaryData");
        JSONObject cardData2 = jSONObject3.optJSONObject("subData");
        JSONObject jSONObjectOptJSONObject16 = jSONObject3.optJSONObject("extensionData");
        JSONObject divider = jSONObject3.optJSONObject("divider");
        String str42 = "attr";
        JSONObject jSONObjectOptJSONObject17 = jSONObject3.optJSONObject("attr");
        String strOptString11 = jSONObjectOptJSONObject15 != null ? jSONObjectOptJSONObject15.optString(UTraceSQLiteHelperKt.COL_TYPE) : null;
        String str43 = "t_custom";
        if (strOptString11 != null) {
            int iHashCode3 = strOptString11.hashCode();
            context = context6;
            if (iHashCode3 != 110072956) {
                if (iHashCode3 != 372450137) {
                    if (iHashCode3 == 1661918620 && strOptString11.equals("t_custom")) {
                        eVarN = jVar3.l(jSONObjectOptJSONObject15, data, LiveAreaType.c);
                    }
                } else if (strOptString11.equals("t_sym_action")) {
                    eVarN = jVar3.m(jSONObjectOptJSONObject15, data, LiveAreaType.c, null);
                }
            } else if (strOptString11.equals("t_sym")) {
                eVarN = jVar3.n(jSONObjectOptJSONObject15, data, LiveAreaType.c);
            }
            if (cardData2 != null) {
                strOptString = cardData2.optString(UTraceSQLiteHelperKt.COL_TYPE);
            } else {
                strOptString = null;
            }
            eVar = eVarN;
            oVar = jVar3.f;
            context2 = jVar3.g;
            str = "t_actions";
            str2 = "gravity";
            obj = "t_sym";
            str3 = "areaType";
            if (strOptString != null) {
                str4 = UTraceSQLiteHelperKt.COL_TYPE;
                iHashCode2 = strOptString.hashCode();
                if (iHashCode2 != -881781006) {
                    if (iHashCode2 != 1661918620) {
                        if (iHashCode2 == 1985100850 && strOptString.equals("t_actions")) {
                            eVar2 = jVar3.k(cardData2, data, LiveAreaType.e);
                            str2 = "gravity";
                            str = "t_actions";
                            str5 = "areaType=";
                        }
                        str5 = "areaType=";
                    } else {
                        if (strOptString.equals("t_custom")) {
                            eVar2 = jVar3.l(cardData2, data, LiveAreaType.e);
                            str2 = "gravity";
                            str = "t_actions";
                            str5 = "areaType=";
                        }
                        str5 = "areaType=";
                    }
                } else if (strOptString.equals("t_component")) {
                    areaType2 = LiveAreaType.e;
                    Intrinsics.checkNotNullParameter(cardData2, "cardData");
                    Intrinsics.checkNotNullParameter(data, "data");
                    Intrinsics.checkNotNullParameter(areaType2, "areaType");
                    jSONObjectOptJSONObject14 = cardData2.optJSONObject("attr");
                    InterfaceC0206ge interfaceC0206ge = f.a;
                    InterfaceC0856l interfaceC0856lG2 = f.g(context2, jSONObjectOptJSONObject14, data, "background");
                    if (jSONObjectOptJSONObject14 != null) {
                        strOptString10 = jSONObjectOptJSONObject14.optString("gravity");
                    } else {
                        strOptString10 = null;
                    }
                    linkedHashMap5 = new LinkedHashMap();
                    str = "t_actions";
                    str2 = "gravity";
                    if (h.h(cardData2, "Icon")) {
                        jSONObjectI3 = h.i(cardData2, "Icon");
                        if (jSONObjectI3 != null && (lE3 = jVar3.e(jSONObjectI3, data, null, areaType2)) != null) {
                            linkedHashMap5.put("picModule", lE3);
                        }
                    } else if (h.h(cardData2, "ProgressWidget")) {
                        lE2 = jVar3.e(cardData2, data, null, areaType2);
                        if (lE2 != null) {
                            linkedHashMap5.put("picModule", lE2);
                        }
                    } else if (h.h(cardData2, "Chronometer")) {
                        jSONObjectI2 = h.i(cardData2, "Chronometer");
                        if (jSONObjectI2 != null) {
                            linkedHashMap5.put("labelModule", jVar3.c(jSONObjectI2, data, areaType2, oVar.n));
                        }
                    } else {
                        if (h.h(cardData2, "LabelText")) {
                            int i2 = CustomUIParseException.b;
                            Iterator<String> itKeys = cardData2.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                            throw com.heytap.log.core.bean.b.E("cardComponentSectionConverter", "unknown section type, expected icon/ProgressWidget/chronometer/labelText", "areaType=" + areaType2 + ", keys=" + AbstractC0547sl.N(AbstractC0547sl.L(itKeys)));
                        }
                        jSONObjectI = h.i(cardData2, "LabelText");
                        if (jSONObjectI != null) {
                            linkedHashMap5.put("labelModule", jVar3.c(jSONObjectI, data, areaType2, oVar.n));
                        }
                    }
                    str5 = "areaType=";
                    eVar2 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString10, LayoutAlign.c), LACardSectionStyle.d, linkedHashMap5, interfaceC0856lG2, null, 16);
                } else {
                    str5 = "areaType=";
                }
                if (eVar2 != null || (map = eVar2.c) == null) {
                    vVar = null;
                } else {
                    vVar = (com.oplus.systemui.plugins.shared.template.component.model.v) map.get("buttonList");
                }
                if (vVar instanceof C0857m) {
                    c0857m = (C0857m) vVar;
                } else {
                    c0857m = null;
                }
                if (c0857m != null || (list = c0857m.a) == null) {
                    size = 0;
                } else {
                    size = list.size();
                }
                if (size >= 3) {
                    z = true;
                } else {
                    z = false;
                }
                str6 = str4;
                if (cardData != null) {
                    strOptString2 = cardData.optString(str6);
                } else {
                    strOptString2 = null;
                }
                if (strOptString2 != null) {
                    eVar3 = eVar2;
                    obj2 = "content";
                    str8 = "title";
                    str9 = str5;
                    z2 = z;
                    switch (strOptString2.hashCode()) {
                        case -510387603:
                            obj2 = obj2;
                            str43 = "t_custom";
                            str10 = "icon";
                            str11 = "cardData";
                            str12 = "labels";
                            obj3 = "subContent";
                            if (!strOptString2.equals("t_textinfos")) {
                                LiveAreaType areaType3 = LiveAreaType.d;
                                Intrinsics.checkNotNullParameter(cardData, str11);
                                Intrinsics.checkNotNullParameter(data, "data");
                                Intrinsics.checkNotNullParameter(areaType3, "areaType");
                                str13 = "attr";
                                jSONObjectOptJSONObject = cardData.optJSONObject(str13);
                                InterfaceC0206ge interfaceC0206ge2 = f.a;
                                str14 = "background";
                                InterfaceC0856l interfaceC0856lG3 = f.g(context2, jSONObjectOptJSONObject, data, str14);
                                str2 = str2;
                                if (jSONObjectOptJSONObject != null) {
                                    context2 = context2;
                                    strOptString4 = jSONObjectOptJSONObject.optString(str2);
                                } else {
                                    context2 = context2;
                                    strOptString4 = null;
                                }
                                jSONArrayOptJSONArray = cardData.optJSONArray("infos");
                                jSONArrayOptJSONArray2 = cardData.optJSONArray("subs");
                                linkedHashMap = new LinkedHashMap();
                                if (jSONArrayOptJSONArray2 != null || jSONArrayOptJSONArray2.length() <= 0) {
                                    obj3 = obj3;
                                    str2 = str2;
                                    str14 = str14;
                                    jVar3 = jVar3;
                                    linkedHashMap2 = linkedHashMap;
                                    str8 = "title";
                                    jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                                    obj2 = obj2;
                                } else {
                                    JSONObject jSONObjectOptJSONObject18 = jSONArrayOptJSONArray2.optJSONObject(0);
                                    if (jSONObjectOptJSONObject18 != null) {
                                        jVar3 = jVar3;
                                        linkedHashMap2 = linkedHashMap;
                                        linkedHashMap2.put("titleLeft", jVar3.b(jSONObjectOptJSONObject18, data, areaType3, oVar.j, 0));
                                    } else {
                                        jVar3 = jVar3;
                                        linkedHashMap2 = linkedHashMap;
                                    }
                                    JSONObject jSONObjectOptJSONObject19 = jSONArrayOptJSONArray2.optJSONObject(1);
                                    if (jSONObjectOptJSONObject19 != null) {
                                        linkedHashMap2.put("titleCenter", jVar3.b(jSONObjectOptJSONObject19, statusBarNotification, areaType3, oVar.j, 0));
                                    }
                                    JSONObject jSONObjectOptJSONObject20 = jSONArrayOptJSONArray2.optJSONObject(2);
                                    if (jSONObjectOptJSONObject20 != null) {
                                        linkedHashMap2.put("titleRight", jVar3.b(jSONObjectOptJSONObject20, statusBarNotification, areaType3, oVar.j, 0));
                                    }
                                }
                                if (jSONArrayOptJSONArray != null || jSONArrayOptJSONArray.length() <= 0) {
                                    data = statusBarNotification;
                                } else {
                                    JSONObject jSONObjectOptJSONObject21 = jSONArrayOptJSONArray.optJSONObject(0);
                                    if (jSONObjectOptJSONObject21 != null) {
                                        linkedHashMap2.put("contentLeft", jVar3.b(jSONObjectOptJSONObject21, statusBarNotification, areaType3, oVar.j, 0));
                                    }
                                    JSONObject jSONObjectOptJSONObject22 = jSONArrayOptJSONArray.optJSONObject(1);
                                    if (jSONObjectOptJSONObject22 != null) {
                                        linkedHashMap2.put("contentCenter", jVar3.b(jSONObjectOptJSONObject22, statusBarNotification, areaType3, oVar.j, 0));
                                    }
                                    JSONObject jSONObjectOptJSONObject23 = jSONArrayOptJSONArray.optJSONObject(2);
                                    if (jSONObjectOptJSONObject23 != null) {
                                        data = statusBarNotification;
                                        linkedHashMap2.put("contentRight", jVar3.b(jSONObjectOptJSONObject23, data, areaType3, oVar.j, 0));
                                    } else {
                                        data = statusBarNotification;
                                    }
                                }
                                eVar4 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString4, LayoutAlign.b), LACardSectionStyle.h, linkedHashMap2, interfaceC0856lG3, null, 16);
                                str17 = "";
                                if (divider != null) {
                                    LiveAreaType areaType4 = LiveAreaType.f;
                                    Intrinsics.checkNotNullParameter(divider, str11);
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    Intrinsics.checkNotNullParameter(areaType4, "areaType");
                                    jSONObjectOptJSONObject11 = divider.optJSONObject(str13);
                                    InterfaceC0206ge interfaceC0206ge3 = f.a;
                                    String str44 = str14;
                                    InterfaceC0856l interfaceC0856lG4 = f.g(context2, jSONObjectOptJSONObject11, data, str44);
                                    str29 = str2;
                                    if (jSONObjectOptJSONObject11 != null) {
                                        strOptString8 = jSONObjectOptJSONObject11.optString(str29);
                                    } else {
                                        strOptString8 = null;
                                    }
                                    LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                                    Intrinsics.checkNotNullParameter(divider, "divider");
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    str30 = strOptString8;
                                    str31 = "divider";
                                    String str45 = divider.optString(str6);
                                    Intrinsics.checkNotNullExpressionValue(str45, "optString(...)");
                                    str32 = str44;
                                    Intrinsics.checkNotNullParameter(str45, "str");
                                    upperCase = str45.toUpperCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                    iHashCode = upperCase.hashCode();
                                    str33 = str6;
                                    switch (iHashCode) {
                                        case -218451411:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("PROGRESS")) {
                                                dividerType = DividerType.b;
                                            } else {
                                                dividerType = DividerType.e;
                                            }
                                            break;
                                        case 79210:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("PIC")) {
                                                dividerType = DividerType.b;
                                            } else {
                                                dividerType = DividerType.d;
                                            }
                                            break;
                                        case 2009355185:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("DASHED")) {
                                                dividerType = DividerType.b;
                                            } else {
                                                dividerType = DividerType.c;
                                            }
                                            break;
                                        case 2022325802:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("DOTTED")) {
                                                dividerType = DividerType.b;
                                            } else {
                                                dividerType = DividerType.f;
                                            }
                                            break;
                                        case 2147186322:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("DOTTED_SMALL")) {
                                                dividerType = DividerType.b;
                                            } else {
                                                dividerType = DividerType.g;
                                            }
                                            break;
                                        default:
                                            switch (iHashCode) {
                                                case 49:
                                                    str34 = "toUpperCase(...)";
                                                    if (upperCase.equals(PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON)) {
                                                        dividerType = DividerType.b;
                                                    } else {
                                                        dividerType = DividerType.c;
                                                    }
                                                    break;
                                                case 50:
                                                    str34 = "toUpperCase(...)";
                                                    if (upperCase.equals("2")) {
                                                        dividerType = DividerType.b;
                                                    } else {
                                                        dividerType = DividerType.d;
                                                    }
                                                    break;
                                                case 51:
                                                    str34 = "toUpperCase(...)";
                                                    if (upperCase.equals("3")) {
                                                        dividerType = DividerType.b;
                                                    } else {
                                                        dividerType = DividerType.e;
                                                    }
                                                    break;
                                                case VibrateUtils.VIBRATE_SOFT_MIN_INTENSITY /* 52 */:
                                                    str34 = "toUpperCase(...)";
                                                    if (upperCase.equals("4")) {
                                                        dividerType = DividerType.b;
                                                    } else {
                                                        dividerType = DividerType.f;
                                                    }
                                                    break;
                                                case 53:
                                                    str34 = "toUpperCase(...)";
                                                    if (upperCase.equals("5")) {
                                                        dividerType = DividerType.b;
                                                    } else {
                                                        dividerType = DividerType.g;
                                                    }
                                                    break;
                                                default:
                                                    str34 = "toUpperCase(...)";
                                                    dividerType = DividerType.b;
                                                    break;
                                            }
                                            break;
                                    }
                                    dividerType2 = dividerType;
                                    String strOptString12 = divider.optString("src");
                                    Intrinsics.checkNotNullExpressionValue(strOptString12, "optString(...)");
                                    Drawable drawableS = f.s(context7, jVar3.g(data, strOptString12));
                                    String strOptString13 = divider.optString("color");
                                    Intrinsics.checkNotNullExpressionValue(strOptString13, "optString(...)");
                                    Integer num2 = (Integer) jVar3.g(data, strOptString13);
                                    String strOptString14 = divider.optString("bgColor");
                                    Intrinsics.checkNotNullExpressionValue(strOptString14, "optString(...)");
                                    Integer num3 = (Integer) jVar3.g(data, strOptString14);
                                    str35 = str12;
                                    jSONArrayOptJSONArray7 = divider.optJSONArray(str35);
                                    if (jSONArrayOptJSONArray7 == null) {
                                        jSONArrayOptJSONArray7 = divider.optJSONArray("lables");
                                    }
                                    str36 = PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON;
                                    jVar = jVar3;
                                    listBuilder = new ListBuilder(10);
                                    if (jSONArrayOptJSONArray7 != null) {
                                        str38 = str35;
                                        iMin = Math.min(jSONArrayOptJSONArray7.length(), 4);
                                        i = 0;
                                        while (i < iMin) {
                                            int i3 = iMin;
                                            int i4 = i;
                                            jSONObjectOptJSONObject13 = jSONArrayOptJSONArray7.optJSONObject(i4);
                                            if (jSONObjectOptJSONObject13 == null) {
                                                jVar2 = jVar;
                                                str39 = str33;
                                                str40 = str29;
                                                listBuilder2 = listBuilder;
                                            } else {
                                                jVar2 = jVar;
                                                str39 = str33;
                                                str40 = str29;
                                                listBuilder2 = listBuilder;
                                                listBuilder2.add(jVar2.b(jSONObjectOptJSONObject13, data, LiveAreaType.f, oVar.q, 0));
                                            }
                                            i = i4 + 1;
                                            str33 = str39;
                                            context2 = context2;
                                            listBuilder = listBuilder2;
                                            jVar = jVar2;
                                            dividerType2 = dividerType2;
                                            str13 = str13;
                                            str3 = str3;
                                            str30 = str30;
                                            iMin = i3;
                                            jSONArrayOptJSONArray7 = jSONArrayOptJSONArray7;
                                            str32 = str32;
                                            str29 = str40;
                                            str38 = str38;
                                            str36 = str36;
                                            str11 = str11;
                                            str34 = str34;
                                            str41 = str41;
                                            str31 = str31;
                                            oVar = oVar;
                                        }
                                        str24 = str38;
                                    } else {
                                        str24 = str35;
                                    }
                                    String str46 = str33;
                                    context4 = context2;
                                    str21 = str46;
                                    oVar2 = oVar;
                                    str23 = str29;
                                    String str47 = str31;
                                    str22 = str32;
                                    jVar3 = jVar;
                                    str18 = str41;
                                    String str48 = str30;
                                    str37 = str34;
                                    str19 = str3;
                                    str25 = str11;
                                    String str49 = str36;
                                    str20 = str13;
                                    dividerType3 = dividerType2;
                                    ListBuilder listBuilderH = AbstractC0324kl.h(listBuilder);
                                    InterfaceC0206ge interfaceC0206ge4 = f.a;
                                    strOptString9 = divider.optString("labelsArr");
                                    if (strOptString9 != null) {
                                        upperCase2 = strOptString9.toUpperCase(Locale.ROOT);
                                        Intrinsics.checkNotNullExpressionValue(upperCase2, str37);
                                    } else {
                                        upperCase2 = null;
                                    }
                                    if (Intrinsics.areEqual(upperCase2, "SYD")) {
                                        dividerLabelsLayout = DividerLabelsLayout.c;
                                    } else {
                                        dividerLabelsLayout = DividerLabelsLayout.b;
                                    }
                                    DividerLabelsLayout dividerLabelsLayout2 = dividerLabelsLayout;
                                    Intrinsics.checkNotNullParameter(divider, str47);
                                    Intrinsics.checkNotNullParameter(dividerType3, str21);
                                    String strOptString15 = divider.optString("dotDiameter", "");
                                    Intrinsics.checkNotNullExpressionValue(strOptString15, "optString(...)");
                                    string = StringsKt__StringsKt.trim((CharSequence) strOptString15).toString();
                                    if (string.length() > 0) {
                                        fValueOf = StringsKt.toFloatOrNull(string);
                                        if (fValueOf == null) {
                                            iOrdinal2 = dividerType3.ordinal();
                                            if (iOrdinal2 != 4) {
                                                fValueOf = Float.valueOf(4.0f);
                                            } else if (iOrdinal2 != 5) {
                                                fValueOf = null;
                                            } else {
                                                fValueOf = Float.valueOf(3.0f);
                                            }
                                        }
                                    } else {
                                        iOrdinal = dividerType3.ordinal();
                                        if (iOrdinal != 4) {
                                            fValueOf = Float.valueOf(4.0f);
                                        } else if (iOrdinal != 5) {
                                            fValueOf = null;
                                        } else {
                                            fValueOf = Float.valueOf(3.0f);
                                        }
                                    }
                                    Float f = fValueOf;
                                    jSONObjectOptJSONObject12 = divider.optJSONObject("progress");
                                    if (jSONObjectOptJSONObject12 != null) {
                                        LiveAreaType liveAreaType2 = LiveAreaType.b;
                                        oF = jVar3.f(jSONObjectOptJSONObject12, data);
                                    } else {
                                        oF = null;
                                    }
                                    String strOptString16 = divider.optString(HLogConst.KEY_SIZE, str49);
                                    Intrinsics.checkNotNullExpressionValue(strOptString16, "optString(...)");
                                    float f2 = Float.parseFloat(strOptString16);
                                    String strOptString17 = divider.optString("desc");
                                    Intrinsics.checkNotNullExpressionValue(strOptString17, "optString(...)");
                                    linkedHashMap6.put("dividerContainer", new com.oplus.systemui.plugins.shared.template.component.model.t(dividerType3, drawableS, num2, num3, oF, f2, f, strOptString17, listBuilderH, dividerLabelsLayout2));
                                    eVar5 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(str48, LayoutAlign.b), LACardSectionStyle.j, linkedHashMap6, interfaceC0856lG4, null, 16);
                                } else {
                                    oVar2 = oVar;
                                    str18 = "data";
                                    str19 = "areaType";
                                    str20 = str13;
                                    context4 = context2;
                                    str21 = str6;
                                    str22 = str14;
                                    str23 = str2;
                                    str24 = str12;
                                    str25 = str11;
                                    eVar5 = null;
                                }
                                if (jSONObjectOptJSONObject16 != null) {
                                    strOptString6 = jSONObjectOptJSONObject16.optString(str21);
                                } else {
                                    strOptString6 = null;
                                }
                                if (strOptString6 != null) {
                                    switch (strOptString6.hashCode()) {
                                        case 110072956:
                                            str26 = str22;
                                            if (!strOptString6.equals(obj)) {
                                                eVarN3 = jVar3.n(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                                eVar6 = eVarN3;
                                                break;
                                            }
                                            break;
                                        case 1661918620:
                                            str26 = str22;
                                            if (!strOptString6.equals(str43)) {
                                                eVarN3 = jVar3.l(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                                eVar6 = eVarN3;
                                                break;
                                            }
                                            break;
                                        case 1985100850:
                                            str26 = str22;
                                            if (!strOptString6.equals(str)) {
                                                eVarN3 = jVar3.k(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                                eVar6 = eVarN3;
                                                break;
                                            }
                                            break;
                                        case 2063676824:
                                            if (strOptString6.equals("t_progress")) {
                                                str26 = str22;
                                            } else {
                                                liveAreaType = LiveAreaType.f;
                                                Intrinsics.checkNotNullParameter(jSONObjectOptJSONObject16, str25);
                                                Intrinsics.checkNotNullParameter(data, str18);
                                                Intrinsics.checkNotNullParameter(liveAreaType, str19);
                                                jSONObjectOptJSONObject5 = jSONObjectOptJSONObject16.optJSONObject(str20);
                                                InterfaceC0206ge interfaceC0206ge5 = f.a;
                                                str26 = str22;
                                                InterfaceC0856l interfaceC0856lG5 = f.g(context4, jSONObjectOptJSONObject5, data, str26);
                                                if (jSONObjectOptJSONObject5 != null) {
                                                    strOptString7 = jSONObjectOptJSONObject5.optString(str23);
                                                } else {
                                                    strOptString7 = null;
                                                }
                                                linkedHashMap4 = new LinkedHashMap();
                                                jSONObjectOptJSONObject6 = jSONObjectOptJSONObject16.optJSONObject("progress");
                                                jSONObjectOptJSONObject7 = jSONObjectOptJSONObject16.optJSONObject(str10);
                                                str28 = str8;
                                                jSONObjectOptJSONObject8 = jSONObjectOptJSONObject16.optJSONObject(str28);
                                                jSONArrayOptJSONArray6 = jSONObjectOptJSONObject16.optJSONArray(str24);
                                                if (jSONObjectOptJSONObject7 != null && (lE = jVar3.e(jSONObjectOptJSONObject16, data, null, liveAreaType)) != null) {
                                                    linkedHashMap4.put("pic", lE);
                                                }
                                                oVar3 = oVar2;
                                                if (jSONObjectOptJSONObject8 != null) {
                                                    linkedHashMap4.put(str28, jVar3.b(jSONObjectOptJSONObject8, data, liveAreaType, oVar3.j, 0));
                                                }
                                                if (jSONArrayOptJSONArray6 == null) {
                                                    data = statusBarNotification;
                                                } else {
                                                    length4 = jSONArrayOptJSONArray6.length();
                                                    if (1 <= length4 || length4 >= 3) {
                                                        jSONArrayOptJSONArray6 = null;
                                                    }
                                                    if (jSONArrayOptJSONArray6 == null) {
                                                        data = statusBarNotification;
                                                    } else {
                                                        jSONObjectOptJSONObject9 = jSONArrayOptJSONArray6.optJSONObject(0);
                                                        if (jSONObjectOptJSONObject9 != null) {
                                                            linkedHashMap4.put(obj2, jVar3.b(jSONObjectOptJSONObject9, statusBarNotification, liveAreaType, oVar3.n, 0));
                                                        }
                                                        if (jSONArrayOptJSONArray6.length() == 2 || (jSONObjectOptJSONObject10 = jSONArrayOptJSONArray6.optJSONObject(1)) == null) {
                                                            data = statusBarNotification;
                                                        } else {
                                                            data = statusBarNotification;
                                                            linkedHashMap4.put(obj3, jVar3.b(jSONObjectOptJSONObject10, data, liveAreaType, oVar3.o, 0));
                                                        }
                                                    }
                                                }
                                                if (jSONObjectOptJSONObject6 != null) {
                                                    linkedHashMap4.put("progress", jVar3.f(jSONObjectOptJSONObject6, data));
                                                }
                                                eVar6 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString7, LayoutAlign.b), LACardSectionStyle.l, linkedHashMap4, interfaceC0856lG5, null, 16);
                                            }
                                            break;
                                        default:
                                            str26 = str22;
                                            break;
                                    }
                                    InterfaceC0206ge interfaceC0206ge6 = f.a;
                                    context5 = context;
                                    InterfaceC0856l interfaceC0856lG6 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                                    if (jSONObjectOptJSONObject17 != null) {
                                        com.oplus.systemui.plugins.shared.data.protocol.a aVarG = g();
                                        String strOptString18 = jSONObjectOptJSONObject17.optString("primaryColor");
                                        Intrinsics.checkNotNullExpressionValue(strOptString18, "optString(...)");
                                        num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG, context5, strOptString18, data).E();
                                        if (num != null) {
                                            color = num.intValue();
                                        } else {
                                            color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                        }
                                    } else {
                                        color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                    }
                                    if (jSONObjectOptJSONObject17 != null) {
                                        com.oplus.systemui.plugins.shared.data.protocol.a aVarG2 = g();
                                        String strOptString19 = jSONObjectOptJSONObject17.optString("bgLight");
                                        Intrinsics.checkNotNullExpressionValue(strOptString19, "optString(...)");
                                        str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG2, context5, strOptString19, data).E();
                                        if (str27 != null) {
                                            str17 = str27;
                                        }
                                    }
                                    return new m(interfaceC0856lG6, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                                }
                                str26 = str22;
                                eVar6 = null;
                                InterfaceC0206ge interfaceC0206ge7 = f.a;
                                context5 = context;
                                InterfaceC0856l interfaceC0856lG7 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                                if (jSONObjectOptJSONObject17 != null) {
                                    com.oplus.systemui.plugins.shared.data.protocol.a aVarG3 = g();
                                    String strOptString110 = jSONObjectOptJSONObject17.optString("primaryColor");
                                    Intrinsics.checkNotNullExpressionValue(strOptString110, "optString(...)");
                                    num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG3, context5, strOptString110, data).E();
                                    if (num != null) {
                                        color = num.intValue();
                                    } else {
                                        color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                    }
                                } else {
                                    color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                }
                                if (jSONObjectOptJSONObject17 != null) {
                                    com.oplus.systemui.plugins.shared.data.protocol.a aVarG4 = g();
                                    String strOptString111 = jSONObjectOptJSONObject17.optString("bgLight");
                                    Intrinsics.checkNotNullExpressionValue(strOptString111, "optString(...)");
                                    str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG4, context5, strOptString111, data).E();
                                    if (str27 != null) {
                                        str17 = str27;
                                    }
                                }
                                return new m(interfaceC0856lG7, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                            }
                            str7 = str6;
                            break;
                        case 82416168:
                            str43 = "t_custom";
                            if (!strOptString2.equals("t_standard")) {
                                areaType = LiveAreaType.d;
                                Intrinsics.checkNotNullParameter(cardData, "cardData");
                                Intrinsics.checkNotNullParameter(data, "data");
                                Intrinsics.checkNotNullParameter(areaType, "areaType");
                                jSONObjectOptJSONObject2 = cardData.optJSONObject("attr");
                                InterfaceC0206ge interfaceC0206ge8 = f.a;
                                interfaceC0856lG = f.g(context2, jSONObjectOptJSONObject2, data, "background");
                                str15 = str2;
                                if (jSONObjectOptJSONObject2 != null) {
                                    strOptString5 = jSONObjectOptJSONObject2.optString(str15);
                                } else {
                                    strOptString5 = null;
                                }
                                jSONArrayOptJSONArray3 = cardData.optJSONArray("labels");
                                str2 = str15;
                                JSONObject jSONObjectOptJSONObject24 = cardData.optJSONObject("icon");
                                jSONObjectOptJSONObject3 = cardData.optJSONObject("title");
                                if (jSONObjectOptJSONObject3 != null) {
                                    int i5 = CustomUIParseException.b;
                                    throw com.heytap.log.core.bean.b.D("cardStandardSectionConverter", "title", str9 + areaType);
                                }
                                jSONObjectOptJSONObject4 = cardData.optJSONObject("subTitle");
                                linkedHashMap3 = new LinkedHashMap();
                                if (!z2 || jSONObjectOptJSONObject24 == null) {
                                    jSONObject = jSONObjectOptJSONObject4;
                                } else {
                                    jSONObject = jSONObjectOptJSONObject4;
                                    L lE4 = jVar3.e(jSONObjectOptJSONObject24, data, null, areaType);
                                    if (lE4 != null) {
                                        linkedHashMap3.put("pic", lE4);
                                    }
                                }
                                str12 = "labels";
                                str11 = "cardData";
                                str10 = "icon";
                                jSONObject2 = jSONObject;
                                linkedHashMap3.put("title", jVar3.b(jSONObjectOptJSONObject3, data, areaType, oVar.j, 0));
                                if (jSONObject2 != null) {
                                    linkedHashMap3.put("titleLabel", jVar3.c(jSONObject2, data, areaType, oVar.l));
                                }
                                if (jSONArrayOptJSONArray3 != null) {
                                    str42 = "attr";
                                    obj4 = obj2;
                                    context3 = context2;
                                    obj5 = "subContent";
                                } else {
                                    length = jSONArrayOptJSONArray3.length();
                                    if (1 <= length || length >= 3) {
                                        jSONArray = null;
                                    } else {
                                        jSONArray = jSONArrayOptJSONArray3;
                                    }
                                    if (jSONArray != null) {
                                        jSONArrayOptJSONArray4 = jSONArray.optJSONArray(0);
                                        if (jSONArrayOptJSONArray4 != null) {
                                            context3 = context2;
                                            length2 = jSONArrayOptJSONArray4.length();
                                            if (1 <= length2 || length2 >= 3) {
                                                jSONArray2 = null;
                                            } else {
                                                jSONArray2 = jSONArrayOptJSONArray4;
                                            }
                                            if (jSONArray2 != null) {
                                                length3 = jSONArray2.length();
                                                if (length3 != 1) {
                                                    str16 = "optJSONObject(...)";
                                                    JSONObject jSONObjectOptJSONObject25 = jSONArray2.optJSONObject(0);
                                                    Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject25, str16);
                                                    str42 = "attr";
                                                    obj4 = obj2;
                                                    data = statusBarNotification;
                                                    linkedHashMap3.put(obj4, jVar3.b(jSONObjectOptJSONObject25, data, areaType, oVar.n, 0));
                                                } else if (length3 != 2) {
                                                    JSONObject jSONObjectOptJSONObject26 = jSONArray2.optJSONObject(0);
                                                    Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject26, "optJSONObject(...)");
                                                    linkedHashMap3.put("contentLabel", jVar3.c(jSONObjectOptJSONObject26, data, areaType, oVar.b));
                                                    JSONObject jSONObjectOptJSONObject27 = jSONArray2.optJSONObject(1);
                                                    Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject27, "optJSONObject(...)");
                                                    str16 = "optJSONObject(...)";
                                                    linkedHashMap3.put(obj2, jVar3.b(jSONObjectOptJSONObject27, data, areaType, oVar.n, 0));
                                                    str42 = "attr";
                                                    obj4 = obj2;
                                                    data = statusBarNotification;
                                                }
                                                if (jSONArray.length() != 2 && (jSONArrayOptJSONArray5 = jSONArray.optJSONArray(1)) != null) {
                                                    int length5 = jSONArrayOptJSONArray5.length();
                                                    if (1 > length5 || length5 >= 3) {
                                                        jSONArrayOptJSONArray5 = null;
                                                    }
                                                    if (jSONArrayOptJSONArray5 != null) {
                                                        int length6 = jSONArrayOptJSONArray5.length();
                                                        if (length6 == 1) {
                                                            JSONObject jSONObjectOptJSONObject28 = jSONArrayOptJSONArray5.optJSONObject(0);
                                                            Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject28, str16);
                                                            obj5 = "subContent";
                                                            data = statusBarNotification;
                                                            linkedHashMap3.put(obj5, jVar3.b(jSONObjectOptJSONObject28, data, areaType, oVar.n, 0));
                                                        } else if (length6 == 2) {
                                                            JSONObject jSONObjectOptJSONObject29 = jSONArrayOptJSONArray5.optJSONObject(0);
                                                            Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject29, str16);
                                                            linkedHashMap3.put("subContentLabel", jVar3.c(jSONObjectOptJSONObject29, data, areaType, oVar.b));
                                                            JSONObject jSONObjectOptJSONObject30 = jSONArrayOptJSONArray5.optJSONObject(1);
                                                            Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject30, str16);
                                                            linkedHashMap3.put("subContent", jVar3.b(jSONObjectOptJSONObject30, data, areaType, oVar.n, 0));
                                                            data = statusBarNotification;
                                                            obj5 = "subContent";
                                                        }
                                                    }
                                                }
                                            }
                                            obj4 = obj2;
                                        } else {
                                            obj4 = obj2;
                                            context3 = context2;
                                        }
                                        str16 = "optJSONObject(...)";
                                        if (jSONArray.length() != 2) {
                                        }
                                    } else {
                                        str42 = "attr";
                                        obj4 = obj2;
                                        context3 = context2;
                                    }
                                    obj5 = "subContent";
                                }
                                eVar4 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString5, LayoutAlign.b), LACardSectionStyle.c, linkedHashMap3, interfaceC0856lG, null, 16);
                                str8 = "title";
                                str13 = str42;
                                str14 = "background";
                                context2 = context3;
                                obj2 = obj4;
                                obj3 = obj5;
                                str17 = "";
                                if (divider != null) {
                                    LiveAreaType areaType5 = LiveAreaType.f;
                                    Intrinsics.checkNotNullParameter(divider, str11);
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    Intrinsics.checkNotNullParameter(areaType5, "areaType");
                                    jSONObjectOptJSONObject11 = divider.optJSONObject(str13);
                                    InterfaceC0206ge interfaceC0206ge9 = f.a;
                                    String str410 = str14;
                                    InterfaceC0856l interfaceC0856lG8 = f.g(context2, jSONObjectOptJSONObject11, data, str410);
                                    str29 = str2;
                                    if (jSONObjectOptJSONObject11 != null) {
                                        strOptString8 = jSONObjectOptJSONObject11.optString(str29);
                                    } else {
                                        strOptString8 = null;
                                    }
                                    LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                                    Intrinsics.checkNotNullParameter(divider, "divider");
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    str30 = strOptString8;
                                    str31 = "divider";
                                    String str411 = divider.optString(str6);
                                    Intrinsics.checkNotNullExpressionValue(str411, "optString(...)");
                                    str32 = str410;
                                    Intrinsics.checkNotNullParameter(str411, "str");
                                    upperCase = str411.toUpperCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                    iHashCode = upperCase.hashCode();
                                    str33 = str6;
                                    switch (iHashCode) {
                                        case -218451411:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("PROGRESS")) {
                                                dividerType = DividerType.e;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        case 79210:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("PIC")) {
                                                dividerType = DividerType.d;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        case 2009355185:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("DASHED")) {
                                                dividerType = DividerType.c;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        case 2022325802:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("DOTTED")) {
                                                dividerType = DividerType.f;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        case 2147186322:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("DOTTED_SMALL")) {
                                                dividerType = DividerType.g;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        default:
                                            switch (iHashCode) {
                                                case 49:
                                                    str34 = "toUpperCase(...)";
                                                    if (upperCase.equals(PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON)) {
                                                        dividerType = DividerType.c;
                                                    } else {
                                                        dividerType = DividerType.b;
                                                    }
                                                    break;
                                                case 50:
                                                    str34 = "toUpperCase(...)";
                                                    if (upperCase.equals("2")) {
                                                        dividerType = DividerType.d;
                                                    } else {
                                                        dividerType = DividerType.b;
                                                    }
                                                    break;
                                                case 51:
                                                    str34 = "toUpperCase(...)";
                                                    if (upperCase.equals("3")) {
                                                        dividerType = DividerType.e;
                                                    } else {
                                                        dividerType = DividerType.b;
                                                    }
                                                    break;
                                                case VibrateUtils.VIBRATE_SOFT_MIN_INTENSITY /* 52 */:
                                                    str34 = "toUpperCase(...)";
                                                    if (upperCase.equals("4")) {
                                                        dividerType = DividerType.f;
                                                    } else {
                                                        dividerType = DividerType.b;
                                                    }
                                                    break;
                                                case 53:
                                                    str34 = "toUpperCase(...)";
                                                    if (upperCase.equals("5")) {
                                                        dividerType = DividerType.g;
                                                    } else {
                                                        dividerType = DividerType.b;
                                                    }
                                                    break;
                                                default:
                                                    str34 = "toUpperCase(...)";
                                                    dividerType = DividerType.b;
                                                    break;
                                            }
                                            break;
                                    }
                                    dividerType2 = dividerType;
                                    String strOptString112 = divider.optString("src");
                                    Intrinsics.checkNotNullExpressionValue(strOptString112, "optString(...)");
                                    Drawable drawableS2 = f.s(context7, jVar3.g(data, strOptString112));
                                    String strOptString113 = divider.optString("color");
                                    Intrinsics.checkNotNullExpressionValue(strOptString113, "optString(...)");
                                    Integer num4 = (Integer) jVar3.g(data, strOptString113);
                                    String strOptString114 = divider.optString("bgColor");
                                    Intrinsics.checkNotNullExpressionValue(strOptString114, "optString(...)");
                                    Integer num5 = (Integer) jVar3.g(data, strOptString114);
                                    str35 = str12;
                                    jSONArrayOptJSONArray7 = divider.optJSONArray(str35);
                                    if (jSONArrayOptJSONArray7 == null) {
                                        jSONArrayOptJSONArray7 = divider.optJSONArray("lables");
                                    }
                                    str36 = PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON;
                                    jVar = jVar3;
                                    listBuilder = new ListBuilder(10);
                                    if (jSONArrayOptJSONArray7 != null) {
                                        str38 = str35;
                                        iMin = Math.min(jSONArrayOptJSONArray7.length(), 4);
                                        i = 0;
                                        while (i < iMin) {
                                            int i6 = iMin;
                                            int i7 = i;
                                            jSONObjectOptJSONObject13 = jSONArrayOptJSONArray7.optJSONObject(i7);
                                            if (jSONObjectOptJSONObject13 == null) {
                                                jVar2 = jVar;
                                                str39 = str33;
                                                str40 = str29;
                                                listBuilder2 = listBuilder;
                                            } else {
                                                jVar2 = jVar;
                                                str39 = str33;
                                                str40 = str29;
                                                listBuilder2 = listBuilder;
                                                listBuilder2.add(jVar2.b(jSONObjectOptJSONObject13, data, LiveAreaType.f, oVar.q, 0));
                                            }
                                            i = i7 + 1;
                                            str33 = str39;
                                            context2 = context2;
                                            listBuilder = listBuilder2;
                                            jVar = jVar2;
                                            dividerType2 = dividerType2;
                                            str13 = str13;
                                            str3 = str3;
                                            str30 = str30;
                                            iMin = i6;
                                            jSONArrayOptJSONArray7 = jSONArrayOptJSONArray7;
                                            str32 = str32;
                                            str29 = str40;
                                            str38 = str38;
                                            str36 = str36;
                                            str11 = str11;
                                            str34 = str34;
                                            str41 = str41;
                                            str31 = str31;
                                            oVar = oVar;
                                        }
                                        str24 = str38;
                                    } else {
                                        str24 = str35;
                                    }
                                    String str412 = str33;
                                    context4 = context2;
                                    str21 = str412;
                                    oVar2 = oVar;
                                    str23 = str29;
                                    String str413 = str31;
                                    str22 = str32;
                                    jVar3 = jVar;
                                    str18 = str41;
                                    String str414 = str30;
                                    str37 = str34;
                                    str19 = str3;
                                    str25 = str11;
                                    String str415 = str36;
                                    str20 = str13;
                                    dividerType3 = dividerType2;
                                    ListBuilder listBuilderH2 = AbstractC0324kl.h(listBuilder);
                                    InterfaceC0206ge interfaceC0206ge10 = f.a;
                                    strOptString9 = divider.optString("labelsArr");
                                    if (strOptString9 != null) {
                                        upperCase2 = strOptString9.toUpperCase(Locale.ROOT);
                                        Intrinsics.checkNotNullExpressionValue(upperCase2, str37);
                                    } else {
                                        upperCase2 = null;
                                    }
                                    if (Intrinsics.areEqual(upperCase2, "SYD")) {
                                        dividerLabelsLayout = DividerLabelsLayout.c;
                                    } else {
                                        dividerLabelsLayout = DividerLabelsLayout.b;
                                    }
                                    DividerLabelsLayout dividerLabelsLayout3 = dividerLabelsLayout;
                                    Intrinsics.checkNotNullParameter(divider, str413);
                                    Intrinsics.checkNotNullParameter(dividerType3, str21);
                                    String strOptString115 = divider.optString("dotDiameter", "");
                                    Intrinsics.checkNotNullExpressionValue(strOptString115, "optString(...)");
                                    string = StringsKt__StringsKt.trim((CharSequence) strOptString115).toString();
                                    if (string.length() > 0) {
                                        fValueOf = StringsKt.toFloatOrNull(string);
                                        if (fValueOf == null) {
                                            iOrdinal2 = dividerType3.ordinal();
                                            if (iOrdinal2 != 4) {
                                                fValueOf = Float.valueOf(4.0f);
                                            } else if (iOrdinal2 != 5) {
                                                fValueOf = null;
                                            } else {
                                                fValueOf = Float.valueOf(3.0f);
                                            }
                                        }
                                    } else {
                                        iOrdinal = dividerType3.ordinal();
                                        if (iOrdinal != 4) {
                                            fValueOf = Float.valueOf(4.0f);
                                        } else if (iOrdinal != 5) {
                                            fValueOf = null;
                                        } else {
                                            fValueOf = Float.valueOf(3.0f);
                                        }
                                    }
                                    Float f3 = fValueOf;
                                    jSONObjectOptJSONObject12 = divider.optJSONObject("progress");
                                    if (jSONObjectOptJSONObject12 != null) {
                                        LiveAreaType liveAreaType3 = LiveAreaType.b;
                                        oF = jVar3.f(jSONObjectOptJSONObject12, data);
                                    } else {
                                        oF = null;
                                    }
                                    String strOptString116 = divider.optString(HLogConst.KEY_SIZE, str415);
                                    Intrinsics.checkNotNullExpressionValue(strOptString116, "optString(...)");
                                    float f4 = Float.parseFloat(strOptString116);
                                    String strOptString117 = divider.optString("desc");
                                    Intrinsics.checkNotNullExpressionValue(strOptString117, "optString(...)");
                                    linkedHashMap7.put("dividerContainer", new com.oplus.systemui.plugins.shared.template.component.model.t(dividerType3, drawableS2, num4, num5, oF, f4, f3, strOptString117, listBuilderH2, dividerLabelsLayout3));
                                    eVar5 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(str414, LayoutAlign.b), LACardSectionStyle.j, linkedHashMap7, interfaceC0856lG8, null, 16);
                                } else {
                                    oVar2 = oVar;
                                    str18 = "data";
                                    str19 = "areaType";
                                    str20 = str13;
                                    context4 = context2;
                                    str21 = str6;
                                    str22 = str14;
                                    str23 = str2;
                                    str24 = str12;
                                    str25 = str11;
                                    eVar5 = null;
                                }
                                if (jSONObjectOptJSONObject16 != null) {
                                    strOptString6 = jSONObjectOptJSONObject16.optString(str21);
                                } else {
                                    strOptString6 = null;
                                }
                                if (strOptString6 != null) {
                                    switch (strOptString6.hashCode()) {
                                        case 110072956:
                                            str26 = str22;
                                            if (!strOptString6.equals(obj)) {
                                                eVarN3 = jVar3.n(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                                eVar6 = eVarN3;
                                                break;
                                            }
                                            break;
                                        case 1661918620:
                                            str26 = str22;
                                            if (!strOptString6.equals(str43)) {
                                                eVarN3 = jVar3.l(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                                eVar6 = eVarN3;
                                                break;
                                            }
                                            break;
                                        case 1985100850:
                                            str26 = str22;
                                            if (!strOptString6.equals(str)) {
                                                eVarN3 = jVar3.k(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                                eVar6 = eVarN3;
                                                break;
                                            }
                                            break;
                                        case 2063676824:
                                            if (strOptString6.equals("t_progress")) {
                                                liveAreaType = LiveAreaType.f;
                                                Intrinsics.checkNotNullParameter(jSONObjectOptJSONObject16, str25);
                                                Intrinsics.checkNotNullParameter(data, str18);
                                                Intrinsics.checkNotNullParameter(liveAreaType, str19);
                                                jSONObjectOptJSONObject5 = jSONObjectOptJSONObject16.optJSONObject(str20);
                                                InterfaceC0206ge interfaceC0206ge11 = f.a;
                                                str26 = str22;
                                                InterfaceC0856l interfaceC0856lG9 = f.g(context4, jSONObjectOptJSONObject5, data, str26);
                                                if (jSONObjectOptJSONObject5 != null) {
                                                    strOptString7 = jSONObjectOptJSONObject5.optString(str23);
                                                } else {
                                                    strOptString7 = null;
                                                }
                                                linkedHashMap4 = new LinkedHashMap();
                                                jSONObjectOptJSONObject6 = jSONObjectOptJSONObject16.optJSONObject("progress");
                                                jSONObjectOptJSONObject7 = jSONObjectOptJSONObject16.optJSONObject(str10);
                                                str28 = str8;
                                                jSONObjectOptJSONObject8 = jSONObjectOptJSONObject16.optJSONObject(str28);
                                                jSONArrayOptJSONArray6 = jSONObjectOptJSONObject16.optJSONArray(str24);
                                                if (jSONObjectOptJSONObject7 != null) {
                                                    linkedHashMap4.put("pic", lE);
                                                }
                                                oVar3 = oVar2;
                                                if (jSONObjectOptJSONObject8 != null) {
                                                    linkedHashMap4.put(str28, jVar3.b(jSONObjectOptJSONObject8, data, liveAreaType, oVar3.j, 0));
                                                }
                                                if (jSONArrayOptJSONArray6 == null) {
                                                    data = statusBarNotification;
                                                } else {
                                                    length4 = jSONArrayOptJSONArray6.length();
                                                    if (1 <= length4) {
                                                        jSONArrayOptJSONArray6 = null;
                                                    } else {
                                                        jSONArrayOptJSONArray6 = null;
                                                    }
                                                    if (jSONArrayOptJSONArray6 == null) {
                                                        data = statusBarNotification;
                                                    } else {
                                                        jSONObjectOptJSONObject9 = jSONArrayOptJSONArray6.optJSONObject(0);
                                                        if (jSONObjectOptJSONObject9 != null) {
                                                            linkedHashMap4.put(obj2, jVar3.b(jSONObjectOptJSONObject9, statusBarNotification, liveAreaType, oVar3.n, 0));
                                                        }
                                                        if (jSONArrayOptJSONArray6.length() == 2) {
                                                            data = statusBarNotification;
                                                        } else {
                                                            data = statusBarNotification;
                                                        }
                                                    }
                                                }
                                                if (jSONObjectOptJSONObject6 != null) {
                                                    linkedHashMap4.put("progress", jVar3.f(jSONObjectOptJSONObject6, data));
                                                }
                                                eVar6 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString7, LayoutAlign.b), LACardSectionStyle.l, linkedHashMap4, interfaceC0856lG9, null, 16);
                                            } else {
                                                str26 = str22;
                                            }
                                            break;
                                        default:
                                            str26 = str22;
                                            break;
                                    }
                                    InterfaceC0206ge interfaceC0206ge12 = f.a;
                                    context5 = context;
                                    InterfaceC0856l interfaceC0856lG10 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                                    if (jSONObjectOptJSONObject17 != null) {
                                        com.oplus.systemui.plugins.shared.data.protocol.a aVarG5 = g();
                                        String strOptString118 = jSONObjectOptJSONObject17.optString("primaryColor");
                                        Intrinsics.checkNotNullExpressionValue(strOptString118, "optString(...)");
                                        num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG5, context5, strOptString118, data).E();
                                        if (num != null) {
                                            color = num.intValue();
                                        } else {
                                            color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                        }
                                    } else {
                                        color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                    }
                                    if (jSONObjectOptJSONObject17 != null) {
                                        com.oplus.systemui.plugins.shared.data.protocol.a aVarG6 = g();
                                        String strOptString119 = jSONObjectOptJSONObject17.optString("bgLight");
                                        Intrinsics.checkNotNullExpressionValue(strOptString119, "optString(...)");
                                        str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG6, context5, strOptString119, data).E();
                                        if (str27 != null) {
                                            str17 = str27;
                                        }
                                    }
                                    return new m(interfaceC0856lG10, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                                }
                                str26 = str22;
                                eVar6 = null;
                                InterfaceC0206ge interfaceC0206ge13 = f.a;
                                context5 = context;
                                InterfaceC0856l interfaceC0856lG11 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                                if (jSONObjectOptJSONObject17 != null) {
                                    com.oplus.systemui.plugins.shared.data.protocol.a aVarG7 = g();
                                    String strOptString1110 = jSONObjectOptJSONObject17.optString("primaryColor");
                                    Intrinsics.checkNotNullExpressionValue(strOptString1110, "optString(...)");
                                    num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG7, context5, strOptString1110, data).E();
                                    if (num != null) {
                                        color = num.intValue();
                                    } else {
                                        color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                    }
                                } else {
                                    color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                }
                                if (jSONObjectOptJSONObject17 != null) {
                                    com.oplus.systemui.plugins.shared.data.protocol.a aVarG8 = g();
                                    String strOptString1111 = jSONObjectOptJSONObject17.optString("bgLight");
                                    Intrinsics.checkNotNullExpressionValue(strOptString1111, "optString(...)");
                                    str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG8, context5, strOptString1111, data).E();
                                    if (str27 != null) {
                                        str17 = str27;
                                    }
                                }
                                return new m(interfaceC0856lG11, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                            }
                            str7 = str6;
                            break;
                        case 110072956:
                            if (!strOptString2.equals(obj)) {
                                Intrinsics.checkNotNull(jSONObjectOptJSONObject15);
                                eVarN2 = jVar3.n(jSONObjectOptJSONObject15, data, LiveAreaType.d);
                                obj = obj;
                                str10 = "icon";
                                str11 = "cardData";
                                str12 = "labels";
                                eVar4 = eVarN2;
                                str14 = "background";
                                obj3 = "subContent";
                                str13 = "attr";
                                str8 = "title";
                                str17 = "";
                                if (divider != null) {
                                    LiveAreaType areaType6 = LiveAreaType.f;
                                    Intrinsics.checkNotNullParameter(divider, str11);
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    Intrinsics.checkNotNullParameter(areaType6, "areaType");
                                    jSONObjectOptJSONObject11 = divider.optJSONObject(str13);
                                    InterfaceC0206ge interfaceC0206ge14 = f.a;
                                    String str416 = str14;
                                    InterfaceC0856l interfaceC0856lG12 = f.g(context2, jSONObjectOptJSONObject11, data, str416);
                                    str29 = str2;
                                    if (jSONObjectOptJSONObject11 != null) {
                                        strOptString8 = jSONObjectOptJSONObject11.optString(str29);
                                    } else {
                                        strOptString8 = null;
                                    }
                                    LinkedHashMap linkedHashMap8 = new LinkedHashMap();
                                    Intrinsics.checkNotNullParameter(divider, "divider");
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    str30 = strOptString8;
                                    str31 = "divider";
                                    String str417 = divider.optString(str6);
                                    Intrinsics.checkNotNullExpressionValue(str417, "optString(...)");
                                    str32 = str416;
                                    Intrinsics.checkNotNullParameter(str417, "str");
                                    upperCase = str417.toUpperCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                    iHashCode = upperCase.hashCode();
                                    str33 = str6;
                                    switch (iHashCode) {
                                        case -218451411:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("PROGRESS")) {
                                                dividerType = DividerType.e;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        case 79210:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("PIC")) {
                                                dividerType = DividerType.d;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        case 2009355185:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("DASHED")) {
                                                dividerType = DividerType.c;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        case 2022325802:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("DOTTED")) {
                                                dividerType = DividerType.f;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        case 2147186322:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("DOTTED_SMALL")) {
                                                dividerType = DividerType.g;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        default:
                                            switch (iHashCode) {
                                                case 49:
                                                    str34 = "toUpperCase(...)";
                                                    if (upperCase.equals(PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON)) {
                                                        dividerType = DividerType.c;
                                                    } else {
                                                        dividerType = DividerType.b;
                                                    }
                                                    break;
                                                case 50:
                                                    str34 = "toUpperCase(...)";
                                                    if (upperCase.equals("2")) {
                                                        dividerType = DividerType.d;
                                                    } else {
                                                        dividerType = DividerType.b;
                                                    }
                                                    break;
                                                case 51:
                                                    str34 = "toUpperCase(...)";
                                                    if (upperCase.equals("3")) {
                                                        dividerType = DividerType.e;
                                                    } else {
                                                        dividerType = DividerType.b;
                                                    }
                                                    break;
                                                case VibrateUtils.VIBRATE_SOFT_MIN_INTENSITY /* 52 */:
                                                    str34 = "toUpperCase(...)";
                                                    if (upperCase.equals("4")) {
                                                        dividerType = DividerType.f;
                                                    } else {
                                                        dividerType = DividerType.b;
                                                    }
                                                    break;
                                                case 53:
                                                    str34 = "toUpperCase(...)";
                                                    if (upperCase.equals("5")) {
                                                        dividerType = DividerType.g;
                                                    } else {
                                                        dividerType = DividerType.b;
                                                    }
                                                    break;
                                                default:
                                                    str34 = "toUpperCase(...)";
                                                    dividerType = DividerType.b;
                                                    break;
                                            }
                                            break;
                                    }
                                    dividerType2 = dividerType;
                                    String strOptString1112 = divider.optString("src");
                                    Intrinsics.checkNotNullExpressionValue(strOptString1112, "optString(...)");
                                    Drawable drawableS3 = f.s(context7, jVar3.g(data, strOptString1112));
                                    String strOptString1113 = divider.optString("color");
                                    Intrinsics.checkNotNullExpressionValue(strOptString1113, "optString(...)");
                                    Integer num6 = (Integer) jVar3.g(data, strOptString1113);
                                    String strOptString1114 = divider.optString("bgColor");
                                    Intrinsics.checkNotNullExpressionValue(strOptString1114, "optString(...)");
                                    Integer num7 = (Integer) jVar3.g(data, strOptString1114);
                                    str35 = str12;
                                    jSONArrayOptJSONArray7 = divider.optJSONArray(str35);
                                    if (jSONArrayOptJSONArray7 == null) {
                                        jSONArrayOptJSONArray7 = divider.optJSONArray("lables");
                                    }
                                    str36 = PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON;
                                    jVar = jVar3;
                                    listBuilder = new ListBuilder(10);
                                    if (jSONArrayOptJSONArray7 != null) {
                                        str38 = str35;
                                        iMin = Math.min(jSONArrayOptJSONArray7.length(), 4);
                                        i = 0;
                                        while (i < iMin) {
                                            int i8 = iMin;
                                            int i9 = i;
                                            jSONObjectOptJSONObject13 = jSONArrayOptJSONArray7.optJSONObject(i9);
                                            if (jSONObjectOptJSONObject13 == null) {
                                                jVar2 = jVar;
                                                str39 = str33;
                                                str40 = str29;
                                                listBuilder2 = listBuilder;
                                            } else {
                                                jVar2 = jVar;
                                                str39 = str33;
                                                str40 = str29;
                                                listBuilder2 = listBuilder;
                                                listBuilder2.add(jVar2.b(jSONObjectOptJSONObject13, data, LiveAreaType.f, oVar.q, 0));
                                            }
                                            i = i9 + 1;
                                            str33 = str39;
                                            context2 = context2;
                                            listBuilder = listBuilder2;
                                            jVar = jVar2;
                                            dividerType2 = dividerType2;
                                            str13 = str13;
                                            str3 = str3;
                                            str30 = str30;
                                            iMin = i8;
                                            jSONArrayOptJSONArray7 = jSONArrayOptJSONArray7;
                                            str32 = str32;
                                            str29 = str40;
                                            str38 = str38;
                                            str36 = str36;
                                            str11 = str11;
                                            str34 = str34;
                                            str41 = str41;
                                            str31 = str31;
                                            oVar = oVar;
                                        }
                                        str24 = str38;
                                    } else {
                                        str24 = str35;
                                    }
                                    String str418 = str33;
                                    context4 = context2;
                                    str21 = str418;
                                    oVar2 = oVar;
                                    str23 = str29;
                                    String str419 = str31;
                                    str22 = str32;
                                    jVar3 = jVar;
                                    str18 = str41;
                                    String str4110 = str30;
                                    str37 = str34;
                                    str19 = str3;
                                    str25 = str11;
                                    String str4111 = str36;
                                    str20 = str13;
                                    dividerType3 = dividerType2;
                                    ListBuilder listBuilderH3 = AbstractC0324kl.h(listBuilder);
                                    InterfaceC0206ge interfaceC0206ge15 = f.a;
                                    strOptString9 = divider.optString("labelsArr");
                                    if (strOptString9 != null) {
                                        upperCase2 = strOptString9.toUpperCase(Locale.ROOT);
                                        Intrinsics.checkNotNullExpressionValue(upperCase2, str37);
                                    } else {
                                        upperCase2 = null;
                                    }
                                    if (Intrinsics.areEqual(upperCase2, "SYD")) {
                                        dividerLabelsLayout = DividerLabelsLayout.c;
                                    } else {
                                        dividerLabelsLayout = DividerLabelsLayout.b;
                                    }
                                    DividerLabelsLayout dividerLabelsLayout4 = dividerLabelsLayout;
                                    Intrinsics.checkNotNullParameter(divider, str419);
                                    Intrinsics.checkNotNullParameter(dividerType3, str21);
                                    String strOptString1115 = divider.optString("dotDiameter", "");
                                    Intrinsics.checkNotNullExpressionValue(strOptString1115, "optString(...)");
                                    string = StringsKt__StringsKt.trim((CharSequence) strOptString1115).toString();
                                    if (string.length() > 0) {
                                        fValueOf = StringsKt.toFloatOrNull(string);
                                        if (fValueOf == null) {
                                            iOrdinal2 = dividerType3.ordinal();
                                            if (iOrdinal2 != 4) {
                                                fValueOf = Float.valueOf(4.0f);
                                            } else if (iOrdinal2 != 5) {
                                                fValueOf = null;
                                            } else {
                                                fValueOf = Float.valueOf(3.0f);
                                            }
                                        }
                                    } else {
                                        iOrdinal = dividerType3.ordinal();
                                        if (iOrdinal != 4) {
                                            fValueOf = Float.valueOf(4.0f);
                                        } else if (iOrdinal != 5) {
                                            fValueOf = null;
                                        } else {
                                            fValueOf = Float.valueOf(3.0f);
                                        }
                                    }
                                    Float f5 = fValueOf;
                                    jSONObjectOptJSONObject12 = divider.optJSONObject("progress");
                                    if (jSONObjectOptJSONObject12 != null) {
                                        LiveAreaType liveAreaType4 = LiveAreaType.b;
                                        oF = jVar3.f(jSONObjectOptJSONObject12, data);
                                    } else {
                                        oF = null;
                                    }
                                    String strOptString1116 = divider.optString(HLogConst.KEY_SIZE, str4111);
                                    Intrinsics.checkNotNullExpressionValue(strOptString1116, "optString(...)");
                                    float f6 = Float.parseFloat(strOptString1116);
                                    String strOptString1117 = divider.optString("desc");
                                    Intrinsics.checkNotNullExpressionValue(strOptString1117, "optString(...)");
                                    linkedHashMap8.put("dividerContainer", new com.oplus.systemui.plugins.shared.template.component.model.t(dividerType3, drawableS3, num6, num7, oF, f6, f5, strOptString1117, listBuilderH3, dividerLabelsLayout4));
                                    eVar5 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(str4110, LayoutAlign.b), LACardSectionStyle.j, linkedHashMap8, interfaceC0856lG12, null, 16);
                                } else {
                                    oVar2 = oVar;
                                    str18 = "data";
                                    str19 = "areaType";
                                    str20 = str13;
                                    context4 = context2;
                                    str21 = str6;
                                    str22 = str14;
                                    str23 = str2;
                                    str24 = str12;
                                    str25 = str11;
                                    eVar5 = null;
                                }
                                if (jSONObjectOptJSONObject16 != null) {
                                    strOptString6 = jSONObjectOptJSONObject16.optString(str21);
                                } else {
                                    strOptString6 = null;
                                }
                                if (strOptString6 != null) {
                                    switch (strOptString6.hashCode()) {
                                        case 110072956:
                                            str26 = str22;
                                            if (!strOptString6.equals(obj)) {
                                                eVarN3 = jVar3.n(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                                eVar6 = eVarN3;
                                                break;
                                            }
                                            break;
                                        case 1661918620:
                                            str26 = str22;
                                            if (!strOptString6.equals(str43)) {
                                                eVarN3 = jVar3.l(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                                eVar6 = eVarN3;
                                                break;
                                            }
                                            break;
                                        case 1985100850:
                                            str26 = str22;
                                            if (!strOptString6.equals(str)) {
                                                eVarN3 = jVar3.k(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                                eVar6 = eVarN3;
                                                break;
                                            }
                                            break;
                                        case 2063676824:
                                            if (strOptString6.equals("t_progress")) {
                                                liveAreaType = LiveAreaType.f;
                                                Intrinsics.checkNotNullParameter(jSONObjectOptJSONObject16, str25);
                                                Intrinsics.checkNotNullParameter(data, str18);
                                                Intrinsics.checkNotNullParameter(liveAreaType, str19);
                                                jSONObjectOptJSONObject5 = jSONObjectOptJSONObject16.optJSONObject(str20);
                                                InterfaceC0206ge interfaceC0206ge16 = f.a;
                                                str26 = str22;
                                                InterfaceC0856l interfaceC0856lG13 = f.g(context4, jSONObjectOptJSONObject5, data, str26);
                                                if (jSONObjectOptJSONObject5 != null) {
                                                    strOptString7 = jSONObjectOptJSONObject5.optString(str23);
                                                } else {
                                                    strOptString7 = null;
                                                }
                                                linkedHashMap4 = new LinkedHashMap();
                                                jSONObjectOptJSONObject6 = jSONObjectOptJSONObject16.optJSONObject("progress");
                                                jSONObjectOptJSONObject7 = jSONObjectOptJSONObject16.optJSONObject(str10);
                                                str28 = str8;
                                                jSONObjectOptJSONObject8 = jSONObjectOptJSONObject16.optJSONObject(str28);
                                                jSONArrayOptJSONArray6 = jSONObjectOptJSONObject16.optJSONArray(str24);
                                                if (jSONObjectOptJSONObject7 != null) {
                                                    linkedHashMap4.put("pic", lE);
                                                }
                                                oVar3 = oVar2;
                                                if (jSONObjectOptJSONObject8 != null) {
                                                    linkedHashMap4.put(str28, jVar3.b(jSONObjectOptJSONObject8, data, liveAreaType, oVar3.j, 0));
                                                }
                                                if (jSONArrayOptJSONArray6 == null) {
                                                    data = statusBarNotification;
                                                } else {
                                                    length4 = jSONArrayOptJSONArray6.length();
                                                    if (1 <= length4) {
                                                        jSONArrayOptJSONArray6 = null;
                                                    } else {
                                                        jSONArrayOptJSONArray6 = null;
                                                    }
                                                    if (jSONArrayOptJSONArray6 == null) {
                                                        data = statusBarNotification;
                                                    } else {
                                                        jSONObjectOptJSONObject9 = jSONArrayOptJSONArray6.optJSONObject(0);
                                                        if (jSONObjectOptJSONObject9 != null) {
                                                            linkedHashMap4.put(obj2, jVar3.b(jSONObjectOptJSONObject9, statusBarNotification, liveAreaType, oVar3.n, 0));
                                                        }
                                                        if (jSONArrayOptJSONArray6.length() == 2) {
                                                            data = statusBarNotification;
                                                        } else {
                                                            data = statusBarNotification;
                                                        }
                                                    }
                                                }
                                                if (jSONObjectOptJSONObject6 != null) {
                                                    linkedHashMap4.put("progress", jVar3.f(jSONObjectOptJSONObject6, data));
                                                }
                                                eVar6 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString7, LayoutAlign.b), LACardSectionStyle.l, linkedHashMap4, interfaceC0856lG13, null, 16);
                                            } else {
                                                str26 = str22;
                                            }
                                            break;
                                        default:
                                            str26 = str22;
                                            break;
                                    }
                                    InterfaceC0206ge interfaceC0206ge17 = f.a;
                                    context5 = context;
                                    InterfaceC0856l interfaceC0856lG14 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                                    if (jSONObjectOptJSONObject17 != null) {
                                        com.oplus.systemui.plugins.shared.data.protocol.a aVarG9 = g();
                                        String strOptString1118 = jSONObjectOptJSONObject17.optString("primaryColor");
                                        Intrinsics.checkNotNullExpressionValue(strOptString1118, "optString(...)");
                                        num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG9, context5, strOptString1118, data).E();
                                        if (num != null) {
                                            color = num.intValue();
                                        } else {
                                            color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                        }
                                    } else {
                                        color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                    }
                                    if (jSONObjectOptJSONObject17 != null) {
                                        com.oplus.systemui.plugins.shared.data.protocol.a aVarG10 = g();
                                        String strOptString1119 = jSONObjectOptJSONObject17.optString("bgLight");
                                        Intrinsics.checkNotNullExpressionValue(strOptString1119, "optString(...)");
                                        str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG10, context5, strOptString1119, data).E();
                                        if (str27 != null) {
                                            str17 = str27;
                                        }
                                    }
                                    return new m(interfaceC0856lG14, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                                }
                                str26 = str22;
                                eVar6 = null;
                                InterfaceC0206ge interfaceC0206ge18 = f.a;
                                context5 = context;
                                InterfaceC0856l interfaceC0856lG15 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                                if (jSONObjectOptJSONObject17 != null) {
                                    com.oplus.systemui.plugins.shared.data.protocol.a aVarG11 = g();
                                    String strOptString11110 = jSONObjectOptJSONObject17.optString("primaryColor");
                                    Intrinsics.checkNotNullExpressionValue(strOptString11110, "optString(...)");
                                    num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG11, context5, strOptString11110, data).E();
                                    if (num != null) {
                                        color = num.intValue();
                                    } else {
                                        color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                    }
                                } else {
                                    color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                }
                                if (jSONObjectOptJSONObject17 != null) {
                                    com.oplus.systemui.plugins.shared.data.protocol.a aVarG12 = g();
                                    String strOptString11111 = jSONObjectOptJSONObject17.optString("bgLight");
                                    Intrinsics.checkNotNullExpressionValue(strOptString11111, "optString(...)");
                                    str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG12, context5, strOptString11111, data).E();
                                    if (str27 != null) {
                                        str17 = str27;
                                    }
                                }
                                return new m(interfaceC0856lG15, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                            }
                            str7 = str6;
                            break;
                        case 1661918620:
                            if (!strOptString2.equals("t_custom")) {
                                eVarN2 = jVar3.l(cardData, data, LiveAreaType.d);
                                str10 = "icon";
                                str11 = "cardData";
                                str12 = "labels";
                                eVar4 = eVarN2;
                                str14 = "background";
                                obj3 = "subContent";
                                str13 = "attr";
                                str8 = "title";
                                str17 = "";
                                if (divider != null) {
                                    LiveAreaType areaType7 = LiveAreaType.f;
                                    Intrinsics.checkNotNullParameter(divider, str11);
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    Intrinsics.checkNotNullParameter(areaType7, "areaType");
                                    jSONObjectOptJSONObject11 = divider.optJSONObject(str13);
                                    InterfaceC0206ge interfaceC0206ge19 = f.a;
                                    String str4112 = str14;
                                    InterfaceC0856l interfaceC0856lG16 = f.g(context2, jSONObjectOptJSONObject11, data, str4112);
                                    str29 = str2;
                                    if (jSONObjectOptJSONObject11 != null) {
                                        strOptString8 = jSONObjectOptJSONObject11.optString(str29);
                                    } else {
                                        strOptString8 = null;
                                    }
                                    LinkedHashMap linkedHashMap9 = new LinkedHashMap();
                                    Intrinsics.checkNotNullParameter(divider, "divider");
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    str30 = strOptString8;
                                    str31 = "divider";
                                    String str4113 = divider.optString(str6);
                                    Intrinsics.checkNotNullExpressionValue(str4113, "optString(...)");
                                    str32 = str4112;
                                    Intrinsics.checkNotNullParameter(str4113, "str");
                                    upperCase = str4113.toUpperCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                    iHashCode = upperCase.hashCode();
                                    str33 = str6;
                                    switch (iHashCode) {
                                        case -218451411:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("PROGRESS")) {
                                                dividerType = DividerType.e;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        case 79210:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("PIC")) {
                                                dividerType = DividerType.d;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        case 2009355185:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("DASHED")) {
                                                dividerType = DividerType.c;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        case 2022325802:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("DOTTED")) {
                                                dividerType = DividerType.f;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        case 2147186322:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("DOTTED_SMALL")) {
                                                dividerType = DividerType.g;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        default:
                                            switch (iHashCode) {
                                                case 49:
                                                    str34 = "toUpperCase(...)";
                                                    if (upperCase.equals(PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON)) {
                                                        dividerType = DividerType.c;
                                                    } else {
                                                        dividerType = DividerType.b;
                                                    }
                                                    break;
                                                case 50:
                                                    str34 = "toUpperCase(...)";
                                                    if (upperCase.equals("2")) {
                                                        dividerType = DividerType.d;
                                                    } else {
                                                        dividerType = DividerType.b;
                                                    }
                                                    break;
                                                case 51:
                                                    str34 = "toUpperCase(...)";
                                                    if (upperCase.equals("3")) {
                                                        dividerType = DividerType.e;
                                                    } else {
                                                        dividerType = DividerType.b;
                                                    }
                                                    break;
                                                case VibrateUtils.VIBRATE_SOFT_MIN_INTENSITY /* 52 */:
                                                    str34 = "toUpperCase(...)";
                                                    if (upperCase.equals("4")) {
                                                        dividerType = DividerType.f;
                                                    } else {
                                                        dividerType = DividerType.b;
                                                    }
                                                    break;
                                                case 53:
                                                    str34 = "toUpperCase(...)";
                                                    if (upperCase.equals("5")) {
                                                        dividerType = DividerType.g;
                                                    } else {
                                                        dividerType = DividerType.b;
                                                    }
                                                    break;
                                                default:
                                                    str34 = "toUpperCase(...)";
                                                    dividerType = DividerType.b;
                                                    break;
                                            }
                                            break;
                                    }
                                    dividerType2 = dividerType;
                                    String strOptString11112 = divider.optString("src");
                                    Intrinsics.checkNotNullExpressionValue(strOptString11112, "optString(...)");
                                    Drawable drawableS4 = f.s(context7, jVar3.g(data, strOptString11112));
                                    String strOptString11113 = divider.optString("color");
                                    Intrinsics.checkNotNullExpressionValue(strOptString11113, "optString(...)");
                                    Integer num8 = (Integer) jVar3.g(data, strOptString11113);
                                    String strOptString11114 = divider.optString("bgColor");
                                    Intrinsics.checkNotNullExpressionValue(strOptString11114, "optString(...)");
                                    Integer num9 = (Integer) jVar3.g(data, strOptString11114);
                                    str35 = str12;
                                    jSONArrayOptJSONArray7 = divider.optJSONArray(str35);
                                    if (jSONArrayOptJSONArray7 == null) {
                                        jSONArrayOptJSONArray7 = divider.optJSONArray("lables");
                                    }
                                    str36 = PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON;
                                    jVar = jVar3;
                                    listBuilder = new ListBuilder(10);
                                    if (jSONArrayOptJSONArray7 != null) {
                                        str38 = str35;
                                        iMin = Math.min(jSONArrayOptJSONArray7.length(), 4);
                                        i = 0;
                                        while (i < iMin) {
                                            int i10 = iMin;
                                            int i11 = i;
                                            jSONObjectOptJSONObject13 = jSONArrayOptJSONArray7.optJSONObject(i11);
                                            if (jSONObjectOptJSONObject13 == null) {
                                                jVar2 = jVar;
                                                str39 = str33;
                                                str40 = str29;
                                                listBuilder2 = listBuilder;
                                            } else {
                                                jVar2 = jVar;
                                                str39 = str33;
                                                str40 = str29;
                                                listBuilder2 = listBuilder;
                                                listBuilder2.add(jVar2.b(jSONObjectOptJSONObject13, data, LiveAreaType.f, oVar.q, 0));
                                            }
                                            i = i11 + 1;
                                            str33 = str39;
                                            context2 = context2;
                                            listBuilder = listBuilder2;
                                            jVar = jVar2;
                                            dividerType2 = dividerType2;
                                            str13 = str13;
                                            str3 = str3;
                                            str30 = str30;
                                            iMin = i10;
                                            jSONArrayOptJSONArray7 = jSONArrayOptJSONArray7;
                                            str32 = str32;
                                            str29 = str40;
                                            str38 = str38;
                                            str36 = str36;
                                            str11 = str11;
                                            str34 = str34;
                                            str41 = str41;
                                            str31 = str31;
                                            oVar = oVar;
                                        }
                                        str24 = str38;
                                    } else {
                                        str24 = str35;
                                    }
                                    String str4114 = str33;
                                    context4 = context2;
                                    str21 = str4114;
                                    oVar2 = oVar;
                                    str23 = str29;
                                    String str4115 = str31;
                                    str22 = str32;
                                    jVar3 = jVar;
                                    str18 = str41;
                                    String str4116 = str30;
                                    str37 = str34;
                                    str19 = str3;
                                    str25 = str11;
                                    String str4117 = str36;
                                    str20 = str13;
                                    dividerType3 = dividerType2;
                                    ListBuilder listBuilderH4 = AbstractC0324kl.h(listBuilder);
                                    InterfaceC0206ge interfaceC0206ge110 = f.a;
                                    strOptString9 = divider.optString("labelsArr");
                                    if (strOptString9 != null) {
                                        upperCase2 = strOptString9.toUpperCase(Locale.ROOT);
                                        Intrinsics.checkNotNullExpressionValue(upperCase2, str37);
                                    } else {
                                        upperCase2 = null;
                                    }
                                    if (Intrinsics.areEqual(upperCase2, "SYD")) {
                                        dividerLabelsLayout = DividerLabelsLayout.c;
                                    } else {
                                        dividerLabelsLayout = DividerLabelsLayout.b;
                                    }
                                    DividerLabelsLayout dividerLabelsLayout5 = dividerLabelsLayout;
                                    Intrinsics.checkNotNullParameter(divider, str4115);
                                    Intrinsics.checkNotNullParameter(dividerType3, str21);
                                    String strOptString11115 = divider.optString("dotDiameter", "");
                                    Intrinsics.checkNotNullExpressionValue(strOptString11115, "optString(...)");
                                    string = StringsKt__StringsKt.trim((CharSequence) strOptString11115).toString();
                                    if (string.length() > 0) {
                                        fValueOf = StringsKt.toFloatOrNull(string);
                                        if (fValueOf == null) {
                                            iOrdinal2 = dividerType3.ordinal();
                                            if (iOrdinal2 != 4) {
                                                fValueOf = Float.valueOf(4.0f);
                                            } else if (iOrdinal2 != 5) {
                                                fValueOf = null;
                                            } else {
                                                fValueOf = Float.valueOf(3.0f);
                                            }
                                        }
                                    } else {
                                        iOrdinal = dividerType3.ordinal();
                                        if (iOrdinal != 4) {
                                            fValueOf = Float.valueOf(4.0f);
                                        } else if (iOrdinal != 5) {
                                            fValueOf = null;
                                        } else {
                                            fValueOf = Float.valueOf(3.0f);
                                        }
                                    }
                                    Float f7 = fValueOf;
                                    jSONObjectOptJSONObject12 = divider.optJSONObject("progress");
                                    if (jSONObjectOptJSONObject12 != null) {
                                        LiveAreaType liveAreaType5 = LiveAreaType.b;
                                        oF = jVar3.f(jSONObjectOptJSONObject12, data);
                                    } else {
                                        oF = null;
                                    }
                                    String strOptString11116 = divider.optString(HLogConst.KEY_SIZE, str4117);
                                    Intrinsics.checkNotNullExpressionValue(strOptString11116, "optString(...)");
                                    float f8 = Float.parseFloat(strOptString11116);
                                    String strOptString11117 = divider.optString("desc");
                                    Intrinsics.checkNotNullExpressionValue(strOptString11117, "optString(...)");
                                    linkedHashMap9.put("dividerContainer", new com.oplus.systemui.plugins.shared.template.component.model.t(dividerType3, drawableS4, num8, num9, oF, f8, f7, strOptString11117, listBuilderH4, dividerLabelsLayout5));
                                    eVar5 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(str4116, LayoutAlign.b), LACardSectionStyle.j, linkedHashMap9, interfaceC0856lG16, null, 16);
                                } else {
                                    oVar2 = oVar;
                                    str18 = "data";
                                    str19 = "areaType";
                                    str20 = str13;
                                    context4 = context2;
                                    str21 = str6;
                                    str22 = str14;
                                    str23 = str2;
                                    str24 = str12;
                                    str25 = str11;
                                    eVar5 = null;
                                }
                                if (jSONObjectOptJSONObject16 != null) {
                                    strOptString6 = jSONObjectOptJSONObject16.optString(str21);
                                } else {
                                    strOptString6 = null;
                                }
                                if (strOptString6 != null) {
                                    switch (strOptString6.hashCode()) {
                                        case 110072956:
                                            str26 = str22;
                                            if (!strOptString6.equals(obj)) {
                                                eVarN3 = jVar3.n(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                                eVar6 = eVarN3;
                                                break;
                                            }
                                            break;
                                        case 1661918620:
                                            str26 = str22;
                                            if (!strOptString6.equals(str43)) {
                                                eVarN3 = jVar3.l(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                                eVar6 = eVarN3;
                                                break;
                                            }
                                            break;
                                        case 1985100850:
                                            str26 = str22;
                                            if (!strOptString6.equals(str)) {
                                                eVarN3 = jVar3.k(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                                eVar6 = eVarN3;
                                                break;
                                            }
                                            break;
                                        case 2063676824:
                                            if (strOptString6.equals("t_progress")) {
                                                liveAreaType = LiveAreaType.f;
                                                Intrinsics.checkNotNullParameter(jSONObjectOptJSONObject16, str25);
                                                Intrinsics.checkNotNullParameter(data, str18);
                                                Intrinsics.checkNotNullParameter(liveAreaType, str19);
                                                jSONObjectOptJSONObject5 = jSONObjectOptJSONObject16.optJSONObject(str20);
                                                InterfaceC0206ge interfaceC0206ge111 = f.a;
                                                str26 = str22;
                                                InterfaceC0856l interfaceC0856lG17 = f.g(context4, jSONObjectOptJSONObject5, data, str26);
                                                if (jSONObjectOptJSONObject5 != null) {
                                                    strOptString7 = jSONObjectOptJSONObject5.optString(str23);
                                                } else {
                                                    strOptString7 = null;
                                                }
                                                linkedHashMap4 = new LinkedHashMap();
                                                jSONObjectOptJSONObject6 = jSONObjectOptJSONObject16.optJSONObject("progress");
                                                jSONObjectOptJSONObject7 = jSONObjectOptJSONObject16.optJSONObject(str10);
                                                str28 = str8;
                                                jSONObjectOptJSONObject8 = jSONObjectOptJSONObject16.optJSONObject(str28);
                                                jSONArrayOptJSONArray6 = jSONObjectOptJSONObject16.optJSONArray(str24);
                                                if (jSONObjectOptJSONObject7 != null) {
                                                    linkedHashMap4.put("pic", lE);
                                                }
                                                oVar3 = oVar2;
                                                if (jSONObjectOptJSONObject8 != null) {
                                                    linkedHashMap4.put(str28, jVar3.b(jSONObjectOptJSONObject8, data, liveAreaType, oVar3.j, 0));
                                                }
                                                if (jSONArrayOptJSONArray6 == null) {
                                                    data = statusBarNotification;
                                                } else {
                                                    length4 = jSONArrayOptJSONArray6.length();
                                                    if (1 <= length4) {
                                                        jSONArrayOptJSONArray6 = null;
                                                    } else {
                                                        jSONArrayOptJSONArray6 = null;
                                                    }
                                                    if (jSONArrayOptJSONArray6 == null) {
                                                        data = statusBarNotification;
                                                    } else {
                                                        jSONObjectOptJSONObject9 = jSONArrayOptJSONArray6.optJSONObject(0);
                                                        if (jSONObjectOptJSONObject9 != null) {
                                                            linkedHashMap4.put(obj2, jVar3.b(jSONObjectOptJSONObject9, statusBarNotification, liveAreaType, oVar3.n, 0));
                                                        }
                                                        if (jSONArrayOptJSONArray6.length() == 2) {
                                                            data = statusBarNotification;
                                                        } else {
                                                            data = statusBarNotification;
                                                        }
                                                    }
                                                }
                                                if (jSONObjectOptJSONObject6 != null) {
                                                    linkedHashMap4.put("progress", jVar3.f(jSONObjectOptJSONObject6, data));
                                                }
                                                eVar6 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString7, LayoutAlign.b), LACardSectionStyle.l, linkedHashMap4, interfaceC0856lG17, null, 16);
                                            } else {
                                                str26 = str22;
                                            }
                                            break;
                                        default:
                                            str26 = str22;
                                            break;
                                    }
                                    InterfaceC0206ge interfaceC0206ge112 = f.a;
                                    context5 = context;
                                    InterfaceC0856l interfaceC0856lG18 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                                    if (jSONObjectOptJSONObject17 != null) {
                                        com.oplus.systemui.plugins.shared.data.protocol.a aVarG13 = g();
                                        String strOptString11118 = jSONObjectOptJSONObject17.optString("primaryColor");
                                        Intrinsics.checkNotNullExpressionValue(strOptString11118, "optString(...)");
                                        num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG13, context5, strOptString11118, data).E();
                                        if (num != null) {
                                            color = num.intValue();
                                        } else {
                                            color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                        }
                                    } else {
                                        color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                    }
                                    if (jSONObjectOptJSONObject17 != null) {
                                        com.oplus.systemui.plugins.shared.data.protocol.a aVarG14 = g();
                                        String strOptString11119 = jSONObjectOptJSONObject17.optString("bgLight");
                                        Intrinsics.checkNotNullExpressionValue(strOptString11119, "optString(...)");
                                        str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG14, context5, strOptString11119, data).E();
                                        if (str27 != null) {
                                            str17 = str27;
                                        }
                                    }
                                    return new m(interfaceC0856lG18, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                                }
                                str26 = str22;
                                eVar6 = null;
                                InterfaceC0206ge interfaceC0206ge113 = f.a;
                                context5 = context;
                                InterfaceC0856l interfaceC0856lG19 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                                if (jSONObjectOptJSONObject17 != null) {
                                    com.oplus.systemui.plugins.shared.data.protocol.a aVarG15 = g();
                                    String strOptString111110 = jSONObjectOptJSONObject17.optString("primaryColor");
                                    Intrinsics.checkNotNullExpressionValue(strOptString111110, "optString(...)");
                                    num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG15, context5, strOptString111110, data).E();
                                    if (num != null) {
                                        color = num.intValue();
                                    } else {
                                        color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                    }
                                } else {
                                    color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                }
                                if (jSONObjectOptJSONObject17 != null) {
                                    com.oplus.systemui.plugins.shared.data.protocol.a aVarG16 = g();
                                    String strOptString111111 = jSONObjectOptJSONObject17.optString("bgLight");
                                    Intrinsics.checkNotNullExpressionValue(strOptString111111, "optString(...)");
                                    str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG16, context5, strOptString111111, data).E();
                                    if (str27 != null) {
                                        str17 = str27;
                                    }
                                }
                                return new m(interfaceC0856lG19, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                            }
                            str7 = str6;
                            break;
                        default:
                            str7 = str6;
                            break;
                    }
                } else {
                    str7 = str6;
                }
                int i12 = CustomUIParseException.b;
                if (cardData != null) {
                    strOptString3 = cardData.optString(str7);
                } else {
                    strOptString3 = null;
                }
                throw com.heytap.log.core.bean.b.E("parseCard", "unknown primaryData layout type", "section=info, type=" + strOptString3);
            }
            str4 = UTraceSQLiteHelperKt.COL_TYPE;
            str5 = "areaType=";
            eVar2 = null;
            if (eVar2 != null) {
                vVar = null;
            } else {
                vVar = null;
            }
            if (vVar instanceof C0857m) {
                c0857m = (C0857m) vVar;
            } else {
                c0857m = null;
            }
            if (c0857m != null) {
                size = 0;
            } else {
                size = 0;
            }
            if (size >= 3) {
                z = true;
            } else {
                z = false;
            }
            str6 = str4;
            if (cardData != null) {
                strOptString2 = cardData.optString(str6);
            } else {
                strOptString2 = null;
            }
            if (strOptString2 != null) {
                eVar3 = eVar2;
                obj2 = "content";
                str8 = "title";
                str9 = str5;
                z2 = z;
                switch (strOptString2.hashCode()) {
                    case -510387603:
                        obj2 = obj2;
                        str43 = "t_custom";
                        str10 = "icon";
                        str11 = "cardData";
                        str12 = "labels";
                        obj3 = "subContent";
                        if (!strOptString2.equals("t_textinfos")) {
                            LiveAreaType areaType8 = LiveAreaType.d;
                            Intrinsics.checkNotNullParameter(cardData, str11);
                            Intrinsics.checkNotNullParameter(data, "data");
                            Intrinsics.checkNotNullParameter(areaType8, "areaType");
                            str13 = "attr";
                            jSONObjectOptJSONObject = cardData.optJSONObject(str13);
                            InterfaceC0206ge interfaceC0206ge20 = f.a;
                            str14 = "background";
                            InterfaceC0856l interfaceC0856lG20 = f.g(context2, jSONObjectOptJSONObject, data, str14);
                            str2 = str2;
                            if (jSONObjectOptJSONObject != null) {
                                context2 = context2;
                                strOptString4 = jSONObjectOptJSONObject.optString(str2);
                            } else {
                                context2 = context2;
                                strOptString4 = null;
                            }
                            jSONArrayOptJSONArray = cardData.optJSONArray("infos");
                            jSONArrayOptJSONArray2 = cardData.optJSONArray("subs");
                            linkedHashMap = new LinkedHashMap();
                            if (jSONArrayOptJSONArray2 != null) {
                                obj3 = obj3;
                                str2 = str2;
                                str14 = str14;
                                jVar3 = jVar3;
                                linkedHashMap2 = linkedHashMap;
                                str8 = "title";
                                jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                                obj2 = obj2;
                            } else {
                                obj3 = obj3;
                                str2 = str2;
                                str14 = str14;
                                jVar3 = jVar3;
                                linkedHashMap2 = linkedHashMap;
                                str8 = "title";
                                jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                                obj2 = obj2;
                            }
                            if (jSONArrayOptJSONArray != null) {
                                data = statusBarNotification;
                            } else {
                                data = statusBarNotification;
                            }
                            eVar4 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString4, LayoutAlign.b), LACardSectionStyle.h, linkedHashMap2, interfaceC0856lG20, null, 16);
                            str17 = "";
                            if (divider != null) {
                                LiveAreaType areaType9 = LiveAreaType.f;
                                Intrinsics.checkNotNullParameter(divider, str11);
                                Intrinsics.checkNotNullParameter(data, "data");
                                Intrinsics.checkNotNullParameter(areaType9, "areaType");
                                jSONObjectOptJSONObject11 = divider.optJSONObject(str13);
                                InterfaceC0206ge interfaceC0206ge114 = f.a;
                                String str4118 = str14;
                                InterfaceC0856l interfaceC0856lG110 = f.g(context2, jSONObjectOptJSONObject11, data, str4118);
                                str29 = str2;
                                if (jSONObjectOptJSONObject11 != null) {
                                    strOptString8 = jSONObjectOptJSONObject11.optString(str29);
                                } else {
                                    strOptString8 = null;
                                }
                                LinkedHashMap linkedHashMap10 = new LinkedHashMap();
                                Intrinsics.checkNotNullParameter(divider, "divider");
                                Intrinsics.checkNotNullParameter(data, "data");
                                str30 = strOptString8;
                                str31 = "divider";
                                String str4119 = divider.optString(str6);
                                Intrinsics.checkNotNullExpressionValue(str4119, "optString(...)");
                                str32 = str4118;
                                Intrinsics.checkNotNullParameter(str4119, "str");
                                upperCase = str4119.toUpperCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                iHashCode = upperCase.hashCode();
                                str33 = str6;
                                switch (iHashCode) {
                                    case -218451411:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("PROGRESS")) {
                                            dividerType = DividerType.e;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 79210:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("PIC")) {
                                            dividerType = DividerType.d;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 2009355185:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("DASHED")) {
                                            dividerType = DividerType.c;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 2022325802:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("DOTTED")) {
                                            dividerType = DividerType.f;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 2147186322:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("DOTTED_SMALL")) {
                                            dividerType = DividerType.g;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    default:
                                        switch (iHashCode) {
                                            case 49:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals(PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON)) {
                                                    dividerType = DividerType.c;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case 50:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("2")) {
                                                    dividerType = DividerType.d;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case 51:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("3")) {
                                                    dividerType = DividerType.e;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case VibrateUtils.VIBRATE_SOFT_MIN_INTENSITY /* 52 */:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("4")) {
                                                    dividerType = DividerType.f;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case 53:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("5")) {
                                                    dividerType = DividerType.g;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            default:
                                                str34 = "toUpperCase(...)";
                                                dividerType = DividerType.b;
                                                break;
                                        }
                                        break;
                                }
                                dividerType2 = dividerType;
                                String strOptString111112 = divider.optString("src");
                                Intrinsics.checkNotNullExpressionValue(strOptString111112, "optString(...)");
                                Drawable drawableS5 = f.s(context7, jVar3.g(data, strOptString111112));
                                String strOptString111113 = divider.optString("color");
                                Intrinsics.checkNotNullExpressionValue(strOptString111113, "optString(...)");
                                Integer num10 = (Integer) jVar3.g(data, strOptString111113);
                                String strOptString111114 = divider.optString("bgColor");
                                Intrinsics.checkNotNullExpressionValue(strOptString111114, "optString(...)");
                                Integer num11 = (Integer) jVar3.g(data, strOptString111114);
                                str35 = str12;
                                jSONArrayOptJSONArray7 = divider.optJSONArray(str35);
                                if (jSONArrayOptJSONArray7 == null) {
                                    jSONArrayOptJSONArray7 = divider.optJSONArray("lables");
                                }
                                str36 = PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON;
                                jVar = jVar3;
                                listBuilder = new ListBuilder(10);
                                if (jSONArrayOptJSONArray7 != null) {
                                    str38 = str35;
                                    iMin = Math.min(jSONArrayOptJSONArray7.length(), 4);
                                    i = 0;
                                    while (i < iMin) {
                                        int i13 = iMin;
                                        int i14 = i;
                                        jSONObjectOptJSONObject13 = jSONArrayOptJSONArray7.optJSONObject(i14);
                                        if (jSONObjectOptJSONObject13 == null) {
                                            jVar2 = jVar;
                                            str39 = str33;
                                            str40 = str29;
                                            listBuilder2 = listBuilder;
                                        } else {
                                            jVar2 = jVar;
                                            str39 = str33;
                                            str40 = str29;
                                            listBuilder2 = listBuilder;
                                            listBuilder2.add(jVar2.b(jSONObjectOptJSONObject13, data, LiveAreaType.f, oVar.q, 0));
                                        }
                                        i = i14 + 1;
                                        str33 = str39;
                                        context2 = context2;
                                        listBuilder = listBuilder2;
                                        jVar = jVar2;
                                        dividerType2 = dividerType2;
                                        str13 = str13;
                                        str3 = str3;
                                        str30 = str30;
                                        iMin = i13;
                                        jSONArrayOptJSONArray7 = jSONArrayOptJSONArray7;
                                        str32 = str32;
                                        str29 = str40;
                                        str38 = str38;
                                        str36 = str36;
                                        str11 = str11;
                                        str34 = str34;
                                        str41 = str41;
                                        str31 = str31;
                                        oVar = oVar;
                                    }
                                    str24 = str38;
                                } else {
                                    str24 = str35;
                                }
                                String str41110 = str33;
                                context4 = context2;
                                str21 = str41110;
                                oVar2 = oVar;
                                str23 = str29;
                                String str41111 = str31;
                                str22 = str32;
                                jVar3 = jVar;
                                str18 = str41;
                                String str41112 = str30;
                                str37 = str34;
                                str19 = str3;
                                str25 = str11;
                                String str41113 = str36;
                                str20 = str13;
                                dividerType3 = dividerType2;
                                ListBuilder listBuilderH5 = AbstractC0324kl.h(listBuilder);
                                InterfaceC0206ge interfaceC0206ge115 = f.a;
                                strOptString9 = divider.optString("labelsArr");
                                if (strOptString9 != null) {
                                    upperCase2 = strOptString9.toUpperCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(upperCase2, str37);
                                } else {
                                    upperCase2 = null;
                                }
                                if (Intrinsics.areEqual(upperCase2, "SYD")) {
                                    dividerLabelsLayout = DividerLabelsLayout.c;
                                } else {
                                    dividerLabelsLayout = DividerLabelsLayout.b;
                                }
                                DividerLabelsLayout dividerLabelsLayout6 = dividerLabelsLayout;
                                Intrinsics.checkNotNullParameter(divider, str41111);
                                Intrinsics.checkNotNullParameter(dividerType3, str21);
                                String strOptString111115 = divider.optString("dotDiameter", "");
                                Intrinsics.checkNotNullExpressionValue(strOptString111115, "optString(...)");
                                string = StringsKt__StringsKt.trim((CharSequence) strOptString111115).toString();
                                if (string.length() > 0) {
                                    fValueOf = StringsKt.toFloatOrNull(string);
                                    if (fValueOf == null) {
                                        iOrdinal2 = dividerType3.ordinal();
                                        if (iOrdinal2 != 4) {
                                            fValueOf = Float.valueOf(4.0f);
                                        } else if (iOrdinal2 != 5) {
                                            fValueOf = null;
                                        } else {
                                            fValueOf = Float.valueOf(3.0f);
                                        }
                                    }
                                } else {
                                    iOrdinal = dividerType3.ordinal();
                                    if (iOrdinal != 4) {
                                        fValueOf = Float.valueOf(4.0f);
                                    } else if (iOrdinal != 5) {
                                        fValueOf = null;
                                    } else {
                                        fValueOf = Float.valueOf(3.0f);
                                    }
                                }
                                Float f9 = fValueOf;
                                jSONObjectOptJSONObject12 = divider.optJSONObject("progress");
                                if (jSONObjectOptJSONObject12 != null) {
                                    LiveAreaType liveAreaType6 = LiveAreaType.b;
                                    oF = jVar3.f(jSONObjectOptJSONObject12, data);
                                } else {
                                    oF = null;
                                }
                                String strOptString111116 = divider.optString(HLogConst.KEY_SIZE, str41113);
                                Intrinsics.checkNotNullExpressionValue(strOptString111116, "optString(...)");
                                float f10 = Float.parseFloat(strOptString111116);
                                String strOptString111117 = divider.optString("desc");
                                Intrinsics.checkNotNullExpressionValue(strOptString111117, "optString(...)");
                                linkedHashMap10.put("dividerContainer", new com.oplus.systemui.plugins.shared.template.component.model.t(dividerType3, drawableS5, num10, num11, oF, f10, f9, strOptString111117, listBuilderH5, dividerLabelsLayout6));
                                eVar5 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(str41112, LayoutAlign.b), LACardSectionStyle.j, linkedHashMap10, interfaceC0856lG110, null, 16);
                            } else {
                                oVar2 = oVar;
                                str18 = "data";
                                str19 = "areaType";
                                str20 = str13;
                                context4 = context2;
                                str21 = str6;
                                str22 = str14;
                                str23 = str2;
                                str24 = str12;
                                str25 = str11;
                                eVar5 = null;
                            }
                            if (jSONObjectOptJSONObject16 != null) {
                                strOptString6 = jSONObjectOptJSONObject16.optString(str21);
                            } else {
                                strOptString6 = null;
                            }
                            if (strOptString6 != null) {
                                switch (strOptString6.hashCode()) {
                                    case 110072956:
                                        str26 = str22;
                                        if (!strOptString6.equals(obj)) {
                                            eVarN3 = jVar3.n(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                            eVar6 = eVarN3;
                                            break;
                                        }
                                        break;
                                    case 1661918620:
                                        str26 = str22;
                                        if (!strOptString6.equals(str43)) {
                                            eVarN3 = jVar3.l(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                            eVar6 = eVarN3;
                                            break;
                                        }
                                        break;
                                    case 1985100850:
                                        str26 = str22;
                                        if (!strOptString6.equals(str)) {
                                            eVarN3 = jVar3.k(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                            eVar6 = eVarN3;
                                            break;
                                        }
                                        break;
                                    case 2063676824:
                                        if (strOptString6.equals("t_progress")) {
                                            liveAreaType = LiveAreaType.f;
                                            Intrinsics.checkNotNullParameter(jSONObjectOptJSONObject16, str25);
                                            Intrinsics.checkNotNullParameter(data, str18);
                                            Intrinsics.checkNotNullParameter(liveAreaType, str19);
                                            jSONObjectOptJSONObject5 = jSONObjectOptJSONObject16.optJSONObject(str20);
                                            InterfaceC0206ge interfaceC0206ge116 = f.a;
                                            str26 = str22;
                                            InterfaceC0856l interfaceC0856lG111 = f.g(context4, jSONObjectOptJSONObject5, data, str26);
                                            if (jSONObjectOptJSONObject5 != null) {
                                                strOptString7 = jSONObjectOptJSONObject5.optString(str23);
                                            } else {
                                                strOptString7 = null;
                                            }
                                            linkedHashMap4 = new LinkedHashMap();
                                            jSONObjectOptJSONObject6 = jSONObjectOptJSONObject16.optJSONObject("progress");
                                            jSONObjectOptJSONObject7 = jSONObjectOptJSONObject16.optJSONObject(str10);
                                            str28 = str8;
                                            jSONObjectOptJSONObject8 = jSONObjectOptJSONObject16.optJSONObject(str28);
                                            jSONArrayOptJSONArray6 = jSONObjectOptJSONObject16.optJSONArray(str24);
                                            if (jSONObjectOptJSONObject7 != null) {
                                                linkedHashMap4.put("pic", lE);
                                            }
                                            oVar3 = oVar2;
                                            if (jSONObjectOptJSONObject8 != null) {
                                                linkedHashMap4.put(str28, jVar3.b(jSONObjectOptJSONObject8, data, liveAreaType, oVar3.j, 0));
                                            }
                                            if (jSONArrayOptJSONArray6 == null) {
                                                data = statusBarNotification;
                                            } else {
                                                length4 = jSONArrayOptJSONArray6.length();
                                                if (1 <= length4) {
                                                    jSONArrayOptJSONArray6 = null;
                                                } else {
                                                    jSONArrayOptJSONArray6 = null;
                                                }
                                                if (jSONArrayOptJSONArray6 == null) {
                                                    data = statusBarNotification;
                                                } else {
                                                    jSONObjectOptJSONObject9 = jSONArrayOptJSONArray6.optJSONObject(0);
                                                    if (jSONObjectOptJSONObject9 != null) {
                                                        linkedHashMap4.put(obj2, jVar3.b(jSONObjectOptJSONObject9, statusBarNotification, liveAreaType, oVar3.n, 0));
                                                    }
                                                    if (jSONArrayOptJSONArray6.length() == 2) {
                                                        data = statusBarNotification;
                                                    } else {
                                                        data = statusBarNotification;
                                                    }
                                                }
                                            }
                                            if (jSONObjectOptJSONObject6 != null) {
                                                linkedHashMap4.put("progress", jVar3.f(jSONObjectOptJSONObject6, data));
                                            }
                                            eVar6 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString7, LayoutAlign.b), LACardSectionStyle.l, linkedHashMap4, interfaceC0856lG111, null, 16);
                                        } else {
                                            str26 = str22;
                                        }
                                        break;
                                    default:
                                        str26 = str22;
                                        break;
                                }
                                InterfaceC0206ge interfaceC0206ge117 = f.a;
                                context5 = context;
                                InterfaceC0856l interfaceC0856lG112 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                                if (jSONObjectOptJSONObject17 != null) {
                                    com.oplus.systemui.plugins.shared.data.protocol.a aVarG17 = g();
                                    String strOptString111118 = jSONObjectOptJSONObject17.optString("primaryColor");
                                    Intrinsics.checkNotNullExpressionValue(strOptString111118, "optString(...)");
                                    num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG17, context5, strOptString111118, data).E();
                                    if (num != null) {
                                        color = num.intValue();
                                    } else {
                                        color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                    }
                                } else {
                                    color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                }
                                if (jSONObjectOptJSONObject17 != null) {
                                    com.oplus.systemui.plugins.shared.data.protocol.a aVarG18 = g();
                                    String strOptString111119 = jSONObjectOptJSONObject17.optString("bgLight");
                                    Intrinsics.checkNotNullExpressionValue(strOptString111119, "optString(...)");
                                    str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG18, context5, strOptString111119, data).E();
                                    if (str27 != null) {
                                        str17 = str27;
                                    }
                                }
                                return new m(interfaceC0856lG112, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                            }
                            str26 = str22;
                            eVar6 = null;
                            InterfaceC0206ge interfaceC0206ge118 = f.a;
                            context5 = context;
                            InterfaceC0856l interfaceC0856lG113 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                            if (jSONObjectOptJSONObject17 != null) {
                                com.oplus.systemui.plugins.shared.data.protocol.a aVarG19 = g();
                                String strOptString1111110 = jSONObjectOptJSONObject17.optString("primaryColor");
                                Intrinsics.checkNotNullExpressionValue(strOptString1111110, "optString(...)");
                                num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG19, context5, strOptString1111110, data).E();
                                if (num != null) {
                                    color = num.intValue();
                                } else {
                                    color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                }
                            } else {
                                color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                            }
                            if (jSONObjectOptJSONObject17 != null) {
                                com.oplus.systemui.plugins.shared.data.protocol.a aVarG110 = g();
                                String strOptString1111111 = jSONObjectOptJSONObject17.optString("bgLight");
                                Intrinsics.checkNotNullExpressionValue(strOptString1111111, "optString(...)");
                                str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG110, context5, strOptString1111111, data).E();
                                if (str27 != null) {
                                    str17 = str27;
                                }
                            }
                            return new m(interfaceC0856lG113, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                        }
                        str7 = str6;
                        break;
                        break;
                    case 82416168:
                        str43 = "t_custom";
                        if (!strOptString2.equals("t_standard")) {
                            areaType = LiveAreaType.d;
                            Intrinsics.checkNotNullParameter(cardData, "cardData");
                            Intrinsics.checkNotNullParameter(data, "data");
                            Intrinsics.checkNotNullParameter(areaType, "areaType");
                            jSONObjectOptJSONObject2 = cardData.optJSONObject("attr");
                            InterfaceC0206ge interfaceC0206ge21 = f.a;
                            interfaceC0856lG = f.g(context2, jSONObjectOptJSONObject2, data, "background");
                            str15 = str2;
                            if (jSONObjectOptJSONObject2 != null) {
                                strOptString5 = jSONObjectOptJSONObject2.optString(str15);
                            } else {
                                strOptString5 = null;
                            }
                            jSONArrayOptJSONArray3 = cardData.optJSONArray("labels");
                            str2 = str15;
                            JSONObject jSONObjectOptJSONObject210 = cardData.optJSONObject("icon");
                            jSONObjectOptJSONObject3 = cardData.optJSONObject("title");
                            if (jSONObjectOptJSONObject3 != null) {
                                int i15 = CustomUIParseException.b;
                                throw com.heytap.log.core.bean.b.D("cardStandardSectionConverter", "title", str9 + areaType);
                            }
                            jSONObjectOptJSONObject4 = cardData.optJSONObject("subTitle");
                            linkedHashMap3 = new LinkedHashMap();
                            if (z2) {
                                jSONObject = jSONObjectOptJSONObject4;
                            } else {
                                jSONObject = jSONObjectOptJSONObject4;
                            }
                            str12 = "labels";
                            str11 = "cardData";
                            str10 = "icon";
                            jSONObject2 = jSONObject;
                            linkedHashMap3.put("title", jVar3.b(jSONObjectOptJSONObject3, data, areaType, oVar.j, 0));
                            if (jSONObject2 != null) {
                                linkedHashMap3.put("titleLabel", jVar3.c(jSONObject2, data, areaType, oVar.l));
                            }
                            if (jSONArrayOptJSONArray3 != null) {
                                length = jSONArrayOptJSONArray3.length();
                                if (1 <= length) {
                                    jSONArray = null;
                                } else {
                                    jSONArray = null;
                                }
                                if (jSONArray != null) {
                                    jSONArrayOptJSONArray4 = jSONArray.optJSONArray(0);
                                    if (jSONArrayOptJSONArray4 != null) {
                                        context3 = context2;
                                        length2 = jSONArrayOptJSONArray4.length();
                                        if (1 <= length2) {
                                            jSONArray2 = null;
                                        } else {
                                            jSONArray2 = null;
                                        }
                                        if (jSONArray2 != null) {
                                            length3 = jSONArray2.length();
                                            if (length3 != 1) {
                                                str16 = "optJSONObject(...)";
                                                JSONObject jSONObjectOptJSONObject211 = jSONArray2.optJSONObject(0);
                                                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject211, str16);
                                                str42 = "attr";
                                                obj4 = obj2;
                                                data = statusBarNotification;
                                                linkedHashMap3.put(obj4, jVar3.b(jSONObjectOptJSONObject211, data, areaType, oVar.n, 0));
                                            } else if (length3 != 2) {
                                                JSONObject jSONObjectOptJSONObject212 = jSONArray2.optJSONObject(0);
                                                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject212, "optJSONObject(...)");
                                                linkedHashMap3.put("contentLabel", jVar3.c(jSONObjectOptJSONObject212, data, areaType, oVar.b));
                                                JSONObject jSONObjectOptJSONObject213 = jSONArray2.optJSONObject(1);
                                                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject213, "optJSONObject(...)");
                                                str16 = "optJSONObject(...)";
                                                linkedHashMap3.put(obj2, jVar3.b(jSONObjectOptJSONObject213, data, areaType, oVar.n, 0));
                                                str42 = "attr";
                                                obj4 = obj2;
                                                data = statusBarNotification;
                                            }
                                            if (jSONArray.length() != 2) {
                                            }
                                        }
                                        obj4 = obj2;
                                    } else {
                                        obj4 = obj2;
                                        context3 = context2;
                                    }
                                    str16 = "optJSONObject(...)";
                                    if (jSONArray.length() != 2) {
                                    }
                                } else {
                                    str42 = "attr";
                                    obj4 = obj2;
                                    context3 = context2;
                                }
                                obj5 = "subContent";
                                break;
                            } else {
                                str42 = "attr";
                                obj4 = obj2;
                                context3 = context2;
                                obj5 = "subContent";
                            }
                            eVar4 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString5, LayoutAlign.b), LACardSectionStyle.c, linkedHashMap3, interfaceC0856lG, null, 16);
                            str8 = "title";
                            str13 = str42;
                            str14 = "background";
                            context2 = context3;
                            obj2 = obj4;
                            obj3 = obj5;
                            str17 = "";
                            if (divider != null) {
                                LiveAreaType areaType10 = LiveAreaType.f;
                                Intrinsics.checkNotNullParameter(divider, str11);
                                Intrinsics.checkNotNullParameter(data, "data");
                                Intrinsics.checkNotNullParameter(areaType10, "areaType");
                                jSONObjectOptJSONObject11 = divider.optJSONObject(str13);
                                InterfaceC0206ge interfaceC0206ge119 = f.a;
                                String str41114 = str14;
                                InterfaceC0856l interfaceC0856lG114 = f.g(context2, jSONObjectOptJSONObject11, data, str41114);
                                str29 = str2;
                                if (jSONObjectOptJSONObject11 != null) {
                                    strOptString8 = jSONObjectOptJSONObject11.optString(str29);
                                } else {
                                    strOptString8 = null;
                                }
                                LinkedHashMap linkedHashMap11 = new LinkedHashMap();
                                Intrinsics.checkNotNullParameter(divider, "divider");
                                Intrinsics.checkNotNullParameter(data, "data");
                                str30 = strOptString8;
                                str31 = "divider";
                                String str41115 = divider.optString(str6);
                                Intrinsics.checkNotNullExpressionValue(str41115, "optString(...)");
                                str32 = str41114;
                                Intrinsics.checkNotNullParameter(str41115, "str");
                                upperCase = str41115.toUpperCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                iHashCode = upperCase.hashCode();
                                str33 = str6;
                                switch (iHashCode) {
                                    case -218451411:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("PROGRESS")) {
                                            dividerType = DividerType.e;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 79210:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("PIC")) {
                                            dividerType = DividerType.d;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 2009355185:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("DASHED")) {
                                            dividerType = DividerType.c;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 2022325802:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("DOTTED")) {
                                            dividerType = DividerType.f;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 2147186322:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("DOTTED_SMALL")) {
                                            dividerType = DividerType.g;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    default:
                                        switch (iHashCode) {
                                            case 49:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals(PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON)) {
                                                    dividerType = DividerType.c;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case 50:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("2")) {
                                                    dividerType = DividerType.d;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case 51:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("3")) {
                                                    dividerType = DividerType.e;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case VibrateUtils.VIBRATE_SOFT_MIN_INTENSITY /* 52 */:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("4")) {
                                                    dividerType = DividerType.f;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case 53:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("5")) {
                                                    dividerType = DividerType.g;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            default:
                                                str34 = "toUpperCase(...)";
                                                dividerType = DividerType.b;
                                                break;
                                        }
                                        break;
                                }
                                dividerType2 = dividerType;
                                String strOptString1111112 = divider.optString("src");
                                Intrinsics.checkNotNullExpressionValue(strOptString1111112, "optString(...)");
                                Drawable drawableS6 = f.s(context7, jVar3.g(data, strOptString1111112));
                                String strOptString1111113 = divider.optString("color");
                                Intrinsics.checkNotNullExpressionValue(strOptString1111113, "optString(...)");
                                Integer num12 = (Integer) jVar3.g(data, strOptString1111113);
                                String strOptString1111114 = divider.optString("bgColor");
                                Intrinsics.checkNotNullExpressionValue(strOptString1111114, "optString(...)");
                                Integer num13 = (Integer) jVar3.g(data, strOptString1111114);
                                str35 = str12;
                                jSONArrayOptJSONArray7 = divider.optJSONArray(str35);
                                if (jSONArrayOptJSONArray7 == null) {
                                    jSONArrayOptJSONArray7 = divider.optJSONArray("lables");
                                }
                                str36 = PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON;
                                jVar = jVar3;
                                listBuilder = new ListBuilder(10);
                                if (jSONArrayOptJSONArray7 != null) {
                                    str38 = str35;
                                    iMin = Math.min(jSONArrayOptJSONArray7.length(), 4);
                                    i = 0;
                                    while (i < iMin) {
                                        int i16 = iMin;
                                        int i17 = i;
                                        jSONObjectOptJSONObject13 = jSONArrayOptJSONArray7.optJSONObject(i17);
                                        if (jSONObjectOptJSONObject13 == null) {
                                            jVar2 = jVar;
                                            str39 = str33;
                                            str40 = str29;
                                            listBuilder2 = listBuilder;
                                        } else {
                                            jVar2 = jVar;
                                            str39 = str33;
                                            str40 = str29;
                                            listBuilder2 = listBuilder;
                                            listBuilder2.add(jVar2.b(jSONObjectOptJSONObject13, data, LiveAreaType.f, oVar.q, 0));
                                        }
                                        i = i17 + 1;
                                        str33 = str39;
                                        context2 = context2;
                                        listBuilder = listBuilder2;
                                        jVar = jVar2;
                                        dividerType2 = dividerType2;
                                        str13 = str13;
                                        str3 = str3;
                                        str30 = str30;
                                        iMin = i16;
                                        jSONArrayOptJSONArray7 = jSONArrayOptJSONArray7;
                                        str32 = str32;
                                        str29 = str40;
                                        str38 = str38;
                                        str36 = str36;
                                        str11 = str11;
                                        str34 = str34;
                                        str41 = str41;
                                        str31 = str31;
                                        oVar = oVar;
                                    }
                                    str24 = str38;
                                } else {
                                    str24 = str35;
                                }
                                String str41116 = str33;
                                context4 = context2;
                                str21 = str41116;
                                oVar2 = oVar;
                                str23 = str29;
                                String str41117 = str31;
                                str22 = str32;
                                jVar3 = jVar;
                                str18 = str41;
                                String str41118 = str30;
                                str37 = str34;
                                str19 = str3;
                                str25 = str11;
                                String str41119 = str36;
                                str20 = str13;
                                dividerType3 = dividerType2;
                                ListBuilder listBuilderH6 = AbstractC0324kl.h(listBuilder);
                                InterfaceC0206ge interfaceC0206ge1110 = f.a;
                                strOptString9 = divider.optString("labelsArr");
                                if (strOptString9 != null) {
                                    upperCase2 = strOptString9.toUpperCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(upperCase2, str37);
                                } else {
                                    upperCase2 = null;
                                }
                                if (Intrinsics.areEqual(upperCase2, "SYD")) {
                                    dividerLabelsLayout = DividerLabelsLayout.c;
                                } else {
                                    dividerLabelsLayout = DividerLabelsLayout.b;
                                }
                                DividerLabelsLayout dividerLabelsLayout7 = dividerLabelsLayout;
                                Intrinsics.checkNotNullParameter(divider, str41117);
                                Intrinsics.checkNotNullParameter(dividerType3, str21);
                                String strOptString1111115 = divider.optString("dotDiameter", "");
                                Intrinsics.checkNotNullExpressionValue(strOptString1111115, "optString(...)");
                                string = StringsKt__StringsKt.trim((CharSequence) strOptString1111115).toString();
                                if (string.length() > 0) {
                                    fValueOf = StringsKt.toFloatOrNull(string);
                                    if (fValueOf == null) {
                                        iOrdinal2 = dividerType3.ordinal();
                                        if (iOrdinal2 != 4) {
                                            fValueOf = Float.valueOf(4.0f);
                                        } else if (iOrdinal2 != 5) {
                                            fValueOf = null;
                                        } else {
                                            fValueOf = Float.valueOf(3.0f);
                                        }
                                    }
                                } else {
                                    iOrdinal = dividerType3.ordinal();
                                    if (iOrdinal != 4) {
                                        fValueOf = Float.valueOf(4.0f);
                                    } else if (iOrdinal != 5) {
                                        fValueOf = null;
                                    } else {
                                        fValueOf = Float.valueOf(3.0f);
                                    }
                                }
                                Float f11 = fValueOf;
                                jSONObjectOptJSONObject12 = divider.optJSONObject("progress");
                                if (jSONObjectOptJSONObject12 != null) {
                                    LiveAreaType liveAreaType7 = LiveAreaType.b;
                                    oF = jVar3.f(jSONObjectOptJSONObject12, data);
                                } else {
                                    oF = null;
                                }
                                String strOptString1111116 = divider.optString(HLogConst.KEY_SIZE, str41119);
                                Intrinsics.checkNotNullExpressionValue(strOptString1111116, "optString(...)");
                                float f12 = Float.parseFloat(strOptString1111116);
                                String strOptString1111117 = divider.optString("desc");
                                Intrinsics.checkNotNullExpressionValue(strOptString1111117, "optString(...)");
                                linkedHashMap11.put("dividerContainer", new com.oplus.systemui.plugins.shared.template.component.model.t(dividerType3, drawableS6, num12, num13, oF, f12, f11, strOptString1111117, listBuilderH6, dividerLabelsLayout7));
                                eVar5 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(str41118, LayoutAlign.b), LACardSectionStyle.j, linkedHashMap11, interfaceC0856lG114, null, 16);
                            } else {
                                oVar2 = oVar;
                                str18 = "data";
                                str19 = "areaType";
                                str20 = str13;
                                context4 = context2;
                                str21 = str6;
                                str22 = str14;
                                str23 = str2;
                                str24 = str12;
                                str25 = str11;
                                eVar5 = null;
                            }
                            if (jSONObjectOptJSONObject16 != null) {
                                strOptString6 = jSONObjectOptJSONObject16.optString(str21);
                            } else {
                                strOptString6 = null;
                            }
                            if (strOptString6 != null) {
                                switch (strOptString6.hashCode()) {
                                    case 110072956:
                                        str26 = str22;
                                        if (!strOptString6.equals(obj)) {
                                            eVarN3 = jVar3.n(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                            eVar6 = eVarN3;
                                            break;
                                        }
                                        break;
                                    case 1661918620:
                                        str26 = str22;
                                        if (!strOptString6.equals(str43)) {
                                            eVarN3 = jVar3.l(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                            eVar6 = eVarN3;
                                            break;
                                        }
                                        break;
                                    case 1985100850:
                                        str26 = str22;
                                        if (!strOptString6.equals(str)) {
                                            eVarN3 = jVar3.k(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                            eVar6 = eVarN3;
                                            break;
                                        }
                                        break;
                                    case 2063676824:
                                        if (strOptString6.equals("t_progress")) {
                                            liveAreaType = LiveAreaType.f;
                                            Intrinsics.checkNotNullParameter(jSONObjectOptJSONObject16, str25);
                                            Intrinsics.checkNotNullParameter(data, str18);
                                            Intrinsics.checkNotNullParameter(liveAreaType, str19);
                                            jSONObjectOptJSONObject5 = jSONObjectOptJSONObject16.optJSONObject(str20);
                                            InterfaceC0206ge interfaceC0206ge1111 = f.a;
                                            str26 = str22;
                                            InterfaceC0856l interfaceC0856lG115 = f.g(context4, jSONObjectOptJSONObject5, data, str26);
                                            if (jSONObjectOptJSONObject5 != null) {
                                                strOptString7 = jSONObjectOptJSONObject5.optString(str23);
                                            } else {
                                                strOptString7 = null;
                                            }
                                            linkedHashMap4 = new LinkedHashMap();
                                            jSONObjectOptJSONObject6 = jSONObjectOptJSONObject16.optJSONObject("progress");
                                            jSONObjectOptJSONObject7 = jSONObjectOptJSONObject16.optJSONObject(str10);
                                            str28 = str8;
                                            jSONObjectOptJSONObject8 = jSONObjectOptJSONObject16.optJSONObject(str28);
                                            jSONArrayOptJSONArray6 = jSONObjectOptJSONObject16.optJSONArray(str24);
                                            if (jSONObjectOptJSONObject7 != null) {
                                                linkedHashMap4.put("pic", lE);
                                            }
                                            oVar3 = oVar2;
                                            if (jSONObjectOptJSONObject8 != null) {
                                                linkedHashMap4.put(str28, jVar3.b(jSONObjectOptJSONObject8, data, liveAreaType, oVar3.j, 0));
                                            }
                                            if (jSONArrayOptJSONArray6 == null) {
                                                data = statusBarNotification;
                                            } else {
                                                length4 = jSONArrayOptJSONArray6.length();
                                                if (1 <= length4) {
                                                    jSONArrayOptJSONArray6 = null;
                                                } else {
                                                    jSONArrayOptJSONArray6 = null;
                                                }
                                                if (jSONArrayOptJSONArray6 == null) {
                                                    data = statusBarNotification;
                                                } else {
                                                    jSONObjectOptJSONObject9 = jSONArrayOptJSONArray6.optJSONObject(0);
                                                    if (jSONObjectOptJSONObject9 != null) {
                                                        linkedHashMap4.put(obj2, jVar3.b(jSONObjectOptJSONObject9, statusBarNotification, liveAreaType, oVar3.n, 0));
                                                    }
                                                    if (jSONArrayOptJSONArray6.length() == 2) {
                                                        data = statusBarNotification;
                                                    } else {
                                                        data = statusBarNotification;
                                                    }
                                                }
                                            }
                                            if (jSONObjectOptJSONObject6 != null) {
                                                linkedHashMap4.put("progress", jVar3.f(jSONObjectOptJSONObject6, data));
                                            }
                                            eVar6 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString7, LayoutAlign.b), LACardSectionStyle.l, linkedHashMap4, interfaceC0856lG115, null, 16);
                                        } else {
                                            str26 = str22;
                                        }
                                        break;
                                    default:
                                        str26 = str22;
                                        break;
                                }
                                InterfaceC0206ge interfaceC0206ge1112 = f.a;
                                context5 = context;
                                InterfaceC0856l interfaceC0856lG116 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                                if (jSONObjectOptJSONObject17 != null) {
                                    com.oplus.systemui.plugins.shared.data.protocol.a aVarG111 = g();
                                    String strOptString1111118 = jSONObjectOptJSONObject17.optString("primaryColor");
                                    Intrinsics.checkNotNullExpressionValue(strOptString1111118, "optString(...)");
                                    num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG111, context5, strOptString1111118, data).E();
                                    if (num != null) {
                                        color = num.intValue();
                                    } else {
                                        color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                    }
                                } else {
                                    color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                }
                                if (jSONObjectOptJSONObject17 != null) {
                                    com.oplus.systemui.plugins.shared.data.protocol.a aVarG112 = g();
                                    String strOptString1111119 = jSONObjectOptJSONObject17.optString("bgLight");
                                    Intrinsics.checkNotNullExpressionValue(strOptString1111119, "optString(...)");
                                    str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG112, context5, strOptString1111119, data).E();
                                    if (str27 != null) {
                                        str17 = str27;
                                    }
                                }
                                return new m(interfaceC0856lG116, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                            }
                            str26 = str22;
                            eVar6 = null;
                            InterfaceC0206ge interfaceC0206ge1113 = f.a;
                            context5 = context;
                            InterfaceC0856l interfaceC0856lG117 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                            if (jSONObjectOptJSONObject17 != null) {
                                com.oplus.systemui.plugins.shared.data.protocol.a aVarG113 = g();
                                String strOptString11111110 = jSONObjectOptJSONObject17.optString("primaryColor");
                                Intrinsics.checkNotNullExpressionValue(strOptString11111110, "optString(...)");
                                num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG113, context5, strOptString11111110, data).E();
                                if (num != null) {
                                    color = num.intValue();
                                } else {
                                    color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                }
                            } else {
                                color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                            }
                            if (jSONObjectOptJSONObject17 != null) {
                                com.oplus.systemui.plugins.shared.data.protocol.a aVarG114 = g();
                                String strOptString11111111 = jSONObjectOptJSONObject17.optString("bgLight");
                                Intrinsics.checkNotNullExpressionValue(strOptString11111111, "optString(...)");
                                str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG114, context5, strOptString11111111, data).E();
                                if (str27 != null) {
                                    str17 = str27;
                                }
                            }
                            return new m(interfaceC0856lG117, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                        }
                        str7 = str6;
                        break;
                        break;
                    case 110072956:
                        if (!strOptString2.equals(obj)) {
                            Intrinsics.checkNotNull(jSONObjectOptJSONObject15);
                            eVarN2 = jVar3.n(jSONObjectOptJSONObject15, data, LiveAreaType.d);
                            obj = obj;
                            str10 = "icon";
                            str11 = "cardData";
                            str12 = "labels";
                            eVar4 = eVarN2;
                            str14 = "background";
                            obj3 = "subContent";
                            str13 = "attr";
                            str8 = "title";
                            str17 = "";
                            if (divider != null) {
                                LiveAreaType areaType11 = LiveAreaType.f;
                                Intrinsics.checkNotNullParameter(divider, str11);
                                Intrinsics.checkNotNullParameter(data, "data");
                                Intrinsics.checkNotNullParameter(areaType11, "areaType");
                                jSONObjectOptJSONObject11 = divider.optJSONObject(str13);
                                InterfaceC0206ge interfaceC0206ge1114 = f.a;
                                String str411110 = str14;
                                InterfaceC0856l interfaceC0856lG118 = f.g(context2, jSONObjectOptJSONObject11, data, str411110);
                                str29 = str2;
                                if (jSONObjectOptJSONObject11 != null) {
                                    strOptString8 = jSONObjectOptJSONObject11.optString(str29);
                                } else {
                                    strOptString8 = null;
                                }
                                LinkedHashMap linkedHashMap12 = new LinkedHashMap();
                                Intrinsics.checkNotNullParameter(divider, "divider");
                                Intrinsics.checkNotNullParameter(data, "data");
                                str30 = strOptString8;
                                str31 = "divider";
                                String str411111 = divider.optString(str6);
                                Intrinsics.checkNotNullExpressionValue(str411111, "optString(...)");
                                str32 = str411110;
                                Intrinsics.checkNotNullParameter(str411111, "str");
                                upperCase = str411111.toUpperCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                iHashCode = upperCase.hashCode();
                                str33 = str6;
                                switch (iHashCode) {
                                    case -218451411:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("PROGRESS")) {
                                            dividerType = DividerType.e;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 79210:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("PIC")) {
                                            dividerType = DividerType.d;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 2009355185:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("DASHED")) {
                                            dividerType = DividerType.c;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 2022325802:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("DOTTED")) {
                                            dividerType = DividerType.f;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 2147186322:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("DOTTED_SMALL")) {
                                            dividerType = DividerType.g;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    default:
                                        switch (iHashCode) {
                                            case 49:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals(PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON)) {
                                                    dividerType = DividerType.c;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case 50:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("2")) {
                                                    dividerType = DividerType.d;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case 51:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("3")) {
                                                    dividerType = DividerType.e;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case VibrateUtils.VIBRATE_SOFT_MIN_INTENSITY /* 52 */:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("4")) {
                                                    dividerType = DividerType.f;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case 53:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("5")) {
                                                    dividerType = DividerType.g;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            default:
                                                str34 = "toUpperCase(...)";
                                                dividerType = DividerType.b;
                                                break;
                                        }
                                        break;
                                }
                                dividerType2 = dividerType;
                                String strOptString11111112 = divider.optString("src");
                                Intrinsics.checkNotNullExpressionValue(strOptString11111112, "optString(...)");
                                Drawable drawableS7 = f.s(context7, jVar3.g(data, strOptString11111112));
                                String strOptString11111113 = divider.optString("color");
                                Intrinsics.checkNotNullExpressionValue(strOptString11111113, "optString(...)");
                                Integer num14 = (Integer) jVar3.g(data, strOptString11111113);
                                String strOptString11111114 = divider.optString("bgColor");
                                Intrinsics.checkNotNullExpressionValue(strOptString11111114, "optString(...)");
                                Integer num15 = (Integer) jVar3.g(data, strOptString11111114);
                                str35 = str12;
                                jSONArrayOptJSONArray7 = divider.optJSONArray(str35);
                                if (jSONArrayOptJSONArray7 == null) {
                                    jSONArrayOptJSONArray7 = divider.optJSONArray("lables");
                                }
                                str36 = PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON;
                                jVar = jVar3;
                                listBuilder = new ListBuilder(10);
                                if (jSONArrayOptJSONArray7 != null) {
                                    str38 = str35;
                                    iMin = Math.min(jSONArrayOptJSONArray7.length(), 4);
                                    i = 0;
                                    while (i < iMin) {
                                        int i18 = iMin;
                                        int i19 = i;
                                        jSONObjectOptJSONObject13 = jSONArrayOptJSONArray7.optJSONObject(i19);
                                        if (jSONObjectOptJSONObject13 == null) {
                                            jVar2 = jVar;
                                            str39 = str33;
                                            str40 = str29;
                                            listBuilder2 = listBuilder;
                                        } else {
                                            jVar2 = jVar;
                                            str39 = str33;
                                            str40 = str29;
                                            listBuilder2 = listBuilder;
                                            listBuilder2.add(jVar2.b(jSONObjectOptJSONObject13, data, LiveAreaType.f, oVar.q, 0));
                                        }
                                        i = i19 + 1;
                                        str33 = str39;
                                        context2 = context2;
                                        listBuilder = listBuilder2;
                                        jVar = jVar2;
                                        dividerType2 = dividerType2;
                                        str13 = str13;
                                        str3 = str3;
                                        str30 = str30;
                                        iMin = i18;
                                        jSONArrayOptJSONArray7 = jSONArrayOptJSONArray7;
                                        str32 = str32;
                                        str29 = str40;
                                        str38 = str38;
                                        str36 = str36;
                                        str11 = str11;
                                        str34 = str34;
                                        str41 = str41;
                                        str31 = str31;
                                        oVar = oVar;
                                    }
                                    str24 = str38;
                                } else {
                                    str24 = str35;
                                }
                                String str411112 = str33;
                                context4 = context2;
                                str21 = str411112;
                                oVar2 = oVar;
                                str23 = str29;
                                String str411113 = str31;
                                str22 = str32;
                                jVar3 = jVar;
                                str18 = str41;
                                String str411114 = str30;
                                str37 = str34;
                                str19 = str3;
                                str25 = str11;
                                String str411115 = str36;
                                str20 = str13;
                                dividerType3 = dividerType2;
                                ListBuilder listBuilderH7 = AbstractC0324kl.h(listBuilder);
                                InterfaceC0206ge interfaceC0206ge1115 = f.a;
                                strOptString9 = divider.optString("labelsArr");
                                if (strOptString9 != null) {
                                    upperCase2 = strOptString9.toUpperCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(upperCase2, str37);
                                } else {
                                    upperCase2 = null;
                                }
                                if (Intrinsics.areEqual(upperCase2, "SYD")) {
                                    dividerLabelsLayout = DividerLabelsLayout.c;
                                } else {
                                    dividerLabelsLayout = DividerLabelsLayout.b;
                                }
                                DividerLabelsLayout dividerLabelsLayout8 = dividerLabelsLayout;
                                Intrinsics.checkNotNullParameter(divider, str411113);
                                Intrinsics.checkNotNullParameter(dividerType3, str21);
                                String strOptString11111115 = divider.optString("dotDiameter", "");
                                Intrinsics.checkNotNullExpressionValue(strOptString11111115, "optString(...)");
                                string = StringsKt__StringsKt.trim((CharSequence) strOptString11111115).toString();
                                if (string.length() > 0) {
                                    fValueOf = StringsKt.toFloatOrNull(string);
                                    if (fValueOf == null) {
                                        iOrdinal2 = dividerType3.ordinal();
                                        if (iOrdinal2 != 4) {
                                            fValueOf = Float.valueOf(4.0f);
                                        } else if (iOrdinal2 != 5) {
                                            fValueOf = null;
                                        } else {
                                            fValueOf = Float.valueOf(3.0f);
                                        }
                                    }
                                } else {
                                    iOrdinal = dividerType3.ordinal();
                                    if (iOrdinal != 4) {
                                        fValueOf = Float.valueOf(4.0f);
                                    } else if (iOrdinal != 5) {
                                        fValueOf = null;
                                    } else {
                                        fValueOf = Float.valueOf(3.0f);
                                    }
                                }
                                Float f13 = fValueOf;
                                jSONObjectOptJSONObject12 = divider.optJSONObject("progress");
                                if (jSONObjectOptJSONObject12 != null) {
                                    LiveAreaType liveAreaType8 = LiveAreaType.b;
                                    oF = jVar3.f(jSONObjectOptJSONObject12, data);
                                } else {
                                    oF = null;
                                }
                                String strOptString11111116 = divider.optString(HLogConst.KEY_SIZE, str411115);
                                Intrinsics.checkNotNullExpressionValue(strOptString11111116, "optString(...)");
                                float f14 = Float.parseFloat(strOptString11111116);
                                String strOptString11111117 = divider.optString("desc");
                                Intrinsics.checkNotNullExpressionValue(strOptString11111117, "optString(...)");
                                linkedHashMap12.put("dividerContainer", new com.oplus.systemui.plugins.shared.template.component.model.t(dividerType3, drawableS7, num14, num15, oF, f14, f13, strOptString11111117, listBuilderH7, dividerLabelsLayout8));
                                eVar5 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(str411114, LayoutAlign.b), LACardSectionStyle.j, linkedHashMap12, interfaceC0856lG118, null, 16);
                            } else {
                                oVar2 = oVar;
                                str18 = "data";
                                str19 = "areaType";
                                str20 = str13;
                                context4 = context2;
                                str21 = str6;
                                str22 = str14;
                                str23 = str2;
                                str24 = str12;
                                str25 = str11;
                                eVar5 = null;
                            }
                            if (jSONObjectOptJSONObject16 != null) {
                                strOptString6 = jSONObjectOptJSONObject16.optString(str21);
                            } else {
                                strOptString6 = null;
                            }
                            if (strOptString6 != null) {
                                switch (strOptString6.hashCode()) {
                                    case 110072956:
                                        str26 = str22;
                                        if (!strOptString6.equals(obj)) {
                                            eVarN3 = jVar3.n(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                            eVar6 = eVarN3;
                                            break;
                                        }
                                        break;
                                    case 1661918620:
                                        str26 = str22;
                                        if (!strOptString6.equals(str43)) {
                                            eVarN3 = jVar3.l(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                            eVar6 = eVarN3;
                                            break;
                                        }
                                        break;
                                    case 1985100850:
                                        str26 = str22;
                                        if (!strOptString6.equals(str)) {
                                            eVarN3 = jVar3.k(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                            eVar6 = eVarN3;
                                            break;
                                        }
                                        break;
                                    case 2063676824:
                                        if (strOptString6.equals("t_progress")) {
                                            liveAreaType = LiveAreaType.f;
                                            Intrinsics.checkNotNullParameter(jSONObjectOptJSONObject16, str25);
                                            Intrinsics.checkNotNullParameter(data, str18);
                                            Intrinsics.checkNotNullParameter(liveAreaType, str19);
                                            jSONObjectOptJSONObject5 = jSONObjectOptJSONObject16.optJSONObject(str20);
                                            InterfaceC0206ge interfaceC0206ge1116 = f.a;
                                            str26 = str22;
                                            InterfaceC0856l interfaceC0856lG119 = f.g(context4, jSONObjectOptJSONObject5, data, str26);
                                            if (jSONObjectOptJSONObject5 != null) {
                                                strOptString7 = jSONObjectOptJSONObject5.optString(str23);
                                            } else {
                                                strOptString7 = null;
                                            }
                                            linkedHashMap4 = new LinkedHashMap();
                                            jSONObjectOptJSONObject6 = jSONObjectOptJSONObject16.optJSONObject("progress");
                                            jSONObjectOptJSONObject7 = jSONObjectOptJSONObject16.optJSONObject(str10);
                                            str28 = str8;
                                            jSONObjectOptJSONObject8 = jSONObjectOptJSONObject16.optJSONObject(str28);
                                            jSONArrayOptJSONArray6 = jSONObjectOptJSONObject16.optJSONArray(str24);
                                            if (jSONObjectOptJSONObject7 != null) {
                                                linkedHashMap4.put("pic", lE);
                                            }
                                            oVar3 = oVar2;
                                            if (jSONObjectOptJSONObject8 != null) {
                                                linkedHashMap4.put(str28, jVar3.b(jSONObjectOptJSONObject8, data, liveAreaType, oVar3.j, 0));
                                            }
                                            if (jSONArrayOptJSONArray6 == null) {
                                                data = statusBarNotification;
                                            } else {
                                                length4 = jSONArrayOptJSONArray6.length();
                                                if (1 <= length4) {
                                                    jSONArrayOptJSONArray6 = null;
                                                } else {
                                                    jSONArrayOptJSONArray6 = null;
                                                }
                                                if (jSONArrayOptJSONArray6 == null) {
                                                    data = statusBarNotification;
                                                } else {
                                                    jSONObjectOptJSONObject9 = jSONArrayOptJSONArray6.optJSONObject(0);
                                                    if (jSONObjectOptJSONObject9 != null) {
                                                        linkedHashMap4.put(obj2, jVar3.b(jSONObjectOptJSONObject9, statusBarNotification, liveAreaType, oVar3.n, 0));
                                                    }
                                                    if (jSONArrayOptJSONArray6.length() == 2) {
                                                        data = statusBarNotification;
                                                    } else {
                                                        data = statusBarNotification;
                                                    }
                                                }
                                            }
                                            if (jSONObjectOptJSONObject6 != null) {
                                                linkedHashMap4.put("progress", jVar3.f(jSONObjectOptJSONObject6, data));
                                            }
                                            eVar6 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString7, LayoutAlign.b), LACardSectionStyle.l, linkedHashMap4, interfaceC0856lG119, null, 16);
                                        } else {
                                            str26 = str22;
                                        }
                                        break;
                                    default:
                                        str26 = str22;
                                        break;
                                }
                                InterfaceC0206ge interfaceC0206ge1117 = f.a;
                                context5 = context;
                                InterfaceC0856l interfaceC0856lG1110 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                                if (jSONObjectOptJSONObject17 != null) {
                                    com.oplus.systemui.plugins.shared.data.protocol.a aVarG115 = g();
                                    String strOptString11111118 = jSONObjectOptJSONObject17.optString("primaryColor");
                                    Intrinsics.checkNotNullExpressionValue(strOptString11111118, "optString(...)");
                                    num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG115, context5, strOptString11111118, data).E();
                                    if (num != null) {
                                        color = num.intValue();
                                    } else {
                                        color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                    }
                                } else {
                                    color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                }
                                if (jSONObjectOptJSONObject17 != null) {
                                    com.oplus.systemui.plugins.shared.data.protocol.a aVarG116 = g();
                                    String strOptString11111119 = jSONObjectOptJSONObject17.optString("bgLight");
                                    Intrinsics.checkNotNullExpressionValue(strOptString11111119, "optString(...)");
                                    str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG116, context5, strOptString11111119, data).E();
                                    if (str27 != null) {
                                        str17 = str27;
                                    }
                                }
                                return new m(interfaceC0856lG1110, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                            }
                            str26 = str22;
                            eVar6 = null;
                            InterfaceC0206ge interfaceC0206ge1118 = f.a;
                            context5 = context;
                            InterfaceC0856l interfaceC0856lG1111 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                            if (jSONObjectOptJSONObject17 != null) {
                                com.oplus.systemui.plugins.shared.data.protocol.a aVarG117 = g();
                                String strOptString111111110 = jSONObjectOptJSONObject17.optString("primaryColor");
                                Intrinsics.checkNotNullExpressionValue(strOptString111111110, "optString(...)");
                                num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG117, context5, strOptString111111110, data).E();
                                if (num != null) {
                                    color = num.intValue();
                                } else {
                                    color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                }
                            } else {
                                color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                            }
                            if (jSONObjectOptJSONObject17 != null) {
                                com.oplus.systemui.plugins.shared.data.protocol.a aVarG118 = g();
                                String strOptString111111111 = jSONObjectOptJSONObject17.optString("bgLight");
                                Intrinsics.checkNotNullExpressionValue(strOptString111111111, "optString(...)");
                                str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG118, context5, strOptString111111111, data).E();
                                if (str27 != null) {
                                    str17 = str27;
                                }
                            }
                            return new m(interfaceC0856lG1111, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                        }
                        str7 = str6;
                        break;
                        break;
                    case 1661918620:
                        if (!strOptString2.equals("t_custom")) {
                            eVarN2 = jVar3.l(cardData, data, LiveAreaType.d);
                            str10 = "icon";
                            str11 = "cardData";
                            str12 = "labels";
                            eVar4 = eVarN2;
                            str14 = "background";
                            obj3 = "subContent";
                            str13 = "attr";
                            str8 = "title";
                            str17 = "";
                            if (divider != null) {
                                LiveAreaType areaType12 = LiveAreaType.f;
                                Intrinsics.checkNotNullParameter(divider, str11);
                                Intrinsics.checkNotNullParameter(data, "data");
                                Intrinsics.checkNotNullParameter(areaType12, "areaType");
                                jSONObjectOptJSONObject11 = divider.optJSONObject(str13);
                                InterfaceC0206ge interfaceC0206ge1119 = f.a;
                                String str411116 = str14;
                                InterfaceC0856l interfaceC0856lG1112 = f.g(context2, jSONObjectOptJSONObject11, data, str411116);
                                str29 = str2;
                                if (jSONObjectOptJSONObject11 != null) {
                                    strOptString8 = jSONObjectOptJSONObject11.optString(str29);
                                } else {
                                    strOptString8 = null;
                                }
                                LinkedHashMap linkedHashMap13 = new LinkedHashMap();
                                Intrinsics.checkNotNullParameter(divider, "divider");
                                Intrinsics.checkNotNullParameter(data, "data");
                                str30 = strOptString8;
                                str31 = "divider";
                                String str411117 = divider.optString(str6);
                                Intrinsics.checkNotNullExpressionValue(str411117, "optString(...)");
                                str32 = str411116;
                                Intrinsics.checkNotNullParameter(str411117, "str");
                                upperCase = str411117.toUpperCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                iHashCode = upperCase.hashCode();
                                str33 = str6;
                                switch (iHashCode) {
                                    case -218451411:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("PROGRESS")) {
                                            dividerType = DividerType.e;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 79210:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("PIC")) {
                                            dividerType = DividerType.d;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 2009355185:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("DASHED")) {
                                            dividerType = DividerType.c;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 2022325802:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("DOTTED")) {
                                            dividerType = DividerType.f;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 2147186322:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("DOTTED_SMALL")) {
                                            dividerType = DividerType.g;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    default:
                                        switch (iHashCode) {
                                            case 49:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals(PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON)) {
                                                    dividerType = DividerType.c;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case 50:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("2")) {
                                                    dividerType = DividerType.d;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case 51:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("3")) {
                                                    dividerType = DividerType.e;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case VibrateUtils.VIBRATE_SOFT_MIN_INTENSITY /* 52 */:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("4")) {
                                                    dividerType = DividerType.f;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case 53:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("5")) {
                                                    dividerType = DividerType.g;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            default:
                                                str34 = "toUpperCase(...)";
                                                dividerType = DividerType.b;
                                                break;
                                        }
                                        break;
                                }
                                dividerType2 = dividerType;
                                String strOptString111111112 = divider.optString("src");
                                Intrinsics.checkNotNullExpressionValue(strOptString111111112, "optString(...)");
                                Drawable drawableS8 = f.s(context7, jVar3.g(data, strOptString111111112));
                                String strOptString111111113 = divider.optString("color");
                                Intrinsics.checkNotNullExpressionValue(strOptString111111113, "optString(...)");
                                Integer num16 = (Integer) jVar3.g(data, strOptString111111113);
                                String strOptString111111114 = divider.optString("bgColor");
                                Intrinsics.checkNotNullExpressionValue(strOptString111111114, "optString(...)");
                                Integer num17 = (Integer) jVar3.g(data, strOptString111111114);
                                str35 = str12;
                                jSONArrayOptJSONArray7 = divider.optJSONArray(str35);
                                if (jSONArrayOptJSONArray7 == null) {
                                    jSONArrayOptJSONArray7 = divider.optJSONArray("lables");
                                }
                                str36 = PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON;
                                jVar = jVar3;
                                listBuilder = new ListBuilder(10);
                                if (jSONArrayOptJSONArray7 != null) {
                                    str38 = str35;
                                    iMin = Math.min(jSONArrayOptJSONArray7.length(), 4);
                                    i = 0;
                                    while (i < iMin) {
                                        int i110 = iMin;
                                        int i111 = i;
                                        jSONObjectOptJSONObject13 = jSONArrayOptJSONArray7.optJSONObject(i111);
                                        if (jSONObjectOptJSONObject13 == null) {
                                            jVar2 = jVar;
                                            str39 = str33;
                                            str40 = str29;
                                            listBuilder2 = listBuilder;
                                        } else {
                                            jVar2 = jVar;
                                            str39 = str33;
                                            str40 = str29;
                                            listBuilder2 = listBuilder;
                                            listBuilder2.add(jVar2.b(jSONObjectOptJSONObject13, data, LiveAreaType.f, oVar.q, 0));
                                        }
                                        i = i111 + 1;
                                        str33 = str39;
                                        context2 = context2;
                                        listBuilder = listBuilder2;
                                        jVar = jVar2;
                                        dividerType2 = dividerType2;
                                        str13 = str13;
                                        str3 = str3;
                                        str30 = str30;
                                        iMin = i110;
                                        jSONArrayOptJSONArray7 = jSONArrayOptJSONArray7;
                                        str32 = str32;
                                        str29 = str40;
                                        str38 = str38;
                                        str36 = str36;
                                        str11 = str11;
                                        str34 = str34;
                                        str41 = str41;
                                        str31 = str31;
                                        oVar = oVar;
                                    }
                                    str24 = str38;
                                } else {
                                    str24 = str35;
                                }
                                String str411118 = str33;
                                context4 = context2;
                                str21 = str411118;
                                oVar2 = oVar;
                                str23 = str29;
                                String str411119 = str31;
                                str22 = str32;
                                jVar3 = jVar;
                                str18 = str41;
                                String str4111110 = str30;
                                str37 = str34;
                                str19 = str3;
                                str25 = str11;
                                String str4111111 = str36;
                                str20 = str13;
                                dividerType3 = dividerType2;
                                ListBuilder listBuilderH8 = AbstractC0324kl.h(listBuilder);
                                InterfaceC0206ge interfaceC0206ge11110 = f.a;
                                strOptString9 = divider.optString("labelsArr");
                                if (strOptString9 != null) {
                                    upperCase2 = strOptString9.toUpperCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(upperCase2, str37);
                                } else {
                                    upperCase2 = null;
                                }
                                if (Intrinsics.areEqual(upperCase2, "SYD")) {
                                    dividerLabelsLayout = DividerLabelsLayout.c;
                                } else {
                                    dividerLabelsLayout = DividerLabelsLayout.b;
                                }
                                DividerLabelsLayout dividerLabelsLayout9 = dividerLabelsLayout;
                                Intrinsics.checkNotNullParameter(divider, str411119);
                                Intrinsics.checkNotNullParameter(dividerType3, str21);
                                String strOptString111111115 = divider.optString("dotDiameter", "");
                                Intrinsics.checkNotNullExpressionValue(strOptString111111115, "optString(...)");
                                string = StringsKt__StringsKt.trim((CharSequence) strOptString111111115).toString();
                                if (string.length() > 0) {
                                    fValueOf = StringsKt.toFloatOrNull(string);
                                    if (fValueOf == null) {
                                        iOrdinal2 = dividerType3.ordinal();
                                        if (iOrdinal2 != 4) {
                                            fValueOf = Float.valueOf(4.0f);
                                        } else if (iOrdinal2 != 5) {
                                            fValueOf = null;
                                        } else {
                                            fValueOf = Float.valueOf(3.0f);
                                        }
                                    }
                                } else {
                                    iOrdinal = dividerType3.ordinal();
                                    if (iOrdinal != 4) {
                                        fValueOf = Float.valueOf(4.0f);
                                    } else if (iOrdinal != 5) {
                                        fValueOf = null;
                                    } else {
                                        fValueOf = Float.valueOf(3.0f);
                                    }
                                }
                                Float f15 = fValueOf;
                                jSONObjectOptJSONObject12 = divider.optJSONObject("progress");
                                if (jSONObjectOptJSONObject12 != null) {
                                    LiveAreaType liveAreaType9 = LiveAreaType.b;
                                    oF = jVar3.f(jSONObjectOptJSONObject12, data);
                                } else {
                                    oF = null;
                                }
                                String strOptString111111116 = divider.optString(HLogConst.KEY_SIZE, str4111111);
                                Intrinsics.checkNotNullExpressionValue(strOptString111111116, "optString(...)");
                                float f16 = Float.parseFloat(strOptString111111116);
                                String strOptString111111117 = divider.optString("desc");
                                Intrinsics.checkNotNullExpressionValue(strOptString111111117, "optString(...)");
                                linkedHashMap13.put("dividerContainer", new com.oplus.systemui.plugins.shared.template.component.model.t(dividerType3, drawableS8, num16, num17, oF, f16, f15, strOptString111111117, listBuilderH8, dividerLabelsLayout9));
                                eVar5 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(str4111110, LayoutAlign.b), LACardSectionStyle.j, linkedHashMap13, interfaceC0856lG1112, null, 16);
                            } else {
                                oVar2 = oVar;
                                str18 = "data";
                                str19 = "areaType";
                                str20 = str13;
                                context4 = context2;
                                str21 = str6;
                                str22 = str14;
                                str23 = str2;
                                str24 = str12;
                                str25 = str11;
                                eVar5 = null;
                            }
                            if (jSONObjectOptJSONObject16 != null) {
                                strOptString6 = jSONObjectOptJSONObject16.optString(str21);
                            } else {
                                strOptString6 = null;
                            }
                            if (strOptString6 != null) {
                                switch (strOptString6.hashCode()) {
                                    case 110072956:
                                        str26 = str22;
                                        if (!strOptString6.equals(obj)) {
                                            eVarN3 = jVar3.n(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                            eVar6 = eVarN3;
                                            break;
                                        }
                                        break;
                                    case 1661918620:
                                        str26 = str22;
                                        if (!strOptString6.equals(str43)) {
                                            eVarN3 = jVar3.l(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                            eVar6 = eVarN3;
                                            break;
                                        }
                                        break;
                                    case 1985100850:
                                        str26 = str22;
                                        if (!strOptString6.equals(str)) {
                                            eVarN3 = jVar3.k(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                            eVar6 = eVarN3;
                                            break;
                                        }
                                        break;
                                    case 2063676824:
                                        if (strOptString6.equals("t_progress")) {
                                            liveAreaType = LiveAreaType.f;
                                            Intrinsics.checkNotNullParameter(jSONObjectOptJSONObject16, str25);
                                            Intrinsics.checkNotNullParameter(data, str18);
                                            Intrinsics.checkNotNullParameter(liveAreaType, str19);
                                            jSONObjectOptJSONObject5 = jSONObjectOptJSONObject16.optJSONObject(str20);
                                            InterfaceC0206ge interfaceC0206ge11111 = f.a;
                                            str26 = str22;
                                            InterfaceC0856l interfaceC0856lG1113 = f.g(context4, jSONObjectOptJSONObject5, data, str26);
                                            if (jSONObjectOptJSONObject5 != null) {
                                                strOptString7 = jSONObjectOptJSONObject5.optString(str23);
                                            } else {
                                                strOptString7 = null;
                                            }
                                            linkedHashMap4 = new LinkedHashMap();
                                            jSONObjectOptJSONObject6 = jSONObjectOptJSONObject16.optJSONObject("progress");
                                            jSONObjectOptJSONObject7 = jSONObjectOptJSONObject16.optJSONObject(str10);
                                            str28 = str8;
                                            jSONObjectOptJSONObject8 = jSONObjectOptJSONObject16.optJSONObject(str28);
                                            jSONArrayOptJSONArray6 = jSONObjectOptJSONObject16.optJSONArray(str24);
                                            if (jSONObjectOptJSONObject7 != null) {
                                                linkedHashMap4.put("pic", lE);
                                            }
                                            oVar3 = oVar2;
                                            if (jSONObjectOptJSONObject8 != null) {
                                                linkedHashMap4.put(str28, jVar3.b(jSONObjectOptJSONObject8, data, liveAreaType, oVar3.j, 0));
                                            }
                                            if (jSONArrayOptJSONArray6 == null) {
                                                data = statusBarNotification;
                                            } else {
                                                length4 = jSONArrayOptJSONArray6.length();
                                                if (1 <= length4) {
                                                    jSONArrayOptJSONArray6 = null;
                                                } else {
                                                    jSONArrayOptJSONArray6 = null;
                                                }
                                                if (jSONArrayOptJSONArray6 == null) {
                                                    data = statusBarNotification;
                                                } else {
                                                    jSONObjectOptJSONObject9 = jSONArrayOptJSONArray6.optJSONObject(0);
                                                    if (jSONObjectOptJSONObject9 != null) {
                                                        linkedHashMap4.put(obj2, jVar3.b(jSONObjectOptJSONObject9, statusBarNotification, liveAreaType, oVar3.n, 0));
                                                    }
                                                    if (jSONArrayOptJSONArray6.length() == 2) {
                                                        data = statusBarNotification;
                                                    } else {
                                                        data = statusBarNotification;
                                                    }
                                                }
                                            }
                                            if (jSONObjectOptJSONObject6 != null) {
                                                linkedHashMap4.put("progress", jVar3.f(jSONObjectOptJSONObject6, data));
                                            }
                                            eVar6 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString7, LayoutAlign.b), LACardSectionStyle.l, linkedHashMap4, interfaceC0856lG1113, null, 16);
                                        } else {
                                            str26 = str22;
                                        }
                                        break;
                                    default:
                                        str26 = str22;
                                        break;
                                }
                                InterfaceC0206ge interfaceC0206ge11112 = f.a;
                                context5 = context;
                                InterfaceC0856l interfaceC0856lG1114 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                                if (jSONObjectOptJSONObject17 != null) {
                                    com.oplus.systemui.plugins.shared.data.protocol.a aVarG119 = g();
                                    String strOptString111111118 = jSONObjectOptJSONObject17.optString("primaryColor");
                                    Intrinsics.checkNotNullExpressionValue(strOptString111111118, "optString(...)");
                                    num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG119, context5, strOptString111111118, data).E();
                                    if (num != null) {
                                        color = num.intValue();
                                    } else {
                                        color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                    }
                                } else {
                                    color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                }
                                if (jSONObjectOptJSONObject17 != null) {
                                    com.oplus.systemui.plugins.shared.data.protocol.a aVarG1110 = g();
                                    String strOptString111111119 = jSONObjectOptJSONObject17.optString("bgLight");
                                    Intrinsics.checkNotNullExpressionValue(strOptString111111119, "optString(...)");
                                    str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG1110, context5, strOptString111111119, data).E();
                                    if (str27 != null) {
                                        str17 = str27;
                                    }
                                }
                                return new m(interfaceC0856lG1114, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                            }
                            str26 = str22;
                            eVar6 = null;
                            InterfaceC0206ge interfaceC0206ge11113 = f.a;
                            context5 = context;
                            InterfaceC0856l interfaceC0856lG1115 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                            if (jSONObjectOptJSONObject17 != null) {
                                com.oplus.systemui.plugins.shared.data.protocol.a aVarG1111 = g();
                                String strOptString1111111110 = jSONObjectOptJSONObject17.optString("primaryColor");
                                Intrinsics.checkNotNullExpressionValue(strOptString1111111110, "optString(...)");
                                num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG1111, context5, strOptString1111111110, data).E();
                                if (num != null) {
                                    color = num.intValue();
                                } else {
                                    color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                }
                            } else {
                                color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                            }
                            if (jSONObjectOptJSONObject17 != null) {
                                com.oplus.systemui.plugins.shared.data.protocol.a aVarG1112 = g();
                                String strOptString1111111111 = jSONObjectOptJSONObject17.optString("bgLight");
                                Intrinsics.checkNotNullExpressionValue(strOptString1111111111, "optString(...)");
                                str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG1112, context5, strOptString1111111111, data).E();
                                if (str27 != null) {
                                    str17 = str27;
                                }
                            }
                            return new m(interfaceC0856lG1115, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                        }
                        str7 = str6;
                        break;
                        break;
                    default:
                        str7 = str6;
                        break;
                }
            } else {
                str7 = str6;
            }
            int i112 = CustomUIParseException.b;
            if (cardData != null) {
                strOptString3 = cardData.optString(str7);
            } else {
                strOptString3 = null;
            }
            throw com.heytap.log.core.bean.b.E("parseCard", "unknown primaryData layout type", "section=info, type=" + strOptString3);
        }
        context = context6;
        eVarN = null;
        if (cardData2 != null) {
            strOptString = cardData2.optString(UTraceSQLiteHelperKt.COL_TYPE);
        } else {
            strOptString = null;
        }
        eVar = eVarN;
        oVar = jVar3.f;
        context2 = jVar3.g;
        str = "t_actions";
        str2 = "gravity";
        obj = "t_sym";
        str3 = "areaType";
        if (strOptString != null) {
            str4 = UTraceSQLiteHelperKt.COL_TYPE;
            iHashCode2 = strOptString.hashCode();
            if (iHashCode2 != -881781006) {
                if (iHashCode2 != 1661918620) {
                    if (iHashCode2 == 1985100850) {
                        eVar2 = jVar3.k(cardData2, data, LiveAreaType.e);
                        str2 = "gravity";
                        str = "t_actions";
                        str5 = "areaType=";
                    }
                    str5 = "areaType=";
                } else {
                    if (strOptString.equals("t_custom")) {
                        eVar2 = jVar3.l(cardData2, data, LiveAreaType.e);
                        str2 = "gravity";
                        str = "t_actions";
                        str5 = "areaType=";
                    }
                    str5 = "areaType=";
                }
            } else if (strOptString.equals("t_component")) {
                str5 = "areaType=";
            } else {
                areaType2 = LiveAreaType.e;
                Intrinsics.checkNotNullParameter(cardData2, "cardData");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(areaType2, "areaType");
                jSONObjectOptJSONObject14 = cardData2.optJSONObject("attr");
                InterfaceC0206ge interfaceC0206ge22 = f.a;
                InterfaceC0856l interfaceC0856lG21 = f.g(context2, jSONObjectOptJSONObject14, data, "background");
                if (jSONObjectOptJSONObject14 != null) {
                    strOptString10 = jSONObjectOptJSONObject14.optString("gravity");
                } else {
                    strOptString10 = null;
                }
                linkedHashMap5 = new LinkedHashMap();
                str = "t_actions";
                str2 = "gravity";
                if (h.h(cardData2, "Icon")) {
                    jSONObjectI3 = h.i(cardData2, "Icon");
                    if (jSONObjectI3 != null) {
                        linkedHashMap5.put("picModule", lE3);
                    }
                } else if (h.h(cardData2, "ProgressWidget")) {
                    lE2 = jVar3.e(cardData2, data, null, areaType2);
                    if (lE2 != null) {
                        linkedHashMap5.put("picModule", lE2);
                    }
                } else if (h.h(cardData2, "Chronometer")) {
                    jSONObjectI2 = h.i(cardData2, "Chronometer");
                    if (jSONObjectI2 != null) {
                        linkedHashMap5.put("labelModule", jVar3.c(jSONObjectI2, data, areaType2, oVar.n));
                    }
                } else {
                    if (h.h(cardData2, "LabelText")) {
                        int i20 = CustomUIParseException.b;
                        Iterator<String> itKeys2 = cardData2.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                        throw com.heytap.log.core.bean.b.E("cardComponentSectionConverter", "unknown section type, expected icon/ProgressWidget/chronometer/labelText", "areaType=" + areaType2 + ", keys=" + AbstractC0547sl.N(AbstractC0547sl.L(itKeys2)));
                    }
                    jSONObjectI = h.i(cardData2, "LabelText");
                    if (jSONObjectI != null) {
                        linkedHashMap5.put("labelModule", jVar3.c(jSONObjectI, data, areaType2, oVar.n));
                    }
                }
                str5 = "areaType=";
                eVar2 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString10, LayoutAlign.c), LACardSectionStyle.d, linkedHashMap5, interfaceC0856lG21, null, 16);
            }
            if (eVar2 != null) {
                vVar = null;
            } else {
                vVar = null;
            }
            if (vVar instanceof C0857m) {
                c0857m = (C0857m) vVar;
            } else {
                c0857m = null;
            }
            if (c0857m != null) {
                size = 0;
            } else {
                size = 0;
            }
            if (size >= 3) {
                z = true;
            } else {
                z = false;
            }
            str6 = str4;
            if (cardData != null) {
                strOptString2 = cardData.optString(str6);
            } else {
                strOptString2 = null;
            }
            if (strOptString2 != null) {
                eVar3 = eVar2;
                obj2 = "content";
                str8 = "title";
                str9 = str5;
                z2 = z;
                switch (strOptString2.hashCode()) {
                    case -510387603:
                        obj2 = obj2;
                        str43 = "t_custom";
                        str10 = "icon";
                        str11 = "cardData";
                        str12 = "labels";
                        obj3 = "subContent";
                        if (!strOptString2.equals("t_textinfos")) {
                            LiveAreaType areaType13 = LiveAreaType.d;
                            Intrinsics.checkNotNullParameter(cardData, str11);
                            Intrinsics.checkNotNullParameter(data, "data");
                            Intrinsics.checkNotNullParameter(areaType13, "areaType");
                            str13 = "attr";
                            jSONObjectOptJSONObject = cardData.optJSONObject(str13);
                            InterfaceC0206ge interfaceC0206ge23 = f.a;
                            str14 = "background";
                            InterfaceC0856l interfaceC0856lG22 = f.g(context2, jSONObjectOptJSONObject, data, str14);
                            str2 = str2;
                            if (jSONObjectOptJSONObject != null) {
                                context2 = context2;
                                strOptString4 = jSONObjectOptJSONObject.optString(str2);
                            } else {
                                context2 = context2;
                                strOptString4 = null;
                            }
                            jSONArrayOptJSONArray = cardData.optJSONArray("infos");
                            jSONArrayOptJSONArray2 = cardData.optJSONArray("subs");
                            linkedHashMap = new LinkedHashMap();
                            if (jSONArrayOptJSONArray2 != null) {
                                obj3 = obj3;
                                str2 = str2;
                                str14 = str14;
                                jVar3 = jVar3;
                                linkedHashMap2 = linkedHashMap;
                                str8 = "title";
                                jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                                obj2 = obj2;
                            } else {
                                obj3 = obj3;
                                str2 = str2;
                                str14 = str14;
                                jVar3 = jVar3;
                                linkedHashMap2 = linkedHashMap;
                                str8 = "title";
                                jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                                obj2 = obj2;
                            }
                            if (jSONArrayOptJSONArray != null) {
                                data = statusBarNotification;
                            } else {
                                data = statusBarNotification;
                            }
                            eVar4 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString4, LayoutAlign.b), LACardSectionStyle.h, linkedHashMap2, interfaceC0856lG22, null, 16);
                            str17 = "";
                            if (divider != null) {
                                LiveAreaType areaType14 = LiveAreaType.f;
                                Intrinsics.checkNotNullParameter(divider, str11);
                                Intrinsics.checkNotNullParameter(data, "data");
                                Intrinsics.checkNotNullParameter(areaType14, "areaType");
                                jSONObjectOptJSONObject11 = divider.optJSONObject(str13);
                                InterfaceC0206ge interfaceC0206ge11114 = f.a;
                                String str4111112 = str14;
                                InterfaceC0856l interfaceC0856lG1116 = f.g(context2, jSONObjectOptJSONObject11, data, str4111112);
                                str29 = str2;
                                if (jSONObjectOptJSONObject11 != null) {
                                    strOptString8 = jSONObjectOptJSONObject11.optString(str29);
                                } else {
                                    strOptString8 = null;
                                }
                                LinkedHashMap linkedHashMap14 = new LinkedHashMap();
                                Intrinsics.checkNotNullParameter(divider, "divider");
                                Intrinsics.checkNotNullParameter(data, "data");
                                str30 = strOptString8;
                                str31 = "divider";
                                String str4111113 = divider.optString(str6);
                                Intrinsics.checkNotNullExpressionValue(str4111113, "optString(...)");
                                str32 = str4111112;
                                Intrinsics.checkNotNullParameter(str4111113, "str");
                                upperCase = str4111113.toUpperCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                iHashCode = upperCase.hashCode();
                                str33 = str6;
                                switch (iHashCode) {
                                    case -218451411:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("PROGRESS")) {
                                            dividerType = DividerType.e;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 79210:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("PIC")) {
                                            dividerType = DividerType.d;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 2009355185:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("DASHED")) {
                                            dividerType = DividerType.c;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 2022325802:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("DOTTED")) {
                                            dividerType = DividerType.f;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 2147186322:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("DOTTED_SMALL")) {
                                            dividerType = DividerType.g;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    default:
                                        switch (iHashCode) {
                                            case 49:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals(PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON)) {
                                                    dividerType = DividerType.c;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case 50:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("2")) {
                                                    dividerType = DividerType.d;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case 51:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("3")) {
                                                    dividerType = DividerType.e;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case VibrateUtils.VIBRATE_SOFT_MIN_INTENSITY /* 52 */:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("4")) {
                                                    dividerType = DividerType.f;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case 53:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("5")) {
                                                    dividerType = DividerType.g;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            default:
                                                str34 = "toUpperCase(...)";
                                                dividerType = DividerType.b;
                                                break;
                                        }
                                        break;
                                }
                                dividerType2 = dividerType;
                                String strOptString1111111112 = divider.optString("src");
                                Intrinsics.checkNotNullExpressionValue(strOptString1111111112, "optString(...)");
                                Drawable drawableS9 = f.s(context7, jVar3.g(data, strOptString1111111112));
                                String strOptString1111111113 = divider.optString("color");
                                Intrinsics.checkNotNullExpressionValue(strOptString1111111113, "optString(...)");
                                Integer num18 = (Integer) jVar3.g(data, strOptString1111111113);
                                String strOptString1111111114 = divider.optString("bgColor");
                                Intrinsics.checkNotNullExpressionValue(strOptString1111111114, "optString(...)");
                                Integer num19 = (Integer) jVar3.g(data, strOptString1111111114);
                                str35 = str12;
                                jSONArrayOptJSONArray7 = divider.optJSONArray(str35);
                                if (jSONArrayOptJSONArray7 == null) {
                                    jSONArrayOptJSONArray7 = divider.optJSONArray("lables");
                                }
                                str36 = PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON;
                                jVar = jVar3;
                                listBuilder = new ListBuilder(10);
                                if (jSONArrayOptJSONArray7 != null) {
                                    str38 = str35;
                                    iMin = Math.min(jSONArrayOptJSONArray7.length(), 4);
                                    i = 0;
                                    while (i < iMin) {
                                        int i113 = iMin;
                                        int i114 = i;
                                        jSONObjectOptJSONObject13 = jSONArrayOptJSONArray7.optJSONObject(i114);
                                        if (jSONObjectOptJSONObject13 == null) {
                                            jVar2 = jVar;
                                            str39 = str33;
                                            str40 = str29;
                                            listBuilder2 = listBuilder;
                                        } else {
                                            jVar2 = jVar;
                                            str39 = str33;
                                            str40 = str29;
                                            listBuilder2 = listBuilder;
                                            listBuilder2.add(jVar2.b(jSONObjectOptJSONObject13, data, LiveAreaType.f, oVar.q, 0));
                                        }
                                        i = i114 + 1;
                                        str33 = str39;
                                        context2 = context2;
                                        listBuilder = listBuilder2;
                                        jVar = jVar2;
                                        dividerType2 = dividerType2;
                                        str13 = str13;
                                        str3 = str3;
                                        str30 = str30;
                                        iMin = i113;
                                        jSONArrayOptJSONArray7 = jSONArrayOptJSONArray7;
                                        str32 = str32;
                                        str29 = str40;
                                        str38 = str38;
                                        str36 = str36;
                                        str11 = str11;
                                        str34 = str34;
                                        str41 = str41;
                                        str31 = str31;
                                        oVar = oVar;
                                    }
                                    str24 = str38;
                                } else {
                                    str24 = str35;
                                }
                                String str4111114 = str33;
                                context4 = context2;
                                str21 = str4111114;
                                oVar2 = oVar;
                                str23 = str29;
                                String str4111115 = str31;
                                str22 = str32;
                                jVar3 = jVar;
                                str18 = str41;
                                String str4111116 = str30;
                                str37 = str34;
                                str19 = str3;
                                str25 = str11;
                                String str4111117 = str36;
                                str20 = str13;
                                dividerType3 = dividerType2;
                                ListBuilder listBuilderH9 = AbstractC0324kl.h(listBuilder);
                                InterfaceC0206ge interfaceC0206ge11115 = f.a;
                                strOptString9 = divider.optString("labelsArr");
                                if (strOptString9 != null) {
                                    upperCase2 = strOptString9.toUpperCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(upperCase2, str37);
                                } else {
                                    upperCase2 = null;
                                }
                                if (Intrinsics.areEqual(upperCase2, "SYD")) {
                                    dividerLabelsLayout = DividerLabelsLayout.c;
                                } else {
                                    dividerLabelsLayout = DividerLabelsLayout.b;
                                }
                                DividerLabelsLayout dividerLabelsLayout10 = dividerLabelsLayout;
                                Intrinsics.checkNotNullParameter(divider, str4111115);
                                Intrinsics.checkNotNullParameter(dividerType3, str21);
                                String strOptString1111111115 = divider.optString("dotDiameter", "");
                                Intrinsics.checkNotNullExpressionValue(strOptString1111111115, "optString(...)");
                                string = StringsKt__StringsKt.trim((CharSequence) strOptString1111111115).toString();
                                if (string.length() > 0) {
                                    fValueOf = StringsKt.toFloatOrNull(string);
                                    if (fValueOf == null) {
                                        iOrdinal2 = dividerType3.ordinal();
                                        if (iOrdinal2 != 4) {
                                            fValueOf = Float.valueOf(4.0f);
                                        } else if (iOrdinal2 != 5) {
                                            fValueOf = null;
                                        } else {
                                            fValueOf = Float.valueOf(3.0f);
                                        }
                                    }
                                } else {
                                    iOrdinal = dividerType3.ordinal();
                                    if (iOrdinal != 4) {
                                        fValueOf = Float.valueOf(4.0f);
                                    } else if (iOrdinal != 5) {
                                        fValueOf = null;
                                    } else {
                                        fValueOf = Float.valueOf(3.0f);
                                    }
                                }
                                Float f17 = fValueOf;
                                jSONObjectOptJSONObject12 = divider.optJSONObject("progress");
                                if (jSONObjectOptJSONObject12 != null) {
                                    LiveAreaType liveAreaType10 = LiveAreaType.b;
                                    oF = jVar3.f(jSONObjectOptJSONObject12, data);
                                } else {
                                    oF = null;
                                }
                                String strOptString1111111116 = divider.optString(HLogConst.KEY_SIZE, str4111117);
                                Intrinsics.checkNotNullExpressionValue(strOptString1111111116, "optString(...)");
                                float f18 = Float.parseFloat(strOptString1111111116);
                                String strOptString1111111117 = divider.optString("desc");
                                Intrinsics.checkNotNullExpressionValue(strOptString1111111117, "optString(...)");
                                linkedHashMap14.put("dividerContainer", new com.oplus.systemui.plugins.shared.template.component.model.t(dividerType3, drawableS9, num18, num19, oF, f18, f17, strOptString1111111117, listBuilderH9, dividerLabelsLayout10));
                                eVar5 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(str4111116, LayoutAlign.b), LACardSectionStyle.j, linkedHashMap14, interfaceC0856lG1116, null, 16);
                            } else {
                                oVar2 = oVar;
                                str18 = "data";
                                str19 = "areaType";
                                str20 = str13;
                                context4 = context2;
                                str21 = str6;
                                str22 = str14;
                                str23 = str2;
                                str24 = str12;
                                str25 = str11;
                                eVar5 = null;
                            }
                            if (jSONObjectOptJSONObject16 != null) {
                                strOptString6 = jSONObjectOptJSONObject16.optString(str21);
                            } else {
                                strOptString6 = null;
                            }
                            if (strOptString6 != null) {
                                switch (strOptString6.hashCode()) {
                                    case 110072956:
                                        str26 = str22;
                                        if (!strOptString6.equals(obj)) {
                                            eVarN3 = jVar3.n(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                            eVar6 = eVarN3;
                                            break;
                                        }
                                        break;
                                    case 1661918620:
                                        str26 = str22;
                                        if (!strOptString6.equals(str43)) {
                                            eVarN3 = jVar3.l(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                            eVar6 = eVarN3;
                                            break;
                                        }
                                        break;
                                    case 1985100850:
                                        str26 = str22;
                                        if (!strOptString6.equals(str)) {
                                            eVarN3 = jVar3.k(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                            eVar6 = eVarN3;
                                            break;
                                        }
                                        break;
                                    case 2063676824:
                                        if (strOptString6.equals("t_progress")) {
                                            liveAreaType = LiveAreaType.f;
                                            Intrinsics.checkNotNullParameter(jSONObjectOptJSONObject16, str25);
                                            Intrinsics.checkNotNullParameter(data, str18);
                                            Intrinsics.checkNotNullParameter(liveAreaType, str19);
                                            jSONObjectOptJSONObject5 = jSONObjectOptJSONObject16.optJSONObject(str20);
                                            InterfaceC0206ge interfaceC0206ge11116 = f.a;
                                            str26 = str22;
                                            InterfaceC0856l interfaceC0856lG1117 = f.g(context4, jSONObjectOptJSONObject5, data, str26);
                                            if (jSONObjectOptJSONObject5 != null) {
                                                strOptString7 = jSONObjectOptJSONObject5.optString(str23);
                                            } else {
                                                strOptString7 = null;
                                            }
                                            linkedHashMap4 = new LinkedHashMap();
                                            jSONObjectOptJSONObject6 = jSONObjectOptJSONObject16.optJSONObject("progress");
                                            jSONObjectOptJSONObject7 = jSONObjectOptJSONObject16.optJSONObject(str10);
                                            str28 = str8;
                                            jSONObjectOptJSONObject8 = jSONObjectOptJSONObject16.optJSONObject(str28);
                                            jSONArrayOptJSONArray6 = jSONObjectOptJSONObject16.optJSONArray(str24);
                                            if (jSONObjectOptJSONObject7 != null) {
                                                linkedHashMap4.put("pic", lE);
                                            }
                                            oVar3 = oVar2;
                                            if (jSONObjectOptJSONObject8 != null) {
                                                linkedHashMap4.put(str28, jVar3.b(jSONObjectOptJSONObject8, data, liveAreaType, oVar3.j, 0));
                                            }
                                            if (jSONArrayOptJSONArray6 == null) {
                                                data = statusBarNotification;
                                            } else {
                                                length4 = jSONArrayOptJSONArray6.length();
                                                if (1 <= length4) {
                                                    jSONArrayOptJSONArray6 = null;
                                                } else {
                                                    jSONArrayOptJSONArray6 = null;
                                                }
                                                if (jSONArrayOptJSONArray6 == null) {
                                                    data = statusBarNotification;
                                                } else {
                                                    jSONObjectOptJSONObject9 = jSONArrayOptJSONArray6.optJSONObject(0);
                                                    if (jSONObjectOptJSONObject9 != null) {
                                                        linkedHashMap4.put(obj2, jVar3.b(jSONObjectOptJSONObject9, statusBarNotification, liveAreaType, oVar3.n, 0));
                                                    }
                                                    if (jSONArrayOptJSONArray6.length() == 2) {
                                                        data = statusBarNotification;
                                                    } else {
                                                        data = statusBarNotification;
                                                    }
                                                }
                                            }
                                            if (jSONObjectOptJSONObject6 != null) {
                                                linkedHashMap4.put("progress", jVar3.f(jSONObjectOptJSONObject6, data));
                                            }
                                            eVar6 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString7, LayoutAlign.b), LACardSectionStyle.l, linkedHashMap4, interfaceC0856lG1117, null, 16);
                                        } else {
                                            str26 = str22;
                                        }
                                        break;
                                    default:
                                        str26 = str22;
                                        break;
                                }
                                InterfaceC0206ge interfaceC0206ge11117 = f.a;
                                context5 = context;
                                InterfaceC0856l interfaceC0856lG1118 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                                if (jSONObjectOptJSONObject17 != null) {
                                    com.oplus.systemui.plugins.shared.data.protocol.a aVarG1113 = g();
                                    String strOptString1111111118 = jSONObjectOptJSONObject17.optString("primaryColor");
                                    Intrinsics.checkNotNullExpressionValue(strOptString1111111118, "optString(...)");
                                    num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG1113, context5, strOptString1111111118, data).E();
                                    if (num != null) {
                                        color = num.intValue();
                                    } else {
                                        color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                    }
                                } else {
                                    color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                }
                                if (jSONObjectOptJSONObject17 != null) {
                                    com.oplus.systemui.plugins.shared.data.protocol.a aVarG1114 = g();
                                    String strOptString1111111119 = jSONObjectOptJSONObject17.optString("bgLight");
                                    Intrinsics.checkNotNullExpressionValue(strOptString1111111119, "optString(...)");
                                    str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG1114, context5, strOptString1111111119, data).E();
                                    if (str27 != null) {
                                        str17 = str27;
                                    }
                                }
                                return new m(interfaceC0856lG1118, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                            }
                            str26 = str22;
                            eVar6 = null;
                            InterfaceC0206ge interfaceC0206ge11118 = f.a;
                            context5 = context;
                            InterfaceC0856l interfaceC0856lG1119 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                            if (jSONObjectOptJSONObject17 != null) {
                                com.oplus.systemui.plugins.shared.data.protocol.a aVarG1115 = g();
                                String strOptString11111111110 = jSONObjectOptJSONObject17.optString("primaryColor");
                                Intrinsics.checkNotNullExpressionValue(strOptString11111111110, "optString(...)");
                                num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG1115, context5, strOptString11111111110, data).E();
                                if (num != null) {
                                    color = num.intValue();
                                } else {
                                    color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                }
                            } else {
                                color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                            }
                            if (jSONObjectOptJSONObject17 != null) {
                                com.oplus.systemui.plugins.shared.data.protocol.a aVarG1116 = g();
                                String strOptString11111111111 = jSONObjectOptJSONObject17.optString("bgLight");
                                Intrinsics.checkNotNullExpressionValue(strOptString11111111111, "optString(...)");
                                str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG1116, context5, strOptString11111111111, data).E();
                                if (str27 != null) {
                                    str17 = str27;
                                }
                            }
                            return new m(interfaceC0856lG1119, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                        }
                        str7 = str6;
                        break;
                        break;
                    case 82416168:
                        str43 = "t_custom";
                        if (!strOptString2.equals("t_standard")) {
                            areaType = LiveAreaType.d;
                            Intrinsics.checkNotNullParameter(cardData, "cardData");
                            Intrinsics.checkNotNullParameter(data, "data");
                            Intrinsics.checkNotNullParameter(areaType, "areaType");
                            jSONObjectOptJSONObject2 = cardData.optJSONObject("attr");
                            InterfaceC0206ge interfaceC0206ge24 = f.a;
                            interfaceC0856lG = f.g(context2, jSONObjectOptJSONObject2, data, "background");
                            str15 = str2;
                            if (jSONObjectOptJSONObject2 != null) {
                                strOptString5 = jSONObjectOptJSONObject2.optString(str15);
                            } else {
                                strOptString5 = null;
                            }
                            jSONArrayOptJSONArray3 = cardData.optJSONArray("labels");
                            str2 = str15;
                            JSONObject jSONObjectOptJSONObject214 = cardData.optJSONObject("icon");
                            jSONObjectOptJSONObject3 = cardData.optJSONObject("title");
                            if (jSONObjectOptJSONObject3 != null) {
                                int i115 = CustomUIParseException.b;
                                throw com.heytap.log.core.bean.b.D("cardStandardSectionConverter", "title", str9 + areaType);
                            }
                            jSONObjectOptJSONObject4 = cardData.optJSONObject("subTitle");
                            linkedHashMap3 = new LinkedHashMap();
                            if (z2) {
                                jSONObject = jSONObjectOptJSONObject4;
                            } else {
                                jSONObject = jSONObjectOptJSONObject4;
                            }
                            str12 = "labels";
                            str11 = "cardData";
                            str10 = "icon";
                            jSONObject2 = jSONObject;
                            linkedHashMap3.put("title", jVar3.b(jSONObjectOptJSONObject3, data, areaType, oVar.j, 0));
                            if (jSONObject2 != null) {
                                linkedHashMap3.put("titleLabel", jVar3.c(jSONObject2, data, areaType, oVar.l));
                            }
                            if (jSONArrayOptJSONArray3 != null) {
                                length = jSONArrayOptJSONArray3.length();
                                if (1 <= length) {
                                    jSONArray = null;
                                } else {
                                    jSONArray = null;
                                }
                                if (jSONArray != null) {
                                    jSONArrayOptJSONArray4 = jSONArray.optJSONArray(0);
                                    if (jSONArrayOptJSONArray4 != null) {
                                        context3 = context2;
                                        length2 = jSONArrayOptJSONArray4.length();
                                        if (1 <= length2) {
                                            jSONArray2 = null;
                                        } else {
                                            jSONArray2 = null;
                                        }
                                        if (jSONArray2 != null) {
                                            length3 = jSONArray2.length();
                                            if (length3 != 1) {
                                                str16 = "optJSONObject(...)";
                                                JSONObject jSONObjectOptJSONObject215 = jSONArray2.optJSONObject(0);
                                                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject215, str16);
                                                str42 = "attr";
                                                obj4 = obj2;
                                                data = statusBarNotification;
                                                linkedHashMap3.put(obj4, jVar3.b(jSONObjectOptJSONObject215, data, areaType, oVar.n, 0));
                                            } else if (length3 != 2) {
                                                JSONObject jSONObjectOptJSONObject216 = jSONArray2.optJSONObject(0);
                                                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject216, "optJSONObject(...)");
                                                linkedHashMap3.put("contentLabel", jVar3.c(jSONObjectOptJSONObject216, data, areaType, oVar.b));
                                                JSONObject jSONObjectOptJSONObject217 = jSONArray2.optJSONObject(1);
                                                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject217, "optJSONObject(...)");
                                                str16 = "optJSONObject(...)";
                                                linkedHashMap3.put(obj2, jVar3.b(jSONObjectOptJSONObject217, data, areaType, oVar.n, 0));
                                                str42 = "attr";
                                                obj4 = obj2;
                                                data = statusBarNotification;
                                            }
                                            if (jSONArray.length() != 2) {
                                            }
                                        }
                                        obj4 = obj2;
                                    } else {
                                        obj4 = obj2;
                                        context3 = context2;
                                    }
                                    str16 = "optJSONObject(...)";
                                    if (jSONArray.length() != 2) {
                                    }
                                } else {
                                    str42 = "attr";
                                    obj4 = obj2;
                                    context3 = context2;
                                }
                                obj5 = "subContent";
                                break;
                            } else {
                                str42 = "attr";
                                obj4 = obj2;
                                context3 = context2;
                                obj5 = "subContent";
                            }
                            eVar4 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString5, LayoutAlign.b), LACardSectionStyle.c, linkedHashMap3, interfaceC0856lG, null, 16);
                            str8 = "title";
                            str13 = str42;
                            str14 = "background";
                            context2 = context3;
                            obj2 = obj4;
                            obj3 = obj5;
                            str17 = "";
                            if (divider != null) {
                                LiveAreaType areaType15 = LiveAreaType.f;
                                Intrinsics.checkNotNullParameter(divider, str11);
                                Intrinsics.checkNotNullParameter(data, "data");
                                Intrinsics.checkNotNullParameter(areaType15, "areaType");
                                jSONObjectOptJSONObject11 = divider.optJSONObject(str13);
                                InterfaceC0206ge interfaceC0206ge11119 = f.a;
                                String str4111118 = str14;
                                InterfaceC0856l interfaceC0856lG11110 = f.g(context2, jSONObjectOptJSONObject11, data, str4111118);
                                str29 = str2;
                                if (jSONObjectOptJSONObject11 != null) {
                                    strOptString8 = jSONObjectOptJSONObject11.optString(str29);
                                } else {
                                    strOptString8 = null;
                                }
                                LinkedHashMap linkedHashMap15 = new LinkedHashMap();
                                Intrinsics.checkNotNullParameter(divider, "divider");
                                Intrinsics.checkNotNullParameter(data, "data");
                                str30 = strOptString8;
                                str31 = "divider";
                                String str4111119 = divider.optString(str6);
                                Intrinsics.checkNotNullExpressionValue(str4111119, "optString(...)");
                                str32 = str4111118;
                                Intrinsics.checkNotNullParameter(str4111119, "str");
                                upperCase = str4111119.toUpperCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                iHashCode = upperCase.hashCode();
                                str33 = str6;
                                switch (iHashCode) {
                                    case -218451411:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("PROGRESS")) {
                                            dividerType = DividerType.e;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 79210:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("PIC")) {
                                            dividerType = DividerType.d;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 2009355185:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("DASHED")) {
                                            dividerType = DividerType.c;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 2022325802:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("DOTTED")) {
                                            dividerType = DividerType.f;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 2147186322:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("DOTTED_SMALL")) {
                                            dividerType = DividerType.g;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    default:
                                        switch (iHashCode) {
                                            case 49:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals(PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON)) {
                                                    dividerType = DividerType.c;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case 50:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("2")) {
                                                    dividerType = DividerType.d;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case 51:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("3")) {
                                                    dividerType = DividerType.e;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case VibrateUtils.VIBRATE_SOFT_MIN_INTENSITY /* 52 */:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("4")) {
                                                    dividerType = DividerType.f;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case 53:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("5")) {
                                                    dividerType = DividerType.g;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            default:
                                                str34 = "toUpperCase(...)";
                                                dividerType = DividerType.b;
                                                break;
                                        }
                                        break;
                                }
                                dividerType2 = dividerType;
                                String strOptString11111111112 = divider.optString("src");
                                Intrinsics.checkNotNullExpressionValue(strOptString11111111112, "optString(...)");
                                Drawable drawableS10 = f.s(context7, jVar3.g(data, strOptString11111111112));
                                String strOptString11111111113 = divider.optString("color");
                                Intrinsics.checkNotNullExpressionValue(strOptString11111111113, "optString(...)");
                                Integer num110 = (Integer) jVar3.g(data, strOptString11111111113);
                                String strOptString11111111114 = divider.optString("bgColor");
                                Intrinsics.checkNotNullExpressionValue(strOptString11111111114, "optString(...)");
                                Integer num111 = (Integer) jVar3.g(data, strOptString11111111114);
                                str35 = str12;
                                jSONArrayOptJSONArray7 = divider.optJSONArray(str35);
                                if (jSONArrayOptJSONArray7 == null) {
                                    jSONArrayOptJSONArray7 = divider.optJSONArray("lables");
                                }
                                str36 = PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON;
                                jVar = jVar3;
                                listBuilder = new ListBuilder(10);
                                if (jSONArrayOptJSONArray7 != null) {
                                    str38 = str35;
                                    iMin = Math.min(jSONArrayOptJSONArray7.length(), 4);
                                    i = 0;
                                    while (i < iMin) {
                                        int i116 = iMin;
                                        int i117 = i;
                                        jSONObjectOptJSONObject13 = jSONArrayOptJSONArray7.optJSONObject(i117);
                                        if (jSONObjectOptJSONObject13 == null) {
                                            jVar2 = jVar;
                                            str39 = str33;
                                            str40 = str29;
                                            listBuilder2 = listBuilder;
                                        } else {
                                            jVar2 = jVar;
                                            str39 = str33;
                                            str40 = str29;
                                            listBuilder2 = listBuilder;
                                            listBuilder2.add(jVar2.b(jSONObjectOptJSONObject13, data, LiveAreaType.f, oVar.q, 0));
                                        }
                                        i = i117 + 1;
                                        str33 = str39;
                                        context2 = context2;
                                        listBuilder = listBuilder2;
                                        jVar = jVar2;
                                        dividerType2 = dividerType2;
                                        str13 = str13;
                                        str3 = str3;
                                        str30 = str30;
                                        iMin = i116;
                                        jSONArrayOptJSONArray7 = jSONArrayOptJSONArray7;
                                        str32 = str32;
                                        str29 = str40;
                                        str38 = str38;
                                        str36 = str36;
                                        str11 = str11;
                                        str34 = str34;
                                        str41 = str41;
                                        str31 = str31;
                                        oVar = oVar;
                                    }
                                    str24 = str38;
                                } else {
                                    str24 = str35;
                                }
                                String str41111110 = str33;
                                context4 = context2;
                                str21 = str41111110;
                                oVar2 = oVar;
                                str23 = str29;
                                String str41111111 = str31;
                                str22 = str32;
                                jVar3 = jVar;
                                str18 = str41;
                                String str41111112 = str30;
                                str37 = str34;
                                str19 = str3;
                                str25 = str11;
                                String str41111113 = str36;
                                str20 = str13;
                                dividerType3 = dividerType2;
                                ListBuilder listBuilderH10 = AbstractC0324kl.h(listBuilder);
                                InterfaceC0206ge interfaceC0206ge111110 = f.a;
                                strOptString9 = divider.optString("labelsArr");
                                if (strOptString9 != null) {
                                    upperCase2 = strOptString9.toUpperCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(upperCase2, str37);
                                } else {
                                    upperCase2 = null;
                                }
                                if (Intrinsics.areEqual(upperCase2, "SYD")) {
                                    dividerLabelsLayout = DividerLabelsLayout.c;
                                } else {
                                    dividerLabelsLayout = DividerLabelsLayout.b;
                                }
                                DividerLabelsLayout dividerLabelsLayout11 = dividerLabelsLayout;
                                Intrinsics.checkNotNullParameter(divider, str41111111);
                                Intrinsics.checkNotNullParameter(dividerType3, str21);
                                String strOptString11111111115 = divider.optString("dotDiameter", "");
                                Intrinsics.checkNotNullExpressionValue(strOptString11111111115, "optString(...)");
                                string = StringsKt__StringsKt.trim((CharSequence) strOptString11111111115).toString();
                                if (string.length() > 0) {
                                    fValueOf = StringsKt.toFloatOrNull(string);
                                    if (fValueOf == null) {
                                        iOrdinal2 = dividerType3.ordinal();
                                        if (iOrdinal2 != 4) {
                                            fValueOf = Float.valueOf(4.0f);
                                        } else if (iOrdinal2 != 5) {
                                            fValueOf = null;
                                        } else {
                                            fValueOf = Float.valueOf(3.0f);
                                        }
                                    }
                                } else {
                                    iOrdinal = dividerType3.ordinal();
                                    if (iOrdinal != 4) {
                                        fValueOf = Float.valueOf(4.0f);
                                    } else if (iOrdinal != 5) {
                                        fValueOf = null;
                                    } else {
                                        fValueOf = Float.valueOf(3.0f);
                                    }
                                }
                                Float f19 = fValueOf;
                                jSONObjectOptJSONObject12 = divider.optJSONObject("progress");
                                if (jSONObjectOptJSONObject12 != null) {
                                    LiveAreaType liveAreaType11 = LiveAreaType.b;
                                    oF = jVar3.f(jSONObjectOptJSONObject12, data);
                                } else {
                                    oF = null;
                                }
                                String strOptString11111111116 = divider.optString(HLogConst.KEY_SIZE, str41111113);
                                Intrinsics.checkNotNullExpressionValue(strOptString11111111116, "optString(...)");
                                float f110 = Float.parseFloat(strOptString11111111116);
                                String strOptString11111111117 = divider.optString("desc");
                                Intrinsics.checkNotNullExpressionValue(strOptString11111111117, "optString(...)");
                                linkedHashMap15.put("dividerContainer", new com.oplus.systemui.plugins.shared.template.component.model.t(dividerType3, drawableS10, num110, num111, oF, f110, f19, strOptString11111111117, listBuilderH10, dividerLabelsLayout11));
                                eVar5 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(str41111112, LayoutAlign.b), LACardSectionStyle.j, linkedHashMap15, interfaceC0856lG11110, null, 16);
                            } else {
                                oVar2 = oVar;
                                str18 = "data";
                                str19 = "areaType";
                                str20 = str13;
                                context4 = context2;
                                str21 = str6;
                                str22 = str14;
                                str23 = str2;
                                str24 = str12;
                                str25 = str11;
                                eVar5 = null;
                            }
                            if (jSONObjectOptJSONObject16 != null) {
                                strOptString6 = jSONObjectOptJSONObject16.optString(str21);
                            } else {
                                strOptString6 = null;
                            }
                            if (strOptString6 != null) {
                                switch (strOptString6.hashCode()) {
                                    case 110072956:
                                        str26 = str22;
                                        if (!strOptString6.equals(obj)) {
                                            eVarN3 = jVar3.n(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                            eVar6 = eVarN3;
                                            break;
                                        }
                                        break;
                                    case 1661918620:
                                        str26 = str22;
                                        if (!strOptString6.equals(str43)) {
                                            eVarN3 = jVar3.l(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                            eVar6 = eVarN3;
                                            break;
                                        }
                                        break;
                                    case 1985100850:
                                        str26 = str22;
                                        if (!strOptString6.equals(str)) {
                                            eVarN3 = jVar3.k(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                            eVar6 = eVarN3;
                                            break;
                                        }
                                        break;
                                    case 2063676824:
                                        if (strOptString6.equals("t_progress")) {
                                            liveAreaType = LiveAreaType.f;
                                            Intrinsics.checkNotNullParameter(jSONObjectOptJSONObject16, str25);
                                            Intrinsics.checkNotNullParameter(data, str18);
                                            Intrinsics.checkNotNullParameter(liveAreaType, str19);
                                            jSONObjectOptJSONObject5 = jSONObjectOptJSONObject16.optJSONObject(str20);
                                            InterfaceC0206ge interfaceC0206ge111111 = f.a;
                                            str26 = str22;
                                            InterfaceC0856l interfaceC0856lG11111 = f.g(context4, jSONObjectOptJSONObject5, data, str26);
                                            if (jSONObjectOptJSONObject5 != null) {
                                                strOptString7 = jSONObjectOptJSONObject5.optString(str23);
                                            } else {
                                                strOptString7 = null;
                                            }
                                            linkedHashMap4 = new LinkedHashMap();
                                            jSONObjectOptJSONObject6 = jSONObjectOptJSONObject16.optJSONObject("progress");
                                            jSONObjectOptJSONObject7 = jSONObjectOptJSONObject16.optJSONObject(str10);
                                            str28 = str8;
                                            jSONObjectOptJSONObject8 = jSONObjectOptJSONObject16.optJSONObject(str28);
                                            jSONArrayOptJSONArray6 = jSONObjectOptJSONObject16.optJSONArray(str24);
                                            if (jSONObjectOptJSONObject7 != null) {
                                                linkedHashMap4.put("pic", lE);
                                            }
                                            oVar3 = oVar2;
                                            if (jSONObjectOptJSONObject8 != null) {
                                                linkedHashMap4.put(str28, jVar3.b(jSONObjectOptJSONObject8, data, liveAreaType, oVar3.j, 0));
                                            }
                                            if (jSONArrayOptJSONArray6 == null) {
                                                data = statusBarNotification;
                                            } else {
                                                length4 = jSONArrayOptJSONArray6.length();
                                                if (1 <= length4) {
                                                    jSONArrayOptJSONArray6 = null;
                                                } else {
                                                    jSONArrayOptJSONArray6 = null;
                                                }
                                                if (jSONArrayOptJSONArray6 == null) {
                                                    data = statusBarNotification;
                                                } else {
                                                    jSONObjectOptJSONObject9 = jSONArrayOptJSONArray6.optJSONObject(0);
                                                    if (jSONObjectOptJSONObject9 != null) {
                                                        linkedHashMap4.put(obj2, jVar3.b(jSONObjectOptJSONObject9, statusBarNotification, liveAreaType, oVar3.n, 0));
                                                    }
                                                    if (jSONArrayOptJSONArray6.length() == 2) {
                                                        data = statusBarNotification;
                                                    } else {
                                                        data = statusBarNotification;
                                                    }
                                                }
                                            }
                                            if (jSONObjectOptJSONObject6 != null) {
                                                linkedHashMap4.put("progress", jVar3.f(jSONObjectOptJSONObject6, data));
                                            }
                                            eVar6 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString7, LayoutAlign.b), LACardSectionStyle.l, linkedHashMap4, interfaceC0856lG11111, null, 16);
                                        } else {
                                            str26 = str22;
                                        }
                                        break;
                                    default:
                                        str26 = str22;
                                        break;
                                }
                                InterfaceC0206ge interfaceC0206ge111112 = f.a;
                                context5 = context;
                                InterfaceC0856l interfaceC0856lG11112 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                                if (jSONObjectOptJSONObject17 != null) {
                                    com.oplus.systemui.plugins.shared.data.protocol.a aVarG1117 = g();
                                    String strOptString11111111118 = jSONObjectOptJSONObject17.optString("primaryColor");
                                    Intrinsics.checkNotNullExpressionValue(strOptString11111111118, "optString(...)");
                                    num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG1117, context5, strOptString11111111118, data).E();
                                    if (num != null) {
                                        color = num.intValue();
                                    } else {
                                        color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                    }
                                } else {
                                    color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                }
                                if (jSONObjectOptJSONObject17 != null) {
                                    com.oplus.systemui.plugins.shared.data.protocol.a aVarG1118 = g();
                                    String strOptString11111111119 = jSONObjectOptJSONObject17.optString("bgLight");
                                    Intrinsics.checkNotNullExpressionValue(strOptString11111111119, "optString(...)");
                                    str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG1118, context5, strOptString11111111119, data).E();
                                    if (str27 != null) {
                                        str17 = str27;
                                    }
                                }
                                return new m(interfaceC0856lG11112, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                            }
                            str26 = str22;
                            eVar6 = null;
                            InterfaceC0206ge interfaceC0206ge111113 = f.a;
                            context5 = context;
                            InterfaceC0856l interfaceC0856lG11113 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                            if (jSONObjectOptJSONObject17 != null) {
                                com.oplus.systemui.plugins.shared.data.protocol.a aVarG1119 = g();
                                String strOptString111111111110 = jSONObjectOptJSONObject17.optString("primaryColor");
                                Intrinsics.checkNotNullExpressionValue(strOptString111111111110, "optString(...)");
                                num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG1119, context5, strOptString111111111110, data).E();
                                if (num != null) {
                                    color = num.intValue();
                                } else {
                                    color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                }
                            } else {
                                color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                            }
                            if (jSONObjectOptJSONObject17 != null) {
                                com.oplus.systemui.plugins.shared.data.protocol.a aVarG11110 = g();
                                String strOptString111111111111 = jSONObjectOptJSONObject17.optString("bgLight");
                                Intrinsics.checkNotNullExpressionValue(strOptString111111111111, "optString(...)");
                                str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG11110, context5, strOptString111111111111, data).E();
                                if (str27 != null) {
                                    str17 = str27;
                                }
                            }
                            return new m(interfaceC0856lG11113, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                        }
                        str7 = str6;
                        break;
                        break;
                    case 110072956:
                        if (!strOptString2.equals(obj)) {
                            Intrinsics.checkNotNull(jSONObjectOptJSONObject15);
                            eVarN2 = jVar3.n(jSONObjectOptJSONObject15, data, LiveAreaType.d);
                            obj = obj;
                            str10 = "icon";
                            str11 = "cardData";
                            str12 = "labels";
                            eVar4 = eVarN2;
                            str14 = "background";
                            obj3 = "subContent";
                            str13 = "attr";
                            str8 = "title";
                            str17 = "";
                            if (divider != null) {
                                LiveAreaType areaType16 = LiveAreaType.f;
                                Intrinsics.checkNotNullParameter(divider, str11);
                                Intrinsics.checkNotNullParameter(data, "data");
                                Intrinsics.checkNotNullParameter(areaType16, "areaType");
                                jSONObjectOptJSONObject11 = divider.optJSONObject(str13);
                                InterfaceC0206ge interfaceC0206ge111114 = f.a;
                                String str41111114 = str14;
                                InterfaceC0856l interfaceC0856lG11114 = f.g(context2, jSONObjectOptJSONObject11, data, str41111114);
                                str29 = str2;
                                if (jSONObjectOptJSONObject11 != null) {
                                    strOptString8 = jSONObjectOptJSONObject11.optString(str29);
                                } else {
                                    strOptString8 = null;
                                }
                                LinkedHashMap linkedHashMap16 = new LinkedHashMap();
                                Intrinsics.checkNotNullParameter(divider, "divider");
                                Intrinsics.checkNotNullParameter(data, "data");
                                str30 = strOptString8;
                                str31 = "divider";
                                String str41111115 = divider.optString(str6);
                                Intrinsics.checkNotNullExpressionValue(str41111115, "optString(...)");
                                str32 = str41111114;
                                Intrinsics.checkNotNullParameter(str41111115, "str");
                                upperCase = str41111115.toUpperCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                iHashCode = upperCase.hashCode();
                                str33 = str6;
                                switch (iHashCode) {
                                    case -218451411:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("PROGRESS")) {
                                            dividerType = DividerType.e;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 79210:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("PIC")) {
                                            dividerType = DividerType.d;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 2009355185:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("DASHED")) {
                                            dividerType = DividerType.c;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 2022325802:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("DOTTED")) {
                                            dividerType = DividerType.f;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 2147186322:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("DOTTED_SMALL")) {
                                            dividerType = DividerType.g;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    default:
                                        switch (iHashCode) {
                                            case 49:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals(PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON)) {
                                                    dividerType = DividerType.c;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case 50:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("2")) {
                                                    dividerType = DividerType.d;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case 51:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("3")) {
                                                    dividerType = DividerType.e;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case VibrateUtils.VIBRATE_SOFT_MIN_INTENSITY /* 52 */:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("4")) {
                                                    dividerType = DividerType.f;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case 53:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("5")) {
                                                    dividerType = DividerType.g;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            default:
                                                str34 = "toUpperCase(...)";
                                                dividerType = DividerType.b;
                                                break;
                                        }
                                        break;
                                }
                                dividerType2 = dividerType;
                                String strOptString111111111112 = divider.optString("src");
                                Intrinsics.checkNotNullExpressionValue(strOptString111111111112, "optString(...)");
                                Drawable drawableS11 = f.s(context7, jVar3.g(data, strOptString111111111112));
                                String strOptString111111111113 = divider.optString("color");
                                Intrinsics.checkNotNullExpressionValue(strOptString111111111113, "optString(...)");
                                Integer num112 = (Integer) jVar3.g(data, strOptString111111111113);
                                String strOptString111111111114 = divider.optString("bgColor");
                                Intrinsics.checkNotNullExpressionValue(strOptString111111111114, "optString(...)");
                                Integer num113 = (Integer) jVar3.g(data, strOptString111111111114);
                                str35 = str12;
                                jSONArrayOptJSONArray7 = divider.optJSONArray(str35);
                                if (jSONArrayOptJSONArray7 == null) {
                                    jSONArrayOptJSONArray7 = divider.optJSONArray("lables");
                                }
                                str36 = PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON;
                                jVar = jVar3;
                                listBuilder = new ListBuilder(10);
                                if (jSONArrayOptJSONArray7 != null) {
                                    str38 = str35;
                                    iMin = Math.min(jSONArrayOptJSONArray7.length(), 4);
                                    i = 0;
                                    while (i < iMin) {
                                        int i118 = iMin;
                                        int i119 = i;
                                        jSONObjectOptJSONObject13 = jSONArrayOptJSONArray7.optJSONObject(i119);
                                        if (jSONObjectOptJSONObject13 == null) {
                                            jVar2 = jVar;
                                            str39 = str33;
                                            str40 = str29;
                                            listBuilder2 = listBuilder;
                                        } else {
                                            jVar2 = jVar;
                                            str39 = str33;
                                            str40 = str29;
                                            listBuilder2 = listBuilder;
                                            listBuilder2.add(jVar2.b(jSONObjectOptJSONObject13, data, LiveAreaType.f, oVar.q, 0));
                                        }
                                        i = i119 + 1;
                                        str33 = str39;
                                        context2 = context2;
                                        listBuilder = listBuilder2;
                                        jVar = jVar2;
                                        dividerType2 = dividerType2;
                                        str13 = str13;
                                        str3 = str3;
                                        str30 = str30;
                                        iMin = i118;
                                        jSONArrayOptJSONArray7 = jSONArrayOptJSONArray7;
                                        str32 = str32;
                                        str29 = str40;
                                        str38 = str38;
                                        str36 = str36;
                                        str11 = str11;
                                        str34 = str34;
                                        str41 = str41;
                                        str31 = str31;
                                        oVar = oVar;
                                    }
                                    str24 = str38;
                                } else {
                                    str24 = str35;
                                }
                                String str41111116 = str33;
                                context4 = context2;
                                str21 = str41111116;
                                oVar2 = oVar;
                                str23 = str29;
                                String str41111117 = str31;
                                str22 = str32;
                                jVar3 = jVar;
                                str18 = str41;
                                String str41111118 = str30;
                                str37 = str34;
                                str19 = str3;
                                str25 = str11;
                                String str41111119 = str36;
                                str20 = str13;
                                dividerType3 = dividerType2;
                                ListBuilder listBuilderH11 = AbstractC0324kl.h(listBuilder);
                                InterfaceC0206ge interfaceC0206ge111115 = f.a;
                                strOptString9 = divider.optString("labelsArr");
                                if (strOptString9 != null) {
                                    upperCase2 = strOptString9.toUpperCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(upperCase2, str37);
                                } else {
                                    upperCase2 = null;
                                }
                                if (Intrinsics.areEqual(upperCase2, "SYD")) {
                                    dividerLabelsLayout = DividerLabelsLayout.c;
                                } else {
                                    dividerLabelsLayout = DividerLabelsLayout.b;
                                }
                                DividerLabelsLayout dividerLabelsLayout12 = dividerLabelsLayout;
                                Intrinsics.checkNotNullParameter(divider, str41111117);
                                Intrinsics.checkNotNullParameter(dividerType3, str21);
                                String strOptString111111111115 = divider.optString("dotDiameter", "");
                                Intrinsics.checkNotNullExpressionValue(strOptString111111111115, "optString(...)");
                                string = StringsKt__StringsKt.trim((CharSequence) strOptString111111111115).toString();
                                if (string.length() > 0) {
                                    fValueOf = StringsKt.toFloatOrNull(string);
                                    if (fValueOf == null) {
                                        iOrdinal2 = dividerType3.ordinal();
                                        if (iOrdinal2 != 4) {
                                            fValueOf = Float.valueOf(4.0f);
                                        } else if (iOrdinal2 != 5) {
                                            fValueOf = null;
                                        } else {
                                            fValueOf = Float.valueOf(3.0f);
                                        }
                                    }
                                } else {
                                    iOrdinal = dividerType3.ordinal();
                                    if (iOrdinal != 4) {
                                        fValueOf = Float.valueOf(4.0f);
                                    } else if (iOrdinal != 5) {
                                        fValueOf = null;
                                    } else {
                                        fValueOf = Float.valueOf(3.0f);
                                    }
                                }
                                Float f111 = fValueOf;
                                jSONObjectOptJSONObject12 = divider.optJSONObject("progress");
                                if (jSONObjectOptJSONObject12 != null) {
                                    LiveAreaType liveAreaType12 = LiveAreaType.b;
                                    oF = jVar3.f(jSONObjectOptJSONObject12, data);
                                } else {
                                    oF = null;
                                }
                                String strOptString111111111116 = divider.optString(HLogConst.KEY_SIZE, str41111119);
                                Intrinsics.checkNotNullExpressionValue(strOptString111111111116, "optString(...)");
                                float f112 = Float.parseFloat(strOptString111111111116);
                                String strOptString111111111117 = divider.optString("desc");
                                Intrinsics.checkNotNullExpressionValue(strOptString111111111117, "optString(...)");
                                linkedHashMap16.put("dividerContainer", new com.oplus.systemui.plugins.shared.template.component.model.t(dividerType3, drawableS11, num112, num113, oF, f112, f111, strOptString111111111117, listBuilderH11, dividerLabelsLayout12));
                                eVar5 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(str41111118, LayoutAlign.b), LACardSectionStyle.j, linkedHashMap16, interfaceC0856lG11114, null, 16);
                            } else {
                                oVar2 = oVar;
                                str18 = "data";
                                str19 = "areaType";
                                str20 = str13;
                                context4 = context2;
                                str21 = str6;
                                str22 = str14;
                                str23 = str2;
                                str24 = str12;
                                str25 = str11;
                                eVar5 = null;
                            }
                            if (jSONObjectOptJSONObject16 != null) {
                                strOptString6 = jSONObjectOptJSONObject16.optString(str21);
                            } else {
                                strOptString6 = null;
                            }
                            if (strOptString6 != null) {
                                switch (strOptString6.hashCode()) {
                                    case 110072956:
                                        str26 = str22;
                                        if (!strOptString6.equals(obj)) {
                                            eVarN3 = jVar3.n(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                            eVar6 = eVarN3;
                                            break;
                                        }
                                        break;
                                    case 1661918620:
                                        str26 = str22;
                                        if (!strOptString6.equals(str43)) {
                                            eVarN3 = jVar3.l(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                            eVar6 = eVarN3;
                                            break;
                                        }
                                        break;
                                    case 1985100850:
                                        str26 = str22;
                                        if (!strOptString6.equals(str)) {
                                            eVarN3 = jVar3.k(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                            eVar6 = eVarN3;
                                            break;
                                        }
                                        break;
                                    case 2063676824:
                                        if (strOptString6.equals("t_progress")) {
                                            liveAreaType = LiveAreaType.f;
                                            Intrinsics.checkNotNullParameter(jSONObjectOptJSONObject16, str25);
                                            Intrinsics.checkNotNullParameter(data, str18);
                                            Intrinsics.checkNotNullParameter(liveAreaType, str19);
                                            jSONObjectOptJSONObject5 = jSONObjectOptJSONObject16.optJSONObject(str20);
                                            InterfaceC0206ge interfaceC0206ge111116 = f.a;
                                            str26 = str22;
                                            InterfaceC0856l interfaceC0856lG11115 = f.g(context4, jSONObjectOptJSONObject5, data, str26);
                                            if (jSONObjectOptJSONObject5 != null) {
                                                strOptString7 = jSONObjectOptJSONObject5.optString(str23);
                                            } else {
                                                strOptString7 = null;
                                            }
                                            linkedHashMap4 = new LinkedHashMap();
                                            jSONObjectOptJSONObject6 = jSONObjectOptJSONObject16.optJSONObject("progress");
                                            jSONObjectOptJSONObject7 = jSONObjectOptJSONObject16.optJSONObject(str10);
                                            str28 = str8;
                                            jSONObjectOptJSONObject8 = jSONObjectOptJSONObject16.optJSONObject(str28);
                                            jSONArrayOptJSONArray6 = jSONObjectOptJSONObject16.optJSONArray(str24);
                                            if (jSONObjectOptJSONObject7 != null) {
                                                linkedHashMap4.put("pic", lE);
                                            }
                                            oVar3 = oVar2;
                                            if (jSONObjectOptJSONObject8 != null) {
                                                linkedHashMap4.put(str28, jVar3.b(jSONObjectOptJSONObject8, data, liveAreaType, oVar3.j, 0));
                                            }
                                            if (jSONArrayOptJSONArray6 == null) {
                                                data = statusBarNotification;
                                            } else {
                                                length4 = jSONArrayOptJSONArray6.length();
                                                if (1 <= length4) {
                                                    jSONArrayOptJSONArray6 = null;
                                                } else {
                                                    jSONArrayOptJSONArray6 = null;
                                                }
                                                if (jSONArrayOptJSONArray6 == null) {
                                                    data = statusBarNotification;
                                                } else {
                                                    jSONObjectOptJSONObject9 = jSONArrayOptJSONArray6.optJSONObject(0);
                                                    if (jSONObjectOptJSONObject9 != null) {
                                                        linkedHashMap4.put(obj2, jVar3.b(jSONObjectOptJSONObject9, statusBarNotification, liveAreaType, oVar3.n, 0));
                                                    }
                                                    if (jSONArrayOptJSONArray6.length() == 2) {
                                                        data = statusBarNotification;
                                                    } else {
                                                        data = statusBarNotification;
                                                    }
                                                }
                                            }
                                            if (jSONObjectOptJSONObject6 != null) {
                                                linkedHashMap4.put("progress", jVar3.f(jSONObjectOptJSONObject6, data));
                                            }
                                            eVar6 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString7, LayoutAlign.b), LACardSectionStyle.l, linkedHashMap4, interfaceC0856lG11115, null, 16);
                                        } else {
                                            str26 = str22;
                                        }
                                        break;
                                    default:
                                        str26 = str22;
                                        break;
                                }
                                InterfaceC0206ge interfaceC0206ge111117 = f.a;
                                context5 = context;
                                InterfaceC0856l interfaceC0856lG11116 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                                if (jSONObjectOptJSONObject17 != null) {
                                    com.oplus.systemui.plugins.shared.data.protocol.a aVarG11111 = g();
                                    String strOptString111111111118 = jSONObjectOptJSONObject17.optString("primaryColor");
                                    Intrinsics.checkNotNullExpressionValue(strOptString111111111118, "optString(...)");
                                    num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG11111, context5, strOptString111111111118, data).E();
                                    if (num != null) {
                                        color = num.intValue();
                                    } else {
                                        color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                    }
                                } else {
                                    color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                }
                                if (jSONObjectOptJSONObject17 != null) {
                                    com.oplus.systemui.plugins.shared.data.protocol.a aVarG11112 = g();
                                    String strOptString111111111119 = jSONObjectOptJSONObject17.optString("bgLight");
                                    Intrinsics.checkNotNullExpressionValue(strOptString111111111119, "optString(...)");
                                    str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG11112, context5, strOptString111111111119, data).E();
                                    if (str27 != null) {
                                        str17 = str27;
                                    }
                                }
                                return new m(interfaceC0856lG11116, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                            }
                            str26 = str22;
                            eVar6 = null;
                            InterfaceC0206ge interfaceC0206ge111118 = f.a;
                            context5 = context;
                            InterfaceC0856l interfaceC0856lG11117 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                            if (jSONObjectOptJSONObject17 != null) {
                                com.oplus.systemui.plugins.shared.data.protocol.a aVarG11113 = g();
                                String strOptString1111111111110 = jSONObjectOptJSONObject17.optString("primaryColor");
                                Intrinsics.checkNotNullExpressionValue(strOptString1111111111110, "optString(...)");
                                num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG11113, context5, strOptString1111111111110, data).E();
                                if (num != null) {
                                    color = num.intValue();
                                } else {
                                    color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                }
                            } else {
                                color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                            }
                            if (jSONObjectOptJSONObject17 != null) {
                                com.oplus.systemui.plugins.shared.data.protocol.a aVarG11114 = g();
                                String strOptString1111111111111 = jSONObjectOptJSONObject17.optString("bgLight");
                                Intrinsics.checkNotNullExpressionValue(strOptString1111111111111, "optString(...)");
                                str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG11114, context5, strOptString1111111111111, data).E();
                                if (str27 != null) {
                                    str17 = str27;
                                }
                            }
                            return new m(interfaceC0856lG11117, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                        }
                        str7 = str6;
                        break;
                        break;
                    case 1661918620:
                        if (!strOptString2.equals("t_custom")) {
                            eVarN2 = jVar3.l(cardData, data, LiveAreaType.d);
                            str10 = "icon";
                            str11 = "cardData";
                            str12 = "labels";
                            eVar4 = eVarN2;
                            str14 = "background";
                            obj3 = "subContent";
                            str13 = "attr";
                            str8 = "title";
                            str17 = "";
                            if (divider != null) {
                                LiveAreaType areaType17 = LiveAreaType.f;
                                Intrinsics.checkNotNullParameter(divider, str11);
                                Intrinsics.checkNotNullParameter(data, "data");
                                Intrinsics.checkNotNullParameter(areaType17, "areaType");
                                jSONObjectOptJSONObject11 = divider.optJSONObject(str13);
                                InterfaceC0206ge interfaceC0206ge111119 = f.a;
                                String str411111110 = str14;
                                InterfaceC0856l interfaceC0856lG11118 = f.g(context2, jSONObjectOptJSONObject11, data, str411111110);
                                str29 = str2;
                                if (jSONObjectOptJSONObject11 != null) {
                                    strOptString8 = jSONObjectOptJSONObject11.optString(str29);
                                } else {
                                    strOptString8 = null;
                                }
                                LinkedHashMap linkedHashMap17 = new LinkedHashMap();
                                Intrinsics.checkNotNullParameter(divider, "divider");
                                Intrinsics.checkNotNullParameter(data, "data");
                                str30 = strOptString8;
                                str31 = "divider";
                                String str411111111 = divider.optString(str6);
                                Intrinsics.checkNotNullExpressionValue(str411111111, "optString(...)");
                                str32 = str411111110;
                                Intrinsics.checkNotNullParameter(str411111111, "str");
                                upperCase = str411111111.toUpperCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                iHashCode = upperCase.hashCode();
                                str33 = str6;
                                switch (iHashCode) {
                                    case -218451411:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("PROGRESS")) {
                                            dividerType = DividerType.e;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 79210:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("PIC")) {
                                            dividerType = DividerType.d;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 2009355185:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("DASHED")) {
                                            dividerType = DividerType.c;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 2022325802:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("DOTTED")) {
                                            dividerType = DividerType.f;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    case 2147186322:
                                        str34 = "toUpperCase(...)";
                                        if (upperCase.equals("DOTTED_SMALL")) {
                                            dividerType = DividerType.g;
                                        } else {
                                            dividerType = DividerType.b;
                                        }
                                        break;
                                    default:
                                        switch (iHashCode) {
                                            case 49:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals(PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON)) {
                                                    dividerType = DividerType.c;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case 50:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("2")) {
                                                    dividerType = DividerType.d;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case 51:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("3")) {
                                                    dividerType = DividerType.e;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case VibrateUtils.VIBRATE_SOFT_MIN_INTENSITY /* 52 */:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("4")) {
                                                    dividerType = DividerType.f;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            case 53:
                                                str34 = "toUpperCase(...)";
                                                if (upperCase.equals("5")) {
                                                    dividerType = DividerType.g;
                                                } else {
                                                    dividerType = DividerType.b;
                                                }
                                                break;
                                            default:
                                                str34 = "toUpperCase(...)";
                                                dividerType = DividerType.b;
                                                break;
                                        }
                                        break;
                                }
                                dividerType2 = dividerType;
                                String strOptString1111111111112 = divider.optString("src");
                                Intrinsics.checkNotNullExpressionValue(strOptString1111111111112, "optString(...)");
                                Drawable drawableS12 = f.s(context7, jVar3.g(data, strOptString1111111111112));
                                String strOptString1111111111113 = divider.optString("color");
                                Intrinsics.checkNotNullExpressionValue(strOptString1111111111113, "optString(...)");
                                Integer num114 = (Integer) jVar3.g(data, strOptString1111111111113);
                                String strOptString1111111111114 = divider.optString("bgColor");
                                Intrinsics.checkNotNullExpressionValue(strOptString1111111111114, "optString(...)");
                                Integer num115 = (Integer) jVar3.g(data, strOptString1111111111114);
                                str35 = str12;
                                jSONArrayOptJSONArray7 = divider.optJSONArray(str35);
                                if (jSONArrayOptJSONArray7 == null) {
                                    jSONArrayOptJSONArray7 = divider.optJSONArray("lables");
                                }
                                str36 = PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON;
                                jVar = jVar3;
                                listBuilder = new ListBuilder(10);
                                if (jSONArrayOptJSONArray7 != null) {
                                    str38 = str35;
                                    iMin = Math.min(jSONArrayOptJSONArray7.length(), 4);
                                    i = 0;
                                    while (i < iMin) {
                                        int i1110 = iMin;
                                        int i1111 = i;
                                        jSONObjectOptJSONObject13 = jSONArrayOptJSONArray7.optJSONObject(i1111);
                                        if (jSONObjectOptJSONObject13 == null) {
                                            jVar2 = jVar;
                                            str39 = str33;
                                            str40 = str29;
                                            listBuilder2 = listBuilder;
                                        } else {
                                            jVar2 = jVar;
                                            str39 = str33;
                                            str40 = str29;
                                            listBuilder2 = listBuilder;
                                            listBuilder2.add(jVar2.b(jSONObjectOptJSONObject13, data, LiveAreaType.f, oVar.q, 0));
                                        }
                                        i = i1111 + 1;
                                        str33 = str39;
                                        context2 = context2;
                                        listBuilder = listBuilder2;
                                        jVar = jVar2;
                                        dividerType2 = dividerType2;
                                        str13 = str13;
                                        str3 = str3;
                                        str30 = str30;
                                        iMin = i1110;
                                        jSONArrayOptJSONArray7 = jSONArrayOptJSONArray7;
                                        str32 = str32;
                                        str29 = str40;
                                        str38 = str38;
                                        str36 = str36;
                                        str11 = str11;
                                        str34 = str34;
                                        str41 = str41;
                                        str31 = str31;
                                        oVar = oVar;
                                    }
                                    str24 = str38;
                                } else {
                                    str24 = str35;
                                }
                                String str411111112 = str33;
                                context4 = context2;
                                str21 = str411111112;
                                oVar2 = oVar;
                                str23 = str29;
                                String str411111113 = str31;
                                str22 = str32;
                                jVar3 = jVar;
                                str18 = str41;
                                String str411111114 = str30;
                                str37 = str34;
                                str19 = str3;
                                str25 = str11;
                                String str411111115 = str36;
                                str20 = str13;
                                dividerType3 = dividerType2;
                                ListBuilder listBuilderH12 = AbstractC0324kl.h(listBuilder);
                                InterfaceC0206ge interfaceC0206ge1111110 = f.a;
                                strOptString9 = divider.optString("labelsArr");
                                if (strOptString9 != null) {
                                    upperCase2 = strOptString9.toUpperCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(upperCase2, str37);
                                } else {
                                    upperCase2 = null;
                                }
                                if (Intrinsics.areEqual(upperCase2, "SYD")) {
                                    dividerLabelsLayout = DividerLabelsLayout.c;
                                } else {
                                    dividerLabelsLayout = DividerLabelsLayout.b;
                                }
                                DividerLabelsLayout dividerLabelsLayout13 = dividerLabelsLayout;
                                Intrinsics.checkNotNullParameter(divider, str411111113);
                                Intrinsics.checkNotNullParameter(dividerType3, str21);
                                String strOptString1111111111115 = divider.optString("dotDiameter", "");
                                Intrinsics.checkNotNullExpressionValue(strOptString1111111111115, "optString(...)");
                                string = StringsKt__StringsKt.trim((CharSequence) strOptString1111111111115).toString();
                                if (string.length() > 0) {
                                    fValueOf = StringsKt.toFloatOrNull(string);
                                    if (fValueOf == null) {
                                        iOrdinal2 = dividerType3.ordinal();
                                        if (iOrdinal2 != 4) {
                                            fValueOf = Float.valueOf(4.0f);
                                        } else if (iOrdinal2 != 5) {
                                            fValueOf = null;
                                        } else {
                                            fValueOf = Float.valueOf(3.0f);
                                        }
                                    }
                                } else {
                                    iOrdinal = dividerType3.ordinal();
                                    if (iOrdinal != 4) {
                                        fValueOf = Float.valueOf(4.0f);
                                    } else if (iOrdinal != 5) {
                                        fValueOf = null;
                                    } else {
                                        fValueOf = Float.valueOf(3.0f);
                                    }
                                }
                                Float f113 = fValueOf;
                                jSONObjectOptJSONObject12 = divider.optJSONObject("progress");
                                if (jSONObjectOptJSONObject12 != null) {
                                    LiveAreaType liveAreaType13 = LiveAreaType.b;
                                    oF = jVar3.f(jSONObjectOptJSONObject12, data);
                                } else {
                                    oF = null;
                                }
                                String strOptString1111111111116 = divider.optString(HLogConst.KEY_SIZE, str411111115);
                                Intrinsics.checkNotNullExpressionValue(strOptString1111111111116, "optString(...)");
                                float f114 = Float.parseFloat(strOptString1111111111116);
                                String strOptString1111111111117 = divider.optString("desc");
                                Intrinsics.checkNotNullExpressionValue(strOptString1111111111117, "optString(...)");
                                linkedHashMap17.put("dividerContainer", new com.oplus.systemui.plugins.shared.template.component.model.t(dividerType3, drawableS12, num114, num115, oF, f114, f113, strOptString1111111111117, listBuilderH12, dividerLabelsLayout13));
                                eVar5 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(str411111114, LayoutAlign.b), LACardSectionStyle.j, linkedHashMap17, interfaceC0856lG11118, null, 16);
                            } else {
                                oVar2 = oVar;
                                str18 = "data";
                                str19 = "areaType";
                                str20 = str13;
                                context4 = context2;
                                str21 = str6;
                                str22 = str14;
                                str23 = str2;
                                str24 = str12;
                                str25 = str11;
                                eVar5 = null;
                            }
                            if (jSONObjectOptJSONObject16 != null) {
                                strOptString6 = jSONObjectOptJSONObject16.optString(str21);
                            } else {
                                strOptString6 = null;
                            }
                            if (strOptString6 != null) {
                                switch (strOptString6.hashCode()) {
                                    case 110072956:
                                        str26 = str22;
                                        if (!strOptString6.equals(obj)) {
                                            eVarN3 = jVar3.n(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                            eVar6 = eVarN3;
                                            break;
                                        }
                                        break;
                                    case 1661918620:
                                        str26 = str22;
                                        if (!strOptString6.equals(str43)) {
                                            eVarN3 = jVar3.l(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                            eVar6 = eVarN3;
                                            break;
                                        }
                                        break;
                                    case 1985100850:
                                        str26 = str22;
                                        if (!strOptString6.equals(str)) {
                                            eVarN3 = jVar3.k(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                            eVar6 = eVarN3;
                                            break;
                                        }
                                        break;
                                    case 2063676824:
                                        if (strOptString6.equals("t_progress")) {
                                            liveAreaType = LiveAreaType.f;
                                            Intrinsics.checkNotNullParameter(jSONObjectOptJSONObject16, str25);
                                            Intrinsics.checkNotNullParameter(data, str18);
                                            Intrinsics.checkNotNullParameter(liveAreaType, str19);
                                            jSONObjectOptJSONObject5 = jSONObjectOptJSONObject16.optJSONObject(str20);
                                            InterfaceC0206ge interfaceC0206ge1111111 = f.a;
                                            str26 = str22;
                                            InterfaceC0856l interfaceC0856lG11119 = f.g(context4, jSONObjectOptJSONObject5, data, str26);
                                            if (jSONObjectOptJSONObject5 != null) {
                                                strOptString7 = jSONObjectOptJSONObject5.optString(str23);
                                            } else {
                                                strOptString7 = null;
                                            }
                                            linkedHashMap4 = new LinkedHashMap();
                                            jSONObjectOptJSONObject6 = jSONObjectOptJSONObject16.optJSONObject("progress");
                                            jSONObjectOptJSONObject7 = jSONObjectOptJSONObject16.optJSONObject(str10);
                                            str28 = str8;
                                            jSONObjectOptJSONObject8 = jSONObjectOptJSONObject16.optJSONObject(str28);
                                            jSONArrayOptJSONArray6 = jSONObjectOptJSONObject16.optJSONArray(str24);
                                            if (jSONObjectOptJSONObject7 != null) {
                                                linkedHashMap4.put("pic", lE);
                                            }
                                            oVar3 = oVar2;
                                            if (jSONObjectOptJSONObject8 != null) {
                                                linkedHashMap4.put(str28, jVar3.b(jSONObjectOptJSONObject8, data, liveAreaType, oVar3.j, 0));
                                            }
                                            if (jSONArrayOptJSONArray6 == null) {
                                                data = statusBarNotification;
                                            } else {
                                                length4 = jSONArrayOptJSONArray6.length();
                                                if (1 <= length4) {
                                                    jSONArrayOptJSONArray6 = null;
                                                } else {
                                                    jSONArrayOptJSONArray6 = null;
                                                }
                                                if (jSONArrayOptJSONArray6 == null) {
                                                    data = statusBarNotification;
                                                } else {
                                                    jSONObjectOptJSONObject9 = jSONArrayOptJSONArray6.optJSONObject(0);
                                                    if (jSONObjectOptJSONObject9 != null) {
                                                        linkedHashMap4.put(obj2, jVar3.b(jSONObjectOptJSONObject9, statusBarNotification, liveAreaType, oVar3.n, 0));
                                                    }
                                                    if (jSONArrayOptJSONArray6.length() == 2) {
                                                        data = statusBarNotification;
                                                    } else {
                                                        data = statusBarNotification;
                                                    }
                                                }
                                            }
                                            if (jSONObjectOptJSONObject6 != null) {
                                                linkedHashMap4.put("progress", jVar3.f(jSONObjectOptJSONObject6, data));
                                            }
                                            eVar6 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString7, LayoutAlign.b), LACardSectionStyle.l, linkedHashMap4, interfaceC0856lG11119, null, 16);
                                        } else {
                                            str26 = str22;
                                        }
                                        break;
                                    default:
                                        str26 = str22;
                                        break;
                                }
                                InterfaceC0206ge interfaceC0206ge1111112 = f.a;
                                context5 = context;
                                InterfaceC0856l interfaceC0856lG111110 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                                if (jSONObjectOptJSONObject17 != null) {
                                    com.oplus.systemui.plugins.shared.data.protocol.a aVarG11115 = g();
                                    String strOptString1111111111118 = jSONObjectOptJSONObject17.optString("primaryColor");
                                    Intrinsics.checkNotNullExpressionValue(strOptString1111111111118, "optString(...)");
                                    num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG11115, context5, strOptString1111111111118, data).E();
                                    if (num != null) {
                                        color = num.intValue();
                                    } else {
                                        color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                    }
                                } else {
                                    color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                }
                                if (jSONObjectOptJSONObject17 != null) {
                                    com.oplus.systemui.plugins.shared.data.protocol.a aVarG11116 = g();
                                    String strOptString1111111111119 = jSONObjectOptJSONObject17.optString("bgLight");
                                    Intrinsics.checkNotNullExpressionValue(strOptString1111111111119, "optString(...)");
                                    str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG11116, context5, strOptString1111111111119, data).E();
                                    if (str27 != null) {
                                        str17 = str27;
                                    }
                                }
                                return new m(interfaceC0856lG111110, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                            }
                            str26 = str22;
                            eVar6 = null;
                            InterfaceC0206ge interfaceC0206ge1111113 = f.a;
                            context5 = context;
                            InterfaceC0856l interfaceC0856lG111111 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                            if (jSONObjectOptJSONObject17 != null) {
                                com.oplus.systemui.plugins.shared.data.protocol.a aVarG11117 = g();
                                String strOptString11111111111110 = jSONObjectOptJSONObject17.optString("primaryColor");
                                Intrinsics.checkNotNullExpressionValue(strOptString11111111111110, "optString(...)");
                                num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG11117, context5, strOptString11111111111110, data).E();
                                if (num != null) {
                                    color = num.intValue();
                                } else {
                                    color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                }
                            } else {
                                color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                            }
                            if (jSONObjectOptJSONObject17 != null) {
                                com.oplus.systemui.plugins.shared.data.protocol.a aVarG11118 = g();
                                String strOptString11111111111111 = jSONObjectOptJSONObject17.optString("bgLight");
                                Intrinsics.checkNotNullExpressionValue(strOptString11111111111111, "optString(...)");
                                str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG11118, context5, strOptString11111111111111, data).E();
                                if (str27 != null) {
                                    str17 = str27;
                                }
                            }
                            return new m(interfaceC0856lG111111, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                        }
                        str7 = str6;
                        break;
                        break;
                    default:
                        str7 = str6;
                        break;
                }
            } else {
                str7 = str6;
            }
            int i1112 = CustomUIParseException.b;
            if (cardData != null) {
                strOptString3 = cardData.optString(str7);
            } else {
                strOptString3 = null;
            }
            throw com.heytap.log.core.bean.b.E("parseCard", "unknown primaryData layout type", "section=info, type=" + strOptString3);
        }
        str4 = UTraceSQLiteHelperKt.COL_TYPE;
        str5 = "areaType=";
        eVar2 = null;
        if (eVar2 != null) {
            vVar = null;
        } else {
            vVar = null;
        }
        if (vVar instanceof C0857m) {
            c0857m = (C0857m) vVar;
        } else {
            c0857m = null;
        }
        if (c0857m != null) {
            size = 0;
        } else {
            size = 0;
        }
        if (size >= 3) {
            z = true;
        } else {
            z = false;
        }
        str6 = str4;
        if (cardData != null) {
            strOptString2 = cardData.optString(str6);
        } else {
            strOptString2 = null;
        }
        if (strOptString2 != null) {
            eVar3 = eVar2;
            obj2 = "content";
            str8 = "title";
            str9 = str5;
            z2 = z;
            switch (strOptString2.hashCode()) {
                case -510387603:
                    obj2 = obj2;
                    str43 = "t_custom";
                    str10 = "icon";
                    str11 = "cardData";
                    str12 = "labels";
                    obj3 = "subContent";
                    if (!strOptString2.equals("t_textinfos")) {
                        LiveAreaType areaType18 = LiveAreaType.d;
                        Intrinsics.checkNotNullParameter(cardData, str11);
                        Intrinsics.checkNotNullParameter(data, "data");
                        Intrinsics.checkNotNullParameter(areaType18, "areaType");
                        str13 = "attr";
                        jSONObjectOptJSONObject = cardData.optJSONObject(str13);
                        InterfaceC0206ge interfaceC0206ge25 = f.a;
                        str14 = "background";
                        InterfaceC0856l interfaceC0856lG23 = f.g(context2, jSONObjectOptJSONObject, data, str14);
                        str2 = str2;
                        if (jSONObjectOptJSONObject != null) {
                            context2 = context2;
                            strOptString4 = jSONObjectOptJSONObject.optString(str2);
                        } else {
                            context2 = context2;
                            strOptString4 = null;
                        }
                        jSONArrayOptJSONArray = cardData.optJSONArray("infos");
                        jSONArrayOptJSONArray2 = cardData.optJSONArray("subs");
                        linkedHashMap = new LinkedHashMap();
                        if (jSONArrayOptJSONArray2 != null) {
                            obj3 = obj3;
                            str2 = str2;
                            str14 = str14;
                            jVar3 = jVar3;
                            linkedHashMap2 = linkedHashMap;
                            str8 = "title";
                            jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                            obj2 = obj2;
                        } else {
                            obj3 = obj3;
                            str2 = str2;
                            str14 = str14;
                            jVar3 = jVar3;
                            linkedHashMap2 = linkedHashMap;
                            str8 = "title";
                            jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                            obj2 = obj2;
                        }
                        if (jSONArrayOptJSONArray != null) {
                            data = statusBarNotification;
                        } else {
                            data = statusBarNotification;
                        }
                        eVar4 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString4, LayoutAlign.b), LACardSectionStyle.h, linkedHashMap2, interfaceC0856lG23, null, 16);
                        str17 = "";
                        if (divider != null) {
                            LiveAreaType areaType19 = LiveAreaType.f;
                            Intrinsics.checkNotNullParameter(divider, str11);
                            Intrinsics.checkNotNullParameter(data, "data");
                            Intrinsics.checkNotNullParameter(areaType19, "areaType");
                            jSONObjectOptJSONObject11 = divider.optJSONObject(str13);
                            InterfaceC0206ge interfaceC0206ge1111114 = f.a;
                            String str411111116 = str14;
                            InterfaceC0856l interfaceC0856lG111112 = f.g(context2, jSONObjectOptJSONObject11, data, str411111116);
                            str29 = str2;
                            if (jSONObjectOptJSONObject11 != null) {
                                strOptString8 = jSONObjectOptJSONObject11.optString(str29);
                            } else {
                                strOptString8 = null;
                            }
                            LinkedHashMap linkedHashMap18 = new LinkedHashMap();
                            Intrinsics.checkNotNullParameter(divider, "divider");
                            Intrinsics.checkNotNullParameter(data, "data");
                            str30 = strOptString8;
                            str31 = "divider";
                            String str411111117 = divider.optString(str6);
                            Intrinsics.checkNotNullExpressionValue(str411111117, "optString(...)");
                            str32 = str411111116;
                            Intrinsics.checkNotNullParameter(str411111117, "str");
                            upperCase = str411111117.toUpperCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                            iHashCode = upperCase.hashCode();
                            str33 = str6;
                            switch (iHashCode) {
                                case -218451411:
                                    str34 = "toUpperCase(...)";
                                    if (upperCase.equals("PROGRESS")) {
                                        dividerType = DividerType.e;
                                    } else {
                                        dividerType = DividerType.b;
                                    }
                                    break;
                                case 79210:
                                    str34 = "toUpperCase(...)";
                                    if (upperCase.equals("PIC")) {
                                        dividerType = DividerType.d;
                                    } else {
                                        dividerType = DividerType.b;
                                    }
                                    break;
                                case 2009355185:
                                    str34 = "toUpperCase(...)";
                                    if (upperCase.equals("DASHED")) {
                                        dividerType = DividerType.c;
                                    } else {
                                        dividerType = DividerType.b;
                                    }
                                    break;
                                case 2022325802:
                                    str34 = "toUpperCase(...)";
                                    if (upperCase.equals("DOTTED")) {
                                        dividerType = DividerType.f;
                                    } else {
                                        dividerType = DividerType.b;
                                    }
                                    break;
                                case 2147186322:
                                    str34 = "toUpperCase(...)";
                                    if (upperCase.equals("DOTTED_SMALL")) {
                                        dividerType = DividerType.g;
                                    } else {
                                        dividerType = DividerType.b;
                                    }
                                    break;
                                default:
                                    switch (iHashCode) {
                                        case 49:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals(PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON)) {
                                                dividerType = DividerType.c;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        case 50:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("2")) {
                                                dividerType = DividerType.d;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        case 51:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("3")) {
                                                dividerType = DividerType.e;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        case VibrateUtils.VIBRATE_SOFT_MIN_INTENSITY /* 52 */:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("4")) {
                                                dividerType = DividerType.f;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        case 53:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("5")) {
                                                dividerType = DividerType.g;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        default:
                                            str34 = "toUpperCase(...)";
                                            dividerType = DividerType.b;
                                            break;
                                    }
                                    break;
                            }
                            dividerType2 = dividerType;
                            String strOptString11111111111112 = divider.optString("src");
                            Intrinsics.checkNotNullExpressionValue(strOptString11111111111112, "optString(...)");
                            Drawable drawableS13 = f.s(context7, jVar3.g(data, strOptString11111111111112));
                            String strOptString11111111111113 = divider.optString("color");
                            Intrinsics.checkNotNullExpressionValue(strOptString11111111111113, "optString(...)");
                            Integer num116 = (Integer) jVar3.g(data, strOptString11111111111113);
                            String strOptString11111111111114 = divider.optString("bgColor");
                            Intrinsics.checkNotNullExpressionValue(strOptString11111111111114, "optString(...)");
                            Integer num117 = (Integer) jVar3.g(data, strOptString11111111111114);
                            str35 = str12;
                            jSONArrayOptJSONArray7 = divider.optJSONArray(str35);
                            if (jSONArrayOptJSONArray7 == null) {
                                jSONArrayOptJSONArray7 = divider.optJSONArray("lables");
                            }
                            str36 = PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON;
                            jVar = jVar3;
                            listBuilder = new ListBuilder(10);
                            if (jSONArrayOptJSONArray7 != null) {
                                str38 = str35;
                                iMin = Math.min(jSONArrayOptJSONArray7.length(), 4);
                                i = 0;
                                while (i < iMin) {
                                    int i1113 = iMin;
                                    int i1114 = i;
                                    jSONObjectOptJSONObject13 = jSONArrayOptJSONArray7.optJSONObject(i1114);
                                    if (jSONObjectOptJSONObject13 == null) {
                                        jVar2 = jVar;
                                        str39 = str33;
                                        str40 = str29;
                                        listBuilder2 = listBuilder;
                                    } else {
                                        jVar2 = jVar;
                                        str39 = str33;
                                        str40 = str29;
                                        listBuilder2 = listBuilder;
                                        listBuilder2.add(jVar2.b(jSONObjectOptJSONObject13, data, LiveAreaType.f, oVar.q, 0));
                                    }
                                    i = i1114 + 1;
                                    str33 = str39;
                                    context2 = context2;
                                    listBuilder = listBuilder2;
                                    jVar = jVar2;
                                    dividerType2 = dividerType2;
                                    str13 = str13;
                                    str3 = str3;
                                    str30 = str30;
                                    iMin = i1113;
                                    jSONArrayOptJSONArray7 = jSONArrayOptJSONArray7;
                                    str32 = str32;
                                    str29 = str40;
                                    str38 = str38;
                                    str36 = str36;
                                    str11 = str11;
                                    str34 = str34;
                                    str41 = str41;
                                    str31 = str31;
                                    oVar = oVar;
                                }
                                str24 = str38;
                            } else {
                                str24 = str35;
                            }
                            String str411111118 = str33;
                            context4 = context2;
                            str21 = str411111118;
                            oVar2 = oVar;
                            str23 = str29;
                            String str411111119 = str31;
                            str22 = str32;
                            jVar3 = jVar;
                            str18 = str41;
                            String str4111111110 = str30;
                            str37 = str34;
                            str19 = str3;
                            str25 = str11;
                            String str4111111111 = str36;
                            str20 = str13;
                            dividerType3 = dividerType2;
                            ListBuilder listBuilderH13 = AbstractC0324kl.h(listBuilder);
                            InterfaceC0206ge interfaceC0206ge1111115 = f.a;
                            strOptString9 = divider.optString("labelsArr");
                            if (strOptString9 != null) {
                                upperCase2 = strOptString9.toUpperCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(upperCase2, str37);
                            } else {
                                upperCase2 = null;
                            }
                            if (Intrinsics.areEqual(upperCase2, "SYD")) {
                                dividerLabelsLayout = DividerLabelsLayout.c;
                            } else {
                                dividerLabelsLayout = DividerLabelsLayout.b;
                            }
                            DividerLabelsLayout dividerLabelsLayout14 = dividerLabelsLayout;
                            Intrinsics.checkNotNullParameter(divider, str411111119);
                            Intrinsics.checkNotNullParameter(dividerType3, str21);
                            String strOptString11111111111115 = divider.optString("dotDiameter", "");
                            Intrinsics.checkNotNullExpressionValue(strOptString11111111111115, "optString(...)");
                            string = StringsKt__StringsKt.trim((CharSequence) strOptString11111111111115).toString();
                            if (string.length() > 0) {
                                fValueOf = StringsKt.toFloatOrNull(string);
                                if (fValueOf == null) {
                                    iOrdinal2 = dividerType3.ordinal();
                                    if (iOrdinal2 != 4) {
                                        fValueOf = Float.valueOf(4.0f);
                                    } else if (iOrdinal2 != 5) {
                                        fValueOf = null;
                                    } else {
                                        fValueOf = Float.valueOf(3.0f);
                                    }
                                }
                            } else {
                                iOrdinal = dividerType3.ordinal();
                                if (iOrdinal != 4) {
                                    fValueOf = Float.valueOf(4.0f);
                                } else if (iOrdinal != 5) {
                                    fValueOf = null;
                                } else {
                                    fValueOf = Float.valueOf(3.0f);
                                }
                            }
                            Float f115 = fValueOf;
                            jSONObjectOptJSONObject12 = divider.optJSONObject("progress");
                            if (jSONObjectOptJSONObject12 != null) {
                                LiveAreaType liveAreaType14 = LiveAreaType.b;
                                oF = jVar3.f(jSONObjectOptJSONObject12, data);
                            } else {
                                oF = null;
                            }
                            String strOptString11111111111116 = divider.optString(HLogConst.KEY_SIZE, str4111111111);
                            Intrinsics.checkNotNullExpressionValue(strOptString11111111111116, "optString(...)");
                            float f116 = Float.parseFloat(strOptString11111111111116);
                            String strOptString11111111111117 = divider.optString("desc");
                            Intrinsics.checkNotNullExpressionValue(strOptString11111111111117, "optString(...)");
                            linkedHashMap18.put("dividerContainer", new com.oplus.systemui.plugins.shared.template.component.model.t(dividerType3, drawableS13, num116, num117, oF, f116, f115, strOptString11111111111117, listBuilderH13, dividerLabelsLayout14));
                            eVar5 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(str4111111110, LayoutAlign.b), LACardSectionStyle.j, linkedHashMap18, interfaceC0856lG111112, null, 16);
                        } else {
                            oVar2 = oVar;
                            str18 = "data";
                            str19 = "areaType";
                            str20 = str13;
                            context4 = context2;
                            str21 = str6;
                            str22 = str14;
                            str23 = str2;
                            str24 = str12;
                            str25 = str11;
                            eVar5 = null;
                        }
                        if (jSONObjectOptJSONObject16 != null) {
                            strOptString6 = jSONObjectOptJSONObject16.optString(str21);
                        } else {
                            strOptString6 = null;
                        }
                        if (strOptString6 != null) {
                            switch (strOptString6.hashCode()) {
                                case 110072956:
                                    str26 = str22;
                                    if (!strOptString6.equals(obj)) {
                                        eVarN3 = jVar3.n(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                        eVar6 = eVarN3;
                                        break;
                                    }
                                    break;
                                case 1661918620:
                                    str26 = str22;
                                    if (!strOptString6.equals(str43)) {
                                        eVarN3 = jVar3.l(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                        eVar6 = eVarN3;
                                        break;
                                    }
                                    break;
                                case 1985100850:
                                    str26 = str22;
                                    if (!strOptString6.equals(str)) {
                                        eVarN3 = jVar3.k(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                        eVar6 = eVarN3;
                                        break;
                                    }
                                    break;
                                case 2063676824:
                                    if (strOptString6.equals("t_progress")) {
                                        liveAreaType = LiveAreaType.f;
                                        Intrinsics.checkNotNullParameter(jSONObjectOptJSONObject16, str25);
                                        Intrinsics.checkNotNullParameter(data, str18);
                                        Intrinsics.checkNotNullParameter(liveAreaType, str19);
                                        jSONObjectOptJSONObject5 = jSONObjectOptJSONObject16.optJSONObject(str20);
                                        InterfaceC0206ge interfaceC0206ge1111116 = f.a;
                                        str26 = str22;
                                        InterfaceC0856l interfaceC0856lG111113 = f.g(context4, jSONObjectOptJSONObject5, data, str26);
                                        if (jSONObjectOptJSONObject5 != null) {
                                            strOptString7 = jSONObjectOptJSONObject5.optString(str23);
                                        } else {
                                            strOptString7 = null;
                                        }
                                        linkedHashMap4 = new LinkedHashMap();
                                        jSONObjectOptJSONObject6 = jSONObjectOptJSONObject16.optJSONObject("progress");
                                        jSONObjectOptJSONObject7 = jSONObjectOptJSONObject16.optJSONObject(str10);
                                        str28 = str8;
                                        jSONObjectOptJSONObject8 = jSONObjectOptJSONObject16.optJSONObject(str28);
                                        jSONArrayOptJSONArray6 = jSONObjectOptJSONObject16.optJSONArray(str24);
                                        if (jSONObjectOptJSONObject7 != null) {
                                            linkedHashMap4.put("pic", lE);
                                        }
                                        oVar3 = oVar2;
                                        if (jSONObjectOptJSONObject8 != null) {
                                            linkedHashMap4.put(str28, jVar3.b(jSONObjectOptJSONObject8, data, liveAreaType, oVar3.j, 0));
                                        }
                                        if (jSONArrayOptJSONArray6 == null) {
                                            data = statusBarNotification;
                                        } else {
                                            length4 = jSONArrayOptJSONArray6.length();
                                            if (1 <= length4) {
                                                jSONArrayOptJSONArray6 = null;
                                            } else {
                                                jSONArrayOptJSONArray6 = null;
                                            }
                                            if (jSONArrayOptJSONArray6 == null) {
                                                data = statusBarNotification;
                                            } else {
                                                jSONObjectOptJSONObject9 = jSONArrayOptJSONArray6.optJSONObject(0);
                                                if (jSONObjectOptJSONObject9 != null) {
                                                    linkedHashMap4.put(obj2, jVar3.b(jSONObjectOptJSONObject9, statusBarNotification, liveAreaType, oVar3.n, 0));
                                                }
                                                if (jSONArrayOptJSONArray6.length() == 2) {
                                                    data = statusBarNotification;
                                                } else {
                                                    data = statusBarNotification;
                                                }
                                            }
                                        }
                                        if (jSONObjectOptJSONObject6 != null) {
                                            linkedHashMap4.put("progress", jVar3.f(jSONObjectOptJSONObject6, data));
                                        }
                                        eVar6 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString7, LayoutAlign.b), LACardSectionStyle.l, linkedHashMap4, interfaceC0856lG111113, null, 16);
                                    } else {
                                        str26 = str22;
                                    }
                                    break;
                                default:
                                    str26 = str22;
                                    break;
                            }
                            InterfaceC0206ge interfaceC0206ge1111117 = f.a;
                            context5 = context;
                            InterfaceC0856l interfaceC0856lG111114 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                            if (jSONObjectOptJSONObject17 != null) {
                                com.oplus.systemui.plugins.shared.data.protocol.a aVarG11119 = g();
                                String strOptString11111111111118 = jSONObjectOptJSONObject17.optString("primaryColor");
                                Intrinsics.checkNotNullExpressionValue(strOptString11111111111118, "optString(...)");
                                num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG11119, context5, strOptString11111111111118, data).E();
                                if (num != null) {
                                    color = num.intValue();
                                } else {
                                    color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                }
                            } else {
                                color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                            }
                            if (jSONObjectOptJSONObject17 != null) {
                                com.oplus.systemui.plugins.shared.data.protocol.a aVarG111110 = g();
                                String strOptString11111111111119 = jSONObjectOptJSONObject17.optString("bgLight");
                                Intrinsics.checkNotNullExpressionValue(strOptString11111111111119, "optString(...)");
                                str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG111110, context5, strOptString11111111111119, data).E();
                                if (str27 != null) {
                                    str17 = str27;
                                }
                            }
                            return new m(interfaceC0856lG111114, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                        }
                        str26 = str22;
                        eVar6 = null;
                        InterfaceC0206ge interfaceC0206ge1111118 = f.a;
                        context5 = context;
                        InterfaceC0856l interfaceC0856lG111115 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                        if (jSONObjectOptJSONObject17 != null) {
                            com.oplus.systemui.plugins.shared.data.protocol.a aVarG111111 = g();
                            String strOptString111111111111110 = jSONObjectOptJSONObject17.optString("primaryColor");
                            Intrinsics.checkNotNullExpressionValue(strOptString111111111111110, "optString(...)");
                            num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG111111, context5, strOptString111111111111110, data).E();
                            if (num != null) {
                                color = num.intValue();
                            } else {
                                color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                            }
                        } else {
                            color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                        }
                        if (jSONObjectOptJSONObject17 != null) {
                            com.oplus.systemui.plugins.shared.data.protocol.a aVarG111112 = g();
                            String strOptString111111111111111 = jSONObjectOptJSONObject17.optString("bgLight");
                            Intrinsics.checkNotNullExpressionValue(strOptString111111111111111, "optString(...)");
                            str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG111112, context5, strOptString111111111111111, data).E();
                            if (str27 != null) {
                                str17 = str27;
                            }
                        }
                        return new m(interfaceC0856lG111115, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                    }
                    str7 = str6;
                    break;
                    break;
                case 82416168:
                    str43 = "t_custom";
                    if (!strOptString2.equals("t_standard")) {
                        areaType = LiveAreaType.d;
                        Intrinsics.checkNotNullParameter(cardData, "cardData");
                        Intrinsics.checkNotNullParameter(data, "data");
                        Intrinsics.checkNotNullParameter(areaType, "areaType");
                        jSONObjectOptJSONObject2 = cardData.optJSONObject("attr");
                        InterfaceC0206ge interfaceC0206ge26 = f.a;
                        interfaceC0856lG = f.g(context2, jSONObjectOptJSONObject2, data, "background");
                        str15 = str2;
                        if (jSONObjectOptJSONObject2 != null) {
                            strOptString5 = jSONObjectOptJSONObject2.optString(str15);
                        } else {
                            strOptString5 = null;
                        }
                        jSONArrayOptJSONArray3 = cardData.optJSONArray("labels");
                        str2 = str15;
                        JSONObject jSONObjectOptJSONObject218 = cardData.optJSONObject("icon");
                        jSONObjectOptJSONObject3 = cardData.optJSONObject("title");
                        if (jSONObjectOptJSONObject3 != null) {
                            int i1115 = CustomUIParseException.b;
                            throw com.heytap.log.core.bean.b.D("cardStandardSectionConverter", "title", str9 + areaType);
                        }
                        jSONObjectOptJSONObject4 = cardData.optJSONObject("subTitle");
                        linkedHashMap3 = new LinkedHashMap();
                        if (z2) {
                            jSONObject = jSONObjectOptJSONObject4;
                        } else {
                            jSONObject = jSONObjectOptJSONObject4;
                        }
                        str12 = "labels";
                        str11 = "cardData";
                        str10 = "icon";
                        jSONObject2 = jSONObject;
                        linkedHashMap3.put("title", jVar3.b(jSONObjectOptJSONObject3, data, areaType, oVar.j, 0));
                        if (jSONObject2 != null) {
                            linkedHashMap3.put("titleLabel", jVar3.c(jSONObject2, data, areaType, oVar.l));
                        }
                        if (jSONArrayOptJSONArray3 != null) {
                            length = jSONArrayOptJSONArray3.length();
                            if (1 <= length) {
                                jSONArray = null;
                            } else {
                                jSONArray = null;
                            }
                            if (jSONArray != null) {
                                jSONArrayOptJSONArray4 = jSONArray.optJSONArray(0);
                                if (jSONArrayOptJSONArray4 != null) {
                                    context3 = context2;
                                    length2 = jSONArrayOptJSONArray4.length();
                                    if (1 <= length2) {
                                        jSONArray2 = null;
                                    } else {
                                        jSONArray2 = null;
                                    }
                                    if (jSONArray2 != null) {
                                        length3 = jSONArray2.length();
                                        if (length3 != 1) {
                                            str16 = "optJSONObject(...)";
                                            JSONObject jSONObjectOptJSONObject219 = jSONArray2.optJSONObject(0);
                                            Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject219, str16);
                                            str42 = "attr";
                                            obj4 = obj2;
                                            data = statusBarNotification;
                                            linkedHashMap3.put(obj4, jVar3.b(jSONObjectOptJSONObject219, data, areaType, oVar.n, 0));
                                        } else if (length3 != 2) {
                                            JSONObject jSONObjectOptJSONObject2110 = jSONArray2.optJSONObject(0);
                                            Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject2110, "optJSONObject(...)");
                                            linkedHashMap3.put("contentLabel", jVar3.c(jSONObjectOptJSONObject2110, data, areaType, oVar.b));
                                            JSONObject jSONObjectOptJSONObject2111 = jSONArray2.optJSONObject(1);
                                            Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject2111, "optJSONObject(...)");
                                            str16 = "optJSONObject(...)";
                                            linkedHashMap3.put(obj2, jVar3.b(jSONObjectOptJSONObject2111, data, areaType, oVar.n, 0));
                                            str42 = "attr";
                                            obj4 = obj2;
                                            data = statusBarNotification;
                                        }
                                        if (jSONArray.length() != 2) {
                                        }
                                    }
                                    obj4 = obj2;
                                } else {
                                    obj4 = obj2;
                                    context3 = context2;
                                }
                                str16 = "optJSONObject(...)";
                                if (jSONArray.length() != 2) {
                                }
                            } else {
                                str42 = "attr";
                                obj4 = obj2;
                                context3 = context2;
                            }
                            obj5 = "subContent";
                            break;
                        } else {
                            str42 = "attr";
                            obj4 = obj2;
                            context3 = context2;
                            obj5 = "subContent";
                        }
                        eVar4 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString5, LayoutAlign.b), LACardSectionStyle.c, linkedHashMap3, interfaceC0856lG, null, 16);
                        str8 = "title";
                        str13 = str42;
                        str14 = "background";
                        context2 = context3;
                        obj2 = obj4;
                        obj3 = obj5;
                        str17 = "";
                        if (divider != null) {
                            LiveAreaType areaType110 = LiveAreaType.f;
                            Intrinsics.checkNotNullParameter(divider, str11);
                            Intrinsics.checkNotNullParameter(data, "data");
                            Intrinsics.checkNotNullParameter(areaType110, "areaType");
                            jSONObjectOptJSONObject11 = divider.optJSONObject(str13);
                            InterfaceC0206ge interfaceC0206ge1111119 = f.a;
                            String str4111111112 = str14;
                            InterfaceC0856l interfaceC0856lG111116 = f.g(context2, jSONObjectOptJSONObject11, data, str4111111112);
                            str29 = str2;
                            if (jSONObjectOptJSONObject11 != null) {
                                strOptString8 = jSONObjectOptJSONObject11.optString(str29);
                            } else {
                                strOptString8 = null;
                            }
                            LinkedHashMap linkedHashMap19 = new LinkedHashMap();
                            Intrinsics.checkNotNullParameter(divider, "divider");
                            Intrinsics.checkNotNullParameter(data, "data");
                            str30 = strOptString8;
                            str31 = "divider";
                            String str4111111113 = divider.optString(str6);
                            Intrinsics.checkNotNullExpressionValue(str4111111113, "optString(...)");
                            str32 = str4111111112;
                            Intrinsics.checkNotNullParameter(str4111111113, "str");
                            upperCase = str4111111113.toUpperCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                            iHashCode = upperCase.hashCode();
                            str33 = str6;
                            switch (iHashCode) {
                                case -218451411:
                                    str34 = "toUpperCase(...)";
                                    if (upperCase.equals("PROGRESS")) {
                                        dividerType = DividerType.e;
                                    } else {
                                        dividerType = DividerType.b;
                                    }
                                    break;
                                case 79210:
                                    str34 = "toUpperCase(...)";
                                    if (upperCase.equals("PIC")) {
                                        dividerType = DividerType.d;
                                    } else {
                                        dividerType = DividerType.b;
                                    }
                                    break;
                                case 2009355185:
                                    str34 = "toUpperCase(...)";
                                    if (upperCase.equals("DASHED")) {
                                        dividerType = DividerType.c;
                                    } else {
                                        dividerType = DividerType.b;
                                    }
                                    break;
                                case 2022325802:
                                    str34 = "toUpperCase(...)";
                                    if (upperCase.equals("DOTTED")) {
                                        dividerType = DividerType.f;
                                    } else {
                                        dividerType = DividerType.b;
                                    }
                                    break;
                                case 2147186322:
                                    str34 = "toUpperCase(...)";
                                    if (upperCase.equals("DOTTED_SMALL")) {
                                        dividerType = DividerType.g;
                                    } else {
                                        dividerType = DividerType.b;
                                    }
                                    break;
                                default:
                                    switch (iHashCode) {
                                        case 49:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals(PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON)) {
                                                dividerType = DividerType.c;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        case 50:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("2")) {
                                                dividerType = DividerType.d;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        case 51:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("3")) {
                                                dividerType = DividerType.e;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        case VibrateUtils.VIBRATE_SOFT_MIN_INTENSITY /* 52 */:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("4")) {
                                                dividerType = DividerType.f;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        case 53:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("5")) {
                                                dividerType = DividerType.g;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        default:
                                            str34 = "toUpperCase(...)";
                                            dividerType = DividerType.b;
                                            break;
                                    }
                                    break;
                            }
                            dividerType2 = dividerType;
                            String strOptString111111111111112 = divider.optString("src");
                            Intrinsics.checkNotNullExpressionValue(strOptString111111111111112, "optString(...)");
                            Drawable drawableS14 = f.s(context7, jVar3.g(data, strOptString111111111111112));
                            String strOptString111111111111113 = divider.optString("color");
                            Intrinsics.checkNotNullExpressionValue(strOptString111111111111113, "optString(...)");
                            Integer num118 = (Integer) jVar3.g(data, strOptString111111111111113);
                            String strOptString111111111111114 = divider.optString("bgColor");
                            Intrinsics.checkNotNullExpressionValue(strOptString111111111111114, "optString(...)");
                            Integer num119 = (Integer) jVar3.g(data, strOptString111111111111114);
                            str35 = str12;
                            jSONArrayOptJSONArray7 = divider.optJSONArray(str35);
                            if (jSONArrayOptJSONArray7 == null) {
                                jSONArrayOptJSONArray7 = divider.optJSONArray("lables");
                            }
                            str36 = PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON;
                            jVar = jVar3;
                            listBuilder = new ListBuilder(10);
                            if (jSONArrayOptJSONArray7 != null) {
                                str38 = str35;
                                iMin = Math.min(jSONArrayOptJSONArray7.length(), 4);
                                i = 0;
                                while (i < iMin) {
                                    int i1116 = iMin;
                                    int i1117 = i;
                                    jSONObjectOptJSONObject13 = jSONArrayOptJSONArray7.optJSONObject(i1117);
                                    if (jSONObjectOptJSONObject13 == null) {
                                        jVar2 = jVar;
                                        str39 = str33;
                                        str40 = str29;
                                        listBuilder2 = listBuilder;
                                    } else {
                                        jVar2 = jVar;
                                        str39 = str33;
                                        str40 = str29;
                                        listBuilder2 = listBuilder;
                                        listBuilder2.add(jVar2.b(jSONObjectOptJSONObject13, data, LiveAreaType.f, oVar.q, 0));
                                    }
                                    i = i1117 + 1;
                                    str33 = str39;
                                    context2 = context2;
                                    listBuilder = listBuilder2;
                                    jVar = jVar2;
                                    dividerType2 = dividerType2;
                                    str13 = str13;
                                    str3 = str3;
                                    str30 = str30;
                                    iMin = i1116;
                                    jSONArrayOptJSONArray7 = jSONArrayOptJSONArray7;
                                    str32 = str32;
                                    str29 = str40;
                                    str38 = str38;
                                    str36 = str36;
                                    str11 = str11;
                                    str34 = str34;
                                    str41 = str41;
                                    str31 = str31;
                                    oVar = oVar;
                                }
                                str24 = str38;
                            } else {
                                str24 = str35;
                            }
                            String str4111111114 = str33;
                            context4 = context2;
                            str21 = str4111111114;
                            oVar2 = oVar;
                            str23 = str29;
                            String str4111111115 = str31;
                            str22 = str32;
                            jVar3 = jVar;
                            str18 = str41;
                            String str4111111116 = str30;
                            str37 = str34;
                            str19 = str3;
                            str25 = str11;
                            String str4111111117 = str36;
                            str20 = str13;
                            dividerType3 = dividerType2;
                            ListBuilder listBuilderH14 = AbstractC0324kl.h(listBuilder);
                            InterfaceC0206ge interfaceC0206ge11111110 = f.a;
                            strOptString9 = divider.optString("labelsArr");
                            if (strOptString9 != null) {
                                upperCase2 = strOptString9.toUpperCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(upperCase2, str37);
                            } else {
                                upperCase2 = null;
                            }
                            if (Intrinsics.areEqual(upperCase2, "SYD")) {
                                dividerLabelsLayout = DividerLabelsLayout.c;
                            } else {
                                dividerLabelsLayout = DividerLabelsLayout.b;
                            }
                            DividerLabelsLayout dividerLabelsLayout15 = dividerLabelsLayout;
                            Intrinsics.checkNotNullParameter(divider, str4111111115);
                            Intrinsics.checkNotNullParameter(dividerType3, str21);
                            String strOptString111111111111115 = divider.optString("dotDiameter", "");
                            Intrinsics.checkNotNullExpressionValue(strOptString111111111111115, "optString(...)");
                            string = StringsKt__StringsKt.trim((CharSequence) strOptString111111111111115).toString();
                            if (string.length() > 0) {
                                fValueOf = StringsKt.toFloatOrNull(string);
                                if (fValueOf == null) {
                                    iOrdinal2 = dividerType3.ordinal();
                                    if (iOrdinal2 != 4) {
                                        fValueOf = Float.valueOf(4.0f);
                                    } else if (iOrdinal2 != 5) {
                                        fValueOf = null;
                                    } else {
                                        fValueOf = Float.valueOf(3.0f);
                                    }
                                }
                            } else {
                                iOrdinal = dividerType3.ordinal();
                                if (iOrdinal != 4) {
                                    fValueOf = Float.valueOf(4.0f);
                                } else if (iOrdinal != 5) {
                                    fValueOf = null;
                                } else {
                                    fValueOf = Float.valueOf(3.0f);
                                }
                            }
                            Float f117 = fValueOf;
                            jSONObjectOptJSONObject12 = divider.optJSONObject("progress");
                            if (jSONObjectOptJSONObject12 != null) {
                                LiveAreaType liveAreaType15 = LiveAreaType.b;
                                oF = jVar3.f(jSONObjectOptJSONObject12, data);
                            } else {
                                oF = null;
                            }
                            String strOptString111111111111116 = divider.optString(HLogConst.KEY_SIZE, str4111111117);
                            Intrinsics.checkNotNullExpressionValue(strOptString111111111111116, "optString(...)");
                            float f118 = Float.parseFloat(strOptString111111111111116);
                            String strOptString111111111111117 = divider.optString("desc");
                            Intrinsics.checkNotNullExpressionValue(strOptString111111111111117, "optString(...)");
                            linkedHashMap19.put("dividerContainer", new com.oplus.systemui.plugins.shared.template.component.model.t(dividerType3, drawableS14, num118, num119, oF, f118, f117, strOptString111111111111117, listBuilderH14, dividerLabelsLayout15));
                            eVar5 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(str4111111116, LayoutAlign.b), LACardSectionStyle.j, linkedHashMap19, interfaceC0856lG111116, null, 16);
                        } else {
                            oVar2 = oVar;
                            str18 = "data";
                            str19 = "areaType";
                            str20 = str13;
                            context4 = context2;
                            str21 = str6;
                            str22 = str14;
                            str23 = str2;
                            str24 = str12;
                            str25 = str11;
                            eVar5 = null;
                        }
                        if (jSONObjectOptJSONObject16 != null) {
                            strOptString6 = jSONObjectOptJSONObject16.optString(str21);
                        } else {
                            strOptString6 = null;
                        }
                        if (strOptString6 != null) {
                            switch (strOptString6.hashCode()) {
                                case 110072956:
                                    str26 = str22;
                                    if (!strOptString6.equals(obj)) {
                                        eVarN3 = jVar3.n(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                        eVar6 = eVarN3;
                                        break;
                                    }
                                    break;
                                case 1661918620:
                                    str26 = str22;
                                    if (!strOptString6.equals(str43)) {
                                        eVarN3 = jVar3.l(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                        eVar6 = eVarN3;
                                        break;
                                    }
                                    break;
                                case 1985100850:
                                    str26 = str22;
                                    if (!strOptString6.equals(str)) {
                                        eVarN3 = jVar3.k(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                        eVar6 = eVarN3;
                                        break;
                                    }
                                    break;
                                case 2063676824:
                                    if (strOptString6.equals("t_progress")) {
                                        liveAreaType = LiveAreaType.f;
                                        Intrinsics.checkNotNullParameter(jSONObjectOptJSONObject16, str25);
                                        Intrinsics.checkNotNullParameter(data, str18);
                                        Intrinsics.checkNotNullParameter(liveAreaType, str19);
                                        jSONObjectOptJSONObject5 = jSONObjectOptJSONObject16.optJSONObject(str20);
                                        InterfaceC0206ge interfaceC0206ge11111111 = f.a;
                                        str26 = str22;
                                        InterfaceC0856l interfaceC0856lG111117 = f.g(context4, jSONObjectOptJSONObject5, data, str26);
                                        if (jSONObjectOptJSONObject5 != null) {
                                            strOptString7 = jSONObjectOptJSONObject5.optString(str23);
                                        } else {
                                            strOptString7 = null;
                                        }
                                        linkedHashMap4 = new LinkedHashMap();
                                        jSONObjectOptJSONObject6 = jSONObjectOptJSONObject16.optJSONObject("progress");
                                        jSONObjectOptJSONObject7 = jSONObjectOptJSONObject16.optJSONObject(str10);
                                        str28 = str8;
                                        jSONObjectOptJSONObject8 = jSONObjectOptJSONObject16.optJSONObject(str28);
                                        jSONArrayOptJSONArray6 = jSONObjectOptJSONObject16.optJSONArray(str24);
                                        if (jSONObjectOptJSONObject7 != null) {
                                            linkedHashMap4.put("pic", lE);
                                        }
                                        oVar3 = oVar2;
                                        if (jSONObjectOptJSONObject8 != null) {
                                            linkedHashMap4.put(str28, jVar3.b(jSONObjectOptJSONObject8, data, liveAreaType, oVar3.j, 0));
                                        }
                                        if (jSONArrayOptJSONArray6 == null) {
                                            data = statusBarNotification;
                                        } else {
                                            length4 = jSONArrayOptJSONArray6.length();
                                            if (1 <= length4) {
                                                jSONArrayOptJSONArray6 = null;
                                            } else {
                                                jSONArrayOptJSONArray6 = null;
                                            }
                                            if (jSONArrayOptJSONArray6 == null) {
                                                data = statusBarNotification;
                                            } else {
                                                jSONObjectOptJSONObject9 = jSONArrayOptJSONArray6.optJSONObject(0);
                                                if (jSONObjectOptJSONObject9 != null) {
                                                    linkedHashMap4.put(obj2, jVar3.b(jSONObjectOptJSONObject9, statusBarNotification, liveAreaType, oVar3.n, 0));
                                                }
                                                if (jSONArrayOptJSONArray6.length() == 2) {
                                                    data = statusBarNotification;
                                                } else {
                                                    data = statusBarNotification;
                                                }
                                            }
                                        }
                                        if (jSONObjectOptJSONObject6 != null) {
                                            linkedHashMap4.put("progress", jVar3.f(jSONObjectOptJSONObject6, data));
                                        }
                                        eVar6 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString7, LayoutAlign.b), LACardSectionStyle.l, linkedHashMap4, interfaceC0856lG111117, null, 16);
                                    } else {
                                        str26 = str22;
                                    }
                                    break;
                                default:
                                    str26 = str22;
                                    break;
                            }
                            InterfaceC0206ge interfaceC0206ge11111112 = f.a;
                            context5 = context;
                            InterfaceC0856l interfaceC0856lG111118 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                            if (jSONObjectOptJSONObject17 != null) {
                                com.oplus.systemui.plugins.shared.data.protocol.a aVarG111113 = g();
                                String strOptString111111111111118 = jSONObjectOptJSONObject17.optString("primaryColor");
                                Intrinsics.checkNotNullExpressionValue(strOptString111111111111118, "optString(...)");
                                num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG111113, context5, strOptString111111111111118, data).E();
                                if (num != null) {
                                    color = num.intValue();
                                } else {
                                    color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                }
                            } else {
                                color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                            }
                            if (jSONObjectOptJSONObject17 != null) {
                                com.oplus.systemui.plugins.shared.data.protocol.a aVarG111114 = g();
                                String strOptString111111111111119 = jSONObjectOptJSONObject17.optString("bgLight");
                                Intrinsics.checkNotNullExpressionValue(strOptString111111111111119, "optString(...)");
                                str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG111114, context5, strOptString111111111111119, data).E();
                                if (str27 != null) {
                                    str17 = str27;
                                }
                            }
                            return new m(interfaceC0856lG111118, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                        }
                        str26 = str22;
                        eVar6 = null;
                        InterfaceC0206ge interfaceC0206ge11111113 = f.a;
                        context5 = context;
                        InterfaceC0856l interfaceC0856lG111119 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                        if (jSONObjectOptJSONObject17 != null) {
                            com.oplus.systemui.plugins.shared.data.protocol.a aVarG111115 = g();
                            String strOptString1111111111111110 = jSONObjectOptJSONObject17.optString("primaryColor");
                            Intrinsics.checkNotNullExpressionValue(strOptString1111111111111110, "optString(...)");
                            num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG111115, context5, strOptString1111111111111110, data).E();
                            if (num != null) {
                                color = num.intValue();
                            } else {
                                color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                            }
                        } else {
                            color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                        }
                        if (jSONObjectOptJSONObject17 != null) {
                            com.oplus.systemui.plugins.shared.data.protocol.a aVarG111116 = g();
                            String strOptString1111111111111111 = jSONObjectOptJSONObject17.optString("bgLight");
                            Intrinsics.checkNotNullExpressionValue(strOptString1111111111111111, "optString(...)");
                            str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG111116, context5, strOptString1111111111111111, data).E();
                            if (str27 != null) {
                                str17 = str27;
                            }
                        }
                        return new m(interfaceC0856lG111119, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                    }
                    str7 = str6;
                    break;
                    break;
                case 110072956:
                    if (!strOptString2.equals(obj)) {
                        Intrinsics.checkNotNull(jSONObjectOptJSONObject15);
                        eVarN2 = jVar3.n(jSONObjectOptJSONObject15, data, LiveAreaType.d);
                        obj = obj;
                        str10 = "icon";
                        str11 = "cardData";
                        str12 = "labels";
                        eVar4 = eVarN2;
                        str14 = "background";
                        obj3 = "subContent";
                        str13 = "attr";
                        str8 = "title";
                        str17 = "";
                        if (divider != null) {
                            LiveAreaType areaType111 = LiveAreaType.f;
                            Intrinsics.checkNotNullParameter(divider, str11);
                            Intrinsics.checkNotNullParameter(data, "data");
                            Intrinsics.checkNotNullParameter(areaType111, "areaType");
                            jSONObjectOptJSONObject11 = divider.optJSONObject(str13);
                            InterfaceC0206ge interfaceC0206ge11111114 = f.a;
                            String str4111111118 = str14;
                            InterfaceC0856l interfaceC0856lG1111110 = f.g(context2, jSONObjectOptJSONObject11, data, str4111111118);
                            str29 = str2;
                            if (jSONObjectOptJSONObject11 != null) {
                                strOptString8 = jSONObjectOptJSONObject11.optString(str29);
                            } else {
                                strOptString8 = null;
                            }
                            LinkedHashMap linkedHashMap110 = new LinkedHashMap();
                            Intrinsics.checkNotNullParameter(divider, "divider");
                            Intrinsics.checkNotNullParameter(data, "data");
                            str30 = strOptString8;
                            str31 = "divider";
                            String str4111111119 = divider.optString(str6);
                            Intrinsics.checkNotNullExpressionValue(str4111111119, "optString(...)");
                            str32 = str4111111118;
                            Intrinsics.checkNotNullParameter(str4111111119, "str");
                            upperCase = str4111111119.toUpperCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                            iHashCode = upperCase.hashCode();
                            str33 = str6;
                            switch (iHashCode) {
                                case -218451411:
                                    str34 = "toUpperCase(...)";
                                    if (upperCase.equals("PROGRESS")) {
                                        dividerType = DividerType.e;
                                    } else {
                                        dividerType = DividerType.b;
                                    }
                                    break;
                                case 79210:
                                    str34 = "toUpperCase(...)";
                                    if (upperCase.equals("PIC")) {
                                        dividerType = DividerType.d;
                                    } else {
                                        dividerType = DividerType.b;
                                    }
                                    break;
                                case 2009355185:
                                    str34 = "toUpperCase(...)";
                                    if (upperCase.equals("DASHED")) {
                                        dividerType = DividerType.c;
                                    } else {
                                        dividerType = DividerType.b;
                                    }
                                    break;
                                case 2022325802:
                                    str34 = "toUpperCase(...)";
                                    if (upperCase.equals("DOTTED")) {
                                        dividerType = DividerType.f;
                                    } else {
                                        dividerType = DividerType.b;
                                    }
                                    break;
                                case 2147186322:
                                    str34 = "toUpperCase(...)";
                                    if (upperCase.equals("DOTTED_SMALL")) {
                                        dividerType = DividerType.g;
                                    } else {
                                        dividerType = DividerType.b;
                                    }
                                    break;
                                default:
                                    switch (iHashCode) {
                                        case 49:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals(PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON)) {
                                                dividerType = DividerType.c;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        case 50:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("2")) {
                                                dividerType = DividerType.d;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        case 51:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("3")) {
                                                dividerType = DividerType.e;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        case VibrateUtils.VIBRATE_SOFT_MIN_INTENSITY /* 52 */:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("4")) {
                                                dividerType = DividerType.f;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        case 53:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("5")) {
                                                dividerType = DividerType.g;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        default:
                                            str34 = "toUpperCase(...)";
                                            dividerType = DividerType.b;
                                            break;
                                    }
                                    break;
                            }
                            dividerType2 = dividerType;
                            String strOptString1111111111111112 = divider.optString("src");
                            Intrinsics.checkNotNullExpressionValue(strOptString1111111111111112, "optString(...)");
                            Drawable drawableS15 = f.s(context7, jVar3.g(data, strOptString1111111111111112));
                            String strOptString1111111111111113 = divider.optString("color");
                            Intrinsics.checkNotNullExpressionValue(strOptString1111111111111113, "optString(...)");
                            Integer num1110 = (Integer) jVar3.g(data, strOptString1111111111111113);
                            String strOptString1111111111111114 = divider.optString("bgColor");
                            Intrinsics.checkNotNullExpressionValue(strOptString1111111111111114, "optString(...)");
                            Integer num1111 = (Integer) jVar3.g(data, strOptString1111111111111114);
                            str35 = str12;
                            jSONArrayOptJSONArray7 = divider.optJSONArray(str35);
                            if (jSONArrayOptJSONArray7 == null) {
                                jSONArrayOptJSONArray7 = divider.optJSONArray("lables");
                            }
                            str36 = PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON;
                            jVar = jVar3;
                            listBuilder = new ListBuilder(10);
                            if (jSONArrayOptJSONArray7 != null) {
                                str38 = str35;
                                iMin = Math.min(jSONArrayOptJSONArray7.length(), 4);
                                i = 0;
                                while (i < iMin) {
                                    int i1118 = iMin;
                                    int i1119 = i;
                                    jSONObjectOptJSONObject13 = jSONArrayOptJSONArray7.optJSONObject(i1119);
                                    if (jSONObjectOptJSONObject13 == null) {
                                        jVar2 = jVar;
                                        str39 = str33;
                                        str40 = str29;
                                        listBuilder2 = listBuilder;
                                    } else {
                                        jVar2 = jVar;
                                        str39 = str33;
                                        str40 = str29;
                                        listBuilder2 = listBuilder;
                                        listBuilder2.add(jVar2.b(jSONObjectOptJSONObject13, data, LiveAreaType.f, oVar.q, 0));
                                    }
                                    i = i1119 + 1;
                                    str33 = str39;
                                    context2 = context2;
                                    listBuilder = listBuilder2;
                                    jVar = jVar2;
                                    dividerType2 = dividerType2;
                                    str13 = str13;
                                    str3 = str3;
                                    str30 = str30;
                                    iMin = i1118;
                                    jSONArrayOptJSONArray7 = jSONArrayOptJSONArray7;
                                    str32 = str32;
                                    str29 = str40;
                                    str38 = str38;
                                    str36 = str36;
                                    str11 = str11;
                                    str34 = str34;
                                    str41 = str41;
                                    str31 = str31;
                                    oVar = oVar;
                                }
                                str24 = str38;
                            } else {
                                str24 = str35;
                            }
                            String str41111111110 = str33;
                            context4 = context2;
                            str21 = str41111111110;
                            oVar2 = oVar;
                            str23 = str29;
                            String str41111111111 = str31;
                            str22 = str32;
                            jVar3 = jVar;
                            str18 = str41;
                            String str41111111112 = str30;
                            str37 = str34;
                            str19 = str3;
                            str25 = str11;
                            String str41111111113 = str36;
                            str20 = str13;
                            dividerType3 = dividerType2;
                            ListBuilder listBuilderH15 = AbstractC0324kl.h(listBuilder);
                            InterfaceC0206ge interfaceC0206ge11111115 = f.a;
                            strOptString9 = divider.optString("labelsArr");
                            if (strOptString9 != null) {
                                upperCase2 = strOptString9.toUpperCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(upperCase2, str37);
                            } else {
                                upperCase2 = null;
                            }
                            if (Intrinsics.areEqual(upperCase2, "SYD")) {
                                dividerLabelsLayout = DividerLabelsLayout.c;
                            } else {
                                dividerLabelsLayout = DividerLabelsLayout.b;
                            }
                            DividerLabelsLayout dividerLabelsLayout16 = dividerLabelsLayout;
                            Intrinsics.checkNotNullParameter(divider, str41111111111);
                            Intrinsics.checkNotNullParameter(dividerType3, str21);
                            String strOptString1111111111111115 = divider.optString("dotDiameter", "");
                            Intrinsics.checkNotNullExpressionValue(strOptString1111111111111115, "optString(...)");
                            string = StringsKt__StringsKt.trim((CharSequence) strOptString1111111111111115).toString();
                            if (string.length() > 0) {
                                fValueOf = StringsKt.toFloatOrNull(string);
                                if (fValueOf == null) {
                                    iOrdinal2 = dividerType3.ordinal();
                                    if (iOrdinal2 != 4) {
                                        fValueOf = Float.valueOf(4.0f);
                                    } else if (iOrdinal2 != 5) {
                                        fValueOf = null;
                                    } else {
                                        fValueOf = Float.valueOf(3.0f);
                                    }
                                }
                            } else {
                                iOrdinal = dividerType3.ordinal();
                                if (iOrdinal != 4) {
                                    fValueOf = Float.valueOf(4.0f);
                                } else if (iOrdinal != 5) {
                                    fValueOf = null;
                                } else {
                                    fValueOf = Float.valueOf(3.0f);
                                }
                            }
                            Float f119 = fValueOf;
                            jSONObjectOptJSONObject12 = divider.optJSONObject("progress");
                            if (jSONObjectOptJSONObject12 != null) {
                                LiveAreaType liveAreaType16 = LiveAreaType.b;
                                oF = jVar3.f(jSONObjectOptJSONObject12, data);
                            } else {
                                oF = null;
                            }
                            String strOptString1111111111111116 = divider.optString(HLogConst.KEY_SIZE, str41111111113);
                            Intrinsics.checkNotNullExpressionValue(strOptString1111111111111116, "optString(...)");
                            float f1110 = Float.parseFloat(strOptString1111111111111116);
                            String strOptString1111111111111117 = divider.optString("desc");
                            Intrinsics.checkNotNullExpressionValue(strOptString1111111111111117, "optString(...)");
                            linkedHashMap110.put("dividerContainer", new com.oplus.systemui.plugins.shared.template.component.model.t(dividerType3, drawableS15, num1110, num1111, oF, f1110, f119, strOptString1111111111111117, listBuilderH15, dividerLabelsLayout16));
                            eVar5 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(str41111111112, LayoutAlign.b), LACardSectionStyle.j, linkedHashMap110, interfaceC0856lG1111110, null, 16);
                        } else {
                            oVar2 = oVar;
                            str18 = "data";
                            str19 = "areaType";
                            str20 = str13;
                            context4 = context2;
                            str21 = str6;
                            str22 = str14;
                            str23 = str2;
                            str24 = str12;
                            str25 = str11;
                            eVar5 = null;
                        }
                        if (jSONObjectOptJSONObject16 != null) {
                            strOptString6 = jSONObjectOptJSONObject16.optString(str21);
                        } else {
                            strOptString6 = null;
                        }
                        if (strOptString6 != null) {
                            switch (strOptString6.hashCode()) {
                                case 110072956:
                                    str26 = str22;
                                    if (!strOptString6.equals(obj)) {
                                        eVarN3 = jVar3.n(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                        eVar6 = eVarN3;
                                        break;
                                    }
                                    break;
                                case 1661918620:
                                    str26 = str22;
                                    if (!strOptString6.equals(str43)) {
                                        eVarN3 = jVar3.l(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                        eVar6 = eVarN3;
                                        break;
                                    }
                                    break;
                                case 1985100850:
                                    str26 = str22;
                                    if (!strOptString6.equals(str)) {
                                        eVarN3 = jVar3.k(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                        eVar6 = eVarN3;
                                        break;
                                    }
                                    break;
                                case 2063676824:
                                    if (strOptString6.equals("t_progress")) {
                                        liveAreaType = LiveAreaType.f;
                                        Intrinsics.checkNotNullParameter(jSONObjectOptJSONObject16, str25);
                                        Intrinsics.checkNotNullParameter(data, str18);
                                        Intrinsics.checkNotNullParameter(liveAreaType, str19);
                                        jSONObjectOptJSONObject5 = jSONObjectOptJSONObject16.optJSONObject(str20);
                                        InterfaceC0206ge interfaceC0206ge11111116 = f.a;
                                        str26 = str22;
                                        InterfaceC0856l interfaceC0856lG1111111 = f.g(context4, jSONObjectOptJSONObject5, data, str26);
                                        if (jSONObjectOptJSONObject5 != null) {
                                            strOptString7 = jSONObjectOptJSONObject5.optString(str23);
                                        } else {
                                            strOptString7 = null;
                                        }
                                        linkedHashMap4 = new LinkedHashMap();
                                        jSONObjectOptJSONObject6 = jSONObjectOptJSONObject16.optJSONObject("progress");
                                        jSONObjectOptJSONObject7 = jSONObjectOptJSONObject16.optJSONObject(str10);
                                        str28 = str8;
                                        jSONObjectOptJSONObject8 = jSONObjectOptJSONObject16.optJSONObject(str28);
                                        jSONArrayOptJSONArray6 = jSONObjectOptJSONObject16.optJSONArray(str24);
                                        if (jSONObjectOptJSONObject7 != null) {
                                            linkedHashMap4.put("pic", lE);
                                        }
                                        oVar3 = oVar2;
                                        if (jSONObjectOptJSONObject8 != null) {
                                            linkedHashMap4.put(str28, jVar3.b(jSONObjectOptJSONObject8, data, liveAreaType, oVar3.j, 0));
                                        }
                                        if (jSONArrayOptJSONArray6 == null) {
                                            data = statusBarNotification;
                                        } else {
                                            length4 = jSONArrayOptJSONArray6.length();
                                            if (1 <= length4) {
                                                jSONArrayOptJSONArray6 = null;
                                            } else {
                                                jSONArrayOptJSONArray6 = null;
                                            }
                                            if (jSONArrayOptJSONArray6 == null) {
                                                data = statusBarNotification;
                                            } else {
                                                jSONObjectOptJSONObject9 = jSONArrayOptJSONArray6.optJSONObject(0);
                                                if (jSONObjectOptJSONObject9 != null) {
                                                    linkedHashMap4.put(obj2, jVar3.b(jSONObjectOptJSONObject9, statusBarNotification, liveAreaType, oVar3.n, 0));
                                                }
                                                if (jSONArrayOptJSONArray6.length() == 2) {
                                                    data = statusBarNotification;
                                                } else {
                                                    data = statusBarNotification;
                                                }
                                            }
                                        }
                                        if (jSONObjectOptJSONObject6 != null) {
                                            linkedHashMap4.put("progress", jVar3.f(jSONObjectOptJSONObject6, data));
                                        }
                                        eVar6 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString7, LayoutAlign.b), LACardSectionStyle.l, linkedHashMap4, interfaceC0856lG1111111, null, 16);
                                    } else {
                                        str26 = str22;
                                    }
                                    break;
                                default:
                                    str26 = str22;
                                    break;
                            }
                            InterfaceC0206ge interfaceC0206ge11111117 = f.a;
                            context5 = context;
                            InterfaceC0856l interfaceC0856lG1111112 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                            if (jSONObjectOptJSONObject17 != null) {
                                com.oplus.systemui.plugins.shared.data.protocol.a aVarG111117 = g();
                                String strOptString1111111111111118 = jSONObjectOptJSONObject17.optString("primaryColor");
                                Intrinsics.checkNotNullExpressionValue(strOptString1111111111111118, "optString(...)");
                                num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG111117, context5, strOptString1111111111111118, data).E();
                                if (num != null) {
                                    color = num.intValue();
                                } else {
                                    color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                }
                            } else {
                                color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                            }
                            if (jSONObjectOptJSONObject17 != null) {
                                com.oplus.systemui.plugins.shared.data.protocol.a aVarG111118 = g();
                                String strOptString1111111111111119 = jSONObjectOptJSONObject17.optString("bgLight");
                                Intrinsics.checkNotNullExpressionValue(strOptString1111111111111119, "optString(...)");
                                str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG111118, context5, strOptString1111111111111119, data).E();
                                if (str27 != null) {
                                    str17 = str27;
                                }
                            }
                            return new m(interfaceC0856lG1111112, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                        }
                        str26 = str22;
                        eVar6 = null;
                        InterfaceC0206ge interfaceC0206ge11111118 = f.a;
                        context5 = context;
                        InterfaceC0856l interfaceC0856lG1111113 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                        if (jSONObjectOptJSONObject17 != null) {
                            com.oplus.systemui.plugins.shared.data.protocol.a aVarG111119 = g();
                            String strOptString11111111111111110 = jSONObjectOptJSONObject17.optString("primaryColor");
                            Intrinsics.checkNotNullExpressionValue(strOptString11111111111111110, "optString(...)");
                            num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG111119, context5, strOptString11111111111111110, data).E();
                            if (num != null) {
                                color = num.intValue();
                            } else {
                                color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                            }
                        } else {
                            color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                        }
                        if (jSONObjectOptJSONObject17 != null) {
                            com.oplus.systemui.plugins.shared.data.protocol.a aVarG1111110 = g();
                            String strOptString11111111111111111 = jSONObjectOptJSONObject17.optString("bgLight");
                            Intrinsics.checkNotNullExpressionValue(strOptString11111111111111111, "optString(...)");
                            str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG1111110, context5, strOptString11111111111111111, data).E();
                            if (str27 != null) {
                                str17 = str27;
                            }
                        }
                        return new m(interfaceC0856lG1111113, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                    }
                    str7 = str6;
                    break;
                    break;
                case 1661918620:
                    if (!strOptString2.equals("t_custom")) {
                        eVarN2 = jVar3.l(cardData, data, LiveAreaType.d);
                        str10 = "icon";
                        str11 = "cardData";
                        str12 = "labels";
                        eVar4 = eVarN2;
                        str14 = "background";
                        obj3 = "subContent";
                        str13 = "attr";
                        str8 = "title";
                        str17 = "";
                        if (divider != null) {
                            LiveAreaType areaType112 = LiveAreaType.f;
                            Intrinsics.checkNotNullParameter(divider, str11);
                            Intrinsics.checkNotNullParameter(data, "data");
                            Intrinsics.checkNotNullParameter(areaType112, "areaType");
                            jSONObjectOptJSONObject11 = divider.optJSONObject(str13);
                            InterfaceC0206ge interfaceC0206ge11111119 = f.a;
                            String str41111111114 = str14;
                            InterfaceC0856l interfaceC0856lG1111114 = f.g(context2, jSONObjectOptJSONObject11, data, str41111111114);
                            str29 = str2;
                            if (jSONObjectOptJSONObject11 != null) {
                                strOptString8 = jSONObjectOptJSONObject11.optString(str29);
                            } else {
                                strOptString8 = null;
                            }
                            LinkedHashMap linkedHashMap111 = new LinkedHashMap();
                            Intrinsics.checkNotNullParameter(divider, "divider");
                            Intrinsics.checkNotNullParameter(data, "data");
                            str30 = strOptString8;
                            str31 = "divider";
                            String str41111111115 = divider.optString(str6);
                            Intrinsics.checkNotNullExpressionValue(str41111111115, "optString(...)");
                            str32 = str41111111114;
                            Intrinsics.checkNotNullParameter(str41111111115, "str");
                            upperCase = str41111111115.toUpperCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                            iHashCode = upperCase.hashCode();
                            str33 = str6;
                            switch (iHashCode) {
                                case -218451411:
                                    str34 = "toUpperCase(...)";
                                    if (upperCase.equals("PROGRESS")) {
                                        dividerType = DividerType.e;
                                    } else {
                                        dividerType = DividerType.b;
                                    }
                                    break;
                                case 79210:
                                    str34 = "toUpperCase(...)";
                                    if (upperCase.equals("PIC")) {
                                        dividerType = DividerType.d;
                                    } else {
                                        dividerType = DividerType.b;
                                    }
                                    break;
                                case 2009355185:
                                    str34 = "toUpperCase(...)";
                                    if (upperCase.equals("DASHED")) {
                                        dividerType = DividerType.c;
                                    } else {
                                        dividerType = DividerType.b;
                                    }
                                    break;
                                case 2022325802:
                                    str34 = "toUpperCase(...)";
                                    if (upperCase.equals("DOTTED")) {
                                        dividerType = DividerType.f;
                                    } else {
                                        dividerType = DividerType.b;
                                    }
                                    break;
                                case 2147186322:
                                    str34 = "toUpperCase(...)";
                                    if (upperCase.equals("DOTTED_SMALL")) {
                                        dividerType = DividerType.g;
                                    } else {
                                        dividerType = DividerType.b;
                                    }
                                    break;
                                default:
                                    switch (iHashCode) {
                                        case 49:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals(PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON)) {
                                                dividerType = DividerType.c;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        case 50:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("2")) {
                                                dividerType = DividerType.d;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        case 51:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("3")) {
                                                dividerType = DividerType.e;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        case VibrateUtils.VIBRATE_SOFT_MIN_INTENSITY /* 52 */:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("4")) {
                                                dividerType = DividerType.f;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        case 53:
                                            str34 = "toUpperCase(...)";
                                            if (upperCase.equals("5")) {
                                                dividerType = DividerType.g;
                                            } else {
                                                dividerType = DividerType.b;
                                            }
                                            break;
                                        default:
                                            str34 = "toUpperCase(...)";
                                            dividerType = DividerType.b;
                                            break;
                                    }
                                    break;
                            }
                            dividerType2 = dividerType;
                            String strOptString11111111111111112 = divider.optString("src");
                            Intrinsics.checkNotNullExpressionValue(strOptString11111111111111112, "optString(...)");
                            Drawable drawableS16 = f.s(context7, jVar3.g(data, strOptString11111111111111112));
                            String strOptString11111111111111113 = divider.optString("color");
                            Intrinsics.checkNotNullExpressionValue(strOptString11111111111111113, "optString(...)");
                            Integer num1112 = (Integer) jVar3.g(data, strOptString11111111111111113);
                            String strOptString11111111111111114 = divider.optString("bgColor");
                            Intrinsics.checkNotNullExpressionValue(strOptString11111111111111114, "optString(...)");
                            Integer num1113 = (Integer) jVar3.g(data, strOptString11111111111111114);
                            str35 = str12;
                            jSONArrayOptJSONArray7 = divider.optJSONArray(str35);
                            if (jSONArrayOptJSONArray7 == null) {
                                jSONArrayOptJSONArray7 = divider.optJSONArray("lables");
                            }
                            str36 = PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON;
                            jVar = jVar3;
                            listBuilder = new ListBuilder(10);
                            if (jSONArrayOptJSONArray7 != null) {
                                str38 = str35;
                                iMin = Math.min(jSONArrayOptJSONArray7.length(), 4);
                                i = 0;
                                while (i < iMin) {
                                    int i11110 = iMin;
                                    int i11111 = i;
                                    jSONObjectOptJSONObject13 = jSONArrayOptJSONArray7.optJSONObject(i11111);
                                    if (jSONObjectOptJSONObject13 == null) {
                                        jVar2 = jVar;
                                        str39 = str33;
                                        str40 = str29;
                                        listBuilder2 = listBuilder;
                                    } else {
                                        jVar2 = jVar;
                                        str39 = str33;
                                        str40 = str29;
                                        listBuilder2 = listBuilder;
                                        listBuilder2.add(jVar2.b(jSONObjectOptJSONObject13, data, LiveAreaType.f, oVar.q, 0));
                                    }
                                    i = i11111 + 1;
                                    str33 = str39;
                                    context2 = context2;
                                    listBuilder = listBuilder2;
                                    jVar = jVar2;
                                    dividerType2 = dividerType2;
                                    str13 = str13;
                                    str3 = str3;
                                    str30 = str30;
                                    iMin = i11110;
                                    jSONArrayOptJSONArray7 = jSONArrayOptJSONArray7;
                                    str32 = str32;
                                    str29 = str40;
                                    str38 = str38;
                                    str36 = str36;
                                    str11 = str11;
                                    str34 = str34;
                                    str41 = str41;
                                    str31 = str31;
                                    oVar = oVar;
                                }
                                str24 = str38;
                            } else {
                                str24 = str35;
                            }
                            String str41111111116 = str33;
                            context4 = context2;
                            str21 = str41111111116;
                            oVar2 = oVar;
                            str23 = str29;
                            String str41111111117 = str31;
                            str22 = str32;
                            jVar3 = jVar;
                            str18 = str41;
                            String str41111111118 = str30;
                            str37 = str34;
                            str19 = str3;
                            str25 = str11;
                            String str41111111119 = str36;
                            str20 = str13;
                            dividerType3 = dividerType2;
                            ListBuilder listBuilderH16 = AbstractC0324kl.h(listBuilder);
                            InterfaceC0206ge interfaceC0206ge111111110 = f.a;
                            strOptString9 = divider.optString("labelsArr");
                            if (strOptString9 != null) {
                                upperCase2 = strOptString9.toUpperCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(upperCase2, str37);
                            } else {
                                upperCase2 = null;
                            }
                            if (Intrinsics.areEqual(upperCase2, "SYD")) {
                                dividerLabelsLayout = DividerLabelsLayout.c;
                            } else {
                                dividerLabelsLayout = DividerLabelsLayout.b;
                            }
                            DividerLabelsLayout dividerLabelsLayout17 = dividerLabelsLayout;
                            Intrinsics.checkNotNullParameter(divider, str41111111117);
                            Intrinsics.checkNotNullParameter(dividerType3, str21);
                            String strOptString11111111111111115 = divider.optString("dotDiameter", "");
                            Intrinsics.checkNotNullExpressionValue(strOptString11111111111111115, "optString(...)");
                            string = StringsKt__StringsKt.trim((CharSequence) strOptString11111111111111115).toString();
                            if (string.length() > 0) {
                                fValueOf = StringsKt.toFloatOrNull(string);
                                if (fValueOf == null) {
                                    iOrdinal2 = dividerType3.ordinal();
                                    if (iOrdinal2 != 4) {
                                        fValueOf = Float.valueOf(4.0f);
                                    } else if (iOrdinal2 != 5) {
                                        fValueOf = null;
                                    } else {
                                        fValueOf = Float.valueOf(3.0f);
                                    }
                                }
                            } else {
                                iOrdinal = dividerType3.ordinal();
                                if (iOrdinal != 4) {
                                    fValueOf = Float.valueOf(4.0f);
                                } else if (iOrdinal != 5) {
                                    fValueOf = null;
                                } else {
                                    fValueOf = Float.valueOf(3.0f);
                                }
                            }
                            Float f1111 = fValueOf;
                            jSONObjectOptJSONObject12 = divider.optJSONObject("progress");
                            if (jSONObjectOptJSONObject12 != null) {
                                LiveAreaType liveAreaType17 = LiveAreaType.b;
                                oF = jVar3.f(jSONObjectOptJSONObject12, data);
                            } else {
                                oF = null;
                            }
                            String strOptString11111111111111116 = divider.optString(HLogConst.KEY_SIZE, str41111111119);
                            Intrinsics.checkNotNullExpressionValue(strOptString11111111111111116, "optString(...)");
                            float f1112 = Float.parseFloat(strOptString11111111111111116);
                            String strOptString11111111111111117 = divider.optString("desc");
                            Intrinsics.checkNotNullExpressionValue(strOptString11111111111111117, "optString(...)");
                            linkedHashMap111.put("dividerContainer", new com.oplus.systemui.plugins.shared.template.component.model.t(dividerType3, drawableS16, num1112, num1113, oF, f1112, f1111, strOptString11111111111111117, listBuilderH16, dividerLabelsLayout17));
                            eVar5 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(str41111111118, LayoutAlign.b), LACardSectionStyle.j, linkedHashMap111, interfaceC0856lG1111114, null, 16);
                        } else {
                            oVar2 = oVar;
                            str18 = "data";
                            str19 = "areaType";
                            str20 = str13;
                            context4 = context2;
                            str21 = str6;
                            str22 = str14;
                            str23 = str2;
                            str24 = str12;
                            str25 = str11;
                            eVar5 = null;
                        }
                        if (jSONObjectOptJSONObject16 != null) {
                            strOptString6 = jSONObjectOptJSONObject16.optString(str21);
                        } else {
                            strOptString6 = null;
                        }
                        if (strOptString6 != null) {
                            switch (strOptString6.hashCode()) {
                                case 110072956:
                                    str26 = str22;
                                    if (!strOptString6.equals(obj)) {
                                        eVarN3 = jVar3.n(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                        eVar6 = eVarN3;
                                        break;
                                    }
                                    break;
                                case 1661918620:
                                    str26 = str22;
                                    if (!strOptString6.equals(str43)) {
                                        eVarN3 = jVar3.l(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                        eVar6 = eVarN3;
                                        break;
                                    }
                                    break;
                                case 1985100850:
                                    str26 = str22;
                                    if (!strOptString6.equals(str)) {
                                        eVarN3 = jVar3.k(jSONObjectOptJSONObject16, data, LiveAreaType.f);
                                        eVar6 = eVarN3;
                                        break;
                                    }
                                    break;
                                case 2063676824:
                                    if (strOptString6.equals("t_progress")) {
                                        liveAreaType = LiveAreaType.f;
                                        Intrinsics.checkNotNullParameter(jSONObjectOptJSONObject16, str25);
                                        Intrinsics.checkNotNullParameter(data, str18);
                                        Intrinsics.checkNotNullParameter(liveAreaType, str19);
                                        jSONObjectOptJSONObject5 = jSONObjectOptJSONObject16.optJSONObject(str20);
                                        InterfaceC0206ge interfaceC0206ge111111111 = f.a;
                                        str26 = str22;
                                        InterfaceC0856l interfaceC0856lG1111115 = f.g(context4, jSONObjectOptJSONObject5, data, str26);
                                        if (jSONObjectOptJSONObject5 != null) {
                                            strOptString7 = jSONObjectOptJSONObject5.optString(str23);
                                        } else {
                                            strOptString7 = null;
                                        }
                                        linkedHashMap4 = new LinkedHashMap();
                                        jSONObjectOptJSONObject6 = jSONObjectOptJSONObject16.optJSONObject("progress");
                                        jSONObjectOptJSONObject7 = jSONObjectOptJSONObject16.optJSONObject(str10);
                                        str28 = str8;
                                        jSONObjectOptJSONObject8 = jSONObjectOptJSONObject16.optJSONObject(str28);
                                        jSONArrayOptJSONArray6 = jSONObjectOptJSONObject16.optJSONArray(str24);
                                        if (jSONObjectOptJSONObject7 != null) {
                                            linkedHashMap4.put("pic", lE);
                                        }
                                        oVar3 = oVar2;
                                        if (jSONObjectOptJSONObject8 != null) {
                                            linkedHashMap4.put(str28, jVar3.b(jSONObjectOptJSONObject8, data, liveAreaType, oVar3.j, 0));
                                        }
                                        if (jSONArrayOptJSONArray6 == null) {
                                            data = statusBarNotification;
                                        } else {
                                            length4 = jSONArrayOptJSONArray6.length();
                                            if (1 <= length4) {
                                                jSONArrayOptJSONArray6 = null;
                                            } else {
                                                jSONArrayOptJSONArray6 = null;
                                            }
                                            if (jSONArrayOptJSONArray6 == null) {
                                                data = statusBarNotification;
                                            } else {
                                                jSONObjectOptJSONObject9 = jSONArrayOptJSONArray6.optJSONObject(0);
                                                if (jSONObjectOptJSONObject9 != null) {
                                                    linkedHashMap4.put(obj2, jVar3.b(jSONObjectOptJSONObject9, statusBarNotification, liveAreaType, oVar3.n, 0));
                                                }
                                                if (jSONArrayOptJSONArray6.length() == 2) {
                                                    data = statusBarNotification;
                                                } else {
                                                    data = statusBarNotification;
                                                }
                                            }
                                        }
                                        if (jSONObjectOptJSONObject6 != null) {
                                            linkedHashMap4.put("progress", jVar3.f(jSONObjectOptJSONObject6, data));
                                        }
                                        eVar6 = new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString7, LayoutAlign.b), LACardSectionStyle.l, linkedHashMap4, interfaceC0856lG1111115, null, 16);
                                    } else {
                                        str26 = str22;
                                    }
                                    break;
                                default:
                                    str26 = str22;
                                    break;
                            }
                            InterfaceC0206ge interfaceC0206ge111111112 = f.a;
                            context5 = context;
                            InterfaceC0856l interfaceC0856lG1111116 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                            if (jSONObjectOptJSONObject17 != null) {
                                com.oplus.systemui.plugins.shared.data.protocol.a aVarG1111111 = g();
                                String strOptString11111111111111118 = jSONObjectOptJSONObject17.optString("primaryColor");
                                Intrinsics.checkNotNullExpressionValue(strOptString11111111111111118, "optString(...)");
                                num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG1111111, context5, strOptString11111111111111118, data).E();
                                if (num != null) {
                                    color = num.intValue();
                                } else {
                                    color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                                }
                            } else {
                                color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                            }
                            if (jSONObjectOptJSONObject17 != null) {
                                com.oplus.systemui.plugins.shared.data.protocol.a aVarG1111112 = g();
                                String strOptString11111111111111119 = jSONObjectOptJSONObject17.optString("bgLight");
                                Intrinsics.checkNotNullExpressionValue(strOptString11111111111111119, "optString(...)");
                                str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG1111112, context5, strOptString11111111111111119, data).E();
                                if (str27 != null) {
                                    str17 = str27;
                                }
                            }
                            return new m(interfaceC0856lG1111116, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                        }
                        str26 = str22;
                        eVar6 = null;
                        InterfaceC0206ge interfaceC0206ge111111113 = f.a;
                        context5 = context;
                        InterfaceC0856l interfaceC0856lG1111117 = f.g(context5, jSONObjectOptJSONObject17, data, str26);
                        if (jSONObjectOptJSONObject17 != null) {
                            com.oplus.systemui.plugins.shared.data.protocol.a aVarG1111113 = g();
                            String strOptString111111111111111110 = jSONObjectOptJSONObject17.optString("primaryColor");
                            Intrinsics.checkNotNullExpressionValue(strOptString111111111111111110, "optString(...)");
                            num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG1111113, context5, strOptString111111111111111110, data).E();
                            if (num != null) {
                                color = num.intValue();
                            } else {
                                color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                            }
                        } else {
                            color = context5.getResources().getColor(R.color.card_default_primary_color, null);
                        }
                        if (jSONObjectOptJSONObject17 != null) {
                            com.oplus.systemui.plugins.shared.data.protocol.a aVarG1111114 = g();
                            String strOptString111111111111111111 = jSONObjectOptJSONObject17.optString("bgLight");
                            Intrinsics.checkNotNullExpressionValue(strOptString111111111111111111, "optString(...)");
                            str27 = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG1111114, context5, strOptString111111111111111111, data).E();
                            if (str27 != null) {
                                str17 = str27;
                            }
                        }
                        return new m(interfaceC0856lG1111117, color, h(jSONObjectOptJSONObject17, data), jSONObject3, this, eVar, eVar4, eVar3, eVar5, eVar6, com.heytap.log.strategy.f.N(str17));
                    }
                    str7 = str6;
                    break;
                    break;
                default:
                    str7 = str6;
                    break;
            }
        } else {
            str7 = str6;
        }
        int i11112 = CustomUIParseException.b;
        if (cardData != null) {
            strOptString3 = cardData.optString(str7);
        } else {
            strOptString3 = null;
        }
        throw com.heytap.log.core.bean.b.E("parseCard", "unknown primaryData layout type", "section=info, type=" + strOptString3);
    }

    @Override // com.oplus.systemui.plugins.shared.data.parse.v
    public final com.oplus.systemui.plugins.shared.data.model.c e(StatusBarNotification data, LinkedHashMap dataRepo) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dataRepo, "dataRepo");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0091  */
    @Override // com.oplus.systemui.plugins.shared.data.parse.v
    public final com.oplus.systemui.plugins.shared.data.model.c f(StatusBarNotification statusBarNotification, LinkedHashMap dataRepo) {
        int color;
        com.oplus.systemui.plugins.shared.data.model.e eVar;
        L lE;
        StatusBarNotification data = statusBarNotification;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dataRepo, "dataRepo");
        String string = data.getNotification().extras.getString("oplus.livealert.card");
        if (string == null) {
            int i = CustomUIParseException.b;
            throw com.heytap.log.core.bean.b.D("miniCardTemplateData", "card", "extras key=oplus.livealert.card is null, pkg=" + data.getPackageName());
        }
        JSONObject jSONObject = new JSONObject(string);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("attr");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("criticalData");
        JSONObject cardData = jSONObject.optJSONObject("primaryData");
        if (cardData == null) {
            int i2 = CustomUIParseException.b;
            throw com.heytap.log.core.bean.b.D("miniCardTemplateData", "primaryData", "pkg=" + data.getPackageName());
        }
        if (jSONObjectOptJSONObject2 != null && !Intrinsics.areEqual(jSONObjectOptJSONObject2.optString(UTraceSQLiteHelperKt.COL_TYPE), "t_sym_action")) {
            int i3 = CustomUIParseException.b;
            throw com.heytap.log.core.bean.b.E("miniCardTemplateData", "unsupported criticalData type, only t_sym_action is supported", "actual=" + jSONObjectOptJSONObject2.optString(UTraceSQLiteHelperKt.COL_TYPE));
        }
        Context context = this.b;
        Context context2 = this.a;
        j jVar = new j(context2, context);
        if (jSONObjectOptJSONObject != null) {
            com.oplus.systemui.plugins.shared.data.protocol.a aVarG = g();
            String strOptString = jSONObjectOptJSONObject.optString("primaryColor");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            Integer num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG, context2, strOptString, data).E();
            if (num != null) {
                color = num.intValue();
            } else {
                color = context2.getResources().getColor(R.color.card_default_primary_color, null);
            }
        } else {
            color = context2.getResources().getColor(R.color.card_default_primary_color, null);
        }
        if (jSONObjectOptJSONObject2 != null) {
            eVar = jVar.m(jSONObjectOptJSONObject2, data, LiveAreaType.g, dataRepo);
        } else {
            LiveAreaType areaType = LiveAreaType.g;
            Intrinsics.checkNotNullParameter(cardData, "cardData");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(areaType, "areaType");
            JSONObject jSONObjectOptJSONObject3 = cardData.optJSONObject("attr");
            String strOptString2 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("gravity") : null;
            JSONObject jSONObjectOptJSONObject4 = cardData.optJSONObject("icon");
            JSONObject jSONObjectOptJSONObject5 = cardData.optJSONObject("title");
            JSONObject jSONObjectOptJSONObject6 = cardData.optJSONObject("subTitle");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            o oVar = jVar.f;
            if (jSONObjectOptJSONObject5 != null) {
                com.oplus.systemui.plugins.shared.template.component.model.r rVarB = jVar.b(jSONObjectOptJSONObject5, data, areaType, oVar.k, 0);
                InterfaceC0206ge interfaceC0206ge = f.a;
                linkedHashMap.put("content", f.b(rVarB, oVar.k));
            }
            if (jSONObjectOptJSONObject6 != null) {
                data = statusBarNotification;
                com.oplus.systemui.plugins.shared.template.component.model.r rVarB2 = jVar.b(jSONObjectOptJSONObject6, data, areaType, oVar.m, 0);
                InterfaceC0206ge interfaceC0206ge2 = f.a;
                linkedHashMap.put("subContent", f.b(rVarB2, oVar.m));
            } else {
                data = statusBarNotification;
            }
            if (jSONObjectOptJSONObject4 != null && (lE = jVar.e(jSONObjectOptJSONObject4, data, null, areaType)) != null) {
                linkedHashMap.put("image", lE);
            }
            InterfaceC0206ge interfaceC0206ge3 = f.a;
            eVar = new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString2, LayoutAlign.b), LACardSectionStyle.i, linkedHashMap, null, null, 24);
        }
        return new m(color, h(jSONObjectOptJSONObject, data), eVar);
    }

    public final com.oplus.systemui.plugins.shared.data.protocol.a g() {
        return (com.oplus.systemui.plugins.shared.data.protocol.a) this.c.getValue();
    }

    public final Pair h(JSONObject jSONObject, StatusBarNotification statusBarNotification) {
        PendingIntent pendingIntent;
        Intent intent = null;
        if (jSONObject == null) {
            return null;
        }
        com.oplus.systemui.plugins.shared.data.protocol.a aVarG = g();
        String strOptString = jSONObject.optString("intent");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        Object objE = com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG, this.a, strOptString, statusBarNotification).E();
        if (objE instanceof Intent) {
            intent = (Intent) objE;
            pendingIntent = null;
        } else {
            pendingIntent = objE instanceof PendingIntent ? (PendingIntent) objE : null;
        }
        return new Pair(intent, pendingIntent);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0055  */
    /* JADX WARN: Code duplicated, block: B:8:0x002d  */
    public final l i(Pair pair, StatusBarNotification statusBarNotification, LinkedHashMap linkedHashMap, JSONObject jSONObject) {
        int color;
        String str;
        InterfaceC0206ge interfaceC0206ge = f.a;
        Context context = this.a;
        InterfaceC0856l interfaceC0856lG = f.g(context, jSONObject, statusBarNotification, "background");
        if (jSONObject != null) {
            com.oplus.systemui.plugins.shared.data.protocol.a aVarG = g();
            String strOptString = jSONObject.optString("primaryColor");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            Integer num = (Integer) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG, context, strOptString, statusBarNotification).E();
            if (num != null) {
                color = num.intValue();
            } else {
                color = context.getResources().getColor(R.color.card_default_primary_color, null);
            }
        } else {
            color = context.getResources().getColor(R.color.card_default_primary_color, null);
        }
        int i = color;
        if (jSONObject != null) {
            com.oplus.systemui.plugins.shared.data.protocol.a aVarG2 = g();
            String strOptString2 = jSONObject.optString("bgLight");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            str = (String) com.oplus.systemui.plugins.shared.data.protocol.a.a(aVarG2, context, strOptString2, statusBarNotification).E();
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        return new l(interfaceC0856lG, i, h(jSONObject, statusBarNotification), linkedHashMap, pair, com.heytap.log.strategy.f.N(str));
    }
}
