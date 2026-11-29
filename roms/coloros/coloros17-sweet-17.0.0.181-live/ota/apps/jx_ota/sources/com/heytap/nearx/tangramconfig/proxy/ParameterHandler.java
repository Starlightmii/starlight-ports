package com.heytap.nearx.tangramconfig.proxy;

import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.bean.EntityQueryParams;
import com.heytap.nearx.tangramconfig.observable.Observable;
import com.heytap.nearx.tangramconfig.util.UtilsKt;
import dc.a;
import java.io.IOException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0004\u000b\f\r\u000eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/heytap/nearx/tangramconfig/proxy/ParameterHandler;", "P", "", "<init>", "()V", "Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;", "params", "value", "Lkotlin/n;", "apply", "(Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;Ljava/lang/Object;)V", "DefaultValue", "QueryLike", "QueryMap", "QueryName", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class ParameterHandler<P> {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/heytap/nearx/tangramconfig/proxy/ParameterHandler$DefaultValue;", "Lcom/heytap/nearx/tangramconfig/proxy/ParameterHandler;", "", "Ljava/lang/reflect/Method;", Constants.MessagerConstants.METHOD_KEY, "", "p", "<init>", "(Ljava/lang/reflect/Method;I)V", "Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;", "params", "value", "Lkotlin/n;", "apply", "(Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;Ljava/lang/Object;)V", "Ljava/lang/reflect/Method;", "I", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultValue extends ParameterHandler<Object> {
        private final Method method;
        private final int p;

        public DefaultValue(Method method, int i9) {
            j.g(method, "method");
            this.method = method;
            this.p = i9;
        }

        @Override // com.heytap.nearx.tangramconfig.proxy.ParameterHandler
        public void apply(EntityQueryParams params, Object value) {
            j.g(params, "params");
            if (value == null) {
                throw UtilsKt.parameterError(this.method, this.p, "@Default parameter is null.", new Object[0]);
            }
            if (!Observable.class.isAssignableFrom(value.getClass())) {
                Type typeResultType = params.resultType();
                j.e(typeResultType, "null cannot be cast to non-null type java.lang.Class<*>");
                if (((Class) typeResultType).isAssignableFrom(value.getClass())) {
                    params.setDefaultValue(value);
                    return;
                }
            }
            throw UtilsKt.parameterError(this.method, this.p, "@Default parameter must be " + this.method.getReturnType() + " or Observable.", new Object[0]);
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0001\u0010\u00012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00010\u00030\u0002B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/nearx/tangramconfig/proxy/ParameterHandler$QueryLike;", "T", "Lcom/heytap/nearx/tangramconfig/proxy/ParameterHandler;", "", "", "Ljava/lang/reflect/Method;", Constants.MessagerConstants.METHOD_KEY, "", "p", "<init>", "(Ljava/lang/reflect/Method;I)V", "Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;", "params", "value", "Lkotlin/n;", "apply", "(Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;Ljava/util/Map;)V", "Ljava/lang/reflect/Method;", "I", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class QueryLike<T> extends ParameterHandler<Map<String, ? extends T>> {
        private final Method method;
        private final int p;

        public QueryLike(Method method, int i9) {
            j.g(method, "method");
            this.method = method;
            this.p = i9;
        }

        @Override // com.heytap.nearx.tangramconfig.proxy.ParameterHandler
        public void apply(EntityQueryParams params, Map<String, ? extends T> value) {
            j.g(params, "params");
            if (value == null) {
                throw UtilsKt.parameterError(this.method, this.p, "QueryLike map was null", new Object[0]);
            }
            for (Map.Entry<String, ? extends T> entry : value.entrySet()) {
                String key = entry.getKey();
                T value2 = entry.getValue();
                if (key == null) {
                    throw UtilsKt.parameterError(this.method, this.p, "Query map contained null key.", new Object[0]);
                }
                if (value2 == null) {
                    throw UtilsKt.parameterError(this.method, this.p, a.u("QueryLike map contained null value for key '", key, "'."), new Object[0]);
                }
                Map<String, String> queryMap = params.getQueryMap();
                if (queryMap != null && !queryMap.isEmpty()) {
                    throw UtilsKt.parameterError(this.method, this.p, "Method @QueryMap and @QueryLike Annotations cannot be used simultaneously.", new Object[0]);
                }
                params.appendLikeParam(key, value2.toString());
            }
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0001\u0010\u00012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00010\u00030\u0002B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/nearx/tangramconfig/proxy/ParameterHandler$QueryMap;", "T", "Lcom/heytap/nearx/tangramconfig/proxy/ParameterHandler;", "", "", "Ljava/lang/reflect/Method;", Constants.MessagerConstants.METHOD_KEY, "", "p", "<init>", "(Ljava/lang/reflect/Method;I)V", "Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;", "params", "value", "Lkotlin/n;", "apply", "(Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;Ljava/util/Map;)V", "Ljava/lang/reflect/Method;", "I", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class QueryMap<T> extends ParameterHandler<Map<String, ? extends T>> {
        private final Method method;
        private final int p;

        public QueryMap(Method method, int i9) {
            j.g(method, "method");
            this.method = method;
            this.p = i9;
        }

        @Override // com.heytap.nearx.tangramconfig.proxy.ParameterHandler
        public void apply(EntityQueryParams params, Map<String, ? extends T> value) {
            j.g(params, "params");
            if (value == null) {
                throw UtilsKt.parameterError(this.method, this.p, "Query map was null", new Object[0]);
            }
            for (Map.Entry<String, ? extends T> entry : value.entrySet()) {
                String key = entry.getKey();
                T value2 = entry.getValue();
                if (key == null) {
                    throw UtilsKt.parameterError(this.method, this.p, "Query map contained null key.", new Object[0]);
                }
                if (value2 == null) {
                    throw UtilsKt.parameterError(this.method, this.p, a.u("Query map contained null value for key '", key, "'."), new Object[0]);
                }
                Map<String, String> queryLike = params.getQueryLike();
                if (queryLike != null && !queryLike.isEmpty()) {
                    throw UtilsKt.parameterError(this.method, this.p, "Method @QueryMap and @QueryLike Annotations cannot be used simultaneously.", new Object[0]);
                }
                params.appendParam(key, value2.toString());
            }
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00018\u0001H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/nearx/tangramconfig/proxy/ParameterHandler$QueryName;", "T", "Lcom/heytap/nearx/tangramconfig/proxy/ParameterHandler;", "Ljava/lang/reflect/Method;", Constants.MessagerConstants.METHOD_KEY, "", "p", "", "methodName", "<init>", "(Ljava/lang/reflect/Method;ILjava/lang/String;)V", "Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;", "params", "value", "Lkotlin/n;", "apply", "(Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;Ljava/lang/Object;)V", "Ljava/lang/reflect/Method;", "I", "Ljava/lang/String;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class QueryName<T> extends ParameterHandler<T> {
        private final Method method;
        private final String methodName;
        private final int p;

        public QueryName(Method method, int i9, String methodName) {
            j.g(method, "method");
            j.g(methodName, "methodName");
            this.method = method;
            this.p = i9;
            this.methodName = methodName;
        }

        @Override // com.heytap.nearx.tangramconfig.proxy.ParameterHandler
        public void apply(EntityQueryParams params, T value) {
            j.g(params, "params");
            if (value == null) {
                throw UtilsKt.parameterError(this.method, this.p, "Query was null", new Object[0]);
            }
            params.appendParam(this.methodName, value.toString());
        }
    }

    public abstract void apply(EntityQueryParams params, P value) throws IOException;
}
