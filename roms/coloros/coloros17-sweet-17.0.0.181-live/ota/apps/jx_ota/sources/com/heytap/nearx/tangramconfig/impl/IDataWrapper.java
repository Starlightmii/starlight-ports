package com.heytap.nearx.tangramconfig.impl;

import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.bean.EntityQueryParams;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import o9.e;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\bf\u0018\u0000 \n2\u00020\u0001:\u0001\nJ3\u0010\u0002\u001a\u0004\u0018\u0001H\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u0002H\u0004\u0018\u00010\bH&¢\u0006\u0002\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/heytap/nearx/tangramconfig/impl/IDataWrapper;", "", "wrap", "ReturnT", "ResultT", "queryParams", "Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;", "queryList", "", "(Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;Ljava/util/List;)Ljava/lang/Object;", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface IDataWrapper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/nearx/tangramconfig/impl/IDataWrapper$Companion;", "", "()V", "Default", "Lcom/heytap/nearx/tangramconfig/impl/IDataWrapper;", "getDefault$com_heytap_nearx_tangramconfig", "()Lcom/heytap/nearx/tangramconfig/impl/IDataWrapper;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final IDataWrapper Default = new IDataWrapper() { // from class: com.heytap.nearx.tangramconfig.impl.IDataWrapper$Companion$Default$1
            private final List<?> value(Object defaultValue) {
                if (defaultValue != null) {
                    return defaultValue instanceof List ? (List) defaultValue : e.E(defaultValue);
                }
                return null;
            }

            @Override // com.heytap.nearx.tangramconfig.impl.IDataWrapper
            public <ResultT, ReturnT> ReturnT wrap(EntityQueryParams queryParams, List<? extends ResultT> queryList) {
                j.g(queryParams, "queryParams");
                List<? extends ResultT> list = queryList;
                if (list == null || list.isEmpty()) {
                    queryList = (ReturnT) value(queryParams.getDefaultValue());
                }
                if (List.class.equals(queryParams.resultType())) {
                    return (ReturnT) queryList;
                }
                if (queryList == null || queryList.isEmpty()) {
                    return null;
                }
                return (ReturnT) queryList.get(0);
            }
        };

        private Companion() {
        }

        public final IDataWrapper getDefault$com_heytap_nearx_tangramconfig() {
            return Default;
        }
    }

    <ResultT, ReturnT> ReturnT wrap(EntityQueryParams queryParams, List<? extends ResultT> queryList);
}
