package com.google.android.managementapi.accountsetup;

import com.heytap.mcssdk.mode.Message;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/managementapi/accountsetup/AccountSetupInvalidNotificationReceiverComponentException;", "Lcom/google/android/managementapi/accountsetup/AccountSetupException;", Message.MESSAGE, "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "java.com.google.android.libraries.enterprise.amapi.src.com.google.android.managementapi.accountsetup_exception"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AccountSetupInvalidNotificationReceiverComponentException extends AccountSetupException {
    /* JADX WARN: Multi-variable type inference failed */
    public AccountSetupInvalidNotificationReceiverComponentException() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountSetupInvalidNotificationReceiverComponentException(String message, Throwable th) {
        super(message, th, null);
        j.g(message, "message");
    }

    public /* synthetic */ AccountSetupInvalidNotificationReceiverComponentException(String str, Throwable th, int i9, f fVar) {
        this(1 == (i9 & 1) ? "Invalid notification receiver component for account setup." : str, (i9 & 2) != 0 ? null : th);
    }
}
