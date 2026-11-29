package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w0 f6823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6824b;
    public final Object[] c;
    public final int d;

    public g1(w0 w0Var, String str, Object[] objArr) {
        this.f6823a = w0Var;
        this.f6824b = str;
        this.c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.d = cCharAt;
            return;
        }
        int i9 = cCharAt & 8191;
        int i10 = 1;
        int i11 = 13;
        while (true) {
            int i12 = i10 + 1;
            char cCharAt2 = str.charAt(i10);
            if (cCharAt2 < 55296) {
                this.d = i9 | (cCharAt2 << i11);
                return;
            } else {
                i9 |= (cCharAt2 & 8191) << i11;
                i11 += 13;
                i10 = i12;
            }
        }
    }

    public final w0 a() {
        return this.f6823a;
    }

    public final Object[] b() {
        return this.c;
    }

    public final String c() {
        return this.f6824b;
    }

    public final ProtoSyntax d() {
        return (this.d & 1) == 1 ? ProtoSyntax.PROTO2 : ProtoSyntax.PROTO3;
    }
}
