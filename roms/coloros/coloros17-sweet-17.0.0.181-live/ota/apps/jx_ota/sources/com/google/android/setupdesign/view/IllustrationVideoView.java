package com.google.android.setupdesign.view;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Animatable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import com.google.android.setupdesign.R$styleable;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(14)
public class IllustrationVideoView extends TextureView implements Animatable, TextureView.SurfaceTextureListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnInfoListener, MediaPlayer.OnErrorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f5982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MediaPlayer f5983b;
    public int c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Surface f5984e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5985f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5986g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5987h;

    public IllustrationVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5982a = 1.0f;
        this.c = 0;
        this.f5986g = 0;
        this.f5987h = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SudIllustrationVideoView);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SudIllustrationVideoView_sudVideo, 0);
        typedArrayObtainStyledAttributes.recycle();
        setVideoResource(resourceId);
        setScaleX(0.9999999f);
        setScaleX(0.9999999f);
        setSurfaceTextureListener(this);
    }

    private void setIsMediaPlayerLoading(boolean z10) {
        this.f5987h = z10;
        setVisibility(this.f5986g);
    }

    public final void a() {
        MediaPlayer mediaPlayer = this.f5983b;
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        if (this.f5984e == null || this.c == 0) {
            return;
        }
        MediaPlayer mediaPlayer2 = new MediaPlayer();
        this.f5983b = mediaPlayer2;
        mediaPlayer2.setSurface(this.f5984e);
        this.f5983b.setOnPreparedListener(this);
        this.f5983b.setOnSeekCompleteListener(this);
        this.f5983b.setOnInfoListener(this);
        this.f5983b.setOnErrorListener(this);
        int i9 = this.c;
        try {
            this.f5983b.setDataSource(getContext(), Uri.parse("android.resource://" + this.d + "/" + i9), (Map<String, String>) null);
            this.f5983b.prepareAsync();
        } catch (IOException e3) {
            Log.wtf("IllustrationVideoView", "Unable to set data source", e3);
        }
    }

    public final void b() {
        if (getWindowVisibility() != 0) {
            return;
        }
        Surface surface = this.f5984e;
        if (surface != null) {
            surface.release();
            this.f5984e = null;
        }
        SurfaceTexture surfaceTexture = getSurfaceTexture();
        if (surfaceTexture != null) {
            setIsMediaPlayerLoading(true);
            this.f5984e = new Surface(surfaceTexture);
        }
        if (this.f5984e != null) {
            a();
        } else {
            Log.i("IllustrationVideoView", "Surface is null");
        }
    }

    public float getAspectRatio() {
        return this.f5982a;
    }

    public int getCurrentPosition() {
        MediaPlayer mediaPlayer = this.f5983b;
        if (mediaPlayer == null) {
            return 0;
        }
        return mediaPlayer.getCurrentPosition();
    }

    public MediaPlayer getMediaPlayer() {
        return this.f5983b;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        MediaPlayer mediaPlayer = this.f5983b;
        return mediaPlayer != null && mediaPlayer.isPlaying();
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i9, int i10) {
        Log.w("IllustrationVideoView", "MediaPlayer error. what=" + i9 + " extra=" + i10);
        return false;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i9, int i10) {
        if (i9 == 3) {
            setIsMediaPlayerLoading(false);
        }
        return false;
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        int size = View.MeasureSpec.getSize(i9);
        int size2 = View.MeasureSpec.getSize(i10);
        float f3 = size2;
        float f10 = size;
        float f11 = this.f5982a;
        if (f3 < f10 * f11) {
            size = (int) (f3 / f11);
        } else {
            size2 = (int) (f10 * f11);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        float videoHeight;
        this.f5985f = true;
        mediaPlayer.setLooping(true);
        if (mediaPlayer.getVideoWidth() <= 0 || mediaPlayer.getVideoHeight() <= 0) {
            Log.w("IllustrationVideoView", "Unexpected video size=" + mediaPlayer.getVideoWidth() + "x" + mediaPlayer.getVideoHeight());
            videoHeight = 0.0f;
        } else {
            videoHeight = mediaPlayer.getVideoHeight() / mediaPlayer.getVideoWidth();
        }
        if (Float.compare(this.f5982a, videoHeight) != 0) {
            this.f5982a = videoHeight;
            requestLayout();
        }
        if (getWindowVisibility() == 0) {
            start();
        }
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public final void onSeekComplete(MediaPlayer mediaPlayer) {
        if (this.f5985f) {
            mediaPlayer.start();
        } else {
            Log.wtf("IllustrationVideoView", "Seek complete but media player not prepared");
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i9, int i10) {
        setIsMediaPlayerLoading(true);
        b();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        MediaPlayer mediaPlayer = this.f5983b;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.f5983b = null;
            this.f5985f = false;
        }
        Surface surface = this.f5984e;
        if (surface == null) {
            return true;
        }
        surface.release();
        this.f5984e = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i9, int i10) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        if (z10) {
            start();
        } else {
            stop();
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i9) {
        super.onWindowVisibilityChanged(i9);
        if (i9 == 0) {
            if (this.f5984e == null) {
                b();
                return;
            }
            return;
        }
        MediaPlayer mediaPlayer = this.f5983b;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.f5983b = null;
            this.f5985f = false;
        }
        Surface surface = this.f5984e;
        if (surface != null) {
            surface.release();
            this.f5984e = null;
        }
    }

    public void setVideoResource(int i9) {
        String packageName = getContext().getPackageName();
        if (i9 == this.c && (packageName == null || packageName.equals(this.d))) {
            return;
        }
        this.c = i9;
        this.d = packageName;
        a();
    }

    @Override // android.view.View
    public void setVisibility(int i9) {
        this.f5986g = i9;
        if (this.f5987h && i9 == 0) {
            i9 = 4;
        }
        super.setVisibility(i9);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        MediaPlayer mediaPlayer;
        if (!this.f5985f || (mediaPlayer = this.f5983b) == null || mediaPlayer.isPlaying()) {
            return;
        }
        this.f5983b.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        MediaPlayer mediaPlayer;
        if (!this.f5985f || (mediaPlayer = this.f5983b) == null) {
            return;
        }
        mediaPlayer.pause();
    }
}
