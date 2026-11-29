package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f6915a = new y();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y f6916b;

    static {
        y yVar = null;
        try {
            yVar = (y) Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f6916b = yVar;
    }
}
