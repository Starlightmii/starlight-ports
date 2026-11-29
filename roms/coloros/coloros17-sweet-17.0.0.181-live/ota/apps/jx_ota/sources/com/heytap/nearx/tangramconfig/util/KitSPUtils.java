package com.heytap.nearx.tangramconfig.util;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.view.e;
import com.heytap.nearx.tangramconfig.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\"\u0010 \u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b \u0010\"\"\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/heytap/nearx/tangramconfig/util/KitSPUtils;", "", "<init>", "()V", "", "spkey", "", "isSupportMMKV$com_heytap_nearx_tangramconfig", "(Ljava/lang/String;)Z", "isSupportMMKV", "Landroid/content/Context;", "context", "Lkotlin/n;", "init", "(Landroid/content/Context;)V", "key", "value", "updateSpString", "(Ljava/lang/String;Ljava/lang/String;)V", "getSpString", "(Ljava/lang/String;)Ljava/lang/String;", "", "updateSpLong", "(Ljava/lang/String;J)V", "defaultValue", "getSpLong", "(Ljava/lang/String;J)J", "sharePreferenceKey", "Ljava/lang/String;", "Landroid/content/SharedPreferences;", "spConfig", "Landroid/content/SharedPreferences;", "isKv", "Z", "()Z", "setKv", "(Z)V", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class KitSPUtils {
    private static boolean isKv;
    private static SharedPreferences spConfig;
    public static final KitSPUtils INSTANCE = new KitSPUtils();
    private static final String sharePreferenceKey = "kitcommon";

    private KitSPUtils() {
    }

    public static /* synthetic */ long getSpLong$default(KitSPUtils kitSPUtils, String str, long j2, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            j2 = 0;
        }
        return kitSPUtils.getSpLong(str, j2);
    }

    public final long getSpLong(String key, long defaultValue) {
        j.g(key, "key");
        if (isKv) {
            return 0L;
        }
        SharedPreferences sharedPreferences = spConfig;
        if (sharedPreferences == null) {
            return defaultValue;
        }
        if (sharedPreferences == null) {
            j.n("spConfig");
            throw null;
        }
        if (sharedPreferences != null) {
            return sharedPreferences.getLong(key, defaultValue);
        }
        j.n("spConfig");
        throw null;
    }

    public final String getSpString(String key) {
        SharedPreferences sharedPreferences;
        j.g(key, "key");
        if (isKv || (sharedPreferences = spConfig) == null) {
            return "";
        }
        if (sharedPreferences == null) {
            j.n("spConfig");
            throw null;
        }
        if (sharedPreferences != null) {
            return sharedPreferences.getString(key, "");
        }
        j.n("spConfig");
        throw null;
    }

    public final void init(Context context) {
        j.g(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(String.valueOf(sharePreferenceKey), 4);
        j.f(sharedPreferences, "context.getSharedPrefere…ntext.MODE_MULTI_PROCESS)");
        spConfig = sharedPreferences;
        isKv = false;
    }

    public final boolean isKv() {
        return isKv;
    }

    public final boolean isSupportMMKV$com_heytap_nearx_tangramconfig(String spkey) {
        j.g(spkey, "spkey");
        return true;
    }

    public final void setKv(boolean z10) {
        isKv = z10;
    }

    public final void updateSpLong(String key, long value) {
        SharedPreferences sharedPreferences;
        j.g(key, "key");
        if (!isKv && (sharedPreferences = spConfig) != null) {
            if (sharedPreferences == null) {
                j.n("spConfig");
                throw null;
            }
            if (sharedPreferences == null) {
                j.n("spConfig");
                throw null;
            }
            sharedPreferences.edit().putLong(key, value).apply();
        }
        LogUtils.d$default(LogUtils.INSTANCE, "updateSpLong", "update sp data. {" + key + " -> " + value + "} ", null, new Object[0], 4, null);
    }

    public final void updateSpString(String key, String value) {
        SharedPreferences sharedPreferences;
        j.g(key, "key");
        j.g(value, "value");
        if (!isKv && (sharedPreferences = spConfig) != null) {
            if (sharedPreferences == null) {
                j.n("spConfig");
                throw null;
            }
            if (sharedPreferences == null) {
                j.n("spConfig");
                throw null;
            }
            sharedPreferences.edit().putString(key, value).apply();
        }
        LogUtils.d$default(LogUtils.INSTANCE, "updateSpStr", e.m("update sp data. {", key, " -> ", value, "} "), null, new Object[0], 4, null);
    }
}
