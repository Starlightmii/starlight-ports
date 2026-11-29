package a3;

import android.graphics.Bitmap;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import s3.o;

/* JADX INFO: loaded from: classes.dex */
public final class h implements b {
    public static final Bitmap.Config j = Bitmap.Config.ARGB_8888;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f37a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f38b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r2.b f39c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f40e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f41f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f42g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f43h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f44i;

    public h(long j3) {
        l lVar = new l();
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        hashSet.add(null);
        hashSet.remove(Bitmap.Config.HARDWARE);
        Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        this.d = j3;
        this.f37a = lVar;
        this.f38b = setUnmodifiableSet;
        this.f39c = new r2.b(2);
    }

    public final void a() {
        Log.v("LruBitmapPool", "Hits=" + this.f41f + ", misses=" + this.f42g + ", puts=" + this.f43h + ", evictions=" + this.f44i + ", currentSize=" + this.f40e + ", maxSize=" + this.d + "\nStrategy=" + this.f37a);
    }

    public final synchronized Bitmap b(int i7, int i10, Bitmap.Config config) {
        Bitmap bitmapB;
        try {
            if (config == Bitmap.Config.HARDWARE) {
                throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
            }
            bitmapB = this.f37a.b(i7, i10, config != null ? config : j);
            if (bitmapB == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    StringBuilder sb = new StringBuilder("Missing bitmap=");
                    this.f37a.getClass();
                    sb.append(l.c(o.d(config) * i7 * i10, config));
                    Log.d("LruBitmapPool", sb.toString());
                }
                this.f42g++;
            } else {
                this.f41f++;
                long j3 = this.f40e;
                this.f37a.getClass();
                this.f40e = j3 - ((long) o.c(bitmapB));
                this.f39c.getClass();
                bitmapB.setHasAlpha(true);
                bitmapB.setPremultiplied(true);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                StringBuilder sb2 = new StringBuilder("Get bitmap=");
                this.f37a.getClass();
                sb2.append(l.c(o.d(config) * i7 * i10, config));
                Log.v("LruBitmapPool", sb2.toString());
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return bitmapB;
    }

    public final synchronized void c(long j3) {
        while (this.f40e > j3) {
            try {
                l lVar = this.f37a;
                Bitmap bitmap = (Bitmap) lVar.f54b.t();
                if (bitmap != null) {
                    lVar.a(Integer.valueOf(o.c(bitmap)), bitmap);
                }
                if (bitmap == null) {
                    if (Log.isLoggable("LruBitmapPool", 5)) {
                        Log.w("LruBitmapPool", "Size mismatch, resetting");
                        a();
                    }
                    this.f40e = 0L;
                    return;
                }
                this.f39c.getClass();
                long j4 = this.f40e;
                this.f37a.getClass();
                this.f40e = j4 - ((long) o.c(bitmap));
                this.f44i++;
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Evicting bitmap=");
                    this.f37a.getClass();
                    sb.append(l.c(o.c(bitmap), bitmap.getConfig()));
                    Log.d("LruBitmapPool", sb.toString());
                }
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    a();
                }
                bitmap.recycle();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // a3.b
    public final Bitmap g(int i7, int i10, Bitmap.Config config) {
        Bitmap bitmapB = b(i7, i10, config);
        if (bitmapB != null) {
            return bitmapB;
        }
        if (config == null) {
            config = j;
        }
        return Bitmap.createBitmap(i7, i10, config);
    }

    @Override // a3.b
    public final Bitmap h(int i7, int i10, Bitmap.Config config) {
        Bitmap bitmapB = b(i7, i10, config);
        if (bitmapB != null) {
            bitmapB.eraseColor(0);
            return bitmapB;
        }
        if (config == null) {
            config = j;
        }
        return Bitmap.createBitmap(i7, i10, config);
    }

    @Override // a3.b
    public final synchronized void i(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable()) {
                this.f37a.getClass();
                if (o.c(bitmap) <= this.d && this.f38b.contains(bitmap.getConfig())) {
                    this.f37a.getClass();
                    int iC = o.c(bitmap);
                    this.f37a.e(bitmap);
                    this.f39c.getClass();
                    this.f43h++;
                    this.f40e += (long) iC;
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        StringBuilder sb = new StringBuilder("Put bitmap in pool=");
                        this.f37a.getClass();
                        sb.append(l.c(o.c(bitmap), bitmap.getConfig()));
                        Log.v("LruBitmapPool", sb.toString());
                    }
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        a();
                    }
                    c(this.d);
                    return;
                }
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                StringBuilder sb2 = new StringBuilder("Reject bitmap from pool, bitmap: ");
                this.f37a.getClass();
                sb2.append(l.c(o.c(bitmap), bitmap.getConfig()));
                sb2.append(", is mutable: ");
                sb2.append(bitmap.isMutable());
                sb2.append(", is allowed config: ");
                sb2.append(this.f38b.contains(bitmap.getConfig()));
                Log.v("LruBitmapPool", sb2.toString());
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // a3.b
    public final void l(int i7) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i7);
        }
        if (i7 >= 40 || i7 >= 20) {
            p();
        } else if (i7 >= 20 || i7 == 15) {
            c(this.d / 2);
        }
    }

    @Override // a3.b
    public final void p() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        c(0L);
    }
}
