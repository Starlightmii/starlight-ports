package g3;

import android.graphics.Bitmap;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.util.Log;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import r8.n0;

/* JADX INFO: loaded from: classes.dex */
public final class f0 implements x2.k {
    public static final x2.h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final x2.h f6010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final w6.e f6011f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f6012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a3.b f6013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w6.e f6014c = f6011f;

    static {
        n0 n0Var = new n0();
        n0Var.f8585a = ByteBuffer.allocate(8);
        d = new x2.h("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, n0Var);
        f6010e = new x2.h("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new y8.c(9));
        f6011f = new w6.e(16);
        Collections.unmodifiableList(Arrays.asList("TP1A", "TD1A.220804.031"));
    }

    public f0(a3.b bVar, d0 d0Var) {
        this.f6013b = bVar;
        this.f6012a = d0Var;
    }

    @Override // x2.k
    public final z2.z a(Object obj, int i7, int i10, x2.i iVar) throws IOException {
        long jLongValue = ((Long) iVar.c(d)).longValue();
        if (jLongValue < 0 && jLongValue != -1) {
            throw new IllegalArgumentException(okio.a.j("Requested frame must be non-negative, or DEFAULT_FRAME, given: ", jLongValue));
        }
        Integer num = (Integer) iVar.c(f6010e);
        if (num == null) {
            num = 2;
        }
        m mVar = (m) iVar.c(m.f6025g);
        if (mVar == null) {
            mVar = m.f6024f;
        }
        m mVar2 = mVar;
        this.f6014c.getClass();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            this.f6012a.m(mediaMetadataRetriever, obj);
            return d.b(this.f6013b, c(obj, mediaMetadataRetriever, jLongValue, num.intValue(), i7, i10, mVar2));
        } finally {
            mediaMetadataRetriever.close();
        }
    }

    @Override // x2.k
    public final boolean b(Object obj, x2.i iVar) {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x00df  */
    public final Bitmap c(Object obj, MediaMetadataRetriever mediaMetadataRetriever, long j, int i7, int i10, int i11, m mVar) {
        int i12;
        int i13;
        int i14;
        MediaExtractor mediaExtractor;
        String str = Build.DEVICE;
        Bitmap frameAtTime = null;
        if (str != null && str.matches(".+_cheets|cheets_.+")) {
            try {
                if ("video/webm".equals(mediaMetadataRetriever.extractMetadata(12))) {
                    mediaExtractor = new MediaExtractor();
                    try {
                        this.f6012a.q(mediaExtractor, obj);
                        int trackCount = mediaExtractor.getTrackCount();
                        for (int i15 = 0; i15 < trackCount; i15++) {
                            if ("video/x-vnd.on2.vp8".equals(mediaExtractor.getTrackFormat(i15).getString("mime"))) {
                                mediaExtractor.release();
                                throw new IllegalStateException("Cannot decode VP8 video on CrOS.");
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            if (Log.isLoggable("VideoDecoder", 3)) {
                                Log.d("VideoDecoder", "Exception trying to extract track info for a webm video on CrOS.", th);
                            }
                            if (mediaExtractor != null) {
                            }
                            if (i10 != Integer.MIN_VALUE) {
                                try {
                                    i12 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
                                    i13 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
                                    i14 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
                                    if (i14 != 90) {
                                        i13 = i12;
                                        i12 = i13;
                                    } else {
                                        i13 = i12;
                                        i12 = i13;
                                    }
                                    float fB = mVar.b(i12, i13, i10, i11);
                                    frameAtTime = mediaMetadataRetriever.getScaledFrameAtTime(j, i7, Math.round(i12 * fB), Math.round(fB * i13));
                                } catch (Throwable th2) {
                                    if (Log.isLoggable("VideoDecoder", 3)) {
                                        Log.d("VideoDecoder", "Exception trying to decode a scaled frame on oreo+, falling back to a fullsize frame", th2);
                                    }
                                }
                            }
                            if (frameAtTime == null) {
                                frameAtTime = mediaMetadataRetriever.getFrameAtTime(j, i7);
                            }
                            Build.MODEL.startsWith("Pixel");
                            if (frameAtTime != null) {
                                return frameAtTime;
                            }
                            throw new e0("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
                        } catch (Throwable th3) {
                            if (mediaExtractor != null) {
                                mediaExtractor.release();
                            }
                            throw th3;
                        }
                    }
                    mediaExtractor.release();
                }
            } catch (Throwable th4) {
                th = th4;
                mediaExtractor = null;
            }
        }
        if (i10 != Integer.MIN_VALUE && i11 != Integer.MIN_VALUE && mVar != m.f6023e) {
            i12 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            i13 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            i14 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (i14 != 90 || i14 == 270) {
                i13 = i12;
                i12 = i13;
            }
            float fB2 = mVar.b(i12, i13, i10, i11);
            frameAtTime = mediaMetadataRetriever.getScaledFrameAtTime(j, i7, Math.round(i12 * fB2), Math.round(fB2 * i13));
        }
        if (frameAtTime == null) {
            frameAtTime = mediaMetadataRetriever.getFrameAtTime(j, i7);
        }
        Build.MODEL.startsWith("Pixel");
        if (frameAtTime != null) {
            return frameAtTime;
        }
        throw new e0("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
    }
}
