package com.oplus.nearx.protobuff.wire;

/* JADX INFO: loaded from: classes.dex */
public final class ProtoAdapter$EnumConstantNotFoundException extends IllegalArgumentException {
    public final int value;

    public ProtoAdapter$EnumConstantNotFoundException(int i9, Class<?> cls) {
        super(androidx.view.e.j(cls, androidx.view.e.r(i9, "Unknown enum tag ", " for ")));
        this.value = i9;
    }
}
