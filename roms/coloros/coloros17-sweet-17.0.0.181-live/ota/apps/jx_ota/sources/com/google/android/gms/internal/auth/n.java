package com.google.android.gms.internal.auth;

import com.platform.usercenter.network.header.HeaderConstant;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f5216a;

    static {
        Charset.forName("US-ASCII");
        Charset.forName("UTF-8");
        Charset.forName(HeaderConstant.DEFAULT_CONTENT_CHARSET);
        byte[] bArr = new byte[0];
        f5216a = bArr;
        ByteBuffer.wrap(bArr);
    }
}
