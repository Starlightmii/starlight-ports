package com.oplus.systemui.plugins.shared.data.parse;

import android.graphics.Bitmap;
import android.service.notification.StatusBarNotification;
import com.oplus.systemui.plugins.shared.data.model.LACapsuleSectionStyle;
import com.oplus.systemui.plugins.shared.template.component.model.G;
import com.oplus.systemui.plugins.shared.template.component.model.L;
import java.util.LinkedHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class i extends h {
    public static com.oplus.systemui.plugins.shared.data.model.d k(i iVar, JSONObject jSONObject, StatusBarNotification statusBarNotification, LinkedHashMap linkedHashMap) {
        i iVar2;
        StatusBarNotification statusBarNotification2;
        Bitmap bitmap;
        LiveAreaType liveAreaType = LiveAreaType.b;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("firstContent");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("firstTitle");
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("firstIcon");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (jSONObjectOptJSONObject3 != null) {
            L lE = iVar.e(jSONObjectOptJSONObject3, statusBarNotification, null, liveAreaType);
            if (lE != null) {
                linkedHashMap2.put("pic", lE);
                G g = lE instanceof G ? (G) lE : null;
                if (g != null && (bitmap = g.a) != null) {
                    linkedHashMap.put("oplus.smallIcon", bitmap);
                }
            }
        }
        o oVar = iVar.f;
        if (jSONObjectOptJSONObject2 != null) {
            iVar2 = iVar;
            statusBarNotification2 = statusBarNotification;
            linkedHashMap2.put("title", iVar2.b(jSONObjectOptJSONObject2, statusBarNotification2, liveAreaType, oVar.h, 0));
        } else {
            iVar2 = iVar;
            statusBarNotification2 = statusBarNotification;
        }
        if (jSONObjectOptJSONObject != null) {
            linkedHashMap2.put("content", iVar2.b(jSONObjectOptJSONObject, statusBarNotification2, liveAreaType, oVar.i, 0));
        }
        return new com.oplus.systemui.plugins.shared.data.model.d(LACapsuleSectionStyle.c, linkedHashMap2);
    }
}
