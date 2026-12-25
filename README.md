# Raccourcis Inventaire 1.0.0

Mod client Fabric pour Minecraft 1.21.1. Il ajoute 6 boutons sous l'inventaire de survie, en multijoueur seulement.

| Bouton | Commande envoyée au clic |
|---|---|
| Shops | ouvre un champ de recherche, puis `/ps search <texte>` |
| GTS | `/gts` |
| Enchères | `/enchere` |
| Marchand | `/shop` |
| Mon île | `/is` |
| Menu | `/menu` |

- Un clic envoie une seule commande. Rien n'est automatisé ou répété.
- Aucun mixin, aucun access widener, aucune interaction avec les mods PokeIsland.
- Le mod n'ouvre aucune connexion et n'écrit aucun fichier.

## Dépendance

Fabric API (module `fabric-screen-api-v1`).

## Compilation

Le code utilise directement les noms *intermediary* de Fabric (`class_490` = InventoryScreen, etc.), sans Gradle.
Dans `libs/`, mettre : le client Minecraft 1.21.1 en intermediary, fabric-loader 0.17.3, les modules `fabric-api-base` et `fabric-screen-api-v1` de Fabric API 0.116.7, brigadier 1.3.10, authlib 6.0.54, datafixerupper 8.0.16 et joml 1.10.5.

    javac --release 21 -encoding UTF-8 -cp "libs/*" -d out src/raccourcis/*.java
    jar --create --file raccourcis-inventaire-1.0.0.jar -C out . -C res fabric.mod.json

Code écrit avec l'aide de l'IA Claude. Licence MIT.
