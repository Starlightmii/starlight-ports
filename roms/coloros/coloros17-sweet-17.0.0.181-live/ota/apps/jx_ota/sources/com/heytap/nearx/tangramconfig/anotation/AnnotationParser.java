package com.heytap.nearx.tangramconfig.anotation;

import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.mcssdk.mode.Message;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.TangramConfigCtrl;
import com.heytap.nearx.tangramconfig.proxy.ParameterHandler;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&JO\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010\u0004\u001a\u00020\u0005H&¢\u0006\u0002\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/nearx/tangramconfig/anotation/AnnotationParser;", "", "isSupport", "", "annotation", "", "parseParamAnnotationHandler", "Lcom/heytap/nearx/tangramconfig/proxy/ParameterHandler;", "T", "cloudConfigCtrl", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", Constants.MessagerConstants.METHOD_KEY, "Ljava/lang/reflect/Method;", "p", "", Message.TYPE, "Ljava/lang/reflect/Type;", "annotations", "", "(Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;Ljava/lang/reflect/Method;ILjava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljava/lang/annotation/Annotation;)Lcom/heytap/nearx/tangramconfig/proxy/ParameterHandler;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface AnnotationParser {
    boolean isSupport(Annotation annotation);

    <T> ParameterHandler<T> parseParamAnnotationHandler(TangramConfigCtrl cloudConfigCtrl, Method method, int p6, Type type, Annotation[] annotations, Annotation annotation);
}
