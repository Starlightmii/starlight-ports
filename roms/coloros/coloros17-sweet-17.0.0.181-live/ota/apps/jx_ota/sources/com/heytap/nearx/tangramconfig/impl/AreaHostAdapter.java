package com.heytap.nearx.tangramconfig.impl;

import android.net.Uri;
import androidx.view.e;
import com.heytap.common.Logger;
import com.heytap.mcssdk.mode.CommandMessage;
import com.heytap.nearx.tangramconfig.AreaHostEntity;
import com.heytap.nearx.tangramconfig.AreaHostServiceKt;
import com.heytap.nearx.tangramconfig.TangramConfigCtrl;
import com.heytap.nearx.tangramconfig.api.EntityAdapter;
import com.heytap.nearx.tangramconfig.bean.EntityQueryParams;
import com.heytap.nearx.tangramconfig.observable.Observable;
import com.heytap.nearx.tangramconfig.stat.Const;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import com.heytap.nearx.tangramconfig.util.UtilsKt;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.p;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.text.Regex;
import kotlin.text.h;
import kotlin.text.i;
import kotlin.text.k;
import kotlin.text.o;
import kotlin.text.v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 +*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003:\u0001+B'\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ;\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00122\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u0016*\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\u00020\u0016*\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0018J5\u0010\u001f\u001a\u0004\u0018\u00018\u0003\"\u0004\b\u0002\u0010\u001a\"\u0004\b\u0003\u0010\u001b2\u0006\u0010\u001d\u001a\u00020\u001c2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010)¨\u0006,"}, d2 = {"Lcom/heytap/nearx/tangramconfig/impl/AreaHostAdapter;", "T", "R", "Lcom/heytap/nearx/tangramconfig/impl/EntitiesAdapterImpl;", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "cloudConfig", "Ljava/lang/reflect/Type;", "returnType", "entityType", "", "isAsync", "<init>", "(Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;Ljava/lang/reflect/Type;Ljava/lang/reflect/Type;Z)V", "", Fields.CONFIG_CODE, "areaCode", "sourceHost", "tag", "", "spliceAreaHost", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", CommandMessage.CODE, "Lkotlin/n;", "i", "(Ljava/lang/String;Ljava/lang/String;)V", "d", "ResultT", "ReturnT", "Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;", "queryParams", "queryList", "wrap", "(Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;Ljava/util/List;)Ljava/lang/Object;", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "getCloudConfig", "()Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "Lcom/heytap/common/Logger;", "logger", "Lcom/heytap/common/Logger;", "Lkotlin/text/Regex;", "URL_REGEX", "Lkotlin/text/Regex;", "HOST_REGEX", "Companion", "tangramconfig-area_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AreaHostAdapter<T, R> extends EntitiesAdapterImpl<T, R> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final EntityAdapter.Factory FACTORY = new EntityAdapter.Factory() { // from class: com.heytap.nearx.tangramconfig.impl.AreaHostAdapter$Companion$FACTORY$1
        public final Type entityType(Type returnType, Type entityType) {
            j.g(returnType, "returnType");
            j.g(entityType, "entityType");
            return entityType.equals(List.class) ? UtilsKt.getRawType(UtilsKt.getParameterUpperBound(0, (ParameterizedType) returnType)) : entityType;
        }

        @Override // com.heytap.nearx.tangramconfig.api.EntityAdapter.Factory
        public EntityAdapter<?, ?> get(Type returnType, Annotation[] annotations, TangramConfigCtrl cloudConfig) {
            j.g(returnType, "returnType");
            j.g(annotations, "annotations");
            j.g(cloudConfig, "cloudConfig");
            Class<?> rawType = UtilsKt.getRawType(returnType);
            if (j.b(entityType(returnType, rawType), AreaHostEntity.class)) {
                return new AreaHostAdapter(cloudConfig, returnType, rawType, false);
            }
            if (!(returnType instanceof ParameterizedType)) {
                return null;
            }
            Type parameterUpperBound = UtilsKt.getParameterUpperBound(0, (ParameterizedType) returnType);
            Class<?> rawType2 = UtilsKt.getRawType(parameterUpperBound);
            if (j.b(rawType, Observable.class) && j.b(entityType(parameterUpperBound, rawType2), AreaHostEntity.class)) {
                return new AreaHostAdapter(cloudConfig, returnType, rawType2, true);
            }
            return null;
        }
    };
    private final Regex HOST_REGEX;
    private final Regex URL_REGEX;
    private final TangramConfigCtrl cloudConfig;
    private final Logger logger;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/nearx/tangramconfig/impl/AreaHostAdapter$Companion;", "", "()V", "FACTORY", "Lcom/heytap/nearx/tangramconfig/api/EntityAdapter$Factory;", "getFACTORY", "()Lcom/heytap/nearx/tangramconfig/api/EntityAdapter$Factory;", "tangramconfig-area_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final EntityAdapter.Factory getFACTORY() {
            return AreaHostAdapter.FACTORY;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AreaHostAdapter(TangramConfigCtrl cloudConfig, Type returnType, Type entityType, boolean z10) {
        super(cloudConfig, returnType, entityType, z10);
        j.g(cloudConfig, "cloudConfig");
        j.g(returnType, "returnType");
        j.g(entityType, "entityType");
        this.cloudConfig = cloudConfig;
        this.logger = cloudConfig.getLogger();
        this.URL_REGEX = new Regex("((http|ftp|https):\\/\\/)?[\\w\\-_]+(\\.[\\w\\-_]+)+([\\w\\-\\.,@?^=%&:/~\\+#]*[\\w\\-\\@?^=%&/~\\+#])?");
        this.HOST_REGEX = new Regex("[0-9a-zA-Z]([-.\\\\w]*[0-9a-zA-Z])*(:(0-9)*)*");
    }

    private final void d(String str, String str2) {
        Logger.d$default(this.logger, "DynamicAreaHost[" + str2 + ']', str, null, null, 12, null);
    }

    public static /* synthetic */ void d$default(AreaHostAdapter areaHostAdapter, String str, String str2, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str2 = "";
        }
        areaHostAdapter.d(str, str2);
    }

    private final void i(String str, String str2) {
        Logger.i$default(this.logger, "DynamicAreaHost[" + str2 + ']', str, null, null, 12, null);
    }

    public static /* synthetic */ void i$default(AreaHostAdapter areaHostAdapter, String str, String str2, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str2 = "";
        }
        areaHostAdapter.i(str, str2);
    }

    private final List<T> spliceAreaHost(String configCode, String areaCode, String sourceHost, String tag) {
        String host;
        InetAddress[] addresses;
        List<T> listE;
        if (!this.cloudConfig.isNetworkAvailable()) {
            d("②>> 降级拼接域名失败，无可用网络", configCode);
            return EmptyList.INSTANCE;
        }
        if (sourceHost == null || sourceHost.length() == 0 || !this.URL_REGEX.matches(sourceHost)) {
            d(e.D("②>> 降级拼接域名失败，未知的域名: ", sourceHost), configCode);
            return EmptyList.INSTANCE;
        }
        List<T> list = null;
        h hVarFind$default = Regex.find$default(this.HOST_REGEX, sourceHost, 0, 2, null);
        if (hVarFind$default != null) {
            k kVar = (k) hVarFind$default;
            if (kVar.c == null) {
                kVar.c = new i(kVar);
            }
            i iVar = kVar.c;
            j.d(iVar);
            host = (String) iVar.get(0);
        } else {
            host = Uri.parse(sourceHost).getHost();
        }
        if (host != null) {
            String str = (String) o.q0(host, new char[]{'.'}).get(0);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append('-');
            String lowerCase = areaCode.toLowerCase();
            j.f(lowerCase, "this as java.lang.String).toLowerCase()");
            sb2.append(lowerCase);
            String strS = v.S(host, str, sb2.toString());
            try {
                addresses = InetAddress.getAllByName(strS);
            } catch (Exception unused) {
                addresses = new InetAddress[0];
            }
            j.f(addresses, "addresses");
            if (addresses.length == 0) {
                d("②>> 降级拼接域名失败，未知的域名: ".concat(strS), configCode);
                listE = EmptyList.INSTANCE;
            } else {
                d("②>> 使用域名降级策略, 尝试拼接域名: ".concat(strS), configCode);
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str);
                sb3.append('-');
                String lowerCase2 = areaCode.toLowerCase();
                j.f(lowerCase2, "this as java.lang.String).toLowerCase()");
                sb3.append(lowerCase2);
                listE = o9.e.E(new AreaHostEntity(areaCode, v.S(sourceHost, str, sb3.toString()), areaCode, tag, 2));
            }
            list = listE;
            j.e(list, "null cannot be cast to non-null type kotlin.collections.List<T of com.heytap.nearx.tangramconfig.impl.AreaHostAdapter.spliceAreaHost$lambda$4>");
        }
        return list;
    }

    public static /* synthetic */ List spliceAreaHost$default(AreaHostAdapter areaHostAdapter, String str, String str2, String str3, String str4, int i9, Object obj) {
        if ((i9 & 8) != 0) {
            str4 = "";
        }
        return areaHostAdapter.spliceAreaHost(str, str2, str3, str4);
    }

    public final TangramConfigCtrl getCloudConfig() {
        return this.cloudConfig;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006c  */
    @Override // com.heytap.nearx.tangramconfig.impl.EntitiesAdapterImpl, com.heytap.nearx.tangramconfig.impl.IDataWrapper
    public <ResultT, ReturnT> ReturnT wrap(EntityQueryParams queryParams, List<? extends ResultT> queryList) {
        Pair pair;
        List<? extends ResultT> listSpliceAreaHost$default;
        String string;
        j.g(queryParams, "queryParams");
        Object defaultValue = queryParams.getDefaultValue();
        Map<String, Object> extInfo = queryParams.getExtInfo();
        Object obj = extInfo.get(Const.CONFIG_CODE);
        String str = (obj == null || (string = obj.toString()) == null) ? "" : string;
        Object obj2 = extInfo.get(AreaHostServiceKt.COUNTRY_CODE);
        String string2 = obj2 != null ? obj2.toString() : null;
        Object obj3 = extInfo.get(AreaHostServiceKt.AREA_HOST);
        Pair pair2 = new Pair(string2, obj3 != null ? obj3.toString() : null);
        String str2 = (String) pair2.component1();
        String str3 = (String) pair2.component2();
        if (defaultValue == null) {
            pair = new Pair("", "");
        } else {
            if (defaultValue instanceof AreaHostEntity) {
                AreaHostEntity areaHostEntity = (AreaHostEntity) defaultValue;
                String countryCode = areaHostEntity.getCountryCode();
                if (countryCode == null) {
                    countryCode = "";
                }
                pair = new Pair(countryCode, areaHostEntity.getHost());
            } else {
                pair = null;
            }
            if (pair == null) {
                pair = new Pair("", "");
            }
        }
        String str4 = (String) pair.component1();
        List<? extends ResultT> list = queryList;
        if (list == null || list.isEmpty()) {
            d("①>> 未查询到匹配的国家或地区码和对应域名", str);
            listSpliceAreaHost$default = spliceAreaHost$default(this, str, str2 == null ? str4 : str2, str3, null, 8, null);
        } else {
            List<? extends ResultT> list2 = queryList;
            ArrayList arrayList = new ArrayList(p.u0(list2));
            for (T t4 : list2) {
                if (t4 instanceof AreaHostEntity) {
                    AreaHostEntity areaHostEntity2 = (AreaHostEntity) t4;
                    areaHostEntity2.setState(1);
                    String host = areaHostEntity2.getHost();
                    if ((host == null || host.length() == 0) && areaHostEntity2.getArea().length() > 0) {
                        List<T> listSpliceAreaHost = spliceAreaHost(str, areaHostEntity2.getArea(), str3, areaHostEntity2.getTag());
                        t4 = (listSpliceAreaHost == null || listSpliceAreaHost.isEmpty()) ? (T) null : listSpliceAreaHost.get(0);
                    }
                }
                arrayList.add(t4);
            }
            d("①>> 查询匹配的国家或地区码和对应域名为： " + queryList, str);
            listSpliceAreaHost$default = arrayList;
        }
        return (ReturnT) super.wrap(queryParams, listSpliceAreaHost$default);
    }
}
