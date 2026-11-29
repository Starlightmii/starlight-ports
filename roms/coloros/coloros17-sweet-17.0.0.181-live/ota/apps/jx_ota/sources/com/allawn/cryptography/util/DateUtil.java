package com.allawn.cryptography.util;

import android.os.SystemClock;
import com.heytap.mcssdk.mode.CommandMessage;
import com.heytap.mcssdk.mode.Message;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.ota.enterprise.download.b;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import okhttp3.OkHttpClient;
import okhttp3.f0;
import okhttp3.internal.connection.i;
import okhttp3.k0;
import okhttp3.m0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class DateUtil {
    public static final long NO_TIME = -1;
    private static final String TAG = "DateUtil";
    private static final String TIMESTAMP_PATH = "/crypto/keysuit/auth/timestamp";
    private static final int TIMESTAMP_STATUS_OK = 200;
    private static final int TRY_TIMES = 5;
    private static int sNotFoundTimes;
    private static final Map<String, Long> sOpenServiceTimeMap = new HashMap();

    public static /* synthetic */ int access$008() {
        int i9 = sNotFoundTimes;
        sNotFoundTimes = i9 + 1;
        return i9;
    }

    private static long[] executeServiceTimeOnline(String str) {
        final long[] jArr = {-1, -1};
        if (str == null) {
            LogUtil.e(TAG, "executeServiceTime url is null");
            return jArr;
        }
        b bVar = new b();
        bVar.j(str);
        final f0 f0VarB = bVar.b();
        try {
            ThreadUtil.postOnBackgroundThread(new Runnable() { // from class: com.allawn.cryptography.util.DateUtil.1
                @Override // java.lang.Runnable
                public void run() {
                    k0 k0VarF = null;
                    try {
                        try {
                            try {
                                LogUtil.d(DateUtil.TAG, "executeServiceTime get network time");
                                OkHttpClient okHttpClientBuild = new OkHttpClient.Builder().callTimeout(3000L, TimeUnit.MILLISECONDS).build();
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                k0VarF = ((i) okHttpClientBuild.newCall(f0VarB)).f();
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                int iB = k0VarF.b();
                                if (iB == 200) {
                                    m0 m0Var = k0VarF.f12211g;
                                    if (m0Var == null) {
                                        LogUtil.e(DateUtil.TAG, "executeServiceTime returns null on responses");
                                    } else {
                                        JSONObject jSONObject = new JSONObject(m0Var.e());
                                        int i9 = jSONObject.getInt(CommandMessage.CODE);
                                        if (i9 == 200) {
                                            long j2 = jSONObject.getLong(ClientDataEntity.COL_DATA);
                                            long[] jArr2 = jArr;
                                            jArr2[0] = j2 + (jCurrentTimeMillis2 / 2);
                                            jArr2[1] = SystemClock.elapsedRealtime();
                                            LogUtil.d(DateUtil.TAG, "executeServiceTime get network time success");
                                        } else {
                                            LogUtil.e(DateUtil.TAG, "executeServiceTime error, code = " + i9 + ", message = " + jSONObject.optString(Message.MESSAGE) + ", traceId = " + jSONObject.optString("traceId"));
                                        }
                                    }
                                } else {
                                    LogUtil.e(DateUtil.TAG, "executeServiceTime error, status: " + iB + " " + k0VarF.c);
                                    if (iB == 404) {
                                        DateUtil.access$008();
                                    }
                                }
                            } catch (IOException e3) {
                                LogUtil.e(DateUtil.TAG, "executeServiceTime fail. ".concat(e3.getClass().getName()));
                                if (k0VarF == null) {
                                    return;
                                }
                            }
                        } catch (JSONException e10) {
                            LogUtil.e(DateUtil.TAG, "executeServiceTime error. " + e10);
                            if (k0VarF == null) {
                                return;
                            }
                        }
                        k0VarF.close();
                    } catch (Throwable th) {
                        if (k0VarF != null) {
                            k0VarF.close();
                        }
                        throw th;
                    }
                }
            }).get(5L, TimeUnit.SECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e3) {
            LogUtil.w(TAG, "executeServiceTime thread error. " + e3);
        }
        return jArr;
    }

    public static long getOpenServiceTimeOnline(String str) {
        if (sNotFoundTimes == 5) {
            return -1L;
        }
        long[] jArrExecuteServiceTimeOnline = executeServiceTimeOnline(HttpUtil.organizeURL(str, TIMESTAMP_PATH));
        long j2 = jArrExecuteServiceTimeOnline[0];
        if (j2 == -1) {
            return -1L;
        }
        return j2 - jArrExecuteServiceTimeOnline[1];
    }

    public static long getServiceTime(String str) {
        Map<String, Long> map = sOpenServiceTimeMap;
        if (!map.containsKey(str)) {
            return -1L;
        }
        return SystemClock.elapsedRealtime() + map.get(str).longValue();
    }

    public static long now() {
        return System.currentTimeMillis();
    }

    public static void removeServiceTime(String str) {
        sOpenServiceTimeMap.remove(str);
    }

    public static boolean updateOpenServiceTime(String str) {
        long openServiceTimeOnline = getOpenServiceTimeOnline(str);
        if (openServiceTimeOnline != -1) {
            sOpenServiceTimeMap.put(str, Long.valueOf(openServiceTimeOnline));
        }
        return openServiceTimeOnline != -1;
    }
}
