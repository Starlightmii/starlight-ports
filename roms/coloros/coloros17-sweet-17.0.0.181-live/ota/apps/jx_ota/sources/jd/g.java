package jd;

import com.customer.feedback.sdk.model.RequestData;
import com.oplus.otaui.activity.AppointmentActivity;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcAccountToken;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements AcCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppointmentActivity f10469a;

    public g(AppointmentActivity appointmentActivity) {
        this.f10469a = appointmentActivity;
    }

    @Override // com.platform.usercenter.account.ams.apis.AcCallback
    public final void call(Object obj) {
        AcApiResponse acApiResponse = (AcApiResponse) obj;
        AcAccountToken acAccountToken = (AcAccountToken) acApiResponse.getData();
        boolean zIsSuccess = acApiResponse.isSuccess();
        AppointmentActivity appointmentActivity = this.f10469a;
        if (!zIsSuccess || acAccountToken == null) {
            int code = acApiResponse.getCode();
            n8.l.c("AppointmentActivity", "AcOauthApiResponse failed code=" + code + " msg=" + acApiResponse.getMsg());
            int i9 = AppointmentActivity.m0;
            appointmentActivity.x0(-1, code, "");
            return;
        }
        try {
            String accessToken = acAccountToken.getAccessToken();
            String deviceId = acAccountToken.getDeviceId();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("accessToken", accessToken);
            jSONObject.put("deviceId", deviceId);
            jSONObject.put(RequestData.TYPE_BRAND, acAccountToken.getBrand());
            jSONObject.put("country", acAccountToken.getCountry());
            jSONObject.put("idc", acAccountToken.getIdc());
            HashMap map = new HashMap();
            map.put(accessToken, "********");
            n8.l.h("AppointmentActivity", "requestBody: " + jSONObject, map);
            appointmentActivity.f8208i0.startQueryAccountInfo(jSONObject.toString());
        } catch (Exception e3) {
            n8.l.c("AppointmentActivity", "requestAccountAuthorization RemoteException : " + e3);
        }
    }
}
