package com.oplus.drs.rom.sdk.comm.exception;

/* JADX INFO: loaded from: classes.dex */
public enum StorageExceptionType {
    DB_FULL;

    private final String code = "sdk_storage_db_full";
    private final String description = "数据库已满";

    public String getCode() {
        return this.code;
    }

    public String getDescription() {
        return this.description;
    }
}
