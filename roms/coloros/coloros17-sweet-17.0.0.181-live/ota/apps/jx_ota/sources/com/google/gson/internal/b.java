package com.google.gson.internal;

import com.google.gson.JsonIOException;

/* JADX INFO: loaded from: classes.dex */
public final class b implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6970b;

    public h5.d a() {
        String str = this.f6970b;
        if (str != null) {
            return new h5.d(str);
        }
        throw new IllegalStateException("Missing required properties: businessName");
    }

    public void b(String str) {
        if (str == null) {
            throw new NullPointerException("Null businessName");
        }
        this.f6970b = str;
    }

    @Override // com.google.gson.internal.i
    public Object l() {
        throw new JsonIOException(this.f6970b);
    }

    public String toString() {
        switch (this.f6969a) {
            case 2:
                return androidx.view.e.o(new StringBuilder("<"), this.f6970b, '>');
            default:
                return super.toString();
        }
    }

    public /* synthetic */ b(String str, int i9) {
        this.f6969a = i9;
        this.f6970b = str;
    }
}
