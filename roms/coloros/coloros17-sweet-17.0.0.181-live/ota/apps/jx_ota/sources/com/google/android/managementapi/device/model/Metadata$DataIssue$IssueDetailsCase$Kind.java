package com.google.android.managementapi.device.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Metadata$DataIssue$IssueDetailsCase$Kind {
    public static final Metadata$DataIssue$IssueDetailsCase$Kind CACHED_DATA_DETAILS;
    public static final Metadata$DataIssue$IssueDetailsCase$Kind NONE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Metadata$DataIssue$IssueDetailsCase$Kind[] f5269a;

    static {
        Metadata$DataIssue$IssueDetailsCase$Kind metadata$DataIssue$IssueDetailsCase$Kind = new Metadata$DataIssue$IssueDetailsCase$Kind("NONE", 0);
        NONE = metadata$DataIssue$IssueDetailsCase$Kind;
        Metadata$DataIssue$IssueDetailsCase$Kind metadata$DataIssue$IssueDetailsCase$Kind2 = new Metadata$DataIssue$IssueDetailsCase$Kind("CACHED_DATA_DETAILS", 1);
        CACHED_DATA_DETAILS = metadata$DataIssue$IssueDetailsCase$Kind2;
        f5269a = new Metadata$DataIssue$IssueDetailsCase$Kind[]{metadata$DataIssue$IssueDetailsCase$Kind, metadata$DataIssue$IssueDetailsCase$Kind2};
    }

    public static Metadata$DataIssue$IssueDetailsCase$Kind valueOf(String str) {
        return (Metadata$DataIssue$IssueDetailsCase$Kind) Enum.valueOf(Metadata$DataIssue$IssueDetailsCase$Kind.class, str);
    }

    public static Metadata$DataIssue$IssueDetailsCase$Kind[] values() {
        return (Metadata$DataIssue$IssueDetailsCase$Kind[]) f5269a.clone();
    }
}
