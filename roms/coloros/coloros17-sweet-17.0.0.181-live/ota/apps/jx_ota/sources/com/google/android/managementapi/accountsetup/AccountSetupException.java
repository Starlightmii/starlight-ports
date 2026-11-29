package com.google.android.managementapi.accountsetup;

import com.google.android.managementapi.common.exceptions.AmapiSdkException;
import com.heytap.mcssdk.mode.Message;
import kotlin.Metadata;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\u001d\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/google/android/managementapi/accountsetup/AccountSetupException;", "Lcom/google/android/managementapi/common/exceptions/AmapiSdkException;", Message.MESSAGE, "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "Lcom/google/android/managementapi/accountsetup/AccountSetupAttemptAlreadyInProgressException;", "Lcom/google/android/managementapi/accountsetup/AccountSetupInvalidAdminComponentException;", "Lcom/google/android/managementapi/accountsetup/AccountSetupInvalidEnrollmentTokenException;", "Lcom/google/android/managementapi/accountsetup/AccountSetupInvalidNotificationReceiverComponentException;", "Lcom/google/android/managementapi/accountsetup/AccountSetupInvalidStateException;", "Lcom/google/android/managementapi/accountsetup/AccountSetupUnknownException;", "java.com.google.android.libraries.enterprise.amapi.src.com.google.android.managementapi.accountsetup_exception"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AccountSetupException extends AmapiSdkException {
    public /* synthetic */ AccountSetupException(String str, Throwable th, int i9, f fVar) {
        this(str, (i9 & 2) != 0 ? null : th, null);
    }

    public /* synthetic */ AccountSetupException(String str, Throwable th, f fVar) {
        super(str, th);
    }
}
