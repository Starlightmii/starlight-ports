package com.platform.usercenter.network.interceptor;

import androidx.view.e;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import com.oplus.ota.enterprise.download.b;
import com.platform.usercenter.BaseApp;
import com.platform.usercenter.basic.provider.UCCommonXor8Provider;
import com.platform.usercenter.network.NetworkModule;
import com.platform.usercenter.network.data.HeaderOpenIdBean;
import com.platform.usercenter.network.header.DeviceSecurityHeader;
import com.platform.usercenter.network.header.HeaderConstant;
import com.platform.usercenter.network.header.IBizHeaderManager;
import com.platform.usercenter.network.header.UCHeaderHelperV1;
import com.platform.usercenter.network.header.UCHeaderHelperV2;
import com.platform.usercenter.network.provider.INetConfigProvider;
import com.platform.usercenter.tools.algorithm.MD5Util;
import com.platform.usercenter.tools.datastructure.StringUtil;
import com.platform.usercenter.tools.log.UCLogUtil;
import com.platform.usercenter.tools.security.AESUtilTest;
import com.platform.usercenter.tools.security.RsaCoder;
import eg.f;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;
import okhttp3.MediaType;
import okhttp3.f0;
import okhttp3.i0;
import okhttp3.j0;
import okhttp3.k0;
import okhttp3.m0;
import okhttp3.v;
import okhttp3.y;
import okhttp3.z;
import okio.Buffer;
import org.json.JSONObject;
import sc.c;

/* JADX INFO: loaded from: classes2.dex */
public class SecurityRequestInterceptor implements z {
    private static final String FORMAT_CONTENT_TYPE = "%s; charset=%s";
    private static final String HEADER_PROTOCOL_VERSION = "3.0";
    private static final int RETRY_NUM = 2;
    private static final int STATUS_CODE_DECRYPT_FAIL = 222;
    private static final String TAG = "SecurityRequestInterceptor";
    private static final String UTF_8 = "UTF-8";
    private static final String X_R_K = UCCommonXor8Provider.getProviderKeyXor8();
    private final IBizHeaderManager mBizHeaderManager;
    private volatile SecurityKey mSecurityKey;

    public static class Header {
        private static final String CHAR = "\\/";
        private static final String CHAR_L = "/";
        private static final String HEADER_PROTOCOL_VERSION = "3.0";
        public static final String HEADER_X_SESSION_TICKET = "X-Session-Ticket";
        private static final String X_PROTOCOL = "X-Protocol";

        /* JADX INFO: Access modifiers changed from: private */
        public Map<String, String> newHeader(SecurityKey securityKey, String str) {
            HashMap map = new HashMap(4);
            map.put(HeaderConstant.HEADER_X_PROTOCOL_VERSION, HEADER_PROTOCOL_VERSION);
            map.put(UCHeaderHelperV2.X_PROTOCOL_VERSION, HEADER_PROTOCOL_VERSION);
            String strEncrypt = SecurityKey.encrypt(securityKey, str);
            if (strEncrypt == null) {
                map.put(HeaderConstant.HEAD_K_ACCEPT, HeaderConstant.HEAD_V_APPLICATION_JSON);
                return map;
            }
            securityKey.setHeaderSignatureV1(strEncrypt);
            map.put(HeaderConstant.HEAD_K_ACCEPT, HeaderConstant.HEADER_SECURITY_CONTENT_TYPE);
            map.put("X-Security", strEncrypt);
            map.put(UCHeaderHelperV1.HEADER_X_KEY, securityKey.mRsa);
            map.put(UCHeaderHelperV1.HEADER_X_I_V, securityKey.mIvStr);
            if (securityKey.mSecurityTicket != null && !"".equals(securityKey.mSecurityTicket)) {
                map.put(HEADER_X_SESSION_TICKET, securityKey.mSecurityTicket);
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(SecurityRequestInterceptor.X_R_K, securityKey.mRsa);
                jSONObject.put("iv", securityKey.mIvStr);
                jSONObject.put("sessionTicket", securityKey.mSecurityTicket);
                String string = jSONObject.toString();
                if (string.contains(CHAR)) {
                    string = string.replace(CHAR, CHAR_L);
                }
                String strEncode = URLEncoder.encode(string, SecurityRequestInterceptor.UTF_8);
                String strEncode2 = URLEncoder.encode(strEncrypt, SecurityRequestInterceptor.UTF_8);
                securityKey.setHeaderSignatureV2(strEncode2);
                map.put(UCHeaderHelperV2.X_SAFETY, strEncode2);
                map.put("X-Protocol", strEncode);
            } catch (Exception e3) {
                map.put(UCHeaderHelperV2.X_SAFETY, "");
                map.put("X-Protocol", "");
                UCLogUtil.e(SecurityRequestInterceptor.TAG, "v2 header is error = " + e3);
            }
            return map;
        }
    }

