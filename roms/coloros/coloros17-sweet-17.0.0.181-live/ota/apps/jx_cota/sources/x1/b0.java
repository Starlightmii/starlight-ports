package x1;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import i0.v0;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class b0 implements v0 {
    public static int A(int i7, Context context, String str) {
        TypedValue typedValueZ = z(context, i7);
        if (typedValueZ != null) {
            return typedValueZ.data;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i7)));
    }

    public static void B(androidx.constraintlayout.widget.a aVar, View view, float[] fArr) {
        Class<?> cls = view.getClass();
        String str = "set" + aVar.f1093b;
        try {
            int iC = n.f.c(aVar.f1094c);
            Class cls2 = Integer.TYPE;
            Class cls3 = Float.TYPE;
            boolean z10 = true;
            switch (iC) {
                case 0:
                    cls.getMethod(str, cls2).invoke(view, Integer.valueOf((int) fArr[0]));
                    return;
                case 1:
                    cls.getMethod(str, cls3).invoke(view, Float.valueOf(fArr[0]));
                    return;
                case 2:
                    cls.getMethod(str, cls2).invoke(view, Integer.valueOf((n((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (n((int) (fArr[3] * 255.0f)) << 24) | (n((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | n((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f))));
                    return;
                case 3:
                    Method method = cls.getMethod(str, Drawable.class);
                    int iN = (n((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (n((int) (fArr[3] * 255.0f)) << 24) | (n((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | n((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f));
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor(iN);
                    method.invoke(view, colorDrawable);
                    return;
                case 4:
                    throw new RuntimeException("unable to interpolate strings " + aVar.f1093b);
                case 5:
                    Method method2 = cls.getMethod(str, Boolean.TYPE);
                    if (fArr[0] <= 0.5f) {
                        z10 = false;
                    }
                    method2.invoke(view, Boolean.valueOf(z10));
                    return;
                case 6:
                    cls.getMethod(str, cls3).invoke(view, Float.valueOf(fArr[0]));
                    return;
                default:
                    return;
            }
        } catch (IllegalAccessException e10) {
            StringBuilder sbT = a0.c.t("cannot access method ", str, " on View \"");
            sbT.append(pa.d.k(view));
            sbT.append("\"");
            Log.e("CustomSupport", sbT.toString());
            e10.printStackTrace();
        } catch (NoSuchMethodException e11) {
            StringBuilder sbT2 = a0.c.t("no method ", str, " on View \"");
            sbT2.append(pa.d.k(view));
            sbT2.append("\"");
            Log.e("CustomSupport", sbT2.toString());
            e11.printStackTrace();
        } catch (InvocationTargetException e12) {
            e12.printStackTrace();
        }
    }

    public static int n(int i7) {
        int i10 = (i7 & (~(i7 >> 31))) - 255;
        return (i10 & (i10 >> 31)) + 255;
    }

    public static float o(float f2, float f10, float f11, float f12) {
        double d = 0.0f - f2;
        double d2 = 0.0f - f10;
        float fHypot = (float) Math.hypot(d, d2);
        double d9 = f11 - f2;
        float fHypot2 = (float) Math.hypot(d9, d2);
        double d10 = f12 - f10;
        float fHypot3 = (float) Math.hypot(d9, d10);
        float fHypot4 = (float) Math.hypot(d, d10);
        if (fHypot > fHypot2 && fHypot > fHypot3 && fHypot > fHypot4) {
            return fHypot;
        }
        if (fHypot2 <= fHypot3 || fHypot2 <= fHypot4) {
            return fHypot3 > fHypot4 ? fHypot3 : fHypot4;
        }
        return fHypot2;
    }

    public static Cursor p(ContentResolver contentResolver, String str) {
        int i7;
        Uri uriBuild;
        ArrayList arrayList = y7.b.f10801a;
        y7.a.f10800a.getClass();
        ArrayList arrayList2 = y7.b.f10801a;
        MatrixCursor matrixCursor = null;
        if (arrayList2 == null || arrayList2.size() != 0) {
            int iC = n.f.c(1);
            if (iC != 0) {
                if (iC == 1) {
                    arrayList2 = y7.b.f10802b;
                } else {
                    if (iC != 2) {
                        throw new IllegalArgumentException("getListFromSlot simSlot is not support");
                    }
                    arrayList2 = y7.b.f10803c;
                }
            }
            MatrixCursor matrixCursor2 = new MatrixCursor(new String[]{"_id", "featurename", "parameters", "lists"});
            synchronized (y7.b.class) {
                try {
                    int size = arrayList2.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayList2.get(i10);
                        i10++;
                        if (obj != null) {
                            throw new ClassCastException();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (matrixCursor2.getCount() == 0) {
                matrixCursor2.close();
            } else {
                matrixCursor = matrixCursor2;
            }
        }
        if (matrixCursor == null) {
            int iC2 = n.f.c(1);
            if (iC2 == 0) {
                i7 = y7.b.d;
            } else if (iC2 == 1) {
                i7 = y7.b.f10804e;
            } else {
                if (iC2 != 2) {
                    throw new IllegalArgumentException("getListFromSlot simSlot is not support");
                }
                i7 = y7.b.f10805f;
            }
            if (i7 != 1) {
                Uri uri = Uri.parse("content://com.oplus.customize.coreapp.configmanager.configprovider.AppFeatureProvider");
                int iC3 = n.f.c(1);
                if (iC3 == 0) {
                    uriBuild = uri.buildUpon().appendPath("app_feature").build();
                } else if (iC3 == 1) {
                    uriBuild = uri.buildUpon().appendPath("app_feature_first").build();
                } else {
                    if (iC3 != 2) {
                        throw new IllegalArgumentException("getUriBySimSlot simSlot is not support");
                    }
                    uriBuild = uri.buildUpon().appendPath("app_feature_second").build();
                }
                return contentResolver.query(uriBuild, null, "featurename=?", new String[]{str}, null);
            }
        }
        return matrixCursor;
    }

    public static int q(ArrayList arrayList, InputStream inputStream, a3.g gVar) throws IOException {
        if (inputStream != null) {
            if (!inputStream.markSupported()) {
                inputStream = new g3.w(inputStream, gVar);
            }
            inputStream.mark(5242880);
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                try {
                    int iC = ((x2.e) arrayList.get(i7)).c(inputStream, gVar);
                    inputStream.reset();
                    if (iC != -1) {
                        return iC;
                    }
                } catch (Throwable th) {
                    inputStream.reset();
                    throw th;
                }
            }
        }
        return -1;
    }

    public static String r(ContentResolver contentResolver, String str) {
        String strS = s(contentResolver, str, "String");
        if (strS != null) {
            return strS;
        }
        Log.e("AppFeatureProviderUtils", "getString: getStringForFeature return null");
        return "";
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005f A[PHI: r0
      0x005f: PHI (r0v4 java.lang.String) = (r0v3 java.lang.String), (r0v3 java.lang.String), (r0v3 java.lang.String), (r0v5 java.lang.String) binds: [B:11:0x001f, B:13:0x0025, B:15:0x002e, B:28:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    public static String s(ContentResolver contentResolver, String str, String str2) {
        int iIndexOf;
        String strSubstring = null;
        if (contentResolver != null && !TextUtils.isEmpty(str)) {
            Cursor cursorP = p(contentResolver, str);
            if (cursorP != null && cursorP.moveToFirst()) {
                do {
                    String string = cursorP.getString(cursorP.getColumnIndexOrThrow("parameters"));
                    if (string != null && !string.isEmpty()) {
                        String[] strArrSplit = string.split(";");
                        if (strArrSplit.length > 0) {
                            for (String str3 : strArrSplit) {
                                if (str3 != null && !str3.isEmpty() && (iIndexOf = str3.indexOf(":")) > 0 && str3.substring(0, iIndexOf).equals(str2)) {
                                    strSubstring = str3.substring(iIndexOf + 1);
                                    break;
                                }
                            }
                            if (strSubstring != null) {
                                break;
                            }
                        }
                    }
                } while (cursorP.moveToNext());
            }
            if (cursorP != null) {
                cursorP.close();
            }
        }
        return strSubstring;
    }

    public static ImageHeaderParser$ImageType t(ArrayList arrayList, InputStream inputStream, a3.g gVar) throws IOException {
        if (inputStream == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new g3.w(inputStream, gVar);
        }
        inputStream.mark(5242880);
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            try {
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeD = ((x2.e) arrayList.get(i7)).d(inputStream);
                inputStream.reset();
                if (imageHeaderParser$ImageTypeD != ImageHeaderParser$ImageType.UNKNOWN) {
                    return imageHeaderParser$ImageTypeD;
                }
            } catch (Throwable th) {
                inputStream.reset();
                throw th;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    public static ImageHeaderParser$ImageType u(ArrayList arrayList, ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            try {
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeA = ((x2.e) arrayList.get(i7)).a(byteBuffer);
                AtomicReference atomicReference = s3.b.f8857a;
                if (imageHeaderParser$ImageTypeA != ImageHeaderParser$ImageType.UNKNOWN) {
                    return imageHeaderParser$ImageTypeA;
                }
            } catch (Throwable th) {
                AtomicReference atomicReference2 = s3.b.f8857a;
                throw th;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    public static boolean v(ContentResolver contentResolver, String str) {
        Cursor cursorP = p(contentResolver, str);
        boolean z10 = cursorP != null && cursorP.getCount() > 0;
        if (cursorP != null) {
            cursorP.close();
        }
        return z10;
    }

    public static void w(AnimatorSet animatorSet, ArrayList arrayList) {
        int size = arrayList.size();
        long jMax = 0;
        for (int i7 = 0; i7 < size; i7++) {
            Animator animator = (Animator) arrayList.get(i7);
            jMax = Math.max(jMax, animator.getDuration() + animator.getStartDelay());
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
        valueAnimatorOfInt.setDuration(jMax);
        arrayList.add(0, valueAnimatorOfInt);
        animatorSet.playTogether(arrayList);
    }

    public static TypedValue z(Context context, int i7) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i7, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    @Override // i0.v0
    public void a() {
    }

    public abstract boolean k(m.g gVar, m.c cVar);

    public abstract boolean l(m.g gVar, Object obj, Object obj2);

    public abstract boolean m(m.g gVar, m.f fVar, m.f fVar2);

    @Override // i0.v0
    public void onAnimationStart() {
    }

    public abstract void x(m.f fVar, m.f fVar2);

    public abstract void y(m.f fVar, Thread thread);
}
