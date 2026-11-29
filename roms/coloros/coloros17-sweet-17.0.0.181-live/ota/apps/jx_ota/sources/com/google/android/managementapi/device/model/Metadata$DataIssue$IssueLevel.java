package com.google.android.managementapi.device.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Metadata$DataIssue$IssueLevel {
    public static final Metadata$DataIssue$IssueLevel ERROR;
    public static final Metadata$DataIssue$IssueLevel ISSUE_LEVEL_UNSPECIFIED;
    public static final Metadata$DataIssue$IssueLevel WARNING;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Metadata$DataIssue$IssueLevel[] f5270a;

    static {
        Metadata$DataIssue$IssueLevel metadata$DataIssue$IssueLevel = new Metadata$DataIssue$IssueLevel("ISSUE_LEVEL_UNSPECIFIED", 0);
        ISSUE_LEVEL_UNSPECIFIED = metadata$DataIssue$IssueLevel;
        Metadata$DataIssue$IssueLevel metadata$DataIssue$IssueLevel2 = new Metadata$DataIssue$IssueLevel("WARNING", 1);
        WARNING = metadata$DataIssue$IssueLevel2;
        Metadata$DataIssue$IssueLevel metadata$DataIssue$IssueLevel3 = new Metadata$DataIssue$IssueLevel("ERROR", 2);
        ERROR = metadata$DataIssue$IssueLevel3;
        f5270a = new Metadata$DataIssue$IssueLevel[]{metadata$DataIssue$IssueLevel, metadata$DataIssue$IssueLevel2, metadata$DataIssue$IssueLevel3};
    }

    public static Metadata$DataIssue$IssueLevel valueOf(String str) {
        return (Metadata$DataIssue$IssueLevel) Enum.valueOf(Metadata$DataIssue$IssueLevel.class, str);
    }

    public static Metadata$DataIssue$IssueLevel[] values() {
        return (Metadata$DataIssue$IssueLevel[]) f5270a.clone();
    }
}
