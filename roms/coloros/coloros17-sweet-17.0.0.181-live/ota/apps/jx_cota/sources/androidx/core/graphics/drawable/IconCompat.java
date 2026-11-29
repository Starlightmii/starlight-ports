package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Parcelable;
import androidx.versionedparcelable.CustomVersionedParcelable;
import b0.c;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f1270k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f1272b;
    public String j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1271a = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f1273c = null;
    public Parcelable d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1274e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1275f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f1276g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f1277h = f1270k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f1278i = null;

    public final String toString() {
        String str;
        int iA;
        if (this.f1271a == -1) {
            return String.valueOf(this.f1272b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f1271a) {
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
        sb.append(str);
        switch (this.f1271a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f1272b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f1272b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.j);
                sb.append(" id=");
                int i7 = this.f1271a;
                if (i7 == -1) {
                    iA = c.a(this.f1272b);
                } else {
                    if (i7 != 2) {
                        throw new IllegalStateException("called getResId() on " + this);
                    }
                    iA = this.f1274e;
                }
                sb.append(String.format("0x%08x", Integer.valueOf(iA)));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f1274e);
                if (this.f1275f != 0) {
                    sb.append(" off=");
                    sb.append(this.f1275f);
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f1272b);
                break;
        }
        if (this.f1276g != null) {
            sb.append(" tint=");
            sb.append(this.f1276g);
        }
        if (this.f1277h != f1270k) {
            sb.append(" mode=");
            sb.append(this.f1277h);
        }
        sb.append(")");
        return sb.toString();
    }
}
