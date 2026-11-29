package gg;

import okio.ByteString;

/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public static final ByteString d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ByteString f9237e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ByteString f9238f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ByteString f9239g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ByteString f9240h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ByteString f9241i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteString f9242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ByteString f9243b;
    public final int c;

    static {
        ByteString.Companion companion = ByteString.INSTANCE;
        d = companion.encodeUtf8(":");
        f9237e = companion.encodeUtf8(":status");
        f9238f = companion.encodeUtf8(":method");
        f9239g = companion.encodeUtf8(":path");
        f9240h = companion.encodeUtf8(":scheme");
        f9241i = companion.encodeUtf8(":authority");
    }

    public b(ByteString name, ByteString value) {
        kotlin.jvm.internal.j.g(name, "name");
        kotlin.jvm.internal.j.g(value, "value");
        this.f9242a = name;
        this.f9243b = value;
        this.c = value.size() + name.size() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.j.b(this.f9242a, bVar.f9242a) && kotlin.jvm.internal.j.b(this.f9243b, bVar.f9243b);
    }

    public final int hashCode() {
        return this.f9243b.hashCode() + (this.f9242a.hashCode() * 31);
    }

    public final String toString() {
        return this.f9242a.utf8() + ": " + this.f9243b.utf8();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(String name, String value) {
        kotlin.jvm.internal.j.g(name, "name");
        kotlin.jvm.internal.j.g(value, "value");
        ByteString.Companion companion = ByteString.INSTANCE;
        this(companion.encodeUtf8(name), companion.encodeUtf8(value));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(ByteString name, String value) {
        this(name, ByteString.INSTANCE.encodeUtf8(value));
        kotlin.jvm.internal.j.g(name, "name");
        kotlin.jvm.internal.j.g(value, "value");
    }
}
