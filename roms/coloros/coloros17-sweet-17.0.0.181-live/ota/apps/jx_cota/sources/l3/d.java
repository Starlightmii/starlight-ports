package l3;

import com.google.android.material.datepicker.u;
import g3.a0;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;
import k3.h;
import x2.i;
import z2.z;

/* JADX INFO: loaded from: classes.dex */
public final class d implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f6950b = new d(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6951a;

    public /* synthetic */ d(int i7) {
        this.f6951a = i7;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0056  */
    @Override // l3.a
    public final z a(z zVar, i iVar) {
        u uVar;
        byte[] bArrArray;
        switch (this.f6951a) {
            default:
                ByteBuffer byteBufferAsReadOnlyBuffer = ((h) ((k3.c) zVar.get()).f6498a.f6497b).f6515a.d.asReadOnlyBuffer();
                AtomicReference atomicReference = s3.b.f8857a;
                if (byteBufferAsReadOnlyBuffer.isReadOnly() || !byteBufferAsReadOnlyBuffer.hasArray()) {
                    uVar = null;
                } else {
                    byte[] bArrArray2 = byteBufferAsReadOnlyBuffer.array();
                    int iArrayOffset = byteBufferAsReadOnlyBuffer.arrayOffset();
                    int iLimit = byteBufferAsReadOnlyBuffer.limit();
                    uVar = new u();
                    uVar.f4484c = bArrArray2;
                    uVar.f4482a = iArrayOffset;
                    uVar.f4483b = iLimit;
                }
                if (uVar == null || uVar.f4482a != 0) {
                    ByteBuffer byteBufferAsReadOnlyBuffer2 = byteBufferAsReadOnlyBuffer.asReadOnlyBuffer();
                    byte[] bArr = new byte[byteBufferAsReadOnlyBuffer2.limit()];
                    byteBufferAsReadOnlyBuffer2.get(bArr);
                    bArrArray = bArr;
                } else {
                    if (uVar.f4483b == ((byte[]) uVar.f4484c).length) {
                        bArrArray = byteBufferAsReadOnlyBuffer.array();
                    } else {
                        ByteBuffer byteBufferAsReadOnlyBuffer3 = byteBufferAsReadOnlyBuffer.asReadOnlyBuffer();
                        byte[] bArr2 = new byte[byteBufferAsReadOnlyBuffer3.limit()];
                        byteBufferAsReadOnlyBuffer3.get(bArr2);
                        bArrArray = bArr2;
                    }
                }
                zVar = new a0(bArrArray);
            case 0:
                return zVar;
        }
    }
}
