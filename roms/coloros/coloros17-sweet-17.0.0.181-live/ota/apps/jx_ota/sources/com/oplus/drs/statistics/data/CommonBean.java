package com.oplus.drs.statistics.data;

import android.content.Context;
import com.oplus.drs.statistics.DataTypeConstants;
import java.util.Map;
import v6.a;

/* JADX INFO: loaded from: classes.dex */
public class CommonBean extends TrackEvent {
    protected static final String EVENT_ID = "eventID";
    protected static final String LOG_MAP = "logMap";
    protected static final String LOG_TAG = "logTag";
    private int mAppId;
    private String mEventId;
    protected String mLogMap;
    private String mLogTag;

    public CommonBean(Context context) {
        super(context);
        this.mLogMap = "";
        this.mLogTag = "";
        this.mEventId = "";
        this.mAppId = 0;
    }

    public int getAppID() {
        return this.mAppId;
    }

    public String getEventID() {
        return this.mEventId;
    }

    @Override // com.oplus.drs.statistics.data.TrackEvent
    public int getEventType() {
        return DataTypeConstants.COMMON;
    }

    public String getLogMap() {
        return this.mLogMap;
    }

    public String getLogTag() {
        return this.mLogTag;
    }

    public void setAppId(int i9) {
        this.mAppId = i9;
        addTrackInfo("appId", i9);
    }

    public void setEventID(String str) {
        this.mEventId = str;
        addTrackInfo(EVENT_ID, str);
    }

    public void setLogMap(Map<String, String> map) {
        String string = a.G(map).toString();
        this.mLogMap = string;
        addTrackInfo("logMap", string);
    }

    public void setLogTag(String str) {
        this.mLogTag = str;
        addTrackInfo("logTag", str);
    }

    public String toString() {
        return " type is :" + getEventType() + ", tag is :" + getLogTag() + ", eventID is :" + getEventID() + ", map is :" + getLogMap();
    }

    public void setLogMap(String str) {
        if (str == null) {
            str = "";
        }
        this.mLogMap = str;
        addTrackInfo("logMap", str);
    }

    public CommonBean(Context context, String str, String str2) {
        super(context);
        this.mLogMap = "";
        this.mAppId = 0;
        this.mLogTag = str;
        this.mEventId = str2;
        addTrackInfo("logTag", str);
        addTrackInfo(EVENT_ID, this.mEventId);
    }

    public CommonBean(Context context, String str, String str2, String str3) {
        super(context);
        this.mLogMap = "";
        this.mAppId = 0;
        this.mLogTag = str2;
        this.mEventId = str3;
        setAppId(str);
        addTrackInfo("logTag", this.mLogTag);
        addTrackInfo(EVENT_ID, this.mEventId);
    }
}
