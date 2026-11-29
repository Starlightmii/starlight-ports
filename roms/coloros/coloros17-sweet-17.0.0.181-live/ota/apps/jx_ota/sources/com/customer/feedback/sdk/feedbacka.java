package com.customer.feedback.sdk;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Base64;
import androidx.emoji2.text.k;
import com.allawn.cryptography.algorithm.AesUtil;
import com.customer.feedback.sdk.log.CustomerLogCallback;
import com.customer.feedback.sdk.provider.UrlProvider;
import com.customer.feedback.sdk.util.HeaderInfoHelper;
import com.customer.feedback.sdk.util.LogUtil;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.platform.usercenter.network.header.HeaderConstant;
import ff.d;
import gf.a;
import gf.b;
import i6.e;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.lang.ref.SoftReference;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.net.ssl.HttpsURLConnection;
import kotlin.reflect.w;
import org.json.JSONException;
import org.json.JSONObject;
import p000if.f;
import p000if.j;

/* JADX INFO: loaded from: classes.dex */
public final class feedbacka {
    public static volatile feedbacka feedbackl;
    public static Context feedbacku;
    public static CustomerLogCallback feedbackv;
    public final String feedbacka;
    public SoftReference<feedbackd> feedbackb;
    public SoftReference<feedbackc> feedbackc;
    public int feedbackd = 3;

    /* JADX INFO: renamed from: feedbacke, reason: collision with root package name */
    public int f4910feedbacke = 2;

    /* JADX INFO: renamed from: feedbackf, reason: collision with root package name */
    public static final CopyOnWriteArrayList f4906feedbackf = new CopyOnWriteArrayList();
    public static Context feedbackg = null;

    /* JADX INFO: renamed from: feedbackh, reason: collision with root package name */
    public static final String f4907feedbackh = "/Oplus/Feedback/FbLog/";
    public static String feedbacki = "";
    public static String feedbackj = "";
    public static int feedbackk = 2;
    public static String feedbackm = "";
    public static boolean feedbackn = true;
    public static boolean feedbacko = true;
    public static boolean feedbackp = false;
    public static int feedbackq = 0;
    public static String feedbackr = "";
    public static String feedbacks = "";
    public static String feedbackt = "";
    public static final float[] feedbackw = {0.0f, 0.0f, 0.0f};
    public static boolean feedbackx = false;
    public static boolean feedbacky = true;
    public static int feedbackz = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f4902a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f4903b = false;
    public static boolean c = false;
    public static String d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f4904e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HashMap f4905f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f4908g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static FeedbackHelper.RequestMadeCallback f4909h = null;

    /* JADX INFO: renamed from: com.customer.feedback.sdk.feedbacka$feedbacka, reason: collision with other inner class name */
    public class RunnableC0007feedbacka implements Runnable {
        public final /* synthetic */ Context feedbacka;

