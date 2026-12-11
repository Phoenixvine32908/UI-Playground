# One path: Java chapters and Minecraft modding together

Each day has two halves: learn the Java idea (about an hour), then use it in the game (about 45 minutes).

- **Mod:** keep growing your `uiplayground` practice mod, on NeoForge 1.21.1. One package per week.
- **Order:** Java first, then Minecraft. If time is short, do the Java and keep the game task for tomorrow.
- **Help:** try for 15 minutes, then ask for a hint about that one part. Names in brackets are where to start looking.
- **Commit** at the end of each day, so you can break things freely.


## Week 1: Finish the UI week, then your first items

| Date | Java | In Minecraft | Done |
|---|---|---|---|
| Sat 12 Dec | [Class structure and main](week1_building_blocks/day1.md) | UI day 3: the `Column` layout (`../ui_playground/03_column.md`). | [ ] |
| Sun 13 Dec | [Packages, imports and wildcards](week1_building_blocks/day2.md) | UI day 4: `Row` and self-sizing panels. Put the layout classes in their own package. | [ ] |
| Mon 14 Dec | [Constructors, initializers and fields](week1_building_blocks/day3.md) | UI day 5: `EditBox`. | [ ] |
| Tue 15 Dec | [Primitives, references, wrappers, text blocks](week1_building_blocks/day4.md) | UI day 6: the scrolling list. | [ ] |
| Wed 16 Dec | [Variables and var](week1_building_blocks/day5.md) | UI day 7: the to-do list screen. | [ ] |
| Thu 17 Dec | [Scope and destroying objects](week1_building_blocks/day6.md) | New ground: register a `ruby` item with `DeferredRegister.createItems` and put it in a creative tab with `BuildCreativeModeTabContentsEvent`. | [ ] |
| Fri 18 Dec | [Review and build: animal registry](week1_building_blocks/day7.md) | Add a second item, a block with its block item, models and English names. Break one model on purpose and find the log line. | [ ] |

## Week 2: Blocks, positions and colour maths

| Date | Java | In Minecraft | Done |
|---|---|---|---|
| Sat 19 Dec | [Operator types and precedence](week2_operators/day1.md) | A `calculator` item that prints the clicked block's `x`, `y`, `z` and three sums using them (`useOn`). | [ ] |
| Sun 20 Dec | [Unary operators](week2_operators/day2.md) | A lamp block that toggles a `LIT` property on right click (`useWithoutItem`). | [ ] |
| Mon 21 Dec | [Arithmetic and numeric promotion](week2_operators/day3.md) | A tool that reports which chunk you are in and your position inside it. Do it with `/` and `%`, then with `>>` and `&`, at negative coordinates too. | [ ] |
| Tue 22 Dec | [Assignment, casting and compound operators](week2_operators/day4.md) | On your screen, build ARGB colours from four sliders or buttons using shifts and `\|`, then unpack them again. | [ ] |
| Wed 23 Dec | [Comparing: equality, relational, logical, conditional](week2_operators/day5.md) | A block that only works for a survival player, holding your ruby, during the day. Print which condition failed. | [ ] |
| Thu 24 Dec | [The ternary operator](week2_operators/day6.md) | A comparing item: right click two blocks and report nearer, farther or equal distance to you. | [ ] |
| Fri 25 Dec | [Review and build: expression drills](week2_operators/day7.md) | A counter block with an `IntegerProperty` from 0 to 15 that gives that redstone signal. | [ ] |

## Week 3: Block entities, ticking and searching

| Date | Java | In Minecraft | Done |
|---|---|---|---|
| Sat 26 Dec | [Statements, blocks, if and else](week3_decisions/day1.md) | A block whose right-click result depends on whether you are sneaking and what you hold. | [ ] |
| Sun 27 Dec | [Pattern matching with instanceof](week3_decisions/day2.md) | A scanner item that describes whatever you click: your ruby, a block item, a tool or an empty hand (`useOn`, `getItemInHand`). | [ ] |
| Mon 28 Dec | [switch statements and expressions](week3_decisions/day3.md) | A direction block that does something different per clicked face. | [ ] |
| Tue 29 Dec | [while, do/while, infinite loops, unreachable code](week3_decisions/day4.md) | A block entity with a ticker that counts down and then drops a ruby (`EntityBlock`, `getTicker`). Do nothing on the client. | [ ] |
| Wed 30 Dec | [for and for-each](week3_decisions/day5.md) | A scanner that counts ores in a 9x9x9 cube around the player. | [ ] |
| Thu 31 Dec | [Nesting, labels, break, continue, return](week3_decisions/day6.md) | Make the scanner stop at the first diamond ore and show where it is. | [ ] |
| Fri 01 Jan | [Review and build: text menu](week3_decisions/day7.md) | A small machine: idle, working and done states, with the state shown on right click. Save its progress (`saveAdditional`, `loadAdditional`). | [ ] |

## Week 4: Commands, text and saved data

| Date | Java | In Minecraft | Done |
|---|---|---|---|
| Sat 02 Jan | [Strings and the important methods](week4_core_apis/day1.md) | A `/greet <name>` command (`RegisterCommandsEvent`) that cleans up the name before using it. | [ ] |
| Sun 03 Jan | [StringBuilder](week4_core_apis/day2.md) | A tooltip on your ruby assembled from parts (`appendHoverText`). | [ ] |
| Mon 04 Jan | [Equality and the string pool](week4_core_apis/day3.md) | `/password <word>`: compare typed text with a stored word. Try `==` first and see what happens. | [ ] |
| Tue 05 Jan | [Arrays, sorting, searching, comparing, varargs](week4_core_apis/day4.md) | `/top`: keep scores in an array, sort them and show the best three. | [ ] |
| Wed 06 Jan | [The Math class](week4_core_apis/day5.md) | A lucky block with weighted random drops. Roll it 1000 times with a command and print the counts. | [ ] |
| Thu 07 Jan | [Dates, times, periods, durations, instants, DST](week4_core_apis/day6.md) | A clock block: show the in-game day and time from `getDayTime`, and the real time you placed it. | [ ] |
| Fri 08 Jan | [Review and build: event log](week4_core_apis/day7.md) | An event log block entity: records who clicked and when, saves it, and lists it on your scrolling screen. Sending it to the client needs a payload; ask for help there. | [ ] |
