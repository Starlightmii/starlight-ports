package com.platform.usercenter.common.util;

import android.text.TextUtils;
import com.google.gson.b;
import com.heytap.backup.sdk.common.plugin.BRPluginConfigParser;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J0\u0010\u0005\u001a\n\u0012\u0004\u0012\u0002H\u0007\u0018\u00010\u0006\"\u0004\b\u0000\u0010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00042\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u0002H\u0007\u0018\u00010\nH\u0007J/\u0010\u000b\u001a\u0004\u0018\u0001H\u0007\"\u0004\b\u0000\u0010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00042\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u0002H\u0007\u0018\u00010\nH\u0007¢\u0006\u0002\u0010\u000eJ\u0012\u0010\u000f\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/platform/usercenter/common/util/AcJsonUtils;", "", "()V", "TAG", "", "jsonToList", "", "T", "jsonString", "cls", "Ljava/lang/Class;", "stringToClass", BRPluginConfigParser.JSON_ENCODE, "tClass", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "toJson", "obj", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AcJsonUtils {
    public static final AcJsonUtils INSTANCE = new AcJsonUtils();
    private static final String TAG = "AcJsonUtils";

    private AcJsonUtils() {
    }

    public static final <T> List<T> jsonToList(String jsonString, Class<T> cls) {
        try {
            if (!TextUtils.isEmpty(jsonString)) {
                return (List) new b().e(jsonString, new r7.a(new AcParameterizedType(cls)));
            }
        } catch (Exception e3) {
            AcLogUtil.e(TAG, "jsonToList: " + e3.getMessage());
        }
        return null;
    }

    public static final <T> T stringToClass(String json, Class<T> tClass) {
        try {
            if (TextUtils.isEmpty(json)) {
                return null;
            }
            return (T) new b().c(json, tClass);
        } catch (Throwable th) {
            AcLogUtil.e(TAG, "stringToClass error: " + th.getMessage());
            return null;
        }
    }

    public static final String toJson(Object obj) {
        String strJ;
        if (obj == null) {
            strJ = "";
        } else {
            try {
                strJ = new b().j(obj);
            } catch (Throwable th) {
                AcLogUtil.e(TAG, "toJson error: " + th.getMessage());
                return "";
            }
        }
        j.f(strJ, "{\n            if (obj ==…n().toJson(obj)\n        }");
        return strJ;
    }
}
