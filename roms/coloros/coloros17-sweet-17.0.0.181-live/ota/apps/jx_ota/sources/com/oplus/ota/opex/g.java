package com.oplus.ota.opex;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uri f8057a = Uri.parse("content://com.oplus.sau.db/opex_info");

    /* JADX WARN: Code duplicated, block: B:22:0x004a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.content.ContentProviderClient] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [android.content.ContentProviderClient] */
    /* JADX WARN: Type inference failed for: r5v6, types: [android.content.ContentProviderClient] */
    /* JADX WARN: Type inference failed for: r5v7 */
    public static Bundle a(Context context, String str) throws Throwable {
        ?? r6 = 0;
        bundleCall = null;
        bundleCall = null;
        Bundle bundleCall = null;
        try {
            try {
                context = context.getContentResolver().acquireUnstableContentProviderClient(f8057a);
                try {
                    if (context != 0) {
                        bundleCall = context.call(str, "", new Bundle());
                    } else {
                        l.c("OpexRequest", "client is null.");
                    }
                    if (context != 0) {
                        context.close();
                    }
                } catch (Exception e3) {
                    e = e3;
                    context = context;
                    l.d("OpexRequest", "call remote error: " + e.getMessage());
                    if (context != 0) {
                    }
                    return bundleCall;
                }
            } catch (Throwable th) {
                th = th;
                r6 = context;
                if (r6 != 0) {
                    r6.close();
                }
                throw th;
            }
        } catch (Exception e10) {
            e = e10;
            context = 0;
        } catch (Throwable th2) {
            th = th2;
            if (r6 != 0) {
                r6.close();
            }
            throw th;
        }
        return bundleCall;
    }
}
