package com.oplus.drs.statistics.data;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.oplus.drs.statistics.OTrackContext;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.AbstractC0656wi;
import com.oplus.systemui.plugins.r8.Gm;
import com.oplus.systemui.plugins.r8.Hm;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class TrackEvent {
    protected static final String APP_ID = "appId";
    protected static final String APP_ID_STR = "appIdStr";
    protected static final String APP_NAME = "appName";
    protected static final String APP_PACKAGE = "appPackage";
    protected static final String APP_SESSION_ID = "statSId";
    protected static final String APP_VERSION = "appVersion";
    public static final String CONTENT_VALUES = "contentValues";
    protected static final String DATA_TYPE = "dataType";
    protected static final String HEADER_FLAG = "headerFlag";
    protected static final String SSOID = "ssoid";
    private static final String TAG = "TrackEvent";
    private final Context mContext;
    private int mHeaderFlag;
    private final ArrayMap<String, Object> mTrackInfo;
    private String mAppId = "";
    private String mPackageName = "";
    private String mVersionName = "";
    private String mAppName = "";

    public TrackEvent(Context context) {
        Objects.requireNonNull(context, "TrackEvent: context is null");
        this.mContext = context;
        this.mTrackInfo = new ArrayMap<>();
    }

    public void addTrackInfo(String str, int i) {
        this.mTrackInfo.put(str, Integer.valueOf(i));
    }

    public String getAppId() {
        return this.mAppId;
    }

    public String getAppName() {
        return this.mAppName;
    }

    public Context getContext() {
        return this.mContext;
    }

    public abstract int getEventType();

    public String getPackageName() {
        return this.mPackageName;
    }

    public Map<String, Object> getTrackInfo() {
        return new ArrayMap(this.mTrackInfo);
    }

    public String getVersionName() {
        return this.mVersionName;
    }

    public void initBaseTrackInfo(Context context, String str) {
        setAppId(str);
        this.mTrackInfo.put(DATA_TYPE, Integer.valueOf(getEventType()));
        this.mTrackInfo.put(SSOID, AbstractC0656wi.a.g(SSOID, "0"));
        ArrayMap<String, Object> arrayMap = this.mTrackInfo;
        Hm hm = Gm.a;
        if (hm.a == null) {
            hm.a();
        }
        arrayMap.put(APP_SESSION_ID, hm.a);
        OTrackContext oTrackContext = OTrackContext.get(str);
        if (oTrackContext != null) {
            this.mTrackInfo.put(HEADER_FLAG, Integer.valueOf(oTrackContext.getConfig().getHeaderFlag()));
        }
        this.mTrackInfo.put(APP_VERSION, AbstractC0423o8.z(context));
        this.mTrackInfo.put(APP_PACKAGE, AbstractC0423o8.w(context));
        this.mTrackInfo.put(APP_NAME, AbstractC0423o8.r(context));
    }

    public void setAppId(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mAppId = str;
        addTrackInfo(APP_ID_STR, str);
        if (TextUtils.isDigitsOnly(this.mAppId)) {
            addTrackInfo(APP_ID, Integer.parseInt(this.mAppId));
        }
    }

    public void setAppName(String str) {
        this.mAppName = str;
        addTrackInfo(APP_NAME, str);
    }

    public void setHeaderFlag(int i) {
        this.mHeaderFlag = i;
        addTrackInfo(HEADER_FLAG, i);
    }

    public void setPackageName(String str) {
        this.mPackageName = str;
        addTrackInfo(APP_PACKAGE, str);
    }

    public void setVersionName(String str) {
        this.mVersionName = str;
        addTrackInfo(APP_VERSION, str);
    }

    public void addTrackInfo(String str, long j) {
        this.mTrackInfo.put(str, Long.valueOf(j));
    }

    public void addTrackInfo(String str, boolean z) {
        this.mTrackInfo.put(str, Boolean.valueOf(z));
    }

    public void addTrackInfo(String str, String str2) {
        this.mTrackInfo.put(str, str2);
    }

    public void addTrackInfo(String str, Bundle bundle) {
        this.mTrackInfo.put(str, bundle);
    }
}
