package com.badlogic.gdx.scenes.scene2d;

import com.badlogic.gdx.math.Vector2;

/* JADX INFO: loaded from: classes3.dex */
public class InputListener implements EventListener {
    private static final Vector2 tmpCoords = new Vector2();

    public static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$badlogic$gdx$scenes$scene2d$InputEvent$Type;

        static {
            int[] iArr = new int[InputEvent.Type.values().length];
            $SwitchMap$com$badlogic$gdx$scenes$scene2d$InputEvent$Type = iArr;
            try {
                iArr[InputEvent.Type.keyDown.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$scenes$scene2d$InputEvent$Type[InputEvent.Type.keyUp.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$scenes$scene2d$InputEvent$Type[InputEvent.Type.keyTyped.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$scenes$scene2d$InputEvent$Type[InputEvent.Type.touchDown.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$scenes$scene2d$InputEvent$Type[InputEvent.Type.touchUp.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$scenes$scene2d$InputEvent$Type[InputEvent.Type.touchDragged.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$scenes$scene2d$InputEvent$Type[InputEvent.Type.mouseMoved.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$scenes$scene2d$InputEvent$Type[InputEvent.Type.scrolled.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$scenes$scene2d$InputEvent$Type[InputEvent.Type.enter.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$scenes$scene2d$InputEvent$Type[InputEvent.Type.exit.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public void enter(InputEvent inputEvent, float f10, float f11, int i10, Actor actor) {
    }

    public void exit(InputEvent inputEvent, float f10, float f11, int i10, Actor actor) {
    }

    @Override // com.badlogic.gdx.scenes.scene2d.EventListener
    public boolean handle(Event event) {
        if (!(event instanceof InputEvent)) {
            return false;
        }
        InputEvent inputEvent = (InputEvent) event;
        int[] iArr = a.$SwitchMap$com$badlogic$gdx$scenes$scene2d$InputEvent$Type;
        int i10 = iArr[inputEvent.getType().ordinal()];
        if (i10 == 1) {
            return keyDown(inputEvent, inputEvent.getKeyCode());
        }
        if (i10 == 2) {
            return keyUp(inputEvent, inputEvent.getKeyCode());
        }
        if (i10 == 3) {
            return keyTyped(inputEvent, inputEvent.getCharacter());
        }
        Actor listenerActor = inputEvent.getListenerActor();
        Vector2 vector2 = tmpCoords;
        inputEvent.toCoordinates(listenerActor, vector2);
        switch (iArr[inputEvent.getType().ordinal()]) {
            case 4:
                boolean z10 = touchDown(inputEvent, vector2.f33321x, vector2.f33322y, inputEvent.getPointer(), inputEvent.getButton());
                if (!z10 || !inputEvent.getTouchFocus()) {
                    return z10;
                }
                inputEvent.getStage().addTouchFocus(this, inputEvent.getListenerActor(), inputEvent.getTarget(), inputEvent.getPointer(), inputEvent.getButton());
                return z10;
            case 5:
                touchUp(inputEvent, vector2.f33321x, vector2.f33322y, inputEvent.getPointer(), inputEvent.getButton());
                return true;
            case 6:
                touchDragged(inputEvent, vector2.f33321x, vector2.f33322y, inputEvent.getPointer());
                return true;
            case 7:
                return mouseMoved(inputEvent, vector2.f33321x, vector2.f33322y);
            case 8:
                return scrolled(inputEvent, vector2.f33321x, vector2.f33322y, inputEvent.getScrollAmountX(), inputEvent.getScrollAmountY());
            case 9:
                enter(inputEvent, vector2.f33321x, vector2.f33322y, inputEvent.getPointer(), inputEvent.getRelatedActor());
                return false;
            case 10:
                exit(inputEvent, vector2.f33321x, vector2.f33322y, inputEvent.getPointer(), inputEvent.getRelatedActor());
                return false;
            default:
                return false;
        }
    }

    public boolean keyDown(InputEvent inputEvent, int i10) {
        return false;
    }

    public boolean keyTyped(InputEvent inputEvent, char c10) {
        return false;
    }

    public boolean keyUp(InputEvent inputEvent, int i10) {
        return false;
    }

    public boolean mouseMoved(InputEvent inputEvent, float f10, float f11) {
        return false;
    }

    public boolean scrolled(InputEvent inputEvent, float f10, float f11, float f12, float f13) {
        return false;
    }

    public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
        return false;
    }

    public void touchDragged(InputEvent inputEvent, float f10, float f11, int i10) {
    }

    public void touchUp(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
    }
}
