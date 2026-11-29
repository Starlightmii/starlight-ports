package com.heytap.nearx.tangramconfig.impl;

import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.TangramConfigCtrl;
import com.heytap.nearx.tangramconfig.api.EntityAdapter;
import com.heytap.nearx.tangramconfig.bean.EntityQueryParams;
import com.heytap.nearx.tangramconfig.bean.MethodParams;
import com.heytap.nearx.tangramconfig.observable.Observable;
import com.heytap.nearx.tangramconfig.proxy.ParameterHandler;
import com.heytap.nearx.tangramconfig.stat.Const;
import com.heytap.nearx.tangramconfig.util.UtilsKt;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.o;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0016\u0018\u0000 \u001e*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00032\u00020\u0004:\u0001\u001eB'\b\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ/\u0010\r\u001a\u0004\u0018\u00018\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016¢\u0006\u0002\u0010\u0015J\b\u0010\t\u001a\u00020\bH\u0016J3\u0010\u0016\u001a\u0004\u0018\u0001H\u0017\"\u0004\b\u0002\u0010\u0018\"\u0004\b\u0003\u0010\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u0002H\u0018\u0018\u00010\u001cH\u0016¢\u0006\u0002\u0010\u001dR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/heytap/nearx/tangramconfig/impl/EntitiesAdapterImpl;", "T", "R", "Lcom/heytap/nearx/tangramconfig/api/EntityAdapter;", "Lcom/heytap/nearx/tangramconfig/impl/IDataWrapper;", "ccfit", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "returnType", "Ljava/lang/reflect/Type;", "entityType", "isAsync", "", "(Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;Ljava/lang/reflect/Type;Ljava/lang/reflect/Type;Z)V", "adapt", "configId", "", "methodParams", "Lcom/heytap/nearx/tangramconfig/bean/MethodParams;", Constants.MessagerConstants.ARGS_KEY, "", "", "(Ljava/lang/String;Lcom/heytap/nearx/tangramconfig/bean/MethodParams;[Ljava/lang/Object;)Ljava/lang/Object;", "wrap", "ReturnT", "ResultT", "queryParams", "Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;", "queryList", "", "(Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;Ljava/util/List;)Ljava/lang/Object;", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public class EntitiesAdapterImpl<T, R> implements EntityAdapter<T, R>, IDataWrapper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final EntityAdapter.Factory FACTORY = new EntityAdapter.Factory() { // from class: com.heytap.nearx.tangramconfig.impl.EntitiesAdapterImpl$Companion$FACTORY$1
        @Override // com.heytap.nearx.tangramconfig.api.EntityAdapter.Factory
        public EntityAdapter<?, ?> get(Type returnType, Annotation[] annotations, TangramConfigCtrl cloudConfig) {
            j.g(returnType, "returnType");
            j.g(annotations, "annotations");
            j.g(cloudConfig, "cloudConfig");
            Class<?> rawType = UtilsKt.getRawType(returnType);
            if (!j.b(rawType, Observable.class)) {
                return new EntitiesAdapterImpl(cloudConfig, returnType, rawType, false);
            }
            if (returnType instanceof ParameterizedType) {
                return new EntitiesAdapterImpl(cloudConfig, returnType, UtilsKt.getRawType(UtilsKt.getParameterUpperBound(0, (ParameterizedType) returnType)), true);
            }
            throw new IllegalStateException("Observable return type must be parameterized as Observable<Foo> or Observable<? extends Foo>");
        }
    };
    private final TangramConfigCtrl ccfit;
    private final Type entityType;
    private final boolean isAsync;
    private final Type returnType;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/nearx/tangramconfig/impl/EntitiesAdapterImpl$Companion;", "", "()V", "FACTORY", "Lcom/heytap/nearx/tangramconfig/api/EntityAdapter$Factory;", "getFACTORY", "()Lcom/heytap/nearx/tangramconfig/api/EntityAdapter$Factory;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final EntityAdapter.Factory getFACTORY() {
            return EntitiesAdapterImpl.FACTORY;
        }

        private Companion() {
        }
    }

    public EntitiesAdapterImpl(TangramConfigCtrl ccfit, Type returnType, Type entityType, boolean z10) {
        j.g(ccfit, "ccfit");
        j.g(returnType, "returnType");
        j.g(entityType, "entityType");
        this.ccfit = ccfit;
        this.returnType = returnType;
        this.entityType = entityType;
        this.isAsync = z10;
    }

    @Override // com.heytap.nearx.tangramconfig.api.EntityAdapter
    public R adapt(String configId, MethodParams methodParams, Object[] args) throws IOException {
        j.g(methodParams, "methodParams");
        j.g(args, "args");
        EntityQueryParams entityQueryParams = new EntityQueryParams(configId == null ? methodParams.getModuleId() : configId, null, null, null, null, o.s0(this.returnType, this.entityType, entityType()), 30, null);
        ParameterHandler<Object>[] parameterHandlers$com_heytap_nearx_tangramconfig = methodParams.getParameterHandlers$com_heytap_nearx_tangramconfig();
        if (parameterHandlers$com_heytap_nearx_tangramconfig != null) {
            int i9 = 0;
            for (ParameterHandler<Object> parameterHandler : parameterHandlers$com_heytap_nearx_tangramconfig) {
                if (parameterHandler != null) {
                    parameterHandler.apply(entityQueryParams, args[i9]);
                    i9++;
                }
            }
        }
        entityQueryParams.extParam(Const.CONFIG_CODE, entityQueryParams.getConfigCode());
        QueryExecutor.Companion companion = QueryExecutor.INSTANCE;
        TangramConfigCtrl tangramConfigCtrl = this.ccfit;
        if (configId == null) {
            configId = methodParams.getModuleId();
        }
        return (R) companion.newQuery(tangramConfigCtrl, configId, this.isAsync).queryEntities(entityQueryParams, this);
    }

    @Override // com.heytap.nearx.tangramconfig.api.EntityAdapter
    public Type entityType() {
        if (!j.b(this.entityType, List.class)) {
            return this.entityType;
        }
        Type type = this.returnType;
        j.e(type, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        Type parameterUpperBound = UtilsKt.getParameterUpperBound(0, (ParameterizedType) type);
        if (this.isAsync) {
            j.e(parameterUpperBound, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
            parameterUpperBound = UtilsKt.getParameterUpperBound(0, (ParameterizedType) parameterUpperBound);
        }
        return UtilsKt.getRawType(parameterUpperBound);
    }

    public <ResultT, ReturnT> ReturnT wrap(EntityQueryParams queryParams, List<? extends ResultT> queryList) {
        j.g(queryParams, "queryParams");
        return (ReturnT) IDataWrapper.INSTANCE.getDefault$com_heytap_nearx_tangramconfig().wrap(queryParams, queryList);
    }
}
