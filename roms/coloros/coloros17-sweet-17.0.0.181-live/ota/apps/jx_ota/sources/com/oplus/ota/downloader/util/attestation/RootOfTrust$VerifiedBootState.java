package com.oplus.ota.downloader.util.attestation;

import com.oplus.thirdkit.sdk.util.Constants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class RootOfTrust$VerifiedBootState {
    public static final RootOfTrust$VerifiedBootState FAILED;
    public static final RootOfTrust$VerifiedBootState SELF_SIGNED;
    public static final RootOfTrust$VerifiedBootState UNVERIFIED;
    public static final RootOfTrust$VerifiedBootState VERIFIED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ RootOfTrust$VerifiedBootState[] f7974a;

    static {
        RootOfTrust$VerifiedBootState rootOfTrust$VerifiedBootState = new RootOfTrust$VerifiedBootState("VERIFIED", 0);
        VERIFIED = rootOfTrust$VerifiedBootState;
        RootOfTrust$VerifiedBootState rootOfTrust$VerifiedBootState2 = new RootOfTrust$VerifiedBootState("SELF_SIGNED", 1);
        SELF_SIGNED = rootOfTrust$VerifiedBootState2;
        RootOfTrust$VerifiedBootState rootOfTrust$VerifiedBootState3 = new RootOfTrust$VerifiedBootState("UNVERIFIED", 2);
        UNVERIFIED = rootOfTrust$VerifiedBootState3;
        RootOfTrust$VerifiedBootState rootOfTrust$VerifiedBootState4 = new RootOfTrust$VerifiedBootState(Constants.REPAIR_RESULT_FAILED, 3);
        FAILED = rootOfTrust$VerifiedBootState4;
        f7974a = new RootOfTrust$VerifiedBootState[]{rootOfTrust$VerifiedBootState, rootOfTrust$VerifiedBootState2, rootOfTrust$VerifiedBootState3, rootOfTrust$VerifiedBootState4};
    }

    public static RootOfTrust$VerifiedBootState valueOf(String str) {
        return (RootOfTrust$VerifiedBootState) Enum.valueOf(RootOfTrust$VerifiedBootState.class, str);
    }

    public static RootOfTrust$VerifiedBootState[] values() {
        return (RootOfTrust$VerifiedBootState[]) f7974a.clone();
    }
}
