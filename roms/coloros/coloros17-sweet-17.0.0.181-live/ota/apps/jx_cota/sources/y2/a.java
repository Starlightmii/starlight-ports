package y2;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f10739c = {"_data"};
    public static final String[] d = {"_data"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ContentResolver f10741b;

    public /* synthetic */ a(ContentResolver contentResolver, int i7) {
        this.f10740a = i7;
        this.f10741b = contentResolver;
    }

    @Override // y2.b
    public final Cursor a(Uri uri) {
        switch (this.f10740a) {
            case 0:
                String lastPathSegment = uri.getLastPathSegment();
                return this.f10741b.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f10739c, "kind = 1 AND image_id = ?", new String[]{lastPathSegment}, null);
            default:
                String lastPathSegment2 = uri.getLastPathSegment();
                return this.f10741b.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, d, "kind = 1 AND video_id = ?", new String[]{lastPathSegment2}, null);
        }
    }
}
