package com.oplus.ota.util.livenotice;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
class TextAttr {

    @o7.b("fontFamily")
    private final String mFontFamily;

    @o7.b("fontWeight")
    private final Integer mFontWeight;

    @o7.b("maxLine")
    private final Integer mMaxLine;

    @o7.b("textStyle")
    private final String mTextStyle;

    public TextAttr(String str, String str2, Integer num, Integer num2) {
        this.mFontFamily = str;
        this.mTextStyle = str2;
        this.mFontWeight = num;
        this.mMaxLine = num2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TextAttr textAttr = (TextAttr) obj;
        return Objects.equals(this.mFontFamily, textAttr.mFontFamily) && Objects.equals(this.mTextStyle, textAttr.mTextStyle) && Objects.equals(this.mFontWeight, textAttr.mFontWeight) && Objects.equals(this.mMaxLine, textAttr.mMaxLine);
    }

    public String getFontFamily() {
        return this.mFontFamily;
    }

    public Integer getFontWeight() {
        return this.mFontWeight;
    }

    public Integer getMaxLine() {
        return this.mMaxLine;
    }

    public String getTextStyle() {
        return this.mTextStyle;
    }

    public int hashCode() {
        return Objects.hash(this.mFontFamily, this.mTextStyle, this.mFontWeight, this.mMaxLine);
    }

    public String toString() {
        return "TextAttr{fontFamily='" + this.mFontFamily + "', textStyle='" + this.mTextStyle + "', fontWeight=" + this.mFontWeight + ", maxLine=" + this.mMaxLine + '}';
    }
}
