package com.google.common.base;

/* JADX INFO: loaded from: classes.dex */
public final class f extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f6025b = Integer.numberOfLeadingZeros(31);
    public static final f c = new f("CharMatcher.whitespace()");

    @Override // com.google.common.base.g
    public final boolean d(char c4) {
        return "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt((48906 * c4) >>> f6025b) == c4;
    }
}
