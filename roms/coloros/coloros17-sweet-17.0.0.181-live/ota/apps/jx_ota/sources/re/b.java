package re;

import android.content.Context;
import android.os.Build;
import com.customer.feedback.sdk.model.RequestData;
import com.platform.account.net.utils.d;
import com.platform.usercenter.network.header.UCHeaderHelperV2;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends JSONObject {
    public static HashMap a(Context context) {
        HashMap map = new HashMap();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("ht", com.platform.account.net.utils.b.j(context));
            jSONObject.put("wd", com.platform.account.net.utils.b.k(context));
            jSONObject.put(RequestData.TYPE_BRAND, Build.BRAND);
            jSONObject.put("hardwareType", d.d(context));
            jSONObject.put("nfc", context.getPackageManager().hasSystemFeature("android.hardware.nfc"));
            boolean z10 = true;
            if (!context.getPackageManager().hasSystemFeature("oplus.feature.largescreen") && !com.platform.account.net.utils.b.p("oplus.hardware.type.tablet") && !com.platform.account.net.utils.b.p("oplus.hardware.type.fold")) {
                z10 = false;
            }
            jSONObject.put("lsd", z10);
            map.put(UCHeaderHelperV2.HeaderXDevice.X_DEVICE, URLEncoder.encode(jSONObject.toString(), UCHeaderHelperV2.UTF_8));
        } catch (UnsupportedEncodingException | JSONException e3) {
            ne.a.a("UCHeaderHelperV2", e3.toString());
        }
        return map;
    }
}
