package com.platform.usercenter.common.net.newnet;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.emoji2.text.p;
import com.platform.usercenter.ac.env.AccountUrlManager;
import com.platform.usercenter.common.net.newnet.constant.AcIdSdkNetConstant;
import com.platform.usercenter.common.net.newnet.data.AcIdSdkNetResponse;
import com.platform.usercenter.common.net.newnet.interceptor.AcIdSdkPreHeaderInterceptor;
import com.platform.usercenter.common.util.AcDeviceUtil;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.tools.os.UCRuntimeEnvironment;
import java.io.IOException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import javax.net.ssl.SSLHandshakeException;
import retrofit2.k0;
import retrofit2.n0;
import z7.c;
import z7.d;
import z7.e;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class AcIdSdkNetManager {
    private static final String TAG = "AcIdSdkNetManager.";
    private static volatile AcIdSdkNetManager mInstance;

    public class a implements e {
        public a(AcIdSdkNetManager acIdSdkNetManager) {
        }

        public void d(String str, String str2) {
            AcLogUtil.d(AcIdSdkNetManager.TAG + str, str2);
        }

        @Override // z7.e
        public void e(String str, String str2) {
            AcLogUtil.e(AcIdSdkNetManager.TAG + str, str2);
        }

        @Override // z7.e
        public void i(String str, String str2) {
            AcLogUtil.i(AcIdSdkNetManager.TAG + str, str2);
        }

        public void w(String str, String str2) {
            AcLogUtil.w(AcIdSdkNetManager.TAG + str, str2);
        }
    }

    private AcIdSdkNetManager() {
    }

    public static AcIdSdkNetManager getInstance(Context context) {
        if (mInstance == null) {
            synchronized (AcIdSdkNetManager.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new AcIdSdkNetManager();
                        mInstance.init(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mInstance;
    }

    private String getMessageByCode(int i9) {
        switch (i9) {
            case -417006:
                return "Device network is not available";
            case -417005:
                return "Unknown error";
            case -417004:
                return "Network response error";
            case -417003:
                return "Network request failed";
            case -417002:
                return "SSL certificate error";
            case -417001:
                return "Connection failed. Check your network settings or try again later.";
            default:
                return "unKnown";
        }
    }

    private static <T, E> String getNetMessage(k0<AcIdSdkNetResponse<T, E>> k0Var) {
        String str = k0Var.f12874a.c;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(k0Var.f12874a.b());
        if (str == null) {
            str = "";
        }
        sb2.append(str);
        return sb2.toString();
    }

    private <T, E> AcIdSdkNetResponse<T, E> handleRetrofitError(Throwable th) {
        int i9;
        if (!(th instanceof IOException)) {
            i9 = -417005;
        } else if ((th instanceof SSLHandshakeException) && !TextUtils.isEmpty(th.getMessage()) && (th.getMessage().contains("CertificateExpiredException") || th.getMessage().contains("CertificateNotYetValidException"))) {
            i9 = -417002;
        } else {
            i9 = th instanceof UnknownHostException ? -417006 : -417001;
        }
        String message = th.getMessage() != null ? th.getMessage() : "";
        AcLogUtil.e(TAG, "RetrofitCall onFailure code=" + i9 + " msg=" + message + ", t = " + th);
        return AcIdSdkNetResponse.createError(i9, getMessageByCode(i9), message);
    }

    private void init(Context context) {
        AcLogUtil.d(TAG, "init AcIdSdkNetManager");
        p pVar = new p();
        pVar.d = null;
        pVar.f1574e = null;
        pVar.f1575f = null;
        pVar.d = AcIdSdkNetConstant.a.f8434a;
        pVar.f1574e = AcIdSdkNetConstant.a.f8435b;
        pVar.f1575f = AccountUrlManager.getServerUrl(AcDeviceUtil.isOverseaOp(context));
        pVar.f1572a = 20;
        pVar.c = 20;
        pVar.f1573b = 20;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new AcIdSdkPreHeaderInterceptor(context));
        boolean z10 = UCRuntimeEnvironment.sIsExp;
        e9.a.f8713h = new a(this);
        d dVar = c.f13791a;
        dVar.f13792a = context;
        dVar.f13793b = pVar;
        dVar.c = arrayList;
        com.oplus.account.netrequest.intercepter.d.c = z10;
        com.oplus.account.netrequest.intercepter.d.d = (String) pVar.d;
        com.oplus.account.netrequest.intercepter.d.f7203e = (String) pVar.f1574e;
    }

    private static <T, E> boolean isResponseSuccessful(k0<AcIdSdkNetResponse<T, E>> k0Var) {
        return k0Var != null && k0Var.f12874a.b() == 200;
    }

    public <T> T getAcNetRequestService(Class<T> cls) {
        d dVar = c.f13791a;
        n0 n0VarA = dVar.d;
        if (n0VarA == null) {
            synchronized (dVar) {
                if (n0VarA == null) {
                    try {
                        n0VarA = dVar.a();
                        dVar.d = n0VarA;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        return (T) n0VarA.b(cls);
    }

    public <T, E> AcIdSdkNetResponse<T, E> retrofitCallSync(retrofit2.c<AcIdSdkNetResponse<T, E>> cVar) {
        try {
            k0 k0VarExecute = cVar.execute();
            if (!isResponseSuccessful(k0VarExecute)) {
                return AcIdSdkNetResponse.createError(-417003, getMessageByCode(-417003), getNetMessage(k0VarExecute));
            }
            AcIdSdkNetResponse<T, E> acIdSdkNetResponse = (AcIdSdkNetResponse) k0VarExecute.f12875b;
            String str = TAG;
            StringBuilder sb2 = new StringBuilder("RetrofitCall onResponse httpCode: code=");
            sb2.append(k0VarExecute.f12874a.b());
            sb2.append(", bizCode: ");
            sb2.append(acIdSdkNetResponse == null ? "null" : Integer.valueOf(acIdSdkNetResponse.getCode()));
            AcLogUtil.i(str, sb2.toString());
            return acIdSdkNetResponse == null ? AcIdSdkNetResponse.createError(-417004, getMessageByCode(-417004), getNetMessage(k0VarExecute)) : acIdSdkNetResponse;
        } catch (Throwable th) {
            return handleRetrofitError(th);
        }
    }
}
