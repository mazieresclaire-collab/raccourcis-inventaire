package raccourcis;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.class_2561;  // Text
import net.minecraft.class_310;   // MinecraftClient
import net.minecraft.class_4185;  // ButtonWidget
import net.minecraft.class_490;   // InventoryScreen
import net.minecraft.class_7919;  // Tooltip

/** Boutons sous l'inventaire. Un clic = une commande normale du serveur. Aucun mixin. */
public final class Raccourcis implements ClientModInitializer {
    private record Entry(String label, String command, String help) {}

    /** command == null : ouvre la recherche dans les shops des joueurs. */
    private static final List<Entry> ENTRIES = List.of(
        new Entry("Shops", null, "Chercher un objet dans les boutiques des joueurs"),
        new Entry("GTS", "gts", "Marché des joueurs (/gts)"),
        new Entry("Enchères", "enchere", "Enchères entre joueurs (/enchere)"),
        new Entry("Marchand", "shop", "Marchand Shop (/shop)"),
        new Entry("Mon île", "is", "Gestion de ton île (/is)"),
        new Entry("Menu", "menu", "Menu principal du serveur (/menu)"));

    @Override
    public void onInitializeClient() {
        ScreenEvents.AFTER_INIT.register((client, screen, width, height) -> {
            if (!(screen instanceof class_490 inv) || client.method_1542()) return;
            List<class_4185> buttons = new ArrayList<>();
            for (int i = 0; i < ENTRIES.size(); i++) {
                Entry e = ENTRIES.get(i);
                buttons.add(class_4185.method_46430(class_2561.method_43470(e.label()), b -> {
                        if (e.command() == null) {
                            inv.method_25419();
                            client.method_1507(new ShopSearchScreen());
                        } else {
                            inv.method_25419();
                            send(client, e.command());
                        }
                    })
                    .method_46434(0, Layout.y(height, ENTRIES.size(), i), Layout.W, Layout.H)
                    .method_46436(class_7919.method_47407(class_2561.method_43470(e.help())))
                    .method_46431());
            }
            place(inv, buttons, width);
            Screens.getButtons(screen).addAll(buttons);
            // Le livre de recettes décale l'inventaire : les boutons suivent.
            ScreenEvents.beforeRender(screen).register((s, ctx, mx, my, delta) -> place(inv, buttons, s.field_22789));
        });
    }

    private static void place(class_490 inv, List<class_4185> buttons, int width) {
        int left = inv.method_2659().method_2595(width, Layout.BG_W);
        for (int i = 0; i < buttons.size(); i++) buttons.get(i).method_46421(Layout.x(left, i));
    }

    static void send(class_310 client, String command) {
        if (client.method_1562() != null) client.method_1562().method_45730(command);
    }
}
