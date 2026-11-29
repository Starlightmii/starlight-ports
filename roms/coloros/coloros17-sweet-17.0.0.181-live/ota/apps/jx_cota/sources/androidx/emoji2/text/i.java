package androidx.emoji2.text;

import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public final class i {
    public static final Object j = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile i f1383k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantReadWriteLock f1384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l.c f1385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f1386c;
    public final Handler d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f1387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f1388f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final w6.e f1389g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1390h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f1391i;

    public i(r rVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f1384a = reentrantReadWriteLock;
        this.f1386c = 3;
        h hVar = (h) rVar.f1381b;
        this.f1388f = hVar;
        int i7 = rVar.f1380a;
        this.f1390h = i7;
        this.f1391i = (c) rVar.f1382c;
        this.d = new Handler(Looper.getMainLooper());
        this.f1385b = new l.c(0);
        this.f1389g = new w6.e(2);
        e eVar = new e(this);
        this.f1387e = eVar;
        reentrantReadWriteLock.writeLock().lock();
        if (i7 == 0) {
            try {
                this.f1386c = 0;
            } catch (Throwable th) {
                this.f1384a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                hVar.a(new d(eVar));
            } catch (Throwable th2) {
                d(th2);
            }
        }
    }

    public static i a() {
        i iVar;
        synchronized (j) {
            try {
                iVar = f1383k;
                if (!(iVar != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iVar;
    }

    public final int b() {
        this.f1384a.readLock().lock();
        try {
            return this.f1386c;
        } finally {
            this.f1384a.readLock().unlock();
        }
    }

    public final void c() {
        if (!(this.f1390h == 1)) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        }
        if (b() == 1) {
            return;
        }
        this.f1384a.writeLock().lock();
        try {
            if (this.f1386c == 0) {
                this.f1384a.writeLock().unlock();
                return;
            }
            this.f1386c = 0;
            this.f1384a.writeLock().unlock();
            e eVar = this.f1387e;
            i iVar = eVar.f1377a;
            try {
                iVar.f1388f.a(new d(eVar));
            } catch (Throwable th) {
                iVar.d(th);
            }
        } catch (Throwable th2) {
            this.f1384a.writeLock().unlock();
            throw th2;
        }
    }

    public final void d(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f1384a.writeLock().lock();
        try {
            this.f1386c = 2;
            arrayList.addAll(this.f1385b);
            this.f1385b.clear();
            this.f1384a.writeLock().unlock();
            this.d.post(new a8.c(arrayList, this.f1386c, th));
        } catch (Throwable th2) {
            this.f1384a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x009f A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:32:0x005a, B:35:0x005f, B:37:0x0063, B:39:0x0070, B:46:0x008f, B:48:0x0099, B:50:0x009c, B:52:0x009f, B:54:0x00af, B:55:0x00b2), top: B:94:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00af A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:32:0x005a, B:35:0x005f, B:37:0x0063, B:39:0x0070, B:46:0x008f, B:48:0x0099, B:50:0x009c, B:52:0x009f, B:54:0x00af, B:55:0x00b2), top: B:94:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:85:0x0104  */
    public final CharSequence e(CharSequence charSequence, int i7, int i10) throws Throwable {
        Throwable th;
        CharSequence charSequence2;
        int i11;
        int i12;
        x[] xVarArr;
        int spanStart;
        if (!(b() == 1)) {
            throw new IllegalStateException("Not initialized yet");
        }
        if (i7 < 0) {
            throw new IllegalArgumentException("start cannot be negative");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("end cannot be negative");
        }
        x1.d.c("start should be <= than end", i7 <= i10);
        y yVar = null;
        if (charSequence == null) {
            return null;
        }
        x1.d.c("start should be < than charSequence length", i7 <= charSequence.length());
        x1.d.c("end should be < than charSequence length", i10 <= charSequence.length());
        if (charSequence.length() == 0 || i7 == i10) {
            return charSequence;
        }
        t8.a aVar = this.f1387e.f1378b;
        aVar.getClass();
        boolean z10 = charSequence instanceof v;
        if (z10) {
            ((v) charSequence).a();
        }
        if (z10) {
            yVar = new y((Spannable) charSequence);
            if (yVar != null) {
                for (x xVar : xVarArr) {
                    spanStart = yVar.f1428b.getSpanStart(xVar);
                    int spanEnd = yVar.f1428b.getSpanEnd(xVar);
                    if (spanStart != i10) {
                        yVar.removeSpan(xVar);
                    }
                    i7 = Math.min(spanStart, i7);
                    i10 = Math.max(spanEnd, i10);
                }
            }
            i11 = i7;
            i12 = i10;
            if (i11 != i12) {
                charSequence2 = charSequence;
                if (!z10) {
                    return charSequence2;
                }
            } else {
                charSequence2 = charSequence;
                if (!z10) {
                    return charSequence2;
                }
            }
            ((v) charSequence2).b();
            return charSequence2;
        }
        try {
            if (charSequence instanceof Spannable) {
                try {
                    yVar = new y((Spannable) charSequence);
                } catch (Throwable th2) {
                    th = th2;
                    charSequence2 = charSequence;
                    th = th;
                    if (!z10) {
                        throw th;
                    }
                    ((v) charSequence2).b();
                    throw th;
                }
            } else if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i7 - 1, i10 + 1, x.class) <= i10) {
                yVar = new y();
                yVar.f1427a = false;
                yVar.f1428b = new SpannableString(charSequence);
            }
            if (yVar != null && (xVarArr = (x[]) yVar.f1428b.getSpans(i7, i10, x.class)) != null && xVarArr.length > 0) {
                while (i < r4) {
                    spanStart = yVar.f1428b.getSpanStart(xVar);
                    int spanEnd2 = yVar.f1428b.getSpanEnd(xVar);
                    if (spanStart != i10) {
                        yVar.removeSpan(xVar);
                    }
                    i7 = Math.min(spanStart, i7);
                    i10 = Math.max(spanEnd2, i10);
                }
            }
            i11 = i7;
            i12 = i10;
            if (i11 != i12 || i11 >= charSequence.length()) {
                charSequence2 = charSequence;
                if (!z10) {
                    return charSequence2;
                }
            } else {
                try {
                    charSequence2 = charSequence;
                    try {
                        y yVar2 = (y) aVar.C(charSequence2, i11, i12, Integer.MAX_VALUE, false, new x1.i(1, yVar, (w6.e) aVar.f9424b));
                        if (yVar2 != null) {
                            Spannable spannable = yVar2.f1428b;
                            if (z10) {
                                ((v) charSequence2).b();
                            }
                            return spannable;
                        }
                        if (!z10) {
                            return charSequence2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        if (!z10) {
                            throw th;
                        }
                        ((v) charSequence2).b();
                        throw th;
                    }
                } catch (Throwable th4) {
                    charSequence2 = charSequence;
                    th = th4;
                }
            }
            ((v) charSequence2).b();
            return charSequence2;
        } catch (Throwable th5) {
            th = th5;
            charSequence2 = charSequence;
        }
        if (!z10) {
            throw th;
        }
        ((v) charSequence2).b();
        throw th;
    }

    public final void f(g gVar) {
        x1.d.f(gVar, "initCallback cannot be null");
        this.f1384a.writeLock().lock();
        try {
            if (this.f1386c == 1 || this.f1386c == 2) {
                this.d.post(new a8.c(Arrays.asList(gVar), this.f1386c, (Throwable) null));
            } else {
                this.f1385b.add(gVar);
            }
        } finally {
            this.f1384a.writeLock().unlock();
        }
    }
}
