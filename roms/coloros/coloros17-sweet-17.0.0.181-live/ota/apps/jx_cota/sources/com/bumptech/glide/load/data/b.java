package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.res.AssetManager;
import android.net.Uri;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Comparable f2953c;
    public final Object d;

    public /* synthetic */ b(int i7, Comparable comparable, Object obj) {
        this.f2951a = i7;
        this.d = obj;
        this.f2953c = comparable;
    }

    private final void c() {
    }

    private final void d() {
    }

    @Override // com.bumptech.glide.load.data.e
    public final void b() {
        switch (this.f2951a) {
            case 0:
                Object obj = this.f2952b;
                if (obj != null) {
                    try {
                        g(obj);
                    } catch (IOException unused) {
                        return;
                    }
                    break;
                }
                break;
            default:
                Object obj2 = this.f2952b;
                if (obj2 != null) {
                    try {
                        g(obj2);
                    } catch (IOException unused2) {
                        return;
                    }
                }
                break;
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        int i7 = this.f2951a;
    }

    @Override // com.bumptech.glide.load.data.e
    public final int e() {
        switch (this.f2951a) {
        }
        return 1;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void f(com.bumptech.glide.f fVar, d dVar) {
        switch (this.f2951a) {
            case 0:
                try {
                    Object objH = h((AssetManager) this.d, (String) this.f2953c);
                    this.f2952b = objH;
                    dVar.d(objH);
                } catch (IOException e10) {
                    if (Log.isLoggable("AssetPathFetcher", 3)) {
                        Log.d("AssetPathFetcher", "Failed to load data from asset manager", e10);
                    }
                    dVar.c(e10);
                    return;
                }
                break;
            default:
                try {
                    Object objI = i((Uri) this.f2953c, (ContentResolver) this.d);
                    this.f2952b = objI;
                    dVar.d(objI);
                } catch (FileNotFoundException e11) {
                    if (Log.isLoggable("LocalUriFetcher", 3)) {
                        Log.d("LocalUriFetcher", "Failed to open Uri", e11);
                    }
                    dVar.c(e11);
                }
                break;
        }
    }

    public abstract void g(Object obj);

    public abstract Object h(AssetManager assetManager, String str);

    public abstract Object i(Uri uri, ContentResolver contentResolver);
}
