package org.apache.commons.codec.language;

import java.util.Locale;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* JADX INFO: loaded from: classes.dex */
public class Metaphone implements StringEncoder {
    private static final String FRONTV = "EIY";
    private static final String VARSON = "CSPTG";
    private static final String VOWELS = "AEIOU";
    private int maxCodeLen = 4;

    private boolean isLastChar(int i7, int i10) {
        return i10 + 1 == i7;
    }

    private boolean isNextChar(StringBuffer stringBuffer, int i7, char c5) {
        return i7 >= 0 && i7 < stringBuffer.length() - 1 && stringBuffer.charAt(i7 + 1) == c5;
    }

    private boolean isPreviousChar(StringBuffer stringBuffer, int i7, char c5) {
        return i7 > 0 && i7 < stringBuffer.length() && stringBuffer.charAt(i7 - 1) == c5;
    }

    private boolean isVowel(StringBuffer stringBuffer, int i7) {
        return VOWELS.indexOf(stringBuffer.charAt(i7)) >= 0;
    }

    private boolean regionMatch(StringBuffer stringBuffer, int i7, String str) {
        if (i7 < 0 || (str.length() + i7) - 1 >= stringBuffer.length()) {
            return false;
        }
        return stringBuffer.substring(i7, str.length() + i7).equals(str);
    }

