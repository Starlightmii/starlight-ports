package com.google.android.managementapi.accountsetup;

import com.heytap.mcssdk.mode.Message;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0015\b\u0016\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lcom/google/android/managementapi/accountsetup/AccountSetupInvalidStateException;", "Lcom/google/android/managementapi/accountsetup/AccountSetupException;", Message.MESSAGE, "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "(Ljava/lang/Throwable;)V", "java.com.google.android.libraries.enterprise.amapi.src.com.google.android.managementapi.accountsetup_exception"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AccountSetupInvalidStateException extends AccountSetupException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountSetupInvalidStateException(String message, Throwable th) {
        super(message, th, null);
        j.g(message, "message");
    }

    public /* synthetic */ AccountSetupInvalidStateException(String str, Throwable th, int i9, f fVar) {
        this(str, (i9 & 2) != 0 ? null : th);
    }

    public AccountSetupInvalidStateException(Throwable th) {
        super("Account setup attempt is in an invalid state for this operation.", th, null);
    }

    public /* synthetic */ AccountSetupInvalidStateException(Throwable th, int i9, f fVar) {
        this(1 == (i9 & 1) ? null : th);
    }
}
