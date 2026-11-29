package com.heytap.nearx.tangramconfig.api;

import android.content.Context;
import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.bean.ConfigTrace;
import com.heytap.nearx.tangramconfig.bean.EntityQueryParams;
import com.heytap.nearx.tangramconfig.impl.EntityDBProvider;
import com.heytap.nearx.tangramconfig.impl.EntityFileProvider;
import com.heytap.nearx.tangramconfig.impl.EntityPluginFileProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\bf\u0018\u0000 \u0013*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\u0013\u0014J\u000f\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0006H&¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/heytap/nearx/tangramconfig/api/EntityProvider;", "T", "", "", "hasInit", "()Z", "", "configId", "", BRPluginConfig.VERSION, "moduleName", "Lkotlin/n;", "onConfigChanged", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;", "queryParams", "", "queryEntities", "(Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;)Ljava/util/List;", "Companion", "Factory", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface EntityProvider<T> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/nearx/tangramconfig/api/EntityProvider$Companion;", "", "()V", "DEFALUT", "Lcom/heytap/nearx/tangramconfig/api/EntityProvider$Factory;", "getDEFALUT", "()Lcom/heytap/nearx/tangramconfig/api/EntityProvider$Factory;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Factory<Object> DEFALUT = new Factory<Object>() { // from class: com.heytap.nearx.tangramconfig.api.EntityProvider$Companion$DEFALUT$1
            @Override // com.heytap.nearx.tangramconfig.api.EntityProvider.Factory
            public EntityProvider<Object> newEntityProvider(Context context, ConfigTrace configTrace) {
                j.g(context, "context");
                j.g(configTrace, "configTrace");
                int configType = configTrace.getConfigType();
                if (configType == 1) {
                    return new EntityDBProvider(context, configTrace);
                }
                if (configType != 2) {
                    return configType != 3 ? new EntityDBProvider(context, configTrace) : new EntityPluginFileProvider(configTrace);
                }
                return new EntityFileProvider(configTrace);
            }
        };

        private Companion() {
        }

        public final Factory<Object> getDEFALUT() {
            return DEFALUT;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J\u001e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/heytap/nearx/tangramconfig/api/EntityProvider$Factory;", "T", "", "newEntityProvider", "Lcom/heytap/nearx/tangramconfig/api/EntityProvider;", "context", "Landroid/content/Context;", "configTrace", "Lcom/heytap/nearx/tangramconfig/bean/ConfigTrace;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface Factory<T> {
        EntityProvider<T> newEntityProvider(Context context, ConfigTrace configTrace);
    }

    boolean hasInit();

    void onConfigChanged(String configId, int version, String moduleName);

    List<T> queryEntities(EntityQueryParams queryParams);
}
