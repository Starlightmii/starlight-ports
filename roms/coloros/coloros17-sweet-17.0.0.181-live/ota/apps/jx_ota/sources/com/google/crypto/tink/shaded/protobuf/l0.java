package com.google.crypto.tink.shaded.protobuf;

import com.platform.usercenter.network.header.HeaderConstant;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public abstract class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f6837a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f6838b;

    static {
        Charset.forName(HeaderConstant.DEFAULT_CONTENT_CHARSET);
        byte[] bArr = new byte[0];
        f6838b = bArr;
        ByteBuffer.wrap(bArr);
        r.f(bArr, 0, 0, false);
    }

    public static void a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static int b(long j2) {
        return (int) (j2 ^ (j2 >>> 32));
    }

    public static f0 c(Object obj, Object obj2) {
        f0 f0Var = (f0) ((w0) obj);
        d0 d0Var = (d0) f0Var.d(GeneratedMessageLite$MethodToInvoke.NEW_BUILDER);
        d0Var.d();
        d0.f(d0Var.f6817b, f0Var);
        w0 w0Var = (w0) obj2;
        if (!d0Var.f6816a.getClass().isInstance(w0Var)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        d0Var.d();
        d0.f(d0Var.f6817b, (f0) ((a) w0Var));
        return d0Var.c();
    }
}
