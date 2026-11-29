package com.heytap.nearx.track;

import com.heytap.nearx.track.internal.db.ExceptionEntity;

/* JADX INFO: loaded from: classes.dex */
public abstract class ExceptionAdapter {
    protected static ExceptionAdapter sExceptionAdapter;

    public static void setExceptionAdapter(ExceptionAdapter exceptionAdapter) {
        sExceptionAdapter = exceptionAdapter;
    }

    public abstract boolean recordException(ExceptionEntity exceptionEntity);
}
