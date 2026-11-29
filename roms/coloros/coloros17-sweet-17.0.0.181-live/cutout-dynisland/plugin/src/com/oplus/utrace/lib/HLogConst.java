package com.oplus.utrace.lib;

import com.oplus.systemui.plugins.r8.Rc;

/* JADX INFO: loaded from: classes.dex */
public final class HLogConst {
    public static final int CODE_HLOG_CONFIG_ENV_DEFAULT = -1;
    public static final int CODE_HLOG_CONFIG_ENV_DEV = 0;
    public static final int CODE_HLOG_CONFIG_ENV_RELEASE = 1;
    public static final boolean DEFAULT_LOG_ENABLE = false;
    public static final int DEFAULT_LOG_EXPIRE_DAYS = 7;
    public static final int DEFAULT_MAX_LOG_FILES_MB = 500;
    public static final int DEFAULT_MAX_LOG_FILE_SIZE_MB = 4;
    public static final String HLOG_BUSINESS_NAME = "ums";
    public static final String HLOG_PKG = "com.heytap.log";
    public static final int HLOG_UPLOAD_MAX_SIZE = 10;
    public static final String KEY_BUSINESS = "business";
    public static final String KEY_END_TIME = "endTime";
    public static final String KEY_EXTRAS = "key_extras";
    public static final String KEY_EXTRAS_SIM_FD_TIMEOUT = "simulate_fd_timeout";
    public static final String KEY_EXTRAS_UPLOAD_FLAG = "suggested_upload_flag";
    public static final String KEY_HLOG_CONFIG_ENV = "HLOG_CONFIG_ENV";
    public static final String KEY_LOG_ENABLED = "log_enabled";
    public static final String KEY_LOG_ENABLED_V2 = "log_enabled_v2";
    public static final String KEY_LOG_EXPIRE_DAYS = "log_expire_days";
    public static final String KEY_LOG_EXPIRE_DAYS_V2 = "log_expire_days_v2";
    public static final String KEY_MAX_FILE_SIZE = "maxFileSize";
    public static final String KEY_MAX_LOG_FILES_MB = "max_log_files_mb";
    public static final String KEY_MAX_LOG_FILE_SIZE_MB = "max_log_file_size_mb";
    public static final String KEY_MODULE_NAME = "module";
    public static final String KEY_RAW_CONTENT = "rawContent";
    public static final String KEY_SEND_FROM = "sendFrom";
    public static final String KEY_SIZE = "size";
    public static final String KEY_START_TIME = "startTime";
    public static final String KEY_TRACE_ID = "traceId";
    public static final String KEY_TRACE_PKG = "tracePkg";
    public static final String KEY_UPLOAD_FLAG = "uploadFlag";
    public static final String KEY_USE_WIFI = "useWifi";
    public static final String METHOD_GET_LOG_CONFIG = "get_log_config";
    public static final String PUSH_TO_UPLOAD_ACTION = "com.oplus.pantanal.log.upload";
    public static final HLogConst INSTANCE = new HLogConst();
    private static final Rc LOG_FILE_SIZE_MB_RANGE = new Rc(1, 8, 1);

    private HLogConst() {
    }

    public static /* synthetic */ void getKEY_LOG_ENABLED$annotations() {
    }

    public static /* synthetic */ void getKEY_LOG_EXPIRE_DAYS$annotations() {
    }

    public final Rc getLOG_FILE_SIZE_MB_RANGE() {
        return LOG_FILE_SIZE_MB_RANGE;
    }
}
