package com.platform.usercenter.common.net;

import android.content.Context;
import androidx.view.e;
import com.google.gson.JsonSyntaxException;
import com.platform.account.net.NetRequestManager;
import com.platform.account.net.app.AppConfig;
import com.platform.account.net.app.AppEnv;
import com.platform.account.net.log.CloudLogLevel;
import com.platform.account.net.netrequest.uc.CoreResponse;
import com.platform.usercenter.ac.env.AccountUrlProvider;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.account.ams.trace.AcChainManager;
import com.platform.usercenter.account.ams.trace.AcTraceConstant;
import com.platform.usercenter.account.ams.trace.AcTraceHelper;
import com.platform.usercenter.common.util.AcLogUtil;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Objects;
import retrofit2.HttpException;
import retrofit2.c;
import retrofit2.f;
import retrofit2.k0;
import retrofit2.n0;
import ve.a;
import ve.b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AcNetworkBase {
    private static final String TAG = "AcNetworkBase";
    protected Context mContext;
    private n0 mRetrofit;
    private AccountUrlProvider mUrlProvider;

    public interface RequestCallBack<T> {
        void call(AcApiResponse<T> acApiResponse);
    }

    public AcNetworkBase(Context context) {
        init(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T> AcApiResponse<T> handleRetrofitError(Throwable th, c<CoreResponse<T>> cVar, String str) {
        int iCode;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (th instanceof JsonSyntaxException) {
            iCode = th.getCause() instanceof NumberFormatException ? -1000 : -1004;
        } else if (th instanceof HttpException) {
            iCode = ((HttpException) th).code();
        } else if (th instanceof SocketTimeoutException) {
            iCode = -1002;
        } else if (th instanceof ConnectException) {
            iCode = -1003;
        } else {
            iCode = th instanceof UnknownHostException ? -1005 : -1001;
        }
        int i9 = iCode;
        String message = th.getMessage();
        AcLogUtil.e(TAG, "RetrofitCall onFailure code=" + i9 + " msg=" + message);
        AcChainManager.addChainNode(str, this.mContext, AcTraceHelper.mapOfNetResponse(cVar.request().d().d, i9, message), jCurrentTimeMillis, System.currentTimeMillis(), AcTraceConstant.METHOD_ID_NETWORK_RESPONSE, null, null, null, null);
        return new AcApiResponse<>(i9, message, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T> AcApiResponse<T> handleRetrofitResponse(k0<CoreResponse<T>> k0Var, c<CoreResponse<T>> cVar, String str) {
        int code;
        String remark;
        CoreResponse.ErrorResp errorResp;
        CoreResponse coreResponse = (CoreResponse) k0Var.f12875b;
        long jCurrentTimeMillis = System.currentTimeMillis();
        okhttp3.k0 k0Var2 = k0Var.f12874a;
        if (coreResponse != null && coreResponse.isSuccess() && coreResponse.data != null) {
            AcLogUtil.i(TAG, "RetrofitCall onResponse Success, code: " + k0Var2.b() + ", bizCode: " + coreResponse.code);
            AcChainManager.addChainNode(str, this.mContext, AcTraceHelper.mapOfNetResponse(cVar.request().d().d, coreResponse.code, coreResponse.message), jCurrentTimeMillis, System.currentTimeMillis(), AcTraceConstant.METHOD_ID_NETWORK_RESPONSE, null, null, coreResponse.data != null ? "not empty" : "empty", null);
            ResponseEnum responseEnum = ResponseEnum.SUCCESS;
            return new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), coreResponse.data);
        }
        if (!k0Var2.d()) {
            code = k0Var2.b();
            remark = k0Var2.c;
        } else if (coreResponse != null && (errorResp = coreResponse.error) != null) {
            code = errorResp.code;
            remark = errorResp.message;
        } else if (coreResponse == null || coreResponse.data != null) {
            ResponseEnum responseEnum2 = ResponseEnum.NETWORK_UNKNOWN_ERROR;
            code = responseEnum2.getCode();
            remark = responseEnum2.getRemark();
        } else {
            ResponseEnum responseEnum3 = ResponseEnum.NETWORK_DATA_NULL;
            code = responseEnum3.getCode();
            remark = responseEnum3.getRemark();
        }
        int i9 = code;
        StringBuilder sbR = e.r(i9, "RetrofitCall onResponse failed: code = ", ", bizCode: ");
        sbR.append(coreResponse == null ? "null" : Integer.valueOf(coreResponse.code));
        sbR.append(", msg=");
        sbR.append(remark);
        AcLogUtil.i(TAG, sbR.toString());
        AcChainManager.addChainNode(str, this.mContext, AcTraceHelper.mapOfNetResponse(cVar.request().d().d, i9, remark), jCurrentTimeMillis, System.currentTimeMillis(), AcTraceConstant.METHOD_ID_NETWORK_RESPONSE, null, null, null, null);
        return new AcApiResponse<>(i9, remark, null);
    }

    public synchronized n0 getRetrofit(String str) {
        if (str == null) {
            try {
                n0 n0Var = this.mRetrofit;
                str = n0Var != null ? n0Var.c.d : getUrlByEnvironment();
            } catch (Throwable th) {
                throw th;
            }
        }
        n0 n0Var2 = this.mRetrofit;
        if (n0Var2 != null && Objects.equals(n0Var2.c.d, str)) {
            return this.mRetrofit;
        }
        a aVar = new a(str);
        AccountUrlProvider.isDebug();
        a networkBuilder = setNetworkBuilder(str, aVar);
        networkBuilder.getClass();
        this.mRetrofit = new b(networkBuilder).a();
        AcLogUtil.i(TAG, "getNetworkModule baseUrl: " + str);
        return this.mRetrofit;
    }

    public <T> T getRetrofitApi(String str, Class<T> cls) {
        return (T) getRetrofit(str).b(cls);
    }

    public String getUrlByEnvironment() {
        return this.mUrlProvider.getServerUrl();
    }

    public String getUrlByH5() {
        return this.mUrlProvider.getH5StaticUrl();
    }

    public <T> void handleRetrofitCall(c<CoreResponse<T>> cVar, final String str, final RequestCallBack<T> requestCallBack) {
        cVar.k(new f() { // from class: com.platform.usercenter.common.net.AcNetworkBase.1
            @Override // retrofit2.f
            public void onFailure(c<CoreResponse<T>> cVar2, Throwable th) {
                requestCallBack.call(AcNetworkBase.this.handleRetrofitError(th, cVar2, str));
            }

            @Override // retrofit2.f
            public void onResponse(c<CoreResponse<T>> cVar2, k0<CoreResponse<T>> k0Var) {
                requestCallBack.call(AcNetworkBase.this.handleRetrofitResponse(k0Var, cVar2, str));
            }
        });
    }

    public void init(Context context) {
        AcLogUtil.i(TAG, "init start");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.mRetrofit = null;
        AppEnv appEnv = AppEnv.RELEASE;
        CloudLogLevel cloudLogLevel = CloudLogLevel.LEVEL_NONE;
        if (AccountUrlProvider.isDebug()) {
            appEnv = AppEnv.TEST;
            cloudLogLevel = CloudLogLevel.LEVEL_VERBOSE;
        }
        this.mContext = context.getApplicationContext();
        NetRequestManager.getInstance().init(this.mContext, setNetConfig(new AppConfig.Builder().setAppEnv(appEnv).setLogLevel(cloudLogLevel)).build());
        this.mUrlProvider = new AccountUrlProvider.Builder().opUrl(isOverseaOnePlus()).create();
        AcLogUtil.i(TAG, "init NetRequestManager finish, cost time = " + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public abstract boolean isOpen();

    public abstract boolean isOverseaOnePlus();

    public void reset() {
        this.mRetrofit = null;
    }

    public <T> AcApiResponse<T> retrofitCallSync(c<CoreResponse<T>> cVar, String str) {
        try {
            return handleRetrofitResponse(cVar.execute(), cVar, str);
        } catch (Throwable th) {
            return handleRetrofitError(th, cVar, str);
        }
    }

    public void setDefaultEnv(boolean z10) {
        AcLogUtil.i(TAG, "setDefaultEnv op " + z10);
        init(this.mContext);
        this.mUrlProvider = new AccountUrlProvider.Builder().opUrl(z10).create();
    }

    public AppConfig.Builder setNetConfig(AppConfig.Builder builder) {
        return builder;
    }

    public a setNetworkBuilder(String str, a aVar) {
        return aVar;
    }

    public <T> T getRetrofitApi(Class<T> cls) {
        return (T) getRetrofit(getUrlByEnvironment()).b(cls);
    }
}