        public RunnableC0007feedbacka(Context context) {
            this.feedbacka = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            CopyOnWriteArrayList copyOnWriteArrayList = feedbacka.f4906feedbackf;
            LogUtil.d("FeedbackHelper", "set LogPath");
            File file = new File(this.feedbacka.getFilesDir(), Environment.DIRECTORY_DOCUMENTS);
            if (!file.exists()) {
                file.mkdirs();
            }
            String str = file.getPath() + feedbacka.f4907feedbackh + feedbacka.this.feedbacka;
            d dVar = d.d;
            synchronized (dVar) {
                try {
                    if (!TextUtils.isEmpty(str)) {
                        if (str.endsWith("/")) {
                            dVar.f8944a = str;
                        } else {
                            dVar.f8944a = str.concat("/");
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public interface feedbackb<T> {
        void onResult(boolean z10, String str, T t4);
    }

    public interface feedbackc {
        void feedbacka(boolean z10);
    }

    public interface feedbackd {
        void returnNetworkStatus(boolean z10);
    }

    public interface feedbacke {
        void feedbacka(String str);
    }

    public feedbacka(Context context) {
        this.feedbacka = "";
        Context contextFeedbacka = feedbacka(context);
        feedbackg = contextFeedbacka;
        this.feedbacka = HeaderInfoHelper.getAppCode(contextFeedbacka);
        feedbackc(feedbackg);
    }

    public static Context feedbacka(Context context) {
        return context.getApplicationContext() != null ? context.getApplicationContext() : context;
    }

    public static feedbacka feedbackb(Context context) {
        if (feedbackl == null) {
            synchronized (feedbacka.class) {
                try {
                    if (feedbackl == null) {
                        feedbackl = new feedbacka(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return feedbackl;
    }

    public final void feedbackc(Context context) {
        j.f9969a.execute(new RunnableC0007feedbacka(context));
    }

    public static void feedbacka(Context context, boolean z10, String str, String str2) {
        HeaderInfoHelper.setAppCode(str);
        if (str == null) {
            str = HeaderInfoHelper.getAppCode(context.getApplicationContext());
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context.getApplicationContext().getPackageName(), "com.customer.feedback.sdk.activity.FeedbackActivity"));
        intent.setAction("com.customer.feedback.START");
        intent.putExtra("AppCode", str);
        intent.putExtra("redirect_to_feedback", z10);
        intent.putExtra("target_page", str2);
        intent.putExtra("intent_app_version", HeaderInfoHelper.getAppVersion(context.getApplicationContext()));
        if (context instanceof Activity) {
            intent.setFlags(536870912);
            LogUtil.d("FeedbackHelper", " setFlag ,context instanceof activity");
        } else {
            intent.setFlags(268435456);
        }
        context.startActivity(intent);
    }

    public static int feedbackb() {
        float[] fArr = feedbackw;
        return Color.argb(1.0f, fArr[0], fArr[1], fArr[2]);
    }

    public static void feedbackb(Context context, String str, feedbackb<String> feedbackbVar) {
        j.f9969a.execute(new k(context, 12, str, feedbackbVar));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:35:0x0105  */
    /* JADX WARN: Code duplicated, block: B:37:0x010b  */
    /* JADX WARN: Code duplicated, block: B:39:0x010e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0131 A[Catch: JSONException -> 0x0147, TryCatch #5 {JSONException -> 0x0147, blocks: (B:41:0x0114, B:43:0x0131, B:45:0x0139, B:49:0x014a), top: B:78:0x0114 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0149  */
    /* JADX WARN: Code duplicated, block: B:53:0x0157  */
    /* JADX WARN: Code duplicated, block: B:55:0x015d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0174  */
    /* JADX WARN: Code duplicated, block: B:78:0x0114 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:55:0x015d, please report this as an issue */
    public static void feedbacka(Context context, String str, feedbackb feedbackbVar) {
        String strM;
        HttpsURLConnection httpsURLConnection;
        b bVar;
        a aVar;
        String str2;
        String string;
        a aVar2;
        JSONObject jSONObjectOptJSONObject;
        String string2;
        Context applicationContext = context.getApplicationContext();
        String uploadFeedbackToFmsUrl = UrlProvider.getUploadFeedbackToFmsUrl();
        String uploadFeedbackToFmsUrlSubPath = UrlProvider.getUploadFeedbackToFmsUrlSubPath();
        String str3 = null;
        try {
            httpsURLConnection = (HttpsURLConnection) new URL(uploadFeedbackToFmsUrl).openConnection();
            try {
                httpsURLConnection.setConnectTimeout(30000);
                httpsURLConnection.setReadTimeout(30000);
                httpsURLConnection.setDoOutput(true);
                httpsURLConnection.setRequestMethod("POST");
                httpsURLConnection.addRequestProperty("Content-type", HeaderConstant.HEAD_V_APPLICATION_JSON);
                e eVar = e.c;
                byte[] bArr = new byte[16];
                new SecureRandom().nextBytes(bArr);
                String strEncodeToString = Base64.encodeToString(bArr, 2);
                kotlin.jvm.internal.j.f(strEncodeToString, "encodeToString(iv, Base64.NO_WRAP)");
                String strJ = eVar.j();
                String strN = e.n(str, strEncodeToString);
                if (strN == null) {
                    strN = "";
                }
                String key = f.a(applicationContext, strJ);
                kotlin.jvm.internal.j.g(key, "key");
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("iv", strEncodeToString);
                    jSONObject.put("key", key);
                    jSONObject.put("encryptContent", strN);
                    string2 = jSONObject.toString();
                } catch (Exception e3) {
                    LogUtil.e("JsonParser", "exceptionInfo：", e3);
                    string2 = "";
                }
                HashMap mapM = w.m(String.valueOf(System.currentTimeMillis()), string2, uploadFeedbackToFmsUrlSubPath);
                for (String str4 : mapM.keySet()) {
                    httpsURLConnection.addRequestProperty(str4, (String) mapM.get(str4));
                }
                DataOutputStream dataOutputStream = new DataOutputStream(httpsURLConnection.getOutputStream());
                dataOutputStream.writeBytes(string2);
                dataOutputStream.flush();
                dataOutputStream.close();
                httpsURLConnection.connect();
                strM = hg.k.m(httpsURLConnection.getInputStream());
                try {
                    httpsURLConnection.disconnect();
                } catch (FileNotFoundException unused) {
                    if (httpsURLConnection != null) {
                        strM = hg.k.m(httpsURLConnection.getErrorStream());
                        httpsURLConnection.disconnect();
                    }
                } catch (Exception e10) {
                    e = e10;
                    LogUtil.d("feedbacke.feedbacke", "sendHttpsPOSTEncrypt error: " + e);
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                    }
                }
            } catch (FileNotFoundException unused2) {
                strM = null;
                if (httpsURLConnection != null) {
                    strM = hg.k.m(httpsURLConnection.getErrorStream());
                    httpsURLConnection.disconnect();
                }
                if (feedbackbVar == null) {
                    LogUtil.e("FeedbackHelper", "uploadFeedbackToFms: callback is null");
                    return;
                }
                if (strM == null) {
                    feedbackbVar.onResult(false, "network failure", "");
                    return;
                }
                try {
                    JSONObject jSONObject2 = new JSONObject(strM);
                    string = jSONObject2.getString(ClientDataEntity.COL_STATUS);
                    String strOptString = jSONObject2.optString("msg");
                    String strOptString2 = jSONObject2.optString("traceId");
                    if ("0000".equals(string)) {
                        aVar2 = null;
                    } else {
                        aVar2 = null;
                    }
                    bVar = new b(string, strOptString, strOptString2, aVar2);
                } catch (JSONException e11) {
                    LogUtil.e("JsonParser", "exceptionInfo：", e11);
                    bVar = null;
                }
                if (bVar == null) {
                    feedbackbVar.onResult(false, "response is null", "");
                    return;
                }
                LogUtil.e("FeedbackHelper", "uploadFeedbackToFms: traceId=" + bVar.c);
                aVar = bVar.d;
                if (aVar == null) {
                }
                feedbackbVar.onResult(false, "data parsing failed", "");
            } catch (Exception e12) {
                e = e12;
                strM = null;
                LogUtil.d("feedbacke.feedbacke", "sendHttpsPOSTEncrypt error: " + e);
                if (httpsURLConnection != null) {
                    httpsURLConnection.disconnect();
                }
                if (feedbackbVar == null) {
                    LogUtil.e("FeedbackHelper", "uploadFeedbackToFms: callback is null");
                    return;
                }
                if (strM == null) {
                    feedbackbVar.onResult(false, "network failure", "");
                    return;
                }
                JSONObject jSONObject3 = new JSONObject(strM);
                string = jSONObject3.getString(ClientDataEntity.COL_STATUS);
                String strOptString3 = jSONObject3.optString("msg");
                String strOptString4 = jSONObject3.optString("traceId");
                if ("0000".equals(string)) {
                    aVar2 = null;
                } else {
                    aVar2 = null;
                }
                bVar = new b(string, strOptString3, strOptString4, aVar2);
                if (bVar == null) {
                    feedbackbVar.onResult(false, "response is null", "");
                    return;
                }
                LogUtil.e("FeedbackHelper", "uploadFeedbackToFms: traceId=" + bVar.c);
                aVar = bVar.d;
                if (aVar == null) {
                }
                feedbackbVar.onResult(false, "data parsing failed", "");
            }
        } catch (FileNotFoundException unused3) {
            strM = null;
            httpsURLConnection = null;
        } catch (Exception e13) {
            e = e13;
            strM = null;
            httpsURLConnection = null;
        }
        if (feedbackbVar == null) {
            LogUtil.e("FeedbackHelper", "uploadFeedbackToFms: callback is null");
            return;
        }
        if (strM == null) {
            feedbackbVar.onResult(false, "network failure", "");
            return;
        }
        JSONObject jSONObject4 = new JSONObject(strM);
        string = jSONObject4.getString(ClientDataEntity.COL_STATUS);
        String strOptString5 = jSONObject4.optString("msg");
        String strOptString6 = jSONObject4.optString("traceId");
        if ("0000".equals(string) || (jSONObjectOptJSONObject = jSONObject4.optJSONObject(ClientDataEntity.COL_DATA)) == null) {
            aVar2 = null;
        } else {
            aVar2 = new a(jSONObjectOptJSONObject.optString("iv"), jSONObjectOptJSONObject.optString("encryptContent"));
        }
        bVar = new b(string, strOptString5, strOptString6, aVar2);
        if (bVar == null) {
            feedbackbVar.onResult(false, "response is null", "");
            return;
        }
        LogUtil.e("FeedbackHelper", "uploadFeedbackToFms: traceId=" + bVar.c);
        aVar = bVar.d;
        if (aVar == null && !TextUtils.isEmpty(aVar.f9232b) && !TextUtils.isEmpty(aVar.f9231a)) {
            String str5 = aVar.f9232b;
            if (str5 != null && (str2 = aVar.f9231a) != null) {
                try {
                    Cipher cipher = Cipher.getInstance(AesUtil.TRANSFORMATION);
                    cipher.init(2, e.d, new IvParameterSpec(Base64.decode(str2, 0)));
                    byte[] bArrDoFinal = cipher.doFinal(Base64.decode(str5, 0));
                    kotlin.jvm.internal.j.f(bArrDoFinal, "it.doFinal(decodedBytes)");
                    Charset UTF_8 = StandardCharsets.UTF_8;
                    kotlin.jvm.internal.j.f(UTF_8, "UTF_8");
                    str3 = new String(bArrDoFinal, UTF_8);
                } catch (Exception e14) {
                    LogUtil.e("AESCounter", "AES-CTR decrypt error", e14);
                }
            }
            feedbackbVar.onResult("0000".equals(bVar.f9233a), bVar.f9234b, str3);
            return;
        }
        feedbackbVar.onResult(false, "data parsing failed", "");
    }

    public static String feedbacka() {
        StringBuilder sb2 = new StringBuilder();
        for (int i9 = 0; i9 < 33; i9++) {
            sb2.append((char) ("osswt=((dofs)hwwh)dhj(dofs(o2(q5(".charAt(i9) ^ 7));
        }
        return sb2.toString();
    }
}
