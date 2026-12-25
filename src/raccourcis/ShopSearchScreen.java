package raccourcis;

import net.minecraft.class_2561;
import net.minecraft.class_332;   // DrawContext
import net.minecraft.class_342;   // TextFieldWidget
import net.minecraft.class_4185;
import net.minecraft.class_437;   // Screen

/** Petite fenêtre : tape un objet, Entrée, et /ps search s'envoie. */
final class ShopSearchScreen extends class_437 {
    private class_342 field;

    ShopSearchScreen() { super(class_2561.method_43470("Chercher dans les shops des joueurs")); }

    @Override
    protected void method_25426() {
        String old = field == null ? "" : field.method_1882();
        int x = field_22789 / 2 - 100, y = field_22790 / 2 - 20;
        field = new class_342(field_22793, x, y, 200, 20, class_2561.method_43470("Objet"));
        field.method_1880(64);
        field.method_1852(old);
        method_37063(field);
        method_37063(class_4185.method_46430(class_2561.method_43470("Chercher"), b -> submit())
            .method_46434(x, y + 26, 98, 20).method_46431());
        method_37063(class_4185.method_46430(class_2561.method_43470("Annuler"), b -> method_25419())
            .method_46434(x + 102, y + 26, 98, 20).method_46431());
        method_48265(field);
    }

    private void submit() {
        String command = Layout.searchCommand(field.method_1882());
        if (command == null) return;
        var client = field_22787;
        method_25419();
        Raccourcis.send(client, command);
    }

    @Override
    public boolean method_25404(int key, int scan, int mods) {
        if ((key == 257 || key == 335) && field.method_25370()) { submit(); return true; }
        return super.method_25404(key, scan, mods);
    }

    @Override
    public void method_25394(class_332 ctx, int mx, int my, float delta) {
        super.method_25394(ctx, mx, my, delta);
        ctx.method_27534(field_22793, field_22785, field_22789 / 2, field_22790 / 2 - 38, 0xFFFFFF);
    }

    @Override
    public boolean method_25421() { return false; }
}
