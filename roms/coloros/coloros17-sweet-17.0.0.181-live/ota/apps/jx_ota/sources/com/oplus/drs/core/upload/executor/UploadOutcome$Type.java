package com.oplus.drs.core.upload.executor;

import com.oplus.thirdkit.sdk.util.Constants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class UploadOutcome$Type {
    public static final UploadOutcome$Type APP_ERROR;
    public static final UploadOutcome$Type ENV_ERROR;
    public static final UploadOutcome$Type SUCCESS;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ UploadOutcome$Type[] f7559a;

    static {
        UploadOutcome$Type uploadOutcome$Type = new UploadOutcome$Type(Constants.REPAIR_RESULT_SUCCESS, 0);
        SUCCESS = uploadOutcome$Type;
        UploadOutcome$Type uploadOutcome$Type2 = new UploadOutcome$Type("ENV_ERROR", 1);
        ENV_ERROR = uploadOutcome$Type2;
        UploadOutcome$Type uploadOutcome$Type3 = new UploadOutcome$Type("APP_ERROR", 2);
        APP_ERROR = uploadOutcome$Type3;
        f7559a = new UploadOutcome$Type[]{uploadOutcome$Type, uploadOutcome$Type2, uploadOutcome$Type3};
    }

    public static UploadOutcome$Type valueOf(String str) {
        return (UploadOutcome$Type) Enum.valueOf(UploadOutcome$Type.class, str);
    }

    public static UploadOutcome$Type[] values() {
        return (UploadOutcome$Type[]) f7559a.clone();
    }
}
