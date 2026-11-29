package com.oplus.drs.core.db.service;

import android.database.Cursor;
import android.text.TextUtils;
import com.allawn.cryptography.security.attestation.AttestationProperties;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7423b;
    public final /* synthetic */ String c;
    public final /* synthetic */ i d;

    public /* synthetic */ h(i iVar, String str, String str2, int i9) {
        this.f7422a = i9;
        this.d = iVar;
        this.f7423b = str;
        this.c = str2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f7422a) {
            case 0:
                return this.d.f7425b.n(AttestationProperties.APP, this.f7423b, this.c);
            default:
                j8.c cVar = this.d.d;
                cVar.getClass();
                String str = this.c;
                boolean zIsEmpty = TextUtils.isEmpty(str);
                String str2 = this.f7423b;
                if (zIsEmpty) {
                    return cVar.h(str2);
                }
                Cursor cursorQuery = ((com.oplus.nearx.track.internal.db.c) cVar.f10402a).getReadableDatabase().query("app_secrets", null, "appId=? AND app_key=?", new String[]{str2, str}, null, null, null, "1");
                try {
                    if (cursorQuery.moveToFirst()) {
                        return j8.c.o(cursorQuery);
                    }
                    return null;
                } finally {
                    cursorQuery.close();
                }
        }
    }
}
