package v;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static Uri a(Object obj) {
        return f.d(obj);
    }

    public static Drawable b(Icon icon, Context context) {
        return icon.loadDrawable(context);
    }

    public static Icon c(IconCompat iconCompat, Context context) {
        Icon iconCreateWithBitmap;
        String strB;
        Uri uriA;
        int i9 = iconCompat.f1360a;
        switch (i9) {
            case -1:
                return (Icon) iconCompat.f1361b;
            case 0:
            default:
                throw new IllegalArgumentException("Unknown type");
            case 1:
                iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f1361b);
                break;
            case 2:
                if (i9 == -1) {
                    strB = f.b(iconCompat.f1361b);
                } else {
                    if (i9 != 2) {
                        throw new IllegalStateException("called getResPackage() on " + iconCompat);
                    }
                    String str = iconCompat.f1367j;
                    strB = (str == null || TextUtils.isEmpty(str)) ? ((String) iconCompat.f1361b).split(":", -1)[0] : iconCompat.f1367j;
                }
                iconCreateWithBitmap = Icon.createWithResource(strB, iconCompat.f1362e);
                break;
            case 3:
                iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.f1361b, iconCompat.f1362e, iconCompat.f1363f);
                break;
            case 4:
                iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.f1361b);
                break;
            case 5:
                iconCreateWithBitmap = e.b((Bitmap) iconCompat.f1361b);
                break;
            case 6:
                if (i9 == -1) {
                    uriA = a(iconCompat.f1361b);
                } else {
                    if (i9 != 4 && i9 != 6) {
                        throw new IllegalStateException("called getUri() on " + iconCompat);
                    }
                    uriA = Uri.parse((String) iconCompat.f1361b);
                }
                iconCreateWithBitmap = g.a(uriA);
                break;
        }
        ColorStateList colorStateList = iconCompat.f1364g;
        if (colorStateList != null) {
            iconCreateWithBitmap.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = iconCompat.f1365h;
        if (mode != IconCompat.f1359k) {
            iconCreateWithBitmap.setTintMode(mode);
        }
        return iconCreateWithBitmap;
    }
}
