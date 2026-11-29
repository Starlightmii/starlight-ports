package com.heytap.nearx.tangramconfig.bean;

import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.n;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0004\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u001d\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u001c\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u001c\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u001c\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001bJ\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003¢\u0006\u0004\b \u0010!Jx\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00042\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00042\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0019J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u0019R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u0010\u001bR#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010.\u001a\u0004\b0\u0010\u001bR$\u0010\u0007\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u00101\u001a\u0004\b2\u0010\u001e\"\u0004\b3\u00104R#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b5\u0010\u001bR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u00106\u001a\u0004\b7\u0010!¨\u00068"}, d2 = {"Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;", "", "", Fields.CONFIG_CODE, "", "queryMap", "queryLike", "defaultValue", "extInfo", "", "Ljava/lang/reflect/Type;", "entityType", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Object;Ljava/util/Map;Ljava/util/List;)V", "resultType", "()Ljava/lang/reflect/Type;", "key", "value", "Lkotlin/n;", "appendParam", "(Ljava/lang/String;Ljava/lang/String;)V", "appendLikeParam", "extParam", "(Ljava/lang/String;Ljava/lang/Object;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/Map;", "component3", "component4", "()Ljava/lang/Object;", "component5", "component6", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Object;Ljava/util/Map;Ljava/util/List;)Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getConfigCode", "Ljava/util/Map;", "getQueryMap", "getQueryLike", "Ljava/lang/Object;", "getDefaultValue", "setDefaultValue", "(Ljava/lang/Object;)V", "getExtInfo", "Ljava/util/List;", "getEntityType", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class EntityQueryParams {
    private final String configCode;
    private Object defaultValue;
    private final List<Type> entityType;
    private final Map<String, Object> extInfo;
    private final Map<String, String> queryLike;
    private final Map<String, String> queryMap;

    /* JADX WARN: Multi-variable type inference failed */
    public EntityQueryParams(String configCode, Map<String, String> queryMap, Map<String, String> queryLike, Object obj, Map<String, Object> extInfo, List<? extends Type> entityType) {
        j.g(configCode, "configCode");
        j.g(queryMap, "queryMap");
        j.g(queryLike, "queryLike");
        j.g(extInfo, "extInfo");
        j.g(entityType, "entityType");
        this.configCode = configCode;
        this.queryMap = queryMap;
        this.queryLike = queryLike;
        this.defaultValue = obj;
        this.extInfo = extInfo;
        this.entityType = entityType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EntityQueryParams copy$default(EntityQueryParams entityQueryParams, String str, Map map, Map map2, Object obj, Map map3, List list, int i9, Object obj2) {
        if ((i9 & 1) != 0) {
            str = entityQueryParams.configCode;
        }
        if ((i9 & 2) != 0) {
            map = entityQueryParams.queryMap;
        }
        Map map4 = map;
        if ((i9 & 4) != 0) {
            map2 = entityQueryParams.queryLike;
        }
        Map map5 = map2;
        if ((i9 & 8) != 0) {
            obj = entityQueryParams.defaultValue;
        }
        Object obj3 = obj;
        if ((i9 & 16) != 0) {
            map3 = entityQueryParams.extInfo;
        }
        Map map6 = map3;
        if ((i9 & 32) != 0) {
            list = entityQueryParams.entityType;
        }
        return entityQueryParams.copy(str, map4, map5, obj3, map6, list);
    }

    public final void appendLikeParam(String key, String value) {
        j.g(key, "key");
        j.g(value, "value");
        this.queryLike.put(key, value);
    }

    public final void appendParam(String key, String value) {
        j.g(key, "key");
        j.g(value, "value");
        this.queryMap.put(key, value);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConfigCode() {
        return this.configCode;
    }

    public final Map<String, String> component2() {
        return this.queryMap;
    }

    public final Map<String, String> component3() {
        return this.queryLike;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Object getDefaultValue() {
        return this.defaultValue;
    }

    public final Map<String, Object> component5() {
        return this.extInfo;
    }

    public final List<Type> component6() {
        return this.entityType;
    }

    public final EntityQueryParams copy(String configCode, Map<String, String> queryMap, Map<String, String> queryLike, Object defaultValue, Map<String, Object> extInfo, List<? extends Type> entityType) {
        j.g(configCode, "configCode");
        j.g(queryMap, "queryMap");
        j.g(queryLike, "queryLike");
        j.g(extInfo, "extInfo");
        j.g(entityType, "entityType");
        return new EntityQueryParams(configCode, queryMap, queryLike, defaultValue, extInfo, entityType);
    }

    public final Type entityType() {
        return (Type) n.E0(this.entityType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntityQueryParams)) {
            return false;
        }
        EntityQueryParams entityQueryParams = (EntityQueryParams) other;
        return j.b(this.configCode, entityQueryParams.configCode) && j.b(this.queryMap, entityQueryParams.queryMap) && j.b(this.queryLike, entityQueryParams.queryLike) && j.b(this.defaultValue, entityQueryParams.defaultValue) && j.b(this.extInfo, entityQueryParams.extInfo) && j.b(this.entityType, entityQueryParams.entityType);
    }

    public final void extParam(String key, Object value) {
        j.g(key, "key");
        j.g(value, "value");
        this.extInfo.put(key, value);
    }

    public final String getConfigCode() {
        return this.configCode;
    }

    public final Object getDefaultValue() {
        return this.defaultValue;
    }

    public final List<Type> getEntityType() {
        return this.entityType;
    }

    public final Map<String, Object> getExtInfo() {
        return this.extInfo;
    }

    public final Map<String, String> getQueryLike() {
        return this.queryLike;
    }

    public final Map<String, String> getQueryMap() {
        return this.queryMap;
    }

    public int hashCode() {
        int iHashCode = (this.queryLike.hashCode() + ((this.queryMap.hashCode() + (this.configCode.hashCode() * 31)) * 31)) * 31;
        Object obj = this.defaultValue;
        return this.entityType.hashCode() + ((this.extInfo.hashCode() + ((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31)) * 31);
    }

    public final Type resultType() {
        return this.entityType.get(1);
    }

    public final void setDefaultValue(Object obj) {
        this.defaultValue = obj;
    }

    public String toString() {
        return "EntityQueryParams(configCode=" + this.configCode + ", queryMap=" + this.queryMap + ", queryLike=" + this.queryLike + ", defaultValue=" + this.defaultValue + ", extInfo=" + this.extInfo + ", entityType=" + this.entityType + ')';
    }

    public EntityQueryParams(String str, Map map, Map map2, Object obj, Map map3, List list, int i9, f fVar) {
        this(str, (i9 & 2) != 0 ? new ConcurrentHashMap() : map, (i9 & 4) != 0 ? new ConcurrentHashMap() : map2, (i9 & 8) != 0 ? null : obj, (i9 & 16) != 0 ? new ConcurrentHashMap() : map3, (i9 & 32) != 0 ? EmptyList.INSTANCE : list);
    }
}
