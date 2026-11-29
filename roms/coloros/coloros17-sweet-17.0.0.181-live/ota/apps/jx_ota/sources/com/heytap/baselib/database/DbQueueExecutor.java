package com.heytap.baselib.database;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/baselib/database/DbQueueExecutor;", "", "Lcom/heytap/baselib/database/ITapDatabase;", "db", "Lkotlin/n;", "onExecute", "(Lcom/heytap/baselib/database/ITapDatabase;)V", "TapDatabase"}, k = 1, mv = {1, 4, 0})
public interface DbQueueExecutor {
    void onExecute(ITapDatabase db2);
}
