package com.heytap.nearx.tangramconfig.datasource;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.view.e;
import com.heytap.nearx.tangramconfig.BuildConfig;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010\u0007R\"\u0010 \u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b \u0010\"\"\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001d\u0010-\u001a\u0004\u0018\u00010\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b,\u0010\u001d¨\u0006."}, d2 = {"Lcom/heytap/nearx/tangramconfig/datasource/DirConfigSp;", "", "Landroid/content/Context;", "context", "", "spkey", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "", "isSupportMMKV$com_heytap_nearx_tangramconfig", "(Ljava/lang/String;)Z", "isSupportMMKV", "key", "defaultValue", "getBoolean", "(Ljava/lang/String;Z)Z", "value", "Lkotlin/n;", "putBoolean", "(Ljava/lang/String;Z)V", "", "getInt", "(Ljava/lang/String;I)I", "putInt", "(Ljava/lang/String;I)V", "remove", "(Ljava/lang/String;)V", "Ljava/io/File;", "getSpDir", "()Ljava/io/File;", "name", "clearSharePreferenceCache", "isKv", "Z", "()Z", "setKv", "(Z)V", "Landroid/content/SharedPreferences;", "spConfig$delegate", "Lkotlin/Lazy;", "getSpConfig", "()Landroid/content/SharedPreferences;", "spConfig", "sharedPreferenceDir$delegate", "getSharedPreferenceDir", "sharedPreferenceDir", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DirConfigSp {
    private boolean isKv;

    /* JADX INFO: renamed from: sharedPreferenceDir$delegate, reason: from kotlin metadata */
    private final Lazy sharedPreferenceDir;

    /* JADX INFO: renamed from: spConfig$delegate, reason: from kotlin metadata */
    private final Lazy spConfig;

    public DirConfigSp(final Context context, final String spkey) {
        j.g(context, "context");
        j.g(spkey, "spkey");
        this.spConfig = LazyKt.lazy(new sf.a() { // from class: com.heytap.nearx.tangramconfig.datasource.DirConfigSp$spConfig$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final SharedPreferences mo43invoke() {
                return context.getSharedPreferences(spkey, 0);
            }
        });
        this.isKv = false;
        this.sharedPreferenceDir = LazyKt.lazy(new sf.a() { // from class: com.heytap.nearx.tangramconfig.datasource.DirConfigSp$sharedPreferenceDir$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            private static final boolean invoke$lambda$0(File file) {
                return file.isDirectory() && j.b(file.getName(), DirConfig.SHARED_PREF);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final File mo43invoke() {
                if (!this.this$0.getIsKv()) {
                    return new File(context.getDataDir(), DirConfig.SHARED_PREF);
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(context.getDataDir().getPath());
                return new File(e.p(sb2, File.separator, "files"), DirConfig.MMKV_PREF);
            }
        });
    }

    private final File getSharedPreferenceDir() {
        return (File) this.sharedPreferenceDir.getValue();
    }

    private final SharedPreferences getSpConfig() {
        Object value = this.spConfig.getValue();
        j.f(value, "<get-spConfig>(...)");
        return (SharedPreferences) value;
    }

    public final void clearSharePreferenceCache(Context context, String name) {
        j.g(context, "context");
        j.g(name, "name");
        if (this.isKv) {
            return;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(name, 0).edit();
        editorEdit.clear();
        editorEdit.commit();
    }

    public final boolean getBoolean(String key, boolean defaultValue) {
        j.g(key, "key");
        if (this.isKv) {
            return false;
        }
        return getSpConfig().getBoolean(key, defaultValue);
    }

    public final int getInt(String key, int defaultValue) {
        j.g(key, "key");
        if (this.isKv) {
            return 0;
        }
        return getSpConfig().getInt(key, defaultValue);
    }

    public final File getSpDir() {
        return getSharedPreferenceDir();
    }

    /* JADX INFO: renamed from: isKv, reason: from getter */
    public final boolean getIsKv() {
        return this.isKv;
    }

    public final boolean isSupportMMKV$com_heytap_nearx_tangramconfig(String spkey) {
        j.g(spkey, "spkey");
        return true;
    }

    public final void putBoolean(String key, boolean value) {
        j.g(key, "key");
        if (this.isKv) {
            return;
        }
        getSpConfig().edit().putBoolean(key, value).apply();
    }

    public final void putInt(String key, int value) {
        j.g(key, "key");
        if (this.isKv) {
            return;
        }
        getSpConfig().edit().putInt(key, value).apply();
    }

    public final void remove(String key) {
        j.g(key, "key");
        if (this.isKv) {
            return;
        }
        getSpConfig().edit().remove(key).apply();
    }

    public final void setKv(boolean z10) {
        this.isKv = z10;
    }
}
