package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class IntentSenderRequest implements Parcelable {
    public static final Parcelable.Creator<IntentSenderRequest> CREATOR = new androidx.databinding.b(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IntentSender f260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Intent f261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f262c;
    public final int d;

    public IntentSenderRequest(IntentSender intentSender, Intent intent, int i7, int i10) {
        this.f260a = intentSender;
        this.f261b = intent;
        this.f262c = i7;
        this.d = i10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        i.e(parcel, "dest");
        parcel.writeParcelable(this.f260a, i7);
        parcel.writeParcelable(this.f261b, i7);
        parcel.writeInt(this.f262c);
        parcel.writeInt(this.d);
    }
}
