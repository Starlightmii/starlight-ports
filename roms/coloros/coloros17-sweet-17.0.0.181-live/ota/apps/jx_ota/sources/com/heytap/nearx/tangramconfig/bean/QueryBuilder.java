package com.heytap.nearx.tangramconfig.bean;

import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.TangramConfigCtrl;
import com.heytap.nearx.tangramconfig.impl.QueryExecutor;
import com.heytap.nearx.tangramconfig.observable.Observable;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.collections.o;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0006\u0018\u0000 02\u00020\u0001:\u00010B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\u00002\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0011¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0015\u001a\u00020\u00002\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0011¢\u0006\u0004\b\u0015\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0001¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001c\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010\u001f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001e\"\u0004\b\u0000\u0010\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a¢\u0006\u0004\b\u001f\u0010 J'\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a¢\u0006\u0004\b!\u0010\"J-\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001e0\u000b\"\u0004\b\u0000\u0010\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a¢\u0006\u0004\b#\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010)\u001a\u0006\u0012\u0002\b\u00030\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R \u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R \u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010-R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010/¨\u00061"}, d2 = {"Lcom/heytap/nearx/tangramconfig/bean/QueryBuilder;", "", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "cloudConfig", "", Fields.CONFIG_CODE, "<init>", "(Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;Ljava/lang/String;)V", "R", "realQuery", "()Ljava/lang/Object;", "Lcom/heytap/nearx/tangramconfig/observable/Observable;", "realObservable", "()Lcom/heytap/nearx/tangramconfig/observable/Observable;", "Lkotlin/n;", "checkDefaultValue", "()V", "", "condition", "where", "(Ljava/util/Map;)Lcom/heytap/nearx/tangramconfig/bean/QueryBuilder;", "whereLike", "value", "defaultValue", "(Ljava/lang/Object;)Lcom/heytap/nearx/tangramconfig/bean/QueryBuilder;", "T", "Ljava/lang/Class;", "entityClass", "query", "(Ljava/lang/Class;)Ljava/lang/Object;", "", "queryList", "(Ljava/lang/Class;)Ljava/util/List;", "observable", "(Ljava/lang/Class;)Lcom/heytap/nearx/tangramconfig/observable/Observable;", "observableList", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "Ljava/lang/String;", "Ljava/lang/reflect/Type;", "collectionType", "Ljava/lang/reflect/Type;", "entityType", "Ljava/lang/Class;", "", "queryMap", "Ljava/util/Map;", "queryLike", "Ljava/lang/Object;", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class QueryBuilder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final TangramConfigCtrl cloudConfig;
    private Type collectionType;
    private final String configCode;
    private Object defaultValue;
    private Class<?> entityType;
    private final Map<String, String> queryLike;
    private final Map<String, String> queryMap;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001d\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0000¢\u0006\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/heytap/nearx/tangramconfig/bean/QueryBuilder$Companion;", "", "()V", "from", "Lcom/heytap/nearx/tangramconfig/bean/QueryBuilder;", "cloudConfig", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", Fields.CONFIG_CODE, "", "from$com_heytap_nearx_tangramconfig", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final QueryBuilder from$com_heytap_nearx_tangramconfig(TangramConfigCtrl cloudConfig, String configCode) {
            j.g(cloudConfig, "cloudConfig");
            j.g(configCode, "configCode");
            return new QueryBuilder(cloudConfig, configCode, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ QueryBuilder(TangramConfigCtrl tangramConfigCtrl, String str, f fVar) {
        this(tangramConfigCtrl, str);
    }

    private final void checkDefaultValue() {
        Object obj = this.defaultValue;
        if (obj == null) {
            return;
        }
        if (this.collectionType == null) {
            j.d(obj);
            if (obj.getClass().isAssignableFrom(this.entityType)) {
                return;
            }
            throw new IllegalArgumentException(("QueryParams -> DefaultValue Error: " + this.defaultValue + " must be typeOf " + this.entityType).toString());
        }
        if (!(obj instanceof List)) {
            throw new IllegalArgumentException(("QueryParams -> DefaultValue Error: " + this.defaultValue + " must be typeOf " + this.collectionType).toString());
        }
        j.e(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
        List list = (List) obj;
        if (list.isEmpty()) {
            return;
        }
        Object objA0 = n.A0(list);
        j.d(objA0);
        if (objA0.getClass().isAssignableFrom(this.entityType)) {
            return;
        }
        throw new IllegalArgumentException(("QueryParams -> DefaultValue Error: " + this.defaultValue + " must be typeOf List<" + this.entityType + '>').toString());
    }

    private final <R> Observable<R> realObservable() {
        QueryExecutor queryExecutorNewQuery = QueryExecutor.INSTANCE.newQuery(this.cloudConfig, this.configCode, true);
        String str = this.configCode;
        Map<String, String> map = this.queryMap;
        Map<String, String> map2 = this.queryLike;
        Object obj = this.defaultValue;
        Class<?> cls = Observable.INSTANCE.getClass();
        Type type = this.collectionType;
        if (type == null) {
            type = this.entityType;
        }
        Object objQueryEntities$default = QueryExecutor.queryEntities$default(queryExecutorNewQuery, new EntityQueryParams(str, map, map2, obj, null, o.s0(cls, type, this.entityType), 16, null), null, 2, null);
        j.d(objQueryEntities$default);
        return (Observable) objQueryEntities$default;
    }

    private final <R> R realQuery() {
        QueryExecutor queryExecutorNewQuery$default = QueryExecutor.Companion.newQuery$default(QueryExecutor.INSTANCE, this.cloudConfig, this.configCode, false, 4, null);
        Type type = this.collectionType;
        if (type == null) {
            type = this.entityType;
        }
        return (R) QueryExecutor.queryEntities$default(queryExecutorNewQuery$default, new EntityQueryParams(this.configCode, this.queryMap, this.queryLike, this.defaultValue, null, o.s0(type, type, this.entityType), 16, null), null, 2, null);
    }

    public final QueryBuilder defaultValue(Object value) {
        j.g(value, "value");
        this.defaultValue = value;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> Observable<T> observable(Class<T> entityClass) {
        j.g(entityClass, "entityClass");
        this.entityType = entityClass;
        checkDefaultValue();
        return realObservable();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> Observable<List<T>> observableList(Class<T> entityClass) {
        j.g(entityClass, "entityClass");
        this.collectionType = List.class;
        this.entityType = entityClass;
        checkDefaultValue();
        return realObservable();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T query(Class<T> entityClass) {
        j.g(entityClass, "entityClass");
        this.entityType = entityClass;
        checkDefaultValue();
        return (T) realQuery();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> List<T> queryList(Class<T> entityClass) {
        j.g(entityClass, "entityClass");
        this.collectionType = List.class;
        this.entityType = entityClass;
        checkDefaultValue();
        return (List) realQuery();
    }

    public final QueryBuilder where(Map<String, String> condition) {
        j.g(condition, "condition");
        this.queryMap.putAll(condition);
        return this;
    }

    public final QueryBuilder whereLike(Map<String, String> condition) {
        j.g(condition, "condition");
        this.queryLike.putAll(condition);
        return this;
    }

    private QueryBuilder(TangramConfigCtrl tangramConfigCtrl, String str) {
        this.cloudConfig = tangramConfigCtrl;
        this.configCode = str;
        this.entityType = Object.class;
        this.queryMap = new ConcurrentHashMap();
        this.queryLike = new ConcurrentHashMap();
    }
}
