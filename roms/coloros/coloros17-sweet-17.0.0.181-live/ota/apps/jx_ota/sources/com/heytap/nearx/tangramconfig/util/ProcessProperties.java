package com.heytap.nearx.tangramconfig.util;

import android.app.Application;
import android.content.Context;
import androidx.view.e;
import com.heytap.common.Logger;
import com.heytap.nearx.tangramconfig.AreaHostServiceKt;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.device.SystemPropertyReflect;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0007J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u0013J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u0013H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\tR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/heytap/nearx/tangramconfig/util/ProcessProperties;", "", "()V", "TAG", "", "TRACK_BOOT_REGION", "TRACK_OP_REGION", "TRACK_REGION", "getTRACK_REGION$com_heytap_nearx_tangramconfig", "()Ljava/lang/String;", "USER_OPLUS_REGION", "USER_OPPO_REGION", "USER_PI_REGION", "USER_REGION", "getUSER_REGION$com_heytap_nearx_tangramconfig", "WHO_IS_YOUR_LOWER", "", "getCountryCode", "context", "Landroid/content/Context;", "logger", "Lcom/heytap/common/Logger;", "getProcessName", "pid", "", "isForeign", "", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ProcessProperties {
    public static final ProcessProperties INSTANCE = new ProcessProperties();
    public static final String TAG = "ProcessProperties";
    public static final String TRACK_BOOT_REGION = "ro.boot.regionmark";
    public static final String TRACK_OP_REGION = "ro.vendor.oplus.regionmark";
    private static final String TRACK_REGION;
    public static final String USER_OPLUS_REGION = "persist.sys.oplus.region";
    public static final String USER_OPPO_REGION = "persist.sys.oppo.region";
    public static final String USER_PI_REGION = "ro.oplus.pipeline.region";
    private static final String USER_REGION;
    private static final byte[] WHO_IS_YOUR_LOWER;

    static {
        byte[] bArr = {111, 112, 112, 111};
        WHO_IS_YOUR_LOWER = bArr;
        StringBuilder sb2 = new StringBuilder("persist.sys.");
        Charset charset = c.f10965a;
        USER_REGION = e.p(sb2, new String(bArr, charset), ".region");
        TRACK_REGION = "ro." + new String(bArr, charset) + ".regionmark";
    }

    private ProcessProperties() {
    }

    public static final String getCountryCode(Context context, Logger logger) {
        j.g(context, "context");
        try {
            SystemPropertyReflect systemPropertyReflect = SystemPropertyReflect.INSTANCE;
            String str = systemPropertyReflect.get("persist.sys.oplus.region", "");
            if (str.length() > 0) {
                if (logger == null) {
                    return str;
                }
                Logger.v$default(logger, TAG, "==== getOplusCountryCode【" + str + "】 from UserRegionCode", null, null, 12, null);
                return str;
            }
            String str2 = systemPropertyReflect.get("persist.sys.oppo.region", "");
            if (str2.length() > 0) {
                if (logger != null) {
                    Logger.v$default(logger, TAG, "==== getOplusCountryCode【" + str2 + "】 from UserRegionCode", null, null, 12, null);
                }
                return str2;
            }
            try {
                String str3 = SystemPropertyReflect.INSTANCE.get(USER_REGION, "");
                if (str3 != null && str3.length() != 0) {
                    if (logger != null) {
                        Logger.v$default(logger, TAG, "==== getCountryCode【" + str3 + "】 from UserRegionCode", null, null, 12, null);
                    }
                    return str3;
                }
            } catch (Exception e3) {
                if (logger != null) {
                    String message = e3.getMessage();
                    Logger.e$default(logger, TAG, message == null ? "getUserRegionError" : message, e3, null, 8, null);
                }
            }
            try {
                String str4 = SystemPropertyReflect.INSTANCE.get("ro.oplus.pipeline.region", "");
                if (str4.length() > 0) {
                    if (logger != null) {
                        Logger.v$default(logger, TAG, "==== getPICountryCode【" + str4 + "】 from TrackRegionCode", null, null, 12, null);
                    }
                    return str4;
                }
            } catch (Exception e10) {
                if (logger != null) {
                    String message2 = e10.getMessage();
                    Logger.e$default(logger, TAG, message2 == null ? "getTrackRegionError" : message2, e10, null, 8, null);
                }
            }
            try {
                String str5 = SystemPropertyReflect.INSTANCE.get(TRACK_REGION, "");
                if (str5 != null && str5.length() != 0) {
                    if (logger != null) {
                        Logger.v$default(logger, TAG, "==== getCountryCode【" + str5 + "】 from TrackRegionCode", null, null, 12, null);
                    }
                    return str5;
                }
            } catch (Exception e11) {
                if (logger != null) {
                    String message3 = e11.getMessage();
                    Logger.e$default(logger, TAG, message3 == null ? "getTrackRegionError" : message3, e11, null, 8, null);
                }
            }
            try {
                SystemPropertyReflect systemPropertyReflect2 = SystemPropertyReflect.INSTANCE;
                String str6 = systemPropertyReflect2.get("ro.vendor.oplus.regionmark", "");
                if (str6 != null && str6.length() != 0) {
                    if (logger != null) {
                        Logger.v$default(logger, TAG, "==== getCountryCode【" + str6 + "】 from TrackRegionCode", null, null, 12, null);
                    }
                    return str6;
                }
                String str7 = systemPropertyReflect2.get("ro.boot.regionmark", "");
                if (str7 != null && str7.length() != 0) {
                    if (logger != null) {
                        Logger.v$default(logger, TAG, "==== getCountryCode【" + str7 + "】 from TrackRegionCode", null, null, 12, null);
                    }
                    return str7;
                }
            } catch (Exception e12) {
                if (logger != null) {
                    String message4 = e12.getMessage();
                    Logger.e$default(logger, TAG, message4 == null ? "getTrackRegionError" : message4, e12, null, 8, null);
                }
            }
            try {
                String settingCountryCode = context.getResources().getConfiguration().locale.getCountry();
                if (settingCountryCode != null && settingCountryCode.length() != 0) {
                    if (logger != null) {
                        Logger.v$default(logger, TAG, "==== getCountryCode【" + settingCountryCode + "】 from SettingRegionCode", null, null, 12, null);
                    }
                    j.f(settingCountryCode, "settingCountryCode");
                    return settingCountryCode;
                }
            } catch (Exception e13) {
                if (logger != null) {
                    String message5 = e13.getMessage();
                    if (message5 == null) {
                        message5 = "getSettingRegionError";
                    }
                    Logger.e$default(logger, TAG, message5, e13, null, 8, null);
                }
            }
            return "";
        } catch (Exception e14) {
            if (logger != null) {
                String message6 = e14.getMessage();
                Logger.e$default(logger, TAG, message6 == null ? "getUserRegionError" : message6, e14, null, 8, null);
            }
        }
    }

    public static /* synthetic */ String getCountryCode$default(Context context, Logger logger, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            logger = null;
        }
        return getCountryCode(context, logger);
    }

    public static final boolean isForeign(Context context) {
        j.g(context, "context");
        String countryCode$default = getCountryCode$default(context, null, 2, null);
        return ("CN".equals(countryCode$default) || AreaHostServiceKt.OC.equals(countryCode$default)) ? false : true;
    }

    public final String getProcessName(Context context) {
        j.g(context, "context");
        try {
            return Application.getProcessName();
        } catch (Throwable unused) {
            LogUtils.e$default(LogUtils.INSTANCE, "CloudConfig", "无法获取信息", null, new Object[0], 4, null);
            return null;
        }
    }

    public final String getTRACK_REGION$com_heytap_nearx_tangramconfig() {
        return TRACK_REGION;
    }

    public final String getUSER_REGION$com_heytap_nearx_tangramconfig() {
        return USER_REGION;
    }

    private final String getProcessName(int pid) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/" + pid + "/cmdline"));
            try {
                String processName = bufferedReader.readLine();
                if (processName != null && processName.length() != 0) {
                    j.f(processName, "processName");
                    int length = processName.length() - 1;
                    int i9 = 0;
                    boolean z10 = false;
                    while (i9 <= length) {
                        boolean z11 = j.i(processName.charAt(!z10 ? i9 : length), 32) <= 0;
                        if (z10) {
                            if (!z11) {
                                break;
                            }
                            length--;
                        } else if (z11) {
                            i9++;
                        } else {
                            z10 = true;
                        }
                    }
                    processName = processName.subSequence(i9, length + 1).toString();
                }
                try {
                    bufferedReader.close();
                } catch (IOException unused) {
                }
                return processName;
            } catch (Exception unused2) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused3) {
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
