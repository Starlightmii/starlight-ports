package com.google.android.managementapi.commands.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class IssueCommandRequest$ParamsCase$Kind {
    public static final IssueCommandRequest$ParamsCase$Kind CLEAR_APPS_DATA;
    public static final IssueCommandRequest$ParamsCase$Kind INSTALL_CUSTOM_APP;
    public static final IssueCommandRequest$ParamsCase$Kind NONE;
    public static final IssueCommandRequest$ParamsCase$Kind REQUEST_DEVICE_INFO;
    public static final IssueCommandRequest$ParamsCase$Kind UNINSTALL_CUSTOM_APP;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ IssueCommandRequest$ParamsCase$Kind[] f5259a;

    static {
        IssueCommandRequest$ParamsCase$Kind issueCommandRequest$ParamsCase$Kind = new IssueCommandRequest$ParamsCase$Kind("NONE", 0);
        NONE = issueCommandRequest$ParamsCase$Kind;
        IssueCommandRequest$ParamsCase$Kind issueCommandRequest$ParamsCase$Kind2 = new IssueCommandRequest$ParamsCase$Kind("CLEAR_APPS_DATA", 1);
        CLEAR_APPS_DATA = issueCommandRequest$ParamsCase$Kind2;
        IssueCommandRequest$ParamsCase$Kind issueCommandRequest$ParamsCase$Kind3 = new IssueCommandRequest$ParamsCase$Kind("INSTALL_CUSTOM_APP", 2);
        INSTALL_CUSTOM_APP = issueCommandRequest$ParamsCase$Kind3;
        IssueCommandRequest$ParamsCase$Kind issueCommandRequest$ParamsCase$Kind4 = new IssueCommandRequest$ParamsCase$Kind("UNINSTALL_CUSTOM_APP", 3);
        UNINSTALL_CUSTOM_APP = issueCommandRequest$ParamsCase$Kind4;
        IssueCommandRequest$ParamsCase$Kind issueCommandRequest$ParamsCase$Kind5 = new IssueCommandRequest$ParamsCase$Kind("REQUEST_DEVICE_INFO", 4);
        REQUEST_DEVICE_INFO = issueCommandRequest$ParamsCase$Kind5;
        f5259a = new IssueCommandRequest$ParamsCase$Kind[]{issueCommandRequest$ParamsCase$Kind, issueCommandRequest$ParamsCase$Kind2, issueCommandRequest$ParamsCase$Kind3, issueCommandRequest$ParamsCase$Kind4, issueCommandRequest$ParamsCase$Kind5};
    }

    public static IssueCommandRequest$ParamsCase$Kind valueOf(String str) {
        return (IssueCommandRequest$ParamsCase$Kind) Enum.valueOf(IssueCommandRequest$ParamsCase$Kind.class, str);
    }

    public static IssueCommandRequest$ParamsCase$Kind[] values() {
        return (IssueCommandRequest$ParamsCase$Kind[]) f5259a.clone();
    }
}
