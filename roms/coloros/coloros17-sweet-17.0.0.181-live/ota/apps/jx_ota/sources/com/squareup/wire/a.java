package com.squareup.wire;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.IOException;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f8450a;

    public a(h hVar) {
        this.f8450a = hVar;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        try {
            return this.f8450a.decode(parcel.createByteArray());
        } catch (IOException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i9) {
        return (Object[]) Array.newInstance(this.f8450a.javaType, i9);
    }
}
