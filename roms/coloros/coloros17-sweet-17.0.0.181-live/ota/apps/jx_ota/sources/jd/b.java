package jd;

import android.os.AsyncTask;
import android.os.Message;
import android.text.TextUtils;
import com.oplus.otaui.activity.AgreementActivity;
import com.oplus.otaui.activity.BaseActivity;
import com.oplus.otaui.activity.DescriptionActivity;
import com.oplus.otaui.activity.EntryActivity;
import com.oplus.otaui.enterprise.ui.EnterpriseDownloadActivity;
import com.oplus.util.OplusNetworkUtil;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10453b;
    public final /* synthetic */ BaseActivity c;

    public /* synthetic */ b(BaseActivity baseActivity, Object obj, int i9) {
        this.f10452a = i9;
        this.c = baseActivity;
        this.f10453b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ba  */
    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) throws Throwable {
        HttpURLConnection httpURLConnection;
        Exception e3;
        Object obj = this.f10453b;
        BaseActivity baseActivity = this.c;
        switch (this.f10452a) {
            case 0:
                return Integer.valueOf(n8.i.a((AgreementActivity) obj));
            case 1:
                return Integer.valueOf(n8.i.a((DescriptionActivity) obj));
            case 2:
                return Integer.valueOf(n8.i.a(((EntryActivity) baseActivity).I));
            default:
                String str = n8.g.f11863a;
                String strP = androidx.view.e.p(new StringBuilder(), hd.b.f9625a, "/health/check");
                dc.a.p("The link:", strP, "EnterpriseDownloadActivity");
                EnterpriseDownloadActivity enterpriseDownloadActivity = (EnterpriseDownloadActivity) baseActivity;
                EnterpriseDownloadActivity enterpriseDownloadActivity2 = enterpriseDownloadActivity.G;
                boolean z10 = false;
                if (!TextUtils.isEmpty(strP)) {
                    if (n8.i.c(enterpriseDownloadActivity2)) {
                        HttpURLConnection httpURLConnection2 = null;
                        try {
                            httpURLConnection = (HttpURLConnection) new URL(strP).openConnection();
                            try {
                                try {
                                    httpURLConnection.setRequestMethod("HEAD");
                                    httpURLConnection.setConnectTimeout(5000);
                                    httpURLConnection.setReadTimeout(5000);
                                    httpURLConnection.setUseCaches(false);
                                    int responseCode = httpURLConnection.getResponseCode();
                                    boolean z11 = responseCode >= 200 && responseCode < 400;
                                    n8.l.c("CommonUtil", "isNetworkOKByURI responseCode = " + responseCode + ", reachable = " + z11);
                                    httpURLConnection.disconnect();
                                    z10 = z11;
                                } catch (Exception e10) {
                                    e3 = e10;
                                    n8.l.c("CommonUtil", "isNetworkOKByURI failed: " + e3);
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                    if (z10) {
                                        return -1;
                                    }
                                    return Integer.valueOf(OplusNetworkUtil.getErrorString(enterpriseDownloadActivity.G, strP));
                                }
                            } catch (Throwable th) {
                                th = th;
                                httpURLConnection2 = httpURLConnection;
                                if (httpURLConnection2 != null) {
                                    httpURLConnection2.disconnect();
                                }
                                throw th;
                            }
                        } catch (Exception e11) {
                            httpURLConnection = null;
                            e3 = e11;
                        } catch (Throwable th2) {
                            th = th2;
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                            throw th;
                        }
                    } else {
                        n8.l.c("CommonUtil", "isNetworkOKByURI: no active network");
                    }
                }
                if (z10) {
                    return -1;
                }
                return Integer.valueOf(OplusNetworkUtil.getErrorString(enterpriseDownloadActivity.G, strP));
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        BaseActivity baseActivity = this.c;
        Object obj2 = this.f10453b;
        switch (this.f10452a) {
            case 0:
                Integer num = (Integer) obj;
                super.onPostExecute(num);
                int iIntValue = num.intValue();
                AgreementActivity agreementActivity = (AgreementActivity) baseActivity;
                if (iIntValue == -1) {
                    n8.l.c("AgreementActivity", "NETWORK_CONNECT_OK_STR");
                    String str = agreementActivity.N;
                    agreementActivity.J.loadUrl(str);
                    n8.l.c("AgreementActivity", "load link: " + str);
                    break;
                } else if (iIntValue == 2) {
                    n8.l.c("AgreementActivity", "WLAN_NEED_LOGIN_STR");
                    int i9 = AgreementActivity.P;
                    agreementActivity.r0();
                    break;
                } else if (iIntValue == 3) {
                    n8.l.c("AgreementActivity", "NETWORK_CONNECT_NOT_OK_STR");
                    int i10 = AgreementActivity.P;
                    agreementActivity.r0();
                    break;
                }
                break;
            case 1:
                Integer num2 = (Integer) obj;
                super.onPostExecute(num2);
                int iIntValue2 = num2.intValue();
                DescriptionActivity descriptionActivity = (DescriptionActivity) baseActivity;
                if (iIntValue2 == -1) {
                    n8.l.c("DescriptionActivity", "NETWORK_CONNECT_OK_STR");
                    String str2 = descriptionActivity.O;
                    descriptionActivity.K.loadUrl(str2);
                    n8.l.c("DescriptionActivity", "load link: " + str2);
                    break;
                } else if (iIntValue2 == 2) {
                    n8.l.c("DescriptionActivity", "WLAN_NEED_LOGIN_STR");
                    int i11 = DescriptionActivity.U;
                    descriptionActivity.s0();
                    break;
                } else if (iIntValue2 == 3) {
                    n8.l.c("DescriptionActivity", "NETWORK_CONNECT_NOT_OK_STR");
                    int i12 = DescriptionActivity.U;
                    descriptionActivity.s0();
                    break;
                }
                break;
            case 2:
                Integer num3 = (Integer) obj;
                n8.l.c("EntryActivity", "the networkState: " + num3);
                androidx.appcompat.app.f fVar = (androidx.appcompat.app.f) obj2;
                Message messageObtainMessage = fVar.obtainMessage(num3.intValue());
                if (3 == num3.intValue() || 2 == num3.intValue()) {
                    fVar.sendMessageDelayed(messageObtainMessage, 500L);
                } else {
                    fVar.sendMessage(messageObtainMessage);
                }
                break;
            default:
                Integer num4 = (Integer) obj;
                n8.l.c("EnterpriseDownloadActivity", "the networkState: " + num4);
                androidx.appcompat.app.f fVar2 = (androidx.appcompat.app.f) obj2;
                fVar2.sendMessage(fVar2.obtainMessage(num4.intValue()));
                break;
        }
    }
}
