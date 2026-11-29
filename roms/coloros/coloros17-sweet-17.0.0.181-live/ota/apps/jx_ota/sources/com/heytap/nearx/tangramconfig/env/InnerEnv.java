package com.heytap.nearx.tangramconfig.env;

import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
public class InnerEnv {
    private static String BASE_API_URL = null;
    private static final String CHECK_UPDATE_SUFFIX = "/v5/sdk/%scheckUpdate";
    private static final int[] TEST_URL_HOST = {121, 101, 101, 97, 98, 43, 62, 62, 112, 97, 97, 60, 114, 126, 127, 119, 63, 102, 112, 127, 104, 126, 125, 63, 114, 126, 124};
    private static final int[] CN_URL_HOST = {121, 101, 101, 97, 98, 43, 62, 62, 114, 125, 126, 100, 117, 114, 126, 127, 119, 60, 112, 97, 97, 60, 114, 127, 63, 121, 116, 104, 101, 112, 97, 124, 126, 115, 120, 63, 114, 126, 124};

    public static String getMultiProductConfigUpdateUrl(Boolean bool) {
        BASE_API_URL = AreaEnv.toString(CN_URL_HOST);
        if (bool.booleanValue()) {
            BASE_API_URL = AreaEnv.toString(TEST_URL_HOST);
        }
        return e.p(new StringBuilder(), BASE_API_URL, "/v5/sdk/checkUpdate");
    }

    public static String getSingleProductConfigUpdateUrl(String str, String str2) {
        StringBuilder sbS = e.s(str);
        sbS.append("/v5/sdk/" + str2 + "checkUpdate");
        return sbS.toString();
    }

    public static String getSingleProductConfigUpdateUrls(String str, String str2) {
        return String.format(str, str2);
    }

    public static String getSingleProductConfigUpdateUrl(Boolean bool, String str) {
        BASE_API_URL = AreaEnv.toString(CN_URL_HOST);
        if (bool.booleanValue()) {
            BASE_API_URL = AreaEnv.toString(TEST_URL_HOST);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(BASE_API_URL);
        sb2.append("/v5/sdk/" + str + "checkUpdate");
        return sb2.toString();
    }

    public static String getMultiProductConfigUpdateUrl(String str) {
        return e.l(str, "/v5/sdk/checkUpdate");
    }
}
