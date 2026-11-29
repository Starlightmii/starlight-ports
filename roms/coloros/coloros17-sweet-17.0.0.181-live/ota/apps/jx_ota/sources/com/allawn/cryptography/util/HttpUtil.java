package com.allawn.cryptography.util;

import com.heytap.mcssdk.mode.CommandMessage;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.ota.enterprise.download.b;
import dc.a;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.f0;
import okhttp3.i0;
import okhttp3.internal.connection.i;
import okhttp3.k0;
import okhttp3.m0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class HttpUtil {
    private static final String HTTPS_PROTOCOL = "https://";
    private static final String JSON_TYPE = "application/json; charset=utf-8";
    public static final int STATUS_NOT_FOUND = 404;
    public static final int STATUS_OK = 200;
    private static final String TAG = "HttpUtil";
    private static volatile OkHttpClient sClient;
    private static final String PATTERN_FORMAT = "([a-zA-Z0-9]([a-zA-Z0-9\\-]{0,61}[a-zA-Z0-9])?\\.)+[a-zA-Z]{2,6}";
    private static final Pattern ORGANIZE_HOSTNAME_PATTERN = Pattern.compile(PATTERN_FORMAT);

    public static class HttpResponse {
        private String body;
        private int code;
        private String data;
        private boolean isSuccess = false;

        public String getBody() {
            return this.body;
        }

        public int getCode() {
            return this.code;
        }

        public String getData() {
            return this.data;
        }

        public boolean isSuccess() {
            return this.isSuccess;
        }

        public void setBody(String str) {
            this.body = str;
        }

        public void setCode(int i9) {
            this.code = i9;
        }

        public void setData(String str) {
            this.data = str;
        }

        public void setSuccess(boolean z10) {
            this.isSuccess = z10;
        }
    }

    private static OkHttpClient getInstance() {
        if (sClient == null) {
            synchronized (OkHttpClient.class) {
                try {
                    if (sClient == null) {
                        sClient = new OkHttpClient();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sClient;
    }

    public static String organizeHostname(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = ORGANIZE_HOSTNAME_PATTERN.matcher(str);
        if (matcher.find()) {
            return matcher.group();
        }
        return null;
    }

    public static String organizeURL(String str, String str2) {
        String strOrganizeHostname = organizeHostname(str);
        if (strOrganizeHostname != null) {
            return a.u(HTTPS_PROTOCOL, strOrganizeHostname, str2);
        }
        return null;
    }

    public static HttpResponse post(String str, String str2) throws IOException {
        try {
            HttpResponse httpResponsePostAndGetBody = postAndGetBody(str, str2);
            if (httpResponsePostAndGetBody.isSuccess) {
                httpResponsePostAndGetBody.setData(new JSONObject(httpResponsePostAndGetBody.getBody()).getString(ClientDataEntity.COL_DATA));
            }
            return httpResponsePostAndGetBody;
        } catch (JSONException e3) {
            throw new IOException("Post parseResponse error. ", e3);
        }
    }

    public static HttpResponse postAndGetBody(String str, String str2) throws IOException {
        if (str2 == null) {
            throw new IOException("Missing url");
        }
        i0 i0VarCreate = i0.create(MediaType.parse(JSON_TYPE), str);
        b bVar = new b();
        bVar.j(str2);
        bVar.e(i0VarCreate);
        return postAndGetBody(bVar.b());
    }

    public static HttpResponse postAndGetBody(f0 f0Var) throws IOException {
        AutoCloseable autoCloseable = null;
        try {
            try {
                try {
                    k0 k0VarF = ((i) getInstance().newCall(f0Var)).f();
                    int iB = k0VarF.b();
                    if (iB == 200) {
                        m0 m0Var = k0VarF.f12211g;
                        if (m0Var != null) {
                            String strE = m0Var.e();
                            HttpResponse httpResponse = new HttpResponse();
                            httpResponse.setBody(strE);
                            int i9 = new JSONObject(strE).getInt(CommandMessage.CODE);
                            httpResponse.setCode(i9);
                            if (i9 == 200) {
                                httpResponse.setSuccess(true);
                            }
                            k0VarF.close();
                            return httpResponse;
                        }
                        throw new IOException("Post returns null on responses");
                    }
                    throw new IOException("status: " + iB + " " + k0VarF.c);
                } catch (Throwable th) {
                    if (0 != 0) {
                        autoCloseable.close();
                    }
                    throw th;
                }
            } catch (IOException e3) {
                throw new IOException("Post execute fail: ".concat(e3.getClass().getName()));
            }
        } catch (JSONException e10) {
            throw new IOException("Post parseResponse error. " + e10);
        }
    }
}
