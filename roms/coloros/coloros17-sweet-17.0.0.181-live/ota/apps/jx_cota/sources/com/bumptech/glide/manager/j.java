package com.bumptech.glide.manager;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import d3.s;
import d3.t;
import d3.y;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class j implements s3.h, t, d3.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f2981b;

    public /* synthetic */ j(Context context, int i7) {
        this.f2980a = i7;
        this.f2981b = context;
    }

    @Override // d3.g
    public Class a() {
        return InputStream.class;
    }

    @Override // d3.g
    public Object d(Resources resources, int i7, Resources.Theme theme) {
        return resources.openRawResource(i7);
    }

    @Override // s3.h
    public Object get() {
        return (ConnectivityManager) this.f2981b.getSystemService("connectivity");
    }

    @Override // d3.g
    public void i(Object obj) throws IOException {
        ((InputStream) obj).close();
    }

    @Override // d3.t
    public s n(y yVar) {
        switch (this.f2980a) {
            case 1:
                return new d3.b(this.f2981b, this);
            case 2:
                return new d3.b(this.f2981b, yVar.a(Integer.class, AssetFileDescriptor.class));
            default:
                return new d3.o(this.f2981b, 1);
        }
    }
}
