package rc;

import aa.e;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import com.customer.feedback.sdk.model.RequestData;
import com.heytap.mcssdk.mode.CommandMessage;
import com.heytap.mspsdk.constants.MspSdkCode;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.thirdkit.sdk.util.Constants;
import ic.f;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import n8.h;
import n8.l;
import okio.Segment;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f12798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f12799b;
    public boolean c;
    public String d;

    public static void a(e eVar) {
        Message messageObtainMessage = eVar.obtainMessage();
        messageObtainMessage.what = 120;
        Bundle bundle = new Bundle();
        bundle.putBoolean("RESULT", false);
        messageObtainMessage.setData(bundle);
        eVar.sendMessage(messageObtainMessage);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x020b A[Catch: IOException -> 0x01b0, TRY_ENTER, TRY_LEAVE, TryCatch #4 {IOException -> 0x01b0, blocks: (B:59:0x01ab, B:92:0x01ee, B:105:0x020b, B:116:0x0226), top: B:136:0x0089 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0217  */
    /* JADX WARN: Code duplicated, block: B:116:0x0226 A[Catch: IOException -> 0x01b0, TRY_ENTER, TRY_LEAVE, TryCatch #4 {IOException -> 0x01b0, blocks: (B:59:0x01ab, B:92:0x01ee, B:105:0x020b, B:116:0x0226), top: B:136:0x0089 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x022c  */
    /* JADX WARN: Code duplicated, block: B:133:0x0231 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x01e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x0201 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:0x023b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:0x021c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0148 A[Catch: all -> 0x0168, JSONException -> 0x016a, IOException -> 0x016c, MalformedURLException -> 0x016e, TryCatch #14 {MalformedURLException -> 0x016e, IOException -> 0x016c, JSONException -> 0x016a, all -> 0x0168, blocks: (B:17:0x00f6, B:27:0x0128, B:28:0x012b, B:33:0x0148, B:34:0x014c, B:35:0x0159, B:37:0x015f, B:46:0x0170, B:50:0x0191, B:51:0x0195, B:52:0x0199), top: B:155:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01df  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ee A[Catch: IOException -> 0x01b0, TRY_ENTER, TRY_LEAVE, TryCatch #4 {IOException -> 0x01b0, blocks: (B:59:0x01ab, B:92:0x01ee, B:105:0x020b, B:116:0x0226), top: B:136:0x0089 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x01fc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v22, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r12v23, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r12v26, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r12v29, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v47 */
    /* JADX WARN: Type inference failed for: r12v53 */
    /* JADX WARN: Type inference failed for: r12v54 */
    /* JADX WARN: Type inference failed for: r12v55 */
    /* JADX WARN: Type inference failed for: r12v56 */
    /* JADX WARN: Type inference failed for: r12v63 */
    /* JADX WARN: Type inference failed for: r12v64 */
    /* JADX WARN: Type inference failed for: r12v65 */
    /* JADX WARN: Type inference failed for: r12v66 */
    /* JADX WARN: Type inference failed for: r12v67 */
    /* JADX WARN: Type inference failed for: r12v68 */
    /* JADX WARN: Type inference failed for: r12v69 */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws Throwable {
        ?? r0 = RequestData.TYPE_OPEN_ID;
        Context context = this.f12798a;
        e eVar = this.f12799b;
        l.c("InstallResultRunnable", "Starting report...");
        StringBuilder sb2 = new StringBuilder("urlString = ");
        String str = this.d;
        sb2.append(str);
        l.c("InstallResultRunnable", sb2.toString());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt(ClientDataEntity.COL_STATUS, this.c ? Constants.REPAIR_RESULT_SUCCESS : "FAIL");
            jSONObject.putOpt("msg", "msg");
            jSONObject.putOpt("upgradeCode", ub.a.d(context, "000000"));
            jSONObject.putOpt("upgradeType", Integer.valueOf(new f(context).e(0, "server_upgrade_type")));
            ?? sb3 = new StringBuilder("postData = ");
            ?? string = jSONObject.toString();
            sb3.append(string);
            l.c("InstallResultRunnable", sb3.toString());
            jSONObject.putOpt(RequestData.TYPE_OPEN_ID, hd.f.a(context));
            if (jSONObject.length() == 0) {
                l.c("InstallResultRunnable", "postData = jsonObject.length() == 0");
                a(eVar);
                return;
            }
            ?? e3 = 0;
            r0 = 0;
            r0 = 0;
            r0 = 0;
            r0 = 0;
            inputStream = null;
            InputStream inputStream = null;
            HttpURLConnection httpURLConnection = null;
            HttpURLConnection httpURLConnection2 = null;
            HttpURLConnection httpURLConnection3 = null;
            e3 = 0;
            try {
                try {
                    try {
                        HttpURLConnection httpURLConnection4 = (HttpURLConnection) new URL(str).openConnection();
                        try {
                            httpURLConnection4.setInstanceFollowRedirects(false);
                            httpURLConnection4.setConnectTimeout(MspSdkCode.CODE_NOT_FOREGROUND_APP);
                            httpURLConnection4.setRequestMethod("POST");
                            httpURLConnection4.setRequestProperty("Connection", "Keep-Alive");
                            httpURLConnection4.setRequestProperty("Charset", "UTF-8");
                            httpURLConnection4.setRequestProperty("Content-Type", "application/json;charset=UTF-8");
                            httpURLConnection4.setRequestProperty("model", h.z());
                            httpURLConnection4.setRequestProperty("otaVersion", h.x());
                            httpURLConnection4.setRequestProperty("romVersion", h.D());
                            httpURLConnection4.setRequestProperty("colorOSVersion", h.q());
                            httpURLConnection4.setRequestProperty("androidVersion", Build.VERSION.RELEASE);
                            httpURLConnection4.setRequestProperty(RequestData.TYPE_OPEN_ID, hd.f.a(context));
                            httpURLConnection4.setDoOutput(true);
                            httpURLConnection4.setDoInput(true);
                            httpURLConnection4.connect();
                            OutputStream outputStream = httpURLConnection4.getOutputStream();
                            try {
                                outputStream.write(jSONObject.toString().getBytes());
                                int responseCode = httpURLConnection4.getResponseCode();
                                l.c("InstallResultRunnable", "responseCode = " + responseCode);
                                if (responseCode == 200) {
                                    InputStream inputStream2 = httpURLConnection4.getInputStream();
                                    byte[] bArr = new byte[Segment.SHARE_MINIMUM];
                                    StringBuilder sb4 = new StringBuilder();
                                    while (true) {
                                        int i9 = inputStream2.read(bArr);
                                        if (i9 <= 0) {
                                            break;
                                        } else {
                                            sb4.append(new String(bArr, 0, i9));
                                        }
                                    }
                                    httpURLConnection4.disconnect();
                                    l.d("InstallResultRunnable", sb4.toString());
                                    int iOptInt = new JSONObject(sb4.toString()).optInt(CommandMessage.CODE);
                                    if (iOptInt == 10200) {
                                        eVar.sendEmptyMessage(119);
                                        inputStream = inputStream2;
                                    } else if (iOptInt != 10400) {
                                        a(eVar);
                                        inputStream = inputStream2;
                                    } else {
                                        a(eVar);
                                        inputStream = inputStream2;
                                    }
                                } else if (responseCode != 204 && responseCode != 304 && responseCode != 403 && responseCode != 404) {
                                    switch (responseCode) {
                                        case com.heytap.msp.okipc.Constants.STATUS_INTER_ERROR /* 500 */:
                                        case 501:
                                        case com.heytap.msp.okipc.Constants.STATUS_ERROR_ROUTE /* 502 */:
                                        case com.heytap.msp.okipc.Constants.STATUS_ERROR_KIT_UNCAUGHT /* 503 */:
                                        case com.heytap.msp.okipc.Constants.STATUS_ERROR_TIMEOUT /* 504 */:
                                            a(eVar);
                                            break;
                                        default:
                                            a(eVar);
                                            break;
                                    }
                                } else {
                                    a(eVar);
                                }
                                httpURLConnection4.disconnect();
                                Object obj = inputStream;
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                        obj = inputStream;
                                    } catch (IOException e10) {
                                        e10.printStackTrace();
                                        obj = e10;
                                    }
                                }
                                outputStream.close();
                                r0 = outputStream;
                                string = httpURLConnection4;
                                e3 = obj;
                            } catch (MalformedURLException e11) {
                                e = e11;
                                r0 = 0;
                                e3 = httpURLConnection4;
                                string = outputStream;
                                a(eVar);
                                e.printStackTrace();
                                if (e3 != 0) {
                                    e3.disconnect();
                                }
                                if (r0 != 0) {
                                    try {
                                        r0.close();
                                    } catch (IOException e12) {
                                        e3 = e12;
                                        e3.printStackTrace();
                                    }
                                }
                                if (string != 0) {
                                    string.close();
                                    r0 = r0;
                                    string = string;
                                    e3 = e3;
                                }
                            } catch (IOException e13) {
                                e = e13;
                                r0 = 0;
                                e3 = httpURLConnection4;
                                string = outputStream;
                                a(eVar);
                                e.printStackTrace();
                                if (e3 != 0) {
                                    e3.disconnect();
                                }
                                if (r0 != 0) {
                                    try {
                                        r0.close();
                                    } catch (IOException e14) {
                                        e3 = e14;
                                        e3.printStackTrace();
                                    }
                                }
                                if (string != 0) {
                                    string.close();
                                    r0 = r0;
                                    string = string;
                                    e3 = e3;
                                }
                            } catch (JSONException e15) {
                                e = e15;
                                r0 = 0;
                                e3 = httpURLConnection4;
                                string = outputStream;
                                a(eVar);
                                e.printStackTrace();
                                if (e3 != 0) {
                                    e3.disconnect();
                                }
                                if (r0 != 0) {
                                    try {
                                        r0.close();
                                    } catch (IOException e16) {
                                        e3 = e16;
                                        e3.printStackTrace();
                                    }
                                }
                                if (string != 0) {
                                    string.close();
                                    r0 = r0;
                                    string = string;
                                    e3 = e3;
                                }
                            } catch (Throwable th) {
                                th = th;
                                r0 = 0;
                                e3 = httpURLConnection4;
                                string = outputStream;
                                if (e3 != 0) {
                                    e3.disconnect();
                                }
                                if (r0 != 0) {
                                    try {
                                        r0.close();
                                    } catch (IOException e17) {
                                        e17.printStackTrace();
                                    }
                                }
                                if (string != 0) {
                                    throw th;
                                }
                                try {
                                    string.close();
                                    throw th;
                                } catch (IOException e18) {
                                    e18.printStackTrace();
                                    throw th;
                                }
                            }
                        } catch (MalformedURLException e19) {
                            e = e19;
                            httpURLConnection = httpURLConnection4;
                            string = e3;
                            e3 = httpURLConnection;
                            a(eVar);
                            e.printStackTrace();
                            if (e3 != 0) {
                                e3.disconnect();
                            }
                            if (r0 != 0) {
                                r0.close();
                            }
                            if (string != 0) {
                                string.close();
                                r0 = r0;
                                string = string;
                                e3 = e3;
                            }
                        } catch (IOException e20) {
                            e = e20;
                            httpURLConnection2 = httpURLConnection4;
                            string = e3;
                            e3 = httpURLConnection2;
                            a(eVar);
                            e.printStackTrace();
                            if (e3 != 0) {
                                e3.disconnect();
                            }
                            if (r0 != 0) {
                                r0.close();
                            }
                            if (string != 0) {
                                string.close();
                                r0 = r0;
                                string = string;
                                e3 = e3;
                            }
                        } catch (JSONException e21) {
                            e = e21;
                            httpURLConnection3 = httpURLConnection4;
                            string = e3;
                            e3 = httpURLConnection3;
                            a(eVar);
                            e.printStackTrace();
                            if (e3 != 0) {
                                e3.disconnect();
                            }
                            if (r0 != 0) {
                                r0.close();
                            }
                            if (string != 0) {
                                string.close();
                                r0 = r0;
                                string = string;
                                e3 = e3;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            e3 = httpURLConnection4;
                            string = e3;
                            if (e3 != 0) {
                                e3.disconnect();
                            }
                            if (r0 != 0) {
                                r0.close();
                            }
                            if (string != 0) {
                                throw th;
                            }
                            string.close();
                            throw th;
                        }
                    } catch (IOException e22) {
                        e22.printStackTrace();
                    }
                } catch (MalformedURLException e23) {
                    e = e23;
                } catch (IOException e24) {
                    e = e24;
                } catch (JSONException e25) {
                    e = e25;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (JSONException e26) {
            e26.printStackTrace();
            l.c("InstallResultRunnable", "postData = JSONException");
            a(eVar);
        }
    }
}
