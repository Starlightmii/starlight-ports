package i3;

import android.app.Activity;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import com.customer.feedback.sdk.activity.FeedbackActivity;
import com.oplus.otaui.activity.UpgradeInviteActivity;
import n8.l;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements ValueCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f9746b;

    public /* synthetic */ b(Activity activity, int i9) {
        this.f9745a = i9;
        this.f9746b = activity;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        Activity activity = this.f9746b;
        switch (this.f9745a) {
            case 0:
                FeedbackActivity.feedbackq.feedbacka((FeedbackActivity) activity, (String) obj);
                break;
            default:
                String strReplace = (String) obj;
                int i9 = UpgradeInviteActivity.T;
                UpgradeInviteActivity upgradeInviteActivity = (UpgradeInviteActivity) activity;
                upgradeInviteActivity.getClass();
                try {
                    if (!TextUtils.isEmpty(strReplace)) {
                        l.c("UpgradeInviteActivity", "call onBeforeCloseH5 value = " + strReplace);
                        strReplace = strReplace.replace("\\", "");
                        int iIndexOf = strReplace.indexOf("{");
                        int iLastIndexOf = strReplace.lastIndexOf("}");
                        if (iIndexOf < 0 || iLastIndexOf < 0) {
                            upgradeInviteActivity.Q = strReplace;
                        } else {
                            strReplace = strReplace.substring(iIndexOf, iLastIndexOf + 1);
                            l.c("UpgradeInviteActivity", "value = " + strReplace);
                            upgradeInviteActivity.Q = new JSONObject(strReplace).optString("page");
                        }
                    }
                } catch (StringIndexOutOfBoundsException | JSONException e3) {
                    upgradeInviteActivity.Q = strReplace;
                    dc.a.o(e3, new StringBuilder("getH5Page JSONException : "), "UpgradeInviteActivity");
                    return;
                }
                break;
        }
    }
}
