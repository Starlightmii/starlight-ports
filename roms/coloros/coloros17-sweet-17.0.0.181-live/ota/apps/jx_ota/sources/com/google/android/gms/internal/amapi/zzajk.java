package com.google.android.gms.internal.amapi;

import com.google.common.hash.n;
import com.google.common.hash.o;
import java.security.SecureRandom;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzajk {
    public static final /* synthetic */ int zza = 0;
    private static final SecureRandom zzb = new SecureRandom();

    public static final String zza() {
        byte[] bArr = new byte[8];
        zzb.nextBytes(bArr);
        int i9 = o.f6615a;
        String string = n.f6614a.hashBytes(bArr).toString();
        j.f(string, "toString(...)");
        return string;
    }
}
