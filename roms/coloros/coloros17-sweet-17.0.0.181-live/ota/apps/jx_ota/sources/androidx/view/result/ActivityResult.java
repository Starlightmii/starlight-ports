package androidx.view.result;

import a4.a;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class ActivityResult implements Parcelable {
    public static final Parcelable.Creator<ActivityResult> CREATOR = new a(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Intent f350b;

    public ActivityResult(Intent intent, int i9) {
        this.f349a = i9;
        this.f350b = intent;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        String strValueOf;
        StringBuilder sb2 = new StringBuilder("ActivityResult{resultCode=");
        int i9 = this.f349a;
        if (i9 != -1) {
            strValueOf = i9 != 0 ? String.valueOf(i9) : "RESULT_CANCELED";
        } else {
            strValueOf = "RESULT_OK";
        }
        sb2.append(strValueOf);
        sb2.append(", data=");
        sb2.append(this.f350b);
        sb2.append('}');
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeInt(this.f349a);
        Intent intent = this.f350b;
        parcel.writeInt(intent == null ? 0 : 1);
        if (intent != null) {
            intent.writeToParcel(parcel, i9);
        }
    }

    public ActivityResult(Parcel parcel) {
        this.f349a = parcel.readInt();
        this.f350b = parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel);
    }
}
