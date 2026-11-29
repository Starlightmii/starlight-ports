package com.oplus.systemui.plugins.r8;

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.lf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0346lf {
    public HashMap c;
    public HashMap d;
    public float e;
    public HashMap f;
    public ArrayList g;
    public C0269im h;
    public C0179ff i;
    public ArrayList j;
    public Rect k;
    public float l;
    public float m;
    public float n;
    public final C0238hi a = new C0238hi();
    public final HashSet b = new HashSet();
    public int o = 0;

    public final void a(String str) {
        AbstractC0068bf.b(str);
        this.b.add(str);
    }

    public final float b() {
        return (long) (((this.m - this.l) / this.n) * 1000.0f);
    }

    public final Map c() {
        float fC = AbstractC0579tp.c();
        if (fC != this.e) {
            for (Map.Entry entry : this.d.entrySet()) {
                HashMap map = this.d;
                String str = (String) entry.getKey();
                Bf bf = (Bf) entry.getValue();
                float f = this.e / fC;
                int i = (int) (bf.a * f);
                int i2 = (int) (bf.b * f);
                Bf bf2 = new Bf(bf.c, i, i2, bf.d, bf.e);
                Bitmap bitmap = bf.f;
                if (bitmap != null) {
                    bf2.f = Bitmap.createScaledBitmap(bitmap, i, i2, true);
                }
                map.put(str, bf2);
            }
        }
        this.e = fC;
        return this.d;
    }

    public final Vf d(String str) {
        int size = this.g.size();
        for (int i = 0; i < size; i++) {
            Vf vf = (Vf) this.g.get(i);
            String str2 = vf.a;
            if (str2.equalsIgnoreCase(str) || (str2.endsWith("\r") && str2.substring(0, str2.length() - 1).equalsIgnoreCase(str))) {
                return vf;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sb.append(((C0150ee) obj).a("\t"));
        }
        return sb.toString();
    }
}
