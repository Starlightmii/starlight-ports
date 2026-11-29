package e3;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.f;
import com.bumptech.glide.load.data.e;
import d3.r;
import d3.s;
import java.io.File;
import java.io.FileNotFoundException;
import x2.i;

/* JADX INFO: loaded from: classes.dex */
public final class c implements e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String[] f5561k = {"_data"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f5563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f5564c;
    public final Uri d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f5567g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Class f5568h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f5569i;
    public volatile e j;

    public c(Context context, s sVar, s sVar2, Uri uri, int i7, int i10, i iVar, Class cls) {
        this.f5562a = context.getApplicationContext();
        this.f5563b = sVar;
        this.f5564c = sVar2;
        this.d = uri;
        this.f5565e = i7;
        this.f5566f = i10;
        this.f5567g = iVar;
        this.f5568h = cls;
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class a() {
        return this.f5568h;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void b() {
        e eVar = this.j;
        if (eVar != null) {
            eVar.b();
        }
    }

    public final e c() throws Throwable {
        r rVarB;
        Throwable th;
        boolean zIsExternalStorageLegacy = Environment.isExternalStorageLegacy();
        Cursor cursor = null;
        Context context = this.f5562a;
        i iVar = this.f5567g;
        int i7 = this.f5566f;
        int i10 = this.f5565e;
        if (zIsExternalStorageLegacy) {
            Uri uri = this.d;
            try {
                Cursor cursorQuery = context.getContentResolver().query(uri, f5561k, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                            if (TextUtils.isEmpty(string)) {
                                throw new FileNotFoundException("File path was empty in media store for: " + uri);
                            }
                            File file = new File(string);
                            cursorQuery.close();
                            rVarB = this.f5563b.b(file, i10, i7, iVar);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = cursorQuery;
                        if (cursor == null) {
                            throw th;
                        }
                        cursor.close();
                        throw th;
                    }
                }
                throw new FileNotFoundException("Failed to media store entry for: " + uri);
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            Uri requireOriginal = this.d;
            boolean zF = ra.i.f(requireOriginal);
            s sVar = this.f5564c;
            if (zF && requireOriginal.getPathSegments().contains("picker")) {
                rVarB = sVar.b(requireOriginal, i10, i7, iVar);
            } else {
                if (context.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
                    requireOriginal = MediaStore.setRequireOriginal(requireOriginal);
                }
                rVarB = sVar.b(requireOriginal, i10, i7, iVar);
            }
        }
        if (rVarB != null) {
            return rVarB.f5398c;
        }
        return null;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        this.f5569i = true;
        e eVar = this.j;
        if (eVar != null) {
            eVar.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final int e() {
        return 1;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void f(f fVar, com.bumptech.glide.load.data.d dVar) throws Throwable {
        try {
            e eVarC = c();
            if (eVarC == null) {
                dVar.c(new IllegalArgumentException("Failed to build fetcher for: " + this.d));
            } else {
                this.j = eVarC;
                if (this.f5569i) {
                    cancel();
                } else {
                    eVarC.f(fVar, dVar);
                }
            }
        } catch (FileNotFoundException e10) {
            dVar.c(e10);
        }
    }
}
