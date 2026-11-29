package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.util.Pair;
import com.airbnb.lottie.network.FileExtension;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.nf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CallableC0402nf implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ CallableC0402nf(Context context, String str, String str2, int i) {
        this.a = i;
        this.b = context;
        this.c = str;
        this.d = str2;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x009f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v16, types: [com.oplus.systemui.plugins.r8.Ff, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v17, types: [com.oplus.systemui.plugins.r8.Ff] */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v9 */
    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        C0346lf c0346lf;
        Throwable th;
        Exception exc;
        boolean z;
        C0346lf c0346lf2;
        Pair pair;
        Ff ffF;
        Vg vg;
        switch (this.a) {
            case 0:
                Context context = this.b;
                String str = this.c;
                String str2 = this.d;
                Wg wg = AbstractC0594uc.a;
                if (wg == null) {
                    synchronized (Wg.class) {
                        try {
                            wg = AbstractC0594uc.a;
                            if (wg == null) {
                                Context applicationContext = context.getApplicationContext();
                                Vg vg2 = AbstractC0594uc.b;
                                if (vg2 == null) {
                                    synchronized (Vg.class) {
                                        try {
                                            vg = AbstractC0594uc.b;
                                            if (vg == null) {
                                                vg = new Vg(0, new com.oplus.systemui.livealert.seedling.source.e(applicationContext));
                                                AbstractC0594uc.b = vg;
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                        break;
                                    }
                                    vg2 = vg;
                                }
                                wg = new Wg(vg2, new C0730z8(0));
                                AbstractC0594uc.a = wg;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
                Wg wg2 = wg;
                ?? ff = 2;
                C0702y8 c0702y8 = null;
                if (str2 != null) {
                    try {
                        File fileI = ((Vg) wg2.c).i(str);
                        if (fileI == null) {
                            pair = null;
                        } else {
                            FileInputStream fileInputStream = new FileInputStream(fileI);
                            FileExtension fileExtension = fileI.getAbsolutePath().endsWith(".zip") ? FileExtension.ZIP : fileI.getAbsolutePath().endsWith(".gz") ? FileExtension.GZIP : FileExtension.JSON;
                            fileI.getAbsolutePath();
                            AbstractC0068bf.a();
                            pair = new Pair(fileExtension, fileInputStream);
                        }
                    } catch (FileNotFoundException unused) {
                    }
                    if (pair == null) {
                        c0346lf = null;
                    } else {
                        FileExtension fileExtension2 = (FileExtension) pair.first;
                        InputStream inputStream = (InputStream) pair.second;
                        int iOrdinal = fileExtension2.ordinal();
                        if (iOrdinal == 1) {
                            ffF = AbstractC0486qf.f(context, new ZipInputStream(inputStream), str2);
                        } else if (iOrdinal != 2) {
                            ffF = AbstractC0486qf.c(inputStream, str2);
                        } else {
                            try {
                                ffF = AbstractC0486qf.c(new GZIPInputStream(inputStream), str2);
                            } catch (IOException e) {
                                ffF = new Ff(e);
                            }
                        }
                        c0346lf = ffF.a;
                        if (c0346lf == null) {
                            c0346lf = null;
                        }
                    }
                    break;
                } else {
                    c0346lf = null;
                }
                if (c0346lf != null) {
                    ff = new Ff(c0346lf);
                } else {
                    AbstractC0068bf.a();
                    AbstractC0068bf.a();
                    try {
                        try {
                            C0702y8 c0702y8F = C0730z8.f(str);
                            HttpURLConnection httpURLConnection = c0702y8F.b;
                            try {
                                try {
                                    z = httpURLConnection.getResponseCode() / 100 == 2;
                                } catch (IOException unused2) {
                                }
                                try {
                                    if (z) {
                                        Ff ffI = wg2.i(context, str, httpURLConnection.getInputStream(), httpURLConnection.getContentType(), str2);
                                        C0346lf c0346lf3 = ffI.a;
                                        AbstractC0068bf.a();
                                        c0702y8F.close();
                                        ff = ffI;
                                    } else {
                                        Ff ff2 = new Ff(new IllegalArgumentException(c0702y8F.a()));
                                        c0702y8F.close();
                                        ff = ff2;
                                    }
                                } catch (IOException e2) {
                                    AbstractC0068bf.c("LottieFetchResult close failed ", e2);
                                }
                                break;
                            } catch (Exception e3) {
                                exc = e3;
                                c0702y8 = c0702y8F;
                                Ff ff3 = new Ff(exc);
                                if (c0702y8 != null) {
                                    try {
                                        c0702y8.close();
                                    } catch (IOException e4) {
                                        AbstractC0068bf.c("LottieFetchResult close failed ", e4);
                                    }
                                }
                                ff = ff3;
                                break;
                            } catch (Throwable th4) {
                                th = th4;
                                c0702y8 = c0702y8F;
                                if (c0702y8 == null) {
                                    throw th;
                                }
                                try {
                                    c0702y8.close();
                                    throw th;
                                } catch (IOException e5) {
                                    AbstractC0068bf.c("LottieFetchResult close failed ", e5);
                                    throw th;
                                }
                            }
                        } catch (Exception e6) {
                            exc = e6;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
                if (str2 != null && (c0346lf2 = ff.a) != null) {
                    C0374mf.b.a.b(str2, c0346lf2);
                }
                return ff;
            default:
                return AbstractC0486qf.b(this.b, this.c, this.d);
        }
    }
}