    @Override // org.apache.commons.codec.Encoder
    public Object encode(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return metaphone((String) obj);
        }
        throw new EncoderException("Parameter supplied to Metaphone encode is not of type java.lang.String");
    }

    public int getMaxCodeLen() {
        return this.maxCodeLen;
    }

    public boolean isMetaphoneEqual(String str, String str2) {
        return metaphone(str).equals(metaphone(str2));
    }

    /* JADX WARN: Code duplicated, block: B:131:0x0213  */
    public String metaphone(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        boolean z10 = true;
        if (str.length() == 1) {
            return str.toUpperCase(Locale.ENGLISH);
        }
        char[] charArray = str.toUpperCase(Locale.ENGLISH).toCharArray();
        StringBuffer stringBuffer = new StringBuffer(40);
        StringBuffer stringBuffer2 = new StringBuffer(10);
        int i7 = 0;
        char c5 = charArray[0];
        if (c5 != 'A') {
            if (c5 == 'G' || c5 == 'K' || c5 == 'P') {
                if (charArray[1] == 'N') {
                    stringBuffer.append(charArray, 1, charArray.length - 1);
                } else {
                    stringBuffer.append(charArray);
                }
            } else if (c5 == 'W') {
                char c10 = charArray[1];
                if (c10 == 'R') {
                    stringBuffer.append(charArray, 1, charArray.length - 1);
                } else if (c10 == 'H') {
                    stringBuffer.append(charArray, 1, charArray.length - 1);
                    stringBuffer.setCharAt(0, 'W');
                } else {
                    stringBuffer.append(charArray);
                }
            } else if (c5 != 'X') {
                stringBuffer.append(charArray);
            } else {
                charArray[0] = 'S';
                stringBuffer.append(charArray);
            }
        } else if (charArray[1] == 'E') {
            stringBuffer.append(charArray, 1, charArray.length - 1);
        } else {
            stringBuffer.append(charArray);
        }
        int length = stringBuffer.length();
        while (stringBuffer2.length() < getMaxCodeLen() && i7 < length) {
            char cCharAt = stringBuffer.charAt(i7);
            if (cCharAt == 'C' || !isPreviousChar(stringBuffer, i7, cCharAt)) {
                switch (cCharAt) {
                    case 'A':
                    case 'E':
                    case 'I':
                    case 'O':
                    case 'U':
                        if (i7 == 0) {
                            stringBuffer2.append(cCharAt);
                        }
                        break;
                    case 'B':
                        if (!isPreviousChar(stringBuffer, i7, 'M') || !isLastChar(length, i7)) {
                            stringBuffer2.append(cCharAt);
                        }
                        break;
                    case 'C':
                        if (!isPreviousChar(stringBuffer, i7, 'S') || isLastChar(length, i7) || FRONTV.indexOf(stringBuffer.charAt(i7 + 1)) < 0) {
                            if (regionMatch(stringBuffer, i7, "CIA")) {
                                stringBuffer2.append('X');
                            } else if (!isLastChar(length, i7) && FRONTV.indexOf(stringBuffer.charAt(i7 + 1)) >= 0) {
                                stringBuffer2.append('S');
                            } else if ((isPreviousChar(stringBuffer, i7, 'S') && isNextChar(stringBuffer, i7, 'H')) || !isNextChar(stringBuffer, i7, 'H')) {
                                stringBuffer2.append('K');
                            } else if (i7 == 0 && length >= 3 && isVowel(stringBuffer, 2)) {
                                stringBuffer2.append('K');
                            } else {
                                stringBuffer2.append('X');
                            }
                        }
                        break;
                    case 'D':
                        if (!isLastChar(length, i7 + 1) && isNextChar(stringBuffer, i7, 'G')) {
                            int i10 = i7 + 2;
                            if (FRONTV.indexOf(stringBuffer.charAt(i10)) < 0) {
                                stringBuffer2.append('T');
                            } else {
                                stringBuffer2.append('J');
                                i7 = i10;
                            }
                        } else {
                            stringBuffer2.append('T');
                        }
                        break;
                    case 'F':
                    case 'J':
                    case 'L':
                    case 'M':
                    case 'N':
                    case 'R':
                        stringBuffer2.append(cCharAt);
                        break;
                    case 'G':
                        int i11 = i7 + 1;
                        if ((!isLastChar(length, i11) || !isNextChar(stringBuffer, i7, 'H')) && ((isLastChar(length, i11) || !isNextChar(stringBuffer, i7, 'H') || isVowel(stringBuffer, i7 + 2)) && (i7 <= 0 || (!regionMatch(stringBuffer, i7, "GN") && !regionMatch(stringBuffer, i7, "GNED"))))) {
                            boolean zIsPreviousChar = isPreviousChar(stringBuffer, i7, 'G');
                            if (isLastChar(length, i7) || FRONTV.indexOf(stringBuffer.charAt(i11)) < 0 || zIsPreviousChar) {
                                stringBuffer2.append('K');
                            } else {
                                stringBuffer2.append('J');
                            }
                        }
                        break;
                    case 'H':
                        if (!isLastChar(length, i7) && ((i7 <= 0 || VARSON.indexOf(stringBuffer.charAt(i7 - 1)) < 0) && isVowel(stringBuffer, i7 + 1))) {
                            stringBuffer2.append('H');
                        }
                        break;
                    case 'K':
                        if (i7 <= 0 || !isPreviousChar(stringBuffer, i7, 'C')) {
                            stringBuffer2.append(cCharAt);
                        }
                        break;
                    case 'P':
                        if (!isNextChar(stringBuffer, i7, 'H')) {
                            stringBuffer2.append(cCharAt);
                        } else {
                            stringBuffer2.append('F');
                        }
                        break;
                    case 'Q':
                        stringBuffer2.append('K');
                        break;
                    case 'S':
                        if (regionMatch(stringBuffer, i7, "SH") || regionMatch(stringBuffer, i7, "SIO") || regionMatch(stringBuffer, i7, "SIA")) {
                            stringBuffer2.append('X');
                        } else {
                            stringBuffer2.append('S');
                        }
                        break;
                    case 'T':
                        if (regionMatch(stringBuffer, i7, "TIA") || regionMatch(stringBuffer, i7, "TIO")) {
                            stringBuffer2.append('X');
                        } else if (!regionMatch(stringBuffer, i7, "TCH")) {
                            if (!regionMatch(stringBuffer, i7, "TH")) {
                                stringBuffer2.append('T');
                            } else {
                                stringBuffer2.append('0');
                            }
                        }
                        break;
                    case 'V':
                        stringBuffer2.append('F');
                        break;
                    case 'W':
                    case 'Y':
                        if (!isLastChar(length, i7) && isVowel(stringBuffer, i7 + 1)) {
                            stringBuffer2.append(cCharAt);
                        }
                        break;
                    case 'X':
                        stringBuffer2.append('K');
                        stringBuffer2.append('S');
                        break;
                    case 'Z':
                        stringBuffer2.append('S');
                        break;
                }
                i7++;
            } else {
                i7++;
            }
            if (stringBuffer2.length() > getMaxCodeLen()) {
                stringBuffer2.setLength(getMaxCodeLen());
            }
            z10 = z10;
        }
        return stringBuffer2.toString();
    }

    public void setMaxCodeLen(int i7) {
        this.maxCodeLen = i7;
    }

    @Override // org.apache.commons.codec.StringEncoder
    public String encode(String str) {
        return metaphone(str);
    }
}
