package com.oplus.systemui.plugins.r8;

import java.net.InetAddress;
import java.net.URI;
import java.net.URL;
import java.util.BitSet;
import java.util.Currency;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: loaded from: classes.dex */
public abstract class Fo {
    public static final Co A;
    public static final C2 B;
    public static final Co a = new Co(Class.class, new C0688xm(new C0237hh(13), 3), 0);
    public static final Co b = new Co(BitSet.class, new C0688xm(new C0237hh(23), 3), 0);
    public static final C0237hh c;
    public static final C0741zj d;
    public static final C0741zj e;
    public static final C0741zj f;
    public static final C0741zj g;
    public static final Co h;
    public static final Co i;
    public static final Co j;
    public static final C0237hh k;
    public static final C0741zj l;
    public static final C0237hh m;
    public static final C0237hh n;
    public static final C0237hh o;
    public static final Co p;
    public static final Co q;
    public static final Co r;
    public static final Co s;
    public static final Co t;
    public static final Co u;
    public static final Co v;
    public static final Co w;
    public static final C0209gh x;
    public static final Co y;
    public static final C0237hh z;

    static {
        C0237hh c0237hh = new C0237hh(24);
        c = new C0237hh(25);
        d = new C0741zj(Boolean.TYPE, Boolean.class, c0237hh);
        e = new C0741zj(Byte.TYPE, Byte.class, new C0237hh(26));
        f = new C0741zj(Short.TYPE, Short.class, new C0237hh(27));
        g = new C0741zj(Integer.TYPE, Integer.class, new C0237hh(28));
        h = new Co(AtomicInteger.class, new C0688xm(new Do(1), 3), 0);
        i = new Co(AtomicBoolean.class, new C0688xm(new Do(0), 3), 0);
        j = new Co(AtomicIntegerArray.class, new C0688xm(new C0237hh(3), 3), 0);
        k = new C0237hh(4);
        l = new C0741zj(Character.TYPE, Character.class, new C0237hh(7));
        C0237hh c0237hh2 = new C0237hh(8);
        m = new C0237hh(9);
        n = new C0237hh(10);
        o = new C0237hh(11);
        p = new Co(String.class, c0237hh2, 0);
        q = new Co(StringBuilder.class, new C0237hh(12), 0);
        r = new Co(StringBuffer.class, new C0237hh(14), 0);
        s = new Co(URL.class, new C0237hh(15), 0);
        t = new Co(URI.class, new C0237hh(16), 0);
        u = new Co(InetAddress.class, new C0237hh(17), 1);
        v = new Co(UUID.class, new C0237hh(18), 0);
        w = new Co(Currency.class, new C0688xm(new C0237hh(19), 3), 0);
        x = new C0209gh(new C0237hh(20), 1);
        y = new Co(Locale.class, new C0237hh(21), 0);
        C0237hh c0237hh3 = new C0237hh(22);
        z = c0237hh3;
        A = new Co(AbstractC0344ld.class, c0237hh3, 1);
        B = new C2(6);
    }
}
