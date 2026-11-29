package r7;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import com.oplus.anim.x;
import d3.s;
import d3.t;
import d3.y;
import g3.j;
import g3.k;
import j0.r;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import k3.g;
import x4.l;

/* JADX INFO: loaded from: classes.dex */
public final class b implements t, k, r, l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static b f8509b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f8510a;

    public /* synthetic */ b(Object obj) {
        this.f8510a = obj;
    }

    public static String e(String str, a aVar, boolean z10) {
        StringBuilder sb = new StringBuilder("effective_anim_cache_");
        sb.append(str.replaceAll("\\W+", ""));
        String strConcat = aVar.f8508a;
        if (z10) {
            strConcat = ".temp".concat(strConcat);
        }
        sb.append(strConcat);
        return sb.toString();
    }

    @Override // g3.k
    public int a(byte[] bArr, int i7) {
        ByteBuffer byteBuffer = (ByteBuffer) this.f8510a;
        int iMin = Math.min(i7, byteBuffer.remaining());
        if (iMin == 0) {
            return -1;
        }
        byteBuffer.get(bArr, 0, iMin);
        return iMin;
    }

    @Override // g3.k
    public short b() throws j {
        ByteBuffer byteBuffer = (ByteBuffer) this.f8510a;
        if (byteBuffer.remaining() >= 1) {
            return (short) (byteBuffer.get() & 255);
        }
        throw new j();
    }

    @Override // g3.k
    public int c() {
        return b() | (b() << 8);
    }

    public IBinder d(String str) {
        Bundle extras;
        y8.c cVar = (y8.c) this.f8510a;
        IBinder binder = (IBinder) ((HashMap) cVar.f10811b).get(str);
        if (binder == null) {
            Context context = com.oplus.epona.a.a().j;
            if ("com.oplus.appplatform".equals(context.getPackageName())) {
                binder = (IBinder) b9.b.a().f2640a.get(str);
            } else {
                Bundle bundleCall = null;
                try {
                    Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://com.oplus.appplatform.dispatcher/find_transfer/" + str), null, null, null);
                    try {
                        if (cursorQuery == null) {
                            r9.a.b("Epona->ProviderUtils", "Get cursor null.", new Object[0]);
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            extras = null;
                        } else {
                            String[] strArr = z8.a.f11123b;
                            extras = cursorQuery.getExtras();
                            cursorQuery.close();
                        }
                    } catch (Throwable th) {
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (Exception e10) {
                    r9.a.b("Epona->ProviderUtils", "Get cursor Exception : " + e10, new Object[0]);
                    e10.printStackTrace();
                }
                if (extras == null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("com.oplus.epona.Dispatcher.TRANSFER_KEY", str);
                    try {
                        bundleCall = context.getContentResolver().call("com.oplus.appplatform.dispatcher", "com.oplus.epona.Dispatcher.FIND_TRANSFER", (String) null, bundle);
                    } catch (Exception unused) {
                        r9.a.b("Epona->ProviderUtils", "failed to call provider: com.oplus.appplatform.dispatcher", new Object[0]);
                    }
                    extras = bundleCall;
                }
                if (extras != null) {
                    binder = extras.getBinder("com.oplus.epona.Dispatcher.TRANSFER_VALUE");
                }
            }
            if (binder != null) {
                cVar.m(str, binder);
            } else {
                r9.a.b("Epona->DefaultTransferController", "Get remote binder null. ComponentName : %s", str);
            }
        }
        return binder;
    }

    public File f() {
        x xVar = (x) this.f8510a;
        xVar.getClass();
        File file = new File(xVar.f5236b.getCacheDir(), "anim_network_cache");
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public File g(String str, InputStream inputStream, a aVar) throws IOException {
        File file = new File(f(), e(str, aVar, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i7 = inputStream.read(bArr);
                    if (i7 == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        inputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i7);
                }
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            inputStream.close();
            throw th2;
        }
    }

    @Override // d3.t
    public s n(y yVar) {
        return new e3.a((y8.c) this.f8510a);
    }

    @Override // j0.r
    public boolean perform(View view, j0.j jVar) {
        DrawerLayout drawerLayout = (DrawerLayout) this.f8510a;
        if (!DrawerLayout.j(view) || drawerLayout.g(view) == 2) {
            return false;
        }
        drawerLayout.b(view);
        return true;
    }

    @Override // g3.k
    public long skip(long j) {
        ByteBuffer byteBuffer = (ByteBuffer) this.f8510a;
        int iMin = (int) Math.min(byteBuffer.remaining(), j);
        byteBuffer.position(byteBuffer.position() + iMin);
        return iMin;
    }

    public b(int i7) {
        switch (i7) {
            case 5:
                this.f8510a = new y8.c(6);
                break;
            case 8:
                this.f8510a = new ArrayList();
                break;
            case 12:
                this.f8510a = new Object();
                new Handler(Looper.getMainLooper(), new g(1, this));
                break;
            case 13:
                this.f8510a = new HashMap();
                new HashMap();
                break;
            default:
                this.f8510a = y8.c.b();
                break;
        }
    }

    public b(ByteBuffer byteBuffer) {
        this.f8510a = byteBuffer;
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
    }
}
