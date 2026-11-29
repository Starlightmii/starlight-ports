package com.oplusos.sau.common.utils;

import android.util.Base64;
import com.heytap.mspsdk.constants.MspSdkCode;
import com.oplus.drs.statistics.DataTypeConstants;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f8395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f8396b;
    public static final String c;
    public static final Map d;

    static {
        Charset charset = StandardCharsets.UTF_8;
        f8395a = new String(Base64.decode("Y29tLmNvbG9yb3Muc2F1LmFwcF91cGRhdGU=".getBytes(charset), 2), charset);
        f8396b = new String(Base64.decode("b3Bwby5pbnRlbnQuYWN0aW9uLlNBVV9BUFBfSkFSX1VQR1JBREVfU0VSVklDRQ==".getBytes(charset), 2), charset);
        c = new String(Base64.decode("Y29tLmNvbG9yb3Muc2F1".getBytes(charset), 2), charset);
        new String(Base64.decode("Y29tLm9wcG8ucGVybWlzc2lvbi5zYWZlLlNBVQ==".getBytes(charset), 2), charset);
        d = Collections.unmodifiableMap(new HashMap() { // from class: com.oplusos.sau.common.utils.SauAarConstants$1
            {
                put(Integer.valueOf(DataTypeConstants.USER_ACTION), "MSG_REQUEST_BIND_SERVICE");
                put(Integer.valueOf(MspSdkCode.EXCEPTION_CODE_2001_DOWN_APP), "MSG_REQUEST_APP_CHECK_UPDATE");
                put(Integer.valueOf(MspSdkCode.EXCEPTION_CODE_2002_MISS_MSP_APP_MIN_VERSION), "MSG_REQUEST_APP_START_DOWNLOAD");
                put(Integer.valueOf(MspSdkCode.EXCEPTION_CODE_2003_MISS_SDK_KIT_NAME), "MSG_REQUEST_APP_PAUSED_DOWNLOAD");
                put(Integer.valueOf(MspSdkCode.EXCEPTION_CODE_2004_IPC_BUNDLE_NULL), "MSG_REQUEST_APP_RESUME_DOWNLOAD");
                put(Integer.valueOf(MspSdkCode.EXCEPTION_CODE_2005_NOT_INSTALL_MSP), "MSG_REQUEST_APP_START_INSTALL");
                put(Integer.valueOf(MspSdkCode.CODE_NO_NETWORK), "MSG_RESPONSE_APP_CHECK_RESULT");
                put(Integer.valueOf(MspSdkCode.CODE_REFUSE_GUIDE), "MSG_RESPONSE_APP_DOWNLOAD_SIZE_UPDATE");
                put(Integer.valueOf(MspSdkCode.CODE_FAILED_GET_DOWNLOAD_INFO), "MSG_RESPONSE_APP_INSTALL_RESULT");
                put(Integer.valueOf(MspSdkCode.CODE_FAILED_VERIFIED_APK_FILE), "MSG_RESPONSE_APP_INFO_UPDATE");
                put(1002, "MSG_REQUEST_UNBIND_SERVICE");
                put(2011, "MSG_REQUEST_DATARES_CHECK_UPDATE");
                put(2012, "MSG_REQUEST_DATARES_START_DOWNLOAD");
                put(2013, "MSG_REQUEST_DATARES_PAUSED_DOWNLOAD");
                put(2014, "MSG_REQUEST_DATARES_RESUME_DOWNLOAD");
                put(2015, "MSG_REQUEST_DATARES_START_INSTALL");
                put(Integer.valueOf(MspSdkCode.CODE_METHOD_CALL_EXCEPTION), "MSG_RESPONSE_DATARES_CHECK_RESULT");
                put(Integer.valueOf(MspSdkCode.CODE_REFLECT_EXCEPTION), "MSG_RESPONSE_DATARES_DOWNLOAD_SIZE_UPDATE");
                put(3013, "MSG_RESPONSE_DATARES_INSTALL_RESULT");
                put(3014, "MSG_RESPONSE_DATARES_INFO_UPDATE");
                put(Integer.valueOf(MspSdkCode.EXCEPTION_CODE_2006_NO_EXIST_GUIDE_SDK), "MSG_REQUEST_APP_CANCEL_DOWNLOAD");
                put(2016, "MSG_REQUEST_DATARES_CANCEL_DOWNLOAD");
                put(Integer.valueOf(DataTypeConstants.EXCEPTION), "MSG_REQUEST_RESET_OBSERVER");
                put(Integer.valueOf(DataTypeConstants.SPECIAL_APP_START), "MSG_REQUEST_REGISTER_OBSERVER");
            }
        });
    }
}
