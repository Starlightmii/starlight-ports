package a9;

import android.os.RemoteException;
import android.text.Editable;
import android.util.Log;
import b4.f;
import b4.h;
import b4.k;
import b4.v;
import com.coui.appcompat.input.COUILockScreenPwdInputLayout;
import com.coui.appcompat.input.COUILockScreenPwdInputView;
import com.coui.appcompat.poplist.COUIPopupMenuRootView;
import com.coui.appcompat.poplist.RoundFrameLayout;
import com.oplus.epona.Call$Callback;
import com.oplus.epona.Response;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Type;
import java.net.URL;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.internal.Util;
import org.apache.commons.compress.compressors.lz77support.AbstractLZ77CompressorInputStream;
import org.apache.commons.compress.compressors.lz77support.LZ77Compressor;
import org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream;
import org.apache.commons.compress.compressors.snappy.SnappyCompressorOutputStream;
import org.apache.commons.compress.utils.ByteUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOSupplier;
import org.apache.commons.io.function.IOTriConsumer;
import org.apache.commons.io.function.IOTriFunction;
import org.apache.commons.io.input.CharSequenceInputStream;
import org.apache.commons.io.input.SequenceReader;
import org.apache.commons.io.input.UncheckedBufferedReader;
import org.apache.commons.io.input.UncheckedFilterInputStream;
import org.apache.commons.io.input.UncheckedFilterReader;
import org.apache.commons.io.output.ThresholdingOutputStream;
import org.apache.commons.io.output.UncheckedFilterOutputStream;
import org.apache.commons.io.output.UnsynchronizedByteArrayOutputStream;
import org.apache.commons.lang3.Functions;
import org.apache.commons.lang3.reflect.TypeUtils;
import org.apache.commons.lang3.reflect.Typed;
import s4.x;
import x4.i0;
import x4.j;
import x4.l;
import x4.w;
import y3.c;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Call$Callback, h, ByteUtils.ByteSupplier, LZ77Compressor.Callback, IOSupplier, IOTriFunction, IOFunction, IOTriConsumer, Functions.FailableSupplier, Typed, x, v, EventListener.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f186b;

    public /* synthetic */ a(int i7, Object obj) {
        this.f185a = i7;
        this.f186b = obj;
    }

    @Override // org.apache.commons.io.function.IOTriConsumer
    public void accept(Object obj, Object obj2, Object obj3) throws IOException {
        int iIntValue = ((Integer) obj2).intValue();
        int iIntValue2 = ((Integer) obj3).intValue();
        ((UncheckedFilterOutputStream) this.f186b).lambda$write$3((byte[]) obj, iIntValue, iIntValue2);
    }

    @Override // org.apache.commons.io.function.IOFunction
    public Object apply(Object obj) {
        return IOUtils.lambda$toByteArray$1((UnsynchronizedByteArrayOutputStream) this.f186b, (ThresholdingOutputStream) obj);
    }

    @Override // okhttp3.EventListener.Factory
    public EventListener create(Call call) {
        return Util.asFactory$lambda$8((EventListener) this.f186b, call);
    }

    @Override // b4.h
    public void d(Object obj, float f2) {
        boolean z10 = k.f2568t;
        k kVar = (k) this.f186b;
        if (z10) {
            kVar.getClass();
            Log.d("COUIPressAnimatorUnit", "setProgress: " + f2);
        }
        kVar.f2571o = f2;
        kVar.f2572p = f2;
        y3.h hVar = kVar.f2570n;
        c cVar = kVar.f2558c;
        if (cVar != null) {
            cVar.d(hVar);
        }
    }

    public void e(Editable editable) {
        COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout = (COUILockScreenPwdInputLayout) this.f186b;
        COUILockScreenPwdInputView cOUILockScreenPwdInputView = cOUILockScreenPwdInputLayout.f3346f;
        if (cOUILockScreenPwdInputView.f3281c) {
            if (cOUILockScreenPwdInputView.getMinInputCount() <= editable.length()) {
                cOUILockScreenPwdInputLayout.f(true);
            } else {
                cOUILockScreenPwdInputLayout.f(false);
            }
            if (editable.length() > cOUILockScreenPwdInputLayout.f3346f.getMaxCount()) {
                cOUILockScreenPwdInputLayout.f3346f.getEditText().setText(editable.subSequence(0, cOUILockScreenPwdInputLayout.f3346f.getMaxCount()));
            }
        }
        x xVar = cOUILockScreenPwdInputLayout.f3348h;
        if (xVar != null) {
            ((a) xVar).e(editable);
        }
    }

    @Override // b4.v
    public void g(f fVar, boolean z10, float f2, float f10) {
        l lVar;
        i0 i0Var;
        switch (this.f185a) {
            case 21:
                w3.b bVar = (w3.b) this.f186b;
                synchronized (bVar) {
                    try {
                        if (bVar.f9997t != 3) {
                            return;
                        }
                        bVar.f9997t = 1;
                        bVar.t();
                        bVar.c();
                        v vVar = bVar.d;
                        if (vVar != null) {
                            vVar.g(fVar, z10, f2, f10);
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            default:
                w wVar = (w) this.f186b;
                if (z10) {
                    t8.a aVar = wVar.f10474q;
                    if (aVar == null || (lVar = ((COUIPopupMenuRootView) aVar.d).f3415s) == null) {
                        return;
                    }
                    j.d((j) ((r7.b) lVar).f8510a, false);
                    return;
                }
                if (f2 != 0.0f) {
                    t8.a aVar2 = wVar.f10474q;
                    if (aVar2 != null) {
                        aVar2.v();
                        return;
                    }
                    return;
                }
                RoundFrameLayout roundFrameLayout = wVar.f10472o;
                if (roundFrameLayout != null && (i0Var = wVar.f10470m) != null) {
                    roundFrameLayout.setPivotX(i0Var.r());
                    wVar.f10472o.setPivotY(wVar.f10470m.s());
                    wVar.l();
                }
                t8.a aVar3 = wVar.f10474q;
                if (aVar3 != null) {
                    aVar3.w();
                    return;
                }
                return;
        }
    }

    @Override // org.apache.commons.io.function.IOSupplier, org.apache.commons.lang3.Functions.FailableSupplier
    public Object get() {
        int i7 = this.f185a;
        Object obj = this.f186b;
        switch (i7) {
            case 8:
                return ((URL) obj).openStream();
            case 9:
            case 10:
            case 11:
            default:
                return ((Functions.FailableCallable) obj).call();
            case 12:
                return ((CharSequenceInputStream.Builder) obj).lambda$get$0();
            case 13:
                return ((SequenceReader) obj).nextReader();
            case 14:
                return ((UncheckedBufferedReader.Builder) obj).lambda$get$0();
            case 15:
                return ((UncheckedFilterInputStream.Builder) obj).lambda$get$0();
            case 16:
                return ((UncheckedFilterReader.Builder) obj).lambda$get$0();
        }
    }

    @Override // org.apache.commons.compress.utils.ByteUtils.ByteSupplier
    public int getAsByte() {
        int i7 = this.f185a;
        Object obj = this.f186b;
        switch (i7) {
            case 5:
                return ((AbstractLZ77CompressorInputStream) obj).readOneByte();
            default:
                return ((FramedSnappyCompressorInputStream) obj).readOneByte();
        }
    }

    @Override // org.apache.commons.lang3.reflect.Typed
    public Type getType() {
        return TypeUtils.lambda$wrap$0((Type) this.f186b);
    }

    @Override // com.oplus.epona.Call$Callback
    public void onReceive(Response response) {
        try {
            ((com.oplus.epona.f) this.f186b).onReceive(response);
        } catch (RemoteException e10) {
            r9.a.b("Epona->RemoteTransfer", "failed to asyncCall and exception is %s", e10.toString());
        }
    }

    @Override // org.apache.commons.compress.compressors.lz77support.LZ77Compressor.Callback
    public void accept(LZ77Compressor.Block block) throws IOException {
        ((SnappyCompressorOutputStream) this.f186b).lambda$new$0(block);
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public Object apply(Object obj, Object obj2, Object obj3) {
        int i7 = this.f185a;
        byte[] bArr = (byte[]) obj;
        int iIntValue = ((Integer) obj2).intValue();
        int iIntValue2 = ((Integer) obj3).intValue();
        Object obj4 = this.f186b;
        switch (i7) {
            case 9:
                return Integer.valueOf(((InputStream) obj4).read(bArr, iIntValue, iIntValue2));
            default:
                return Integer.valueOf(((RandomAccessFile) obj4).read(bArr, iIntValue, iIntValue2));
        }
    }
}
