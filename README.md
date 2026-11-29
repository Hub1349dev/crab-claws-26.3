# Crab Claws — port a Fabric 26.3

Port no oficial de **[Crab Claws](https://modrinth.com/mod/crab-claws)** a Minecraft **26.3** (Fabric).

El mod original es de **luavixen** y **Lupin** — todos los créditos son suyos. Este repo solo adapta el código a 26.3.

## Cambios respecto a la versión 26.1.2 (1.2.1)

- **Loot de ruinas submarinas:** en 26.3 `LootPool.Builder#setRolls` recibe un `Holder<ContextIntProvider>`;
  se reemplazó `ConstantValue.exactly(1.0F)` por `ContextIntProviders.exactly(1)`.
- **Pestaña creativa:** las claves de `CreativeModeTabs` ahora son privadas; la clave
  `minecraft:tools_and_utilities` se crea con `ResourceKey.create(...)`.
- `fabric.mod.json`: dependencia en `minecraft >=26.3 <26.4`, `fabricloader >=0.20.1` y `fabric-api`.

Sin esos cambios, el jar de 26.1.2 crashea en 26.3 (`IllegalAccessError` / `NoSuchMethodError`).

## Compilar

Requiere Java 25.

```
./gradlew build
```

El jar queda en `build/libs/`. También se compila automáticamente en GitHub Actions.
