package com.google.android.managementapi.oemsystemupdate;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/google/android/managementapi/oemsystemupdate/UpdateControlStateRequiredException;", "Lcom/google/android/managementapi/oemsystemupdate/OemSystemUpdateException;", "currentState", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getCurrentState", "()Ljava/lang/String;", "java.com.google.android.libraries.enterprise.amapi.src.com.google.android.managementapi.oemsystemupdate_exceptions"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UpdateControlStateRequiredException extends OemSystemUpdateException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateControlStateRequiredException(String currentState, Throwable th) {
        super("This API requires UnifiedUpdateControl to be active. Current state: ".concat(currentState), th, null);
        j.g(currentState, "currentState");
    }

    public /* synthetic */ UpdateControlStateRequiredException(String str, Throwable th, int i9, f fVar) {
        this(str, (i9 & 2) != 0 ? null : th);
    }
}
