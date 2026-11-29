package com.oplus.systemui.plugins.r8;

import android.content.ContentResolver;
import com.oplus.providers.AppSettings;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.m2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0361m2 {
    public static final void a(ContentResolver cr, int i) {
        boolean zPutInt;
        Object objA;
        Intrinsics.checkNotNullParameter(cr, "cr");
        Intrinsics.checkNotNullParameter("group_card_registration_status", "name");
        try {
            zPutInt = AppSettings.Secure.putInt(cr, "group_card_registration_status", i);
            try {
                objA = Unit.a;
            } catch (Throwable th) {
                th = th;
                objA = kotlin.b.a(th);
            }
        } catch (Throwable th2) {
            th = th2;
            zPutInt = false;
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Ze.c("ServiceInfoUtil", Intrinsics.stringPlus("putSecureInt error : ", thA));
        }
        Ze.a("ServiceInfoUtil", Intrinsics.stringPlus("putSecureInt result : ", Boolean.valueOf(zPutInt)));
    }
}
