<h1 align="center">CropsNH Extension</h1>
<p align="center"><strong><em>GTNH社区mod</em></strong></p>

> [!NOTE]
> 这是一个非官方mod，讨论此mod时请注意场合。
> **GTNH新手群严禁私货内容讨论。**
> 
fork from https://github.com/ny3a/cropsNH-extension

A GTNH addon that adds endgame mineral crops to CropsNH.

## 📥 Downloads & Compatibility

| GTNH Version | Mod Version | Status | Download |
|:------------:|:-----------:|:------:|:---------|
| **2.9.3** | `1.0.5` | ✅ **Recommended** | [Latest](https://github.com/ramify-ame/cropsNH-extension/releases/tag/1.0.5) |
| **2.9.2** | `1.0.41` | ✅ **Recommended** | [1.0.41](https://github.com/ramify-ame/cropsNH-extension/releases/tag/1.0.41) |
| **2.9.1** | `1.0.3` | ✅ **Recommended** | [1.0.3](https://github.com/ramify-ame/cropsNH-extension/releases/tag/1.0.3) |
| **2.9.0** | `1.0.2` | ✅ **Recommended** | [1.0.2](https://github.com/ramify-ame/cropsNH-extension/releases/tag/1.0.2) |
| **<2.9.0** | None | ❌ EOL | None |


### Features

- 7 brand-new endgame crops
- Configurable growth points
- Machine breeding consumes 64 matching blocks per cross
- Optional GT Not Leisure recipes for the Shallow Chemical Coupling machine
- Todo: Large Generating Seed Machine

### Programmed circuits in 1.0.5

The Large Chemical Reactor and GT Not Leisure's Shallow Chemical Coupling machine use the same settings. Update existing automation patterns for regular dust. The circuit is not consumed.

| Flower | Regular dust | Alternative |
|:-------|:-------------|:------------|
| Neutronium, Cosmic Neutronium | 1 | 24 for molten metal |
| Infinity Catalyst, Draconium, Awakened Draconium | 2 | 1 for quadruple dust with the extra ingredient |
| Bedrockium | No circuit | — |

If the dragon heart is unavailable, Awakened Draconium has only the regular dust recipe and needs no circuit.

### Requirements

- GTNH 2.9.3 (Minecraft 1.7.10, Forge)
- CropsNH 2.0.143
- GregTech 5.09.54.279
- GTNHLib 0.11.60

### Configuration

Config file: `config/cropsnhext.cfg` (auto-generated on first launch).

The `debug` category lets you override the **growth points** (tick duration) of each crop without touching code:

```ini
debug {
    # Growth points (tick duration) for each custom crop.
    I:neutronium=20000
    I:cosmicNeutronium=200000
    I:infinity=200000
    I:infinityCatalyst=20000
    I:draconium=20000
    I:awakenedDraconium=20000
    I:bedrockium=20000
}
```

Higher values grow slower. Restart the game to apply.

### Building (JDK 25)

```bash
./gradlew build
```

Replace the previous version in `mods/` with `build/libs/cropsnhext-1.0.5.jar`.

### License

Apache License 2.0

---

一个 GTNH 附属模组，为 CropsNH 添加终局矿物作物。

### 功能

- 7 个全新终局作物
- 可配置生长点数
- 机器杂交每次消耗 64 个对应方块
- 安装 GT Not Leisure 后可使用浅层化学耦合配方
- Todo：大型种子生成机

### 1.0.5 编程电路

大型化学反应釜与 GT Not Leisure 浅层化学耦合机使用相同的电路编号。升级后请更新普通粉的自动化样板，编程电路不消耗。

| 花种 | 普通粉 | 特殊配方 |
|:-----|:-------|:---------|
| 中子花、宇宙中子花 | 1 号 | 24 号产出熔融金属 |
| 无尽催化剂花、龙花、觉醒龙花 | 2 号 | 1 号配合额外原料产出四倍粉 |
| 基岩花 | 无需电路 | 无 |

若未注册龙之心物品，觉醒龙花仅有普通粉配方，无需电路。

### 前置要求

- GTNH 2.9.3 (Minecraft 1.7.10, Forge)
- CropsNH 2.0.143
- GregTech 5.09.54.279
- GTNHLib 0.11.60

### 配置

配置文件：`config/cropsnhext.cfg`（首次启动自动生成）。

`debug` 分类可单独调整每个作物的**生长点数**（tick），无需改代码：

```ini
debug {
    # Growth points (tick duration) for each custom crop.
    I:neutronium=20000
    I:cosmicNeutronium=200000
    I:infinity=200000
    I:infinityCatalyst=20000
    I:draconium=20000
    I:awakenedDraconium=20000
    I:bedrockium=20000
}
```

数值越大生长越慢。改完重启游戏生效。

### 构建（JDK 25）

```bash
./gradlew build
```

用 `build/libs/cropsnhext-1.0.5.jar` 替换 `mods/` 文件夹中的旧版本。

### 许可

Apache License 2.0

