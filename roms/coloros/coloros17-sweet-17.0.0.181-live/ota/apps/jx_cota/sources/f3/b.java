package f3;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.util.Log;
import android.util.Size;
import g3.m;
import g3.o;
import g3.u;
import x2.h;
import x2.i;
import x2.j;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ImageDecoder.OnHeaderDecodedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f5660a = u.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5662c;
    public final x2.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f5663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f5664f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j f5665g;

    public b(int i7, int i10, i iVar) {
        this.f5661b = i7;
        this.f5662c = i10;
        this.d = (x2.a) iVar.c(o.f6028f);
        this.f5663e = (m) iVar.c(m.f6025g);
        h hVar = o.f6031i;
        this.f5664f = iVar.c(hVar) != null && ((Boolean) iVar.c(hVar)).booleanValue();
        this.f5665g = (j) iVar.c(o.f6029g);
    }

    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        u uVar = this.f5660a;
        int width = this.f5661b;
        int height = this.f5662c;
        if (uVar.b(width, height, this.f5664f, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.d == x2.a.f10405b) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new a());
        Size size = imageInfo.getSize();
        if (width == Integer.MIN_VALUE) {
            width = size.getWidth();
        }
        if (height == Integer.MIN_VALUE) {
            height = size.getHeight();
        }
        float fB = this.f5663e.b(size.getWidth(), size.getHeight(), width, height);
        int iRound = Math.round(size.getWidth() * fB);
        int iRound2 = Math.round(size.getHeight() * fB);
        if (Log.isLoggable("ImageDecoder", 2)) {
            Log.v("ImageDecoder", "Resizing from [" + size.getWidth() + "x" + size.getHeight() + "] to [" + iRound + "x" + iRound2 + "] scaleFactor: " + fB);
        }
        imageDecoder.setTargetSize(iRound, iRound2);
        j jVar = this.f5665g;
        if (jVar != null) {
            imageDecoder.setTargetColorSpace(ColorSpace.get((jVar == j.f10414a && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
        }
    }
}
