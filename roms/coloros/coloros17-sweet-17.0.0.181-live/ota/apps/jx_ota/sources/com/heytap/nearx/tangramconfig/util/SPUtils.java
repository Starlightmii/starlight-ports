package com.heytap.nearx.tangramconfig.util;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.view.e;
import com.heytap.nearx.tangramconfig.BuildConfig;
import dc.a;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010!\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020 ¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b%\u0010&R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010'R\u0014\u0010(\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\"\u0010-\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/\"\u0004\b0\u00101¨\u00062"}, d2 = {"Lcom/heytap/nearx/tangramconfig/util/SPUtils;", "", "<init>", "()V", "", "spkey", "", "isSupportMMKV$com_heytap_nearx_tangramconfig", "(Ljava/lang/String;)Z", "isSupportMMKV", "Landroid/content/Context;", "context", "spSuffix", "Lkotlin/n;", "init", "(Landroid/content/Context;Ljava/lang/String;)V", "key", "", "value", "updateSpInt", "(Ljava/lang/String;I)V", "defaultValue", "getSpInt", "(Ljava/lang/String;I)I", "updateSpString", "(Ljava/lang/String;Ljava/lang/String;)V", "getSpString", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "updateSpBoolean", "(Ljava/lang/String;Z)V", "getSpBoolean", "(Ljava/lang/String;Z)Z", "", "updateSpLong", "(Ljava/lang/String;J)V", "getSpLong", "(Ljava/lang/String;J)J", "clearSpByKey", "(Ljava/lang/String;)V", "Landroid/content/Context;", "sharePreferenceKey", "Ljava/lang/String;", "Landroid/content/SharedPreferences;", "spConfig", "Landroid/content/SharedPreferences;", "isKv", "Z", "()Z", "setKv", "(Z)V", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SPUtils {
    private static Context context;
    private static boolean isKv;
    private static SharedPreferences spConfig;
    public static final SPUtils INSTANCE = new SPUtils();
    private static final String sharePreferenceKey = "common";

    private SPUtils() {
    }

    public static /* synthetic */ boolean getSpBoolean$default(SPUtils sPUtils, String str, boolean z10, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            z10 = false;
        }
        return sPUtils.getSpBoolean(str, z10);
    }

    public static /* synthetic */ int getSpInt$default(SPUtils sPUtils, String str, int i9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i9 = 0;
        }
        return sPUtils.getSpInt(str, i9);
    }

    public static /* synthetic */ long getSpLong$default(SPUtils sPUtils, String str, long j2, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            j2 = 0;
        }
        return sPUtils.getSpLong(str, j2);
    }

    public static /* synthetic */ String getSpString$default(SPUtils sPUtils, String str, String str2, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            str2 = "";
        }
        return sPUtils.getSpString(str, str2);
    }

    public final void clearSpByKey(String key) {
        j.g(key, "key");
        SharedPreferences sharedPreferences = spConfig;
        if (sharedPreferences == null) {
            j.n("spConfig");
            throw null;
        }
        sharedPreferences.edit().remove(key).apply();
        LogUtils.d$default(LogUtils.INSTANCE, "clearSpByKey", a.u("update sp data. {", key, "} "), null, new Object[0], 4, null);
    }

    public final boolean getSpBoolean(String key, boolean defaultValue) {
        j.g(key, "key");
        SharedPreferences sharedPreferences = spConfig;
        if (sharedPreferences != null) {
            return sharedPreferences.getBoolean(key, defaultValue);
        }
        j.n("spConfig");
        throw null;
    }

    public final int getSpInt(String key, int defaultValue) {
        j.g(key, "key");
        SharedPreferences sharedPreferences = spConfig;
        if (sharedPreferences != null) {
            return sharedPreferences.getInt(key, defaultValue);
        }
        j.n("spConfig");
        throw null;
    }

    public final long getSpLong(String key, long defaultValue) {
        j.g(key, "key");
        if (isKv) {
            return 0L;
        }
        SharedPreferences sharedPreferences = spConfig;
        if (sharedPreferences != null) {
            return sharedPreferences.getLong(key, defaultValue);
        }
        j.n("spConfig");
        throw null;
    }

    public final String getSpString(String key, String defaultValue) {
        j.g(key, "key");
        j.g(defaultValue, "defaultValue");
        if (isKv) {
            return "";
        }
        SharedPreferences sharedPreferences = spConfig;
        if (sharedPreferences != null) {
            return sharedPreferences.getString(key, defaultValue);
        }
        j.n("spConfig");
        throw null;
    }

    public final void init(Context context2, String spSuffix) {
        j.g(context2, "context");
        j.g(spSuffix, "spSuffix");
        context = context2;
        KitSPUtils.INSTANCE.init(context2);
        SharedPreferences sharedPreferences = context2.getSharedPreferences(sharePreferenceKey + '-' + spSuffix, 0);
        j.f(sharedPreferences, "context.getSharedPrefere…x\", Context.MODE_PRIVATE)");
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

    public final void updateSpBoolean(String key, boolean value) {
        j.g(key, "key");
        SharedPreferences sharedPreferences = spConfig;
        if (sharedPreferences == null) {
            j.n("spConfig");
            throw null;
        }
        sharedPreferences.edit().putBoolean(key, value).apply();
        LogUtils.d$default(LogUtils.INSTANCE, "updateSpBoolean", "update sp data. {" + key + " -> " + value + "} ", null, new Object[0], 4, null);
    }

    public final void updateSpInt(String key, int value) {
        j.g(key, "key");
        SharedPreferences sharedPreferences = spConfig;
        if (sharedPreferences == null) {
            j.n("spConfig");
            throw null;
        }
        sharedPreferences.edit().putInt(key, value).apply();
        LogUtils.d$default(LogUtils.INSTANCE, "updateSpInt", "update sp data. {" + key + " -> " + value + "} ", null, new Object[0], 4, null);
    }

    public final void updateSpLong(String key, long value) {
        j.g(key, "key");
        if (!isKv) {
            SharedPreferences sharedPreferences = spConfig;
            if (sharedPreferences == null) {
                j.n("spConfig");
                throw null;
            }
            sharedPreferences.edit().putLong(key, value).apply();
        }
        LogUtils.d$default(LogUtils.INSTANCE, "updateSpLong", "update sp data. {" + key + " -> " + value + "} ", null, new Object[0], 4, null);
    }

    public final void updateSpString(String key, String value) {
        j.g(key, "key");
        j.g(value, "value");
        if (!isKv) {
            SharedPreferences sharedPreferences = spConfig;
            if (sharedPreferences == null) {
                j.n("spConfig");
                throw null;
            }
            sharedPreferences.edit().putString(key, value).apply();
        }
        LogUtils.d$default(LogUtils.INSTANCE, "updateSpStr", e.m("update sp data. {", key, " -> ", value, "} "), null, new Object[0], 4, null);
    }
}
