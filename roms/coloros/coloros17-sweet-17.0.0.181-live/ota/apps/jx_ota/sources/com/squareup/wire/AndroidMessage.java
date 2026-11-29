package com.squareup.wire;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.wire.Message;
import com.squareup.wire.d;
import okio.ByteString;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AndroidMessage<M extends Message<M, B>, B extends d> extends Message<M, B> implements Parcelable {
    public AndroidMessage(h hVar, ByteString byteString) {
        super(hVar, byteString);
    }

    public static <E> Parcelable.Creator<E> newCreator(h hVar) {
        return new a(hVar);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeByteArray(encode());
    }
}
