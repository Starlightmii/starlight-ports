package com.heytap.nearx.tangramconfig.business;

import android.text.TextUtils;
import androidx.view.e;
import com.heytap.common.Logger;
import com.heytap.nearx.tangramconfig.TangramConfigCtrl;
import com.heytap.nearx.tangramconfig.bean.ConfigTrace;
import com.heytap.nearx.tangramconfig.datasource.DirConfig;
import com.heytap.nearx.tangramconfig.stat.Const;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class ErrorHelper {
    private static final String TAG = "CloudConfig-ErrorMr";
    private DirConfig dirConfig;
    private Logger logger;
    private TangramConfigCtrl tangramConfigCtrl;

    public ErrorHelper(TangramConfigCtrl tangramConfigCtrl, DirConfig dirConfig) {
        this.tangramConfigCtrl = tangramConfigCtrl;
        this.dirConfig = dirConfig;
        this.logger = tangramConfigCtrl.getLogger();
    }

    private void print(String str, String str2) {
        Logger logger = this.logger;
        if (logger != null) {
            logger.d(str, str2, null, "");
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    public ConfigResult errorCode(String str, File file) {
        DirConfig dirConfig;
        int currStep;
        if (TextUtils.isEmpty(str) || (dirConfig = this.dirConfig) == null || this.tangramConfigCtrl == null) {
            return null;
        }
        int i9 = 0;
        int iConfigVersion = dirConfig.configVersion(str, 0);
        print(TAG, e.f(iConfigVersion, "---------------configVersion : "));
        if (iConfigVersion > 0) {
            return new ConfigResult(file, 0);
        }
        ConfigTrace configTraceTrace = this.tangramConfigCtrl.trace(str);
        if (configTraceTrace != null) {
            print(TAG, "---------------trace : " + configTraceTrace);
            currStep = configTraceTrace.getCurrStep();
            print(TAG, e.f(currStep, "---------------curStep : "));
        } else {
            currStep = iConfigVersion;
        }
        if (currStep != -101) {
            switch (currStep) {
                case Const.STEP_CONFIG_DELETE_EMERGENCE /* -8 */:
                case Const.STEP_CONFIG_EMERGENCE /* -3 */:
                case -2:
                    i9 = -200;
                    break;
                case Const.STEP_ZIP_DECOMPRESS_FAILED /* -7 */:
                case Const.STEP_MD5_VERIFY_FAILED /* -6 */:
                case Const.STEP_CONFIG_NO_NETWORK /* -4 */:
                    i9 = -100;
                    break;
                case Const.STEP_CONFIG_ALREADY_EXIST /* -5 */:
                    break;
                default:
                    if (iConfigVersion <= 0) {
                        i9 = -1;
                    }
                    break;
            }
        } else {
            i9 = -100;
        }
        print(TAG, e.f(i9, "---------------retCode : "));
        return new ConfigResult(file, i9);
    }
}
