package t2;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.operator.OplusOperatorManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.ArrayMap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.coui.appcompat.effect.R$bool;
import com.google.android.material.internal.ViewUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import ka.i;
import pa.e;
import r8.g0;
import r8.h0;
import u3.f;
import w6.g;
import w6.h;
import w6.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile Handler f9366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile ExecutorService f9367b;

    public static ArrayList a(Object obj, ArrayList arrayList) {
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (!arrayList.contains(obj)) {
            arrayList.add(obj);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0042  */
    /* JADX WARN: Code duplicated, block: B:25:0x0044 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:29:0x004d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x004f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0053  */
    /* JADX WARN: Code duplicated, block: B:34:0x0059  */
    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    public static boolean b(int i7, Rect rect, Rect rect2, Rect rect3) {
        int iO;
        int i10;
        int i11;
        boolean zC = c(i7, rect, rect2);
        if (c(i7, rect, rect3) || !zC) {
            return false;
        }
        if (i7 != 17) {
            if (i7 != 33) {
                if (i7 != 66) {
                    if (i7 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    if (rect.bottom <= rect3.top) {
                        if (i7 != 17 && i7 != 66) {
                            iO = o(i7, rect, rect2);
                            if (i7 != 17) {
                                i10 = rect.left;
                                i11 = rect3.left;
                            } else if (i7 != 33) {
                                i10 = rect.top;
                                i11 = rect3.top;
                            } else if (i7 != 66) {
                                i10 = rect3.right;
                                i11 = rect.right;
                            } else {
                                if (i7 == 130) {
                                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                                }
                                i10 = rect3.bottom;
                                i11 = rect.bottom;
                            }
                            if (iO < Math.max(1, i10 - i11)) {
                                return false;
                            }
                        }
                    }
                } else if (rect.right <= rect3.left) {
                    if (i7 != 17) {
                        iO = o(i7, rect, rect2);
                        if (i7 != 17) {
                            i10 = rect.left;
                            i11 = rect3.left;
                        } else if (i7 != 33) {
                            i10 = rect.top;
                            i11 = rect3.top;
                        } else if (i7 != 66) {
                            i10 = rect3.right;
                            i11 = rect.right;
                        } else {
                            if (i7 == 130) {
                                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                            }
                            i10 = rect3.bottom;
                            i11 = rect.bottom;
                        }
                        if (iO < Math.max(1, i10 - i11)) {
                            return false;
                        }
                    }
                }
            } else if (rect.top >= rect3.bottom) {
                if (i7 != 17) {
                    iO = o(i7, rect, rect2);
                    if (i7 != 17) {
                        i10 = rect.left;
                        i11 = rect3.left;
                    } else if (i7 != 33) {
                        i10 = rect.top;
                        i11 = rect3.top;
                    } else if (i7 != 66) {
                        i10 = rect3.right;
                        i11 = rect.right;
                    } else {
                        if (i7 == 130) {
                            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        }
                        i10 = rect3.bottom;
                        i11 = rect.bottom;
                    }
                    if (iO < Math.max(1, i10 - i11)) {
                        return false;
                    }
                }
            }
        } else if (rect.left >= rect3.right) {
            if (i7 != 17) {
                iO = o(i7, rect, rect2);
                if (i7 != 17) {
                    i10 = rect.left;
                    i11 = rect3.left;
                } else if (i7 != 33) {
                    i10 = rect.top;
                    i11 = rect3.top;
                } else if (i7 != 66) {
                    i10 = rect3.right;
                    i11 = rect.right;
                } else {
                    if (i7 == 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    i10 = rect3.bottom;
                    i11 = rect.bottom;
                }
                if (iO < Math.max(1, i10 - i11)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean c(int i7, Rect rect, Rect rect2) {
        if (i7 != 17) {
            if (i7 != 33) {
                if (i7 != 66) {
                    if (i7 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    public static y9.b d(y9.b bVar) {
        if (bVar.f10825e != null) {
            throw new IllegalStateException();
        }
        bVar.g();
        bVar.d = true;
        return bVar.f10824c > 0 ? bVar : y9.b.f10821g;
    }

    public static float e(float f2, float f10, float f11) {
        if (f2 < f10) {
            return f10;
        }
        return f2 > f11 ? f11 : f2;
    }

    public static int f(int i7, int i10, int i11) {
        if (i7 < i10) {
            return i10;
        }
        return i7 > i11 ? i11 : i7;
    }

    public static byte[] g(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length == 0) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length == 0) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length + bArr2.length);
        System.arraycopy(bArr2, 0, bArrCopyOf, bArr.length, bArr2.length);
        return bArrCopyOf;
    }

    public static e h(int i7) {
        if (i7 != 0 && i7 == 1) {
            return new w6.d();
        }
        return new k();
    }

    public static String i() {
        ArrayMap arrayMap = h0.f8558a;
        try {
            Bundle cotaInfo = OplusOperatorManager.getInstance().getCotaInfo("getCarrierChannel");
            return cotaInfo != null ? cotaInfo.getString("carrier_channel") : "";
        } catch (Exception e10) {
            g0.b("OplusOperatorInterface", e10.getMessage());
            return "";
        }
    }

    public static Handler j() {
        if (f9366a == null) {
            f9366a = new Handler(Looper.getMainLooper());
        }
        return f9366a;
    }

    public static boolean k(Context context) {
        if (f.c() || !f.d()) {
            return false;
        }
        i.e(context, "context");
        boolean z10 = context.getResources().getBoolean(R$bool.coui_blur_enable);
        f.f9604s = z10;
        return z10 && f.f9600o;
    }

    public static boolean l(int i7, Rect rect, Rect rect2) {
        if (i7 == 17) {
            int i10 = rect.right;
            int i11 = rect2.right;
            return (i10 > i11 || rect.left >= i11) && rect.left > rect2.left;
        }
        if (i7 == 33) {
            int i12 = rect.bottom;
            int i13 = rect2.bottom;
            return (i12 > i13 || rect.top >= i13) && rect.top > rect2.top;
        }
        if (i7 == 66) {
            int i14 = rect.left;
            int i15 = rect2.left;
            return (i14 < i15 || rect.right <= i15) && rect.right < rect2.right;
        }
        if (i7 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i16 = rect.top;
        int i17 = rect2.top;
        return (i16 < i17 || rect.bottom <= i17) && rect.bottom < rect2.bottom;
    }

    public static boolean m(Context context) {
        if (f.c() || !f.d()) {
            return false;
        }
        i.e(context, "context");
        boolean z10 = context.getResources().getBoolean(R$bool.coui_blur_enable);
        f.f9604s = z10;
        return z10 && f.f9601p;
    }

    public static List n(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        i.d(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    public static int o(int i7, Rect rect, Rect rect2) {
        int i10;
        int i11;
        if (i7 == 17) {
            i10 = rect.left;
            i11 = rect2.right;
        } else if (i7 == 33) {
            i10 = rect.top;
            i11 = rect2.bottom;
        } else if (i7 == 66) {
            i10 = rect2.left;
            i11 = rect.right;
        } else {
            if (i7 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i10 = rect2.top;
            i11 = rect.bottom;
        }
        return Math.max(0, i10 - i11);
    }

    public static int p(int i7, Rect rect, Rect rect2) {
        if (i7 != 17) {
            if (i7 != 33) {
                if (i7 != 66) {
                    if (i7 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return Math.abs(((rect.width() / 2) + rect.left) - ((rect2.width() / 2) + rect2.left));
        }
        return Math.abs(((rect.height() / 2) + rect.top) - ((rect2.height() / 2) + rect2.top));
    }

    public static Future q(Runnable runnable) {
        ExecutorService executorService;
        synchronized (d.class) {
            try {
                if (f9367b == null) {
                    f9367b = Executors.newCachedThreadPool();
                }
                executorService = f9367b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return executorService.submit(runnable);
    }

    public static ArrayList r(Object obj, ArrayList arrayList) {
        if (arrayList != null) {
            arrayList.remove(obj);
            if (arrayList.isEmpty()) {
                return null;
            }
        }
        return arrayList;
    }

    public static void s(ViewGroup viewGroup, float f2) {
        Drawable background = viewGroup.getBackground();
        if (background instanceof h) {
            ((h) background).k(f2);
        }
    }

    public static void t(ImageView imageView, int i7) {
        l5.b bVar = new l5.b(imageView.getContext());
        bVar.i(i7);
        imageView.setBackground(new l5.c(new Drawable[]{bVar}));
        imageView.setForceDarkAllowed(false);
    }

    public static void u(View view, h hVar) {
        l6.a aVar = hVar.f10065a.f10049b;
        if (aVar == null || !aVar.f7003a) {
            return;
        }
        float parentAbsoluteElevation = ViewUtils.getParentAbsoluteElevation(view);
        g gVar = hVar.f10065a;
        if (gVar.f10057l != parentAbsoluteElevation) {
            gVar.f10057l = parentAbsoluteElevation;
            hVar.t();
        }
    }

    public static void v(ViewGroup viewGroup) {
        Drawable background = viewGroup.getBackground();
        if (background instanceof h) {
            u(viewGroup, (h) background);
        }
    }
}
