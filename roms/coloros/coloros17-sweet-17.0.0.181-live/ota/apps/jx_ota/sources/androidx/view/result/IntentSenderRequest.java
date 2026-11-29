package androidx.view.result;

import a4.a;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class IntentSenderRequest implements Parcelable {
    public static final Parcelable.Creator<IntentSenderRequest> CREATOR = new a(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IntentSender f353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Intent f354b;
    public final int c;
    public final int d;

    public IntentSenderRequest(IntentSender intentSender, int i9, int i10) {
        this.f353a = intentSender;
        this.f354b = null;
        this.c = i9;
        this.d = i10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeParcelable(this.f353a, i9);
        parcel.writeParcelable(this.f354b, i9);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
    }

    public IntentSenderRequest(Parcel parcel) {
        this.f353a = (IntentSender) parcel.readParcelable(IntentSender.class.getClassLoader());
        this.f354b = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
        this.c = parcel.readInt();
        this.d = parcel.readInt();
    }
}
