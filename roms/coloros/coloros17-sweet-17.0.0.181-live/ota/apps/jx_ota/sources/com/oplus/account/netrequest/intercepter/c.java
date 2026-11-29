package com.oplus.account.netrequest.intercepter;

import android.text.TextUtils;
import com.oplus.account.netrequest.annotation.AcIgnoreIntercept;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import okhttp3.f0;
import okhttp3.k0;
import okhttp3.m0;
import okhttp3.z;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements z {
    public static final String DEBUG_NEED_DISABLE_ENVELOPE = "DisableEnvelope";
    protected static final String TAG_BASE = "AcIntercept.";
    private com.google.gson.b gson = new com.google.gson.b();

    public boolean isDebugSkipInterceptor(f0 f0Var) {
        String strA = f0Var.c.a(DEBUG_NEED_DISABLE_ENVELOPE);
        if (TextUtils.isEmpty(strA)) {
            return false;
        }
        return Boolean.valueOf(strA).booleanValue();
    }

    public boolean isIgnoreIntercept(f0 f0Var) {
        Class<? extends z>[] clsArrValue;
        AcIgnoreIntercept acIgnoreIntercept = (AcIgnoreIntercept) a8.e.t(f0Var, AcIgnoreIntercept.class);
        if (acIgnoreIntercept == null || (clsArrValue = acIgnoreIntercept.value()) == null || clsArrValue.length == 0) {
            return false;
        }
        return Arrays.asList(clsArrValue).contains(getClass());
    }

    public x7.a preParseResponse(k0 k0Var, Type type) {
        m0 m0Var;
        if (k0Var == null || (m0Var = k0Var.f12211g) == null) {
            return null;
        }
        try {
            BufferedSource bufferedSourceD = m0Var.d();
            bufferedSourceD.request(Long.MAX_VALUE);
            if (this.gson.d(bufferedSourceD.getBufferField().clone().readString(StandardCharsets.UTF_8), type) == null) {
                return null;
            }
            throw new ClassCastException();
        } catch (IOException e3) {
            throw new RuntimeException(e3);
        }
    }
}
