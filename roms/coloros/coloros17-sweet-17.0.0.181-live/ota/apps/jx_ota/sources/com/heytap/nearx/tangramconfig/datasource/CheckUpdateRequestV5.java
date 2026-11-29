package com.heytap.nearx.tangramconfig.datasource;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.view.e;
import com.allawn.cryptography.entity.ExceptionCode;
import com.heytap.common.Logger;
import com.heytap.msp.okipc.Constants;
import com.heytap.mspsdk.core.MspCoreState;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.TangramConfigCtrl;
import com.heytap.nearx.tangramconfig.api.IIdProvider;
import com.heytap.nearx.tangramconfig.bean.BatchCheckUpdateConfigRequest;
import com.heytap.nearx.tangramconfig.bean.BatchCheckUpdateConfigResponse;
import com.heytap.nearx.tangramconfig.bean.CheckUpdateConfigItem;
import com.heytap.nearx.tangramconfig.bean.CheckUpdateConfigRequest;
import com.heytap.nearx.tangramconfig.bean.CheckUpdateConfigResponse;
import com.heytap.nearx.tangramconfig.bean.CommonSystemCondition;
import com.heytap.nearx.tangramconfig.bean.Okio_api_250Kt;
import com.heytap.nearx.tangramconfig.bean.SystemCondition;
import com.heytap.nearx.tangramconfig.device.DeviceInfo;
import com.heytap.nearx.tangramconfig.device.MatchConditions;
import com.heytap.nearx.tangramconfig.net.ICloudHttpClient;
import com.heytap.nearx.tangramconfig.net.IRequest;
import com.heytap.nearx.tangramconfig.net.IResponse;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import com.heytap.nearx.tangramconfig.strategy.StrategyHelper;
import com.heytap.nearx.tangramconfig.util.Base64;
import com.heytap.nearx.tangramconfig.util.KitSPUtils;
import com.heytap.nearx.tangramconfig.util.PrintUtilsKt;
import com.oplus.drs.core.provider.DrsTrackProvider;
import com.squareup.wire.h;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.j;
import kotlin.text.o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 J2\u00020\u0001:\u0001JB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0016H\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u000fH\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u000fH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b(\u0010\u0018J\u001d\u0010*\u001a\u00020\u0016*\u00020\u00012\b\b\u0002\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010+J\u001d\u0010,\u001a\u00020\u0016*\u00020\u00012\b\b\u0002\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010+J5\u00101\u001a\u0004\u0018\u00010\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00062\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-2\u0006\u00100\u001a\u00020\u001c¢\u0006\u0004\b1\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00103R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00104R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00105R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00106R\u0017\u00108\u001a\u0002078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0017\u0010=\u001a\u00020<8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\"\u0010A\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u00105\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0014\u0010F\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\bF\u00105R\u0014\u0010G\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\bG\u00105R\u0014\u0010H\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\bH\u00105R\u0014\u0010I\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u00105¨\u0006K"}, d2 = {"Lcom/heytap/nearx/tangramconfig/datasource/CheckUpdateRequestV5;", "", "Lcom/heytap/nearx/tangramconfig/net/ICloudHttpClient;", "client", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "controller", "", Fields.PRODUCT_ID, "Lcom/heytap/nearx/tangramconfig/device/MatchConditions;", "matchConditions", "<init>", "(Lcom/heytap/nearx/tangramconfig/net/ICloudHttpClient;Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;Ljava/lang/String;Lcom/heytap/nearx/tangramconfig/device/MatchConditions;)V", "Landroid/content/Context;", "context", "checkUpdateUrl", "Lcom/heytap/nearx/tangramconfig/bean/BatchCheckUpdateConfigRequest;", "checkUpdateRequest", "Lcom/heytap/nearx/tangramconfig/bean/BatchCheckUpdateConfigResponse;", "sendCheckUpdateRequest", "(Landroid/content/Context;Ljava/lang/String;Lcom/heytap/nearx/tangramconfig/bean/BatchCheckUpdateConfigRequest;)Lcom/heytap/nearx/tangramconfig/bean/BatchCheckUpdateConfigResponse;", "Lcom/heytap/nearx/tangramconfig/net/IResponse;", DrsTrackProvider.BUNDLE_KEY_RESPONSE, "Lkotlin/n;", "checkResponse", "(Lcom/heytap/nearx/tangramconfig/net/IResponse;)V", "", "shouldBlockRequest", "()Z", "", "errorCode", "errorMessage", "cacheErrorInfo", "(ILjava/lang/String;)V", "clearErrorCache", "()V", "requestV4", "toUrl", "(Ljava/lang/String;Lcom/heytap/nearx/tangramconfig/bean/BatchCheckUpdateConfigRequest;)Ljava/lang/String;", "toBody", "(Lcom/heytap/nearx/tangramconfig/bean/BatchCheckUpdateConfigRequest;)Ljava/lang/String;", "updateSpTimeParams", "tag", "print", "(Ljava/lang/Object;Ljava/lang/String;)V", "error", "", "Lcom/heytap/nearx/tangramconfig/bean/CheckUpdateConfigItem;", "items", "dimen", "requestUpdateConfig", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;I)Lcom/heytap/nearx/tangramconfig/bean/BatchCheckUpdateConfigResponse;", "Lcom/heytap/nearx/tangramconfig/net/ICloudHttpClient;", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "Ljava/lang/String;", "Lcom/heytap/nearx/tangramconfig/device/MatchConditions;", "Lcom/heytap/common/Logger;", "logger", "Lcom/heytap/common/Logger;", "getLogger", "()Lcom/heytap/common/Logger;", "Lcom/heytap/nearx/tangramconfig/api/IIdProvider;", "provider", "Lcom/heytap/nearx/tangramconfig/api/IIdProvider;", "getProvider", "()Lcom/heytap/nearx/tangramconfig/api/IIdProvider;", "pkgName", "getPkgName", "()Ljava/lang/String;", "setPkgName", "(Ljava/lang/String;)V", "errorCacheTimeKey", "errorCacheCodeKey", "errorCacheMessageKey", "INTERVAL_PARAMS", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CheckUpdateRequestV5 {
    private static final String HEADER_KEY = "X-PkgName";
    private final String INTERVAL_PARAMS;
    private final ICloudHttpClient client;
    private final TangramConfigCtrl controller;
    private final String errorCacheCodeKey;
    private final String errorCacheMessageKey;
    private final String errorCacheTimeKey;
    private final Logger logger;
    private final MatchConditions matchConditions;
    private String pkgName;
    private final String productId;
    private final IIdProvider provider;

    public CheckUpdateRequestV5(ICloudHttpClient client, TangramConfigCtrl controller, String productId, MatchConditions matchConditions) {
        j.g(client, "client");
        j.g(controller, "controller");
        j.g(productId, "productId");
        j.g(matchConditions, "matchConditions");
        this.client = client;
        this.controller = controller;
        this.productId = productId;
        this.matchConditions = matchConditions;
        this.logger = controller.getLogger();
        this.provider = controller.getIdProvider();
        this.pkgName = "";
        this.errorCacheTimeKey = Fields.ERROR_CACHE_TIME_KEY;
        this.errorCacheCodeKey = Fields.ERROR_CACHE_CODE_KEY;
        this.errorCacheMessageKey = Fields.ERROR_CACHE_MESSAGE_KEY;
        this.INTERVAL_PARAMS = e.l(productId, "-intervalParameter");
    }

    private final void cacheErrorInfo(int errorCode, String errorMessage) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String spString = KitSPUtils.INSTANCE.getSpString(Fields.SP_STRATEGY_FIELD);
        long backoff = 120;
        if (spString != null && spString.length() != 0) {
            try {
                backoff = StrategyHelper.INSTANCE.convJsonToStrategy(spString).getBackoff();
            } catch (Exception unused) {
            }
        }
        int iNextInt = new Random().nextInt((int) (1 + backoff));
        print$default(this, "cacheErrorInfo: randomBackoffTime " + iNextInt + " backoffTime " + backoff, null, 1, null);
        long j2 = ((long) iNextInt) + jCurrentTimeMillis;
        KitSPUtils kitSPUtils = KitSPUtils.INSTANCE;
        kitSPUtils.updateSpLong(this.errorCacheTimeKey, j2);
        kitSPUtils.updateSpString(this.errorCacheCodeKey, String.valueOf(errorCode));
        kitSPUtils.updateSpString(this.errorCacheMessageKey, errorMessage == null ? "Unknown error" : errorMessage);
        print$default(this, "cacheErrorInfo: 缓存异常信息 - 当前时间: " + jCurrentTimeMillis + ", 到期时间: " + j2 + ", 最大屏蔽时长: " + backoff + "ms, 随机屏蔽时长: " + iNextInt + "ms, 错误码: " + errorCode + ", 错误信息: " + errorMessage, null, 1, null);
    }

    private final void checkResponse(IResponse response) {
        try {
            if (response.isSuccess() || response.isException()) {
                clearErrorCache();
            } else {
                cacheErrorInfo(response.getCode(), response.getMessage());
            }
        } catch (Throwable th) {
            error$default(this, th, null, 1, null);
        }
    }

    private final void clearErrorCache() {
        KitSPUtils kitSPUtils = KitSPUtils.INSTANCE;
        kitSPUtils.updateSpLong(this.errorCacheTimeKey, 0L);
        kitSPUtils.updateSpString(this.errorCacheCodeKey, "");
        kitSPUtils.updateSpString(this.errorCacheMessageKey, "");
        print$default(this, "clearErrorCache: 清除异常缓存", null, 1, null);
    }

    private final void error(Object obj, String str) {
        Logger.e$default(this.logger, str, String.valueOf(obj), null, null, 12, null);
    }

    public static /* synthetic */ void error$default(CheckUpdateRequestV5 checkUpdateRequestV5, Object obj, String str, int i9, Object obj2) {
        if ((i9 & 1) != 0) {
            str = "Request";
        }
        checkUpdateRequestV5.error(obj, str);
    }

    private final void print(Object obj, String str) {
        Logger.d$default(this.logger, str, String.valueOf(obj), null, null, 12, null);
    }

    public static /* synthetic */ void print$default(CheckUpdateRequestV5 checkUpdateRequestV5, Object obj, String str, int i9, Object obj2) {
        if ((i9 & 1) != 0) {
            str = "Request";
        }
        checkUpdateRequestV5.print(obj, str);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0080  */
    private final BatchCheckUpdateConfigResponse sendCheckUpdateRequest(Context context, String checkUpdateUrl, BatchCheckUpdateConfigRequest checkUpdateRequest) throws IOException {
        String str;
        List<CheckUpdateConfigResponse> list;
        if (shouldBlockRequest()) {
            print$default(this, "sendCheckUpdateRequest: 请求被异常缓存屏蔽，跳过本次请求", null, 1, null);
            return null;
        }
        if (!new DeviceInfo(context).isConnectNet()) {
            print$default(this, "sendCheckUpdateRequest: 当前网络不可用", null, 1, null);
            return null;
        }
        print$default(this, "sendCheckUpdateRequest url : " + PrintUtilsKt.printHostDesensitize$default(toUrl(checkUpdateUrl, checkUpdateRequest), null, 1, null), null, 1, null);
        String kitPkg = MspCoreState.of(this.controller.getContext()).packageName();
        if (TextUtils.isEmpty(kitPkg)) {
            str = "";
        } else {
            j.f(kitPkg, "kitPkg");
            if (o.a0(kitPkg, this.pkgName)) {
                str = "?kitversion=" + MspCoreState.of(this.controller.getContext()).versionCode();
            } else {
                str = "";
            }
        }
        print$default(this, e.D("sendCheckUpdateRequest extUrl : ", str), null, 1, null);
        IRequest iRequestBuild = new IRequest.Builder().url(checkUpdateUrl + str).addParams(Constants.BODY, toBody(checkUpdateRequest)).addHeader(HEADER_KEY, this.pkgName).addHeader("Content-Type", "application/x-www-form-urlencoded").addHeader("Content-Encoding", "gzip").setTimeOut(ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR, ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR, -1).build();
        try {
            IResponse iResponseSendRequest = this.client.sendRequest(iRequestBuild);
            print$default(this, "sendCheckUpdateRequest batchResponse isSuccess : " + iResponseSendRequest.isSuccess(), null, 1, null);
            checkResponse(iResponseSendRequest);
            if (!iResponseSendRequest.isSuccess() || iResponseSendRequest.body() == null) {
                StringBuilder sb2 = new StringBuilder("url: ");
                sb2.append(PrintUtilsKt.printHostDesensitize$default(iRequestBuild.getUrl(), null, 1, null));
                sb2.append(" , request: ");
                sb2.append(PrintUtilsKt.printDesensitize$default(checkUpdateRequest, null, 1, null));
                sb2.append(" \n error response: code[");
                sb2.append(iResponseSendRequest.getCode());
                sb2.append("], reason: ");
                sb2.append(iResponseSendRequest.getMessage());
                sb2.append(", \n header[");
                sb2.append(iResponseSendRequest.getHeader());
                sb2.append("],\n body:[");
                byte[] bArrBody = iResponseSendRequest.body();
                sb2.append(bArrBody != null ? new String(bArrBody, kotlin.text.c.f10965a) : null);
                sb2.append("] ");
                error$default(this, sb2.toString(), null, 1, null);
                return null;
            }
            h hVar = BatchCheckUpdateConfigResponse.ADAPTER;
            byte[] bArrBody2 = iResponseSendRequest.body();
            j.d(bArrBody2);
            Object objDecode = hVar.decode(Okio_api_250Kt.unGzip(bArrBody2));
            print$default(this, "url: " + PrintUtilsKt.printHostDesensitize$default(iRequestBuild.getUrl(), null, 1, null) + " \n request: " + PrintUtilsKt.printDesensitize$default(checkUpdateRequest, null, 1, null) + " \n response: " + ((BatchCheckUpdateConfigResponse) objDecode), null, 1, null);
            BatchCheckUpdateConfigResponse batchCheckUpdateConfigResponse = (BatchCheckUpdateConfigResponse) objDecode;
            Integer num = batchCheckUpdateConfigResponse.error_code;
            if (num != null && num.intValue() == 200 && (list = batchCheckUpdateConfigResponse.product) != null && list.size() > 0) {
                print$default(this, "batchResponse : " + PrintUtilsKt.printHostDesensitize$default(batchCheckUpdateConfigResponse, null, 1, null), null, 1, null);
                print$default(this, "batchResponse productList : " + PrintUtilsKt.printHostDesensitize$default(batchCheckUpdateConfigResponse.product, null, 1, null), null, 1, null);
                updateSpTimeParams(iResponseSendRequest);
                batchCheckUpdateConfigResponse.product.get(0);
                return batchCheckUpdateConfigResponse;
            }
            return batchCheckUpdateConfigResponse;
        } catch (Throwable th) {
            error$default(this, "url: " + PrintUtilsKt.printHostDesensitize$default(iRequestBuild.getUrl(), null, 1, null) + " , request: " + PrintUtilsKt.printDesensitize$default(checkUpdateRequest, null, 1, null) + " \n error :" + th + "  ", null, 1, null);
        }
    }

    private final boolean shouldBlockRequest() {
        KitSPUtils kitSPUtils = KitSPUtils.INSTANCE;
        long spLong = kitSPUtils.getSpLong(this.errorCacheTimeKey, 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sbK = dc.a.k("shouldBlockRequest: expireTime ", spLong, " currentTime ");
        sbK.append(jCurrentTimeMillis);
        print$default(this, sbK.toString(), null, 1, null);
        if (spLong <= 0) {
            return false;
        }
        if (jCurrentTimeMillis >= spLong) {
            clearErrorCache();
            print$default(this, "shouldBlockRequest: 异常缓存已过期，清除缓存并允许请求", null, 1, null);
            return false;
        }
        String spString = kitSPUtils.getSpString(this.errorCacheCodeKey);
        if (spString == null) {
            spString = "unknown";
        }
        String spString2 = kitSPUtils.getSpString(this.errorCacheMessageKey);
        print$default(this, e.n(dc.a.l("shouldBlockRequest: 异常缓存未过期，屏蔽请求。错误码: ", spString, ", 错误信息: ", spString2 != null ? spString2 : "unknown", ", 剩余屏蔽时间: "), spLong - jCurrentTimeMillis, "ms"), null, 1, null);
        return true;
    }

    private final String toBody(BatchCheckUpdateConfigRequest requestV4) {
        Base64.Encoder urlEncoder = Base64.getUrlEncoder();
        byte[] bArrEncode = BatchCheckUpdateConfigRequest.ADAPTER.encode(requestV4);
        j.f(bArrEncode, "ADAPTER.encode(requestV4)");
        return dc.a.u("body=", urlEncoder.encodeToString(Okio_api_250Kt.gzip(bArrEncode)), "&sdkVersion=1217");
    }

    private final String toUrl(String checkUpdateUrl, BatchCheckUpdateConfigRequest requestV4) throws IOException {
        Base64.Encoder urlEncoder = Base64.getUrlEncoder();
        byte[] bArrEncode = BatchCheckUpdateConfigRequest.ADAPTER.encode(requestV4);
        j.f(bArrEncode, "ADAPTER.encode(requestV4)");
        return e.m("host : ", checkUpdateUrl, "\nbody : ", urlEncoder.encodeToString(Okio_api_250Kt.gzip(bArrEncode)), "&sdkVersion=1217");
    }

    private final void updateSpTimeParams(IResponse response) {
        String strValueOf = String.valueOf(response.getHeader().get("parting-product-minutes"));
        Logger.d$default(this.logger, "partingProductMinutes", "partingProductMinutes is ".concat(strValueOf), null, null, 12, null);
        this.controller.getDiscreteTimeManager().updateIntervalTimeParamsWithSP(this.INTERVAL_PARAMS, strValueOf);
    }

    public final Logger getLogger() {
        return this.logger;
    }

    public final String getPkgName() {
        return this.pkgName;
    }

    public final IIdProvider getProvider() {
        return this.provider;
    }

    public final BatchCheckUpdateConfigResponse requestUpdateConfig(Context context, String checkUpdateUrl, List<CheckUpdateConfigItem> items, int dimen) {
        Integer num;
        j.g(context, "context");
        j.g(checkUpdateUrl, "checkUpdateUrl");
        j.g(items, "items");
        ArrayList arrayList = new ArrayList();
        CheckUpdateConfigRequest.Builder builder = new CheckUpdateConfigRequest.Builder();
        print$default(this, "++ matchConditions : " + PrintUtilsKt.printDesensitize$default(this.matchConditions, null, 1, null), null, 1, null);
        this.pkgName = this.matchConditions.getPackage_name();
        SystemCondition.Builder builder2 = new SystemCondition.Builder();
        builder2.adg_model(Integer.valueOf(this.matchConditions.getAdg()));
        builder2.build_number(this.matchConditions.getBuild_number());
        builder2.channel_id(this.matchConditions.getChannel_id());
        builder2.package_name(this.matchConditions.getPackage_name());
        builder2.preview(Integer.valueOf(this.matchConditions.getPreview()));
        builder2.region_code(this.matchConditions.getRegionCode());
        builder2.version_code(Integer.valueOf(this.matchConditions.getVersion_code()));
        builder2.platform_os_version(this.matchConditions.getPlatform_os_version());
        builder2.platform_android_version(Integer.valueOf(this.matchConditions.getPlatform_android_version()));
        builder2.version_name = this.matchConditions.getVersionName();
        builder2.resolution_width = Integer.valueOf(this.matchConditions.getResolution_width());
        builder2.resolution_height = Integer.valueOf(this.matchConditions.getResolution_height());
        IIdProvider iIdProvider = this.provider;
        builder2.imei = iIdProvider != null ? iIdProvider.getImei() : null;
        CommonSystemCondition.Builder builder3 = new CommonSystemCondition.Builder();
        IIdProvider iIdProvider2 = this.provider;
        builder3.duid = iIdProvider2 != null ? iIdProvider2.getDuid() : null;
        IIdProvider iIdProvider3 = this.provider;
        builder3.ouid = iIdProvider3 != null ? iIdProvider3.getOuid() : null;
        IIdProvider iIdProvider4 = this.provider;
        builder3.guid = iIdProvider4 != null ? iIdProvider4.getGuid() : null;
        builder3.model = this.matchConditions.getModel();
        builder3.platform_brand = this.matchConditions.getPlatform_brand();
        builder3.android_version = Build.VERSION.RELEASE;
        builder3.os_version = this.controller.getOSVersion();
        print$default(this, "++ SystemCondition : " + PrintUtilsKt.printDesensitize$default(builder2.build(), null, 1, null), null, 1, null);
        ArrayList arrayList2 = new ArrayList();
        boolean z10 = false;
        for (CheckUpdateConfigItem checkUpdateConfigItem : items) {
            if (checkUpdateConfigItem != null) {
                CheckUpdateConfigItem.Builder builder4 = new CheckUpdateConfigItem.Builder();
                builder4.config_code(checkUpdateConfigItem.config_code);
                Integer num2 = checkUpdateConfigItem.version;
                if (num2 != null) {
                    builder4.version(Integer.valueOf(num2.intValue()));
                }
                builder4.config_version = checkUpdateConfigItem.config_version;
                arrayList2.add(builder4.build());
                Integer num3 = checkUpdateConfigItem.config_version;
                if (num3 != null && num3.intValue() == Integer.MIN_VALUE && (num = checkUpdateConfigItem.version) != null && num.intValue() == Integer.MIN_VALUE && !z10) {
                    print$default(this, "++ batchRequestV2 : 说明存在未拉取过的配置,重置请求产品版本", null, 1, null);
                    z10 = true;
                }
            }
        }
        builder.item(arrayList2);
        builder.system_condition(builder2.build());
        builder.product_id = this.productId;
        String string = UUID.randomUUID().toString();
        j.f(string, "randomUUID().toString()");
        builder.req_id(string);
        builder.custom_params.putAll(this.matchConditions.getMap());
        Pair<String, Integer> pairProductVersion = this.controller.productVersion();
        if (pairProductVersion != null) {
            builder.product_version(pairProductVersion.getSecond());
        } else {
            builder.product_version(0);
        }
        if (z10) {
            builder.product_version(0);
        }
        arrayList.add(builder.build());
        BatchCheckUpdateConfigRequest.Builder builder5 = new BatchCheckUpdateConfigRequest.Builder();
        builder5.product.addAll(arrayList);
        builder5.common_system_condition(builder3.build());
        print$default(this, "++ batchRequestV2 : " + PrintUtilsKt.printDesensitize$default(builder5.build(), null, 1, null), null, 1, null);
        BatchCheckUpdateConfigRequest batchCheckUpdateConfigRequestBuild = builder5.build();
        j.f(batchCheckUpdateConfigRequestBuild, "batchRequestV2.build()");
        return sendCheckUpdateRequest(context, checkUpdateUrl, batchCheckUpdateConfigRequestBuild);
    }

    public final void setPkgName(String str) {
        j.g(str, "<set-?>");
        this.pkgName = str;
    }
}
