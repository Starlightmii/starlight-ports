package com.google.android.managementapi.device.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Metadata$DataIssue$IssueType {
    public static final Metadata$DataIssue$IssueType CACHED_DATA_USED;
    public static final Metadata$DataIssue$IssueType INTERNAL_ERROR;
    public static final Metadata$DataIssue$IssueType ISSUE_TYPE_UNSPECIFIED;
    public static final Metadata$DataIssue$IssueType PERMISSION_ISSUE;
    public static final Metadata$DataIssue$IssueType SIGNAL_UNDETERMINED;
    public static final Metadata$DataIssue$IssueType UNSUPPORTED_ON_CURRENT_VERSION;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Metadata$DataIssue$IssueType[] f5271a;

    static {
        Metadata$DataIssue$IssueType metadata$DataIssue$IssueType = new Metadata$DataIssue$IssueType("ISSUE_TYPE_UNSPECIFIED", 0);
        ISSUE_TYPE_UNSPECIFIED = metadata$DataIssue$IssueType;
        Metadata$DataIssue$IssueType metadata$DataIssue$IssueType2 = new Metadata$DataIssue$IssueType("PERMISSION_ISSUE", 1);
        PERMISSION_ISSUE = metadata$DataIssue$IssueType2;
        Metadata$DataIssue$IssueType metadata$DataIssue$IssueType3 = new Metadata$DataIssue$IssueType("UNSUPPORTED_ON_CURRENT_VERSION", 2);
        UNSUPPORTED_ON_CURRENT_VERSION = metadata$DataIssue$IssueType3;
        Metadata$DataIssue$IssueType metadata$DataIssue$IssueType4 = new Metadata$DataIssue$IssueType("CACHED_DATA_USED", 3);
        CACHED_DATA_USED = metadata$DataIssue$IssueType4;
        Metadata$DataIssue$IssueType metadata$DataIssue$IssueType5 = new Metadata$DataIssue$IssueType("INTERNAL_ERROR", 4);
        INTERNAL_ERROR = metadata$DataIssue$IssueType5;
        Metadata$DataIssue$IssueType metadata$DataIssue$IssueType6 = new Metadata$DataIssue$IssueType("SIGNAL_UNDETERMINED", 5);
        SIGNAL_UNDETERMINED = metadata$DataIssue$IssueType6;
        f5271a = new Metadata$DataIssue$IssueType[]{metadata$DataIssue$IssueType, metadata$DataIssue$IssueType2, metadata$DataIssue$IssueType3, metadata$DataIssue$IssueType4, metadata$DataIssue$IssueType5, metadata$DataIssue$IssueType6};
    }

    public static Metadata$DataIssue$IssueType valueOf(String str) {
        return (Metadata$DataIssue$IssueType) Enum.valueOf(Metadata$DataIssue$IssueType.class, str);
    }

    public static Metadata$DataIssue$IssueType[] values() {
        return (Metadata$DataIssue$IssueType[]) f5271a.clone();
    }
}
