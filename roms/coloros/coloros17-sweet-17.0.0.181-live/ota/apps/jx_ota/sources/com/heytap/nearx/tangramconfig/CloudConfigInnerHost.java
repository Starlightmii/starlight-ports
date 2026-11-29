package com.heytap.nearx.tangramconfig;

import android.net.Uri;
import androidx.view.e;
import com.heytap.common.Logger;
import com.heytap.env.TestEnv;
import com.heytap.nearx.tangramconfig.api.AreaCode;
import com.heytap.nearx.tangramconfig.api.AreaHost;
import com.heytap.nearx.tangramconfig.api.IHardcodeSources;
import com.heytap.nearx.tangramconfig.env.AreaEnv;
import com.heytap.nearx.tangramconfig.impl.CountryCodeHandler;
import com.heytap.nearx.tangramconfig.stat.Const;
import com.heytap.nearx.tangramconfig.util.LogUtils;
import com.heytap.nearx.tangramconfig.util.PrintUtilsKt;
import com.heytap.nearx.tangramconfig.util.UtilsKt;
import dc.a;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import kotlin.Metadata;
import kotlin.io.b;
import kotlin.jvm.internal.j;
import kotlin.text.o;
import kotlin.text.v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u0000 #2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u001f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0016\u0010 \u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0016\u0010!\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/heytap/nearx/tangramconfig/CloudConfigInnerHost;", "Lcom/heytap/nearx/tangramconfig/api/AreaHost;", "<init>", "()V", "", "httpsUri", "(Ljava/lang/String;)Ljava/lang/String;", AreaHostServiceKt.COUNTRY_CODE, "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "cloudConfig", "getCDNHost", "(Ljava/lang/String;Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;)Ljava/lang/String;", "host", "", "isHostAvailable", "(Ljava/lang/String;)Z", "isTest", "Lcom/heytap/common/Logger;", "logger", "Ljava/io/InputStream;", "getHardcodeResource", "(ZLcom/heytap/common/Logger;)Ljava/io/InputStream;", "Lkotlin/n;", "onAttach", "(Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;)V", "getConfigUpdateUrl", "()Ljava/lang/String;", "cloudConfigCtrl", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "configId", "Ljava/lang/String;", "currentCountryCode", "currentHost", "isHostAvailableFlag", "Z", "Companion", "tangramconfig-area_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CloudConfigInnerHost implements AreaHost {
    private static final String CONFIG_GN_HOST;
    private static final String CONFIG_HOST;
    private static final AreaHostEntity DEFAULT_ENTITY_CN;
    private static final AreaHostEntity DEFAULT_ENTITY_SEA;
    private static final String HARDCODE_ = "hardcode_";
    private TangramConfigCtrl cloudConfigCtrl;
    private final String configId = CONFIG_HOST;
    private volatile String currentCountryCode = "";
    private volatile String currentHost = "";
    private volatile boolean isHostAvailableFlag;

    static {
        String strHost = AreaCode.CN.host();
        j.f(strHost, "CN.host()");
        AreaHostEntity areaHostEntity = new AreaHostEntity("CN", strHost, null, 0, 12, null);
        DEFAULT_ENTITY_CN = areaHostEntity;
        String strHost2 = AreaCode.SEA.host();
        j.f(strHost2, "SEA.host()");
        DEFAULT_ENTITY_SEA = new AreaHostEntity("SEA", strHost2, null, 0, 12, null);
        String host = Uri.parse(AreaEnv.configUrl("")).getHost();
        CONFIG_HOST = host != null ? host : "";
        String host2 = Uri.parse(AreaEnv.cnUrl()).getHost();
        if (host2 == null) {
            host2 = areaHostEntity.getHost();
        }
        j.f(host2, "Uri.parse(com.heytap.nea…on.DEFAULT_ENTITY_CN.host");
        CONFIG_GN_HOST = host2;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00fe A[Catch: Exception -> 0x00f5, TryCatch #0 {Exception -> 0x00f5, blocks: (B:33:0x00a6, B:35:0x00d6, B:37:0x00e0, B:40:0x00ee, B:43:0x00f8, B:45:0x00fe, B:47:0x0107, B:46:0x0103, B:48:0x010d), top: B:54:0x00a6 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0103 A[Catch: Exception -> 0x00f5, TryCatch #0 {Exception -> 0x00f5, blocks: (B:33:0x00a6, B:35:0x00d6, B:37:0x00e0, B:40:0x00ee, B:43:0x00f8, B:45:0x00fe, B:47:0x0107, B:46:0x0103, B:48:0x010d), top: B:54:0x00a6 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x002b  */
    private final String getCDNHost(String countryCode, TangramConfigCtrl cloudConfig) {
        String strS;
        String strHttpsUri;
        AreaHostEntity areaHostEntity = DEFAULT_ENTITY_CN;
        if (j.b(countryCode, areaHostEntity.getCountryCode())) {
            strS = CONFIG_GN_HOST;
        } else {
            String upperCase = countryCode.toUpperCase();
            j.f(upperCase, "this as java.lang.String).toUpperCase()");
            if (j.b(upperCase, AreaHostServiceKt.OC)) {
                strS = CONFIG_GN_HOST;
            } else {
                strS = this.configId;
            }
        }
        String str = "";
        if (strS == null || strS.length() == 0 || countryCode == null || countryCode.length() == 0) {
            return "";
        }
        try {
            String str2 = (String) o.q0(strS, new char[]{'.'}).get(0);
            if (cloudConfig.debuggable()) {
                strS = TestEnv.cloudConfigUrl();
                j.f(strS, "{\n                    co…igUrl()\n                }");
            } else {
                String lowerCase = "CN".toLowerCase();
                j.f(lowerCase, "this as java.lang.String).toLowerCase()");
                if (!o.a0(str2, lowerCase)) {
                    String lowerCase2 = countryCode.toLowerCase();
                    j.f(lowerCase2, "this as java.lang.String).toLowerCase()");
                    if (lowerCase2.length() > 0 && o.a0(lowerCase2, "euex")) {
                        lowerCase2 = "eu";
                    }
                    strS = v.S(strS, str2, str2 + '-' + lowerCase2);
                }
            }
            try {
                Logger.d$default(cloudConfig.getLogger(), DynamicAreaHost.TAG, "根据国家或地区，当前使用的域名是  " + PrintUtilsKt.printHostDesensitize$default(strS, null, 1, null) + "   ", null, null, 12, null);
                this.isHostAvailableFlag = isHostAvailable(strS) ^ true;
                if (!this.isHostAvailableFlag) {
                    strHttpsUri = httpsUri(strS);
                } else if (j.b(countryCode, areaHostEntity.getCountryCode())) {
                    if (cloudConfig.debuggable()) {
                        strHttpsUri = TestEnv.cloudConfigUrl();
                    } else {
                        strHttpsUri = areaHostEntity.getHost();
                    }
                    j.f(strHttpsUri, "{ //如果国家码为中国，则使用\n       …  }\n                    }");
                } else {
                    String upperCase2 = countryCode.toUpperCase();
                    j.f(upperCase2, "this as java.lang.String).toUpperCase()");
                    if (j.b(upperCase2, AreaHostServiceKt.OC)) {
                        if (cloudConfig.debuggable()) {
                            strHttpsUri = TestEnv.cloudConfigUrl();
                        } else {
                            strHttpsUri = areaHostEntity.getHost();
                        }
                        j.f(strHttpsUri, "{ //如果国家码为中国，则使用\n       …  }\n                    }");
                    } else {
                        strHttpsUri = DEFAULT_ENTITY_SEA.getHost();
                    }
                }
            } catch (Exception e3) {
                e = e3;
                str = strS;
                Logger.e$default(cloudConfig.getLogger(), DynamicAreaHost.TAG, "获取CDN域名出现错误  " + e.getMessage(), null, null, 12, null);
                strHttpsUri = str;
            }
        } catch (Exception e10) {
            e = e10;
        }
        Logger.d$default(cloudConfig.getLogger(), DynamicAreaHost.TAG, "域名连通性判断完成，最终使用域名为  " + PrintUtilsKt.printHostDesensitize$default(strHttpsUri, null, 1, null), null, null, 12, null);
        return strHttpsUri;
    }

    private final InputStream getHardcodeResource(boolean isTest, Logger logger) {
        String str = HARDCODE_ + this.configId;
        if (!isTest) {
            ClassLoader classLoader = DynamicAreaHost.class.getClassLoader();
            if (classLoader != null) {
                return classLoader.getResourceAsStream(str);
            }
            return null;
        }
        try {
            return TestEnv.cloudConfigResource(str);
        } catch (Exception e3) {
            Logger.v$default(logger, DynamicAreaHost.TAG, "无可用hardcode 配置:" + str + ", " + e3, null, null, 12, null);
            return null;
        }
    }

    private final String httpsUri(String str) {
        return v.U(str, "http", false) ? str : "https://".concat(str);
    }

    private final boolean isHostAvailable(String host) {
        InetAddress[] addresses;
        LogUtils.i$default(LogUtils.INSTANCE, DynamicAreaHost.TAG, e.o(new StringBuilder(" 当前正在检查的host is  "), PrintUtilsKt.printHostDesensitize$default(host, null, 1, null), ' '), null, new Object[0], 4, null);
        try {
            addresses = InetAddress.getAllByName(host);
        } catch (Exception unused) {
            addresses = new InetAddress[0];
        }
        j.f(addresses, "addresses");
        return !(addresses.length == 0);
    }

    @Override // com.heytap.nearx.tangramconfig.api.AreaHost
    /* JADX INFO: renamed from: getConfigUpdateUrl */
    public String getConfigUrl() {
        Logger logger;
        Logger logger2;
        Logger logger3;
        TangramConfigCtrl tangramConfigCtrl = this.cloudConfigCtrl;
        if (tangramConfigCtrl != null) {
            String strRegionCode = tangramConfigCtrl.regionCode();
            String countryCode = (strRegionCode == null || strRegionCode.length() == 0) ? CountryCodeHandler.INSTANCE.getCountryCode(tangramConfigCtrl.getContext(), tangramConfigCtrl.getLogger()) : strRegionCode;
            boolean zIsConnectNet = UtilsKt.isConnectNet(tangramConfigCtrl.getContext());
            if (tangramConfigCtrl.isNetworkAvailable() && zIsConnectNet && (!j.b(countryCode, this.currentCountryCode) || !Const.INSTANCE.getURL_REGEX().matches(this.currentHost) || this.isHostAvailableFlag)) {
                this.currentCountryCode = countryCode;
                this.currentHost = getCDNHost(countryCode, tangramConfigCtrl);
            }
            if (strRegionCode == null || strRegionCode.length() == 0) {
                tangramConfigCtrl.updateRegionCode(countryCode);
                String strRegionCode2 = tangramConfigCtrl.regionCode();
                TangramConfigCtrl tangramConfigCtrl2 = this.cloudConfigCtrl;
                if (tangramConfigCtrl2 != null && (logger = tangramConfigCtrl2.getLogger()) != null) {
                    Logger.d$default(logger, DynamicAreaHost.TAG, "获取当前CDN域名为" + PrintUtilsKt.printHostDesensitize$default(this.currentHost, null, 1, null) + "  更新请求配置地区参数" + strRegionCode2 + ' ', null, null, 12, null);
                }
            }
            TangramConfigCtrl tangramConfigCtrl3 = this.cloudConfigCtrl;
            if (tangramConfigCtrl3 != null && (logger3 = tangramConfigCtrl3.getLogger()) != null) {
                StringBuilder sb2 = new StringBuilder(" 获取当前CDN域名为");
                a.s(sb2, PrintUtilsKt.printHostDesensitize$default(this.currentHost, null, 1, null), "  当前国家或地区为", countryCode, "    联网开关为");
                sb2.append(tangramConfigCtrl.isNetworkAvailable());
                sb2.append("  网络状况为 ");
                sb2.append(zIsConnectNet);
                Logger.d$default(logger3, DynamicAreaHost.TAG, sb2.toString(), null, null, 12, null);
            }
            if (tangramConfigCtrl.debuggable()) {
                String strCloudConfigUrl = TestEnv.cloudConfigUrl();
                j.f(strCloudConfigUrl, "cloudConfigUrl()");
                this.currentHost = strCloudConfigUrl;
                TangramConfigCtrl tangramConfigCtrl4 = this.cloudConfigCtrl;
                if (tangramConfigCtrl4 != null && (logger2 = tangramConfigCtrl4.getLogger()) != null) {
                    Logger.i$default(logger2, DynamicAreaHost.TAG, e.p(new StringBuilder("由于是测试环境最终还是使用host :  "), PrintUtilsKt.printHostDesensitize$default(this.currentHost, null, 1, null), "   "), null, null, 12, null);
                }
            }
        }
        return this.currentHost;
    }

    @Override // com.heytap.nearx.tangramconfig.api.AreaHost
    public void onAttach(TangramConfigCtrl cloudConfig) throws IOException {
        j.g(cloudConfig, "cloudConfig");
        final Logger logger = cloudConfig.getLogger();
        this.cloudConfigCtrl = cloudConfig;
        String strRegionCode = cloudConfig.regionCode();
        InputStream hardcodeResource = getHardcodeResource(cloudConfig.debuggable(), logger);
        if (hardcodeResource != null) {
            final byte[] bArrD = b.d(hardcodeResource);
            cloudConfig.appendHardcodeSource(new IHardcodeSources() { // from class: com.heytap.nearx.tangramconfig.CloudConfigInnerHost$onAttach$1$1
                @Override // com.heytap.nearx.tangramconfig.api.IHardcodeSources
                public byte[] sourceBytes() {
                    byte[] bArr = bArrD;
                    Logger.d$default(logger, DynamicAreaHost.TAG, ">>>>> 复制内置域名服务[" + this.configId + "] <<<<<<", null, null, 12, null);
                    return bArr;
                }
            });
            hardcodeResource.close();
        }
        Logger.d$default(logger, DynamicAreaHost.TAG, ">>>>> 初始化域名服务，默认国家或地区码为： " + strRegionCode + '<', null, null, 12, null);
    }
}
