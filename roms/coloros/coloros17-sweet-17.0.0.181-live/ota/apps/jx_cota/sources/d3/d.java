package d3;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class d implements com.bumptech.glide.load.data.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5366b;

    public /* synthetic */ d(int i7, Object obj) {
        this.f5365a = i7;
        this.f5366b = obj;
    }

    private final void c() {
    }

    private final void d() {
    }

    private final void g() {
    }

    private final void h() {
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class a() {
        switch (this.f5365a) {
            case 0:
                return ByteBuffer.class;
            default:
                return this.f5366b.getClass();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void b() {
        int i7 = this.f5365a;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        int i7 = this.f5365a;
    }

    @Override // com.bumptech.glide.load.data.e
    public final int e() {
        switch (this.f5365a) {
        }
        return 1;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void f(com.bumptech.glide.f fVar, com.bumptech.glide.load.data.d dVar) {
        switch (this.f5365a) {
            case 0:
                try {
                    dVar.d(s3.b.a((File) this.f5366b));
                } catch (IOException e10) {
                    if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                        Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e10);
                    }
                    dVar.c(e10);
                    return;
                }
                break;
            default:
                dVar.d(this.f5366b);
                break;
        }
    }
}