    public static class RequestWrapper {
        static final int REQUEST_ENCRYPT_BODY_FAIL = 11095220;
        static final int REQUEST_ENCRYPT_HEAD_FAIL = 11095221;
        static final int REQUEST_SUCCESS = 11095219;
        final int code;
        final String message;
        final f0 request;

        private RequestWrapper(int i9, String str, f0 f0Var) {
            this.code = i9;
            this.message = str;
            this.request = f0Var;
        }

        public static RequestWrapper create(int i9, String str, f0 f0Var) {
            return new RequestWrapper(i9, str, f0Var);
        }
    }

    public static class ResponseWrapper {
        static final int BODY_IS_NULL = 10095221;
        static final int FAIL_DECRYPT = 10095224;
        static final int FAIL_SIGNATURE_NOT_FOUND = 10095222;
        static final int FAIL_SIGNATURE_VERIFY = 10095223;
        static final int HTTP_FAIL = 10095220;
        static final int SUCCESS = 10095219;
        final int code;
        final String message;
        final k0 response;

        private ResponseWrapper(int i9, String str, k0 k0Var) {
            this.code = i9;
            this.message = str;
            this.response = k0Var;
        }

        public static ResponseWrapper create(int i9, String str, k0 k0Var) {
            return new ResponseWrapper(i9, str, k0Var);
        }
    }

    public static class SecurityKey {
        private static final String TAG = "SecurityKey";
        private final String mAes;
        private String mHeaderSignatureV1;
        private String mHeaderSignatureV2;
        private final byte[] mIv;
        private final String mIvStr;
        private final String mRsa;
        private String mSecurityTicket;

