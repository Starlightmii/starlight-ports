package androidx.activity;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.t;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.oplus.cota.CotaApplication;
import com.support.appcompat.R$styleable;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Map;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.json.JSONObject;
import r8.g0;
import r8.h0;
import r8.s;
import r8.x;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f234c;
    public final Object d;

    public /* synthetic */ f(g gVar, int i7, Object obj, int i10) {
        this.f232a = i10;
        this.f234c = gVar;
        this.f233b = i7;
        this.d = obj;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0117  */
    @Override // java.lang.Runnable
    public final void run() {
        androidx.activity.result.a aVar;
        Request requestBuild;
        String str;
        switch (this.f232a) {
            case 0:
                Object obj = ((n1.c) this.d).f7222b;
                g gVar = (g) this.f234c;
                String str2 = (String) gVar.f271b.get(Integer.valueOf(this.f233b));
                if (str2 != null) {
                    androidx.activity.result.e eVar = (androidx.activity.result.e) gVar.f274f.get(str2);
                    if (eVar == null || (aVar = eVar.f266a) == null) {
                        gVar.f276h.remove(str2);
                        gVar.f275g.put(str2, obj);
                    } else if (gVar.f273e.remove(str2)) {
                        aVar.a(obj);
                    }
                    break;
                }
                break;
            case 1:
                ((g) this.f234c).a(this.f233b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.d));
                break;
            case 2:
                ((TextView) this.d).setTypeface((Typeface) this.f234c, this.f233b);
                break;
            case 3:
                COUICheckBox cOUICheckBox = (COUICheckBox) ((WeakReference) this.d).get();
                if (cOUICheckBox != null && cOUICheckBox.f3110i.compareAndSet(false, true)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    boolean z10 = COUICheckBox.f3102o;
                    if (z10) {
                        Log.d("COUICheckBox", "runnable run, current thread = " + Thread.currentThread() + " start time = " + jCurrentTimeMillis);
                    }
                    TypedArray typedArrayObtainStyledAttributes = cOUICheckBox.getContext().obtainStyledAttributes((AttributeSet) this.f234c, R$styleable.COUICheckBox, this.f233b, 0);
                    Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUICheckBox_couiButton);
                    if (drawable != null) {
                        if (Looper.getMainLooper() == Looper.myLooper()) {
                            COUICheckBox.a(cOUICheckBox, drawable);
                        } else {
                            cOUICheckBox.postOnAnimation(new t(1, cOUICheckBox, drawable));
                        }
                    }
                    if (z10) {
                        Log.d("COUICheckBox", "end time = " + (System.currentTimeMillis() - jCurrentTimeMillis));
                    }
                    typedArrayObtainStyledAttributes.recycle();
                }
                break;
            case 4:
                ((BottomSheetBehavior) this.f234c).c((View) this.d, this.f233b, false);
                break;
            default:
                Context context = (Context) this.d;
                String strConcat = r8.a.Z(context).concat("/cota/feedback");
                int i7 = this.f233b;
                String str3 = (String) this.f234c;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("feedbackType", i7);
                    jSONObject.put("operationType", str3);
                    r8.t tVarB = r8.t.b();
                    f8.b bVar = f8.b.TYPE_CARRIER;
                    if (tVarB.c(bVar)) {
                        jSONObject.put("count", ((x) r8.a.f8516f.get(bVar)).a(1, "pref.prompt_update_times"));
                    }
                    jSONObject.put(com.heytap.mcssdk.constant.b.f5034b, r8.a.I0() ? "P" : "CT");
                    jSONObject.put("ts", System.currentTimeMillis());
                    jSONObject.put("fromVersion", ((x) r8.a.f8516f.get(r8.t.b().f8645m)).a("0", "pref.last_cota_ver"));
                    byte b10 = -1;
                    int i10 = (!(i7 == 1 && (z7.e.k().f11098k == 7 || z7.e.k().f11098k == 10)) && (i7 != 2 || r8.a.w0())) ? -1 : 0;
                    int iHashCode = str3.hashCode();
                    if (iHashCode != -934813676) {
                        if (iHashCode == 95467907 && str3.equals("delay")) {
                            b10 = 1;
                        }
                    } else if (str3.equals("refuse")) {
                        b10 = 0;
                    }
                    if (b10 == 0) {
                        i10 = 100;
                    } else if (b10 == 1) {
                        i10 = 101;
                    }
                    jSONObject.put("resultCode", i10);
                    if (i10 == 0) {
                        str = "";
                    } else if (i7 == 1) {
                        z7.e eVarK = z7.e.k();
                        str = z2.i.c(eVarK.f11099l) + "," + eVarK.f11090a;
                    } else if (i7 == 2) {
                        str = "verify error,code is " + h0.e("my_carrier");
                    } else {
                        str = "";
                    }
                    jSONObject.put("errorMsg", str);
                    r8.r rVarC = s.c(r8.t.b().f8645m.f5727a);
                    if (r8.a.i(rVarC)) {
                        jSONObject.put("toVersion", "0");
                        jSONObject.put("cotaPackageName", "");
                        jSONObject.put("cotaVersionName", "");
                    } else {
                        jSONObject.put("toVersion", rVarC.f8612f);
                        jSONObject.put("cotaPackageName", rVarC.f8623r);
                        jSONObject.put("cotaVersionName", rVarC.f8624s);
                    }
                } catch (Exception e10) {
                    z2.i.a(e10, new StringBuilder(" buildFeedbackBody JSONException."), "FeedbackBody");
                }
                g0.a("RequestBuilder", "buildFeedbackRq body=" + jSONObject.toString());
                Response responseExecute = null;
                try {
                    RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), jSONObject.toString());
                    Request.Builder builder = new Request.Builder();
                    for (Map.Entry entry : j8.a.a(context).entrySet()) {
                        builder.addHeader((String) entry.getKey(), (String) entry.getValue());
                    }
                    requestBuild = builder.url(strConcat).post(requestBodyCreate).build();
                } catch (Exception e11) {
                    z2.i.a(e11, new StringBuilder(" buildFeedbackRq Exception."), "RequestBuilder");
                    requestBuild = null;
                }
                if (requestBuild != null) {
                    try {
                        OkHttpClient okHttpClientB = ((CotaApplication) ((Context) this.d).getApplicationContext()).b();
                        if (okHttpClientB == null) {
                            g0.b("CommonUtil", "feedbackDownloadOrUpdateResult.OkHttpClient is null");
                            r8.a.C1((Context) this.d, 1, this.f233b, (String) this.f234c);
                        } else {
                            responseExecute = okHttpClientB.newCall(requestBuild).execute();
                        }
                    } catch (IOException unused) {
                        g0.b("CommonUtil", "feedbackDownloadOrUpdateResult.IOException");
                        r8.a.C1((Context) this.d, 1, this.f233b, (String) this.f234c);
                    } catch (Exception e12) {
                        z2.i.a(e12, new StringBuilder("feedbackDownloadOrUpdateResult.Exception = "), "CommonUtil");
                        r8.a.C1((Context) this.d, 1, this.f233b, (String) this.f234c);
                    }
                }
                if (responseExecute == null) {
                    g0.d("CommonUtil", " response is null");
                    r8.a.C1((Context) this.d, 1, this.f233b, (String) this.f234c);
                } else {
                    int iCode = responseExecute.code();
                    if (iCode != 200) {
                        g0.d("CommonUtil", " response error code:" + iCode);
                        r8.a.C1((Context) this.d, 1, this.f233b, (String) this.f234c);
                    } else {
                        try {
                            g0.a("CommonUtil", " response is:" + responseExecute.body().string());
                        } catch (IOException e13) {
                            g0.a("CommonUtil", " response IOException:" + e13.getMessage());
                        }
                        r8.a.C1((Context) this.d, 0, this.f233b, "");
                    }
                    try {
                        responseExecute.close();
                    } catch (Exception e14) {
                        z2.i.a(e14, new StringBuilder("feedbackDownloadOrUpdateResult.response close exception = "), "CommonUtil");
                    }
                }
                break;
        }
    }

    public f(COUICheckBox cOUICheckBox, AttributeSet attributeSet, int i7) {
        this.f232a = 3;
        this.d = new WeakReference(cOUICheckBox);
        this.f234c = attributeSet;
        this.f233b = i7;
    }

    public f(TextView textView, Typeface typeface, int i7) {
        this.f232a = 2;
        this.d = textView;
        this.f234c = typeface;
        this.f233b = i7;
    }

    public f(BottomSheetBehavior bottomSheetBehavior, View view, int i7) {
        this.f232a = 4;
        this.f234c = bottomSheetBehavior;
        this.d = view;
        this.f233b = i7;
    }

    public f(int i7, Context context, String str) {
        this.f232a = 5;
        this.d = context;
        this.f233b = i7;
        this.f234c = str;
    }
}
