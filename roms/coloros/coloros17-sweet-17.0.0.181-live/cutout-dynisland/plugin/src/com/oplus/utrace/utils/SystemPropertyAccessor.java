package com.oplus.utrace.utils;

import android.util.Log;
import com.heytap.log.a;
import com.oplus.wrapper.os.SystemProperties;
import kotlin.Result;
import kotlin.b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class SystemPropertyAccessor {
    public static final SystemPropertyAccessor INSTANCE = new SystemPropertyAccessor();
    private static final String STRING_EMPTY = "";
    private static final String TAG = "UTrace.Lib.SystemPropertyAccessor";

    private SystemPropertyAccessor() {
    }

    public final String get(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            String str = SystemProperties.get(key, STRING_EMPTY);
            Intrinsics.checkNotNullExpressionValue(str, "get(key, STRING_EMPTY)");
            return str;
        } catch (Throwable th) {
            Throwable thA = Result.a(b.a(th));
            if (thA != null) {
                StringBuilder sbO = a.o("getString error key=", key, "! ");
                sbO.append(thA.getMessage());
                Log.e(TAG, sbO.toString());
            }
            return STRING_EMPTY;
        }
    }

    public final boolean getBoolean(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return SystemProperties.getBoolean(key, z);
        } catch (Throwable th) {
            Throwable thA = Result.a(b.a(th));
            if (thA != null) {
                StringBuilder sbO = a.o("getBoolean error key=", key, "! ");
                sbO.append(thA.getMessage());
                Log.e(TAG, sbO.toString());
            }
            return z;
        }
    }

    public final int getInt(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return SystemProperties.getInt(key, i);
        } catch (Throwable th) {
            Throwable thA = Result.a(b.a(th));
            if (thA != null) {
                StringBuilder sbO = a.o("getInt error key=", key, "! ");
                sbO.append(thA.getMessage());
                Log.e(TAG, sbO.toString());
            }
            return i;
        }
    }

    public final long getLong(String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return SystemProperties.getLong(key, j);
        } catch (Throwable th) {
            Throwable thA = Result.a(b.a(th));
            if (thA != null) {
                StringBuilder sbO = a.o("getLong error key=", key, "! ");
                sbO.append(thA.getMessage());
                Log.e(TAG, sbO.toString());
            }
            return j;
        }
    }

    public final String get(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            String str2 = SystemProperties.get(key, str);
            Intrinsics.checkNotNullExpressionValue(str2, "get(key, defValue)");
            return str2;
        } catch (Throwable th) {
            Throwable thA = Result.a(b.a(th));
            if (thA != null) {
                StringBuilder sbO = a.o("getString defValue error key=", key, "! ");
                sbO.append(thA.getMessage());
                Log.e(TAG, sbO.toString());
            }
            return str == null ? STRING_EMPTY : str;
        }
    }
}
