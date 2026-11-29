package com.oplus.systemui.plugins.r8;

import android.graphics.Color;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class Mh {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public boolean f;
    public int g;
    public int h;
    public float[] i;

    public Mh(int i, int i2) {
        this.a = Color.red(i);
        this.b = Color.green(i);
        this.c = Color.blue(i);
        this.d = i;
        this.e = i2;
    }

    public final void a() {
        if (this.f) {
            return;
        }
        int i = this.d;
        int iF = Q6.f(4.5f, -1, i);
        int iF2 = Q6.f(3.0f, -1, i);
        if (iF != -1 && iF2 != -1) {
            this.h = Q6.j(-1, iF);
            this.g = Q6.j(-1, iF2);
            this.f = true;
            return;
        }
        int iF3 = Q6.f(4.5f, -16777216, i);
        int iF4 = Q6.f(3.0f, -16777216, i);
        if (iF3 == -1 || iF4 == -1) {
            this.h = iF != -1 ? Q6.j(-1, iF) : Q6.j(-16777216, iF3);
            this.g = iF2 != -1 ? Q6.j(-1, iF2) : Q6.j(-16777216, iF4);
            this.f = true;
        } else {
            this.h = Q6.j(-16777216, iF3);
            this.g = Q6.j(-16777216, iF4);
            this.f = true;
        }
    }

    public final float[] b() {
        if (this.i == null) {
            this.i = new float[3];
        }
        Q6.a(this.a, this.b, this.c, this.i);
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Mh.class == obj.getClass()) {
            Mh mh = (Mh) obj;
            if (this.e == mh.e && this.d == mh.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.d * 31) + this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(Mh.class.getSimpleName());
        sb.append(" [RGB: #");
        sb.append(Integer.toHexString(this.d));
        sb.append("] [HSL: ");
        sb.append(Arrays.toString(b()));
        sb.append("] [Population: ");
        sb.append(this.e);
        sb.append("] [Title Text: #");
        a();
        sb.append(Integer.toHexString(this.g));
        sb.append("] [Body Text: #");
        a();
        sb.append(Integer.toHexString(this.h));
        sb.append(']');
        return sb.toString();
    }
}
