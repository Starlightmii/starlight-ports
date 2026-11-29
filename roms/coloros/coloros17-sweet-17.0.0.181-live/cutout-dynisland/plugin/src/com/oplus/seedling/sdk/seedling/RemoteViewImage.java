package com.oplus.seedling.sdk.seedling;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class RemoteViewImage {
    private final byte[] data;

    /* JADX WARN: Multi-variable type inference failed */
    public RemoteViewImage() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ RemoteViewImage copy$default(RemoteViewImage remoteViewImage, byte[] bArr, int i, Object obj) {
        if ((i & 1) != 0) {
            bArr = remoteViewImage.data;
        }
        return remoteViewImage.copy(bArr);
    }

    public final byte[] component1() {
        return this.data;
    }

    public final RemoteViewImage copy(byte[] bArr) {
        return new RemoteViewImage(bArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(RemoteViewImage.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.seedling.sdk.seedling.RemoteViewImage");
        return Arrays.equals(this.data, ((RemoteViewImage) obj).data);
    }

    public final byte[] getData() {
        return this.data;
    }

    public int hashCode() {
        return Arrays.hashCode(this.data);
    }

    public String toString() {
        byte[] bArr = this.data;
        return "RemoteViewImage(dataSize=" + (bArr != null ? Integer.valueOf(bArr.length) : null) + ")";
    }

    public RemoteViewImage(byte[] bArr) {
        this.data = bArr;
    }

    public /* synthetic */ RemoteViewImage(byte[] bArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bArr);
    }
}
