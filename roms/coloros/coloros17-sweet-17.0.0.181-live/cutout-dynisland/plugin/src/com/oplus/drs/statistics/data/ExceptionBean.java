package com.oplus.drs.statistics.data;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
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
        return 1004;
    }

    public String getException() {
        return this.mException;
    }

    public void setCount(int i) {
        this.mCount = i;
        addTrackInfo(EXCEPTION_COUNT, i);
    }

    public void setEventTime(long j) {
        this.mEventTime = j;
        addTrackInfo(EXCEPTION_TIME, j);
    }

    public void setException(String str) {
        this.mException = str;
        addTrackInfo(EXCEPTION, str);
    }

    public String toString() {
        return "exception is :" + getException() + "\ncount is :" + getCount() + "\ntime is :" + getEventTime() + "\n";
    }
}
