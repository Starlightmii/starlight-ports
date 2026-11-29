package androidx.appcompat.widget;

import android.R;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import androidx.appcompat.R$styleable;
import com.allawn.cryptography.entity.ExceptionCode;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public class i0 implements c1 {
    public static final int[] d = {R.attr.indeterminateDrawable, R.attr.progressDrawable};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f780b;
    public Object c;

    public i0(AbsSeekBar absSeekBar) {
        this.f779a = 0;
        this.f780b = absSeekBar;
    }

    @Override // androidx.appcompat.widget.c1
    public void a(int i9) {
        super/*android.widget.TextView*/.setLastBaselineToBottomHeight(i9);
    }

    @Override // androidx.appcompat.widget.c1
    public void b(int i9) {
        super/*android.widget.TextView*/.setFirstBaselineToTopHeight(i9);
    }

    public KeyListener c(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((aa.g) ((j8.c) this.c).f10402a).getClass();
        if (keyListener instanceof f0.e) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new f0.e(keyListener);
    }

    public void d(AttributeSet attributeSet, int i9) {
        switch (this.f779a) {
            case 0:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.f780b;
                n3 n3VarF = n3.f(absSeekBar.getContext(), attributeSet, d, i9, 0);
                Drawable drawableC = n3VarF.c(0);
                if (drawableC != null) {
                    if (drawableC instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) drawableC;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i10 = 0; i10 < numberOfFrames; i10++) {
                            Drawable drawableG = g(animationDrawable.getFrame(i10), true);
                            drawableG.setLevel(ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR);
                            animationDrawable2.addFrame(drawableG, animationDrawable.getDuration(i10));
                        }
                        animationDrawable2.setLevel(ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR);
                        drawableC = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(drawableC);
                }
                Drawable drawableC2 = n3VarF.c(1);
                if (drawableC2 != null) {
                    absSeekBar.setProgressDrawable(g(drawableC2, false));
                }
                n3VarF.g();
                return;
            default:
                TypedArray typedArrayObtainStyledAttributes = ((EditText) this.f780b).getContext().obtainStyledAttributes(attributeSet, R$styleable.AppCompatTextView, i9, 0);
                try {
                    int i11 = R$styleable.AppCompatTextView_emojiCompatEnabled;
                    boolean z10 = true;
                    if (typedArrayObtainStyledAttributes.hasValue(i11)) {
                        z10 = typedArrayObtainStyledAttributes.getBoolean(i11, true);
                        break;
                    }
                    typedArrayObtainStyledAttributes.recycle();
                    f(z10);
                    return;
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    public f0.b e(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        j8.c cVar = (j8.c) this.c;
        if (inputConnection == null) {
            cVar.getClass();
            inputConnection2 = null;
        } else {
            aa.g gVar = (aa.g) cVar.f10402a;
            gVar.getClass();
            if (!(inputConnection instanceof f0.b)) {
                inputConnection = new f0.b((EditText) gVar.f195b, inputConnection, editorInfo);
            }
            inputConnection2 = inputConnection;
        }
        return (f0.b) inputConnection2;
    }

    public void f(boolean z10) {
        f0.h hVar = (f0.h) ((aa.g) ((j8.c) this.c).f10402a).c;
        if (hVar.c != z10) {
            if (hVar.f8785b != null) {
                androidx.emoji2.text.j jVarA = androidx.emoji2.text.j.a();
                i3 i3Var = hVar.f8785b;
                jVarA.getClass();
                v6.a.h(i3Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = jVarA.f1559a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    jVarA.f1560b.remove(i3Var);
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th;
                }
            }
            hVar.c = z10;
            if (z10) {
                f0.h.a(hVar.f8784a, androidx.emoji2.text.j.a().b());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable g(Drawable drawable, boolean z10) {
        if (drawable instanceof v.h) {
            ((v.i) ((v.h) drawable)).getClass();
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i9 = 0; i9 < numberOfLayers; i9++) {
                    int id2 = layerDrawable.getId(i9);
                    drawableArr[i9] = g(layerDrawable.getDrawable(i9), id2 == 16908301 || id2 == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i10 = 0; i10 < numberOfLayers; i10++) {
                    layerDrawable2.setId(i10, layerDrawable.getId(i10));
                    layerDrawable2.setLayerGravity(i10, layerDrawable.getLayerGravity(i10));
                    layerDrawable2.setLayerWidth(i10, layerDrawable.getLayerWidth(i10));
                    layerDrawable2.setLayerHeight(i10, layerDrawable.getLayerHeight(i10));
                    layerDrawable2.setLayerInsetLeft(i10, layerDrawable.getLayerInsetLeft(i10));
                    layerDrawable2.setLayerInsetRight(i10, layerDrawable.getLayerInsetRight(i10));
                    layerDrawable2.setLayerInsetTop(i10, layerDrawable.getLayerInsetTop(i10));
                    layerDrawable2.setLayerInsetBottom(i10, layerDrawable.getLayerInsetBottom(i10));
                    layerDrawable2.setLayerInsetStart(i10, layerDrawable.getLayerInsetStart(i10));
                    layerDrawable2.setLayerInsetEnd(i10, layerDrawable.getLayerInsetEnd(i10));
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (((Bitmap) this.c) == null) {
                    this.c = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z10 ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }

    public i0(EditText editText) {
        this.f779a = 1;
        this.f780b = editText;
        j8.c cVar = new j8.c();
        cVar.f10402a = new aa.g(editText);
        this.c = cVar;
    }

    public i0(AppCompatTextView appCompatTextView) {
        this.f779a = 2;
        this.c = appCompatTextView;
        this.f779a = 2;
        this.f780b = appCompatTextView;
    }
}
