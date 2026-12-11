# Cocoa Crush assets

Graphics by Bianca. Every PNG comes in two sizes: the base size and `@2x` for high-res screens. The `svg/` folder in each section has the editable source.

## Tiles (`tiles/`, 64x64)

One tile per flavor. File names are the flavor names from `HotCocoa.MENU`, lowercase, with spaces turned into underscores:

```java
String file = "assets/tiles/" + flavour.toLowerCase().replace(" ", "_") + ".png";
```

| Flavor | File | Look |
|---|---|---|
| Marshmallow | `marshmallow.png` | Blue mug, three marshmallows |
| Peppermint | `peppermint.png` | Red mug, candy cane |
| White chocolate | `white_chocolate.png` | Gold mug, cream dome |
| Dark Chocolate | `dark_chocolate.png` | Green mug, chocolate square |
| Masala Chai | `masala_chai.png` | Orange mug, star anise |
| Mexican Cinnamon | `mexican_cinnamon.png` | Purple mug, cinnamon stick |

Tile states are overlays (72x72). Draw them on top of a tile, offset by -4 px on x and y:

- `overlay_selected.png` when `isTileSelected()` is true
- `overlay_correct.png` when an order is served correctly
- `overlay_wrong.png` when an order is wrong

## Customers (`customers/`, 120x140)

Three customers (`customer1`, `customer2`, `customer3`), each with the four reactions from `Customer.getReaction()`:

```java
String file = "assets/customers/customer" + n + "_" + customer.getReaction() + ".png";
```

`happy`, `neutral`, `angry`, `sad`

## UI (`ui/`)

- `heart_full.png`, `heart_empty.png` (32x32): draw 5 hearts, one full heart per life left
- `wrong_order.png` (36x36): shown when an order is wrong
- `order_correct.png` (36x36): shown when an order is served

## Colors

| Name | Hex |
|---|---|
| Cocoa (text) | `#3B2418` |
| Cream (background) | `#FBF6EF` |
| Candy red | `#C8372D` |
| Pine | `#2E6B55` |
| Gold | `#E3A93B` |
| Stall background | `#673535` |

Font: Nunito (Google Fonts), weights 700 to 900.
