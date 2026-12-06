# Visual Mod (Fabric 1.21.4)

Клиентский визуальный мод: HUD (водяной знак, FPS, координаты, радужный цвет) и меню настроек.

- Меню открывается клавишей **Right Shift** (меняется в настройках управления).
- Настройки сохраняются в `config/visualmod.json`.

## Сборка через GitHub

1. Создай репозиторий на GitHub и залей туда содержимое этой папки.
2. Открой вкладку **Actions** — сборка запустится сама после push (или запусти `build` вручную).
3. Когда она станет зелёной, открой запуск и скачай артефакт **visualmod-jar** — внутри `visualmod-1.0.0.jar`.
4. Положи jar в папку `mods` вместе с **Fabric Loader** и **Fabric API** для 1.21.4.

## Сборка локально

Нужна Java 21 и Gradle 8.12+: `gradle build`. Jar появится в `build/libs/`.

## Где что менять

- `VisualMenuScreen.java` — меню (кнопки, слайдеры).
- `HudRenderer.java` — что рисуется на экране.
- `VisualConfig.java` — настройки и их сохранение.
- `VisualMod.java` — точка входа, клавиша, события.
- Переименование мода: `fabric.mod.json`, `gradle.properties`, пакет `com.example.visualmod`.
