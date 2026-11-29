package com.google.android.managementapi.environment.exception;

import com.google.android.managementapi.common.exceptions.AmapiSdkException;
import com.heytap.mcssdk.mode.Message;
import kotlin.Metadata;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\u001d\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0001\n\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/google/android/managementapi/environment/exception/EnvironmentNotPreparedException;", "Lcom/google/android/managementapi/common/exceptions/AmapiSdkException;", Message.MESSAGE, "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "Lcom/google/android/managementapi/environment/exception/AndroidDevicePolicyAppDisabledException;", "Lcom/google/android/managementapi/environment/exception/AndroidDevicePolicyAppNotInstalledException;", "Lcom/google/android/managementapi/environment/exception/AndroidDevicePolicyAppNotUpdatedException;", "Lcom/google/android/managementapi/environment/exception/AndroidDevicePolicyInstallConsentDeclinedException;", "Lcom/google/android/managementapi/environment/exception/AndroidDevicePolicyInstallConsentDismissedException;", "Lcom/google/android/managementapi/environment/exception/AndroidDevicePolicyInstallOrUpdateRecoverableException;", "Lcom/google/android/managementapi/environment/exception/AndroidDevicePolicyInstallOrUpdateUnrecoverableException;", "Lcom/google/android/managementapi/environment/exception/EnvironmentNotReadyException;", "Lcom/google/android/managementapi/environment/exception/GooglePlayServicesAppNotUpdatedException;", "Lcom/google/android/managementapi/environment/exception/PlayStoreUpdateUnrecoverableException;", "java.com.google.android.libraries.enterprise.amapi.src.com.google.android.managementapi.environment.exception_exception"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class EnvironmentNotPreparedException extends AmapiSdkException {
    public /* synthetic */ EnvironmentNotPreparedException(String str, Throwable th, int i9, f fVar) {
        this(str, (i9 & 2) != 0 ? null : th, null);
    }

    public /* synthetic */ EnvironmentNotPreparedException(String str, Throwable th, f fVar) {
        super(str, th);
    }
}
