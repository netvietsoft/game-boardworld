package com.badlogic.gdx.utils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: loaded from: classes3.dex */
public final class h0 {
    /* JADX WARN: Code duplicated, block: B:103:0x011d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0123  */
    /* JADX WARN: Code duplicated, block: B:117:0x013d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x013f  */
    /* JADX WARN: Code duplicated, block: B:146:0x0104 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x011b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x00c2 A[PHI: r12
  0x00c2: PHI (r12v8 char) = (r12v2 char), (r12v3 char), (r12v4 char), (r12v5 char), (r12v6 char), (r12v1 char), (r12v1 char), (r12v1 char) binds: [B:60:0x00c0, B:59:0x00bd, B:58:0x00bb, B:57:0x00b9, B:56:0x00b6, B:139:0x00c2, B:102:0x011b, B:104:0x011e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:93:0x010c  */
    /* JADX WARN: Code duplicated, block: B:95:0x010f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0112 A[ADDED_TO_REGION] */
    public static void a(z<String, String> zVar, Reader reader) throws IOException {
        char c10;
        if (zVar == null) {
            throw new NullPointerException("properties cannot be null");
        }
        if (reader == null) {
            throw new NullPointerException("reader cannot be null");
        }
        char[] cArr = new char[40];
        BufferedReader bufferedReader = new BufferedReader(reader);
        int i10 = 1;
        int i11 = 0;
        boolean z10 = true;
        int i12 = -1;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            int i17 = bufferedReader.read();
            if (i17 == -1) {
                if (i14 == 2 && i15 <= 4) {
                    throw new IllegalArgumentException("Invalid Unicode sequence: expected format \\uxxxx");
                }
                if (i12 == -1 && i13 > 0) {
                    i12 = i13;
                }
                if (i12 >= 0) {
                    String str = new String(cArr, i11, i13);
                    String strSubstring = str.substring(i11, i12);
                    String strSubstring2 = str.substring(i12);
                    if (i14 == i10) {
                        strSubstring2 = strSubstring2 + WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR;
                    }
                    zVar.r(strSubstring, strSubstring2);
                    return;
                }
                return;
            }
            char c11 = (char) i17;
            if (i13 == cArr.length) {
                char[] cArr2 = new char[cArr.length * 2];
                System.arraycopy(cArr, i11, cArr2, i11, i13);
                cArr = cArr2;
            }
            if (i14 == 2) {
                int iDigit = Character.digit(c11, 16);
                if (iDigit >= 0) {
                    i16 = (i16 << 4) + iDigit;
                    i15++;
                    if (i15 < 4) {
                    }
                } else if (i15 <= 4) {
                    throw new IllegalArgumentException("Invalid Unicode sequence: illegal character");
                }
                cArr[i13] = (char) i16;
                i13++;
                i14 = i11;
                if (c11 != '\n') {
                }
            }
            if (i14 == i10) {
                if (c11 == '\n') {
                    i14 = 5;
                    i11 = 0;
                } else if (c11 != '\r') {
                    if (c11 == 'b') {
                        c11 = '\b';
                    } else if (c11 == 'f') {
                        c11 = '\f';
                    } else if (c11 == 'n') {
                        c11 = '\n';
                    } else if (c11 == 'r') {
                        c11 = '\r';
                    } else if (c11 == 't') {
                        c11 = '\t';
                    } else if (c11 == 'u') {
                        i11 = 0;
                        i14 = 2;
                        i15 = 0;
                        i16 = 0;
                    }
                    i14 = 0;
                    if (i14 == 4) {
                        i12 = i13;
                        i14 = 0;
                    }
                    cArr[i13] = c11;
                    i13++;
                    i10 = 1;
                    i11 = 0;
                    z10 = false;
                } else {
                    i11 = 0;
                    i14 = 3;
                }
            } else if (c11 != '\n') {
                if (c11 == '\r') {
                    if (i13 <= 0 || (i13 == 0 && i12 == 0)) {
                        if (i12 == -1) {
                            i12 = i13;
                        }
                        i11 = 0;
                        String str2 = new String(cArr, 0, i13);
                        zVar.r(str2.substring(0, i12), str2.substring(i12));
                    } else {
                        i11 = 0;
                    }
                    i12 = -1;
                    i13 = i11;
                    i14 = i13;
                    i10 = 1;
                    z10 = true;
                } else if (c11 == '!' || c11 == '#') {
                    if (z10) {
                        do {
                            int i18 = bufferedReader.read();
                            if (i18 == -1 || (c10 = (char) i18) == '\r') {
                                break;
                            }
                        } while (c10 != '\n');
                    } else {
                        if (Character.isSpace(c11)) {
                            if (i14 == 3) {
                                i14 = 5;
                            }
                            if (i13 == 0 && i13 != i12 && i14 != 5) {
                                if (i12 == -1) {
                                    i14 = 4;
                                }
                            }
                        }
                        if (i14 != 5 || i14 == 3) {
                            i14 = 0;
                        }
                        if (i14 == 4) {
                            i12 = i13;
                            i14 = 0;
                        }
                        cArr[i13] = c11;
                        i13++;
                        i10 = 1;
                        i11 = 0;
                        z10 = false;
                    }
                    i10 = 1;
                    i11 = 0;
                } else if (c11 == ':' || c11 == '=') {
                    if (i12 == -1) {
                        i12 = i13;
                        i10 = 1;
                        i11 = 0;
                        i14 = 0;
                    } else {
                        if (Character.isSpace(c11)) {
                            if (i14 == 3) {
                                i14 = 5;
                            }
                            if (i13 == 0) {
                            }
                            i10 = 1;
                            i11 = 0;
                        }
                        if (i14 != 5) {
                            i14 = 0;
                        } else {
                            i14 = 0;
                        }
                        if (i14 == 4) {
                            i12 = i13;
                            i14 = 0;
                        }
                        cArr[i13] = c11;
                        i13++;
                        i10 = 1;
                        i11 = 0;
                        z10 = false;
                    }
                } else if (c11 != '\\') {
                    if (Character.isSpace(c11)) {
                        if (i14 == 3) {
                            i14 = 5;
                        }
                        if (i13 == 0) {
                        }
                        i10 = 1;
                        i11 = 0;
                    }
                    if (i14 != 5) {
                        i14 = 0;
                    } else {
                        i14 = 0;
                    }
                    if (i14 == 4) {
                        i12 = i13;
                        i14 = 0;
                    }
                    cArr[i13] = c11;
                    i13++;
                    i10 = 1;
                    i11 = 0;
                    z10 = false;
                } else {
                    if (i14 == 4) {
                        i12 = i13;
                    }
                    i10 = 1;
                    i11 = 0;
                    i14 = 1;
                }
            } else if (i14 == 3) {
                i14 = 5;
                i10 = 1;
                i11 = 0;
            } else {
                if (i13 <= 0) {
                    if (i12 == -1) {
                        i12 = i13;
                    }
                    i11 = 0;
                    String str3 = new String(cArr, 0, i13);
                    zVar.r(str3.substring(0, i12), str3.substring(i12));
                } else {
                    if (i12 == -1) {
                        i12 = i13;
                    }
                    i11 = 0;
                    String str4 = new String(cArr, 0, i13);
                    zVar.r(str4.substring(0, i12), str4.substring(i12));
                }
                i12 = -1;
                i13 = i11;
                i14 = i13;
                i10 = 1;
                z10 = true;
            }
        }
    }
}
