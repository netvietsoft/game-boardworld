package com.badlogic.gdx.scenes.scene2d.utils;

import com.badlogic.gdx.graphics.a;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.b;
import d3.g;
import j3.c;

/* JADX INFO: loaded from: classes3.dex */
public class ScissorStack {
    private static b<Rectangle> scissors = new b<>();
    static Vector3 tmp = new Vector3();
    static final Rectangle viewport = new Rectangle();

    public static void calculateScissors(a aVar, Matrix4 matrix4, Rectangle rectangle, Rectangle rectangle2) {
        calculateScissors(aVar, 0.0f, 0.0f, g.f64388b.getWidth(), g.f64388b.getHeight(), matrix4, rectangle, rectangle2);
    }

    private static void fix(Rectangle rectangle) {
        rectangle.f33319x = Math.round(rectangle.f33319x);
        rectangle.f33320y = Math.round(rectangle.f33320y);
        rectangle.width = Math.round(rectangle.width);
        float fRound = Math.round(rectangle.height);
        rectangle.height = fRound;
        float f10 = rectangle.width;
        if (f10 < 0.0f) {
            float f11 = -f10;
            rectangle.width = f11;
            rectangle.f33319x -= f11;
        }
        if (fRound < 0.0f) {
            float f12 = -fRound;
            rectangle.height = f12;
            rectangle.f33320y -= f12;
        }
    }

    public static Rectangle getViewport() {
        b<Rectangle> bVar = scissors;
        if (bVar.f33589b == 0) {
            Rectangle rectangle = viewport;
            rectangle.set(0.0f, 0.0f, g.f64388b.getWidth(), g.f64388b.getHeight());
            return rectangle;
        }
        Rectangle rectanglePeek = bVar.peek();
        Rectangle rectangle2 = viewport;
        rectangle2.set(rectanglePeek);
        return rectangle2;
    }

    public static Rectangle peekScissors() {
        b<Rectangle> bVar = scissors;
        if (bVar.f33589b == 0) {
            return null;
        }
        return bVar.peek();
    }

    public static Rectangle popScissors() {
        Rectangle rectanglePop = scissors.pop();
        b<Rectangle> bVar = scissors;
        if (bVar.f33589b == 0) {
            g.f64393g.R(3089);
            return rectanglePop;
        }
        Rectangle rectanglePeek = bVar.peek();
        c.a((int) rectanglePeek.f33319x, (int) rectanglePeek.f33320y, (int) rectanglePeek.width, (int) rectanglePeek.height);
        return rectanglePop;
    }

    public static boolean pushScissors(Rectangle rectangle) {
        fix(rectangle);
        b<Rectangle> bVar = scissors;
        int i10 = bVar.f33589b;
        if (i10 != 0) {
            Rectangle rectangle2 = bVar.get(i10 - 1);
            float fMax = Math.max(rectangle2.f33319x, rectangle.f33319x);
            float fMin = Math.min(rectangle2.f33319x + rectangle2.width, rectangle.f33319x + rectangle.width) - fMax;
            if (fMin < 1.0f) {
                return false;
            }
            float fMax2 = Math.max(rectangle2.f33320y, rectangle.f33320y);
            float fMin2 = Math.min(rectangle2.f33320y + rectangle2.height, rectangle.f33320y + rectangle.height) - fMax2;
            if (fMin2 < 1.0f) {
                return false;
            }
            rectangle.f33319x = fMax;
            rectangle.f33320y = fMax2;
            rectangle.width = fMin;
            rectangle.height = Math.max(1.0f, fMin2);
        } else {
            if (rectangle.width < 1.0f || rectangle.height < 1.0f) {
                return false;
            }
            g.f64393g.b(3089);
        }
        scissors.a(rectangle);
        c.a((int) rectangle.f33319x, (int) rectangle.f33320y, (int) rectangle.width, (int) rectangle.height);
        return true;
    }

    public static void calculateScissors(a aVar, float f10, float f11, float f12, float f13, Matrix4 matrix4, Rectangle rectangle, Rectangle rectangle2) {
        tmp.set(rectangle.f33319x, rectangle.f33320y, 0.0f);
        tmp.mul(matrix4);
        aVar.a(tmp, f10, f11, f12, f13);
        Vector3 vector3 = tmp;
        rectangle2.f33319x = vector3.f33323x;
        rectangle2.f33320y = vector3.f33324y;
        vector3.set(rectangle.f33319x + rectangle.width, rectangle.f33320y + rectangle.height, 0.0f);
        tmp.mul(matrix4);
        aVar.a(tmp, f10, f11, f12, f13);
        Vector3 vector4 = tmp;
        rectangle2.width = vector4.f33323x - rectangle2.f33319x;
        rectangle2.height = vector4.f33324y - rectangle2.f33320y;
    }
}
