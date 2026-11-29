package com.heytap.baselib.database.annotation.parse.result;

import com.heytap.baselib.database.annotation.Index;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/heytap/baselib/database/annotation/parse/result/DbTableParseResult;", "", "()V", "addedVersion", "", "getAddedVersion", "()I", "setAddedVersion", "(I)V", "indices", "", "Lcom/heytap/baselib/database/annotation/Index;", "getIndices", "()[Lcom/heytap/baselib/database/annotation/Index;", "setIndices", "([Lcom/heytap/baselib/database/annotation/Index;)V", "[Lcom/heytap/baselib/database/annotation/Index;", "tableName", "", "getTableName", "()Ljava/lang/String;", "setTableName", "(Ljava/lang/String;)V", "TapDatabase"}, k = 1, mv = {1, 1, 16})
public final class DbTableParseResult {
    private int addedVersion;
    private Index[] indices = new Index[0];
    private String tableName;

    public final int getAddedVersion() {
        return this.addedVersion;
    }

    public final Index[] getIndices() {
        return this.indices;
    }

    public final String getTableName() {
        return this.tableName;
    }

    public final void setAddedVersion(int i9) {
        this.addedVersion = i9;
    }

    public final void setIndices(Index[] indexArr) {
        j.h(indexArr, "<set-?>");
        this.indices = indexArr;
    }

    public final void setTableName(String str) {
        this.tableName = str;
    }
}