        /* JADX INFO: Access modifiers changed from: private */
        public static String decrypt(SecurityKey securityKey, String str) {
            try {
                return AESUtilTest.aesDecryptWithPassKey(str, securityKey.mAes, securityKey.mIv);
            } catch (Exception e3) {
                UCLogUtil.e(TAG, "decrypt = " + e3);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static String encrypt(SecurityKey securityKey, String str) {
            try {
                return AESUtilTest.aesEncryptWithPassKey(str, securityKey.mAes, securityKey.mIv);
            } catch (Exception e3) {
                UCLogUtil.e(TAG, "encrypt" + e3);
                return null;
            }
        }

        private byte[] generateRandom16byte() {
            byte[] bArr = new byte[16];
            new SecureRandom().nextBytes(bArr);
            return bArr;
        }

        public void setHeaderSignatureV1(String str) {
            this.mHeaderSignatureV1 = str;
        }

        public void setHeaderSignatureV2(String str) {
            this.mHeaderSignatureV2 = str;
        }

        public void setSecurityTicket(String str) {
            this.mSecurityTicket = str;
        }

        private SecurityKey() {
            this.mSecurityTicket = "";
            this.mHeaderSignatureV1 = "";
            this.mHeaderSignatureV2 = "";
            byte[] bArrGenerateRandom16byte = generateRandom16byte();
            this.mIv = bArrGenerateRandom16byte;
            this.mIvStr = AESUtilTest.base64EncodeSafe(bArrGenerateRandom16byte);
            String strBase64EncodeSafe = AESUtilTest.base64EncodeSafe(generateRandom16byte());
            this.mAes = strBase64EncodeSafe;
            this.mRsa = RsaCoder.encrypt(strBase64EncodeSafe, RsaCoder.Key);
        }
    }

    public SecurityRequestInterceptor(IBizHeaderManager iBizHeaderManager) {
        this.mBizHeaderManager = iBizHeaderManager;
    }

    private static String bodyToString(i0 i0Var) {
        try {
            Buffer buffer = new Buffer();
            i0Var.c(buffer);
            return buffer.readUtf8();
        } catch (Exception e3) {
            UCLogUtil.e(TAG, "body is parse error = " + e3.getMessage());
            return null;
        }
    }

    private RequestWrapper buildRequest(f0 f0Var, SecurityKey securityKey, String str) {
        String strEncrypt;
        String str2;
        if ("".equals(str)) {
            strEncrypt = null;
            str2 = "request body is empty";
        } else {
            strEncrypt = SecurityKey.encrypt(securityKey, str);
            str2 = strEncrypt == null ? "encrypt body fail" : "encrypt body success";
        }
        Map mapNewHeader = new Header().newHeader(securityKey, DeviceSecurityHeader.getDeviceSecurityHeader(BaseApp.mContext, this.mBizHeaderManager));
        if (HeaderConstant.HEAD_V_APPLICATION_JSON.equals(mapNewHeader.get(HeaderConstant.HEAD_K_ACCEPT))) {
            return RequestWrapper.create(11095221, "head is encrypt fail", plainTextRequest(f0Var));
        }
        c cVarI = f0Var.c.i();
        for (Map.Entry entry : mapNewHeader.entrySet()) {
            cVarI.y((String) entry.getKey(), (String) entry.getValue());
        }
        b bVarC = f0Var.c();
        bVarC.d = cVarI.e().i();
        if (strEncrypt != null) {
            bVarC.e(i0.create(MediaType.parse(formatContentType(true)), strEncrypt));
        }
        return RequestWrapper.create(11095219, str2, bVarC.b());
    }

    private String formatContentType(boolean z10) {
        return (z10 ? HeaderConstant.HEADER_SECURITY_CONTENT_TYPE : HeaderConstant.HEAD_V_APPLICATION_JSON).concat("; charset=UTF-8");
    }

    private ResponseWrapper handlerResponse(k0 k0Var, SecurityKey securityKey) {
        String strE;
        m0 m0Var = k0Var.f12211g;
        if (m0Var == null) {
            return ResponseWrapper.create(10095221, "responseBody is null", k0Var);
        }
        int iB = k0Var.b();
        if (!k0Var.d()) {
            return ResponseWrapper.create(10095220, e.f(iB, "response code is "), k0Var);
        }
        v vVar = k0Var.f12210f;
        if (iB != STATUS_CODE_DECRYPT_FAIL) {
            try {
                strE = m0Var.e();
            } catch (IOException e3) {
                UCLogUtil.e(TAG, "responseBody.string error = " + e3.getMessage());
                strE = null;
            }
            String strDecrypt = SecurityKey.decrypt(securityKey, strE);
            if (strDecrypt == null) {
                return ResponseWrapper.create(10095224, "decrypt is null", k0Var);
            }
            String strA = vVar.a(Header.HEADER_X_SESSION_TICKET);
            securityKey.setSecurityTicket(strA != null ? strA : "");
            j0 j0VarE = k0Var.e();
            j0VarE.f12196g = m0.c(strDecrypt, m0Var.b());
            return ResponseWrapper.create(10095219, "decrypt is success", j0VarE.a());
        }
        String strA2 = vVar.a("X-Signature");
        if (strA2 == null || "".equals(strA2)) {
            return ResponseWrapper.create(10095222, "signature is null", k0Var);
        }
        boolean zIsEmpty = StringUtil.isEmpty(securityKey.mHeaderSignatureV1);
        boolean zIsEmpty2 = StringUtil.isEmpty(securityKey.mHeaderSignatureV2);
        if (!zIsEmpty && !zIsEmpty2) {
            String strMd5Hex = MD5Util.md5Hex(securityKey.mHeaderSignatureV1);
            String strMd5Hex2 = MD5Util.md5Hex(securityKey.mHeaderSignatureV2);
            String str = RsaCoder.Key;
            if (!RsaCoder.doCheck(strMd5Hex, strA2, str) && !RsaCoder.doCheck(strMd5Hex2, strA2, str)) {
                return ResponseWrapper.create(10095223, "v1 v2 decryptResponse code is signature is".concat(strA2), k0Var);
            }
        } else if (!zIsEmpty && !RsaCoder.doCheck(MD5Util.md5Hex(securityKey.mHeaderSignatureV1), strA2, RsaCoder.Key)) {
            return ResponseWrapper.create(10095223, "v1 decryptResponse code is signature is".concat(strA2), k0Var);
        }
        return ResponseWrapper.create(iB, "response decrypt downgrade", k0Var);
    }

    private f0 plainTextRequest(f0 f0Var) {
        this.mSecurityKey = null;
        b bVarC = f0Var.c();
        bVarC.a(HeaderConstant.HEAD_K_ACCEPT, HeaderConstant.HEAD_V_APPLICATION_JSON);
        bVarC.a(UCHeaderHelperV2.X_PROTOCOL_VERSION, HEADER_PROTOCOL_VERSION);
        return bVarC.b();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0068 A[PHI: r4
      0x0068: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v4 java.lang.String) binds: [B:19:0x0051, B:21:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // okhttp3.z
    public k0 intercept(y yVar) throws IOException {
        String guid;
        f fVar = (f) yVar;
        f0 f0Var = fVar.f8760e;
        i0 i0Var = f0Var.d;
        String strConcat = "SecurityRequestInterceptor:".concat(f0Var.d().b());
        if (i0Var == null) {
            UCLogUtil.w(strConcat, "srcBody is null");
            return fVar.b(f0Var);
        }
        String strBodyToString = bodyToString(i0Var);
        if (strBodyToString == null) {
            UCLogUtil.w(strConcat, "body to str is null");
            return fVar.b(f0Var);
        }
        WeakReference<INetConfigProvider> weakReference = NetworkModule.Builder.configProvider;
        String imei = null;
        Object[] objArr = 0;
        if (weakReference != null && weakReference.get() != null) {
            INetConfigProvider iNetConfigProvider = weakReference.get();
            if (iNetConfigProvider.isDebug() && !iNetConfigProvider.isEncryption()) {
                IBizHeaderManager iBizHeaderManager = this.mBizHeaderManager;
                if (iBizHeaderManager != null) {
                    imei = iBizHeaderManager.getImei(BaseApp.mContext);
                    HeaderOpenIdBean headerOpenId = this.mBizHeaderManager.getHeaderOpenId(BaseApp.mContext);
                    if (headerOpenId != null) {
                        guid = headerOpenId.getGuid();
                    } else {
                        guid = "";
                    }
                } else {
                    guid = "";
                }
                b bVarC = f0Var.c();
                bVarC.c(HeaderConstant.HEAD_K_ACCEPT, HeaderConstant.HEAD_V_APPLICATION_JSON);
                bVarC.c(HeaderConstant.HEADER_X_PROTOCOL_VERSION, HEADER_PROTOCOL_VERSION);
                if (guid == null) {
                    guid = "";
                }
                bVarC.c("X-Client-GUID", guid);
                bVarC.c(Fields.IMEI_FIELD, imei != null ? imei : "");
                bVarC.e(i0.create(MediaType.parse(formatContentType(false)), strBodyToString));
                return fVar.b(bVarC.b());
            }
        }
        SecurityKey securityKey = this.mSecurityKey;
        if (securityKey == null) {
            securityKey = new SecurityKey();
            this.mSecurityKey = securityKey;
        }
        RequestWrapper requestWrapperBuildRequest = buildRequest(f0Var, securityKey, strBodyToString);
        if (requestWrapperBuildRequest.code != 11095219) {
            UCLogUtil.w(strConcat, requestWrapperBuildRequest.message);
            return fVar.b(requestWrapperBuildRequest.request);
        }
        ResponseWrapper responseWrapperHandlerResponse = handlerResponse(fVar.b(requestWrapperBuildRequest.request), securityKey);
        for (int i9 = 1; i9 <= 2; i9++) {
            int i10 = responseWrapperHandlerResponse.code;
            if (i10 == 10095219 || i10 == 10095220) {
                return responseWrapperHandlerResponse.response;
            }
            if (i10 == 10095221 || i10 == 10095222 || i10 == 10095223) {
                UCLogUtil.w(strConcat, responseWrapperHandlerResponse.message);
                this.mSecurityKey = null;
                return responseWrapperHandlerResponse.response;
            }
            if (i10 == 10095224 || i10 == STATUS_CODE_DECRYPT_FAIL) {
                responseWrapperHandlerResponse.response.close();
                if (i9 == 2) {
                    break;
                }
                UCLogUtil.w(strConcat, "start second request = " + responseWrapperHandlerResponse.message);
                responseWrapperHandlerResponse = handlerResponse(fVar.b(requestWrapperBuildRequest.request), securityKey);
            }
        }
        UCLogUtil.w(strConcat, "second request fail, retry request to plant text");
        return fVar.b(plainTextRequest(f0Var));
    }
}
