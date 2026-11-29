package com.heytap.nearx.tangramconfig.impl;

import androidx.view.e;
import com.heytap.common.Logger;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.TangramConfigCtrl;
import com.heytap.nearx.tangramconfig.api.EntityConverter;
import com.heytap.nearx.tangramconfig.api.EntityProvider;
import com.heytap.nearx.tangramconfig.api.QueryConverter;
import com.heytap.nearx.tangramconfig.bean.CoreEntity;
import com.heytap.nearx.tangramconfig.bean.EntityQueryParams;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.p;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u0000 (*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001(B\u0019\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r\"\u0004\b\u0001\u0010\u00012\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0014\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0019\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0001\u0010\u00162\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001b\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0001\u0010\u00162\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0004¢\u0006\u0004\b\u001b\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u00058\u0004X\u0084\u0004¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010&\u001a\u0006\u0012\u0002\b\u00030%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/heytap/nearx/tangramconfig/impl/QueryExecutor;", "T", "", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "cloudConfig", "", Fields.CONFIG_CODE, "<init>", "(Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;Ljava/lang/String;)V", "Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;", "queryParams", "Ljava/lang/Class;", "entityClass", "Lcom/heytap/nearx/tangramconfig/api/EntityConverter;", "entityConverter", "(Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;Ljava/lang/Class;)Lcom/heytap/nearx/tangramconfig/api/EntityConverter;", "queryConverter", "", "queryMap", "Lkotlin/n;", "convertQueryParams", "(Ljava/lang/Object;Ljava/util/Map;)V", "R", "Lcom/heytap/nearx/tangramconfig/impl/IDataWrapper;", "adapter", "queryEntities", "(Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;Lcom/heytap/nearx/tangramconfig/impl/IDataWrapper;)Ljava/lang/Object;", "realQuery", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "Ljava/lang/String;", "getConfigCode", "()Ljava/lang/String;", "TAG", "getTAG", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isQueryConverted", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lcom/heytap/nearx/tangramconfig/api/EntityProvider;", "entityProvider", "Lcom/heytap/nearx/tangramconfig/api/EntityProvider;", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public class QueryExecutor<T> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String TAG;
    private final TangramConfigCtrl cloudConfig;
    private final String configCode;
    private final EntityProvider<?> entityProvider;
    private final AtomicBoolean isQueryConverted;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0001\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/nearx/tangramconfig/impl/QueryExecutor$Companion;", "", "()V", "newQuery", "Lcom/heytap/nearx/tangramconfig/impl/QueryExecutor;", "T", "cloudConfig", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", Fields.CONFIG_CODE, "", "async", "", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public static /* synthetic */ QueryExecutor newQuery$default(Companion companion, TangramConfigCtrl tangramConfigCtrl, String str, boolean z10, int i9, Object obj) {
            if ((i9 & 4) != 0) {
                z10 = false;
            }
            return companion.newQuery(tangramConfigCtrl, str, z10);
        }

        public final <T> QueryExecutor<T> newQuery(TangramConfigCtrl cloudConfig, String configCode, boolean async) {
            j.g(cloudConfig, "cloudConfig");
            j.g(configCode, "configCode");
            return async ? new ObservableQueryExecutor(cloudConfig, configCode) : new QueryExecutor<>(cloudConfig, configCode);
        }

        private Companion() {
        }
    }

    public QueryExecutor(TangramConfigCtrl cloudConfig, String configCode) {
        j.g(cloudConfig, "cloudConfig");
        j.g(configCode, "configCode");
        this.cloudConfig = cloudConfig;
        this.configCode = configCode;
        this.TAG = "Observable[" + configCode + ']';
        this.isQueryConverted = new AtomicBoolean(false);
        EntityProvider<?> entityProviderNewEntityProvider$com_heytap_nearx_tangramconfig$default = TangramConfigCtrl.newEntityProvider$com_heytap_nearx_tangramconfig$default(cloudConfig, configCode, cloudConfig.getConfigsCodeType(configCode), false, 4, null);
        j.e(entityProviderNewEntityProvider$com_heytap_nearx_tangramconfig$default, "null cannot be cast to non-null type com.heytap.nearx.tangramconfig.api.EntityProvider<kotlin.Any>");
        this.entityProvider = entityProviderNewEntityProvider$com_heytap_nearx_tangramconfig$default;
    }

    private final void convertQueryParams(Object queryConverter, Map<String, String> queryMap) {
        if (queryMap == null || queryMap.isEmpty() || !(queryConverter instanceof QueryConverter)) {
            return;
        }
        Map<? extends String, ? extends String> map = (Map) ((QueryConverter) queryConverter).convertQuery(queryMap);
        queryMap.clear();
        queryMap.putAll(map);
    }

    private final <T> EntityConverter<T, Object> entityConverter(EntityQueryParams queryParams, Class<T> entityClass) {
        Map<String, String> queryLike;
        EntityConverter<T, Object> entityConverter = this.cloudConfig.entityConverter(entityClass, queryParams.entityType());
        Map<String, String> queryMap = queryParams.getQueryMap();
        if (((queryMap != null && !queryMap.isEmpty()) || ((queryLike = queryParams.getQueryLike()) != null && !queryLike.isEmpty())) && !this.isQueryConverted.get()) {
            convertQueryParams(entityConverter, queryParams.getQueryMap());
            convertQueryParams(entityConverter, queryParams.getQueryLike());
            this.isQueryConverted.set(true);
        }
        return entityConverter;
    }

    public static /* synthetic */ Object queryEntities$default(QueryExecutor queryExecutor, EntityQueryParams entityQueryParams, IDataWrapper iDataWrapper, int i9, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: queryEntities");
        }
        if ((i9 & 2) != 0) {
            iDataWrapper = IDataWrapper.INSTANCE.getDefault$com_heytap_nearx_tangramconfig();
        }
        return queryExecutor.queryEntities(entityQueryParams, iDataWrapper);
    }

    public final String getConfigCode() {
        return this.configCode;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public <R> R queryEntities(EntityQueryParams queryParams, IDataWrapper adapter) {
        j.g(queryParams, "queryParams");
        j.g(adapter, "adapter");
        return (R) realQuery(queryParams, adapter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v5, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object, java.util.List] */
    public final <R> R realQuery(EntityQueryParams queryParams, IDataWrapper adapter) {
        ?? QueryEntities;
        Object objConvert;
        j.g(queryParams, "queryParams");
        j.g(adapter, "adapter");
        try {
            EntityProvider<?> entityProvider = this.entityProvider;
            if (entityProvider instanceof EntityDBProvider) {
                EntityConverter<T, Object> entityConverter = entityConverter(queryParams, CoreEntity.class);
                List<CoreEntity> listQueryEntities = ((EntityDBProvider) this.entityProvider).queryEntities(queryParams);
                j.g(listQueryEntities, "<this>");
                ArrayList<Object> arrayList = new ArrayList();
                for (T t4 : listQueryEntities) {
                    if (t4 != null) {
                        arrayList.add(t4);
                    }
                }
                QueryEntities = new ArrayList(p.u0(arrayList));
                for (Object obj : arrayList) {
                    if (entityConverter != null && (objConvert = entityConverter.convert(obj)) != null) {
                        obj = objConvert;
                    }
                    QueryEntities.add(obj);
                }
            } else if (entityProvider instanceof EntityPluginFileProvider) {
                QueryEntities = ((EntityPluginFileProvider) entityProvider).queryEntities(queryParams);
            } else {
                QueryEntities = entityProvider instanceof EntityFileProvider ? ((EntityFileProvider) entityProvider).queryEntities(queryParams) : EmptyList.INSTANCE;
            }
            Logger.i$default(this.cloudConfig.getLogger(), "Query[" + this.configCode + ']', '\n' + queryParams + ", \nEntityProvider：" + this.entityProvider.getClass().getSimpleName() + ", \nQueryResult：" + QueryEntities, null, null, 12, null);
            j.e(QueryEntities, "null cannot be cast to non-null type kotlin.collections.List<T of com.heytap.nearx.tangramconfig.impl.QueryExecutor.realQuery$lambda$1>");
            return (R) adapter.wrap(queryParams, QueryEntities);
        } catch (Exception e3) {
            Logger.e$default(this.cloudConfig.getLogger(), e.o(new StringBuilder("Query["), this.configCode, ']'), "query entities failed , reason is " + e3, null, null, 12, null);
            return (R) adapter.wrap(queryParams, EmptyList.INSTANCE);
        }
    }
}
