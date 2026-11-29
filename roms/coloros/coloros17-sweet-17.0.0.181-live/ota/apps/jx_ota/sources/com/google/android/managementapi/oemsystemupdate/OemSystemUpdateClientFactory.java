package com.google.android.managementapi.oemsystemupdate;

import android.content.Context;
import com.google.android.gms.internal.amapi.zzabm;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/managementapi/oemsystemupdate/OemSystemUpdateClientFactory;", "", "<init>", "()V", "create", "Lcom/google/android/managementapi/oemsystemupdate/OemSystemUpdateClient;", "context", "Landroid/content/Context;", "java.com.google.android.libraries.enterprise.amapi.src.com.google.android.managementapi.oemsystemupdate_factory"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OemSystemUpdateClientFactory {
    public static final OemSystemUpdateClientFactory INSTANCE = new OemSystemUpdateClientFactory();

    private OemSystemUpdateClientFactory() {
    }

    public static final OemSystemUpdateClient create(Context context) {
        j.g(context, "context");
        return new zzabm(context);
    }
}
