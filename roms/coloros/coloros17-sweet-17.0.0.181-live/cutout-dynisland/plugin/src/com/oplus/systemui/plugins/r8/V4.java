package com.oplus.systemui.plugins.r8;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class V4 extends View.BaseSavedState {
    public static final Parcelable.Creator<V4> CREATOR = new M1(2);
    public int a;
    public int b;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        super.writeToParcel(out, i);
        out.writeInt(this.a);
        out.writeInt(this.b);
    }
}
