package com.heytap.baselib.database.entity;

import android.text.TextUtils;
import androidx.view.e;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010\f\u001a\u0004\u0018\u00010\u0003J\u0012\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000e\u001a\u00020\nH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/heytap/baselib/database/entity/DbTrigger;", "", "mName", "", "mTableName", "mWhen", "mDoSql", "isAfter", "", "mOperationType", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V", "generateSql", "getOperationStr", "operationType", "Companion", "TapDatabase"}, k = 1, mv = {1, 1, 16})
public final class DbTrigger {
    public static final int TYPE_DELETE = 2;
    public static final int TYPE_INSERT = 0;
    public static final int TYPE_UPDATE = 1;
    private final boolean isAfter;
    private final String mDoSql;
    private final String mName;
    private final int mOperationType;
    private final String mTableName;
    private final String mWhen;

    public DbTrigger(String mName, String mTableName, String mWhen, String mDoSql, boolean z10, int i9) {
        j.h(mName, "mName");
        j.h(mTableName, "mTableName");
        j.h(mWhen, "mWhen");
        j.h(mDoSql, "mDoSql");
        this.mName = mName;
        this.mTableName = mTableName;
        this.mWhen = mWhen;
        this.mDoSql = mDoSql;
        this.isAfter = z10;
        this.mOperationType = i9;
    }

    private final String getOperationStr(int operationType) {
        if (operationType == 0) {
            return "insert on ";
        }
        if (operationType == 1) {
            return "update on ";
        }
        if (operationType != 2) {
            return null;
        }
        return "delete on ";
    }

    public final String generateSql() {
        if (TextUtils.isEmpty(this.mName) || TextUtils.isEmpty(this.mTableName) || TextUtils.isEmpty(this.mDoSql)) {
            return null;
        }
        String operationStr = getOperationStr(this.mOperationType);
        if (TextUtils.isEmpty(operationStr)) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder("create trigger if not exists ");
        sb2.append(this.mName);
        sb2.append(this.isAfter ? " after " : " before ");
        sb2.append(operationStr);
        sb2.append(this.mTableName);
        if (!TextUtils.isEmpty(this.mWhen)) {
            sb2.append(" ");
            sb2.append(this.mWhen);
        }
        sb2.append(" for each row begin ");
        return e.p(sb2, this.mDoSql, "; end;");
    }
}
