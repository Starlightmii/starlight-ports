package com.coui.appcompat.poplist;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4091b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4092e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4093f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable f4094g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f4095h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f4096i;

    public final o0 a() {
        o0 o0Var = new o0();
        o0Var.f4098b = 0;
        o0Var.d = 0;
        o0Var.f4105k = true;
        o0Var.f4097a = this.f4090a;
        o0Var.f4101g = this.f4094g;
        o0Var.f4104j = this.f4092e;
        o0Var.f4102h = this.f4095h;
        o0Var.f4103i = this.f4093f;
        o0Var.c = this.d;
        o0Var.f4100f = this.c;
        o0Var.f4099e = 7;
        o0Var.f4098b = this.f4091b;
        ArrayList arrayList = this.f4096i;
        if (arrayList != null) {
            o0Var.f4106l = arrayList;
            this.f4096i = null;
        }
        o0Var.f4105k = true;
        return o0Var;
    }

    public final void b() {
        this.f4090a = -1;
        this.f4094g = null;
        this.f4092e = true;
        this.f4095h = null;
        this.f4093f = false;
        this.d = -1;
        this.c = -1;
        this.f4091b = 0;
        this.f4096i = null;
    }
}
