package com.google.android.managementapi.device.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class SoftwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind {
    public static final SoftwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind NONE;
    public static final SoftwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind STRING;
    public static final SoftwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind VERSION;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ SoftwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind[] f5276a;

    static {
        SoftwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind softwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind = new SoftwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind("NONE", 0);
        NONE = softwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind;
        SoftwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind softwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind2 = new SoftwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind("VERSION", 1);
        VERSION = softwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind2;
        SoftwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind softwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind3 = new SoftwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind("STRING", 2);
        STRING = softwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind3;
        f5276a = new SoftwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind[]{softwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind, softwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind2, softwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind3};
    }

    public static SoftwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind valueOf(String str) {
        return (SoftwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind) Enum.valueOf(SoftwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind.class, str);
    }

    public static SoftwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind[] values() {
        return (SoftwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind[]) f5276a.clone();
    }
}
