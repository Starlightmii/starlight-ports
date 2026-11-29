package com.oplus.drs.statistics.data;

import android.content.Context;
import com.oplus.drs.statistics.DataTypeConstants;

/* JADX INFO: loaded from: classes.dex */
public class ExceptionBean extends TrackEvent {
    private static final String EXCEPTION = "exception";
    private static final String EXCEPTION_COUNT = "count";
    private static final String EXCEPTION_TIME = "time";
    private int mCount;
    private long mEventTime;
    private String mException;

    public ExceptionBean(Context context) {
        super(context);
    }

    public int getCount() {
        return this.mCount;
    }

    public long getEventTime() {
        return this.mEventTime;
    }

    @Override // com.oplus.drs.statistics.data.TrackEvent
    public int getEventType() {
        return DataTypeConstants.EXCEPTION;
    }

    public String getException() {
        return this.mException;
    }

    public void setCount(int i9) {
        this.mCount = i9;
        addTrackInfo(EXCEPTION_COUNT, i9);
    }

    public void setEventTime(long j2) {
        this.mEventTime = j2;
        addTrackInfo(EXCEPTION_TIME, j2);
    }

    public void setException(String str) {
        this.mException = str;
        addTrackInfo(EXCEPTION, str);
    }

    public String toString() {
        return "exception is :" + getException() + "\ncount is :" + getCount() + "\ntime is :" + getEventTime() + "\n";
    }
}
