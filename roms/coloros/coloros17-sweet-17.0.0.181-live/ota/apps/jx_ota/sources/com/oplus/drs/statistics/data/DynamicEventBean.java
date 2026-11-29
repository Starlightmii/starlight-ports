package com.oplus.drs.statistics.data;

import android.content.Context;
import com.oplus.drs.statistics.DataTypeConstants;

/* JADX INFO: loaded from: classes.dex */
public class DynamicEventBean extends TrackEvent {
    private static final String EVENT_BODY = "eventBody";
    private static final String UPLOAD_MODE = "uploadMode";
    private String mBody;
    private int mUploadMode;

    public DynamicEventBean(Context context, int i9, String str) {
        super(context);
        this.mUploadMode = i9;
        this.mBody = str;
        addTrackInfo(UPLOAD_MODE, i9);
        addTrackInfo(EVENT_BODY, this.mBody);
    }

    public String getBody() {
        return this.mBody;
    }

    @Override // com.oplus.drs.statistics.data.TrackEvent
    public int getEventType() {
        return DataTypeConstants.DYNAMIC_EVENT_TYPE;
    }

    public int getUploadMode() {
        return this.mUploadMode;
    }

    public void setBody(String str) {
        this.mBody = str;
        addTrackInfo(EVENT_BODY, str);
    }

    public void setUploadMode(int i9) {
        this.mUploadMode = i9;
        addTrackInfo(UPLOAD_MODE, i9);
    }

    public String toString() {
        return "uploadMode is :" + this.mUploadMode + "\nbody is :" + getBody() + "\n";
    }
}
