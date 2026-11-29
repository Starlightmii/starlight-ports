package k3;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import x1.b0;
import x2.k;
import z2.z;

/* JADX INFO: loaded from: classes.dex */
public final class a implements k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final w6.e f6490f = new w6.e(18);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final y8.c f6491g = new y8.c(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f6493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y8.c f6494c;
    public final w6.e d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q8.b f6495e;

    public a(Context context, ArrayList arrayList, a3.b bVar, a3.g gVar) {
        w6.e eVar = f6490f;
        this.f6492a = context.getApplicationContext();
        this.f6493b = arrayList;
        this.d = eVar;
        this.f6495e = new q8.b(9, bVar, gVar);
        this.f6494c = f6491g;
    }

    public static int d(w2.b bVar, int i7, int i10) {
        int iMin = Math.min(bVar.f9964g / i10, bVar.f9963f / i7);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            StringBuilder sbR = a0.c.r("Downsampling GIF, sampleSize: ", iMax, i7, ", target dimens: [", "x");
            sbR.append(i10);
            sbR.append("], actual dimens: [");
            sbR.append(bVar.f9963f);
            sbR.append("x");
            sbR.append(bVar.f9964g);
            sbR.append("]");
            Log.v("BufferGifDecoder", sbR.toString());
        }
        return iMax;
    }

    @Override // x2.k
    public final z a(Object obj, int i7, int i10, x2.i iVar) {
        w2.c cVar;
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        y8.c cVar2 = this.f6494c;
        synchronized (cVar2) {
            try {
                w2.c cVar3 = (w2.c) ((ArrayDeque) cVar2.f10811b).poll();
                if (cVar3 == null) {
                    cVar3 = new w2.c();
                }
                cVar = cVar3;
                cVar.f9969b = null;
                Arrays.fill(cVar.f9968a, (byte) 0);
                cVar.f9970c = new w2.b();
                cVar.d = 0;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                cVar.f9969b = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                cVar.f9969b.order(ByteOrder.LITTLE_ENDIAN);
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            return c(byteBuffer, i7, i10, cVar, iVar);
        } finally {
            this.f6494c.o(cVar);
        }
    }

    @Override // x2.k
    public final boolean b(Object obj, x2.i iVar) {
        return !((Boolean) iVar.c(i.f6530b)).booleanValue() && b0.u(this.f6493b, (ByteBuffer) obj) == ImageHeaderParser$ImageType.GIF;
    }

    /* JADX WARN: Undo finally extract visitor
    java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "this.second" is null
    	at jadx.core.utils.Pair.hashCode(Pair.java:35)
    	at java.base/java.util.HashMap.hash(HashMap.java:338)
    	at java.base/java.util.HashMap.getNode(HashMap.java:568)
    	at java.base/java.util.HashMap.containsKey(HashMap.java:594)
    	at jadx.core.dex.visitors.finaly.traverser.state.TraverserGlobalCommonState.hasBlocksBeenCached(TraverserGlobalCommonState.java:35)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.MergePathActivePathTraverserHandler.handle(MergePathActivePathTraverserHandler.java:174)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.AbstractActivePathTraverserHandler.process(AbstractActivePathTraverserHandler.java:19)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.processHandlerImplementations(TraverserController.java:43)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.advance(TraverserController.java:156)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.process(TraverserController.java:79)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.findCommonInsns(MarkFinallyVisitor.java:404)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.extractFinally(MarkFinallyVisitor.java:284)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.processTryBlock(MarkFinallyVisitor.java:202)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.visit(MarkFinallyVisitor.java:135)
     */
    public final i3.b c(ByteBuffer byteBuffer, int i7, int i10, w2.c cVar, x2.i iVar) {
        StringBuilder sb;
        int i11 = s3.i.f8868b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            w2.b bVarB = cVar.b();
            if (bVarB.f9961c > 0 && bVarB.f9960b == 0) {
                Bitmap.Config config = iVar.c(i.f6529a) == x2.a.f10405b ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                int iD = d(bVarB, i7, i10);
                w6.e eVar = this.d;
                q8.b bVar = this.f6495e;
                eVar.getClass();
                w2.d dVar = new w2.d(bVar, bVarB, byteBuffer, iD);
                dVar.c(config);
                dVar.f9979k = (dVar.f9979k + 1) % dVar.f9980l.f9961c;
                Bitmap bitmapB = dVar.b();
                if (bitmapB == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        sb = new StringBuilder("Decoded GIF from stream in ");
                        sb.append(s3.i.a(jElapsedRealtimeNanos));
                        Log.v("BufferGifDecoder", sb.toString());
                        return null;
                    }
                    return null;
                }
                i3.b bVar2 = new i3.b(new c(new b(new h(com.bumptech.glide.b.a(this.f6492a), dVar, i7, i10, bitmapB))), 1);
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + s3.i.a(jElapsedRealtimeNanos));
                }
                return bVar2;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                sb = new StringBuilder("Decoded GIF from stream in ");
                sb.append(s3.i.a(jElapsedRealtimeNanos));
                Log.v("BufferGifDecoder", sb.toString());
                return null;
            }
            return null;
        } catch (Throwable th) {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + s3.i.a(jElapsedRealtimeNanos));
            }
            throw th;
        }
    }
}
