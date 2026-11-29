package com.heytap.nearx.tangramconfig.proxy;

import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.TangramConfigCtrl;
import com.heytap.nearx.tangramconfig.bean.MethodParams;
import com.heytap.nearx.tangramconfig.util.UtilsKt;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\b&\u0018\u0000 \u000b*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0003J*\u0010\u0004\u001a\u0004\u0018\u00018\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\bH¡\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/heytap/nearx/tangramconfig/proxy/ServiceMethod;", "T", "", "()V", "invoke", "configId", "", Constants.MessagerConstants.ARGS_KEY, "", "invoke$com_heytap_nearx_tangramconfig", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class ServiceMethod<T> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0001\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/heytap/nearx/tangramconfig/proxy/ServiceMethod$Companion;", "", "()V", "parseAnnotations", "Lcom/heytap/nearx/tangramconfig/proxy/ServiceMethod;", "T", "cloudConfigCtrl", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", Constants.MessagerConstants.METHOD_KEY, "Ljava/lang/reflect/Method;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final <T> ServiceMethod<T> parseAnnotations(TangramConfigCtrl cloudConfigCtrl, Method method) {
            j.g(cloudConfigCtrl, "cloudConfigCtrl");
            j.g(method, "method");
            Type genericReturnType = method.getGenericReturnType();
            if (UtilsKt.hasUnresolvableType(genericReturnType)) {
                throw new IllegalArgumentException("Method " + method + " return type must not include a type variable or wildcard: " + genericReturnType);
            }
            if (genericReturnType != Void.TYPE) {
                return ServiceMethodInvoker.INSTANCE.parseAnnotations(cloudConfigCtrl, method, MethodParams.INSTANCE.parseAnnotations(cloudConfigCtrl, method));
            }
            throw new IllegalArgumentException(method + " : Service methods cannot return void.");
        }

        private Companion() {
        }
    }

    public abstract T invoke$com_heytap_nearx_tangramconfig(String configId, Object[] args);
}
