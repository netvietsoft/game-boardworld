package com.badlogic.gdx.utils;

import com.badlogic.gdx.utils.reflect.ArrayReflection;
import com.badlogic.gdx.utils.reflect.ClassReflection;
import com.badlogic.gdx.utils.reflect.Constructor;
import com.badlogic.gdx.utils.reflect.Field;
import com.badlogic.gdx.utils.reflect.ReflectionException;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class Json {
    private static final boolean debug = false;
    private final z<Class, Object[]> classToDefaultValues;
    private final z<Class, Serializer> classToSerializer;
    private final z<Class, String> classToTag;
    private Serializer defaultSerializer;
    private boolean enumNames;
    private final Object[] equals1;
    private final Object[] equals2;
    private boolean ignoreDeprecated;
    private boolean ignoreUnknownFields;
    private JsonWriter.OutputType outputType;
    private boolean quoteLongValues;
    private boolean readDeprecated;
    private JsonReader reader;
    private boolean sortFields;
    private final z<String, Class> tagToClass;
    private String typeName;
    private final z<Class, b0<String, a>> typeToFields;
    private boolean usePrototypes;
    private JsonWriter writer;

    public static abstract class ReadOnlySerializer<T> implements Serializer<T> {
        @Override // com.badlogic.gdx.utils.Json.Serializer
        public abstract T read(Json json, JsonValue jsonValue, Class cls);

        @Override // com.badlogic.gdx.utils.Json.Serializer
        public void write(Json json, T t10, Class cls) {
        }
    }

    public interface Serializable {
        void read(Json json, JsonValue jsonValue);

        void write(Json json);
    }

    public interface Serializer<T> {
        T read(Json json, JsonValue jsonValue, Class cls);

        void write(Json json, T t10, Class cls);
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Field f33544a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Class f33545b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f33546c;

        public a(Field field) {
            this.f33544a = field;
            this.f33545b = field.getElementType((ClassReflection.isAssignableFrom(z.class, field.getType()) || ClassReflection.isAssignableFrom(Map.class, field.getType())) ? 1 : 0);
            this.f33546c = field.isAnnotationPresent(Deprecated.class);
        }
    }

    public Json() {
        this.reader = new JsonReader();
        this.typeName = "class";
        this.usePrototypes = true;
        this.enumNames = true;
        this.typeToFields = new z<>();
        this.tagToClass = new z<>();
        this.classToTag = new z<>();
        this.classToSerializer = new z<>();
        this.classToDefaultValues = new z<>();
        this.equals1 = new Object[]{null};
        this.equals2 = new Object[]{null};
        this.outputType = JsonWriter.OutputType.minimal;
    }

    private String convertToString(Enum r10) {
        return this.enumNames ? r10.name() : r10.toString();
    }

    private Object[] getDefaultValues(Class cls) {
        if (!this.usePrototypes) {
            return null;
        }
        if (this.classToDefaultValues.c(cls)) {
            return this.classToDefaultValues.f(cls);
        }
        try {
            Object objNewInstance = newInstance(cls);
            b0<String, a> fields = getFields(cls);
            Object[] objArr = new Object[fields.f33821a];
            this.classToDefaultValues.r(cls, objArr);
            b<String> bVarX = fields.x();
            int i10 = bVarX.f33589b;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                a aVarF = fields.f(bVarX.get(i12));
                if (!this.ignoreDeprecated || !aVarF.f33546c) {
                    Field field = aVarF.f33544a;
                    int i13 = i11 + 1;
                    try {
                        objArr[i11] = field.get(objNewInstance);
                        i11 = i13;
                    } catch (SerializationException e10) {
                        e10.addTrace(field + " (" + cls.getName() + ")");
                        throw e10;
                    } catch (ReflectionException e11) {
                        throw new SerializationException("Error accessing field: " + field.getName() + " (" + cls.getName() + ")", e11);
                    } catch (RuntimeException e12) {
                        SerializationException serializationException = new SerializationException(e12);
                        serializationException.addTrace(field + " (" + cls.getName() + ")");
                        throw serializationException;
                    }
                }
            }
            return objArr;
        } catch (Exception unused) {
            this.classToDefaultValues.r(cls, null);
            return null;
        }
    }

    private b0<String, a> getFields(Class cls) {
        b0<String, a> b0VarF = this.typeToFields.f(cls);
        if (b0VarF != null) {
            return b0VarF;
        }
        b bVar = new b();
        for (Class superclass = cls; superclass != Object.class; superclass = superclass.getSuperclass()) {
            bVar.a(superclass);
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = bVar.f33589b - 1; i10 >= 0; i10--) {
            Collections.addAll(arrayList, ClassReflection.getDeclaredFields((Class) bVar.get(i10)));
        }
        b0<String, a> b0Var = new b0<>(arrayList.size());
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            Field field = (Field) arrayList.get(i11);
            if (!field.isTransient() && !field.isStatic() && !field.isSynthetic()) {
                if (!field.isAccessible()) {
                    try {
                        field.setAccessible(true);
                    } catch (RuntimeException unused) {
                    }
                }
                b0Var.r(field.getName(), new a(field));
            }
        }
        sortFields(cls, b0Var.f33600o);
        this.typeToFields.r(cls, b0Var);
        return b0Var;
    }

    public void addClassTag(String str, Class cls) {
        this.tagToClass.r(str, cls);
        this.classToTag.r(cls, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void copyFields(Object obj, Object obj2) {
        b0<String, a> fields = getFields(obj2.getClass());
        z.a<String, a> it = getFields(obj.getClass()).iterator();
        while (it.hasNext()) {
            z.b next = it.next();
            a aVarF = fields.f((String) next.f33835a);
            Field field = ((a) next.f33836b).f33544a;
            if (aVarF == null) {
                throw new SerializationException("To object is missing field: " + ((String) next.f33835a));
            }
            try {
                aVarF.f33544a.set(obj2, field.get(obj));
            } catch (ReflectionException e10) {
                throw new SerializationException("Error copying field: " + field.getName(), e10);
            }
        }
    }

    public <T> T fromJson(Class<T> cls, Reader reader) {
        return (T) readValue(cls, (Class) null, this.reader.parse(reader));
    }

    public Class getClass(String str) {
        return this.tagToClass.f(str);
    }

    public boolean getIgnoreUnknownFields() {
        return this.ignoreUnknownFields;
    }

    public JsonReader getReader() {
        return this.reader;
    }

    public <T> Serializer<T> getSerializer(Class<T> cls) {
        return this.classToSerializer.f(cls);
    }

    public String getTag(Class cls) {
        return this.classToTag.f(cls);
    }

    public JsonWriter getWriter() {
        return this.writer;
    }

    public boolean ignoreUnknownField(Class cls, String str) {
        return false;
    }

    public Object newInstance(Class cls) {
        try {
            return ClassReflection.newInstance(cls);
        } catch (Exception e10) {
            e = e10;
            try {
                Constructor declaredConstructor = ClassReflection.getDeclaredConstructor(cls, new Class[0]);
                declaredConstructor.setAccessible(true);
                return declaredConstructor.newInstance(new Object[0]);
            } catch (ReflectionException unused) {
                if (ClassReflection.isAssignableFrom(Enum.class, cls)) {
                    if (cls.getEnumConstants() == null) {
                        cls = cls.getSuperclass();
                    }
                    return cls.getEnumConstants()[0];
                }
                if (cls.isArray()) {
                    throw new SerializationException("Encountered JSON object when expected array of type: " + cls.getName(), e);
                }
                if (!ClassReflection.isMemberClass(cls) || ClassReflection.isStaticClass(cls)) {
                    throw new SerializationException("Class cannot be created (missing no-arg constructor): " + cls.getName(), e);
                }
                throw new SerializationException("Class cannot be created (non-static member class): " + cls.getName(), e);
            } catch (SecurityException unused2) {
                throw new SerializationException("Error constructing instance of class: " + cls.getName(), e);
            } catch (Exception e11) {
                e = e11;
                throw new SerializationException("Error constructing instance of class: " + cls.getName(), e);
            }
        }
    }

    public String prettyPrint(Object obj) {
        return prettyPrint(obj, 0);
    }

    public void readField(Object obj, String str, JsonValue jsonValue) {
        readField(obj, str, str, (Class) null, jsonValue);
    }

    public void readFields(Object obj, JsonValue jsonValue) {
        Class<?> cls = obj.getClass();
        b0<String, a> fields = getFields(cls);
        for (JsonValue jsonValue2 = jsonValue.child; jsonValue2 != null; jsonValue2 = jsonValue2.next) {
            a aVarF = fields.f(jsonValue2.name().replace(" ", "_"));
            if (aVarF == null) {
                if (!jsonValue2.name.equals(this.typeName) && !this.ignoreUnknownFields && !ignoreUnknownField(cls, jsonValue2.name)) {
                    SerializationException serializationException = new SerializationException("Field not found: " + jsonValue2.name + " (" + cls.getName() + ")");
                    serializationException.addTrace(jsonValue2.trace());
                    throw serializationException;
                }
            } else if (!this.ignoreDeprecated || this.readDeprecated || !aVarF.f33546c) {
                Field field = aVarF.f33544a;
                try {
                    field.set(obj, readValue(field.getType(), aVarF.f33545b, jsonValue2));
                } catch (SerializationException e10) {
                    e10.addTrace(field.getName() + " (" + cls.getName() + ")");
                    throw e10;
                } catch (ReflectionException e11) {
                    throw new SerializationException("Error accessing field: " + field.getName() + " (" + cls.getName() + ")", e11);
                } catch (RuntimeException e12) {
                    SerializationException serializationException2 = new SerializationException(e12);
                    serializationException2.addTrace(jsonValue2.trace());
                    serializationException2.addTrace(field.getName() + " (" + cls.getName() + ")");
                    throw serializationException2;
                }
            }
        }
    }

    public <T> T readValue(String str, Class<T> cls, JsonValue jsonValue) {
        return (T) readValue(cls, (Class) null, jsonValue.get(str));
    }

    public void setDefaultSerializer(Serializer serializer) {
        this.defaultSerializer = serializer;
    }

    public void setDeprecated(Class cls, String str, boolean z10) {
        a aVarF = getFields(cls).f(str);
        if (aVarF != null) {
            aVarF.f33546c = z10;
            return;
        }
        throw new SerializationException("Field not found: " + str + " (" + cls.getName() + ")");
    }

    public void setElementType(Class cls, String str, Class cls2) {
        a aVarF = getFields(cls).f(str);
        if (aVarF != null) {
            aVarF.f33545b = cls2;
            return;
        }
        throw new SerializationException("Field not found: " + str + " (" + cls.getName() + ")");
    }

    public void setEnumNames(boolean z10) {
        this.enumNames = z10;
    }

    public void setIgnoreDeprecated(boolean z10) {
        this.ignoreDeprecated = z10;
    }

    public void setIgnoreUnknownFields(boolean z10) {
        this.ignoreUnknownFields = z10;
    }

    public void setOutputType(JsonWriter.OutputType outputType) {
        this.outputType = outputType;
    }

    public void setQuoteLongValues(boolean z10) {
        this.quoteLongValues = z10;
    }

    public void setReadDeprecated(boolean z10) {
        this.readDeprecated = z10;
    }

    public void setReader(JsonReader jsonReader) {
        this.reader = jsonReader;
    }

    public <T> void setSerializer(Class<T> cls, Serializer<T> serializer) {
        this.classToSerializer.r(cls, serializer);
    }

    public void setSortFields(boolean z10) {
        this.sortFields = z10;
    }

    public void setTypeName(String str) {
        this.typeName = str;
    }

    public void setUsePrototypes(boolean z10) {
        this.usePrototypes = z10;
    }

    public void setWriter(Writer writer) {
        if (!(writer instanceof JsonWriter)) {
            writer = new JsonWriter(writer);
        }
        JsonWriter jsonWriter = (JsonWriter) writer;
        this.writer = jsonWriter;
        jsonWriter.setOutputType(this.outputType);
        this.writer.setQuoteLongValues(this.quoteLongValues);
    }

    public void sortFields(Class cls, b<String> bVar) {
        if (this.sortFields) {
            bVar.C();
        }
    }

    public String toJson(Object obj) {
        return toJson(obj, obj == null ? null : obj.getClass(), (Class) null);
    }

    public void writeArrayEnd() {
        try {
            this.writer.pop();
        } catch (IOException e10) {
            throw new SerializationException(e10);
        }
    }

    public void writeArrayStart(String str) {
        try {
            this.writer.name(str);
            this.writer.array();
        } catch (IOException e10) {
            throw new SerializationException(e10);
        }
    }

    public void writeField(Object obj, String str) {
        writeField(obj, str, str, null);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0088  */
    public void writeFields(Object obj) {
        Object[] objArr;
        Class<?> cls = obj.getClass();
        Object[] defaultValues = getDefaultValues(cls);
        b0<String, a> fields = getFields(cls);
        b<String> bVarX = fields.x();
        int i10 = bVarX.f33589b;
        int i11 = 0;
        int i12 = 0;
        while (i11 < i10) {
            a aVarF = fields.f(bVarX.get(i11));
            if (this.ignoreDeprecated && aVarF.f33546c) {
                objArr = defaultValues;
            } else {
                Field field = aVarF.f33544a;
                try {
                    Object obj2 = field.get(obj);
                    if (defaultValues != null) {
                        int i13 = i12 + 1;
                        Object obj3 = defaultValues[i12];
                        if (obj2 == null && obj3 == null) {
                            objArr = defaultValues;
                        } else {
                            if (obj2 == null || obj3 == null) {
                                objArr = defaultValues;
                            } else if (obj2.equals(obj3)) {
                                objArr = defaultValues;
                            } else if (obj2.getClass().isArray() && obj3.getClass().isArray()) {
                                Object[] objArr2 = this.equals1;
                                objArr2[0] = obj2;
                                objArr = defaultValues;
                                Object[] objArr3 = this.equals2;
                                objArr3[0] = obj3;
                                if (Arrays.deepEquals(objArr2, objArr3)) {
                                }
                            } else {
                                objArr = defaultValues;
                            }
                            i12 = i13;
                        }
                        i12 = i13;
                    } else {
                        objArr = defaultValues;
                    }
                    this.writer.name(field.getName());
                    writeValue(obj2, field.getType(), aVarF.f33545b);
                } catch (SerializationException e10) {
                    e10.addTrace(field + " (" + cls.getName() + ")");
                    throw e10;
                } catch (ReflectionException e11) {
                    throw new SerializationException("Error accessing field: " + field.getName() + " (" + cls.getName() + ")", e11);
                } catch (Exception e12) {
                    SerializationException serializationException = new SerializationException(e12);
                    serializationException.addTrace(field + " (" + cls.getName() + ")");
                    throw serializationException;
                }
            }
            i11++;
            defaultValues = objArr;
        }
    }

    public void writeObjectEnd() {
        try {
            this.writer.pop();
        } catch (IOException e10) {
            throw new SerializationException(e10);
        }
    }

    public void writeObjectStart(String str) {
        try {
            this.writer.name(str);
            writeObjectStart();
        } catch (IOException e10) {
            throw new SerializationException(e10);
        }
    }

    public void writeType(Class cls) {
        if (this.typeName == null) {
            return;
        }
        String tag = getTag(cls);
        if (tag == null) {
            tag = cls.getName();
        }
        try {
            this.writer.set(this.typeName, tag);
        } catch (IOException e10) {
            throw new SerializationException(e10);
        }
    }

    public void writeValue(String str, Object obj) {
        try {
            this.writer.name(str);
            if (obj == null) {
                writeValue(obj, (Class) null, (Class) null);
            } else {
                writeValue(obj, obj.getClass(), (Class) null);
            }
        } catch (IOException e10) {
            throw new SerializationException(e10);
        }
    }

    private String convertToString(Object obj) {
        if (obj instanceof Enum) {
            return convertToString((Enum) obj);
        }
        return obj instanceof Class ? ((Class) obj).getName() : String.valueOf(obj);
    }

    public <T> T fromJson(Class<T> cls, Class cls2, Reader reader) {
        return (T) readValue(cls, cls2, this.reader.parse(reader));
    }

    public String prettyPrint(String str) {
        return prettyPrint(str, 0);
    }

    public void readField(Object obj, String str, Class cls, JsonValue jsonValue) {
        readField(obj, str, str, cls, jsonValue);
    }

    public <T> T readValue(String str, Class<T> cls, T t10, JsonValue jsonValue) {
        JsonValue jsonValue2 = jsonValue.get(str);
        return jsonValue2 == null ? t10 : (T) readValue(cls, (Class) null, jsonValue2);
    }

    public String toJson(Object obj, Class cls) {
        return toJson(obj, cls, (Class) null);
    }

    public void writeField(Object obj, String str, Class cls) {
        writeField(obj, str, str, cls);
    }

    public <T> T fromJson(Class<T> cls, InputStream inputStream) {
        return (T) readValue(cls, (Class) null, this.reader.parse(inputStream));
    }

    public String prettyPrint(Object obj, int i10) {
        return prettyPrint(toJson(obj), i10);
    }

    public void readField(Object obj, String str, String str2, JsonValue jsonValue) {
        readField(obj, str, str2, (Class) null, jsonValue);
    }

    public String toJson(Object obj, Class cls, Class cls2) {
        StringWriter stringWriter = new StringWriter();
        toJson(obj, cls, cls2, stringWriter);
        return stringWriter.toString();
    }

    public void writeField(Object obj, String str, String str2) {
        writeField(obj, str, str2, null);
    }

    public <T> T fromJson(Class<T> cls, Class cls2, InputStream inputStream) {
        return (T) readValue(cls, cls2, this.reader.parse(inputStream));
    }

    public String prettyPrint(String str, int i10) {
        return this.reader.parse(str).prettyPrint(this.outputType, i10);
    }

    public void readField(Object obj, String str, String str2, Class cls, JsonValue jsonValue) {
        Class<?> cls2 = obj.getClass();
        a aVarF = getFields(cls2).f(str);
        if (aVarF != null) {
            Field field = aVarF.f33544a;
            if (cls == null) {
                cls = aVarF.f33545b;
            }
            readField(obj, field, str2, cls, jsonValue);
            return;
        }
        throw new SerializationException("Field not found: " + str + " (" + cls2.getName() + ")");
    }

    public <T> T readValue(String str, Class<T> cls, Class cls2, JsonValue jsonValue) {
        return (T) readValue(cls, cls2, jsonValue.get(str));
    }

    public void writeArrayStart() {
        try {
            this.writer.array();
        } catch (IOException e10) {
            throw new SerializationException(e10);
        }
    }

    public void writeField(Object obj, String str, String str2, Class cls) {
        Class<?> cls2 = obj.getClass();
        a aVarF = getFields(cls2).f(str);
        if (aVarF == null) {
            throw new SerializationException("Field not found: " + str + " (" + cls2.getName() + ")");
        }
        Field field = aVarF.f33544a;
        if (cls == null) {
            cls = aVarF.f33545b;
        }
        try {
            this.writer.name(str2);
            writeValue(field.get(obj), field.getType(), cls);
        } catch (SerializationException e10) {
            e10.addTrace(field + " (" + cls2.getName() + ")");
            throw e10;
        } catch (ReflectionException e11) {
            throw new SerializationException("Error accessing field: " + field.getName() + " (" + cls2.getName() + ")", e11);
        } catch (Exception e12) {
            SerializationException serializationException = new SerializationException(e12);
            serializationException.addTrace(field + " (" + cls2.getName() + ")");
            throw serializationException;
        }
    }

    public void writeObjectStart(String str, Class cls, Class cls2) {
        try {
            this.writer.name(str);
            writeObjectStart(cls, cls2);
        } catch (IOException e10) {
            throw new SerializationException(e10);
        }
    }

    public <T> T fromJson(Class<T> cls, i3.a aVar) {
        try {
            return (T) readValue(cls, (Class) null, this.reader.parse(aVar));
        } catch (Exception e10) {
            throw new SerializationException("Error reading file: " + aVar, e10);
        }
    }

    public String prettyPrint(Object obj, JsonValue.PrettyPrintSettings prettyPrintSettings) {
        return prettyPrint(toJson(obj), prettyPrintSettings);
    }

    public <T> T readValue(String str, Class<T> cls, Class cls2, T t10, JsonValue jsonValue) {
        return (T) readValue(cls, cls2, t10, jsonValue.get(str));
    }

    public void writeValue(String str, Object obj, Class cls) {
        try {
            this.writer.name(str);
            writeValue(obj, cls, (Class) null);
        } catch (IOException e10) {
            throw new SerializationException(e10);
        }
    }

    public String prettyPrint(String str, JsonValue.PrettyPrintSettings prettyPrintSettings) {
        return this.reader.parse(str).prettyPrint(prettyPrintSettings);
    }

    public void toJson(Object obj, i3.a aVar) {
        toJson(obj, obj == null ? null : obj.getClass(), (Class) null, aVar);
    }

    public <T> T fromJson(Class<T> cls, Class cls2, i3.a aVar) {
        try {
            return (T) readValue(cls, cls2, this.reader.parse(aVar));
        } catch (Exception e10) {
            throw new SerializationException("Error reading file: " + aVar, e10);
        }
    }

    public <T> T readValue(Class<T> cls, Class cls2, T t10, JsonValue jsonValue) {
        return jsonValue == null ? t10 : (T) readValue(cls, cls2, jsonValue);
    }

    public void toJson(Object obj, Class cls, i3.a aVar) {
        toJson(obj, cls, (Class) null, aVar);
    }

    public void writeObjectStart() {
        try {
            this.writer.object();
        } catch (IOException e10) {
            throw new SerializationException(e10);
        }
    }

    public <T> T readValue(Class<T> cls, JsonValue jsonValue) {
        return (T) readValue(cls, (Class) null, jsonValue);
    }

    public void toJson(Object obj, Class cls, Class cls2, i3.a aVar) {
        Writer writerT = null;
        try {
            try {
                writerT = aVar.t(false, C.UTF8_NAME);
                toJson(obj, cls, cls2, writerT);
                p0.a(writerT);
            } catch (Exception e10) {
                throw new SerializationException("Error writing file: " + aVar, e10);
            }
        } catch (Throwable th) {
            p0.a(writerT);
            throw th;
        }
    }

    public void writeValue(String str, Object obj, Class cls, Class cls2) {
        try {
            this.writer.name(str);
            writeValue(obj, cls, cls2);
        } catch (IOException e10) {
            throw new SerializationException(e10);
        }
    }

    public <T> T fromJson(Class<T> cls, char[] cArr, int i10, int i11) {
        return (T) readValue(cls, (Class) null, this.reader.parse(cArr, i10, i11));
    }

    /* JADX WARN: Code duplicated, block: B:230:0x0384 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:233:0x038a  */
    /* JADX WARN: Code duplicated, block: B:237:0x0392  */
    /* JADX WARN: Code duplicated, block: B:242:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:245:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:308:0x0471 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:313:0x0386 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x0325, code lost:
    
        if (r2 != r0) goto L210;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v109 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v58, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v59, types: [T, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v60, types: [T, com.badlogic.gdx.utils.c] */
    /* JADX WARN: Type inference failed for: r0v61, types: [T, com.badlogic.gdx.utils.u] */
    /* JADX WARN: Type inference failed for: r0v62, types: [T, com.badlogic.gdx.utils.v] */
    /* JADX WARN: Type inference failed for: r0v63, types: [T, com.badlogic.gdx.utils.t] */
    /* JADX WARN: Type inference failed for: r0v64, types: [T, com.badlogic.gdx.utils.a0] */
    /* JADX WARN: Type inference failed for: r0v65, types: [T, com.badlogic.gdx.utils.x] */
    /* JADX WARN: Type inference failed for: r0v66, types: [T, com.badlogic.gdx.utils.y] */
    /* JADX WARN: Type inference failed for: r0v67, types: [T, com.badlogic.gdx.utils.z] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r12v5, types: [com.badlogic.gdx.utils.Json$Serializer] */
    /* JADX WARN: Type inference failed for: r15v2, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v1, types: [com.badlogic.gdx.utils.JsonValue] */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r21v0, types: [com.badlogic.gdx.utils.Json] */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v2, types: [com.badlogic.gdx.utils.JsonValue] */
    /* JADX WARN: Type inference failed for: r24v0, types: [T, com.badlogic.gdx.utils.JsonValue] */
    /* JADX WARN: Type inference failed for: r2v25, types: [com.badlogic.gdx.utils.Json$Serializable] */
    /* JADX WARN: Type inference failed for: r2v63, types: [com.badlogic.gdx.utils.i0] */
    /* JADX WARN: Type inference failed for: r2v67, types: [com.badlogic.gdx.utils.b] */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r4v3, types: [T, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.badlogic.gdx.utils.JsonValue, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.badlogic.gdx.utils.JsonValue] */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.badlogic.gdx.utils.JsonValue, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> T readValue(java.lang.Class<T> r22, java.lang.Class r23, com.badlogic.gdx.utils.JsonValue r24) {
        /*
            Method dump skipped, instruction units count: 1140
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.Json.readValue(java.lang.Class, java.lang.Class, com.badlogic.gdx.utils.JsonValue):java.lang.Object");
    }

    public void writeObjectStart(Class cls, Class cls2) {
        try {
            this.writer.object();
            if (cls2 == null || cls2 != cls) {
                writeType(cls);
            }
        } catch (IOException e10) {
            throw new SerializationException(e10);
        }
    }

    public <T> T fromJson(Class<T> cls, Class cls2, char[] cArr, int i10, int i11) {
        return (T) readValue(cls, cls2, this.reader.parse(cArr, i10, i11));
    }

    public void readField(Object obj, Field field, String str, Class cls, JsonValue jsonValue) {
        JsonValue jsonValue2 = jsonValue.get(str);
        if (jsonValue2 == null) {
            return;
        }
        try {
            field.set(obj, readValue(field.getType(), cls, jsonValue2));
        } catch (SerializationException e10) {
            e10.addTrace(field.getName() + " (" + field.getDeclaringClass().getName() + ")");
            throw e10;
        } catch (ReflectionException e11) {
            throw new SerializationException("Error accessing field: " + field.getName() + " (" + field.getDeclaringClass().getName() + ")", e11);
        } catch (RuntimeException e12) {
            SerializationException serializationException = new SerializationException(e12);
            serializationException.addTrace(jsonValue2.trace());
            serializationException.addTrace(field.getName() + " (" + field.getDeclaringClass().getName() + ")");
            throw serializationException;
        }
    }

    public <T> T fromJson(Class<T> cls, String str) {
        return (T) readValue(cls, (Class) null, this.reader.parse(str));
    }

    public void writeValue(Object obj) {
        if (obj == null) {
            writeValue(obj, (Class) null, (Class) null);
        } else {
            writeValue(obj, obj.getClass(), (Class) null);
        }
    }

    public <T> T fromJson(Class<T> cls, Class cls2, String str) {
        return (T) readValue(cls, cls2, this.reader.parse(str));
    }

    public Json(JsonWriter.OutputType outputType) {
        this.reader = new JsonReader();
        this.typeName = "class";
        this.usePrototypes = true;
        this.enumNames = true;
        this.typeToFields = new z<>();
        this.tagToClass = new z<>();
        this.classToTag = new z<>();
        this.classToSerializer = new z<>();
        this.classToDefaultValues = new z<>();
        this.equals1 = new Object[]{null};
        this.equals2 = new Object[]{null};
        this.outputType = outputType;
    }

    public void writeValue(Object obj, Class cls) {
        writeValue(obj, cls, (Class) null);
    }

    public void toJson(Object obj, Writer writer) {
        toJson(obj, obj == null ? null : obj.getClass(), (Class) null, writer);
    }

    public void writeValue(Object obj, Class cls, Class cls2) {
        Class cls3 = cls;
        try {
            if (obj == null) {
                this.writer.value((String) null);
                return;
            }
            if ((cls3 == null || !cls3.isPrimitive()) && cls3 != String.class && cls3 != Integer.class && cls3 != Boolean.class && cls3 != Float.class && cls3 != Long.class && cls3 != Double.class && cls3 != Short.class && cls3 != Byte.class && cls3 != Character.class) {
                Class<?> superclass = obj.getClass();
                if (!superclass.isPrimitive() && superclass != String.class && superclass != Integer.class && superclass != Boolean.class && superclass != Float.class && superclass != Long.class && superclass != Double.class && superclass != Short.class && superclass != Byte.class && superclass != Character.class) {
                    if (obj instanceof Serializable) {
                        writeObjectStart(superclass, cls3);
                        ((Serializable) obj).write(this);
                        writeObjectEnd();
                        return;
                    }
                    Serializer serializerF = this.classToSerializer.f(superclass);
                    if (serializerF != null) {
                        serializerF.write(this, obj, cls3);
                        return;
                    }
                    int i10 = 0;
                    if (obj instanceof b) {
                        if (cls3 != null && superclass != cls3 && superclass != b.class) {
                            throw new SerializationException("Serialization of an Array other than the known type is not supported.\nKnown type: " + cls3 + "\nActual type: " + superclass);
                        }
                        writeArrayStart();
                        b bVar = (b) obj;
                        int i11 = bVar.f33589b;
                        while (i10 < i11) {
                            writeValue(bVar.get(i10), cls2, (Class) null);
                            i10++;
                        }
                        writeArrayEnd();
                        return;
                    }
                    if (obj instanceof i0) {
                        if (cls3 != null && superclass != cls3 && superclass != i0.class) {
                            throw new SerializationException("Serialization of a Queue other than the known type is not supported.\nKnown type: " + cls3 + "\nActual type: " + superclass);
                        }
                        writeArrayStart();
                        i0 i0Var = (i0) obj;
                        int i12 = i0Var.f33641d;
                        while (i10 < i12) {
                            writeValue(i0Var.get(i10), cls2, (Class) null);
                            i10++;
                        }
                        writeArrayEnd();
                        return;
                    }
                    if (obj instanceof Collection) {
                        if (this.typeName != null && superclass != ArrayList.class && (cls3 == null || cls3 != superclass)) {
                            writeObjectStart(superclass, cls3);
                            writeArrayStart(FirebaseAnalytics.Param.ITEMS);
                            Iterator it = ((Collection) obj).iterator();
                            while (it.hasNext()) {
                                writeValue(it.next(), cls2, (Class) null);
                            }
                            writeArrayEnd();
                            writeObjectEnd();
                            return;
                        }
                        writeArrayStart();
                        Iterator it2 = ((Collection) obj).iterator();
                        while (it2.hasNext()) {
                            writeValue(it2.next(), cls2, (Class) null);
                        }
                        writeArrayEnd();
                        return;
                    }
                    if (superclass.isArray()) {
                        Class componentType = cls2 == null ? superclass.getComponentType() : cls2;
                        int length = ArrayReflection.getLength(obj);
                        writeArrayStart();
                        while (i10 < length) {
                            writeValue(ArrayReflection.get(obj, i10), componentType, (Class) null);
                            i10++;
                        }
                        writeArrayEnd();
                        return;
                    }
                    if (obj instanceof z) {
                        if (cls3 == null) {
                            cls3 = z.class;
                        }
                        writeObjectStart(superclass, cls3);
                        z.a it3 = ((z) obj).d().iterator();
                        while (it3.hasNext()) {
                            z.b next = it3.next();
                            this.writer.name(convertToString(next.f33835a));
                            writeValue(next.f33836b, cls2, (Class) null);
                        }
                        writeObjectEnd();
                        return;
                    }
                    if (obj instanceof y) {
                        if (cls3 == null) {
                            cls3 = y.class;
                        }
                        writeObjectStart(superclass, cls3);
                        y.a it4 = ((y) obj).b().iterator();
                        while (it4.hasNext()) {
                            y.b next2 = it4.next();
                            this.writer.name(convertToString(next2.f33813a));
                            writeValue(Integer.valueOf(next2.f33814b), Integer.class);
                        }
                        writeObjectEnd();
                        return;
                    }
                    if (obj instanceof x) {
                        if (cls3 == null) {
                            cls3 = x.class;
                        }
                        writeObjectStart(superclass, cls3);
                        x.a it5 = ((x) obj).b().iterator();
                        while (it5.hasNext()) {
                            x.b next3 = it5.next();
                            this.writer.name(convertToString(next3.f33796a));
                            writeValue(Float.valueOf(next3.f33797b), Float.class);
                        }
                        writeObjectEnd();
                        return;
                    }
                    if (obj instanceof a0) {
                        if (cls3 == null) {
                            cls3 = a0.class;
                        }
                        writeObjectStart(superclass, cls3);
                        this.writer.name("values");
                        writeArrayStart();
                        a0.a it6 = ((a0) obj).iterator();
                        while (it6.hasNext()) {
                            writeValue(it6.next(), cls2, (Class) null);
                        }
                        writeArrayEnd();
                        writeObjectEnd();
                        return;
                    }
                    if (obj instanceof t) {
                        if (cls3 == null) {
                            cls3 = t.class;
                        }
                        writeObjectStart(superclass, cls3);
                        for (t.b bVar2 : ((t) obj).a()) {
                            this.writer.name(String.valueOf(bVar2.f33733a));
                            writeValue(bVar2.f33734b, cls2, (Class) null);
                        }
                        writeObjectEnd();
                        return;
                    }
                    if (obj instanceof v) {
                        if (cls3 == null) {
                            cls3 = v.class;
                        }
                        writeObjectStart(superclass, cls3);
                        for (v.b bVar3 : ((v) obj).a()) {
                            this.writer.name(String.valueOf(bVar3.f33779a));
                            writeValue(bVar3.f33780b, cls2, (Class) null);
                        }
                        writeObjectEnd();
                        return;
                    }
                    if (obj instanceof u) {
                        if (cls3 == null) {
                            cls3 = u.class;
                        }
                        writeObjectStart(superclass, cls3);
                        this.writer.name("values");
                        writeArrayStart();
                        u.a aVarD = ((u) obj).d();
                        while (aVarD.f33762a) {
                            writeValue(Integer.valueOf(aVarD.b()), Integer.class, (Class) null);
                        }
                        writeArrayEnd();
                        writeObjectEnd();
                        return;
                    }
                    if (obj instanceof c) {
                        if (cls3 == null) {
                            cls3 = c.class;
                        }
                        writeObjectStart(superclass, cls3);
                        c cVar = (c) obj;
                        int i13 = cVar.f33606c;
                        while (i10 < i13) {
                            this.writer.name(convertToString(cVar.f33604a[i10]));
                            writeValue(cVar.f33605b[i10], cls2, (Class) null);
                            i10++;
                        }
                        writeObjectEnd();
                        return;
                    }
                    if (obj instanceof Map) {
                        if (cls3 == null) {
                            cls3 = HashMap.class;
                        }
                        writeObjectStart(superclass, cls3);
                        for (Map.Entry entry : ((Map) obj).entrySet()) {
                            this.writer.name(convertToString(entry.getKey()));
                            writeValue(entry.getValue(), cls2, (Class) null);
                        }
                        writeObjectEnd();
                        return;
                    }
                    if (ClassReflection.isAssignableFrom(Enum.class, superclass)) {
                        if (superclass.getEnumConstants() == null) {
                            superclass = superclass.getSuperclass();
                        }
                        if (this.typeName != null && (cls3 == null || cls3 != superclass)) {
                            writeObjectStart(superclass, null);
                            this.writer.name("value");
                            this.writer.value(convertToString((Enum) obj));
                            writeObjectEnd();
                            return;
                        }
                        this.writer.value(convertToString((Enum) obj));
                        return;
                    }
                    writeObjectStart(superclass, cls3);
                    writeFields(obj);
                    writeObjectEnd();
                    return;
                }
                writeObjectStart(superclass, null);
                writeValue("value", obj);
                writeObjectEnd();
                return;
            }
            this.writer.value(obj);
        } catch (IOException e10) {
            throw new SerializationException(e10);
        }
    }

    public void toJson(Object obj, Class cls, Writer writer) {
        toJson(obj, cls, (Class) null, writer);
    }

    public void toJson(Object obj, Class cls, Class cls2, Writer writer) {
        setWriter(writer);
        try {
            writeValue(obj, cls, cls2);
        } finally {
            p0.a(this.writer);
            this.writer = null;
        }
    }
}
