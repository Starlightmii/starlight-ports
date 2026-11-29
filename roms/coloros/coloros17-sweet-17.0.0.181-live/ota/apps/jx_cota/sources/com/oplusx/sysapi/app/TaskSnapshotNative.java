package com.oplusx.sysapi.app;

import android.content.ComponentName;
import android.graphics.ColorSpace;
import android.graphics.GraphicBuffer;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.b;

/* JADX INFO: loaded from: classes.dex */
public class TaskSnapshotNative implements Parcelable {
    public static final Parcelable.Creator<TaskSnapshotNative> CREATOR = new b(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ComponentName f5327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final GraphicBuffer f5328c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Point f5330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f5331g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f5332h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f5333i;
    public final int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f5334k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f5335l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ColorSpace f5336m;

    public TaskSnapshotNative(Parcel parcel) {
        this.f5326a = parcel.readLong();
        this.f5327b = ComponentName.readFromParcel(parcel);
        this.f5328c = parcel.readParcelable(null);
        int i7 = parcel.readInt();
        this.f5336m = (i7 < 0 || i7 >= ColorSpace.Named.values().length) ? ColorSpace.get(ColorSpace.Named.SRGB) : ColorSpace.get(ColorSpace.Named.values()[i7]);
        this.d = parcel.readInt();
        this.f5329e = parcel.readInt();
        this.f5330f = (Point) parcel.readParcelable(null);
        this.f5331g = (Rect) parcel.readParcelable(null);
        this.f5332h = parcel.readBoolean();
        this.f5333i = parcel.readBoolean();
        this.j = parcel.readInt();
        this.f5334k = parcel.readInt();
        this.f5335l = parcel.readBoolean();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        GraphicBuffer graphicBuffer = this.f5328c;
        int width = graphicBuffer != null ? graphicBuffer.getWidth() : 0;
        GraphicBuffer graphicBuffer2 = this.f5328c;
        return "TaskSnapshot{ mId=" + this.f5326a + " mTopActivityComponent=" + this.f5327b.flattenToShortString() + " mSnapshot=" + this.f5328c + " (" + width + "x" + (graphicBuffer2 != null ? graphicBuffer2.getHeight() : 0) + ") mColorSpace=" + this.f5336m.toString() + " mOrientation=" + this.d + " mRotation=" + this.f5329e + " mTaskSize=" + this.f5330f.toString() + " mContentInsets=" + this.f5331g.toShortString() + " mIsLowResolution=" + this.f5332h + " mIsRealSnapshot=" + this.f5333i + " mWindowingMode=" + this.j + " mSystemUiVisibility=" + this.f5334k + " mIsTranslucent=" + this.f5335l;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeLong(this.f5326a);
        ComponentName.writeToParcel(this.f5327b, parcel);
        GraphicBuffer graphicBuffer = this.f5328c;
        parcel.writeParcelable((graphicBuffer == null || graphicBuffer.isDestroyed()) ? null : this.f5328c, 0);
        parcel.writeInt(this.f5336m.getId());
        parcel.writeInt(this.d);
        parcel.writeInt(this.f5329e);
        parcel.writeParcelable(this.f5330f, 0);
        parcel.writeParcelable(this.f5331g, 0);
        parcel.writeBoolean(this.f5332h);
        parcel.writeBoolean(this.f5333i);
        parcel.writeInt(this.j);
        parcel.writeInt(this.f5334k);
        parcel.writeBoolean(this.f5335l);
    }
}
