package com.oplus.otaui.web.js;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.heytap.mcssdk.mode.Message;
import com.heytap.msp.okipc.Constants;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import n8.l;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class JSCommandMethod {
    private static final String TAG = "JSCommandMethod";
    private static JSONObject sClientContext;
    private static JSONObject sHeaderJson;

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void agreeAccountInfo(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r0 = dVar.f13072e;
        if (r0 != 0) {
            r0.a0();
            b.a(bVar, true, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void applySuccess(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r0 = dVar.f13072e;
        if (r0 != 0) {
            r0.G();
            b.a(bVar, true, null);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void downloadOrInstall(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r1 = dVar.f13072e;
        String strOptString = jSONObject.optString("page");
        if (r1 != 0) {
            r1.m(strOptString, "upgradeInviteDownloadOrInstallButton");
            r1.A();
            b.a(bVar, true, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void enCodeAES(sd.d dVar, JSONObject jSONObject, b bVar) {
        if (jSONObject == null) {
            b.a(bVar, false, null);
            return;
        }
        ?? r0 = dVar.f13072e;
        if (r0 != 0) {
            b.a(bVar, true, r0.L(jSONObject));
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void exitFullScreen(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r0 = dVar.f13072e;
        if (r0 != 0) {
            r0.j();
            b.a(bVar, true, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void feedbackRecruitInfo(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r0 = dVar.f13072e;
        if (r0 != 0) {
            r0.E(jSONObject);
            b.a(bVar, true, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void getDecryptJsonFromString(sd.d dVar, JSONObject jSONObject, b bVar) {
        if (jSONObject == null) {
            b.a(bVar, false, null);
            return;
        }
        ?? r0 = dVar.f13072e;
        if (r0 != 0) {
            b.a(bVar, true, r0.g(jSONObject));
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void getDeviceInfo(sd.d dVar, JSONObject jSONObject, final b bVar) {
        final ?? r1 = dVar.f13072e;
        if (r1 != 0) {
            new Thread(new Runnable() { // from class: com.oplus.otaui.web.js.JSCommandMethod.1
                @Override // java.lang.Runnable
                public void run() {
                    b.a(bVar, true, r1.u());
                }
            }).start();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void getEncryptJsonObject(sd.d dVar, JSONObject jSONObject, b bVar) {
        if (jSONObject == null) {
            b.a(bVar, false, null);
            return;
        }
        ?? r0 = dVar.f13072e;
        if (r0 != 0) {
            b.a(bVar, true, r0.K(jSONObject));
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void getNetStatus(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r0 = dVar.f13072e;
        if (r0 != 0) {
            b.a(bVar, true, r0.s());
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void getOtaInfo(sd.d dVar, JSONObject jSONObject, final b bVar) {
        final ?? r1 = dVar.f13072e;
        if (r1 != 0) {
            new Thread(new Runnable() { // from class: com.oplus.otaui.web.js.JSCommandMethod.2
                @Override // java.lang.Runnable
                public void run() {
                    b.a(bVar, true, r1.a());
                }
            }).start();
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void getStatusBarHeight(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r6 = dVar.f13072e;
        if (r6 != 0) {
            new Thread(new c(r6, bVar, 0)).start();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void getUpdateFlag(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r0 = dVar.f13072e;
        if (r0 != 0) {
            if (r0.B()) {
                b.a(bVar, true, null);
            } else {
                b.a(bVar, false, null);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void getUpgradeInviteH5Message(sd.d dVar, JSONObject jSONObject, final b bVar) {
        final ?? r1 = dVar.f13072e;
        if (r1 != 0) {
            new Thread(new Runnable() { // from class: com.oplus.otaui.web.js.JSCommandMethod.3
                @Override // java.lang.Runnable
                public void run() {
                    b.a(bVar, true, r1.z());
                }
            }).start();
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void getVersionCode(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r6 = dVar.f13072e;
        if (r6 != 0) {
            new Thread(new c(r6, bVar, 2)).start();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void hasAvailableNet(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r0 = dVar.f13072e;
        if (r0 != 0) {
            if (r0.d()) {
                b.a(bVar, true, null);
            } else {
                b.a(bVar, false, null);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void hideNavBar(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r0 = dVar.f13072e;
        if (r0 != 0) {
            r0.S();
            b.a(bVar, true, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void isCurrentAccountAuthorizationed(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r0 = dVar.f13072e;
        if (r0 != 0) {
            b.a(bVar, true, r0.N());
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void isLoginOPAccount(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r0 = dVar.f13072e;
        if (r0 != 0) {
            b.a(bVar, true, r0.C());
        }
    }

    public static void isPackageInstalled(sd.d dVar, JSONObject jSONObject, b bVar) {
        Object obj = dVar.f13072e;
        if (obj != null) {
            new Thread(new bf.b(obj, dVar, jSONObject, bVar, 5)).start();
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void isSupportFeedbackActivity(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r6 = dVar.f13072e;
        if (r6 != 0) {
            new Thread(new c(r6, bVar, 1)).start();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void jumpToActivityByIntent(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r0 = dVar.f13072e;
        if (r0 != 0) {
            r0.x(jSONObject);
            b.a(bVar, true, null);
        }
    }

    public static void jumpToActivityByUri(sd.d dVar, JSONObject jSONObject, b bVar) {
        if (dVar.f13072e != null) {
            Context context = dVar.f13070a.getContext();
            if (jSONObject == null) {
                l.c("NativeUICommandInterface", "jsonObject is null");
            } else {
                String strOptString = jSONObject.optString(Constants.URI, "");
                if (TextUtils.isEmpty(strOptString)) {
                    l.c("NativeUICommandInterface", "uri is empty");
                } else {
                    boolean zOptBoolean = jSONObject.optBoolean("needDialog", false);
                    dc.a.q("jumpToActivityByUri, needDialog :", "NativeUICommandInterface", zOptBoolean);
                    if (zOptBoolean) {
                        qd.f.d().m(jSONObject, context);
                    } else {
                        n8.g.J1(context, strOptString);
                    }
                }
            }
            b.a(bVar, true, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void jumpToFeedbackActivity(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r0 = dVar.f13072e;
        if (r0 != 0) {
            r0.f();
            b.a(bVar, true, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void jumpToInteract(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r0 = dVar.f13072e;
        if (r0 != 0) {
            r0.p(jSONObject);
            b.a(bVar, true, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void jumpToMainUI(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r0 = dVar.f13072e;
        if (r0 != 0) {
            r0.c();
            b.a(bVar, true, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void jumpToPkg(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r0 = dVar.f13072e;
        if (r0 != 0) {
            r0.J(jSONObject);
            b.a(bVar, true, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void jumpToPrivacyPolicy(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r0 = dVar.f13072e;
        if (r0 != 0) {
            r0.D();
            b.a(bVar, true, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void jumpToUserAgreement(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r0 = dVar.f13072e;
        if (r0 != 0) {
            r0.X();
            b.a(bVar, true, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getStatusBarHeight$2(d dVar, b bVar) {
        b.a(bVar, true, dVar.O());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getVersionCode$3(d dVar, b bVar) {
        b.a(bVar, true, dVar.getVersionCode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$isPackageInstalled$0(d dVar, sd.d dVar2, JSONObject jSONObject, b bVar) {
        Context context = dVar2.f13070a.getContext();
        dVar.getClass();
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject != null) {
            try {
                jSONObject2.put("isInstalled", n8.g.v1(context, jSONObject.optString("packageName"), jSONObject.optString("packageVersionCode")));
            } catch (JSONException e3) {
                l.c("NativeUICommandInterface", e3.getMessage());
            }
        }
        b.a(bVar, true, jSONObject2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$isSupportFeedbackActivity$1(d dVar, b bVar) {
        b.a(bVar, true, dVar.M());
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void loadAgreementUrl(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r6 = dVar.f13072e;
        if (r6 != 0) {
            l.c(TAG, "loadAgreement : " + jSONObject);
            r6.T(jSONObject.optString("agreementUrl"));
            b.a(bVar, true, null);
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void loadGroupUrl(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r6 = dVar.f13072e;
        if (r6 != 0) {
            l.c(TAG, "loadGroup : " + jSONObject);
            b.a(bVar, true, r6.R(jSONObject));
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void loadThirdPartyUrl(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r6 = dVar.f13072e;
        if (r6 != 0) {
            l.c(TAG, "loadThirdParty : " + jSONObject);
            r6.b0(jSONObject.optString("url"));
            b.a(bVar, true, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void logoutOPAccount(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r0 = dVar.f13072e;
        if (r0 != 0) {
            r0.r();
            b.a(bVar, true, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void notifyOTARecruitState(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r0 = dVar.f13072e;
        if (r0 != 0) {
            r0.H(jSONObject);
            b.a(bVar, true, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void onClickButtonFromH5(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r0 = dVar.f13072e;
        if (r0 != 0) {
            r0.l(jSONObject);
            b.a(bVar, true, null);
        }
    }

    public static void refresh(WebView webView, JSONObject jSONObject, b bVar) {
        webView.reload();
        b.a(bVar, true, null);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void requestAccountAuthorization(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r0 = dVar.f13072e;
        if (r0 != 0) {
            r0.i();
            b.a(bVar, true, null);
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void setClientTitle(sd.d dVar, JSONObject jSONObject, b bVar) {
        if (jSONObject.isNull(Message.TITLE)) {
            b.a(bVar, false, null);
            return;
        }
        ?? r6 = dVar.f13072e;
        if (r6 != 0) {
            r6.t(jSONObject.optString(Message.TITLE));
            b.a(bVar, true, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void setFullScreen(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r0 = dVar.f13072e;
        if (r0 != 0) {
            r0.V();
            b.a(bVar, true, null);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void setNotifyState(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r1 = dVar.f13072e;
        if (r1 != 0) {
            r1.e(jSONObject.optInt("state"));
            b.a(bVar, true, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void setVersionDetailState(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r0 = dVar.f13072e;
        if (r0 != 0) {
            r0.n(jSONObject);
            b.a(bVar, true, null);
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void showBottomDialog(sd.d dVar, JSONObject jSONObject, b bVar) {
        if (jSONObject == null) {
            b.a(bVar, false, null);
            return;
        }
        ?? r6 = dVar.f13072e;
        if (r6 != 0) {
            r6.Z(jSONObject.optString(Message.TITLE), jSONObject.optString("content"), jSONObject.optString("confirmText"));
            b.a(bVar, true, null);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void showLater(sd.d dVar, JSONObject jSONObject, b bVar) {
        String strOptString = jSONObject.optString("page");
        ?? r1 = dVar.f13072e;
        if (r1 != 0) {
            r1.m(strOptString, "upgradeInviteShowLaterButton");
            r1.W();
            b.a(bVar, true, null);
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void showLoading(sd.d dVar, JSONObject jSONObject, b bVar) {
        if (jSONObject.isNull("show")) {
            b.a(bVar, false, null);
            return;
        }
        ?? r6 = dVar.f13072e;
        if (r6 != 0) {
            l.c(TAG, "json data : " + jSONObject);
            boolean zOptBoolean = jSONObject.optBoolean("show");
            boolean zOptBoolean2 = jSONObject.optBoolean("error");
            jSONObject.optInt(Fields.HEIGHT_FIELD);
            r6.h(zOptBoolean);
            if (!zOptBoolean) {
                r6.F();
                if (zOptBoolean2) {
                    r6.P();
                } else {
                    r6.U();
                }
            }
            b.a(bVar, true, null);
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void showMiddleDialog(sd.d dVar, JSONObject jSONObject, b bVar) {
        if (jSONObject == null) {
            b.a(bVar, false, null);
            return;
        }
        ?? r6 = dVar.f13072e;
        if (r6 != 0) {
            r6.o(jSONObject.optString(Message.TITLE), jSONObject.optString("content"), jSONObject.optString("confirmText"));
            b.a(bVar, true, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void showNavBar(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r0 = dVar.f13072e;
        if (r0 != 0) {
            r0.d0();
            b.a(bVar, true, null);
        }
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void showToast(sd.d dVar, JSONObject jSONObject, b bVar) {
        if (jSONObject.isNull("msg")) {
            b.a(bVar, false, null);
            return;
        }
        ?? r6 = dVar.f13072e;
        if (r6 != 0) {
            if (jSONObject.optString(Message.TYPE).equals("toast")) {
                r6.c0(jSONObject.optString("msg"));
                b.a(bVar, true, null);
                return;
            }
            if (jSONObject.optString(Message.TYPE).equals("setTit")) {
                r6.t(jSONObject.optString("msg"));
                b.a(bVar, true, null);
                return;
            }
            if (jSONObject.optString(Message.TYPE).equals("applyTarget")) {
                r6.q(jSONObject.optString("msg"));
                b.a(bVar, true, null);
            } else if (jSONObject.optString(Message.TYPE).equals("applyCancel")) {
                r6.q("");
                b.a(bVar, true, null);
            } else if (jSONObject.optString(Message.TYPE).equals("showlog")) {
                r6.Y(jSONObject.optString("msg"));
                b.a(bVar, true, null);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void showWebToast(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r6 = dVar.f13072e;
        if (r6 == 0 || jSONObject == null) {
            return;
        }
        l.c(TAG, "json data : " + jSONObject);
        String strOptString = jSONObject.optString("toast");
        int iOptInt = jSONObject.optInt("time");
        if (TextUtils.isEmpty(strOptString) || iOptInt <= 0) {
            b.a(bVar, false, null);
        } else {
            r6.k(iOptInt, strOptString);
            b.a(bVar, true, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void triggerRecruitCheck(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r0 = dVar.f13072e;
        if (r0 != 0) {
            r0.I(jSONObject);
            b.a(bVar, true, null);
        }
    }

    public static void updateButton(sd.d dVar, JSONObject jSONObject, b bVar) {
        if (dVar.f13072e != null) {
            b.a(bVar, true, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    public static void updateRecruitInfo(sd.d dVar, JSONObject jSONObject, b bVar) {
        ?? r0 = dVar.f13072e;
        if (r0 != 0) {
            r0.w();
            b.a(bVar, true, null);
        }
    }

    public static void showToast(WebView webView, JSONObject jSONObject, b bVar) {
        if (jSONObject != null) {
            TextUtils.isEmpty(jSONObject.optString(Message.MESSAGE));
        }
    }
}
