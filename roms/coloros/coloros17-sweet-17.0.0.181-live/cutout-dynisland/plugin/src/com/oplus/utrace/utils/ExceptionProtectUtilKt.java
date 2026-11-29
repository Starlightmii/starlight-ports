package com.oplus.utrace.utils;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Result;
import kotlin.b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class ExceptionProtectUtilKt {
    private static final String OPLUS_CUSTOMIZE_CTA_USER_EXPERIENCE = "oplus_customize_cta_user_experience";
    private static final String TAG = "UTrace.Lib.ProtectUtil";

    public static final <T extends Parcelable> T readParcelableSafe(Parcel parcel, ClassLoader classLoader) {
        Object objA;
        Intrinsics.checkNotNullParameter(parcel, "<this>");
        try {
            objA = parcel.readParcelable(classLoader);
            if (objA == null) {
                objA = null;
            }
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.w(TAG, "readParcelableSafe: " + thA.getMessage(), thA);
        }
        return (T) (objA instanceof Result.Failure ? null : objA);
    }
}
