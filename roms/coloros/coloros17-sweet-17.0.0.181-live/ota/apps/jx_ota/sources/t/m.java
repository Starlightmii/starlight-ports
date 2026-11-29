package t;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f13107a = new ThreadLocal();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WeakHashMap f13108b = new WeakHashMap(0);
    public static final Object c = new Object();

    public static Typeface a(int i9, Context context) {
        if (context.isRestricted()) {
            return null;
        }
        return b(context, i9, new TypedValue(), 0, null, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c6  */
    public static Typeface b(Context context, int i9, TypedValue typedValue, int i10, a aVar, boolean z10, boolean z11) {
        Resources resources = context.getResources();
        resources.getValue(i9, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i9) + "\" (" + Integer.toHexString(i9) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        Typeface typefaceB = null;
        if (string.startsWith("res/")) {
            Typeface typeface = (Typeface) u.g.f13214b.b(u.g.d(resources, i9, string, typedValue.assetCookie, i10));
            if (typeface != null) {
                if (aVar != null) {
                    new Handler(Looper.getMainLooper()).post(new p000if.c(9, aVar, typeface));
                }
                typefaceB = typeface;
            } else if (!z11) {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        d dVarG = a.g(resources.getXml(i9), resources);
                        if (dVarG == null) {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            if (aVar != null) {
                                aVar.a(-3);
                            }
                        } else {
                            typefaceB = u.g.b(context, dVarG, resources, i9, string, typedValue.assetCookie, i10, aVar, z10);
                        }
                    } else {
                        Typeface typefaceC = u.g.c(resources, i9, string, typedValue.assetCookie, i10);
                        if (aVar != null) {
                            if (typefaceC != null) {
                                new Handler(Looper.getMainLooper()).post(new p000if.c(9, aVar, typefaceC));
                            } else {
                                aVar.a(-3);
                            }
                        }
                        typefaceB = typefaceC;
                    }
                } catch (IOException e3) {
                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), e3);
                    if (aVar != null) {
                        aVar.a(-3);
                    }
                } catch (XmlPullParserException e10) {
                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), e10);
                    if (aVar != null) {
                        aVar.a(-3);
                    }
                }
            }
        } else if (aVar != null) {
            aVar.a(-3);
        }
        if (typefaceB != null || aVar != null || z11) {
            return typefaceB;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i9) + " could not be retrieved.");
    }
}
