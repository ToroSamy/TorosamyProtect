# TorosamyProtect

按世界生效的基础保护插件：爆炸、耕地、刷怪笼、方块与物品交互、放置与破坏、合成、幽匿催发体，并可批量写入原版游戏规则。

## 功能特性

- **按世界独立配置**：`worlds/<世界名>.yml` 一份文件对应一个世界，未配置的世界完全不受影响。
- **爆炸保护**：实体爆炸、方块爆炸、悬挂物（画 / 物品展示框）被炸毁、爆炸物对载具的伤害。
- **耕地保护**：玩家跳跃踩踏与生物踩踏都会被拦截。
- **刷怪笼保护**：阻止手持物品修改刷怪笼类型。
- **交互保护**：可分别拦截“右键方块”与“右键物品”，对 OP 不生效。
- **放置 / 破坏保护**：同时覆盖空桶倒水、桶装水这类方块变化行为。
- **合成保护**：按合成结果的材质拦截合成。
- **幽匿催发体**：阻止幽匿催发体蔓延。
- **游戏规则批量应用**：在配置中写 `gameRuleBool` / `gameRuleNumber`，插件启动或重载时写入对应世界。
- **Residence 联动**：检测到 Residence 时，领地范围内的爆炸交给 Residence 处理，本插件不再拦截。

## 环境要求

| 项目 | 要求 |
| --- | --- |
| 服务端 | Paper（使用 paper-api 编译） |
| 前置插件 | TorosamyCore（必需） |
| 可选插件 | Residence（`softdepend`，用于领地内爆炸豁免） |

## 安装

1. 将 TorosamyCore 放入 `plugins/` 并启动一次服务端。
2. 将 `TorosamyProtect.jar` 放入 `plugins/`。
3. 启动服务端，插件会生成 `plugins/TorosamyProtect/config.yml` 与 `lang.yml`。
4. 在 `plugins/TorosamyProtect/worlds/` 下新建 `<世界名>.yml`，编写该世界的保护规则。
5. 执行 `/tsp reload` 使改动生效。

## 指令

| 指令 | 说明 | 所需权限 |
| --- | --- | --- |
| `/tsp reload` | 重载配置与全部世界规则 | `torosamyProtect.admin` |
| `/tsp gamerule numeric lookup <世界>` | 列出该世界全部整数型游戏规则的当前值 | `torosamyProtect.admin` |
| `/tsp gamerule boolean lookup <世界>` | 列出该世界全部布尔型游戏规则的当前值 | `torosamyProtect.admin` |

> 世界名支持 Tab 补全，候选为当前已加载的世界。

## 权限

| 权限节点 | 说明 | 默认 |
| --- | --- | --- |
| `torosamyProtect.admin` | 使用全部 `/tsp` 管理指令 | OP |

插件未在 `plugin.yml` 中声明该权限，默认只有 OP 拥有，请用权限插件显式分配。

## 配置文件

| 文件 | 说明 |
| --- | --- |
| `config.yml` | `debug: true` 时在后台打印爆炸相关实体 |
| `lang.yml` | 重载成功、未找到世界 / 规则的提示文本 |
| `worlds/<世界名>.yml` | 每个世界的保护规则，文件名即世界名 |

`worlds/<世界名>.yml` 示例：

```yaml
farmProtection: true
preventSculkCatalyst: true

gameRuleBool:
  keepInventory: true
  doFireTick: false

gameRuleNumber:
  randomTickSpeed: 1

explosionProtect:
  enable: true
  is-prevent-list: false
  list: []

preventChangeSpawner:
  enable: true

preventInteractBlock:
  enable: true
  list:
    - CHEST

preventInteractItem:
  enable: true

preventPlace:
  enable: true

preventBreak:
  enable: true

preventCraft:
  enable: true
```

`explosionProtect`、`preventChangeSpawner`、`preventInteractBlock`、`preventInteractItem`、`preventPlace`、`preventBreak`、`preventCraft` 结构相同：

| 字段 | 说明 |
| --- | --- |
| `enable` | 是否启用该项保护，缺省 `true` |
| `is-prevent-list` | `true` 时 `list` 是“受保护名单”；`false`（默认）时 `list` 是“豁免名单” |
| `list` | 材质名或实体名列表，含义由 `is-prevent-list` 决定 |

说明：

- 整段省略时按“启用 + 空豁免名单”处理，即全部拦截。
- 爆炸保护比较的是爆炸实体类型（如 `TNT`、`CREEPER`）或爆炸方块类型；放置、破坏、合成、交互比较的是方块或物品材质。
- `preventInteractBlock` 的 `list` 里填方块材质（如 `CHEST`），`preventInteractItem` 的 `list` 里填手持物品材质。
- 游戏规则键名不区分大小写，插件会转小写后匹配；不确定键名时先用 `/tsp gamerule boolean lookup <世界>` 或 `/tsp gamerule numeric lookup <世界>` 查询实际名称。

## 常见问题

**Q：某个世界完全没有保护效果？**
该世界在 `worlds/` 下没有对应文件时不会启用任何规则。新建 `<世界名>.yml` 后执行 `/tsp reload`。

**Q：为什么领地里的爆炸还是被拦住了？**
Residence 联动的前提是已安装并启用 Residence，且爆炸位置确实位于某个领地内；否则仍按本插件的规则拦截。

**Q：OP 仍然能右键打开容器？**
交互保护对 OP 直接跳过，这是为了避免管理员无法维护服务器。

**Q：`list` 到底是保护还是放行？**
看 `is-prevent-list`：默认 `false` 表示 `list` 是豁免名单（列表内的不拦截），设为 `true` 后 `list` 变成受保护名单（只拦截列表内的）。

**Q：修改配置后必须重启吗？**
不需要，`/tsp reload` 会重新读取配置与全部世界文件，并重新应用游戏规则。

## 开源协议

[GPL-3.0 license](./LICENSE)