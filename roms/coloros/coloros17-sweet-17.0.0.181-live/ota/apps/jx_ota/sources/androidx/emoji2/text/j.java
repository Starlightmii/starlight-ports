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
public final class j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object f1557i = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile j f1558j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantReadWriteLock f1559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k.c f1560b;
    public volatile int c;
    public final Handler d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f1561e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f1562f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1563g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f1564h;

    public j(r rVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f1559a = reentrantReadWriteLock;
        this.c = 3;
        i iVar = (i) rVar.f1554b;
        this.f1562f = iVar;
        int i9 = rVar.f1553a;
        this.f1563g = i9;
        this.f1564h = (c) rVar.c;
        this.d = new Handler(Looper.getMainLooper());
        this.f1560b = new k.c(0);
        e eVar = new e(this);
        this.f1561e = eVar;
        reentrantReadWriteLock.writeLock().lock();
        if (i9 == 0) {
            try {
                this.c = 0;
            } catch (Throwable th) {
                this.f1559a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                iVar.a(new d(eVar));
            } catch (Throwable th2) {
                d(th2);
            }
        }
    }

    public static j a() {
        j jVar;
        synchronized (f1557i) {
            try {
                jVar = f1558j;
                if (!(jVar != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return jVar;
    }

    public final int b() {
        this.f1559a.readLock().lock();
        try {
            return this.c;
        } finally {
            this.f1559a.readLock().unlock();
        }
    }

    public final void c() {
        if (!(this.f1563g == 1)) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        }
        if (b() == 1) {
            return;
        }
        this.f1559a.writeLock().lock();
        try {
            if (this.c == 0) {
                this.f1559a.writeLock().unlock();
                return;
            }
            this.c = 0;
            this.f1559a.writeLock().unlock();
            e eVar = this.f1561e;
            j jVar = eVar.f1551a;
            try {
                jVar.f1562f.a(new d(eVar));
            } catch (Throwable th) {
                jVar.d(th);
            }
        } catch (Throwable th2) {
            this.f1559a.writeLock().unlock();
            throw th2;
        }
    }

    public final void d(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f1559a.writeLock().lock();
        try {
            this.c = 2;
            arrayList.addAll(this.f1560b);
            this.f1560b.clear();
            this.f1559a.writeLock().unlock();
            this.d.post(new h(arrayList, this.c, th));
        } catch (Throwable th2) {
            this.f1559a.writeLock().unlock();
            throw th2;
        }
    }

    public final CharSequence e(CharSequence charSequence, int i9, int i10) {
        int iCharCount;
        v[] vVarArr;
        if (!(b() == 1)) {
            throw new IllegalStateException("Not initialized yet");
        }
        if (i9 < 0) {
            throw new IllegalArgumentException("start cannot be negative");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("end cannot be negative");
        }
        v6.a.f("start should be <= than end", i9 <= i10);
        w wVar = null;
        if (charSequence == null) {
            return null;
        }
        v6.a.f("start should be < than charSequence length", i9 <= charSequence.length());
        v6.a.f("end should be < than charSequence length", i10 <= charSequence.length());
        if (charSequence.length() == 0 || i9 == i10) {
            return charSequence;
        }
        a8.d dVar = this.f1561e.f1552b;
        dVar.getClass();
        boolean z10 = charSequence instanceof u;
        if (z10) {
            ((u) charSequence).a();
        }
        if (z10) {
            wVar = new w((Spannable) charSequence);
        } else {
            try {
                if (charSequence instanceof Spannable) {
                    wVar = new w((Spannable) charSequence);
                } else if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i9 - 1, i10 + 1, v.class) <= i10) {
                    wVar = new w(charSequence);
                }
            } finally {
                if (z10) {
                    ((u) charSequence).b();
                }
            }
        }
        if (wVar != null && (vVarArr = (v[]) wVar.f1591b.getSpans(i9, i10, v.class)) != null && vVarArr.length > 0) {
            for (v vVar : vVarArr) {
                int spanStart = wVar.f1591b.getSpanStart(vVar);
                int spanEnd = wVar.f1591b.getSpanEnd(vVar);
                if (spanStart != i10) {
                    wVar.removeSpan(vVar);
                }
                i9 = Math.min(spanStart, i9);
                i10 = Math.max(spanEnd, i10);
            }
        }
        if (i9 != i10 && i9 < charSequence.length()) {
            s sVar = (s) ((cb.a) dVar.f167b).c;
            p pVar = new p();
            pVar.f1572a = 1;
            pVar.d = sVar;
            pVar.f1574e = sVar;
            int iCodePointAt = Character.codePointAt(charSequence, i9);
            int i11 = 0;
            w wVar2 = wVar;
            loop1: while (true) {
                iCharCount = i9;
                while (true) {
                    if (i9 >= i10 || i11 >= Integer.MAX_VALUE) {
                        break loop1;
                    }
                    int iA = pVar.a(iCodePointAt);
                    if (iA == 1) {
                        iCharCount += Character.charCount(Character.codePointAt(charSequence, iCharCount));
                        if (iCharCount < i10) {
                            iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                        }
                        i9 = iCharCount;
                    } else if (iA == 2) {
                        i9 += Character.charCount(iCodePointAt);
                        if (i9 < i10) {
                            iCodePointAt = Character.codePointAt(charSequence, i9);
                        }
                    } else if (iA != 3) {
                    }
                }
                if (!dVar.r(charSequence, iCharCount, i9, ((s) pVar.f1575f).f1583b)) {
                    if (wVar2 == null) {
                        wVar2 = new w((Spannable) new SpannableString(charSequence));
                    }
                    wVar2.setSpan(new v(((s) pVar.f1575f).f1583b), iCharCount, i9, 33);
                    i11++;
                }
            }
            if (pVar.f1572a == 2 && ((s) pVar.f1574e).f1583b != null && ((pVar.c > 1 || pVar.c()) && i11 < Integer.MAX_VALUE && !dVar.r(charSequence, iCharCount, i9, ((s) pVar.f1574e).f1583b))) {
                if (wVar2 == null) {
                    wVar2 = new w(charSequence);
                }
                wVar2.setSpan(new v(((s) pVar.f1574e).f1583b), iCharCount, i9, 33);
            }
            if (wVar2 != null) {
                return wVar2.f1591b;
            }
            if (!z10) {
                return charSequence;
            }
        } else if (!z10) {
            return charSequence;
        }
        return charSequence;
    }

    public final void f(g gVar) {
        v6.a.h(gVar, "initCallback cannot be null");
        this.f1559a.writeLock().lock();
        try {
            if (this.c == 1 || this.c == 2) {
                this.d.post(new h(Arrays.asList(gVar), this.c, (Throwable) null));
            } else {
                this.f1560b.add(gVar);
            }
        } finally {
            this.f1559a.writeLock().unlock();
        }
    }
}
