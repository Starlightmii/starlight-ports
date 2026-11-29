package com.oplus.systemui.plugins.shared.utils;

import android.content.Context;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.Hc;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    public static final String a(Context hostContext, String key, String assetName) {
        Object objA;
        Object objPutIfAbsent;
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(assetName, "assetName");
        ConcurrentHashMap concurrentHashMap = a;
        Object concurrentHashMap2 = concurrentHashMap.get(key);
        if (concurrentHashMap2 == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(key, (concurrentHashMap2 = new ConcurrentHashMap()))) != null) {
            concurrentHashMap2 = objPutIfAbsent;
        }
        ConcurrentHashMap concurrentHashMap3 = (ConcurrentHashMap) concurrentHashMap2;
        String str = (String) concurrentHashMap3.get(assetName);
        if (str != null) {
            return str;
        }
        try {
            InputStream inputStreamOpen = hostContext.getAssets().open(assetName);
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), 8192);
            try {
                objA = Hc.x(bufferedReader);
                bufferedReader.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC0423o8.g(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            objA = kotlin.b.a(th3);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            o.B("Template", "LottieCacheUtil", com.heytap.log.a.h("Failed to load lottie file: ", assetName, ", error: ", thA.getMessage()), 8);
        }
        if (objA instanceof Result.Failure) {
            objA = null;
        }
        String str2 = (String) objA;
        if (str2 == null) {
            return null;
        }
        Intrinsics.checkNotNull(concurrentHashMap3);
        concurrentHashMap3.put(assetName, str2);
        return str2;
    }
}
