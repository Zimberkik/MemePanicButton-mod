# MemePanicButton

Forge 1.8.9 / 1.21.4 - press P to panic: a meme takes over the whole screen. Three versions, three MC.

**Minecraft:** 1.8.9 / 1.21.4 / 1.21.11 · **Лоадер:** Forge / Fabric

## Что делает

- P — кнопка паники, на весь экран вылезает мем
- Оверлей + миксин в InGameHud
- Три версии в репо: 1.8.9 (Forge), 1.21.4 и 1.21.11 (Fabric)

## 📦 Готовый файл

| Куда | Файл |
|---|---|
| `1.8.9-forge/bin` | `MemePanicButton-2.0.jar` |
| `1.21.4-fabric/bin` | `MemePanicButton1214-2.0.jar` |
| `1.21.11-fabric/bin` | `MemePanicButton1211-2.0.jar` |

## 🚀 Установка

1. Поставить **Forge / Fabric** для Minecraft **1.8.9 / 1.21.4 / 1.21.11**.
2. Для Fabric нужен **Fabric API** в папке `mods`.
3. Кинуть jar из `bin/` в `.minecraft/mods`.

## 🔨 Сборка

```powershell
cd '1.8.9-forge'
.\gradlew.bat build
```

```powershell
cd '1.21.4-fabric'
.\gradlew.bat build
```

```powershell
cd '1.21.11-fabric'
.\gradlew.bat build
```

Готовый jar появится в `build/libs/`.

> Нужен JDK: **21** для Fabric 1.21.x, **8** для Forge 1.16.5 и 1.8.9 (там ещё старый Gradle 4.5).

## 🗂 Структура

```
1.8.9-forge/   -> исходники + готовый jar
1.21.4-fabric/   -> исходники + готовый jar
1.21.11-fabric/   -> исходники + готовый jar
```

## 📄 Лицензия

MIT — делай что хочешь, только сохрани копирайт. См. [LICENSE](LICENSE).

---

Часть коллекции **ZimSoft** → [все проекты](https://github.com/Zimberkik)
