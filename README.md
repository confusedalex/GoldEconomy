![Modrinth Downloads](https://img.shields.io/modrinth/dt/thegoldeconomy)
![Spiget Rating](https://img.shields.io/spiget/rating/102242)
![Spiget tested server versions](https://img.shields.io/spiget/tested-versions/102242)
![Weblate project translated](https://img.shields.io/weblate/progress/thegoldeconomy)

![TheGoldEconomy Logo](https://github.com/user-attachments/assets/dd12ed0c-3058-4b1f-b12f-478c780730f4)

## Introduction

TheGoldEconomy is an economy plugin where the currency are real gold
items.  Players deposit gold into a bank account, withdraw it again
and pay each other. There is no database and there is almost nothing
to set up.

It works with Vault and VaultUnlocked, so shop, auction and other
economy plugins can use it. Towny bank plots and PlaceholderAPI are
supported too.

## Features

- Different gold translation modes
  - Nugget Mode: 1 Nugget = 1$
  - Ingot Mode: 1 Ingot = 1$
  - Raw Gold Mode: 1 Raw Gold = 1$
- Extensive plugin compatibility
  - Vault and VaultUnlocked support to work with other plugins
  - PlaceholderAPI
  - Towny bank plots
- Folia support
- Option to completely remove gold drops from mobs
- 13 languages included, translated on [Weblate](https://hosted.weblate.org/projects/thegoldeconomy/)
- No database required

## Requirements

- Paper (or Folia/Purpur) 1.21.11 or newer. Spigot is not supported.
- **[VaultUnlocked](https://modrinth.com/plugin/vaultunlocked)** or **[Vault](https://www.spigotmc.org/resources/vault.34315/)**
- Optional: PlaceholderAPI, Towny

## Quick start

1. Put TheGoldEconomy and VaultUnlocked (or Vault) in your `plugins` folder.
2. Restart the server.
3. Players can now use `/bank deposit` to put gold into their account and `/bank balance` to check it.

The defaults work for most servers. If you want to change something,
have a look at the config below.

## Additional Information

<details>
  <summary>Commands</summary>

### Player

- **/bank balance | /balance | /bal**  
  Displays your current bank balance (e.g., `/bank balance`).
- **/bank balance <player>**  
  Shows the balance of the specified player (e.g., `/bank balance Steve`).
- **/bank deposit <gold>**  
  Deposits the specified amount of gold from your inventory into your bank account (e.g., `/bank deposit 10`). To deposit everything use `/bank deposit` without an amount.
- **/bank withdraw <gold>**  
  Withdraws the specified amount of gold from your bank account into your inventory (e.g., `/bank withdraw 5`). To withdraw everything use `/bank withdraw` without an amount.
- **/bank pay <player> <gold>**  
  Transfers the specified amount of gold to another player (e.g., `/bank pay Alex 20`).
- **/bank baltop [length] | /baltop [length]**  
  Shows the players with the highest bank balances (default: top 10, e.g., `/bank baltop 5`).

`/pay` works as a shortcut for `/bank pay`.

### Admin

- **/bank set <player> <gold>**  
  Sets the bank balance of a player (e.g., `/bank set Steve 100`).
- **/bank add <player> <gold>**  
  Adds gold to the bank balance of a player (e.g., `/bank add Steve 10`).
- **/bank remove <player> <gold>**  
  Removes gold from a player. The bank balance is used first, then the gold in their inventory if they are online (e.g., `/bank remove Steve 10`).
  
</details>

<details>
  <summary>Permissions</summary>

### Default Permissions

- `thegoldeconomy.balance`  
  /bank balance
- `thegoldeconomy.balance.others`  
  /bank balance <player>
- `thegoldeconomy.deposit`  
  /bank deposit
- `thegoldeconomy.withdraw`  
  /bank withdraw
- `thegoldeconomy.pay`  
  /bank pay
- `thegoldeconomy.baltop`  
  /bank baltop

### Non-default Permissions

- `thegoldeconomy.set`  
  /bank set
- `thegoldeconomy.add`  
  /bank add
- `thegoldeconomy.remove`  
  /bank remove
  
</details>

<details>
<summary>Placeholders</summary>

The following placeholders are available if using PlaceholderAPI

- `thegoldeconomy_inventoryBalance`  
  Gold the player carries in their inventory
- `thegoldeconomy_bankbalance`  
  Gold in the bank account
- `thegoldeconomy_totalBalance`  
  Both added together

</details>

<details>
<summary>Config File</summary>

```yaml
# Remove Gold Drops from Mobs like Piglins? (default: true)
removeGoldDrop: true
# Should the plugin check for updates? (default: true)
updateCheck: true
# Valid languages are:
# Brazilian Portuguese: pt
# Bulgarian: bg
# English: en
# German: de
# Japanese: ja
# Norwegian: nb
# Polish: pl
# Simplified Chinese: zh
# Spanish: es
# Tamil: ta
# Turkish: tr
# Ukrainian: uk
# Russian: ru
language: "en"
# Do you want to restrict bank commands to bank plots (requires Towny)
restrictToBankPlot: false
# Prefix
prefix: "TheGoldEconomy"
# This value sets the base denomination of the economy
# 'nuggets' = 1 nugget is 1 currency, 1 ingot is 9, 1 block is 81
# 'ingots'  = 1 ingot is 1 currency, 1 block is 9
# 'raw' = 1 raw gold is 1 currency, 1 block is 9
base: "nuggets"
```
</details>

## Support

- Found a bug or want a feature? Open an issue on [GitHub](https://github.com/confusedalex/GoldEconomy/issues).
- Want to help with translations? You can do that on [Weblate](https://hosted.weblate.org/projects/thegoldeconomy/).
- If you like the plugin, a follow here on Modrinth helps a lot.
