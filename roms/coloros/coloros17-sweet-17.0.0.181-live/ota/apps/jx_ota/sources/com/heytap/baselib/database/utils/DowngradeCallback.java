package com.heytap.baselib.database.utils;

import androidx.view.e;
import j0.a;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/baselib/database/utils/DowngradeCallback;", "", "<init>", "()V", "Lj0/a;", "db", "", "oldVersion", "newVersion", "Lkotlin/n;", "onDowngrade", "(Lj0/a;II)V", "TapDatabase"}, k = 1, mv = {1, 4, 0})
public class DowngradeCallback {
    public void onDowngrade(a db2, int oldVersion, int newVersion) {
        throw new SQLiteDowngradeException(e.g(oldVersion, "Can't downgrade database from version ", newVersion, " to "));
    }
}
