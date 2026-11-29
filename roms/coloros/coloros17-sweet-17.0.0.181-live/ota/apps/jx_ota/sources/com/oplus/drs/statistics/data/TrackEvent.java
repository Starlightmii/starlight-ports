package com.oplus.drs.statistics.data;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.oplus.drs.core.db.service.k;
import com.oplus.drs.statistics.OTrackContext;
import gb.f;
import hb.a;
import java.util.Map;
import java.util.Objects;
import u4.d;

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

    public void addTrackInfo(String str, int i9) {
        this.mTrackInfo.put(str, Integer.valueOf(i9));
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
        this.mTrackInfo.put("dataType", Integer.valueOf(getEventType()));
        this.mTrackInfo.put(SSOID, a.f9617a.k(SSOID, "0"));
        ArrayMap<String, Object> arrayMap = this.mTrackInfo;
        k kVar = f.f9212a;
        if (kVar.f7430a == null) {
            kVar.a();
        }
        arrayMap.put(APP_SESSION_ID, kVar.f7430a);
        OTrackContext oTrackContext = OTrackContext.get(str);
        if (oTrackContext != null) {
            this.mTrackInfo.put(HEADER_FLAG, Integer.valueOf(oTrackContext.getConfig().getHeaderFlag()));
        }
        this.mTrackInfo.put("appVersion", d.N(context));
        this.mTrackInfo.put("appPackage", d.C(context));
        this.mTrackInfo.put("appName", d.w(context));
    }

    public void setAppId(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mAppId = str;
        addTrackInfo(APP_ID_STR, str);
        if (TextUtils.isDigitsOnly(this.mAppId)) {
            addTrackInfo("appId", Integer.parseInt(this.mAppId));
        }
    }

    public void setAppName(String str) {
        this.mAppName = str;
        addTrackInfo("appName", str);
    }

    public void setHeaderFlag(int i9) {
        this.mHeaderFlag = i9;
        addTrackInfo(HEADER_FLAG, i9);
    }

    public void setPackageName(String str) {
        this.mPackageName = str;
        addTrackInfo("appPackage", str);
    }

    public void setVersionName(String str) {
        this.mVersionName = str;
        addTrackInfo("appVersion", str);
    }

    public void addTrackInfo(String str, long j2) {
        this.mTrackInfo.put(str, Long.valueOf(j2));
    }

    public void addTrackInfo(String str, boolean z10) {
        this.mTrackInfo.put(str, Boolean.valueOf(z10));
    }

    public void addTrackInfo(String str, String str2) {
        this.mTrackInfo.put(str, str2);
    }

    public void addTrackInfo(String str, Bundle bundle) {
        this.mTrackInfo.put(str, bundle);
    }
}
