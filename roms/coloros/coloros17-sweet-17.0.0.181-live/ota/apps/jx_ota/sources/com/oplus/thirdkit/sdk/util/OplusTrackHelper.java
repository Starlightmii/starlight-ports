package com.oplus.thirdkit.sdk.util;

import android.content.Context;
import com.oplus.drs.statistics.OplusTrack;
import com.oplus.thirdkit.sdk.diagnosis.resultBean.ErrorData;
import com.oplus.thirdkit.sdk.diagnosis.resultBean.RepairResult;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class OplusTrackHelper {
    private static final String EVENT_ID = "switch";
    private static final String TAG = "OplusTrackManager";
    private static final String TYPE_DETECT = "detect";
    private static final String TYPE_REPAIR = "repair";
    private static final String UPLOAD_APPID = "115200";
    private static final String UPLOAD_KEY_ID = "id";
    private static final String UPLOAD_KEY_PARAMS = "params";
    private static final String UPLOAD_KEY_REPAIR_RESULT = "result";
    private static final String UPLOAD_KEY_SUGGEST = "suggest";
    private static final String UPLOAD_KEY_TYPE = "type";
    private static final String UPLOAD_LOG_TAG = "diagnosis";
    private static OplusTrackHelper mOplusTrackHelper = null;
    private static boolean sIsNotInitialized = true;
    private Context mContext;

    private void doUpload(Context context, HashMap<String, String> map) {
        if (context == null) {
            LogUtil.d(TAG, "doUpload fail, context null");
            return;
        }
        ensureTrackInitialized(context);
        LogUtil.d(TAG, "doUpload: " + map);
        OplusTrack.getInstance(UPLOAD_APPID).onCommon(context, UPLOAD_LOG_TAG, EVENT_ID, map);
    }

    private static synchronized void ensureTrackInitialized(Context context) {
        if (sIsNotInitialized) {
            sIsNotInitialized = false;
            OplusTrack.getInstance(UPLOAD_APPID).init(context, true);
            LogUtil.d(TAG, "init upload appid");
        }
    }

    public static synchronized OplusTrackHelper getInstance() {
        try {
            if (mOplusTrackHelper == null) {
                mOplusTrackHelper = new OplusTrackHelper();
            }
        } catch (Throwable th) {
            throw th;
        }
        return mOplusTrackHelper;
    }

    public void doUploadDetect(String str, ErrorData errorData) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", TYPE_DETECT);
        linkedHashMap.put("id", str);
        if (errorData != null) {
            linkedHashMap.put(UPLOAD_KEY_SUGGEST, errorData.getErrorNo());
            linkedHashMap.put("params", Arrays.toString(errorData.getParams()));
        }
        doUpload(this.mContext, linkedHashMap);
    }

    public void doUploadRepair(String str, RepairResult repairResult) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", TYPE_REPAIR);
        linkedHashMap.put("id", str);
        if (repairResult != null) {
            linkedHashMap.put(UPLOAD_KEY_REPAIR_RESULT, repairResult.getResult());
        }
        doUpload(this.mContext, linkedHashMap);
    }

    public void init(Context context) {
        if (context != null) {
            this.mContext = context;
        }
    }
}
