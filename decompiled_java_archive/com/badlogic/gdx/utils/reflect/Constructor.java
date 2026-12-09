package com.badlogic.gdx.utils.reflect;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public final class Constructor {
    private final java.lang.reflect.Constructor constructor;

    public Constructor(java.lang.reflect.Constructor constructor) {
        this.constructor = constructor;
    }

    public Class getDeclaringClass() {
        return this.constructor.getDeclaringClass();
    }

    public Class[] getParameterTypes() {
        return this.constructor.getParameterTypes();
    }

    public boolean isAccessible() {
        return this.constructor.isAccessible();
    }

    public Object newInstance(Object... objArr) throws ReflectionException {
        try {
            return this.constructor.newInstance(objArr);
        } catch (IllegalAccessException e10) {
            throw new ReflectionException("Could not instantiate instance of class: " + getDeclaringClass().getName(), e10);
        } catch (IllegalArgumentException e11) {
            throw new ReflectionException("Illegal argument(s) supplied to constructor for class: " + getDeclaringClass().getName(), e11);
        } catch (InstantiationException e12) {
            throw new ReflectionException("Could not instantiate instance of class: " + getDeclaringClass().getName(), e12);
        } catch (InvocationTargetException e13) {
            throw new ReflectionException("Exception occurred in constructor for class: " + getDeclaringClass().getName(), e13);
        }
    }

    public void setAccessible(boolean z10) {
        this.constructor.setAccessible(z10);
    }
}
