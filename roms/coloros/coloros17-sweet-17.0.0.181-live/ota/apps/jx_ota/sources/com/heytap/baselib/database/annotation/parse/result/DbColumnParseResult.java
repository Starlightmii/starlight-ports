package com.heytap.baselib.database.annotation.parse.result;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/heytap/baselib/database/annotation/parse/result/DbColumnParseResult;", "", "()V", "addedVersion", "", "getAddedVersion", "()I", "setAddedVersion", "(I)V", "columnName", "", "getColumnName", "()Ljava/lang/String;", "setColumnName", "(Ljava/lang/String;)V", "columnType", "Ljava/lang/Class;", "getColumnType", "()Ljava/lang/Class;", "setColumnType", "(Ljava/lang/Class;)V", "defaultValue", "getDefaultValue", "setDefaultValue", "isUnique", "", "()Z", "setUnique", "(Z)V", "TapDatabase"}, k = 1, mv = {1, 1, 16})
public final class DbColumnParseResult {
    private int addedVersion = 1;
    private String columnName;
    private Class<?> columnType;
    private String defaultValue;
    private boolean isUnique;

    public final int getAddedVersion() {
        return this.addedVersion;
    }

    public final String getColumnName() {
        return this.columnName;
    }

    public final Class<?> getColumnType() {
        return this.columnType;
    }

    public final String getDefaultValue() {
        return this.defaultValue;
    }

    /* JADX INFO: renamed from: isUnique, reason: from getter */
    public final boolean getIsUnique() {
        return this.isUnique;
    }

    public final void setAddedVersion(int i9) {
        this.addedVersion = i9;
    }

    public final void setColumnName(String str) {
        this.columnName = str;
    }

    public final void setColumnType(Class<?> cls) {
        this.columnType = cls;
    }

    public final void setDefaultValue(String str) {
        this.defaultValue = str;
    }

    public final void setUnique(boolean z10) {
        this.isUnique = z10;
    }
}
