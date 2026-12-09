package com.badlogic.gdx.utils.reflect;

import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes3.dex */
public final class ClassReflection {
    public static Class forName(String str) throws ReflectionException {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e10) {
            throw new ReflectionException("Class not found: " + str, e10);
        }
    }

    public static Annotation getAnnotation(Class cls, Class<? extends java.lang.annotation.Annotation> cls2) {
        java.lang.annotation.Annotation annotation = cls.getAnnotation(cls2);
        if (annotation != null) {
            return new Annotation(annotation);
        }
        return null;
    }

    public static Annotation[] getAnnotations(Class cls) {
        java.lang.annotation.Annotation[] annotations = cls.getAnnotations();
        Annotation[] annotationArr = new Annotation[annotations.length];
        for (int i10 = 0; i10 < annotations.length; i10++) {
            annotationArr[i10] = new Annotation(annotations[i10]);
        }
        return annotationArr;
    }

    public static Class getComponentType(Class cls) {
        return cls.getComponentType();
    }

    public static Constructor getConstructor(Class cls, Class... clsArr) throws ReflectionException {
        try {
            return new Constructor(cls.getConstructor(clsArr));
        } catch (NoSuchMethodException e10) {
            throw new ReflectionException("Constructor not found for class: " + cls.getName(), e10);
        } catch (SecurityException e11) {
            throw new ReflectionException("Security violation occurred while getting constructor for class: '" + cls.getName() + "'.", e11);
        }
    }

    public static Constructor[] getConstructors(Class cls) {
        java.lang.reflect.Constructor<?>[] constructors = cls.getConstructors();
        Constructor[] constructorArr = new Constructor[constructors.length];
        int length = constructors.length;
        for (int i10 = 0; i10 < length; i10++) {
            constructorArr[i10] = new Constructor(constructors[i10]);
        }
        return constructorArr;
    }

    public static Annotation getDeclaredAnnotation(Class cls, Class<? extends java.lang.annotation.Annotation> cls2) {
        for (java.lang.annotation.Annotation annotation : cls.getDeclaredAnnotations()) {
            if (annotation.annotationType().equals(cls2)) {
                return new Annotation(annotation);
            }
        }
        return null;
    }

    public static Annotation[] getDeclaredAnnotations(Class cls) {
        java.lang.annotation.Annotation[] declaredAnnotations = cls.getDeclaredAnnotations();
        Annotation[] annotationArr = new Annotation[declaredAnnotations.length];
        for (int i10 = 0; i10 < declaredAnnotations.length; i10++) {
            annotationArr[i10] = new Annotation(declaredAnnotations[i10]);
        }
        return annotationArr;
    }

    public static Constructor getDeclaredConstructor(Class cls, Class... clsArr) throws ReflectionException {
        try {
            return new Constructor(cls.getDeclaredConstructor(clsArr));
        } catch (NoSuchMethodException e10) {
            throw new ReflectionException("Constructor not found for class: " + cls.getName(), e10);
        } catch (SecurityException e11) {
            throw new ReflectionException("Security violation while getting constructor for class: " + cls.getName(), e11);
        }
    }

    public static Field getDeclaredField(Class cls, String str) throws ReflectionException {
        try {
            return new Field(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e10) {
            throw new ReflectionException("Field not found: " + str + ", for class: " + cls.getName(), e10);
        } catch (SecurityException e11) {
            throw new ReflectionException("Security violation while getting field: " + str + ", for class: " + cls.getName(), e11);
        }
    }

    public static Field[] getDeclaredFields(Class cls) {
        java.lang.reflect.Field[] declaredFields = cls.getDeclaredFields();
        Field[] fieldArr = new Field[declaredFields.length];
        int length = declaredFields.length;
        for (int i10 = 0; i10 < length; i10++) {
            fieldArr[i10] = new Field(declaredFields[i10]);
        }
        return fieldArr;
    }

    public static Method getDeclaredMethod(Class cls, String str, Class... clsArr) throws ReflectionException {
        try {
            return new Method(cls.getDeclaredMethod(str, clsArr));
        } catch (NoSuchMethodException e10) {
            throw new ReflectionException("Method not found: " + str + ", for class: " + cls.getName(), e10);
        } catch (SecurityException e11) {
            throw new ReflectionException("Security violation while getting method: " + str + ", for class: " + cls.getName(), e11);
        }
    }

    public static Method[] getDeclaredMethods(Class cls) {
        java.lang.reflect.Method[] declaredMethods = cls.getDeclaredMethods();
        Method[] methodArr = new Method[declaredMethods.length];
        int length = declaredMethods.length;
        for (int i10 = 0; i10 < length; i10++) {
            methodArr[i10] = new Method(declaredMethods[i10]);
        }
        return methodArr;
    }

    public static Object[] getEnumConstants(Class cls) {
        return cls.getEnumConstants();
    }

    public static Field getField(Class cls, String str) throws ReflectionException {
        try {
            return new Field(cls.getField(str));
        } catch (NoSuchFieldException e10) {
            throw new ReflectionException("Field not found: " + str + ", for class: " + cls.getName(), e10);
        } catch (SecurityException e11) {
            throw new ReflectionException("Security violation while getting field: " + str + ", for class: " + cls.getName(), e11);
        }
    }

    public static Field[] getFields(Class cls) {
        java.lang.reflect.Field[] fields = cls.getFields();
        Field[] fieldArr = new Field[fields.length];
        int length = fields.length;
        for (int i10 = 0; i10 < length; i10++) {
            fieldArr[i10] = new Field(fields[i10]);
        }
        return fieldArr;
    }

    public static Class[] getInterfaces(Class cls) {
        return cls.getInterfaces();
    }

    public static Method getMethod(Class cls, String str, Class... clsArr) throws ReflectionException {
        try {
            return new Method(cls.getMethod(str, clsArr));
        } catch (NoSuchMethodException e10) {
            throw new ReflectionException("Method not found: " + str + ", for class: " + cls.getName(), e10);
        } catch (SecurityException e11) {
            throw new ReflectionException("Security violation while getting method: " + str + ", for class: " + cls.getName(), e11);
        }
    }

    public static Method[] getMethods(Class cls) {
        java.lang.reflect.Method[] methods = cls.getMethods();
        Method[] methodArr = new Method[methods.length];
        int length = methods.length;
        for (int i10 = 0; i10 < length; i10++) {
            methodArr[i10] = new Method(methods[i10]);
        }
        return methodArr;
    }

    public static String getSimpleName(Class cls) {
        return cls.getSimpleName();
    }

    public static boolean isAbstract(Class cls) {
        return Modifier.isAbstract(cls.getModifiers());
    }

    public static boolean isAnnotation(Class cls) {
        return cls.isAnnotation();
    }

    public static boolean isAnnotationPresent(Class cls, Class<? extends java.lang.annotation.Annotation> cls2) {
        return cls.isAnnotationPresent(cls2);
    }

    public static boolean isArray(Class cls) {
        return cls.isArray();
    }

    public static boolean isAssignableFrom(Class cls, Class cls2) {
        return cls.isAssignableFrom(cls2);
    }

    public static boolean isEnum(Class cls) {
        return cls.isEnum();
    }

    public static boolean isInstance(Class cls, Object obj) {
        return cls.isInstance(obj);
    }

    public static boolean isInterface(Class cls) {
        return cls.isInterface();
    }

    public static boolean isMemberClass(Class cls) {
        return cls.isMemberClass();
    }

    public static boolean isPrimitive(Class cls) {
        return cls.isPrimitive();
    }

    public static boolean isStaticClass(Class cls) {
        return Modifier.isStatic(cls.getModifiers());
    }

    public static <T> T newInstance(Class<T> cls) throws ReflectionException {
        try {
            return cls.newInstance();
        } catch (IllegalAccessException e10) {
            throw new ReflectionException("Could not instantiate instance of class: " + cls.getName(), e10);
        } catch (InstantiationException e11) {
            throw new ReflectionException("Could not instantiate instance of class: " + cls.getName(), e11);
        }
    }
}
