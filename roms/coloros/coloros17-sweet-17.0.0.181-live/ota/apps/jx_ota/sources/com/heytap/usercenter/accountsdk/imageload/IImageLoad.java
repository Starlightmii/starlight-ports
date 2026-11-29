package com.heytap.usercenter.accountsdk.imageload;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import com.platform.usercenter.basic.annotation.Keep;

/* JADX INFO: loaded from: classes.dex */
@Keep
public interface IImageLoad {
    void loadLister(Context context, String str, ImageLoadCallback imageLoadCallback);

    void loadView(Activity activity, String str, int i9, int i10, ImageView imageView);

    void loadView(Activity activity, String str, int i9, int i10, ImageView imageView, int i11);

    void loadView(Context context, String str, int i9, int i10, ImageView imageView);

    void loadView(Context context, String str, int i9, int i10, ImageView imageView, int i11);

    void loadView(Context context, String str, int i9, Drawable drawable, ImageView imageView);

    void loadView(Context context, String str, int i9, ImageView imageView);

    void loadView(Context context, String str, TextView textView);

    void pause(Context context);

    void resume(Context context);

    <T> void setCircularImage(ImageView imageView, T t4, boolean z10, int i9);
}
