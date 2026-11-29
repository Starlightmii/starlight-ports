package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Parcelable;
import androidx.versionedparcelable.CustomVersionedParcelable;
import v.f;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f1359k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f1361b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f1367j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1360a = -1;
    public byte[] c = null;
    public Parcelable d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1362e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1363f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f1364g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f1365h = f1359k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f1366i = null;

    public static IconCompat a(int i9) {
        if (i9 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat();
        iconCompat.c = null;
        iconCompat.d = null;
        iconCompat.f1363f = 0;
        iconCompat.f1364g = null;
        iconCompat.f1365h = f1359k;
        iconCompat.f1366i = null;
        iconCompat.f1360a = 2;
        iconCompat.f1362e = i9;
        iconCompat.f1361b = "";
        iconCompat.f1367j = "";
        return iconCompat;
    }

    public final int b() {
        int i9 = this.f1360a;
        if (i9 == -1) {
            return f.a(this.f1361b);
        }
        if (i9 == 2) {
            return this.f1362e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public final String toString() {
        String str;
        if (this.f1360a == -1) {
            return String.valueOf(this.f1361b);
        }
        StringBuilder sb2 = new StringBuilder("Icon(typ=");
        switch (this.f1360a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb2.append(str);
        switch (this.f1360a) {
            case 1:
            case 5:
                sb2.append(" size=");
                sb2.append(((Bitmap) this.f1361b).getWidth());
                sb2.append("x");
                sb2.append(((Bitmap) this.f1361b).getHeight());
                break;
            case 2:
                sb2.append(" pkg=");
                sb2.append(this.f1367j);
                sb2.append(" id=");
                sb2.append(String.format("0x%08x", Integer.valueOf(b())));
                break;
            case 3:
                sb2.append(" len=");
                sb2.append(this.f1362e);
                if (this.f1363f != 0) {
                    sb2.append(" off=");
                    sb2.append(this.f1363f);
                }
                break;
            case 4:
            case 6:
                sb2.append(" uri=");
                sb2.append(this.f1361b);
                break;
        }
        if (this.f1364g != null) {
            sb2.append(" tint=");
            sb2.append(this.f1364g);
        }
        if (this.f1365h != f1359k) {
            sb2.append(" mode=");
            sb2.append(this.f1365h);
        }
        sb2.append(")");
        return sb2.toString();
    }
}
