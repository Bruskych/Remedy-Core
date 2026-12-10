1. Зелье ночного зрения гаснет постепенно а не мигает

2. Автопрыжок

3. Анимация блоков

4. DELETE CLIENT CONFIG

5. Аддон для MacOS мышка чтобы в меню для этого была кнопка
@Mixin(MouseHandler.class)
public abstract class MouseHandlerMixin {

    @Redirect(
            method = "onPress",
            at = @At(
                    value = "FIELD",
                    target = "Lnet/minecraft/client/Minecraft;ON_OSX:Z",
                    opcode = Opcodes.GETSTATIC
            )
    )
    private boolean disableControlLeftClickAsRightClick() {
        return false;
    }
}

6. ?