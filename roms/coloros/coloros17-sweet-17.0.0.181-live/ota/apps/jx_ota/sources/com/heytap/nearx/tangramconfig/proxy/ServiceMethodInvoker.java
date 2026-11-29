package com.heytap.nearx.tangramconfig.proxy;

import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.TangramConfigCtrl;
import com.heytap.nearx.tangramconfig.api.EntityAdapter;
import com.heytap.nearx.tangramconfig.bean.MethodParams;
import com.heytap.nearx.tangramconfig.util.UtilsKt;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000 \u0011*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u0002H\u00020\u0003:\u0001\u0011B#\b\u0002\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ*\u0010\t\u001a\u0004\u0018\u00018\u00012\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0090\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/heytap/nearx/tangramconfig/proxy/ServiceMethodInvoker;", "ResultT", "ReturnT", "Lcom/heytap/nearx/tangramconfig/proxy/ServiceMethod;", "adapter", "Lcom/heytap/nearx/tangramconfig/api/EntityAdapter;", "methodParams", "Lcom/heytap/nearx/tangramconfig/bean/MethodParams;", "(Lcom/heytap/nearx/tangramconfig/api/EntityAdapter;Lcom/heytap/nearx/tangramconfig/bean/MethodParams;)V", "invoke", "configId", "", Constants.MessagerConstants.ARGS_KEY, "", "", "invoke$com_heytap_nearx_tangramconfig", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ServiceMethodInvoker<ResultT, ReturnT> extends ServiceMethod<ReturnT> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final EntityAdapter<ResultT, ReturnT> adapter;
    private final MethodParams methodParams;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J0\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00060\u0004\"\u0004\b\u0002\u0010\u0005\"\u0004\b\u0003\u0010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J6\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00060\f\"\u0004\b\u0002\u0010\u0005\"\u0004\b\u0003\u0010\u00062\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/nearx/tangramconfig/proxy/ServiceMethodInvoker$Companion;", "", "()V", "createCallAdapter", "Lcom/heytap/nearx/tangramconfig/api/EntityAdapter;", "ResultT", "ReturnT", "cloudConfig", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", Constants.MessagerConstants.METHOD_KEY, "Ljava/lang/reflect/Method;", "parseAnnotations", "Lcom/heytap/nearx/tangramconfig/proxy/ServiceMethodInvoker;", "ccfit", "params", "Lcom/heytap/nearx/tangramconfig/bean/MethodParams;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private final <ResultT, ReturnT> EntityAdapter<ResultT, ReturnT> createCallAdapter(TangramConfigCtrl cloudConfig, Method method) {
            try {
                Type genericReturnType = method.getGenericReturnType();
                j.f(genericReturnType, "method.genericReturnType");
                Annotation[] annotations = method.getAnnotations();
                j.f(annotations, "method.annotations");
                EntityAdapter<ResultT, ReturnT> entityAdapter = (EntityAdapter<ResultT, ReturnT>) cloudConfig.entityAdapter(genericReturnType, annotations);
                j.e(entityAdapter, "null cannot be cast to non-null type com.heytap.nearx.tangramconfig.api.EntityAdapter<ResultT of com.heytap.nearx.tangramconfig.proxy.ServiceMethodInvoker.Companion.createCallAdapter, ReturnT of com.heytap.nearx.tangramconfig.proxy.ServiceMethodInvoker.Companion.createCallAdapter>");
                return entityAdapter;
            } catch (RuntimeException e3) {
                Type genericReturnType2 = method.getGenericReturnType();
                j.f(genericReturnType2, "method.genericReturnType");
                throw UtilsKt.methodError(method, e3, "Unable to just call adapter for %s", genericReturnType2);
            }
        }

        public final <ResultT, ReturnT> ServiceMethodInvoker<ResultT, ReturnT> parseAnnotations(TangramConfigCtrl ccfit, Method method, MethodParams params) {
            j.g(ccfit, "ccfit");
            j.g(method, "method");
            j.g(params, "params");
            return new ServiceMethodInvoker<>(createCallAdapter(ccfit, method), params, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ ServiceMethodInvoker(EntityAdapter entityAdapter, MethodParams methodParams, f fVar) {
        this(entityAdapter, methodParams);
    }

    @Override // com.heytap.nearx.tangramconfig.proxy.ServiceMethod
    public ReturnT invoke$com_heytap_nearx_tangramconfig(String configId, Object[] args) {
        j.g(args, "args");
        return this.adapter.adapt(configId, this.methodParams, args);
    }

    private ServiceMethodInvoker(EntityAdapter<ResultT, ReturnT> entityAdapter, MethodParams methodParams) {
        this.adapter = entityAdapter;
        this.methodParams = methodParams;
    }
}
