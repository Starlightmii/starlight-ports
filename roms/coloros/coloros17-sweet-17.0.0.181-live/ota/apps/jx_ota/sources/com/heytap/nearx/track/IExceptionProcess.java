package com.heytap.nearx.track;

import com.heytap.nearx.visulization_assist.TrackSerializable;

/* JADX INFO: loaded from: classes.dex */
public interface IExceptionProcess {
    boolean filter(Thread thread, Throwable th);

    TrackSerializable getKvProperties();

    String getModuleVersion();
}
