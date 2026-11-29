package com.google.android.gms.common.moduleinstall;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import e4.b;
import s4.a;

/* JADX INFO: loaded from: classes.dex */
public class ModuleInstallIntentResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ModuleInstallIntentResponse> CREATOR = new b(24);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PendingIntent f5142a;

    public ModuleInstallIntentResponse(PendingIntent pendingIntent) {
        this.f5142a = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = a.i0(20293, parcel);
        a.c0(parcel, 1, this.f5142a, i9, false);
        a.j0(parcel, iI0);
    }
}
