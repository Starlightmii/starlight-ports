package x1;

import android.app.job.JobWorkItem;
import android.graphics.ImageDecoder;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.Spannable;
import android.text.SpannableString;
import androidx.cardview.widget.CardView;
import java.io.File;
import java.io.IOException;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.HashMap;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicReference;
import okio.Buffer;
import okio.ByteString;
import okio.Options;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public final class i implements androidx.emoji2.text.o, x2.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f10276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f10277c;

    public /* synthetic */ i(int i7, Object obj, Object obj2) {
        this.f10275a = i7;
        this.f10276b = obj;
        this.f10277c = obj2;
    }

    public static g3.a0 e(ImageDecoder.Source source, int i7, int i10, x2.i iVar) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new f3.b(i7, i10, iVar));
        if (drawableDecodeDrawable instanceof AnimatedImageDrawable) {
            return new g3.a0(2, (AnimatedImageDrawable) drawableDecodeDrawable);
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + drawableDecodeDrawable);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003a A[Catch: IOException -> 0x006b, TryCatch #0 {IOException -> 0x006b, blocks: (B:2:0x0000, B:3:0x000a, B:5:0x000d, B:7:0x001e, B:9:0x0026, B:21:0x0042, B:19:0x003a, B:20:0x003d, B:23:0x0047, B:24:0x004a, B:25:0x0059), top: B:30:0x0000 }] */
    public static i h(String... strArr) {
        String str;
        try {
            ByteString[] byteStringArr = new ByteString[strArr.length];
            Buffer buffer = new Buffer();
            for (int i7 = 0; i7 < strArr.length; i7++) {
                String str2 = strArr[i7];
                String[] strArr2 = t7.a.f9409e;
                buffer.writeByte(34);
                int length = str2.length();
                int i10 = 0;
                for (int i11 = 0; i11 < length; i11++) {
                    char cCharAt = str2.charAt(i11);
                    if (cCharAt < 128) {
                        str = strArr2[cCharAt];
                        if (str != null) {
                            if (i10 < i11) {
                                buffer.writeUtf8(str2, i10, i11);
                            }
                            buffer.writeUtf8(str);
                            i10 = i11 + 1;
                        }
                    } else {
                        if (cCharAt == 8232) {
                            str = "\\u2028";
                        } else if (cCharAt == 8233) {
                            str = "\\u2029";
                        }
                        if (i10 < i11) {
                            buffer.writeUtf8(str2, i10, i11);
                        }
                        buffer.writeUtf8(str);
                        i10 = i11 + 1;
                    }
                }
                if (i10 < length) {
                    buffer.writeUtf8(str2, i10, length);
                }
                buffer.writeByte(34);
                buffer.readByte();
                byteStringArr[i7] = buffer.readByteString();
            }
            return new i(12, (String[]) strArr.clone(), Options.of(byteStringArr));
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // x2.b
    public boolean a(Object obj, File file, x2.i iVar) {
        return ((g3.b) this.f10277c).a(new g3.d((a3.b) this.f10276b, ((BitmapDrawable) ((z2.z) obj).get()).getBitmap()), file, iVar);
    }

    @Override // androidx.emoji2.text.o
    public Object b() {
        return (androidx.emoji2.text.y) this.f10276b;
    }

    @Override // androidx.emoji2.text.o
    public boolean c(CharSequence charSequence, int i7, int i10, androidx.emoji2.text.w wVar) {
        if ((wVar.f1422c & 4) > 0) {
            return true;
        }
        if (((androidx.emoji2.text.y) this.f10276b) == null) {
            this.f10276b = new androidx.emoji2.text.y(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((w6.e) this.f10277c).getClass();
        ((androidx.emoji2.text.y) this.f10276b).setSpan(new androidx.emoji2.text.x(wVar), i7, i10, 33);
        return true;
    }

    public q8.b d() {
        q8.b bVar = new q8.b(this);
        if (((X509Certificate) bVar.f8474c) != null) {
            return bVar;
        }
        throw new k2.c("The endCertificate has not been set, please set the endCertificate");
    }

    public boolean equals(Object obj) {
        switch (this.f10275a) {
            case 10:
                if (!(obj instanceof h0.b)) {
                    return false;
                }
                h0.b bVar = (h0.b) obj;
                Object obj2 = bVar.f6115a;
                String str = (String) this.f10277c;
                if (obj2 != str && (obj2 == null || !obj2.equals(str))) {
                    return false;
                }
                String str2 = (String) this.f10276b;
                Object obj3 = bVar.f6116b;
                return obj3 == str2 || (obj3 != null && obj3.equals(str2));
            default:
                return super.equals(obj);
        }
    }

    public String f(x2.f fVar) {
        String str;
        synchronized (((s3.k) this.f10276b)) {
            str = (String) ((s3.k) this.f10276b).a(fVar);
        }
        if (str == null) {
            b3.h hVar = (b3.h) ((t8.a) this.f10277c).c();
            try {
                fVar.b(hVar.f2537a);
                byte[] bArrDigest = hVar.f2537a.digest();
                char[] cArr = s3.o.f8880b;
                synchronized (cArr) {
                    for (int i7 = 0; i7 < bArrDigest.length; i7++) {
                        byte b10 = bArrDigest[i7];
                        int i10 = i7 * 2;
                        char[] cArr2 = s3.o.f8879a;
                        cArr[i10] = cArr2[(b10 & 255) >>> 4];
                        cArr[i10 + 1] = cArr2[b10 & 15];
                    }
                    str = new String(cArr);
                }
                ((t8.a) this.f10277c).E(hVar);
            } catch (Throwable th) {
                ((t8.a) this.f10277c).E(hVar);
                throw th;
            }
        }
        synchronized (((s3.k) this.f10276b)) {
            ((s3.k) this.f10276b).d(fVar, str);
        }
        return str;
    }

    public boolean g() {
        Date date = (Date) this.f10277c;
        return date != null && System.currentTimeMillis() > date.getTime();
    }

    public int hashCode() {
        switch (this.f10275a) {
            case 10:
                String str = (String) this.f10277c;
                int iHashCode = str == null ? 0 : str.hashCode();
                String str2 = (String) this.f10276b;
                return iHashCode ^ (str2 != null ? str2.hashCode() : 0);
            default:
                return super.hashCode();
        }
    }

    @Override // x2.l
    public int i(x2.i iVar) {
        return 2;
    }

    public void j(f0.f fVar) {
        int i7 = fVar.f5649b;
        Handler handler = (Handler) this.f10277c;
        com.coui.appcompat.progressbar.q qVar = (com.coui.appcompat.progressbar.q) this.f10276b;
        if (i7 == 0) {
            handler.post(new a8.k(qVar, fVar.f5648a, 11, false));
        } else {
            handler.post(new a8.c(i7, 7, qVar));
        }
    }

    public void k(X509Certificate x509Certificate) {
        if (new Object[]{x509Certificate}[0] == null) {
            throw new k2.c("The setting parameter cannot be null");
        }
        this.f10277c = x509Certificate;
    }

    public void l(int i7, int i10, int i11, int i12) {
        CardView cardView = (CardView) this.f10277c;
        cardView.d.set(i7, i10, i11, i12);
        Rect rect = cardView.f907c;
        super/*android.view.View*/.setPadding(i7 + rect.left, i10 + rect.top, i11 + rect.right, i12 + rect.bottom);
    }

    public String toString() {
        switch (this.f10275a) {
            case 10:
                StringBuilder sb = new StringBuilder("Pair{");
                sb.append(this.f10277c);
                sb.append(StringUtils.SPACE);
                sb.append(this.f10276b);
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public i(b2.d dVar) {
        this.f10275a = 0;
        this.f10276b = dVar;
        this.f10277c = dVar.f2455q;
    }

    public i(int i7) {
        this.f10275a = i7;
        switch (i7) {
            case 7:
                this.f10276b = null;
                this.f10277c = null;
                break;
            case 9:
                this.f10276b = new AtomicReference();
                this.f10277c = new l.b();
                break;
            case 10:
                break;
            case 14:
                this.f10276b = new Stack();
                this.f10277c = new y8.a(this);
                break;
            default:
                this.f10276b = new s3.k(1000L);
                this.f10277c = t3.c.a(10, new r2.b(8));
                break;
        }
    }

    public i(w6.e eVar) {
        this.f10275a = 3;
        this.f10276b = new HashMap();
        this.f10277c = eVar;
    }

    public i(w.h hVar, JobWorkItem jobWorkItem) {
        this.f10275a = 13;
        this.f10277c = hVar;
        this.f10276b = jobWorkItem;
    }

    public i(CardView cardView) {
        this.f10275a = 8;
        this.f10277c = cardView;
    }
}
