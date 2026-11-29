package com.oplus.systemui.plugins.r8;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class Xj implements InterfaceC0132dn, InterfaceC0104cn {
    public static final TreeMap j = new TreeMap();
    public volatile String b;
    public final long[] c;
    public final double[] d;
    public final String[] e;
    public final byte[][] f;
    public final int[] g;
    public final int h;
    public int i;

    public Xj(int i) {
        this.h = i;
        int i2 = i + 1;
        this.g = new int[i2];
        this.c = new long[i2];
        this.d = new double[i2];
        this.e = new String[i2];
        this.f = new byte[i2][];
    }

    public static Xj a(int i, String str) {
        TreeMap treeMap = j;
        synchronized (treeMap) {
            try {
                Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i));
                if (entryCeilingEntry == null) {
                    Xj xj = new Xj(i);
                    xj.b = str;
                    xj.i = i;
                    return xj;
                }
                treeMap.remove(entryCeilingEntry.getKey());
                Xj xj2 = (Xj) entryCeilingEntry.getValue();
                xj2.b = str;
                xj2.i = i;
                return xj2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0132dn
    public final void b(InterfaceC0104cn interfaceC0104cn) {
        for (int i = 1; i <= this.i; i++) {
            int i2 = this.g[i];
            if (i2 == 1) {
                interfaceC0104cn.n(i);
            } else if (i2 == 2) {
                interfaceC0104cn.s(i, this.c[i]);
            } else if (i2 == 3) {
                interfaceC0104cn.j(this.d[i], i);
            } else if (i2 == 4) {
                interfaceC0104cn.h(i, this.e[i]);
            } else if (i2 == 5) {
                interfaceC0104cn.v(i, this.f[i]);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0104cn
    public final void h(int i, String str) {
        this.g[i] = 4;
        this.e[i] = str;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0104cn
    public final void j(double d, int i) {
        this.g[i] = 3;
        this.d[i] = d;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0132dn
    public final String m() {
        return this.b;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0104cn
    public final void n(int i) {
        this.g[i] = 1;
    }

    public final void p() {
        TreeMap treeMap = j;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.h), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator it = treeMap.descendingKeySet().iterator();
                while (true) {
                    int i = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i;
                }
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0104cn
    public final void s(int i, long j2) {
        this.g[i] = 2;
        this.c[i] = j2;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0104cn
    public final void v(int i, byte[] bArr) {
        this.g[i] = 5;
        this.f[i] = bArr;
    }
}
