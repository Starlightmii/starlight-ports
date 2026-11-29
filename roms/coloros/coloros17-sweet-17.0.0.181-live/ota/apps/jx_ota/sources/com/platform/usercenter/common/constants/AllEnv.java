package com.platform.usercenter.common.constants;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\tB\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/platform/usercenter/common/constants/AllEnv;", "", "()V", "ENV_DEV", "", "ENV_PRE", "ENV_RELEASE", "ENV_TEST_1", "ENV_TEST_3", "ENV", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AllEnv {
    public static final int ENV_DEV = 3;
    public static final int ENV_PRE = 4;
    public static final int ENV_RELEASE = 0;
    public static final int ENV_TEST_1 = 1;
    public static final int ENV_TEST_3 = 2;
    public static final AllEnv INSTANCE = new AllEnv();

    @Retention(RetentionPolicy.SOURCE)
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/platform/usercenter/common/constants/AllEnv$ENV;", "", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public @interface ENV {
    }

    private AllEnv() {
    }
}
