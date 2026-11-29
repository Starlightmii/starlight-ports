package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class m2 {
    public final ImageView a;

    public m2(ImageView imageView) {
        this.a = imageView;
    }

    public final void a() {
        if (this.a.getDrawable() != null) {
            Rect rect = d6.a;
        }
    }

    public final void b(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = this.a;
        Context context = imageView.getContext();
        int[] iArr = ac.g;
        cf cfVarE = cf.e(context, attributeSet, iArr, i);
        TypedArray typedArray = cfVarE.b;
        Context context2 = imageView.getContext();
        TypedArray typedArray2 = cfVarE.b;
        WeakHashMap weakHashMap = ng.a;
        mg.a(imageView, context2, iArr, attributeSet, typedArray2, i, 0);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = o2.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                Rect rect = d6.a;
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(cfVarE.a(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(d6.c(typedArray.getInt(3, -1), null));
            }
        } finally {
            cfVarE.f();
        }
    }
}
