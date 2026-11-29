package com.oplus.nearx.protobuff.wire;

import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.nearx.protobuff.wire.Message;
import com.oplus.nearx.protobuff.wire.c;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public abstract class AndroidMessage<M extends Message<M, B>, B extends c> extends Message<M, B> implements Parcelable {
    public AndroidMessage(g gVar, ByteString byteString) {
        super(gVar, byteString);
    }

    public static <E> Parcelable.Creator<E> newCreator(g gVar) {
        return new a(gVar);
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
