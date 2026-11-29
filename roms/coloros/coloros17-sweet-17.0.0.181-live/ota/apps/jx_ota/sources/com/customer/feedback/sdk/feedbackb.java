package com.customer.feedback.sdk;

import android.content.Context;
import com.customer.feedback.sdk.model.RequestData;
import com.customer.feedback.sdk.provider.UrlProvider;
import com.customer.feedback.sdk.util.HeaderInfoHelper;
import com.customer.feedback.sdk.util.LogUtil;
import com.heytap.msp.v2.result.BaseAppError;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.platform.usercenter.network.header.HeaderConstant;
import hg.k;
import java.io.DataOutputStream;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONException;
import org.json.JSONObject;
import p000if.g;

/* JADX INFO: loaded from: classes.dex */
public final class feedbackb implements Runnable {
    public final /* synthetic */ Context feedbacka;
    public final /* synthetic */ feedbacka.feedbackb feedbackb;

    public feedbackb(Context context, feedbacka.feedbackb feedbackbVar) {
        this.feedbacka = context;
        this.feedbackb = feedbackbVar;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x016c  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        HttpsURLConnection httpsURLConnection;
        String strM;
        Integer numValueOf;
        Context applicationContext = this.feedbacka.getApplicationContext();
        HttpsURLConnection httpsURLConnection2 = null;
        String message = null;
        try {
            httpsURLConnection = (HttpsURLConnection) new URL(UrlProvider.getUnreadCountUrl()).openConnection();
            try {
                try {
                    httpsURLConnection.setConnectTimeout(30000);
                    httpsURLConnection.setReadTimeout(30000);
                    httpsURLConnection.setDoOutput(true);
                    httpsURLConnection.setRequestMethod("POST");
                    httpsURLConnection.addRequestProperty("Content-type", HeaderConstant.HEAD_V_APPLICATION_JSON);
                    Map<String, String> header = HeaderInfoHelper.getHeader(applicationContext, true);
                    if (header != null) {
                        for (String str : header.keySet()) {
                            String strEncode = header.get(str);
                            if (str.equals("FB-PC") || str.equals("FB-VAID") || str.equals("FB-REGION")) {
                                strEncode = URLEncoder.encode(k.l(applicationContext, header.get(str)), "UTF-8");
                            }
                            if (!str.equalsIgnoreCase("FB-IP")) {
                                httpsURLConnection.addRequestProperty(str, strEncode);
                            }
                        }
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put(RequestData.TYPE_OPEN_ID, header.get("FB-VAID"));
                            jSONObject.put(RequestData.TYPE_BRAND, header.get("FB-BRAND"));
                            jSONObject.put("model", header.get("FB-MODEL"));
                            jSONObject.put(RequestData.TYPE_OS, HeaderInfoHelper.getVersion());
                            g.a(jSONObject);
                        } catch (JSONException e3) {
                            LogUtil.e("feedbacke.feedbacke", "recordHeaderData: " + e3.getMessage());
                        }
                    }
                    DataOutputStream dataOutputStream = new DataOutputStream(httpsURLConnection.getOutputStream());
                    dataOutputStream.writeBytes("{}");
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    httpsURLConnection.connect();
                    strM = k.m(httpsURLConnection.getInputStream());
                    httpsURLConnection.disconnect();
                } catch (Exception e10) {
                    e = e10;
                    LogUtil.e("feedbacke.feedbacke", "SendAndWaitResponse IOException:" + e);
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                    }
                    strM = null;
                }
            } catch (Throwable th) {
                th = th;
                httpsURLConnection2 = httpsURLConnection;
                if (httpsURLConnection2 != null) {
                    httpsURLConnection2.disconnect();
                }
                throw th;
            }
        } catch (Exception e11) {
            e = e11;
            httpsURLConnection = null;
        } catch (Throwable th2) {
            th = th2;
            if (httpsURLConnection2 != null) {
                httpsURLConnection2.disconnect();
            }
            throw th;
        }
        boolean z10 = false;
        if (strM == null) {
            feedbacka.feedbackb feedbackbVar = this.feedbackb;
            if (feedbackbVar != null) {
                feedbackbVar.onResult(false, "network failure", 0);
                return;
            }
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(strM);
            z10 = jSONObject2.getBoolean(BaseAppError.CODE_SUCCESS_INFO);
            if (z10) {
                numValueOf = Integer.valueOf(jSONObject2.getInt(ClientDataEntity.COL_DATA));
            } else {
                numValueOf = 0;
                message = jSONObject2.getString("subMsg");
            }
        } catch (JSONException e12) {
            LogUtil.e("JsonParser", "exceptionInfo：", e12);
            message = e12.getMessage();
            numValueOf = Integer.valueOf(z10 ? 1 : 0);
        }
        feedbacka.feedbackb feedbackbVar2 = this.feedbackb;
        if (feedbackbVar2 != null) {
            feedbackbVar2.onResult(z10, message, numValueOf);
        }
    }
}
