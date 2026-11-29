package com.google.android.gms.internal.auth;

import android.accounts.Account;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public final class e implements z3.b {
    public static final Account c = new Account("DUMMY_NAME", "com.google");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Status f5208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Account f5209b;

    public e(Status status, Account account) {
        this.f5208a = status;
        this.f5209b = account == null ? c : account;
    }

    @Override // com.google.android.gms.common.api.l
    public final Status a() {
        return this.f5208a;
    }
}
