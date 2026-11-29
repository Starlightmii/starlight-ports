package com.heytap.usercenter.accountsdk.http;

import android.content.Context;
import android.os.AsyncTask;
import android.util.Log;
import com.platform.usercenter.tools.device.OpenIDHelper;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class c extends AsyncTask<String, Void, UCBaseResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UCRequestCallBack f7194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f7195b;
    private Context c;
    private Map<String, String> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f7196e;

    public c(Context context, String str, UCRequestCallBack uCRequestCallBack, String str2, Map<String, String> map) {
        this.f7194a = uCRequestCallBack;
        this.f7195b = str2;
        this.c = context;
        this.d = map;
        this.f7196e = str;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(UCBaseResult uCBaseResult) {
        super.onPostExecute(uCBaseResult);
        UCRequestCallBack uCRequestCallBack = this.f7194a;
        if (uCRequestCallBack != null) {
            uCRequestCallBack.onReqFinish(uCBaseResult);
        }
    }

    @Override // android.os.AsyncTask
    public void onCancelled() {
        super.onCancelled();
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        super.onPreExecute();
        UCRequestCallBack uCRequestCallBack = this.f7194a;
        if (uCRequestCallBack != null) {
            uCRequestCallBack.onReqStart();
        }
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public UCBaseResult doInBackground(String... strArr) {
        byte[] bArrB;
        try {
            this.d.putAll(OpenIDHelper.getOpenIdHeader(this.c.getApplicationContext()));
            if ("GET".equalsIgnoreCase(this.f7196e)) {
                bArrB = b.a(this.f7195b, this.d);
            } else {
                bArrB = b.b(this.f7195b, strArr[0], this.d);
            }
            UCRequestCallBack uCRequestCallBack = this.f7194a;
            if (uCRequestCallBack != null) {
                return (UCBaseResult) uCRequestCallBack.onReqLoading(bArrB);
            }
            return null;
        } catch (IOException e3) {
            Log.e("HTTPTask", "UCHttpTask doInBackground exception: " + e3.getMessage());
            return null;
        } catch (IllegalStateException e10) {
            Log.e("HTTPTask", "UCHttpTask doInBackground exception: " + e10.getMessage());
            return null;
        } catch (Exception e11) {
            Log.e("HTTPTask", "UCHttpTask doInBackground exception: " + e11.getMessage());
            return null;
        }
    }
}
