package com.oplus.ota.shelf;

import com.heytap.msp.v2.result.BaseAppError;
import com.platform.usercenter.account.ams.ipc.RequestConstant;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f8143a;

    static {
        HashMap map = new HashMap();
        f8143a = map;
        map.put(0, BaseAppError.CODE_SUCCESS_INFO);
        map.put(1, "install_succeeded");
        map.put(-1000, "default_state");
        map.put(-1002, "pkg_is_null");
        map.put(-1001, "uri_not_exist");
        map.put(-1004, "read_error");
        map.put(-1005, "size0");
        map.put(-1006, "file_not_found");
        map.put(Integer.valueOf(RequestConstant.TYPE_GET_SSOID), "install_fail_timeout");
        map.put(-1008, "first_install");
        map.put(-1009, "forbidden");
        map.put(-1010, "have_uninstall");
        map.put(-1011, "have_reject");
        map.put(-1012, "have_install_failed");
        map.put(-1013, "low_version");
        map.put(-1014, "session_error");
        map.put(-1015, "other_error");
    }
}
