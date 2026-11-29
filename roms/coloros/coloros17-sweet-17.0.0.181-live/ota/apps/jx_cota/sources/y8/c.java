package y8;

import android.content.ContentValues;
import android.content.Context;
import android.content.res.AssetManager;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.e0;
import androidx.viewpager2.widget.ViewPager2;
import b4.v;
import com.bumptech.glide.load.data.k;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import d3.p;
import d3.s;
import d3.t;
import d3.y;
import i0.o0;
import j0.j;
import j0.r;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.WeakHashMap;
import n6.f;
import org.apache.commons.compress.harmony.unpack200.IcTuple;
import s3.o;
import x2.g;
import x2.i;
import x4.w;

/* JADX INFO: loaded from: classes.dex */
public final class c implements r, t, d3.a, x2.b, g, l9.c, f, v {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile c f10809c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f10811b;

    public /* synthetic */ c(int i7, Object obj) {
        this.f10810a = i7;
        this.f10811b = obj;
    }

    public static c b() {
        if (f10809c == null) {
            synchronized (c.class) {
                try {
                    if (f10809c == null) {
                        f10809c = new c(0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f10809c;
    }

    @Override // x2.b
    public boolean a(Object obj, File file, i iVar) throws Throwable {
        InputStream inputStream = (InputStream) obj;
        a3.g gVar = (a3.g) this.f10811b;
        byte[] bArr = (byte[]) gVar.c(IcTuple.NESTED_CLASS_FLAG, byte[].class);
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                while (true) {
                    try {
                        int i7 = inputStream.read(bArr);
                        if (i7 == -1) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, i7);
                    } catch (IOException e10) {
                        e = e10;
                        fileOutputStream = fileOutputStream2;
                        if (Log.isLoggable("StreamEncoder", 3)) {
                            Log.d("StreamEncoder", "Failed to encode data onto the OutputStream", e);
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        gVar.g(bArr);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        gVar.g(bArr);
                        throw th;
                    }
                }
                fileOutputStream2.close();
                try {
                    fileOutputStream2.close();
                } catch (IOException unused3) {
                }
                gVar.g(bArr);
                return true;
            } catch (IOException e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // n6.f
    public int c() {
        return ((ExtendedFloatingActionButton) this.f10811b).getMeasuredHeight();
    }

    @Override // n6.f
    public int d() {
        return ((ExtendedFloatingActionButton) this.f10811b).A;
    }

    @Override // x2.g
    public void e(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Integer num = (Integer) obj;
        if (num == null) {
            return;
        }
        messageDigest.update(bArr);
        synchronized (((ByteBuffer) this.f10811b)) {
            ((ByteBuffer) this.f10811b).position(0);
            messageDigest.update(((ByteBuffer) this.f10811b).putInt(num.intValue()).array());
        }
    }

    @Override // l9.c
    public void f(Context context, e0 e0Var) {
        if (((l9.c) this.f10811b) == null) {
            int i7 = o9.b.f7599a;
            ContentValues contentValues = new ContentValues();
            contentValues.put("", "");
            boolean zS = r2.b.s(context, "content://com.oplus.statistics.provider/support", contentValues);
            if (!zS) {
                Log.w("OplusTrack-ContentProviderRecorder", "not support content provider");
            }
            if (zS) {
                this.f10811b = new r2.b(20);
            } else {
                this.f10811b = new l9.e();
            }
        }
        ((l9.c) this.f10811b).f(context, e0Var);
    }

    @Override // b4.v
    public void g(b4.f fVar, boolean z10, float f2, float f10) {
        t8.a aVar;
        if (z10 || (aVar = ((w) this.f10811b).f10474q) == null) {
            return;
        }
        aVar.t();
    }

    @Override // n6.f
    public int h() {
        return ((ExtendedFloatingActionButton) this.f10811b).f4526z;
    }

    @Override // d3.a
    public com.bumptech.glide.load.data.e j(AssetManager assetManager, String str) {
        return new k(assetManager, str, 0);
    }

    @Override // n6.f
    public int k() {
        ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) this.f10811b;
        return (extendedFloatingActionButton.getMeasuredWidth() - (extendedFloatingActionButton.getCollapsedPadding() * 2)) + extendedFloatingActionButton.f4526z + extendedFloatingActionButton.A;
    }

    @Override // n6.f
    public ViewGroup.LayoutParams l() {
        return new ViewGroup.LayoutParams(-2, -2);
    }

    public void m(final String str, IBinder iBinder) {
        ((HashMap) this.f10811b).put(str, iBinder);
        try {
            iBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: y8.b
                @Override // android.os.IBinder.DeathRecipient
                public final void binderDied() {
                    HashMap map = (HashMap) this.f10807a.f10811b;
                    String str2 = str;
                    map.remove(str2);
                    r9.a.b("Epona->BinderCache", "unregister cached binder： " + str2, new Object[0]);
                }
            }, 0);
        } catch (RemoteException e10) {
            String string = e10.toString();
            if (r9.a.f8699a) {
                if (string == null) {
                    string = "";
                }
                Log.w("Epona->BinderCache", string);
            }
        }
    }

    @Override // d3.t
    public s n(y yVar) {
        return new d3.b(0, (AssetManager) this.f10811b, this);
    }

    public synchronized void o(w2.c cVar) {
        cVar.f9969b = null;
        cVar.f9970c = null;
        ((ArrayDeque) this.f10811b).offer(cVar);
    }

    @Override // j0.r
    public boolean perform(View view, j jVar) {
        switch (this.f10810a) {
            case 2:
                int currentItem = ((ViewPager2) view).getCurrentItem() + 1;
                ViewPager2 viewPager2 = (ViewPager2) ((androidx.emoji2.text.t) this.f10811b).f1415e;
                if (viewPager2.f2281r) {
                    viewPager2.c(currentItem);
                }
                return true;
            default:
                SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) this.f10811b;
                if (!swipeDismissBehavior.a(view)) {
                    return false;
                }
                WeakHashMap weakHashMap = o0.f6329a;
                boolean z10 = view.getLayoutDirection() == 1;
                int i7 = swipeDismissBehavior.f4234c;
                view.offsetLeftAndRight((!(i7 == 0 && z10) && (i7 != 1 || z10)) ? view.getWidth() : -view.getWidth());
                view.setAlpha(0.0f);
                return true;
        }
    }

    public /* synthetic */ c(int i7, boolean z10) {
        this.f10810a = i7;
    }

    public c(int i7) {
        this.f10810a = i7;
        switch (i7) {
            case 6:
                this.f10811b = new p(500L);
                break;
            case 7:
            case 8:
            default:
                this.f10811b = new HashMap();
                break;
            case 9:
                this.f10811b = ByteBuffer.allocate(4);
                break;
            case 10:
                char[] cArr = o.f8879a;
                this.f10811b = new ArrayDeque(0);
                break;
        }
    }
}
