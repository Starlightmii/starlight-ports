package com.coui.appcompat.toolbar;

import kotlin.Metadata;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b#\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b9\b\u0086\b\u0018\u0000 i2\u00020\u0001:\u0001iB§\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J\u0010\u0010\u001a\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0017J\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0017J\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0017J\u0010\u0010 \u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b \u0010\u001bJ\u0010\u0010!\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b!\u0010\u001bJ\u0010\u0010\"\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\"\u0010\u001bJ\u0010\u0010#\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b#\u0010\u001bJ\u0010\u0010$\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b$\u0010\u001bJ\u0010\u0010%\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\u0017J\u0010\u0010&\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u0017J\u0010\u0010'\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b'\u0010\u001bJ°\u0001\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010+\u001a\u00020*HÖ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010.\u001a\u00020-HÖ\u0001¢\u0006\u0004\b.\u0010/J\u001a\u00102\u001a\u0002012\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b2\u00103R(\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\u0003\u00104\u0012\u0004\b8\u00109\u001a\u0004\b5\u0010\u0017\"\u0004\b6\u00107R(\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\u0004\u00104\u0012\u0004\b<\u00109\u001a\u0004\b:\u0010\u0017\"\u0004\b;\u00107R(\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\u0005\u00104\u0012\u0004\b?\u00109\u001a\u0004\b=\u0010\u0017\"\u0004\b>\u00107R(\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\u0007\u0010@\u0012\u0004\bD\u00109\u001a\u0004\bA\u0010\u001b\"\u0004\bB\u0010CR(\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\b\u0010@\u0012\u0004\bG\u00109\u001a\u0004\bE\u0010\u001b\"\u0004\bF\u0010CR(\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\t\u00104\u0012\u0004\bJ\u00109\u001a\u0004\bH\u0010\u0017\"\u0004\bI\u00107R(\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\n\u00104\u0012\u0004\bM\u00109\u001a\u0004\bK\u0010\u0017\"\u0004\bL\u00107R(\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\u000b\u00104\u0012\u0004\bP\u00109\u001a\u0004\bN\u0010\u0017\"\u0004\bO\u00107R(\u0010\f\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\f\u0010@\u0012\u0004\bS\u00109\u001a\u0004\bQ\u0010\u001b\"\u0004\bR\u0010CR(\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\r\u0010@\u0012\u0004\bV\u00109\u001a\u0004\bT\u0010\u001b\"\u0004\bU\u0010CR(\u0010\u000e\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\u000e\u0010@\u0012\u0004\bY\u00109\u001a\u0004\bW\u0010\u001b\"\u0004\bX\u0010CR(\u0010\u000f\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\u000f\u0010@\u0012\u0004\b\\\u00109\u001a\u0004\bZ\u0010\u001b\"\u0004\b[\u0010CR(\u0010\u0010\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\u0010\u0010@\u0012\u0004\b_\u00109\u001a\u0004\b]\u0010\u001b\"\u0004\b^\u0010CR(\u0010\u0011\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\u0011\u00104\u0012\u0004\bb\u00109\u001a\u0004\b`\u0010\u0017\"\u0004\ba\u00107R(\u0010\u0012\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\u0012\u00104\u0012\u0004\be\u00109\u001a\u0004\bc\u0010\u0017\"\u0004\bd\u00107R(\u0010\u0013\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\u0013\u0010@\u0012\u0004\bh\u00109\u001a\u0004\bf\u0010\u001b\"\u0004\bg\u0010C¨\u0006j"}, d2 = {"Lcom/coui/appcompat/toolbar/ToolbarGroupTransitionParams;", "", "Lg3/b;", "buttonEnterAlphaSpring", "buttonEnterScaleSpring", "buttonEnterBlurSpring", "", "buttonEnterScaleFrom", "buttonEnterMaxBlurRadius", "buttonExitAlphaSpring", "buttonExitScaleSpring", "buttonExitBlurSpring", "buttonExitScaleTo", "buttonExitMaxBlurRadius", "buttonGroupExitAlphaMinimumVisibleChange", "buttonGroupExitScaleMinimumVisibleChange", "buttonGroupExitBlurMinimumVisibleChange", "textEnterAlphaSpring", "textExitAlphaSpring", "textExitAlphaMinimumVisibleChange", "<init>", "(Lg3/b;Lg3/b;Lg3/b;FFLg3/b;Lg3/b;Lg3/b;FFFFFLg3/b;Lg3/b;F)V", "component1", "()Lg3/b;", "component2", "component3", "component4", "()F", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Lg3/b;Lg3/b;Lg3/b;FFLg3/b;Lg3/b;Lg3/b;FFFFFLg3/b;Lg3/b;F)Lcom/coui/appcompat/toolbar/ToolbarGroupTransitionParams;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lg3/b;", "getButtonEnterAlphaSpring", "setButtonEnterAlphaSpring", "(Lg3/b;)V", "getButtonEnterAlphaSpring$annotations", "()V", "getButtonEnterScaleSpring", "setButtonEnterScaleSpring", "getButtonEnterScaleSpring$annotations", "getButtonEnterBlurSpring", "setButtonEnterBlurSpring", "getButtonEnterBlurSpring$annotations", "F", "getButtonEnterScaleFrom", "setButtonEnterScaleFrom", "(F)V", "getButtonEnterScaleFrom$annotations", "getButtonEnterMaxBlurRadius", "setButtonEnterMaxBlurRadius", "getButtonEnterMaxBlurRadius$annotations", "getButtonExitAlphaSpring", "setButtonExitAlphaSpring", "getButtonExitAlphaSpring$annotations", "getButtonExitScaleSpring", "setButtonExitScaleSpring", "getButtonExitScaleSpring$annotations", "getButtonExitBlurSpring", "setButtonExitBlurSpring", "getButtonExitBlurSpring$annotations", "getButtonExitScaleTo", "setButtonExitScaleTo", "getButtonExitScaleTo$annotations", "getButtonExitMaxBlurRadius", "setButtonExitMaxBlurRadius", "getButtonExitMaxBlurRadius$annotations", "getButtonGroupExitAlphaMinimumVisibleChange", "setButtonGroupExitAlphaMinimumVisibleChange", "getButtonGroupExitAlphaMinimumVisibleChange$annotations", "getButtonGroupExitScaleMinimumVisibleChange", "setButtonGroupExitScaleMinimumVisibleChange", "getButtonGroupExitScaleMinimumVisibleChange$annotations", "getButtonGroupExitBlurMinimumVisibleChange", "setButtonGroupExitBlurMinimumVisibleChange", "getButtonGroupExitBlurMinimumVisibleChange$annotations", "getTextEnterAlphaSpring", "setTextEnterAlphaSpring", "getTextEnterAlphaSpring$annotations", "getTextExitAlphaSpring", "setTextExitAlphaSpring", "getTextExitAlphaSpring$annotations", "getTextExitAlphaMinimumVisibleChange", "setTextExitAlphaMinimumVisibleChange", "getTextExitAlphaMinimumVisibleChange$annotations", "Companion", "coui-support-toolbar_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ToolbarGroupTransitionParams {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private g3.b buttonEnterAlphaSpring;
    private g3.b buttonEnterBlurSpring;
    private float buttonEnterMaxBlurRadius;
    private float buttonEnterScaleFrom;
    private g3.b buttonEnterScaleSpring;
    private g3.b buttonExitAlphaSpring;
    private g3.b buttonExitBlurSpring;
    private float buttonExitMaxBlurRadius;
    private g3.b buttonExitScaleSpring;
    private float buttonExitScaleTo;
    private float buttonGroupExitAlphaMinimumVisibleChange;
    private float buttonGroupExitBlurMinimumVisibleChange;
    private float buttonGroupExitScaleMinimumVisibleChange;
    private g3.b textEnterAlphaSpring;
    private float textExitAlphaMinimumVisibleChange;
    private g3.b textExitAlphaSpring;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/coui/appcompat/toolbar/ToolbarGroupTransitionParams$Companion;", "", "()V", "coui-support-toolbar_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        private Companion() {
        }
    }

    public ToolbarGroupTransitionParams() {
        this(null, null, null, 0.0f, 0.0f, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0.0f, 65535, null);
    }

    public static /* synthetic */ void getButtonEnterAlphaSpring$annotations() {
    }

    public static /* synthetic */ void getButtonEnterBlurSpring$annotations() {
    }

    public static /* synthetic */ void getButtonEnterMaxBlurRadius$annotations() {
    }

    public static /* synthetic */ void getButtonEnterScaleFrom$annotations() {
    }

    public static /* synthetic */ void getButtonEnterScaleSpring$annotations() {
    }

    public static /* synthetic */ void getButtonExitAlphaSpring$annotations() {
    }

    public static /* synthetic */ void getButtonExitBlurSpring$annotations() {
    }

    public static /* synthetic */ void getButtonExitMaxBlurRadius$annotations() {
    }

    public static /* synthetic */ void getButtonExitScaleSpring$annotations() {
    }

    public static /* synthetic */ void getButtonExitScaleTo$annotations() {
    }

    public static /* synthetic */ void getButtonGroupExitAlphaMinimumVisibleChange$annotations() {
    }

    public static /* synthetic */ void getButtonGroupExitBlurMinimumVisibleChange$annotations() {
    }

    public static /* synthetic */ void getButtonGroupExitScaleMinimumVisibleChange$annotations() {
    }

    public static /* synthetic */ void getTextEnterAlphaSpring$annotations() {
    }

    public static /* synthetic */ void getTextExitAlphaMinimumVisibleChange$annotations() {
    }

    public static /* synthetic */ void getTextExitAlphaSpring$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final g3.b getButtonEnterAlphaSpring() {
        return this.buttonEnterAlphaSpring;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final float getButtonExitMaxBlurRadius() {
        return this.buttonExitMaxBlurRadius;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final float getButtonGroupExitAlphaMinimumVisibleChange() {
        return this.buttonGroupExitAlphaMinimumVisibleChange;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final float getButtonGroupExitScaleMinimumVisibleChange() {
        return this.buttonGroupExitScaleMinimumVisibleChange;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final float getButtonGroupExitBlurMinimumVisibleChange() {
        return this.buttonGroupExitBlurMinimumVisibleChange;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final g3.b getTextEnterAlphaSpring() {
        return this.textEnterAlphaSpring;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final g3.b getTextExitAlphaSpring() {
        return this.textExitAlphaSpring;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final float getTextExitAlphaMinimumVisibleChange() {
        return this.textExitAlphaMinimumVisibleChange;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final g3.b getButtonEnterScaleSpring() {
        return this.buttonEnterScaleSpring;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final g3.b getButtonEnterBlurSpring() {
        return this.buttonEnterBlurSpring;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getButtonEnterScaleFrom() {
        return this.buttonEnterScaleFrom;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getButtonEnterMaxBlurRadius() {
        return this.buttonEnterMaxBlurRadius;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final g3.b getButtonExitAlphaSpring() {
        return this.buttonExitAlphaSpring;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final g3.b getButtonExitScaleSpring() {
        return this.buttonExitScaleSpring;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final g3.b getButtonExitBlurSpring() {
        return this.buttonExitBlurSpring;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final float getButtonExitScaleTo() {
        return this.buttonExitScaleTo;
    }

    public final ToolbarGroupTransitionParams copy(g3.b buttonEnterAlphaSpring, g3.b buttonEnterScaleSpring, g3.b buttonEnterBlurSpring, float buttonEnterScaleFrom, float buttonEnterMaxBlurRadius, g3.b buttonExitAlphaSpring, g3.b buttonExitScaleSpring, g3.b buttonExitBlurSpring, float buttonExitScaleTo, float buttonExitMaxBlurRadius, float buttonGroupExitAlphaMinimumVisibleChange, float buttonGroupExitScaleMinimumVisibleChange, float buttonGroupExitBlurMinimumVisibleChange, g3.b textEnterAlphaSpring, g3.b textExitAlphaSpring, float textExitAlphaMinimumVisibleChange) {
        kotlin.jvm.internal.j.g(buttonEnterAlphaSpring, "buttonEnterAlphaSpring");
        kotlin.jvm.internal.j.g(buttonEnterScaleSpring, "buttonEnterScaleSpring");
        kotlin.jvm.internal.j.g(buttonEnterBlurSpring, "buttonEnterBlurSpring");
        kotlin.jvm.internal.j.g(buttonExitAlphaSpring, "buttonExitAlphaSpring");
        kotlin.jvm.internal.j.g(buttonExitScaleSpring, "buttonExitScaleSpring");
        kotlin.jvm.internal.j.g(buttonExitBlurSpring, "buttonExitBlurSpring");
        kotlin.jvm.internal.j.g(textEnterAlphaSpring, "textEnterAlphaSpring");
        kotlin.jvm.internal.j.g(textExitAlphaSpring, "textExitAlphaSpring");
        return new ToolbarGroupTransitionParams(buttonEnterAlphaSpring, buttonEnterScaleSpring, buttonEnterBlurSpring, buttonEnterScaleFrom, buttonEnterMaxBlurRadius, buttonExitAlphaSpring, buttonExitScaleSpring, buttonExitBlurSpring, buttonExitScaleTo, buttonExitMaxBlurRadius, buttonGroupExitAlphaMinimumVisibleChange, buttonGroupExitScaleMinimumVisibleChange, buttonGroupExitBlurMinimumVisibleChange, textEnterAlphaSpring, textExitAlphaSpring, textExitAlphaMinimumVisibleChange);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToolbarGroupTransitionParams)) {
            return false;
        }
        ToolbarGroupTransitionParams toolbarGroupTransitionParams = (ToolbarGroupTransitionParams) other;
        return kotlin.jvm.internal.j.b(this.buttonEnterAlphaSpring, toolbarGroupTransitionParams.buttonEnterAlphaSpring) && kotlin.jvm.internal.j.b(this.buttonEnterScaleSpring, toolbarGroupTransitionParams.buttonEnterScaleSpring) && kotlin.jvm.internal.j.b(this.buttonEnterBlurSpring, toolbarGroupTransitionParams.buttonEnterBlurSpring) && Float.compare(this.buttonEnterScaleFrom, toolbarGroupTransitionParams.buttonEnterScaleFrom) == 0 && Float.compare(this.buttonEnterMaxBlurRadius, toolbarGroupTransitionParams.buttonEnterMaxBlurRadius) == 0 && kotlin.jvm.internal.j.b(this.buttonExitAlphaSpring, toolbarGroupTransitionParams.buttonExitAlphaSpring) && kotlin.jvm.internal.j.b(this.buttonExitScaleSpring, toolbarGroupTransitionParams.buttonExitScaleSpring) && kotlin.jvm.internal.j.b(this.buttonExitBlurSpring, toolbarGroupTransitionParams.buttonExitBlurSpring) && Float.compare(this.buttonExitScaleTo, toolbarGroupTransitionParams.buttonExitScaleTo) == 0 && Float.compare(this.buttonExitMaxBlurRadius, toolbarGroupTransitionParams.buttonExitMaxBlurRadius) == 0 && Float.compare(this.buttonGroupExitAlphaMinimumVisibleChange, toolbarGroupTransitionParams.buttonGroupExitAlphaMinimumVisibleChange) == 0 && Float.compare(this.buttonGroupExitScaleMinimumVisibleChange, toolbarGroupTransitionParams.buttonGroupExitScaleMinimumVisibleChange) == 0 && Float.compare(this.buttonGroupExitBlurMinimumVisibleChange, toolbarGroupTransitionParams.buttonGroupExitBlurMinimumVisibleChange) == 0 && kotlin.jvm.internal.j.b(this.textEnterAlphaSpring, toolbarGroupTransitionParams.textEnterAlphaSpring) && kotlin.jvm.internal.j.b(this.textExitAlphaSpring, toolbarGroupTransitionParams.textExitAlphaSpring) && Float.compare(this.textExitAlphaMinimumVisibleChange, toolbarGroupTransitionParams.textExitAlphaMinimumVisibleChange) == 0;
    }

    public final g3.b getButtonEnterAlphaSpring() {
        return this.buttonEnterAlphaSpring;
    }

    public final g3.b getButtonEnterBlurSpring() {
        return this.buttonEnterBlurSpring;
    }

    public final float getButtonEnterMaxBlurRadius() {
        return this.buttonEnterMaxBlurRadius;
    }

    public final float getButtonEnterScaleFrom() {
        return this.buttonEnterScaleFrom;
    }

    public final g3.b getButtonEnterScaleSpring() {
        return this.buttonEnterScaleSpring;
    }

    public final g3.b getButtonExitAlphaSpring() {
        return this.buttonExitAlphaSpring;
    }

    public final g3.b getButtonExitBlurSpring() {
        return this.buttonExitBlurSpring;
    }

    public final float getButtonExitMaxBlurRadius() {
        return this.buttonExitMaxBlurRadius;
    }

    public final g3.b getButtonExitScaleSpring() {
        return this.buttonExitScaleSpring;
    }

    public final float getButtonExitScaleTo() {
        return this.buttonExitScaleTo;
    }

    public final float getButtonGroupExitAlphaMinimumVisibleChange() {
        return this.buttonGroupExitAlphaMinimumVisibleChange;
    }

    public final float getButtonGroupExitBlurMinimumVisibleChange() {
        return this.buttonGroupExitBlurMinimumVisibleChange;
    }

    public final float getButtonGroupExitScaleMinimumVisibleChange() {
        return this.buttonGroupExitScaleMinimumVisibleChange;
    }

    public final g3.b getTextEnterAlphaSpring() {
        return this.textEnterAlphaSpring;
    }

    public final float getTextExitAlphaMinimumVisibleChange() {
        return this.textExitAlphaMinimumVisibleChange;
    }

    public final g3.b getTextExitAlphaSpring() {
        return this.textExitAlphaSpring;
    }

    public int hashCode() {
        return Float.hashCode(this.textExitAlphaMinimumVisibleChange) + dc.a.c(this.textExitAlphaSpring, dc.a.c(this.textEnterAlphaSpring, androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(dc.a.c(this.buttonExitBlurSpring, dc.a.c(this.buttonExitScaleSpring, dc.a.c(this.buttonExitAlphaSpring, androidx.view.e.b(androidx.view.e.b(dc.a.c(this.buttonEnterBlurSpring, dc.a.c(this.buttonEnterScaleSpring, this.buttonEnterAlphaSpring.hashCode() * 31, 31), 31), 31, this.buttonEnterScaleFrom), 31, this.buttonEnterMaxBlurRadius), 31), 31), 31), 31, this.buttonExitScaleTo), 31, this.buttonExitMaxBlurRadius), 31, this.buttonGroupExitAlphaMinimumVisibleChange), 31, this.buttonGroupExitScaleMinimumVisibleChange), 31, this.buttonGroupExitBlurMinimumVisibleChange), 31), 31);
    }

    public final void setButtonEnterAlphaSpring(g3.b bVar) {
        kotlin.jvm.internal.j.g(bVar, "<set-?>");
        this.buttonEnterAlphaSpring = bVar;
    }

    public final void setButtonEnterBlurSpring(g3.b bVar) {
        kotlin.jvm.internal.j.g(bVar, "<set-?>");
        this.buttonEnterBlurSpring = bVar;
    }

    public final void setButtonEnterMaxBlurRadius(float f3) {
        this.buttonEnterMaxBlurRadius = f3;
    }

    public final void setButtonEnterScaleFrom(float f3) {
        this.buttonEnterScaleFrom = f3;
    }

    public final void setButtonEnterScaleSpring(g3.b bVar) {
        kotlin.jvm.internal.j.g(bVar, "<set-?>");
        this.buttonEnterScaleSpring = bVar;
    }

    public final void setButtonExitAlphaSpring(g3.b bVar) {
        kotlin.jvm.internal.j.g(bVar, "<set-?>");
        this.buttonExitAlphaSpring = bVar;
    }

    public final void setButtonExitBlurSpring(g3.b bVar) {
        kotlin.jvm.internal.j.g(bVar, "<set-?>");
        this.buttonExitBlurSpring = bVar;
    }

    public final void setButtonExitMaxBlurRadius(float f3) {
        this.buttonExitMaxBlurRadius = f3;
    }

    public final void setButtonExitScaleSpring(g3.b bVar) {
        kotlin.jvm.internal.j.g(bVar, "<set-?>");
        this.buttonExitScaleSpring = bVar;
    }

    public final void setButtonExitScaleTo(float f3) {
        this.buttonExitScaleTo = f3;
    }

    public final void setButtonGroupExitAlphaMinimumVisibleChange(float f3) {
        this.buttonGroupExitAlphaMinimumVisibleChange = f3;
    }

    public final void setButtonGroupExitBlurMinimumVisibleChange(float f3) {
        this.buttonGroupExitBlurMinimumVisibleChange = f3;
    }

    public final void setButtonGroupExitScaleMinimumVisibleChange(float f3) {
        this.buttonGroupExitScaleMinimumVisibleChange = f3;
    }

    public final void setTextEnterAlphaSpring(g3.b bVar) {
        kotlin.jvm.internal.j.g(bVar, "<set-?>");
        this.textEnterAlphaSpring = bVar;
    }

    public final void setTextExitAlphaMinimumVisibleChange(float f3) {
        this.textExitAlphaMinimumVisibleChange = f3;
    }

    public final void setTextExitAlphaSpring(g3.b bVar) {
        kotlin.jvm.internal.j.g(bVar, "<set-?>");
        this.textExitAlphaSpring = bVar;
    }

    public String toString() {
        return "ToolbarGroupTransitionParams(buttonEnterAlphaSpring=" + this.buttonEnterAlphaSpring + ", buttonEnterScaleSpring=" + this.buttonEnterScaleSpring + ", buttonEnterBlurSpring=" + this.buttonEnterBlurSpring + ", buttonEnterScaleFrom=" + this.buttonEnterScaleFrom + ", buttonEnterMaxBlurRadius=" + this.buttonEnterMaxBlurRadius + ", buttonExitAlphaSpring=" + this.buttonExitAlphaSpring + ", buttonExitScaleSpring=" + this.buttonExitScaleSpring + ", buttonExitBlurSpring=" + this.buttonExitBlurSpring + ", buttonExitScaleTo=" + this.buttonExitScaleTo + ", buttonExitMaxBlurRadius=" + this.buttonExitMaxBlurRadius + ", buttonGroupExitAlphaMinimumVisibleChange=" + this.buttonGroupExitAlphaMinimumVisibleChange + ", buttonGroupExitScaleMinimumVisibleChange=" + this.buttonGroupExitScaleMinimumVisibleChange + ", buttonGroupExitBlurMinimumVisibleChange=" + this.buttonGroupExitBlurMinimumVisibleChange + ", textEnterAlphaSpring=" + this.textEnterAlphaSpring + ", textExitAlphaSpring=" + this.textExitAlphaSpring + ", textExitAlphaMinimumVisibleChange=" + this.textExitAlphaMinimumVisibleChange + ')';
    }

    public ToolbarGroupTransitionParams(g3.b buttonEnterAlphaSpring, g3.b buttonEnterScaleSpring, g3.b buttonEnterBlurSpring, float f3, float f10, g3.b buttonExitAlphaSpring, g3.b buttonExitScaleSpring, g3.b buttonExitBlurSpring, float f11, float f12, float f13, float f14, float f15, g3.b textEnterAlphaSpring, g3.b textExitAlphaSpring, float f16) {
        kotlin.jvm.internal.j.g(buttonEnterAlphaSpring, "buttonEnterAlphaSpring");
        kotlin.jvm.internal.j.g(buttonEnterScaleSpring, "buttonEnterScaleSpring");
        kotlin.jvm.internal.j.g(buttonEnterBlurSpring, "buttonEnterBlurSpring");
        kotlin.jvm.internal.j.g(buttonExitAlphaSpring, "buttonExitAlphaSpring");
        kotlin.jvm.internal.j.g(buttonExitScaleSpring, "buttonExitScaleSpring");
        kotlin.jvm.internal.j.g(buttonExitBlurSpring, "buttonExitBlurSpring");
        kotlin.jvm.internal.j.g(textEnterAlphaSpring, "textEnterAlphaSpring");
        kotlin.jvm.internal.j.g(textExitAlphaSpring, "textExitAlphaSpring");
        this.buttonEnterAlphaSpring = buttonEnterAlphaSpring;
        this.buttonEnterScaleSpring = buttonEnterScaleSpring;
        this.buttonEnterBlurSpring = buttonEnterBlurSpring;
        this.buttonEnterScaleFrom = f3;
        this.buttonEnterMaxBlurRadius = f10;
        this.buttonExitAlphaSpring = buttonExitAlphaSpring;
        this.buttonExitScaleSpring = buttonExitScaleSpring;
        this.buttonExitBlurSpring = buttonExitBlurSpring;
        this.buttonExitScaleTo = f11;
        this.buttonExitMaxBlurRadius = f12;
        this.buttonGroupExitAlphaMinimumVisibleChange = f13;
        this.buttonGroupExitScaleMinimumVisibleChange = f14;
        this.buttonGroupExitBlurMinimumVisibleChange = f15;
        this.textEnterAlphaSpring = textEnterAlphaSpring;
        this.textExitAlphaSpring = textExitAlphaSpring;
        this.textExitAlphaMinimumVisibleChange = f16;
    }

    public /* synthetic */ ToolbarGroupTransitionParams(g3.b bVar, g3.b bVar2, g3.b bVar3, float f3, float f10, g3.b bVar4, g3.b bVar5, g3.b bVar6, float f11, float f12, float f13, float f14, float f15, g3.b bVar7, g3.b bVar8, float f16, int i9, kotlin.jvm.internal.f fVar) {
        float f17;
        g3.b bVar9;
        g3.b bVar10 = (i9 & 1) != 0 ? new g3.b(0.0f, 0.2f) : bVar;
        g3.b bVar11 = (i9 & 2) != 0 ? new g3.b(0.35f, 0.3f) : bVar2;
        g3.b bVar12 = (i9 & 4) != 0 ? new g3.b(0.0f, 0.2f) : bVar3;
        float f18 = (i9 & 8) != 0 ? 0.8f : f3;
        float f19 = (i9 & 16) != 0 ? 10.0f : f10;
        g3.b bVar13 = (i9 & 32) != 0 ? new g3.b(0.0f, 0.2f) : bVar4;
        g3.b bVar14 = (i9 & 64) != 0 ? new g3.b(0.0f, 0.2f) : bVar5;
        g3.b bVar15 = (i9 & 128) != 0 ? new g3.b(0.0f, 0.2f) : bVar6;
        float f20 = (i9 & 256) == 0 ? f11 : 0.8f;
        float f21 = (i9 & 512) == 0 ? f12 : 10.0f;
        float f22 = (i9 & Segment.SHARE_MINIMUM) != 0 ? 0.00390625f : f13;
        float f23 = (i9 & 2048) != 0 ? 0.001f : f14;
        float f24 = (i9 & 4096) != 0 ? 1.0f : f15;
        if ((i9 & Segment.SIZE) != 0) {
            f17 = 0.2f;
            bVar9 = new g3.b(0.0f, 0.2f);
        } else {
            f17 = 0.2f;
            bVar9 = bVar7;
        }
        this(bVar10, bVar11, bVar12, f18, f19, bVar13, bVar14, bVar15, f20, f21, f22, f23, f24, bVar9, (i9 & 16384) != 0 ? new g3.b(0.0f, f17) : bVar8, (i9 & 32768) != 0 ? 0.00390625f : f16);
    }
}
