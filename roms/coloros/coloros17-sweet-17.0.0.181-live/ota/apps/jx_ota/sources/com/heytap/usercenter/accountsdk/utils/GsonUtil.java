package com.heytap.usercenter.accountsdk.utils;

import com.google.gson.b;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.tools.log.UCLogUtil;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class GsonUtil {
    private static b gson = new b();

    public static <T> T fromJson(String str, Class<T> cls) {
        try {
            return (T) gson.c(str, cls);
        } catch (Exception e3) {
            UCLogUtil.e(e3);
            return null;
        }
    }

    public static String toJson(Object obj) {
        try {
            return gson.j(obj);
        } catch (Exception e3) {
            UCLogUtil.e(e3);
            return null;
        }
    }
}
