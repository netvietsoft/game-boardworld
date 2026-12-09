package com.badlogic.gdx.utils;

import com.applovin.shadow.okio.Utf8;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class JsonReader {
    static final int json_en_array = 23;
    static final int json_en_main = 1;
    static final int json_en_object = 5;
    static final int json_error = 0;
    static final int json_first_final = 35;
    static final int json_start = 1;
    private JsonValue current;
    private final b<JsonValue> elements = new b<>(8);
    private JsonValue root;
    private boolean stop;
    private static final byte[] _json_actions = init__json_actions_0();
    private static final short[] _json_key_offsets = init__json_key_offsets_0();
    private static final char[] _json_trans_keys = init__json_trans_keys_0();
    private static final byte[] _json_single_lengths = init__json_single_lengths_0();
    private static final byte[] _json_range_lengths = init__json_range_lengths_0();
    private static final short[] _json_index_offsets = init__json_index_offsets_0();
    private static final byte[] _json_indicies = init__json_indicies_0();
    private static final byte[] _json_trans_targs = init__json_trans_targs_0();
    private static final byte[] _json_trans_actions = init__json_trans_actions_0();
    private static final byte[] _json_eof_actions = init__json_eof_actions_0();

    private void addChild(String str, JsonValue jsonValue) {
        jsonValue.setName(str);
        JsonValue jsonValue2 = this.current;
        if (jsonValue2 == null) {
            this.current = jsonValue;
            this.root = jsonValue;
        } else if (jsonValue2.isArray() || this.current.isObject()) {
            this.current.addChild(jsonValue);
        } else {
            this.root = this.current;
        }
    }

    private static byte[] init__json_actions_0() {
        return new byte[]{0, 1, 1, 1, 2, 1, 3, 1, 4, 1, 5, 1, 6, 1, 7, 1, 8, 2, 0, 7, 2, 0, 8, 2, 1, 3, 2, 1, 5};
    }

    private static byte[] init__json_eof_actions_0() {
        return new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0};
    }

    private static short[] init__json_index_offsets_0() {
        return new short[]{0, 0, 11, 14, 16, 19, 28, 34, 40, 43, 54, 62, 70, 79, 81, 90, 93, 96, 105, 108, 111, 113, 116, 119, 130, 138, 146, 157, 159, 170, 173, 176, 187, 190, 193, 196, 201, 206, 207};
    }

    private static byte[] init__json_indicies_0() {
        return new byte[]{1, 1, 2, 3, 4, 3, 5, 3, 6, 1, 0, 7, 7, 3, 8, 3, 9, 9, 3, 11, 11, 12, 13, 14, 3, 15, 11, 10, 16, 16, 17, 18, 16, 3, 19, 19, 20, 21, 19, 3, 22, 22, 3, 21, 21, 24, 3, 25, 3, 26, 3, 27, 21, 23, 28, 29, 29, 28, 30, 31, 32, 3, 33, 34, 34, 33, 13, 35, 15, 3, 34, 34, 12, 36, 37, 3, 15, 34, 10, 16, 3, 36, 36, 12, 3, 38, 3, 3, 36, 10, 39, 39, 3, 40, 40, 3, 13, 13, 12, 3, 41, 3, 15, 13, 10, 42, 42, 3, 43, 43, 3, 28, 3, 44, 44, 3, 45, 45, 3, 47, 47, 48, 49, 50, 3, 51, 52, 53, 47, 46, 54, 55, 55, 54, 56, 57, 58, 3, 59, 60, 60, 59, 49, 61, 52, 3, 60, 60, 48, 62, Utf8.REPLACEMENT_BYTE, 3, 51, 52, 53, 60, 46, 54, 3, 62, 62, 48, 3, 64, 3, 51, 3, 53, 62, 46, 65, 65, 3, 66, 66, 3, 49, 49, 48, 3, 67, 3, 51, 52, 53, 49, 46, 68, 68, 3, 69, 69, 3, 70, 70, 3, 8, 8, 71, 8, 3, 72, 72, 73, 72, 3, 3, 3, 0};
    }

    private static short[] init__json_key_offsets_0() {
        return new short[]{0, 0, 11, 13, 14, 16, 25, 31, 37, 39, 50, 57, 64, 73, 74, 83, 85, 87, 96, 98, 100, 101, 103, 105, 116, 123, 130, 141, 142, 153, 155, 157, 168, 170, 172, 174, 179, 184, 184};
    }

    private static byte[] init__json_range_lengths_0() {
        return new byte[]{0, 1, 0, 0, 0, 1, 1, 1, 0, 1, 0, 0, 1, 0, 1, 0, 0, 1, 0, 0, 0, 0, 0, 1, 0, 0, 1, 0, 1, 0, 0, 1, 0, 0, 0, 1, 1, 0, 0};
    }

    private static byte[] init__json_single_lengths_0() {
        return new byte[]{0, 9, 2, 1, 2, 7, 4, 4, 2, 9, 7, 7, 7, 1, 7, 2, 2, 7, 2, 2, 1, 2, 2, 9, 7, 7, 9, 1, 9, 2, 2, 9, 2, 2, 2, 3, 3, 0, 0};
    }

    private static byte[] init__json_trans_actions_0() {
        return new byte[]{13, 0, 15, 0, 0, 7, 3, 11, 1, 11, 17, 0, 20, 0, 0, 5, 1, 1, 1, 0, 0, 0, 11, 13, 15, 0, 7, 3, 1, 1, 1, 1, 23, 0, 0, 0, 0, 0, 0, 11, 11, 0, 11, 11, 11, 11, 13, 0, 15, 0, 0, 7, 9, 3, 1, 1, 1, 1, 26, 0, 0, 0, 0, 0, 0, 11, 11, 0, 11, 11, 11, 1, 0, 0};
    }

    private static char[] init__json_trans_keys_0() {
        return new char[]{'\r', ' ', '\"', ',', '/', ':', '[', ']', '{', '\t', '\n', '*', '/', '\"', '*', '/', '\r', ' ', '\"', ',', '/', ':', '}', '\t', '\n', '\r', ' ', '/', ':', '\t', '\n', '\r', ' ', '/', ':', '\t', '\n', '*', '/', '\r', ' ', '\"', ',', '/', ':', '[', ']', '{', '\t', '\n', '\t', '\n', '\r', ' ', ',', '/', '}', '\t', '\n', '\r', ' ', ',', '/', '}', '\r', ' ', '\"', ',', '/', ':', '}', '\t', '\n', '\"', '\r', ' ', '\"', ',', '/', ':', '}', '\t', '\n', '*', '/', '*', '/', '\r', ' ', '\"', ',', '/', ':', '}', '\t', '\n', '*', '/', '*', '/', '\"', '*', '/', '*', '/', '\r', ' ', '\"', ',', '/', ':', '[', ']', '{', '\t', '\n', '\t', '\n', '\r', ' ', ',', '/', ']', '\t', '\n', '\r', ' ', ',', '/', ']', '\r', ' ', '\"', ',', '/', ':', '[', ']', '{', '\t', '\n', '\"', '\r', ' ', '\"', ',', '/', ':', '[', ']', '{', '\t', '\n', '*', '/', '*', '/', '\r', ' ', '\"', ',', '/', ':', '[', ']', '{', '\t', '\n', '*', '/', '*', '/', '*', '/', '\r', ' ', '/', '\t', '\n', '\r', ' ', '/', '\t', '\n', 0};
    }

    private static byte[] init__json_trans_targs_0() {
        return new byte[]{35, 1, 3, 0, 4, 36, 36, 36, 36, 1, 6, 5, 13, 17, 22, 37, 7, 8, 9, 7, 8, 9, 7, 10, 20, 21, 11, 11, 11, 12, 17, 19, 37, 11, 12, 19, 14, 16, 15, 14, 12, 18, 17, 11, 9, 5, 24, 23, 27, 31, 34, 25, 38, 25, 25, 26, 31, 33, 38, 25, 26, 33, 28, 30, 29, 28, 26, 32, 31, 25, 23, 2, 36, 2};
    }

    public void bool(String str, boolean z10) {
        addChild(str, new JsonValue(z10));
    }

    public boolean isStopped() {
        return this.stop;
    }

    public void number(String str, double d10, String str2) {
        addChild(str, new JsonValue(d10, str2));
    }

    public JsonValue parse(String str) {
        char[] charArray = str.toCharArray();
        return parse(charArray, 0, charArray.length);
    }

    public void pop() {
        this.root = this.elements.pop();
        b<JsonValue> bVar = this.elements;
        this.current = bVar.f33589b > 0 ? bVar.peek() : null;
    }

    public void startArray(String str) {
        JsonValue jsonValue = new JsonValue(JsonValue.ValueType.array);
        if (this.current != null) {
            addChild(str, jsonValue);
        }
        this.elements.a(jsonValue);
        this.current = jsonValue;
    }

    public void startObject(String str) {
        JsonValue jsonValue = new JsonValue(JsonValue.ValueType.object);
        if (this.current != null) {
            addChild(str, jsonValue);
        }
        this.elements.a(jsonValue);
        this.current = jsonValue;
    }

    public void stop() {
        this.stop = true;
    }

    public void string(String str, String str2) {
        addChild(str, new JsonValue(str2));
    }

    public String unescape(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(length + 16);
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            char cCharAt = str.charAt(i10);
            if (cCharAt != '\\') {
                sb.append(cCharAt);
                i10 = i11;
            } else {
                if (i11 == length) {
                    break;
                }
                int i12 = i10 + 2;
                char cCharAt2 = str.charAt(i11);
                if (cCharAt2 == 'u') {
                    i10 += 6;
                    sb.append(Character.toChars(Integer.parseInt(str.substring(i12, i10), 16)));
                } else {
                    if (cCharAt2 != '\"' && cCharAt2 != '/' && cCharAt2 != '\\') {
                        if (cCharAt2 == 'b') {
                            cCharAt2 = '\b';
                        } else if (cCharAt2 == 'f') {
                            cCharAt2 = '\f';
                        } else if (cCharAt2 == 'n') {
                            cCharAt2 = '\n';
                        } else if (cCharAt2 == 'r') {
                            cCharAt2 = '\r';
                        } else {
                            if (cCharAt2 != 't') {
                                throw new SerializationException("Illegal escaped character: \\" + cCharAt2);
                            }
                            cCharAt2 = '\t';
                        }
                    }
                    sb.append(cCharAt2);
                    i10 = i12;
                }
            }
        }
        return sb.toString();
    }

    public void number(String str, long j10, String str2) {
        addChild(str, new JsonValue(j10, str2));
    }

    public JsonValue parse(Reader reader) {
        char[] cArr = new char[1024];
        int i10 = 0;
        while (true) {
            try {
                try {
                    int i11 = reader.read(cArr, i10, cArr.length - i10);
                    if (i11 == -1) {
                        p0.a(reader);
                        return parse(cArr, 0, i10);
                    }
                    if (i11 == 0) {
                        char[] cArr2 = new char[cArr.length * 2];
                        System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
                        cArr = cArr2;
                    } else {
                        i10 += i11;
                    }
                } catch (IOException e10) {
                    throw new SerializationException("Error reading input.", e10);
                }
            } catch (Throwable th) {
                p0.a(reader);
                throw th;
            }
        }
    }

    public JsonValue parse(InputStream inputStream) {
        try {
            return parse(new InputStreamReader(inputStream, C.UTF8_NAME));
        } catch (Exception e10) {
            throw new SerializationException("Error reading stream.", e10);
        }
    }

    public JsonValue parse(i3.a aVar) {
        try {
            try {
                return parse(aVar.p(C.UTF8_NAME));
            } catch (Exception e10) {
                throw new SerializationException("Error parsing file: " + aVar, e10);
            }
        } catch (Exception e11) {
            throw new SerializationException("Error reading file: " + aVar, e11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0178  */
    /* JADX WARN: Code duplicated, block: B:130:0x01b4 A[LOOP:7: B:341:0x017c->B:130:0x01b4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:136:0x01c6 A[Catch: RuntimeException -> 0x013a, LOOP:6: B:134:0x01be->B:136:0x01c6, LOOP_END, TryCatch #5 {RuntimeException -> 0x013a, blocks: (B:248:0x0389, B:256:0x03a3, B:262:0x03b7, B:267:0x03c2, B:270:0x03cb, B:60:0x0118, B:134:0x01be, B:136:0x01c6, B:138:0x01d2, B:141:0x01de, B:143:0x01e4, B:144:0x01e7, B:145:0x01eb, B:147:0x01ef, B:149:0x01f5), top: B:351:0x0118 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x01d2 A[Catch: RuntimeException -> 0x013a, TryCatch #5 {RuntimeException -> 0x013a, blocks: (B:248:0x0389, B:256:0x03a3, B:262:0x03b7, B:267:0x03c2, B:270:0x03cb, B:60:0x0118, B:134:0x01be, B:136:0x01c6, B:138:0x01d2, B:141:0x01de, B:143:0x01e4, B:144:0x01e7, B:145:0x01eb, B:147:0x01ef, B:149:0x01f5), top: B:351:0x0118 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x01dc A[ADDED_TO_REGION, LOOP:8: B:140:0x01dc->B:143:0x01e4, LOOP_START, PHI: r5
  0x01dc: PHI (r5v50 int) = (r5v46 int), (r5v52 int) binds: [B:139:0x01da, B:143:0x01e4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:145:0x01eb A[Catch: RuntimeException -> 0x013a, LOOP:9: B:145:0x01eb->B:154:0x01fe, LOOP_START, PHI: r5
  0x01eb: PHI (r5v47 int) = (r5v46 int), (r5v48 int) binds: [B:139:0x01da, B:154:0x01fe] A[DONT_GENERATE, DONT_INLINE], TryCatch #5 {RuntimeException -> 0x013a, blocks: (B:248:0x0389, B:256:0x03a3, B:262:0x03b7, B:267:0x03c2, B:270:0x03cb, B:60:0x0118, B:134:0x01be, B:136:0x01c6, B:138:0x01d2, B:141:0x01de, B:143:0x01e4, B:144:0x01e7, B:145:0x01eb, B:147:0x01ef, B:149:0x01f5), top: B:351:0x0118 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x0210 A[Catch: RuntimeException -> 0x0220, TryCatch #4 {RuntimeException -> 0x0220, blocks: (B:56:0x0103, B:157:0x0207, B:160:0x0210, B:165:0x0224, B:168:0x022f, B:170:0x0232, B:171:0x023a, B:172:0x024d, B:175:0x0256, B:176:0x025b, B:179:0x0266, B:181:0x0269, B:182:0x0271, B:183:0x0283, B:185:0x028e, B:225:0x0310, B:189:0x029d, B:191:0x02a3, B:193:0x02ad, B:195:0x02b3, B:196:0x02b8, B:198:0x02be, B:201:0x02c7, B:218:0x02f6, B:220:0x0300, B:223:0x030c), top: B:349:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x022f A[Catch: RuntimeException -> 0x0220, TryCatch #4 {RuntimeException -> 0x0220, blocks: (B:56:0x0103, B:157:0x0207, B:160:0x0210, B:165:0x0224, B:168:0x022f, B:170:0x0232, B:171:0x023a, B:172:0x024d, B:175:0x0256, B:176:0x025b, B:179:0x0266, B:181:0x0269, B:182:0x0271, B:183:0x0283, B:185:0x028e, B:225:0x0310, B:189:0x029d, B:191:0x02a3, B:193:0x02ad, B:195:0x02b3, B:196:0x02b8, B:198:0x02be, B:201:0x02c7, B:218:0x02f6, B:220:0x0300, B:223:0x030c), top: B:349:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x0232 A[Catch: RuntimeException -> 0x0220, TryCatch #4 {RuntimeException -> 0x0220, blocks: (B:56:0x0103, B:157:0x0207, B:160:0x0210, B:165:0x0224, B:168:0x022f, B:170:0x0232, B:171:0x023a, B:172:0x024d, B:175:0x0256, B:176:0x025b, B:179:0x0266, B:181:0x0269, B:182:0x0271, B:183:0x0283, B:185:0x028e, B:225:0x0310, B:189:0x029d, B:191:0x02a3, B:193:0x02ad, B:195:0x02b3, B:196:0x02b8, B:198:0x02be, B:201:0x02c7, B:218:0x02f6, B:220:0x0300, B:223:0x030c), top: B:349:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0256 A[Catch: RuntimeException -> 0x0220, TryCatch #4 {RuntimeException -> 0x0220, blocks: (B:56:0x0103, B:157:0x0207, B:160:0x0210, B:165:0x0224, B:168:0x022f, B:170:0x0232, B:171:0x023a, B:172:0x024d, B:175:0x0256, B:176:0x025b, B:179:0x0266, B:181:0x0269, B:182:0x0271, B:183:0x0283, B:185:0x028e, B:225:0x0310, B:189:0x029d, B:191:0x02a3, B:193:0x02ad, B:195:0x02b3, B:196:0x02b8, B:198:0x02be, B:201:0x02c7, B:218:0x02f6, B:220:0x0300, B:223:0x030c), top: B:349:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x0266 A[Catch: RuntimeException -> 0x0220, TryCatch #4 {RuntimeException -> 0x0220, blocks: (B:56:0x0103, B:157:0x0207, B:160:0x0210, B:165:0x0224, B:168:0x022f, B:170:0x0232, B:171:0x023a, B:172:0x024d, B:175:0x0256, B:176:0x025b, B:179:0x0266, B:181:0x0269, B:182:0x0271, B:183:0x0283, B:185:0x028e, B:225:0x0310, B:189:0x029d, B:191:0x02a3, B:193:0x02ad, B:195:0x02b3, B:196:0x02b8, B:198:0x02be, B:201:0x02c7, B:218:0x02f6, B:220:0x0300, B:223:0x030c), top: B:349:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:181:0x0269 A[Catch: RuntimeException -> 0x0220, TryCatch #4 {RuntimeException -> 0x0220, blocks: (B:56:0x0103, B:157:0x0207, B:160:0x0210, B:165:0x0224, B:168:0x022f, B:170:0x0232, B:171:0x023a, B:172:0x024d, B:175:0x0256, B:176:0x025b, B:179:0x0266, B:181:0x0269, B:182:0x0271, B:183:0x0283, B:185:0x028e, B:225:0x0310, B:189:0x029d, B:191:0x02a3, B:193:0x02ad, B:195:0x02b3, B:196:0x02b8, B:198:0x02be, B:201:0x02c7, B:218:0x02f6, B:220:0x0300, B:223:0x030c), top: B:349:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x0283 A[Catch: RuntimeException -> 0x0220, TryCatch #4 {RuntimeException -> 0x0220, blocks: (B:56:0x0103, B:157:0x0207, B:160:0x0210, B:165:0x0224, B:168:0x022f, B:170:0x0232, B:171:0x023a, B:172:0x024d, B:175:0x0256, B:176:0x025b, B:179:0x0266, B:181:0x0269, B:182:0x0271, B:183:0x0283, B:185:0x028e, B:225:0x0310, B:189:0x029d, B:191:0x02a3, B:193:0x02ad, B:195:0x02b3, B:196:0x02b8, B:198:0x02be, B:201:0x02c7, B:218:0x02f6, B:220:0x0300, B:223:0x030c), top: B:349:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:185:0x028e A[Catch: RuntimeException -> 0x0220, TryCatch #4 {RuntimeException -> 0x0220, blocks: (B:56:0x0103, B:157:0x0207, B:160:0x0210, B:165:0x0224, B:168:0x022f, B:170:0x0232, B:171:0x023a, B:172:0x024d, B:175:0x0256, B:176:0x025b, B:179:0x0266, B:181:0x0269, B:182:0x0271, B:183:0x0283, B:185:0x028e, B:225:0x0310, B:189:0x029d, B:191:0x02a3, B:193:0x02ad, B:195:0x02b3, B:196:0x02b8, B:198:0x02be, B:201:0x02c7, B:218:0x02f6, B:220:0x0300, B:223:0x030c), top: B:349:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:187:0x0294  */
    /* JADX WARN: Code duplicated, block: B:188:0x029b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:189:0x029d A[Catch: RuntimeException -> 0x0220, TryCatch #4 {RuntimeException -> 0x0220, blocks: (B:56:0x0103, B:157:0x0207, B:160:0x0210, B:165:0x0224, B:168:0x022f, B:170:0x0232, B:171:0x023a, B:172:0x024d, B:175:0x0256, B:176:0x025b, B:179:0x0266, B:181:0x0269, B:182:0x0271, B:183:0x0283, B:185:0x028e, B:225:0x0310, B:189:0x029d, B:191:0x02a3, B:193:0x02ad, B:195:0x02b3, B:196:0x02b8, B:198:0x02be, B:201:0x02c7, B:218:0x02f6, B:220:0x0300, B:223:0x030c), top: B:349:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:191:0x02a3 A[Catch: RuntimeException -> 0x0220, TryCatch #4 {RuntimeException -> 0x0220, blocks: (B:56:0x0103, B:157:0x0207, B:160:0x0210, B:165:0x0224, B:168:0x022f, B:170:0x0232, B:171:0x023a, B:172:0x024d, B:175:0x0256, B:176:0x025b, B:179:0x0266, B:181:0x0269, B:182:0x0271, B:183:0x0283, B:185:0x028e, B:225:0x0310, B:189:0x029d, B:191:0x02a3, B:193:0x02ad, B:195:0x02b3, B:196:0x02b8, B:198:0x02be, B:201:0x02c7, B:218:0x02f6, B:220:0x0300, B:223:0x030c), top: B:349:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:193:0x02ad A[Catch: RuntimeException -> 0x0220, TryCatch #4 {RuntimeException -> 0x0220, blocks: (B:56:0x0103, B:157:0x0207, B:160:0x0210, B:165:0x0224, B:168:0x022f, B:170:0x0232, B:171:0x023a, B:172:0x024d, B:175:0x0256, B:176:0x025b, B:179:0x0266, B:181:0x0269, B:182:0x0271, B:183:0x0283, B:185:0x028e, B:225:0x0310, B:189:0x029d, B:191:0x02a3, B:193:0x02ad, B:195:0x02b3, B:196:0x02b8, B:198:0x02be, B:201:0x02c7, B:218:0x02f6, B:220:0x0300, B:223:0x030c), top: B:349:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:195:0x02b3 A[Catch: RuntimeException -> 0x0220, TryCatch #4 {RuntimeException -> 0x0220, blocks: (B:56:0x0103, B:157:0x0207, B:160:0x0210, B:165:0x0224, B:168:0x022f, B:170:0x0232, B:171:0x023a, B:172:0x024d, B:175:0x0256, B:176:0x025b, B:179:0x0266, B:181:0x0269, B:182:0x0271, B:183:0x0283, B:185:0x028e, B:225:0x0310, B:189:0x029d, B:191:0x02a3, B:193:0x02ad, B:195:0x02b3, B:196:0x02b8, B:198:0x02be, B:201:0x02c7, B:218:0x02f6, B:220:0x0300, B:223:0x030c), top: B:349:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:196:0x02b8 A[Catch: RuntimeException -> 0x0220, TryCatch #4 {RuntimeException -> 0x0220, blocks: (B:56:0x0103, B:157:0x0207, B:160:0x0210, B:165:0x0224, B:168:0x022f, B:170:0x0232, B:171:0x023a, B:172:0x024d, B:175:0x0256, B:176:0x025b, B:179:0x0266, B:181:0x0269, B:182:0x0271, B:183:0x0283, B:185:0x028e, B:225:0x0310, B:189:0x029d, B:191:0x02a3, B:193:0x02ad, B:195:0x02b3, B:196:0x02b8, B:198:0x02be, B:201:0x02c7, B:218:0x02f6, B:220:0x0300, B:223:0x030c), top: B:349:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:198:0x02be A[Catch: RuntimeException -> 0x0220, TryCatch #4 {RuntimeException -> 0x0220, blocks: (B:56:0x0103, B:157:0x0207, B:160:0x0210, B:165:0x0224, B:168:0x022f, B:170:0x0232, B:171:0x023a, B:172:0x024d, B:175:0x0256, B:176:0x025b, B:179:0x0266, B:181:0x0269, B:182:0x0271, B:183:0x0283, B:185:0x028e, B:225:0x0310, B:189:0x029d, B:191:0x02a3, B:193:0x02ad, B:195:0x02b3, B:196:0x02b8, B:198:0x02be, B:201:0x02c7, B:218:0x02f6, B:220:0x0300, B:223:0x030c), top: B:349:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:199:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:201:0x02c7 A[Catch: RuntimeException -> 0x0220, TRY_LEAVE, TryCatch #4 {RuntimeException -> 0x0220, blocks: (B:56:0x0103, B:157:0x0207, B:160:0x0210, B:165:0x0224, B:168:0x022f, B:170:0x0232, B:171:0x023a, B:172:0x024d, B:175:0x0256, B:176:0x025b, B:179:0x0266, B:181:0x0269, B:182:0x0271, B:183:0x0283, B:185:0x028e, B:225:0x0310, B:189:0x029d, B:191:0x02a3, B:193:0x02ad, B:195:0x02b3, B:196:0x02b8, B:198:0x02be, B:201:0x02c7, B:218:0x02f6, B:220:0x0300, B:223:0x030c), top: B:349:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:204:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:214:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:219:0x02fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:220:0x0300 A[Catch: RuntimeException -> 0x0220, NumberFormatException -> 0x030c, TRY_LEAVE, TryCatch #4 {RuntimeException -> 0x0220, blocks: (B:56:0x0103, B:157:0x0207, B:160:0x0210, B:165:0x0224, B:168:0x022f, B:170:0x0232, B:171:0x023a, B:172:0x024d, B:175:0x0256, B:176:0x025b, B:179:0x0266, B:181:0x0269, B:182:0x0271, B:183:0x0283, B:185:0x028e, B:225:0x0310, B:189:0x029d, B:191:0x02a3, B:193:0x02ad, B:195:0x02b3, B:196:0x02b8, B:198:0x02be, B:201:0x02c7, B:218:0x02f6, B:220:0x0300, B:223:0x030c), top: B:349:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:222:0x0308  */
    /* JADX WARN: Code duplicated, block: B:228:0x0316  */
    /* JADX WARN: Code duplicated, block: B:229:0x031b  */
    /* JADX WARN: Code duplicated, block: B:238:0x0356  */
    /* JADX WARN: Code duplicated, block: B:243:0x036e A[Catch: RuntimeException -> 0x0419, TryCatch #8 {RuntimeException -> 0x0419, blocks: (B:240:0x0360, B:241:0x036a, B:243:0x036e, B:246:0x0380, B:253:0x039c, B:259:0x03b0, B:264:0x03bb), top: B:357:0x0360 }] */
    /* JADX WARN: Code duplicated, block: B:245:0x0377  */
    /* JADX WARN: Code duplicated, block: B:246:0x0380 A[Catch: RuntimeException -> 0x0419, TRY_LEAVE, TryCatch #8 {RuntimeException -> 0x0419, blocks: (B:240:0x0360, B:241:0x036a, B:243:0x036e, B:246:0x0380, B:253:0x039c, B:259:0x03b0, B:264:0x03bb), top: B:357:0x0360 }] */
    /* JADX WARN: Code duplicated, block: B:248:0x0389 A[Catch: RuntimeException -> 0x013a, TRY_ENTER, TRY_LEAVE, TryCatch #5 {RuntimeException -> 0x013a, blocks: (B:248:0x0389, B:256:0x03a3, B:262:0x03b7, B:267:0x03c2, B:270:0x03cb, B:60:0x0118, B:134:0x01be, B:136:0x01c6, B:138:0x01d2, B:141:0x01de, B:143:0x01e4, B:144:0x01e7, B:145:0x01eb, B:147:0x01ef, B:149:0x01f5), top: B:351:0x0118 }] */
    /* JADX WARN: Code duplicated, block: B:251:0x0390  */
    /* JADX WARN: Code duplicated, block: B:252:0x039a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:253:0x039c A[Catch: RuntimeException -> 0x0419, TRY_ENTER, TRY_LEAVE, TryCatch #8 {RuntimeException -> 0x0419, blocks: (B:240:0x0360, B:241:0x036a, B:243:0x036e, B:246:0x0380, B:253:0x039c, B:259:0x03b0, B:264:0x03bb), top: B:357:0x0360 }] */
    /* JADX WARN: Code duplicated, block: B:255:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:258:0x03af  */
    /* JADX WARN: Code duplicated, block: B:261:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:264:0x03bb A[Catch: RuntimeException -> 0x0419, TRY_ENTER, TRY_LEAVE, TryCatch #8 {RuntimeException -> 0x0419, blocks: (B:240:0x0360, B:241:0x036a, B:243:0x036e, B:246:0x0380, B:253:0x039c, B:259:0x03b0, B:264:0x03bb), top: B:357:0x0360 }] */
    /* JADX WARN: Code duplicated, block: B:266:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:268:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:270:0x03cb A[Catch: RuntimeException -> 0x013a, TRY_LEAVE, TryCatch #5 {RuntimeException -> 0x013a, blocks: (B:248:0x0389, B:256:0x03a3, B:262:0x03b7, B:267:0x03c2, B:270:0x03cb, B:60:0x0118, B:134:0x01be, B:136:0x01c6, B:138:0x01d2, B:141:0x01de, B:143:0x01e4, B:144:0x01e7, B:145:0x01eb, B:147:0x01ef, B:149:0x01f5), top: B:351:0x0118 }] */
    /* JADX WARN: Code duplicated, block: B:273:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:275:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:283:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:284:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:289:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:293:0x040c  */
    /* JADX WARN: Code duplicated, block: B:295:0x0411 A[Catch: RuntimeException -> 0x0409, NumberFormatException -> 0x0423, TRY_LEAVE, TryCatch #2 {NumberFormatException -> 0x0423, blocks: (B:290:0x0401, B:295:0x0411), top: B:345:0x0401 }] */
    /* JADX WARN: Code duplicated, block: B:299:0x041c  */
    /* JADX WARN: Code duplicated, block: B:305:0x042d  */
    /* JADX WARN: Code duplicated, block: B:315:0x044e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:316:0x0450  */
    /* JADX WARN: Code duplicated, block: B:318:0x0454  */
    /* JADX WARN: Code duplicated, block: B:320:0x045a  */
    /* JADX WARN: Code duplicated, block: B:324:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:326:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:328:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:334:0x04c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:336:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:349:0x0103 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:357:0x0360 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:0x02f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:0x0224 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:365:0x025b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:366:0x020e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:367:0x0254 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:368:0x043c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:0x0352 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:370:0x0207 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:371:0x024d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:372:0x034a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:373:0x035e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:375:0x033d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:376:0x032e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:377:0x022d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:378:0x0264 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:396:0x012d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:400:0x045c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:401:0x01bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:408:0x01b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:422:0x02f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:425:0x02e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:428:0x042b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:429:0x0439 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:432:0x03f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ef A[Catch: RuntimeException -> 0x0099, TRY_LEAVE, TryCatch #6 {RuntimeException -> 0x0099, blocks: (B:37:0x00a3, B:39:0x00a9, B:41:0x00b1, B:42:0x00b4, B:44:0x00ca, B:46:0x00d1, B:48:0x00d7, B:49:0x00da, B:50:0x00e1, B:52:0x00ef, B:27:0x007e, B:29:0x0088, B:32:0x0091, B:33:0x0094), top: B:353:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x010c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0114  */
    /* JADX WARN: Code duplicated, block: B:63:0x011e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0125  */
    /* JADX WARN: Code duplicated, block: B:73:0x013d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0141  */
    /* JADX WARN: Code duplicated, block: B:99:0x0171 A[LOOP:5: B:343:0x0143->B:99:0x0171, LOOP_END] */
    /* JADX WARN: Failed to find 'out' block for switch in B:57:0x0109. Please report as an issue. */
    /* JADX WARN: Instruction removed from duplicated block: B:336:0x04cc, please report this as an issue */
    public JsonValue parse(char[] cArr, int i10, int i11) {
        int i12;
        int i13;
        int[] iArr;
        int i14;
        int i15;
        int i16;
        int i17;
        String str;
        String str2;
        String str3;
        String str4;
        int i18;
        boolean z10;
        boolean z11;
        char c10;
        RuntimeException runtimeException;
        b<JsonValue> bVar;
        JsonValue jsonValuePeek;
        int i19;
        int i20;
        short s10;
        short s11;
        byte b10;
        char c11;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        byte b11;
        byte b12;
        byte b13;
        int i26;
        boolean z12;
        boolean z13;
        String str5;
        boolean z14;
        int i27;
        int i28;
        int i29;
        int i30;
        byte b14;
        byte b15;
        byte b16;
        String str6;
        boolean z15;
        boolean z16;
        char c12;
        int i31;
        int i32;
        char c13;
        int i33;
        char c14;
        int i34;
        char c15;
        int i35;
        char c16;
        char c17;
        boolean z17;
        char c18;
        short s12;
        this.stop = false;
        int i36 = 0;
        char c19 = 0;
        int i37 = 0;
        boolean z18 = false;
        boolean z19 = false;
        boolean z20 = false;
        int[] iArrCopyOf = new int[4];
        int i38 = 1;
        String str7 = null;
        int i39 = i10;
        while (true) {
            String str8 = "null";
            String str9 = "false";
            int i40 = i38;
            try {
                try {
                    if (c19 != 0) {
                        i12 = i37;
                        if (c19 != 1) {
                            if (c19 != 2) {
                                if (c19 == 4) {
                                    i38 = i40;
                                    i37 = i12;
                                    if (i39 == i11) {
                                        try {
                                            byte b17 = _json_eof_actions[i38];
                                            i15 = b17 + 1;
                                            i16 = _json_actions[b17];
                                            while (true) {
                                                i17 = i16 - 1;
                                                if (i16 > 0) {
                                                    int i41 = i15 + 1;
                                                    if (_json_actions[i15] != 1) {
                                                        str3 = str9;
                                                        str4 = str8;
                                                        i18 = i39;
                                                    } else {
                                                        str = new String(cArr, i37, i39 - i37);
                                                        if (z18) {
                                                            str = unescape(str);
                                                        }
                                                        str2 = str;
                                                        if (z19) {
                                                            str3 = str9;
                                                            str4 = str8;
                                                            i18 = i39;
                                                            z19 = false;
                                                        } else {
                                                            if (z20) {
                                                                if (str2.equals(com.ironsource.mediationsdk.metadata.a.f51528h)) {
                                                                    bool(str7, true);
                                                                } else if (str2.equals(str9)) {
                                                                    bool(str7, false);
                                                                } else {
                                                                    if (str2.equals(str8)) {
                                                                        string(str7, null);
                                                                    } else {
                                                                        z10 = true;
                                                                        z11 = false;
                                                                        while (true) {
                                                                            if (i37 < i39) {
                                                                                c10 = cArr[i37];
                                                                                str3 = str9;
                                                                                if (c10 == '+') {
                                                                                    if (c10 == 'E' && c10 != 'e') {
                                                                                        if (c10 != '-') {
                                                                                            if (c10 != '.') {
                                                                                                switch (c10) {
                                                                                                    case '0':
                                                                                                    case '1':
                                                                                                    case '2':
                                                                                                    case '3':
                                                                                                    case '4':
                                                                                                    case '5':
                                                                                                    case '6':
                                                                                                    case '7':
                                                                                                    case '8':
                                                                                                    case '9':
                                                                                                        break;
                                                                                                    default:
                                                                                                        z11 = false;
                                                                                                        z10 = false;
                                                                                                        break;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    z11 = true;
                                                                                    z10 = false;
                                                                                }
                                                                                i37++;
                                                                                str9 = str3;
                                                                            } else {
                                                                                str3 = str9;
                                                                            }
                                                                        }
                                                                        if (z11) {
                                                                            str4 = str8;
                                                                            i18 = i39;
                                                                            try {
                                                                                number(str7, Double.parseDouble(str2), str2);
                                                                            } catch (NumberFormatException unused) {
                                                                                string(str7, str2);
                                                                            }
                                                                        } else {
                                                                            str4 = str8;
                                                                            i18 = i39;
                                                                            if (z10) {
                                                                                number(str7, Long.parseLong(str2), str2);
                                                                            }
                                                                        }
                                                                    }
                                                                    str2 = null;
                                                                }
                                                                str3 = str9;
                                                                str4 = str8;
                                                                i18 = i39;
                                                                str2 = null;
                                                            } else {
                                                                str3 = str9;
                                                                str4 = str8;
                                                                i18 = i39;
                                                            }
                                                            string(str7, str2);
                                                            str2 = null;
                                                        }
                                                        try {
                                                            if (this.stop) {
                                                                i14 = i18;
                                                            } else {
                                                                i37 = i18;
                                                                str7 = str2;
                                                                z20 = false;
                                                            }
                                                        } catch (RuntimeException e10) {
                                                            e = e10;
                                                            i39 = i18;
                                                            runtimeException = e;
                                                            i14 = i39;
                                                        }
                                                    }
                                                    str8 = str4;
                                                    i39 = i18;
                                                    i16 = i17;
                                                    i15 = i41;
                                                    str9 = str3;
                                                }
                                            }
                                        } catch (RuntimeException e11) {
                                            e = e11;
                                        }
                                    }
                                    i39 = i39;
                                }
                                runtimeException = null;
                                JsonValue jsonValue = this.root;
                                this.root = null;
                                this.current = null;
                                if (!this.stop) {
                                    if (i14 < i11) {
                                        i20 = 1;
                                        for (i19 = 0; i19 < i14; i19++) {
                                            if (cArr[i19] == '\n') {
                                                i20++;
                                            }
                                        }
                                        int iMax = Math.max(0, i14 - 32);
                                        throw new SerializationException("Error parsing JSON on line " + i20 + " near: " + new String(cArr, iMax, i14 - iMax) + "*ERROR*" + new String(cArr, i14, Math.min(64, i11 - i14)), runtimeException);
                                    }
                                    bVar = this.elements;
                                    if (bVar.f33589b != 0) {
                                        jsonValuePeek = bVar.peek();
                                        this.elements.clear();
                                        if (jsonValuePeek == null && jsonValuePeek.isObject()) {
                                            throw new SerializationException("Error parsing JSON, unmatched brace.");
                                        }
                                        throw new SerializationException("Error parsing JSON, unmatched bracket.");
                                    }
                                    if (runtimeException != null) {
                                        throw new SerializationException("Error parsing JSON: " + new String(cArr), runtimeException);
                                    }
                                }
                                return jsonValue;
                            }
                            i13 = i36;
                            iArr = iArrCopyOf;
                            i38 = i40;
                            i37 = i12;
                            if (i38 == 0) {
                                c19 = 5;
                                i36 = i13;
                                iArrCopyOf = iArr;
                            } else {
                                i39++;
                                if (i39 != i11) {
                                    i36 = i13;
                                    iArrCopyOf = iArr;
                                    c19 = 1;
                                } else {
                                    if (i39 == i11) {
                                        byte b18 = _json_eof_actions[i38];
                                        i15 = b18 + 1;
                                        i16 = _json_actions[b18];
                                        while (true) {
                                            i17 = i16 - 1;
                                            if (i16 > 0) {
                                                int i42 = i15 + 1;
                                                if (_json_actions[i15] != 1) {
                                                    str3 = str9;
                                                    str4 = str8;
                                                    i18 = i39;
                                                } else {
                                                    str = new String(cArr, i37, i39 - i37);
                                                    if (z18) {
                                                        str = unescape(str);
                                                    }
                                                    str2 = str;
                                                    if (z19) {
                                                        str3 = str9;
                                                        str4 = str8;
                                                        i18 = i39;
                                                        z19 = false;
                                                    } else {
                                                        if (z20) {
                                                            if (str2.equals(com.ironsource.mediationsdk.metadata.a.f51528h)) {
                                                                bool(str7, true);
                                                            } else if (str2.equals(str9)) {
                                                                bool(str7, false);
                                                            } else {
                                                                if (str2.equals(str8)) {
                                                                    string(str7, null);
                                                                } else {
                                                                    z10 = true;
                                                                    z11 = false;
                                                                    while (true) {
                                                                        if (i37 < i39) {
                                                                            c10 = cArr[i37];
                                                                            str3 = str9;
                                                                            if (c10 == '+') {
                                                                                if (c10 == 'E') {
                                                                                    z11 = true;
                                                                                    z10 = false;
                                                                                } else {
                                                                                    z11 = true;
                                                                                    z10 = false;
                                                                                }
                                                                            }
                                                                            i37++;
                                                                            str9 = str3;
                                                                        } else {
                                                                            str3 = str9;
                                                                        }
                                                                    }
                                                                    if (z11) {
                                                                        str4 = str8;
                                                                        i18 = i39;
                                                                        number(str7, Double.parseDouble(str2), str2);
                                                                    } else {
                                                                        str4 = str8;
                                                                        i18 = i39;
                                                                        if (z10) {
                                                                            number(str7, Long.parseLong(str2), str2);
                                                                        }
                                                                    }
                                                                }
                                                                str2 = null;
                                                            }
                                                            str3 = str9;
                                                            str4 = str8;
                                                            i18 = i39;
                                                            str2 = null;
                                                        } else {
                                                            str3 = str9;
                                                            str4 = str8;
                                                            i18 = i39;
                                                        }
                                                        string(str7, str2);
                                                        str2 = null;
                                                    }
                                                    if (this.stop) {
                                                        i14 = i18;
                                                    } else {
                                                        i37 = i18;
                                                        str7 = str2;
                                                        z20 = false;
                                                    }
                                                }
                                                str8 = str4;
                                                i39 = i18;
                                                i16 = i17;
                                                i15 = i42;
                                                str9 = str3;
                                            }
                                            runtimeException = null;
                                            JsonValue jsonValue2 = this.root;
                                            this.root = null;
                                            this.current = null;
                                            if (!this.stop) {
                                                if (i14 < i11) {
                                                    i20 = 1;
                                                    while (i19 < i14) {
                                                        if (cArr[i19] == '\n') {
                                                            i20++;
                                                        }
                                                    }
                                                    int iMax2 = Math.max(0, i14 - 32);
                                                    throw new SerializationException("Error parsing JSON on line " + i20 + " near: " + new String(cArr, iMax2, i14 - iMax2) + "*ERROR*" + new String(cArr, i14, Math.min(64, i11 - i14)), runtimeException);
                                                }
                                                bVar = this.elements;
                                                if (bVar.f33589b != 0) {
                                                    jsonValuePeek = bVar.peek();
                                                    this.elements.clear();
                                                    if (jsonValuePeek == null) {
                                                    }
                                                    throw new SerializationException("Error parsing JSON, unmatched bracket.");
                                                }
                                                if (runtimeException != null) {
                                                    throw new SerializationException("Error parsing JSON: " + new String(cArr), runtimeException);
                                                }
                                            }
                                            return jsonValue2;
                                        }
                                    }
                                    i39 = i39;
                                }
                            }
                        }
                        i14 = i39;
                        runtimeException = null;
                        JsonValue jsonValue3 = this.root;
                        this.root = null;
                        this.current = null;
                        if (!this.stop) {
                            if (i14 < i11) {
                                i20 = 1;
                                while (i19 < i14) {
                                    if (cArr[i19] == '\n') {
                                        i20++;
                                    }
                                }
                                int iMax3 = Math.max(0, i14 - 32);
                                throw new SerializationException("Error parsing JSON on line " + i20 + " near: " + new String(cArr, iMax3, i14 - iMax3) + "*ERROR*" + new String(cArr, i14, Math.min(64, i11 - i14)), runtimeException);
                            }
                            bVar = this.elements;
                            if (bVar.f33589b != 0) {
                                jsonValuePeek = bVar.peek();
                                this.elements.clear();
                                if (jsonValuePeek == null) {
                                }
                                throw new SerializationException("Error parsing JSON, unmatched bracket.");
                            }
                            if (runtimeException != null) {
                                throw new SerializationException("Error parsing JSON: " + new String(cArr), runtimeException);
                            }
                        }
                        return jsonValue3;
                    }
                    i12 = i37;
                    if (i39 == i11) {
                        c19 = 4;
                    } else if (i40 == 0) {
                        c19 = 5;
                    }
                    i38 = i40;
                    i37 = i12;
                    if (b10 > 0) {
                        int i43 = s10 + b10;
                        int i44 = s10;
                        c11 = 2;
                        int i45 = i43 - 1;
                        while (true) {
                            if (i45 < i44) {
                                s12 = s10;
                                i22 = i43;
                                i21 = s11 + b10;
                            } else {
                                s12 = s10;
                                int i46 = i44 + ((i45 - i44) >> 1);
                                i23 = i39;
                                char c20 = cArr[i23];
                                short s13 = s12;
                                char c21 = _json_trans_keys[i46];
                                if (c20 < c21) {
                                    i45 = i46 - 1;
                                } else if (c20 > c21) {
                                    i44 = i46 + 1;
                                } else {
                                    i25 = s11 + (i46 - (s13 == true ? 1 : 0));
                                }
                                i39 = i23;
                                s12 = s13 == true ? 1 : 0;
                                i44 = i44;
                            }
                            byte b19 = _json_indicies[i25];
                            b11 = _json_trans_targs[b19];
                            b12 = _json_trans_actions[b19];
                            if (b12 != 0) {
                                int i47 = b12 + 1;
                                i26 = _json_actions[b12];
                                z12 = z20;
                                i14 = i23;
                                z13 = z19;
                                str5 = str7;
                                z14 = z18;
                                i27 = i47;
                                i37 = i12;
                                while (true) {
                                    i28 = i26 - 1;
                                    if (i26 > 0) {
                                        try {
                                            i29 = i27 + 1;
                                            switch (_json_actions[i27]) {
                                                case 0:
                                                    i36 = i36;
                                                    iArrCopyOf = iArrCopyOf;
                                                    b16 = b11;
                                                    z13 = true;
                                                    i26 = i28;
                                                    i27 = i29;
                                                    i36 = i36;
                                                    iArrCopyOf = iArrCopyOf;
                                                    b11 = b16;
                                                    break;
                                                case 1:
                                                    b16 = b11;
                                                    str6 = new String(cArr, i37, i14 - i37);
                                                    if (z14) {
                                                        str6 = unescape(str6);
                                                    }
                                                    if (z13) {
                                                        i36 = i36;
                                                        iArrCopyOf = iArrCopyOf;
                                                        z13 = false;
                                                    } else {
                                                        if (z12) {
                                                            if (str6.equals(com.ironsource.mediationsdk.metadata.a.f51528h)) {
                                                                bool(str5, true);
                                                            } else if (str6.equals("false")) {
                                                                bool(str5, false);
                                                            } else {
                                                                if (str6.equals("null")) {
                                                                    string(str5, null);
                                                                } else {
                                                                    z15 = false;
                                                                    z16 = true;
                                                                    while (true) {
                                                                        if (i37 < i14) {
                                                                            i36 = i36;
                                                                            c12 = cArr[i37];
                                                                            iArrCopyOf = iArrCopyOf;
                                                                            if (c12 == '+') {
                                                                                if (c12 != 'E' || c12 == 'e') {
                                                                                    z15 = true;
                                                                                    z16 = false;
                                                                                } else if (c12 == '-') {
                                                                                    continue;
                                                                                } else if (c12 != '.') {
                                                                                    switch (c12) {
                                                                                        case '0':
                                                                                        case '1':
                                                                                        case '2':
                                                                                        case '3':
                                                                                        case '4':
                                                                                        case '5':
                                                                                        case '6':
                                                                                        case '7':
                                                                                        case '8':
                                                                                        case '9':
                                                                                            break;
                                                                                        default:
                                                                                            z15 = false;
                                                                                            z16 = false;
                                                                                            break;
                                                                                    }
                                                                                } else {
                                                                                    z15 = true;
                                                                                    z16 = false;
                                                                                }
                                                                            }
                                                                            i37++;
                                                                            i36 = i36;
                                                                            iArrCopyOf = iArrCopyOf;
                                                                        } else {
                                                                            i36 = i36;
                                                                            iArrCopyOf = iArrCopyOf;
                                                                        }
                                                                    }
                                                                    if (z15) {
                                                                        try {
                                                                            number(str5, Double.parseDouble(str6), str6);
                                                                        } catch (NumberFormatException unused2) {
                                                                            string(str5, str6);
                                                                        }
                                                                    } else if (z16) {
                                                                        number(str5, Long.parseLong(str6), str6);
                                                                    }
                                                                }
                                                                str6 = null;
                                                            }
                                                            i36 = i36;
                                                            iArrCopyOf = iArrCopyOf;
                                                            str6 = null;
                                                        } else {
                                                            i36 = i36;
                                                            iArrCopyOf = iArrCopyOf;
                                                        }
                                                        string(str5, str6);
                                                        str6 = null;
                                                    }
                                                    if (this.stop) {
                                                        runtimeException = null;
                                                    } else {
                                                        str5 = str6;
                                                        i37 = i14;
                                                        z12 = false;
                                                        i26 = i28;
                                                        i27 = i29;
                                                        i36 = i36;
                                                        iArrCopyOf = iArrCopyOf;
                                                        b11 = b16;
                                                    }
                                                    break;
                                                case 2:
                                                    b14 = b11;
                                                    startObject(str5);
                                                    if (this.stop) {
                                                        runtimeException = null;
                                                    } else {
                                                        if (i36 == iArrCopyOf.length) {
                                                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length * 2);
                                                        }
                                                        iArrCopyOf[i36] = b14;
                                                        i36++;
                                                        i39 = i14;
                                                        z18 = z14;
                                                        z19 = z13;
                                                        z20 = z12;
                                                        i38 = 5;
                                                        c19 = c11;
                                                        str7 = null;
                                                    }
                                                    break;
                                                case 3:
                                                    pop();
                                                    if (this.stop) {
                                                        runtimeException = null;
                                                    } else {
                                                        i36--;
                                                        i30 = iArrCopyOf[i36];
                                                        i39 = i14;
                                                        z18 = z14;
                                                        str7 = str5;
                                                        z19 = z13;
                                                        z20 = z12;
                                                        c19 = c11;
                                                        i38 = i30;
                                                    }
                                                    break;
                                                case 4:
                                                    b15 = b11;
                                                    startArray(str5);
                                                    if (this.stop) {
                                                        runtimeException = null;
                                                    } else {
                                                        if (i36 == iArrCopyOf.length) {
                                                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length * 2);
                                                        }
                                                        iArrCopyOf[i36] = b15;
                                                        i36++;
                                                        i39 = i14;
                                                        z18 = z14;
                                                        z19 = z13;
                                                        z20 = z12;
                                                        c19 = c11;
                                                        str7 = null;
                                                        i38 = 23;
                                                    }
                                                    break;
                                                case 5:
                                                    pop();
                                                    if (this.stop) {
                                                        runtimeException = null;
                                                    } else {
                                                        i36--;
                                                        i30 = iArrCopyOf[i36];
                                                        i39 = i14;
                                                        z18 = z14;
                                                        str7 = str5;
                                                        z19 = z13;
                                                        z20 = z12;
                                                        c19 = c11;
                                                        i38 = i30;
                                                    }
                                                    break;
                                                case 6:
                                                    b16 = b11;
                                                    i31 = i14 + 1;
                                                    if (cArr[i14] == '/') {
                                                        while (i31 != i11 && cArr[i31] != '\n') {
                                                            i31++;
                                                        }
                                                        i14 = i31 - 1;
                                                    } else {
                                                        while (true) {
                                                            i32 = i31 + 1;
                                                            if (i32 < i11 || (cArr[i31] == '*' && cArr[i32] == '/')) {
                                                            }
                                                            i31 = i32;
                                                        }
                                                        i14 = i32;
                                                    }
                                                    i36 = i36;
                                                    iArrCopyOf = iArrCopyOf;
                                                    i26 = i28;
                                                    i27 = i29;
                                                    i36 = i36;
                                                    iArrCopyOf = iArrCopyOf;
                                                    b11 = b16;
                                                    break;
                                                case 7:
                                                    c13 = '\r';
                                                    if (z13) {
                                                        i34 = i14;
                                                        z14 = false;
                                                        while (true) {
                                                            try {
                                                                c16 = cArr[i34];
                                                                b16 = b11;
                                                                if (c16 == '\n' && c16 != '\r') {
                                                                    if (c16 == '/') {
                                                                        int i48 = i34 + 1;
                                                                        if (i48 == i11 || ((c17 = cArr[i48]) != '/' && c17 != '*')) {
                                                                            i34++;
                                                                            if (i34 == i11) {
                                                                                b11 = b16;
                                                                            }
                                                                        }
                                                                    } else if (c16 != ':') {
                                                                        if (c16 == '\\') {
                                                                            z14 = true;
                                                                        }
                                                                        i34++;
                                                                        if (i34 == i11) {
                                                                            b11 = b16;
                                                                        }
                                                                    }
                                                                }
                                                            } catch (RuntimeException e12) {
                                                                e = e12;
                                                                i39 = i34;
                                                                runtimeException = e;
                                                                i14 = i39;
                                                                JsonValue jsonValue4 = this.root;
                                                                this.root = null;
                                                                this.current = null;
                                                                if (!this.stop) {
                                                                    if (i14 < i11) {
                                                                        i20 = 1;
                                                                        while (i19 < i14) {
                                                                            if (cArr[i19] == '\n') {
                                                                                i20++;
                                                                            }
                                                                        }
                                                                        int iMax4 = Math.max(0, i14 - 32);
                                                                        throw new SerializationException("Error parsing JSON on line " + i20 + " near: " + new String(cArr, iMax4, i14 - iMax4) + "*ERROR*" + new String(cArr, i14, Math.min(64, i11 - i14)), runtimeException);
                                                                    }
                                                                    bVar = this.elements;
                                                                    if (bVar.f33589b != 0) {
                                                                        jsonValuePeek = bVar.peek();
                                                                        this.elements.clear();
                                                                        if (jsonValuePeek == null) {
                                                                            break;
                                                                        }
                                                                        throw new SerializationException("Error parsing JSON, unmatched bracket.");
                                                                    }
                                                                    if (runtimeException != null) {
                                                                        throw new SerializationException("Error parsing JSON: " + new String(cArr), runtimeException);
                                                                    }
                                                                }
                                                                return jsonValue4;
                                                            }
                                                        }
                                                        i35 = i34 - 1;
                                                        while (Character.isSpace(cArr[i35])) {
                                                            i35--;
                                                        }
                                                        i37 = i14;
                                                        z12 = true;
                                                        i14 = i35;
                                                    } else {
                                                        b16 = b11;
                                                        i33 = i14;
                                                        boolean z21 = false;
                                                        while (true) {
                                                            try {
                                                                c14 = cArr[i33];
                                                                if (c14 == '\n' && c14 != c13 && c14 != ',') {
                                                                    if (c14 == '/') {
                                                                        int i49 = i33 + 1;
                                                                        if (i49 == i11 || ((c15 = cArr[i49]) != '/' && c15 != '*')) {
                                                                            i33++;
                                                                            if (i33 == i11) {
                                                                                c13 = '\r';
                                                                            }
                                                                        }
                                                                    } else if (c14 != '}') {
                                                                        if (c14 == '\\') {
                                                                            z21 = true;
                                                                        } else if (c14 != ']') {
                                                                        }
                                                                        i33++;
                                                                        if (i33 == i11) {
                                                                            c13 = '\r';
                                                                        }
                                                                    }
                                                                }
                                                            } catch (RuntimeException e13) {
                                                                e = e13;
                                                                i39 = i33;
                                                                runtimeException = e;
                                                                i14 = i39;
                                                                JsonValue jsonValue5 = this.root;
                                                                this.root = null;
                                                                this.current = null;
                                                                if (!this.stop) {
                                                                    if (i14 < i11) {
                                                                        i20 = 1;
                                                                        while (i19 < i14) {
                                                                            if (cArr[i19] == '\n') {
                                                                                i20++;
                                                                            }
                                                                        }
                                                                        int iMax5 = Math.max(0, i14 - 32);
                                                                        throw new SerializationException("Error parsing JSON on line " + i20 + " near: " + new String(cArr, iMax5, i14 - iMax5) + "*ERROR*" + new String(cArr, i14, Math.min(64, i11 - i14)), runtimeException);
                                                                    }
                                                                    bVar = this.elements;
                                                                    if (bVar.f33589b != 0) {
                                                                        jsonValuePeek = bVar.peek();
                                                                        this.elements.clear();
                                                                        if (jsonValuePeek == null) {
                                                                            break;
                                                                        }
                                                                        throw new SerializationException("Error parsing JSON, unmatched bracket.");
                                                                    }
                                                                    if (runtimeException != null) {
                                                                        throw new SerializationException("Error parsing JSON: " + new String(cArr), runtimeException);
                                                                    }
                                                                }
                                                                return jsonValue5;
                                                            }
                                                        }
                                                        z14 = z21;
                                                        i34 = i33;
                                                        i35 = i34 - 1;
                                                        while (Character.isSpace(cArr[i35])) {
                                                            i35--;
                                                        }
                                                        i37 = i14;
                                                        z12 = true;
                                                        i14 = i35;
                                                    }
                                                    i26 = i28;
                                                    i27 = i29;
                                                    i36 = i36;
                                                    iArrCopyOf = iArrCopyOf;
                                                    b11 = b16;
                                                    break;
                                                case 8:
                                                    int i50 = i14 + 1;
                                                    i39 = i50;
                                                    z17 = false;
                                                    do {
                                                        try {
                                                            c18 = cArr[i39];
                                                            if (c18 == '\"') {
                                                                if (c18 == '\\') {
                                                                    i39++;
                                                                    z17 = true;
                                                                }
                                                                i39++;
                                                            }
                                                            z14 = z17;
                                                            i35 = i39 - 1;
                                                            b16 = b11;
                                                            i37 = i50;
                                                            i14 = i35;
                                                            i26 = i28;
                                                            i27 = i29;
                                                            i36 = i36;
                                                            iArrCopyOf = iArrCopyOf;
                                                            b11 = b16;
                                                        } catch (RuntimeException e14) {
                                                            e = e14;
                                                            runtimeException = e;
                                                            i14 = i39;
                                                            JsonValue jsonValue6 = this.root;
                                                            this.root = null;
                                                            this.current = null;
                                                            if (!this.stop) {
                                                                if (i14 < i11) {
                                                                    i20 = 1;
                                                                    while (i19 < i14) {
                                                                        if (cArr[i19] == '\n') {
                                                                            i20++;
                                                                        }
                                                                    }
                                                                    int iMax6 = Math.max(0, i14 - 32);
                                                                    throw new SerializationException("Error parsing JSON on line " + i20 + " near: " + new String(cArr, iMax6, i14 - iMax6) + "*ERROR*" + new String(cArr, i14, Math.min(64, i11 - i14)), runtimeException);
                                                                }
                                                                bVar = this.elements;
                                                                if (bVar.f33589b != 0) {
                                                                    jsonValuePeek = bVar.peek();
                                                                    this.elements.clear();
                                                                    if (jsonValuePeek == null) {
                                                                        break;
                                                                    }
                                                                    throw new SerializationException("Error parsing JSON, unmatched bracket.");
                                                                }
                                                                if (runtimeException != null) {
                                                                    throw new SerializationException("Error parsing JSON: " + new String(cArr), runtimeException);
                                                                }
                                                            }
                                                            return jsonValue6;
                                                        }
                                                        break;
                                                    } while (i39 != i11);
                                                    z14 = z17;
                                                    i35 = i39 - 1;
                                                    b16 = b11;
                                                    i37 = i50;
                                                    i14 = i35;
                                                    i26 = i28;
                                                    i27 = i29;
                                                    i36 = i36;
                                                    iArrCopyOf = iArrCopyOf;
                                                    b11 = b16;
                                                    break;
                                                default:
                                                    i36 = i36;
                                                    iArrCopyOf = iArrCopyOf;
                                                    b16 = b11;
                                                    i26 = i28;
                                                    i27 = i29;
                                                    i36 = i36;
                                                    iArrCopyOf = iArrCopyOf;
                                                    b11 = b16;
                                                    break;
                                            }
                                        } catch (RuntimeException e15) {
                                            e = e15;
                                            i39 = i14;
                                        }
                                        JsonValue jsonValue7 = this.root;
                                        this.root = null;
                                        this.current = null;
                                        if (!this.stop) {
                                            if (i14 < i11) {
                                                i20 = 1;
                                                while (i19 < i14) {
                                                    if (cArr[i19] == '\n') {
                                                        i20++;
                                                    }
                                                }
                                                int iMax7 = Math.max(0, i14 - 32);
                                                throw new SerializationException("Error parsing JSON on line " + i20 + " near: " + new String(cArr, iMax7, i14 - iMax7) + "*ERROR*" + new String(cArr, i14, Math.min(64, i11 - i14)), runtimeException);
                                            }
                                            bVar = this.elements;
                                            if (bVar.f33589b != 0) {
                                                jsonValuePeek = bVar.peek();
                                                this.elements.clear();
                                                if (jsonValuePeek == null) {
                                                }
                                                throw new SerializationException("Error parsing JSON, unmatched bracket.");
                                            }
                                            if (runtimeException != null) {
                                                throw new SerializationException("Error parsing JSON: " + new String(cArr), runtimeException);
                                            }
                                        }
                                        return jsonValue7;
                                    }
                                    i13 = i36;
                                    iArr = iArrCopyOf;
                                    b13 = b11;
                                    i39 = i14;
                                    z18 = z14;
                                    str7 = str5;
                                    z19 = z13;
                                    z20 = z12;
                                }
                            } else {
                                i13 = i36;
                                iArr = iArrCopyOf;
                                b13 = b11;
                                i37 = i12;
                                i39 = i23;
                            }
                            i38 = b13;
                            if (i38 == 0) {
                                c19 = 5;
                                i36 = i13;
                                iArrCopyOf = iArr;
                            } else {
                                i39++;
                                if (i39 != i11) {
                                    if (i39 == i11) {
                                        byte b110 = _json_eof_actions[i38];
                                        i15 = b110 + 1;
                                        i16 = _json_actions[b110];
                                        while (true) {
                                            i17 = i16 - 1;
                                            if (i16 > 0) {
                                                int i410 = i15 + 1;
                                                if (_json_actions[i15] != 1) {
                                                    str3 = str9;
                                                    str4 = str8;
                                                    i18 = i39;
                                                } else {
                                                    str = new String(cArr, i37, i39 - i37);
                                                    if (z18) {
                                                        str = unescape(str);
                                                    }
                                                    str2 = str;
                                                    if (z19) {
                                                        str3 = str9;
                                                        str4 = str8;
                                                        i18 = i39;
                                                        z19 = false;
                                                    } else {
                                                        if (z20) {
                                                            if (str2.equals(com.ironsource.mediationsdk.metadata.a.f51528h)) {
                                                                bool(str7, true);
                                                            } else if (str2.equals(str9)) {
                                                                bool(str7, false);
                                                            } else {
                                                                if (str2.equals(str8)) {
                                                                    string(str7, null);
                                                                } else {
                                                                    z10 = true;
                                                                    z11 = false;
                                                                    while (true) {
                                                                        if (i37 < i39) {
                                                                            c10 = cArr[i37];
                                                                            str3 = str9;
                                                                            if (c10 == '+') {
                                                                                if (c10 == 'E') {
                                                                                    z11 = true;
                                                                                    z10 = false;
                                                                                } else {
                                                                                    z11 = true;
                                                                                    z10 = false;
                                                                                }
                                                                            }
                                                                            i37++;
                                                                            str9 = str3;
                                                                        } else {
                                                                            str3 = str9;
                                                                        }
                                                                    }
                                                                    if (z11) {
                                                                        str4 = str8;
                                                                        i18 = i39;
                                                                        number(str7, Double.parseDouble(str2), str2);
                                                                    } else {
                                                                        str4 = str8;
                                                                        i18 = i39;
                                                                        if (z10) {
                                                                            number(str7, Long.parseLong(str2), str2);
                                                                        }
                                                                    }
                                                                }
                                                                str2 = null;
                                                            }
                                                            str3 = str9;
                                                            str4 = str8;
                                                            i18 = i39;
                                                            str2 = null;
                                                        } else {
                                                            str3 = str9;
                                                            str4 = str8;
                                                            i18 = i39;
                                                        }
                                                        string(str7, str2);
                                                        str2 = null;
                                                    }
                                                    if (this.stop) {
                                                        i14 = i18;
                                                    } else {
                                                        i37 = i18;
                                                        str7 = str2;
                                                        z20 = false;
                                                    }
                                                }
                                                str8 = str4;
                                                i39 = i18;
                                                i16 = i17;
                                                i15 = i410;
                                                str9 = str3;
                                            }
                                            runtimeException = null;
                                            JsonValue jsonValue8 = this.root;
                                            this.root = null;
                                            this.current = null;
                                            if (!this.stop) {
                                                if (i14 < i11) {
                                                    i20 = 1;
                                                    while (i19 < i14) {
                                                        if (cArr[i19] == '\n') {
                                                            i20++;
                                                        }
                                                    }
                                                    int iMax8 = Math.max(0, i14 - 32);
                                                    throw new SerializationException("Error parsing JSON on line " + i20 + " near: " + new String(cArr, iMax8, i14 - iMax8) + "*ERROR*" + new String(cArr, i14, Math.min(64, i11 - i14)), runtimeException);
                                                }
                                                bVar = this.elements;
                                                if (bVar.f33589b != 0) {
                                                    jsonValuePeek = bVar.peek();
                                                    this.elements.clear();
                                                    if (jsonValuePeek == null) {
                                                    }
                                                    throw new SerializationException("Error parsing JSON, unmatched bracket.");
                                                }
                                                if (runtimeException != null) {
                                                    throw new SerializationException("Error parsing JSON: " + new String(cArr), runtimeException);
                                                }
                                            }
                                            return jsonValue8;
                                        }
                                    }
                                    i39 = i39;
                                    i14 = i39;
                                    runtimeException = null;
                                    JsonValue jsonValue9 = this.root;
                                    this.root = null;
                                    this.current = null;
                                    if (!this.stop) {
                                        if (i14 < i11) {
                                            i20 = 1;
                                            while (i19 < i14) {
                                                if (cArr[i19] == '\n') {
                                                    i20++;
                                                }
                                            }
                                            int iMax9 = Math.max(0, i14 - 32);
                                            throw new SerializationException("Error parsing JSON on line " + i20 + " near: " + new String(cArr, iMax9, i14 - iMax9) + "*ERROR*" + new String(cArr, i14, Math.min(64, i11 - i14)), runtimeException);
                                        }
                                        bVar = this.elements;
                                        if (bVar.f33589b != 0) {
                                            jsonValuePeek = bVar.peek();
                                            this.elements.clear();
                                            if (jsonValuePeek == null) {
                                            }
                                            throw new SerializationException("Error parsing JSON, unmatched bracket.");
                                        }
                                        if (runtimeException != null) {
                                            throw new SerializationException("Error parsing JSON: " + new String(cArr), runtimeException);
                                        }
                                    }
                                    return jsonValue9;
                                }
                                i36 = i13;
                                iArrCopyOf = iArr;
                                c19 = 1;
                            }
                        }
                    } else {
                        c11 = 2;
                        i22 = s10;
                        i21 = s11;
                    }
                    int i51 = _json_range_lengths[i40];
                    i25 = i21;
                    if (i51 > 0) {
                        int i52 = ((i51 << 1) + (i22 == true ? 1 : 0)) - 2;
                        int i53 = i22 == true ? 1 : 0;
                        while (true) {
                            if (i52 < i53) {
                                i24 = i22;
                            } else {
                                int i54 = i53 + (((i52 - i53) >> 1) & (-2));
                                int i55 = i51;
                                char c22 = cArr[i23];
                                char[] cArr2 = _json_trans_keys;
                                int i56 = i24;
                                if (c22 < cArr2[i54]) {
                                    i24 = i22;
                                    i52 = i54 - 2;
                                } else if (c22 > cArr2[i54 + 1]) {
                                    i24 = i22;
                                    i53 = i54 + 2;
                                } else {
                                    i24 = i22;
                                    i51 = (i54 - (i56 == true ? 1 : 0)) >> 1;
                                }
                                i51 = i55 == true ? 1 : 0;
                                i24 = i56 == true ? 1 : 0;
                            }
                        }
                        i25 = i21 + i51;
                    }
                    byte b111 = _json_indicies[i25];
                    b11 = _json_trans_targs[b111];
                    b12 = _json_trans_actions[b111];
                    if (b12 != 0) {
                        int i411 = b12 + 1;
                        i26 = _json_actions[b12];
                        z12 = z20;
                        i14 = i23;
                        z13 = z19;
                        str5 = str7;
                        z14 = z18;
                        i27 = i411;
                        i37 = i12;
                        while (true) {
                            i28 = i26 - 1;
                            if (i26 > 0) {
                                i29 = i27 + 1;
                                switch (_json_actions[i27]) {
                                    case 0:
                                        i36 = i36;
                                        iArrCopyOf = iArrCopyOf;
                                        b16 = b11;
                                        z13 = true;
                                        i26 = i28;
                                        i27 = i29;
                                        i36 = i36;
                                        iArrCopyOf = iArrCopyOf;
                                        b11 = b16;
                                        break;
                                    case 1:
                                        b16 = b11;
                                        str6 = new String(cArr, i37, i14 - i37);
                                        if (z14) {
                                            str6 = unescape(str6);
                                        }
                                        if (z13) {
                                            i36 = i36;
                                            iArrCopyOf = iArrCopyOf;
                                            z13 = false;
                                        } else {
                                            if (z12) {
                                                if (str6.equals(com.ironsource.mediationsdk.metadata.a.f51528h)) {
                                                    bool(str5, true);
                                                } else if (str6.equals("false")) {
                                                    bool(str5, false);
                                                } else {
                                                    if (str6.equals("null")) {
                                                        string(str5, null);
                                                    } else {
                                                        z15 = false;
                                                        z16 = true;
                                                        while (true) {
                                                            if (i37 < i14) {
                                                                i36 = i36;
                                                                c12 = cArr[i37];
                                                                iArrCopyOf = iArrCopyOf;
                                                                if (c12 == '+') {
                                                                    if (c12 != 'E') {
                                                                        z15 = true;
                                                                        z16 = false;
                                                                    } else {
                                                                        z15 = true;
                                                                        z16 = false;
                                                                    }
                                                                }
                                                                i37++;
                                                                i36 = i36;
                                                                iArrCopyOf = iArrCopyOf;
                                                            } else {
                                                                i36 = i36;
                                                                iArrCopyOf = iArrCopyOf;
                                                            }
                                                        }
                                                        if (z15) {
                                                            number(str5, Double.parseDouble(str6), str6);
                                                        } else if (z16) {
                                                            number(str5, Long.parseLong(str6), str6);
                                                        }
                                                    }
                                                    str6 = null;
                                                }
                                                i36 = i36;
                                                iArrCopyOf = iArrCopyOf;
                                                str6 = null;
                                            } else {
                                                i36 = i36;
                                                iArrCopyOf = iArrCopyOf;
                                            }
                                            string(str5, str6);
                                            str6 = null;
                                        }
                                        if (this.stop) {
                                            runtimeException = null;
                                        } else {
                                            str5 = str6;
                                            i37 = i14;
                                            z12 = false;
                                            i26 = i28;
                                            i27 = i29;
                                            i36 = i36;
                                            iArrCopyOf = iArrCopyOf;
                                            b11 = b16;
                                        }
                                        break;
                                    case 2:
                                        b14 = b11;
                                        startObject(str5);
                                        if (this.stop) {
                                            runtimeException = null;
                                        } else {
                                            if (i36 == iArrCopyOf.length) {
                                                iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length * 2);
                                            }
                                            iArrCopyOf[i36] = b14;
                                            i36++;
                                            i39 = i14;
                                            z18 = z14;
                                            z19 = z13;
                                            z20 = z12;
                                            i38 = 5;
                                            c19 = c11;
                                            str7 = null;
                                        }
                                        break;
                                    case 3:
                                        pop();
                                        if (this.stop) {
                                            runtimeException = null;
                                        } else {
                                            i36--;
                                            i30 = iArrCopyOf[i36];
                                            i39 = i14;
                                            z18 = z14;
                                            str7 = str5;
                                            z19 = z13;
                                            z20 = z12;
                                            c19 = c11;
                                            i38 = i30;
                                        }
                                        break;
                                    case 4:
                                        b15 = b11;
                                        startArray(str5);
                                        if (this.stop) {
                                            runtimeException = null;
                                        } else {
                                            if (i36 == iArrCopyOf.length) {
                                                iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length * 2);
                                            }
                                            iArrCopyOf[i36] = b15;
                                            i36++;
                                            i39 = i14;
                                            z18 = z14;
                                            z19 = z13;
                                            z20 = z12;
                                            c19 = c11;
                                            str7 = null;
                                            i38 = 23;
                                        }
                                        break;
                                    case 5:
                                        pop();
                                        if (this.stop) {
                                            runtimeException = null;
                                        } else {
                                            i36--;
                                            i30 = iArrCopyOf[i36];
                                            i39 = i14;
                                            z18 = z14;
                                            str7 = str5;
                                            z19 = z13;
                                            z20 = z12;
                                            c19 = c11;
                                            i38 = i30;
                                        }
                                        break;
                                    case 6:
                                        b16 = b11;
                                        i31 = i14 + 1;
                                        if (cArr[i14] == '/') {
                                            while (i31 != i11) {
                                                i31++;
                                            }
                                            i14 = i31 - 1;
                                        } else {
                                            while (true) {
                                                i32 = i31 + 1;
                                                if (i32 < i11) {
                                                }
                                                i14 = i32;
                                                i31 = i32;
                                            }
                                        }
                                        i36 = i36;
                                        iArrCopyOf = iArrCopyOf;
                                        i26 = i28;
                                        i27 = i29;
                                        i36 = i36;
                                        iArrCopyOf = iArrCopyOf;
                                        b11 = b16;
                                        break;
                                    case 7:
                                        c13 = '\r';
                                        if (z13) {
                                            i34 = i14;
                                            z14 = false;
                                            while (true) {
                                                c16 = cArr[i34];
                                                b16 = b11;
                                                if (c16 == '\n') {
                                                }
                                                b11 = b16;
                                            }
                                            i35 = i34 - 1;
                                            while (Character.isSpace(cArr[i35])) {
                                                i35--;
                                            }
                                            i37 = i14;
                                            z12 = true;
                                            i14 = i35;
                                        } else {
                                            b16 = b11;
                                            i33 = i14;
                                            boolean z22 = false;
                                            while (true) {
                                                c14 = cArr[i33];
                                                if (c14 == '\n') {
                                                }
                                                c13 = '\r';
                                            }
                                            z14 = z22;
                                            i34 = i33;
                                            i35 = i34 - 1;
                                            while (Character.isSpace(cArr[i35])) {
                                                i35--;
                                            }
                                            i37 = i14;
                                            z12 = true;
                                            i14 = i35;
                                        }
                                        i26 = i28;
                                        i27 = i29;
                                        i36 = i36;
                                        iArrCopyOf = iArrCopyOf;
                                        b11 = b16;
                                        break;
                                    case 8:
                                        int i57 = i14 + 1;
                                        i39 = i57;
                                        z17 = false;
                                        do {
                                            c18 = cArr[i39];
                                            if (c18 == '\"') {
                                                if (c18 == '\\') {
                                                    i39++;
                                                    z17 = true;
                                                }
                                                i39++;
                                            }
                                            z14 = z17;
                                            i35 = i39 - 1;
                                            b16 = b11;
                                            i37 = i57;
                                            i14 = i35;
                                            i26 = i28;
                                            i27 = i29;
                                            i36 = i36;
                                            iArrCopyOf = iArrCopyOf;
                                            b11 = b16;
                                            break;
                                        } while (i39 != i11);
                                        z14 = z17;
                                        i35 = i39 - 1;
                                        b16 = b11;
                                        i37 = i57;
                                        i14 = i35;
                                        i26 = i28;
                                        i27 = i29;
                                        i36 = i36;
                                        iArrCopyOf = iArrCopyOf;
                                        b11 = b16;
                                        break;
                                    default:
                                        i36 = i36;
                                        iArrCopyOf = iArrCopyOf;
                                        b16 = b11;
                                        i26 = i28;
                                        i27 = i29;
                                        i36 = i36;
                                        iArrCopyOf = iArrCopyOf;
                                        b11 = b16;
                                        break;
                                }
                                JsonValue jsonValue10 = this.root;
                                this.root = null;
                                this.current = null;
                                if (!this.stop) {
                                    if (i14 < i11) {
                                        i20 = 1;
                                        while (i19 < i14) {
                                            if (cArr[i19] == '\n') {
                                                i20++;
                                            }
                                        }
                                        int iMax10 = Math.max(0, i14 - 32);
                                        throw new SerializationException("Error parsing JSON on line " + i20 + " near: " + new String(cArr, iMax10, i14 - iMax10) + "*ERROR*" + new String(cArr, i14, Math.min(64, i11 - i14)), runtimeException);
                                    }
                                    bVar = this.elements;
                                    if (bVar.f33589b != 0) {
                                        jsonValuePeek = bVar.peek();
                                        this.elements.clear();
                                        if (jsonValuePeek == null) {
                                        }
                                        throw new SerializationException("Error parsing JSON, unmatched bracket.");
                                    }
                                    if (runtimeException != null) {
                                        throw new SerializationException("Error parsing JSON: " + new String(cArr), runtimeException);
                                    }
                                }
                                return jsonValue10;
                            }
                            i13 = i36;
                            iArr = iArrCopyOf;
                            b13 = b11;
                            i39 = i14;
                            z18 = z14;
                            str7 = str5;
                            z19 = z13;
                            z20 = z12;
                        }
                    } else {
                        i13 = i36;
                        iArr = iArrCopyOf;
                        b13 = b11;
                        i37 = i12;
                        i39 = i23;
                    }
                    i38 = b13;
                    if (i38 == 0) {
                        c19 = 5;
                        i36 = i13;
                        iArrCopyOf = iArr;
                    } else {
                        i39++;
                        if (i39 != i11) {
                            if (i39 == i11) {
                                byte b112 = _json_eof_actions[i38];
                                i15 = b112 + 1;
                                i16 = _json_actions[b112];
                                while (true) {
                                    i17 = i16 - 1;
                                    if (i16 > 0) {
                                        int i412 = i15 + 1;
                                        if (_json_actions[i15] != 1) {
                                            str3 = str9;
                                            str4 = str8;
                                            i18 = i39;
                                        } else {
                                            str = new String(cArr, i37, i39 - i37);
                                            if (z18) {
                                                str = unescape(str);
                                            }
                                            str2 = str;
                                            if (z19) {
                                                str3 = str9;
                                                str4 = str8;
                                                i18 = i39;
                                                z19 = false;
                                            } else {
                                                if (z20) {
                                                    if (str2.equals(com.ironsource.mediationsdk.metadata.a.f51528h)) {
                                                        bool(str7, true);
                                                    } else if (str2.equals(str9)) {
                                                        bool(str7, false);
                                                    } else {
                                                        if (str2.equals(str8)) {
                                                            string(str7, null);
                                                        } else {
                                                            z10 = true;
                                                            z11 = false;
                                                            while (true) {
                                                                if (i37 < i39) {
                                                                    c10 = cArr[i37];
                                                                    str3 = str9;
                                                                    if (c10 == '+') {
                                                                        if (c10 == 'E') {
                                                                            z11 = true;
                                                                            z10 = false;
                                                                        } else {
                                                                            z11 = true;
                                                                            z10 = false;
                                                                        }
                                                                    }
                                                                    i37++;
                                                                    str9 = str3;
                                                                } else {
                                                                    str3 = str9;
                                                                }
                                                            }
                                                            if (z11) {
                                                                str4 = str8;
                                                                i18 = i39;
                                                                number(str7, Double.parseDouble(str2), str2);
                                                            } else {
                                                                str4 = str8;
                                                                i18 = i39;
                                                                if (z10) {
                                                                    number(str7, Long.parseLong(str2), str2);
                                                                }
                                                            }
                                                        }
                                                        str2 = null;
                                                    }
                                                    str3 = str9;
                                                    str4 = str8;
                                                    i18 = i39;
                                                    str2 = null;
                                                } else {
                                                    str3 = str9;
                                                    str4 = str8;
                                                    i18 = i39;
                                                }
                                                string(str7, str2);
                                                str2 = null;
                                            }
                                            if (this.stop) {
                                                i14 = i18;
                                            } else {
                                                i37 = i18;
                                                str7 = str2;
                                                z20 = false;
                                            }
                                        }
                                        str8 = str4;
                                        i39 = i18;
                                        i16 = i17;
                                        i15 = i412;
                                        str9 = str3;
                                    }
                                    runtimeException = null;
                                    JsonValue jsonValue11 = this.root;
                                    this.root = null;
                                    this.current = null;
                                    if (!this.stop) {
                                        if (i14 < i11) {
                                            i20 = 1;
                                            while (i19 < i14) {
                                                if (cArr[i19] == '\n') {
                                                    i20++;
                                                }
                                            }
                                            int iMax11 = Math.max(0, i14 - 32);
                                            throw new SerializationException("Error parsing JSON on line " + i20 + " near: " + new String(cArr, iMax11, i14 - iMax11) + "*ERROR*" + new String(cArr, i14, Math.min(64, i11 - i14)), runtimeException);
                                        }
                                        bVar = this.elements;
                                        if (bVar.f33589b != 0) {
                                            jsonValuePeek = bVar.peek();
                                            this.elements.clear();
                                            if (jsonValuePeek == null) {
                                            }
                                            throw new SerializationException("Error parsing JSON, unmatched bracket.");
                                        }
                                        if (runtimeException != null) {
                                            throw new SerializationException("Error parsing JSON: " + new String(cArr), runtimeException);
                                        }
                                    }
                                    return jsonValue11;
                                }
                            }
                            i39 = i39;
                            i14 = i39;
                            runtimeException = null;
                            JsonValue jsonValue12 = this.root;
                            this.root = null;
                            this.current = null;
                            if (!this.stop) {
                                if (i14 < i11) {
                                    i20 = 1;
                                    while (i19 < i14) {
                                        if (cArr[i19] == '\n') {
                                            i20++;
                                        }
                                    }
                                    int iMax12 = Math.max(0, i14 - 32);
                                    throw new SerializationException("Error parsing JSON on line " + i20 + " near: " + new String(cArr, iMax12, i14 - iMax12) + "*ERROR*" + new String(cArr, i14, Math.min(64, i11 - i14)), runtimeException);
                                }
                                bVar = this.elements;
                                if (bVar.f33589b != 0) {
                                    jsonValuePeek = bVar.peek();
                                    this.elements.clear();
                                    if (jsonValuePeek == null) {
                                    }
                                    throw new SerializationException("Error parsing JSON, unmatched bracket.");
                                }
                                if (runtimeException != null) {
                                    throw new SerializationException("Error parsing JSON: " + new String(cArr), runtimeException);
                                }
                            }
                            return jsonValue12;
                        }
                        i36 = i13;
                        iArrCopyOf = iArr;
                        c19 = 1;
                    }
                } catch (RuntimeException e16) {
                    e = e16;
                    i39 = i23;
                    runtimeException = e;
                    i14 = i39;
                    JsonValue jsonValue13 = this.root;
                    this.root = null;
                    this.current = null;
                    if (!this.stop) {
                        if (i14 < i11) {
                            i20 = 1;
                            while (i19 < i14) {
                                if (cArr[i19] == '\n') {
                                    i20++;
                                }
                            }
                            int iMax13 = Math.max(0, i14 - 32);
                            throw new SerializationException("Error parsing JSON on line " + i20 + " near: " + new String(cArr, iMax13, i14 - iMax13) + "*ERROR*" + new String(cArr, i14, Math.min(64, i11 - i14)), runtimeException);
                        }
                        bVar = this.elements;
                        if (bVar.f33589b != 0) {
                            jsonValuePeek = bVar.peek();
                            this.elements.clear();
                            if (jsonValuePeek == null) {
                            }
                            throw new SerializationException("Error parsing JSON, unmatched bracket.");
                        }
                        if (runtimeException != null) {
                            throw new SerializationException("Error parsing JSON: " + new String(cArr), runtimeException);
                        }
                    }
                    return jsonValue13;
                }
                s10 = _json_key_offsets[i40];
                s11 = _json_index_offsets[i40];
                b10 = _json_single_lengths[i40];
                i23 = i39;
            } catch (RuntimeException e17) {
                e = e17;
            }
        }
    }
}
