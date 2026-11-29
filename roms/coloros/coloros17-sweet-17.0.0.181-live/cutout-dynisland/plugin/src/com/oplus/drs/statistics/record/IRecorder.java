package com.oplus.drs.statistics.record;

import android.content.Context;
import com.oplus.drs.statistics.data.TrackEvent;

/* JADX INFO: loaded from: classes.dex */
public interface IRecorder {
    void addTrackEvent(Context context, String str, TrackEvent trackEvent);
}
