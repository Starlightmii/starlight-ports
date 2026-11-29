package com.heytap.usercenter.accountsdk.imageload;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import com.platform.usercenter.basic.annotation.Keep;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class ImageLoadManager implements IImageLoad {
    private static ImageLoadManager INSTANCE = new ImageLoadManager();
    private IImageLoad install;

    private ImageLoadManager() {
    }

    public static ImageLoadManager getInstance() {
        return INSTANCE;
    }

    public boolean existInstall() {
        return this.install == null;
    }

    @Override // com.heytap.usercenter.accountsdk.imageload.IImageLoad
    public void loadLister(Context context, String str, ImageLoadCallback imageLoadCallback) {
        if (existInstall()) {
            return;
        }
        this.install.loadLister(context, str, imageLoadCallback);
    }

    @Override // com.heytap.usercenter.accountsdk.imageload.IImageLoad
    public void loadView(Activity activity, String str, int i9, int i10, ImageView imageView) {
        if (existInstall()) {
            return;
        }
        this.install.loadView(activity, str, i9, i10, imageView);
    }

    @Override // com.heytap.usercenter.accountsdk.imageload.IImageLoad
    public void pause(Context context) {
        if (existInstall()) {
            return;
        }
        this.install.pause(context);
    }

    @Override // com.heytap.usercenter.accountsdk.imageload.IImageLoad
    public void resume(Context context) {
        if (existInstall()) {
            return;
        }
        this.install.resume(context);
    }

    @Override // com.heytap.usercenter.accountsdk.imageload.IImageLoad
    public <T> void setCircularImage(ImageView imageView, T t4, boolean z10, int i9) {
        if (existInstall()) {
            return;
        }
        this.install.setCircularImage(imageView, t4, z10, i9);
    }

    public void setInstall(IImageLoad iImageLoad) {
        this.install = iImageLoad;
    }

    @Override // com.heytap.usercenter.accountsdk.imageload.IImageLoad
    public void loadView(Context context, String str, int i9, int i10, ImageView imageView) {
        if (existInstall()) {
            return;
        }
        this.install.loadView(context, str, i9, i10, imageView);
    }

    @Override // com.heytap.usercenter.accountsdk.imageload.IImageLoad
    public void loadView(Context context, String str, int i9, Drawable drawable, ImageView imageView) {
        if (existInstall()) {
            return;
        }
        this.install.loadView(context, str, i9, drawable, imageView);
    }

    @Override // com.heytap.usercenter.accountsdk.imageload.IImageLoad
    public void loadView(Context context, String str, int i9, ImageView imageView) {
        if (existInstall()) {
            return;
        }
        this.install.loadView(context, str, i9, imageView);
    }

    @Override // com.heytap.usercenter.accountsdk.imageload.IImageLoad
    public void loadView(Activity activity, String str, int i9, int i10, ImageView imageView, int i11) {
        if (existInstall()) {
            return;
        }
        this.install.loadView(activity, str, i9, i10, imageView, i11);
    }

    @Override // com.heytap.usercenter.accountsdk.imageload.IImageLoad
    public void loadView(Context context, String str, int i9, int i10, ImageView imageView, int i11) {
        if (existInstall()) {
            return;
        }
        this.install.loadView(context, str, i9, i10, imageView, i11);
    }

    @Override // com.heytap.usercenter.accountsdk.imageload.IImageLoad
    public void loadView(Context context, String str, TextView textView) {
        if (existInstall()) {
            return;
        }
        this.install.loadView(context, str, textView);
    }
}
