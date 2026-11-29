package com.heytap.nearx.tangramconfig.api;

import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.TangramConfigCtrl;
import com.heytap.nearx.tangramconfig.bean.MethodParams;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u0001\u000eJ/\u0010\u0004\u001a\u0004\u0018\u00018\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\nH&¢\u0006\u0002\u0010\u000bJ\b\u0010\f\u001a\u00020\rH&¨\u0006\u000f"}, d2 = {"Lcom/heytap/nearx/tangramconfig/api/EntityAdapter;", "ResultT", "ReturnT", "", "adapt", "configId", "", "methodParams", "Lcom/heytap/nearx/tangramconfig/bean/MethodParams;", Constants.MessagerConstants.ARGS_KEY, "", "(Ljava/lang/String;Lcom/heytap/nearx/tangramconfig/bean/MethodParams;[Ljava/lang/Object;)Ljava/lang/Object;", "entityType", "Ljava/lang/reflect/Type;", "Factory", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface EntityAdapter<ResultT, ReturnT> {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J6\u0010\u0003\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH¦\u0002¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/nearx/tangramconfig/api/EntityAdapter$Factory;", "", "()V", "get", "Lcom/heytap/nearx/tangramconfig/api/EntityAdapter;", "returnType", "Ljava/lang/reflect/Type;", "annotations", "", "", "retrofit", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;)Lcom/heytap/nearx/tangramconfig/api/EntityAdapter;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static abstract class Factory {
        public abstract EntityAdapter<?, ?> get(Type returnType, Annotation[] annotations, TangramConfigCtrl retrofit);
    }

    ReturnT adapt(String configId, MethodParams methodParams, Object[] args);

    Type entityType();
}
