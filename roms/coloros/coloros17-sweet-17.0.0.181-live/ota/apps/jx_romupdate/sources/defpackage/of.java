package defpackage;

import java.lang.invoke.VarHandle;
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

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class of {
    public static final lf A;
    public static final s3 B;
    public static final lf a = a(Class.class, new r7(12).a());
    public static final lf b = a(BitSet.class, new r7(22).a());
    public static final r7 c;
    public static final mf d;
    public static final mf e;
    public static final mf f;
    public static final mf g;
    public static final lf h;
    public static final lf i;
    public static final lf j;
    public static final r7 k;
    public static final mf l;
    public static final r7 m;
    public static final r7 n;
    public static final r7 o;
    public static final lf p;
    public static final lf q;
    public static final lf r;
    public static final lf s;
    public static final lf t;
    public static final lf u;
    public static final lf v;
    public static final lf w;
    public static final hb x;
    public static final lf y;
    public static final r7 z;

    static {
        r7 r7Var = new r7(23);
        c = new r7(24);
        d = b(Boolean.TYPE, Boolean.class, r7Var);
        e = b(Byte.TYPE, Byte.class, new r7(25));
        f = b(Short.TYPE, Short.class, new r7(26));
        g = b(Integer.TYPE, Integer.class, new r7(27));
        h = a(AtomicInteger.class, new r7(28).a());
        i = a(AtomicBoolean.class, new r7(29).a());
        j = a(AtomicIntegerArray.class, new r7(2).a());
        k = new r7(3);
        int i2 = 6;
        l = b(Character.TYPE, Character.class, new r7(i2));
        r7 r7Var2 = new r7(7);
        m = new r7(8);
        n = new r7(9);
        o = new r7(10);
        p = a(String.class, r7Var2);
        q = a(StringBuilder.class, new r7(11));
        r = a(StringBuffer.class, new r7(13));
        s = a(URL.class, new r7(14));
        t = a(URI.class, new r7(15));
        r7 r7Var3 = new r7(16);
        int i3 = 1;
        lf lfVar = new lf(i3);
        lfVar.b = InetAddress.class;
        lfVar.c = r7Var3;
        VarHandle.storeStoreFence();
        u = lfVar;
        v = a(UUID.class, new r7(17));
        w = a(Currency.class, new r7(18).a());
        r7 r7Var4 = new r7(19);
        hb hbVar = new hb(i3);
        hbVar.b = r7Var4;
        VarHandle.storeStoreFence();
        x = hbVar;
        y = a(Locale.class, new r7(20));
        r7 r7Var5 = new r7(21);
        z = r7Var5;
        lf lfVar2 = new lf(i3);
        lfVar2.b = p8.class;
        lfVar2.c = r7Var5;
        VarHandle.storeStoreFence();
        A = lfVar2;
        B = new s3(i2);
    }

    public static lf a(Class cls, jf jfVar) {
        lf lfVar = new lf(0);
        lfVar.b = cls;
        lfVar.c = jfVar;
        VarHandle.storeStoreFence();
        return lfVar;
    }

    public static mf b(Class cls, Class cls2, jf jfVar) {
        mf mfVar = new mf();
        mfVar.a = cls;
        mfVar.b = cls2;
        mfVar.c = jfVar;
        VarHandle.storeStoreFence();
        return mfVar;
    }
}
