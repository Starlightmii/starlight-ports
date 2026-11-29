package com.bumptech.glide.load.data;

import android.os.ParcelFileDescriptor;
import g3.w;
import java.io.InputStream;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class i implements g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f2958c = new h(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2960b;

    public i() {
        this.f2959a = 0;
        this.f2960b = new HashMap();
    }

    private final void c() {
    }

    private final void d() {
    }

    @Override // com.bumptech.glide.load.data.g
    public Object a() {
        switch (this.f2959a) {
            case 1:
                return ((ParcelFileDescriptorRewinder$InternalRewinder) this.f2960b).rewind();
            case 2:
                return this.f2960b;
            default:
                w wVar = (w) this.f2960b;
                wVar.reset();
                return wVar;
        }
    }

    @Override // com.bumptech.glide.load.data.g
    public void b() {
        switch (this.f2959a) {
            case 1:
            case 2:
                break;
            default:
                ((w) this.f2960b).j();
                break;
        }
    }

    public ParcelFileDescriptor e() {
        return ((ParcelFileDescriptorRewinder$InternalRewinder) this.f2960b).rewind();
    }

    public i(InputStream inputStream, a3.g gVar) {
        this.f2959a = 3;
        w wVar = new w(inputStream, gVar);
        this.f2960b = wVar;
        wVar.mark(5242880);
    }

    public i(ParcelFileDescriptor parcelFileDescriptor) {
        this.f2959a = 1;
        this.f2960b = new ParcelFileDescriptorRewinder$InternalRewinder(parcelFileDescriptor);
    }

    public i(Object obj) {
        this.f2959a = 2;
        this.f2960b = obj;
    }
}
