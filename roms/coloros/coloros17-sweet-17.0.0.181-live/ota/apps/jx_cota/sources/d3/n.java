package d3;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class n implements com.bumptech.glide.load.data.e {
    public static final String[] d = {"_data"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f5391c;

    public /* synthetic */ n(int i7, Object obj, Object obj2) {
        this.f5389a = i7;
        this.f5390b = obj;
        this.f5391c = obj2;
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
        switch (this.f5389a) {
            case 0:
                return File.class;
            default:
                return ((b0) this.f5391c).c();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void b() {
        int i7 = this.f5389a;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        int i7 = this.f5389a;
    }

    @Override // com.bumptech.glide.load.data.e
    public final int e() {
        switch (this.f5389a) {
        }
        return 1;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void f(com.bumptech.glide.f fVar, com.bumptech.glide.load.data.d dVar) {
        Object objWrap;
        switch (this.f5389a) {
            case 0:
                Cursor cursorQuery = ((Context) this.f5390b).getContentResolver().query((Uri) this.f5391c, d, null, null, null);
                String string = null;
                if (cursorQuery != null) {
                    try {
                        string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                        cursorQuery.close();
                    } catch (Throwable th) {
                        cursorQuery.close();
                        throw th;
                    }
                    break;
                }
                if (!TextUtils.isEmpty(string)) {
                    dVar.d(new File(string));
                    return;
                }
                dVar.c(new FileNotFoundException("Failed to find file path for: " + ((Uri) this.f5391c)));
                return;
            default:
                b0 b0Var = (b0) this.f5391c;
                byte[] bArr = (byte[]) this.f5390b;
                switch (b0Var.f5360a) {
                    case 1:
                        objWrap = ByteBuffer.wrap(bArr);
                        break;
                    default:
                        objWrap = new ByteArrayInputStream(bArr);
                        break;
                }
                dVar.d(objWrap);
                return;
        }
    }
}
