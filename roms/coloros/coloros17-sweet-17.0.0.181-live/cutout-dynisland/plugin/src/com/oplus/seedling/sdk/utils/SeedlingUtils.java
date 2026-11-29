package com.oplus.seedling.sdk.utils;

import com.heytap.log.a;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.Oh;
import java.nio.charset.Charset;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class SeedlingUtils {
    public static final SeedlingUtils INSTANCE = new SeedlingUtils();
    private static final String TAG = "SeedlingUtils";
    private static final String TIMESTAMP = "timestamp";
    private static final int TIMESTAMP_RESET_VALUE = 0;

    private SeedlingUtils() {
    }

    @JvmStatic
    public static final String getResetTimestampData(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (((Boolean) getTimestampFromData(data).c()).booleanValue()) {
            String string = new JSONObject(data).put(TIMESTAMP, 0).toString();
            Intrinsics.checkNotNullExpressionValue(string, "JSONObject(data).put(TIM…P_RESET_VALUE).toString()");
            return string;
        }
        Oh oh = Oh.b;
        String TAG2 = TAG;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        ILog.DefaultImpls.i$default(oh, TAG2, "getTimestampFromData, not support timestamp, just return origin data", false, null, false, 0, false, null, 252, null);
        return data;
    }

    @JvmStatic
    private static final Pair<Boolean, Long> getTimestampFromData(String str) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            Oh oh = Oh.b;
            String TAG2 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            ILog.DefaultImpls.i$default(oh, TAG2, a.B("getTimestampFromData error, msg = ", e.getMessage()), false, null, false, 0, false, null, 252, null);
            jSONObject = null;
        }
        return (jSONObject == null || !jSONObject.has(TIMESTAMP)) ? new Pair<>(Boolean.FALSE, 0L) : new Pair<>(Boolean.TRUE, Long.valueOf(jSONObject.getLong(TIMESTAMP)));
    }

    @JvmStatic
    public static final byte[] getResetTimestampData(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Charset charset = Charsets.UTF_8;
        String str = new String(data, charset);
        if (!((Boolean) getTimestampFromData(str).c()).booleanValue()) {
            Oh oh = Oh.b;
            String TAG2 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            ILog.DefaultImpls.i$default(oh, TAG2, "getTimestampFromData, not support timestamp, just return origin data", false, null, false, 0, false, null, 252, null);
            return data;
        }
        String string = new JSONObject(str).put(TIMESTAMP, 0).toString();
        Intrinsics.checkNotNullExpressionValue(string, "JSONObject(uiData).put(T…P_RESET_VALUE).toString()");
        byte[] bytes = string.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }
}
