package com.google.android.managementapi.common.exceptions;

import com.heytap.mcssdk.mode.Message;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\nB!\b\u0016\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/google/android/managementapi/common/exceptions/InternalException;", "Lcom/google/android/managementapi/common/exceptions/AmapiSdkException;", Message.MESSAGE, "", "cause", "", "requestId", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V", "Ljava/lang/Exception;", "(Ljava/lang/Exception;)V", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "java.com.google.android.libraries.enterprise.amapi.src.com.google.android.managementapi.common.exceptions_exceptions"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InternalException extends AmapiSdkException {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InternalException(Exception cause) {
        this("The call failed because of an internal error.", cause, null);
        j.g(cause, "cause");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternalException(String message, Throwable th, String str) {
        super(message, th, str);
        j.g(message, "message");
    }

    public /* synthetic */ InternalException(String str, Throwable th, String str2, int i9, f fVar) {
        this(str, (i9 & 2) != 0 ? null : th, (i9 & 4) != 0 ? null : str2);
    }

    public InternalException(Throwable th, String str) {
        this("The call failed because of an internal error.", th, str);
    }

    public /* synthetic */ InternalException(Throwable th, String str, int i9, f fVar) {
        this(1 == (i9 & 1) ? null : th, (i9 & 2) != 0 ? null : str);
    }
}
